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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class jd2 extends e implements l06, f38 {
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
    public qva K;
    public boolean K0;
    public c5c L;
    public boolean L0;
    public c5c M;
    public boolean M0;
    public c5c N;
    public boolean N0;
    public c5c O;
    public boolean O0;
    public c5c P;
    public TLRPC.ChatReactions P0;
    public hk8 Q;
    public TL_stories.TL_premium_boostsStatus Q0;
    public c5c R;
    public boolean R0;
    public c5c S;
    public boolean S0;
    public c5c T;
    public boolean T0;
    public s5c U;
    public final ArrayList U0;
    public c5c V;
    public final fd2 V0;
    public LinearLayout W;
    public vj9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public c5c Y;
    public c5c Z;
    public y4b a;
    public c5c a0;
    public ef b;
    public c5c b0;
    public UndoView c;
    public c5c c0;
    public LinearLayout d;
    public c5c d0;
    public ge0 e;
    public c5c e0;
    public eb1 f;
    public c5c f0;
    public gd2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public b7c i0;
    public c5c j0;
    public c5c k0;
    public ss2 l0;
    public s5c m0;
    public RadialProgressView n;
    public c5c n0;
    public s5c o0;
    public c5c p0;
    public c5c q0;
    public final le0 r;
    public c5c r0;
    public final m06 s;
    public c5c s0;
    public c5c t0;
    public c5c u0;
    public c5c v0;
    public g14 w;
    public s5c w0;
    public t1 x;
    public s5c x0;
    public sga y;
    public c5c y0;
    public TLRPC.FileLocation z0;

    public jd2(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new fd2(this);
        this.r = new le0((h8c) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new m06(0, false, false);
        } else {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.A0));
            this.s = new m06((N0 == null || !hh2.V(N0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        eo4 eo4Var = new eo4(10);
        eo4Var.a.setTypeface(cn.r1("fonts/num.otf"));
        eo4Var.f = l8c.v0(null, l8c.uk, false);
        eo4Var.n = false;
        spannableStringBuilder.setSpan(eo4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<eb1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<eb1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 15, (Object) this, z));
        this.h.start();
    }

    public final void B0() {
        c5c c5cVar;
        c5c c5cVar2;
        xk8 xk8Var;
        int u0;
        ArrayList<Integer> arrayList;
        hk8 hk8Var = this.Q;
        if (hk8Var != null) {
            TLRPC.Chat chat = this.B0;
            c5c c5cVar3 = this.S;
            boolean z = (c5cVar3 != null && c5cVar3.getVisibility() == 0) || ((c5cVar = this.V) != null && c5cVar.getVisibility() == 0) || ((hh2.n0(this.B0) && hh2.N(this.B0)) || ((c5cVar2 = this.R) != null && c5cVar2.getVisibility() == 0));
            Paint paint = hk8Var.n;
            int i = hk8Var.a;
            h8c h8cVar = hk8Var.d;
            if (chat != null) {
                hk8Var.w = z;
                hk8Var.r = new z4c(u24.m(chat.title, l8c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
                xk8 xk8Var2 = hk8Var.x;
                if (xk8Var2 != null) {
                    xk8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = xk8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    xk8Var = new xk8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    hk8Var.x = xk8Var;
                } else {
                    if (hh2.I(chat) >= 0) {
                        xk8 c = xk8.c(i, hh2.I(chat));
                        c.a = cn.M(11.0f);
                        c.d();
                        xk8Var = c;
                    } else {
                        xk8Var = null;
                    }
                    hk8Var.x = xk8Var;
                }
                if (xk8Var != null) {
                    xk8Var.e(hk8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = h8cVar != null ? h8cVar.a() : l8c.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    hk8Var.r.m(i4);
                    paint.setColor(l8c.q1(0.1f, i4));
                    xk8 xk8Var3 = new xk8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    xk8Var3.a = cn.M(11.0f);
                    xk8Var3.d();
                    hk8Var.y = xk8Var3;
                    xk8Var3.e(hk8Var);
                    return;
                }
                int F = hh2.F(chat);
                if (F < 7) {
                    int i5 = l8c.l8[F];
                    hk8Var.s = i5;
                    u0 = l8c.u0(i5, h8cVar);
                } else {
                    gq7 gq7Var = pq7.v1(hwc.w0).K3;
                    fq7 d = gq7Var != null ? gq7Var.d(F) : null;
                    if (d != null) {
                        hk8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = l8c.l8[0];
                        hk8Var.s = i6;
                        u0 = l8c.u0(i6, h8cVar);
                    }
                }
                hk8Var.r.m(u0);
                paint.setColor(l8c.q1(0.1f, u0));
                xk8 a2 = xk8.a(i, F);
                a2.a = cn.M(11.0f);
                a2.d();
                hk8Var.y = a2;
                a2.e(hk8Var);
            }
        }
    }

    @Override // l06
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
        c5c c5cVar;
        c5c c5cVar2;
        c5c c5cVar3;
        c5c c5cVar4;
        String str3;
        int i7;
        c5c c5cVar5;
        c5c c5cVar6;
        c5c c5cVar7;
        c5c c5cVar8;
        c5c c5cVar9;
        TLRPC.Chat N0;
        if (z && (N0 = getMessagesController().N0(Long.valueOf(this.A0))) != null) {
            this.B0 = N0;
        }
        boolean t0 = hh2.t0(this.B0);
        s5c s5cVar = this.U;
        if (s5cVar != null) {
            s5cVar.setVisibility((this.M == null && this.N == null && ((c5cVar7 = this.O) == null || c5cVar7.getVisibility() != 0) && (((c5cVar8 = this.S) == null || c5cVar8.getVisibility() != 0) && ((c5cVar9 = this.L) == null || c5cVar9.getVisibility() != 0))) ? 8 : 0);
        }
        c5c c5cVar10 = this.d0;
        if (c5cVar10 != null) {
            c5cVar10.setVisibility(hh2.T(this.B0) ? 0 : 8);
        }
        c5c c5cVar11 = this.O;
        if (c5cVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 == null || (!this.N0 && chatFull2.linked_chat_id == 0)) {
                c5cVar11.setVisibility(8);
            } else {
                c5cVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(xo6.M0(2131751312, "Discussion"), xo6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.C0.linked_chat_id));
                    if (N02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = hh2.K(N02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        c5c c5cVar12 = this.O;
                        if (isEmpty) {
                            c5cVar12.u(xo6.M0(2131751312, "Discussion"), N02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            c5cVar12.u(xo6.M0(2131751312, "Discussion"), y50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = hh2.K(N02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        c5c c5cVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = xo6.M0(2131748519, "LinkedChannel");
                            String str4 = N02.title;
                            c5c c5cVar14 = this.V;
                            c5cVar13.u(M02, str4, false, R.drawable.msg_channel, c5cVar14 != null && c5cVar14.getVisibility() == 0);
                        } else {
                            String M03 = xo6.M0(2131748519, "LinkedChannel");
                            String i8 = y50.i("@", K2);
                            c5c c5cVar15 = this.V;
                            c5cVar13.u(M03, i8, false, R.drawable.msg_channel, c5cVar15 != null && c5cVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        c5c c5cVar16 = this.L;
        if (c5cVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                c5cVar16.setVisibility(8);
            } else {
                c5cVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.C0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                c5c c5cVar17 = this.L;
                if (z4) {
                    c5cVar17.q(xo6.M0(2131753914, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    c5cVar17.q(xo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743366;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743367;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743370;
                    }
                    M0 = xo6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743365;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743368;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743369;
                    }
                    M0 = xo6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                c5c c5cVar18 = this.M;
                if (z6) {
                    String M04 = xo6.M0(2131752201, "ChannelType");
                    c5c c5cVar19 = this.S;
                    c5cVar18.u(M04, str5, false, R.drawable.msg_channel, (c5cVar19 != null && c5cVar19.getVisibility() == 0) || ((c5cVar3 = this.O) != null && c5cVar3.getVisibility() == 0) || ((c5cVar4 = this.V) != null && c5cVar4.getVisibility() == 0));
                } else {
                    String M05 = xo6.M0(2131749031, "GroupType");
                    c5c c5cVar20 = this.S;
                    c5cVar18.u(M05, str5, false, R.drawable.msg_groups, (c5cVar20 != null && c5cVar20.getVisibility() == 0) || ((c5cVar = this.O) != null && c5cVar.getVisibility() == 0) || ((c5cVar2 = this.V) != null && c5cVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? xo6.M0(2131743375, "TypeLocationGroupEdit") : String.format(y50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), hh2.K(this.B0, false));
                c5c c5cVar21 = this.M;
                String M07 = xo6.M0(2131743376, "TypeLocationGroup");
                c5c c5cVar22 = this.S;
                c5cVar21.u(M07, M06, false, R.drawable.msg_channel, (c5cVar22 != null && c5cVar22.getVisibility() == 0) || ((c5cVar5 = this.O) != null && c5cVar5.getVisibility() == 0) || ((c5cVar6 = this.V) != null && c5cVar6.getVisibility() == 0));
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
            this.S.u(xo6.M0(2131752153, "ChatHistoryShort"), xo6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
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
                c5c c5cVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(c5cVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new gm(this, arrayList, (byte) 9));
                    this.X0.addListener(new qy(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(m93.h);
                    this.X0.start();
                } else {
                    c5cVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                c5c c5cVar24 = this.Z;
                if (c5cVar24 != null) {
                    if (c5cVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, mgf.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || hh2.Y(this.B0)) {
                    boolean T = hh2.T(this.B0);
                    c5c c5cVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = xo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        c5cVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = xo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        c5cVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (!chat.gigagroup || hh2.Y(chat)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = qk2.w0(tL_chatBannedRights) + i14;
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
                        c5c c5cVar26 = this.c0;
                        String M010 = xo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        c5cVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        c5c c5cVar27 = this.c0;
                        CharSequence M011 = xo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        c5c c5cVar28 = this.d0;
                        c5cVar27.u(M011, format, false, R.drawable.msg_user_remove, (c5cVar28 == null || c5cVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    c5c c5cVar29 = this.Z;
                    if (c5cVar29 != null) {
                        CharSequence M012 = xo6.M0(2131748271, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        c5c c5cVar30 = this.d0;
                        c5cVar29.u(M012, format2, false, R.drawable.msg_requests, (c5cVar30 == null || c5cVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    c5c c5cVar31 = this.Y;
                    String M013 = xo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    c5cVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    c5c c5cVar32 = this.c0;
                    CharSequence M014 = xo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    c5c c5cVar33 = this.d0;
                    c5cVar32.u(M014, format3, false, R.drawable.msg_user_remove, (c5cVar33 == null || c5cVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                c5c c5cVar34 = this.b0;
                String M015 = xo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = hh2.T(this.B0);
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
                c5cVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || hh2.Y(this.B0)) {
                    c5c c5cVar35 = this.Y;
                    String M016 = xo6.M0(2131752308, "ChannelMembers");
                    c5c c5cVar36 = this.d0;
                    c5cVar35.o(R.drawable.msg_groups, M016, c5cVar36 != null && c5cVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    c5c c5cVar37 = this.c0;
                    if (z10) {
                        String M017 = xo6.M0(2131752389, null);
                        c5c c5cVar38 = this.d0;
                        c5cVar37.o(R.drawable.msg_chats_remove, M017, c5cVar38 != null && c5cVar38.getVisibility() == 0);
                    } else {
                        c5cVar37.o(R.drawable.msg_permissions, xo6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, xo6.M0(2131752214, "ChannelSubscribers"), true);
                    c5c c5cVar39 = this.c0;
                    String M018 = xo6.M0(2131752389, null);
                    c5c c5cVar40 = this.d0;
                    c5cVar39.o(R.drawable.msg_chats_remove, M018, c5cVar40 != null && c5cVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, xo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(hh2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !hh2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                c5c c5cVar41 = this.a0;
                if (i17 > 0) {
                    c5cVar41.u(xo6.M0(2131748779, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    c5cVar41.u(xo6.M0(2131748779, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        gq3 gq3Var;
        yo3 yo3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof yx1) {
                    yx1 yx1Var = (yx1) fragmentStack.get(i);
                    if (yx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(yx1Var, false);
                        yx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, yx1Var)) {
                            j38.e().j(yx1Var.oa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new qkc(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof qkc)) {
                    qkc qkcVar = (qkc) fragmentStack.get(i);
                    if (qkcVar.e() != null && qkcVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(qkcVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof gq3) && (gq3Var = (gq3) fragmentStack.get(i)) != null && (yo3Var = gq3Var.K3) != null && yo3Var.c()) {
                    gq3Var.K3.a();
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
            this.p0.u(xo6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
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
        this.p0.u(xo6.M0(2131752947, null), xo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull O0 = getMessagesController().O0(this.A0);
        boolean V = hh2.V(this.B0);
        TLRPC.ChatReactions chatReactions = this.P0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = xo6.M0(2131745940, null);
            if (O0 == null || !O0.paid_reactions_available) {
                str = M0;
                this.T.u(xo6.M0(2131745948, null), str, z, R.drawable.msg_reactions2, true);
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
                if (O0 != null && O0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? xo6.M0(2131745940, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? xo6.M0(2131745940, null) : xo6.a0(null, null, 2131745945, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = xo6.M0(2131745947, null);
        }
        str = str2;
        this.T.u(xo6.M0(2131745948, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        TLRPC.Chat chat = this.B0;
        if (chat == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.P.u(xo6.M0(2131746657, null), xo6.M0(2131746647, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (N0 != null) {
            j = N0.send_paid_messages_stars;
        }
        this.P.u(xo6.M0(2131746657, null), djb.j1(false, xo6.a0(null, null, 2131746631, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // l06
    public final void M(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // l06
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
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
    }

    @Override // l06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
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
        final jd2 jd2Var;
        j9c j9cVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        CharSequence j1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        TLRPC.User user;
        final jd2 jd2Var2;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        c5c c5cVar;
        c5c c5cVar2;
        int i6;
        c5c c5cVar3;
        c5c c5cVar4;
        c5c c5cVar5;
        c5c c5cVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        f11 f11Var = new f11(this, context, (byte) 2);
        f11Var.setOnTouchListener(new x72((byte) 1));
        this.fragmentView = f11Var;
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        sga sgaVar = new sga(context, this.x, this.resourceProvider, false);
        this.y = sgaVar;
        sgaVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        f11Var.addView(this.y, mgf.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(xo6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = l8c.X5;
        n9c.h(i8, null, linearLayout2);
        t1Var.addView(this.d, mgf.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, mgf.o(-1, -2));
        byte b2 = 3;
        ge0 ge0Var = new ge0(b2, context, this);
        this.e = ge0Var;
        ge0Var.setRoundRadius(this.J0 ? cn.M(16.0f) : cn.M(32.0f));
        if (this.H0 != null || hh2.d(this.B0)) {
            ge0 ge0Var2 = this.e;
            boolean z4 = xo6.a0;
            frameLayout2.addView(ge0Var2, mgf.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            eb1 eb1Var = new eb1(this, context, paint, b2);
            this.f = eb1Var;
            boolean z5 = xo6.a0;
            frameLayout2.addView(eb1Var, mgf.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(cn.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = xo6.a0;
            frameLayout2.addView(radialProgressView2, mgf.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    xz5 xz5Var = null;
                    byte b4 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle i9 = dg9.i(9, "chatMode");
                            i9.putLong("chat_id", jd2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i9));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j3 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j3 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j3));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = jd2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = jd2Var3.A0;
                            c5c c5cVar7 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j4, c5cVar7 != null && c5cVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b4);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            ge0 ge0Var3 = this.e;
            boolean z7 = xo6.a0;
            frameLayout2.addView(ge0Var3, mgf.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        g14 g14Var2 = new g14(context, f11Var, this);
        this.w = g14Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r22 = 0;
            g14Var2.setHint(xo6.L0(2131752967));
        } else if (this.N0) {
            g14Var2.setHint(xo6.M0(2131751047, "EnterChannelName"));
            r22 = false;
        } else {
            g14Var2.setHint(xo6.M0(2131749061, "GroupName"));
            r22 = false;
        }
        g14 g14Var3 = this.w;
        TLRPC.Chat chat3 = this.B0;
        g14Var3.setEnabled((chat3 != null || hh2.d(chat3)) ? true : r22);
        g14 g14Var4 = this.w;
        g14Var4.setFocusable(g14Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        g14 g14Var5 = this.w;
        boolean z8 = xo6.a0;
        frameLayout2.addView(g14Var5, mgf.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, mgf.o(-1, -2));
        final byte b3 = 12;
        if (this.H0 != null || hh2.d(this.B0)) {
            gd2 gd2Var = new gd2(context);
            this.g0 = gd2Var;
            n9c.Q(gd2Var, l8c.L0(r22), null, n9c.M(l8c.c6));
            this.g0.g(l8c.p6, l8c.o6);
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    xz5 xz5Var = null;
                    byte b4 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i9 = dg9.i(9, "chatMode");
                            i9.putLong("chat_id", jd2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i9));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = jd2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = jd2Var3.A0;
                            c5c c5cVar7 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j4, c5cVar7 != null && c5cVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b4);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, mgf.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        n9c.E(this.I, l8c.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = l8c.A6;
        n9c.X(editTextBoldCursor2, i9, null);
        int i10 = r22;
        this.I.setPadding(i10, i10, i10, cn.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(xo6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || hh2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(j38.d4)});
        this.I.setHint(xo6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        n9c.u(this.I, i9);
        this.I.setCursorSize(cn.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, mgf.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, mgf.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new t6(this, (byte) 8));
        this.I.addTextChangedListener(new hd2());
        qva qvaVar = new qva(context);
        this.K = qvaVar;
        t1Var.addView(qvaVar, mgf.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, mgf.o(-1, -2));
        TLRPC.Chat chat4 = this.B0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull3 = this.C0) == null || chatFull3.can_set_location)) {
                c5c c5cVar7 = new c5c(context);
                this.L = c5cVar7;
                n9c.Q(c5cVar7, l8c.L0(true), n9c.M(i8), n9c.M(l8c.c6));
                this.J.addView(this.L, mgf.o(-1, -2));
                final byte b4 = 16;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        xz5 xz5Var = null;
                        byte b42 = 4;
                        jd2 jd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dg9.i(9, "chatMode");
                                i92.putLong("chat_id", jd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                jd2Var3.presentFragment(new yx1(i92));
                                break;
                            case 1:
                                fd2 fd2Var = jd2Var3.V0;
                                long j32 = jd2Var3.G0;
                                if (!jd2Var3.s.g()) {
                                    TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                    if (a2 == null) {
                                        TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull4 = jd2Var3.C0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", jd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                qk2 qk2Var = new qk2(bundle);
                                qk2Var.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", jd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                qk2 qk2Var2 = new qk2(bundle2);
                                qk2Var2.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var2);
                                break;
                            case 4:
                                jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                break;
                            case 5:
                                jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                break;
                            case 6:
                                jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                break;
                            case 7:
                                jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", jd2Var3.G0);
                                jd2Var3.presentFragment(new ai1(bundle3));
                                break;
                            case 9:
                                jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                break;
                            case 10:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                jd2Var3.u0();
                                break;
                            case 13:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                break;
                            case 14:
                                jd2Var3.p0();
                                break;
                            case 15:
                                jd2 jd2Var4 = this.b;
                                el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(jd2Var3)) {
                                    eq6 eq6Var = new eq6(4);
                                    eq6Var.p0 = -jd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                    jd2Var3.presentFragment(eq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = jd2Var3.A0;
                                c5c c5cVar72 = jd2Var3.L;
                                yd2 yd2Var = new yd2(j4, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                yd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        yd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        yd2Var.k0(false);
                                    }
                                }
                                jd2Var3.presentFragment(yd2Var);
                                break;
                            case 18:
                                yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                yd2Var2.u0 = true;
                                jd2Var3.presentFragment(yd2Var2);
                                break;
                            case 19:
                                long j5 = jd2Var3.A0;
                                te2 te2Var = new te2(null);
                                te2Var.w = new ArrayList();
                                te2Var.S = false;
                                te2Var.T = false;
                                te2Var.I = j5;
                                TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                te2Var.f = N02;
                                te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                te2Var.h = jd2Var3.C0;
                                jd2Var3.presentFragment(te2Var);
                                break;
                            case 20:
                                j09 j09Var = new j09(jd2Var3.A0);
                                j09Var.s = new cd2(jd2Var3, b42);
                                jd2Var3.presentFragment(j09Var);
                                break;
                            case 21:
                                jd2Var3.m0();
                                break;
                            case 22:
                                qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                qo5Var.c = jd2Var3.Q0;
                                qo5Var.p0 = jd2Var3;
                                jd2Var3.presentFragment(qo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", jd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                qk2 qk2Var3 = new qk2(bundle4);
                                qk2Var3.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var3);
                                break;
                            case 24:
                                qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                jd2Var3.presentFragment(qx6Var);
                                break;
                            default:
                                if (!hh2.V(jd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", jd2Var3.A0);
                                    rh2 rh2Var = new rh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                    rh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (rh2Var.a == null) {
                                            rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                        }
                                        rh2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            rh2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            rh2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            rh2Var.w = (byte) 1;
                                        }
                                    }
                                    jd2Var3.presentFragment(rh2Var);
                                    break;
                                } else {
                                    jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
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
                    c5c c5cVar8 = new c5c(context);
                    this.M = c5cVar8;
                    n9c.Q(c5cVar8, l8c.L0(true), n9c.M(i8), n9c.M(l8c.c6));
                    this.J.addView(this.M, mgf.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i11 = userProfilePhoto2.dc_id;
                                                if (i11 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i11;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j4, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (hh2.T(chat5) && hh2.N(this.B0) && yd2.l0(this.B0)) {
                c5c c5cVar9 = new c5c(context);
                this.N = c5cVar9;
                n9c.Q(c5cVar9, l8c.L0(true), n9c.M(i8), n9c.M(l8c.c6));
                this.N.o(R.drawable.msg_link2, xo6.L0(2131752372), true);
                this.J.addView(this.N, mgf.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        xz5 xz5Var = null;
                        byte b42 = 4;
                        jd2 jd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dg9.i(9, "chatMode");
                                i92.putLong("chat_id", jd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                jd2Var3.presentFragment(new yx1(i92));
                                break;
                            case 1:
                                fd2 fd2Var = jd2Var3.V0;
                                long j32 = jd2Var3.G0;
                                if (!jd2Var3.s.g()) {
                                    TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                    if (a2 == null) {
                                        TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", jd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                qk2 qk2Var = new qk2(bundle);
                                qk2Var.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", jd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                qk2 qk2Var2 = new qk2(bundle2);
                                qk2Var2.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var2);
                                break;
                            case 4:
                                jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                break;
                            case 5:
                                jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                break;
                            case 6:
                                jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                break;
                            case 7:
                                jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", jd2Var3.G0);
                                jd2Var3.presentFragment(new ai1(bundle3));
                                break;
                            case 9:
                                jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                break;
                            case 10:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                jd2Var3.u0();
                                break;
                            case 13:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                break;
                            case 14:
                                jd2Var3.p0();
                                break;
                            case 15:
                                jd2 jd2Var4 = this.b;
                                el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(jd2Var3)) {
                                    eq6 eq6Var = new eq6(4);
                                    eq6Var.p0 = -jd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                    jd2Var3.presentFragment(eq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = jd2Var3.A0;
                                c5c c5cVar72 = jd2Var3.L;
                                yd2 yd2Var = new yd2(j4, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                yd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        yd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        yd2Var.k0(false);
                                    }
                                }
                                jd2Var3.presentFragment(yd2Var);
                                break;
                            case 18:
                                yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                yd2Var2.u0 = true;
                                jd2Var3.presentFragment(yd2Var2);
                                break;
                            case 19:
                                long j5 = jd2Var3.A0;
                                te2 te2Var = new te2(null);
                                te2Var.w = new ArrayList();
                                te2Var.S = false;
                                te2Var.T = false;
                                te2Var.I = j5;
                                TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                te2Var.f = N02;
                                te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                te2Var.h = jd2Var3.C0;
                                jd2Var3.presentFragment(te2Var);
                                break;
                            case 20:
                                j09 j09Var = new j09(jd2Var3.A0);
                                j09Var.s = new cd2(jd2Var3, b42);
                                jd2Var3.presentFragment(j09Var);
                                break;
                            case 21:
                                jd2Var3.m0();
                                break;
                            case 22:
                                qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                qo5Var.c = jd2Var3.Q0;
                                qo5Var.p0 = jd2Var3;
                                jd2Var3.presentFragment(qo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", jd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                qk2 qk2Var3 = new qk2(bundle4);
                                qk2Var3.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var3);
                                break;
                            case 24:
                                qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                jd2Var3.presentFragment(qx6Var);
                                break;
                            default:
                                if (!hh2.V(jd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", jd2Var3.A0);
                                    rh2 rh2Var = new rh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                    rh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (rh2Var.a == null) {
                                            rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                        }
                                        rh2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            rh2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            rh2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            rh2Var.w = (byte) 1;
                                        }
                                    }
                                    jd2Var3.presentFragment(rh2Var);
                                    break;
                                } else {
                                    jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (hh2.T(this.B0) && ((this.N0 && hh2.y(1, this.B0)) || (!this.N0 && hh2.y(0, this.B0)))) {
                c5c c5cVar10 = new c5c(context);
                this.O = c5cVar10;
                n9c.Q(c5cVar10, l8c.L0(true), n9c.M(i8), n9c.M(l8c.c6));
                this.J.addView(this.O, mgf.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        xz5 xz5Var = null;
                        byte b42 = 4;
                        jd2 jd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dg9.i(9, "chatMode");
                                i92.putLong("chat_id", jd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                jd2Var3.presentFragment(new yx1(i92));
                                break;
                            case 1:
                                fd2 fd2Var = jd2Var3.V0;
                                long j32 = jd2Var3.G0;
                                if (!jd2Var3.s.g()) {
                                    TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                    if (a2 == null) {
                                        TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", jd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                qk2 qk2Var = new qk2(bundle);
                                qk2Var.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", jd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                qk2 qk2Var2 = new qk2(bundle2);
                                qk2Var2.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var2);
                                break;
                            case 4:
                                jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                break;
                            case 5:
                                jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                break;
                            case 6:
                                jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                break;
                            case 7:
                                jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", jd2Var3.G0);
                                jd2Var3.presentFragment(new ai1(bundle3));
                                break;
                            case 9:
                                jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                break;
                            case 10:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                jd2Var3.u0();
                                break;
                            case 13:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                break;
                            case 14:
                                jd2Var3.p0();
                                break;
                            case 15:
                                jd2 jd2Var4 = this.b;
                                el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(jd2Var3)) {
                                    eq6 eq6Var = new eq6(4);
                                    eq6Var.p0 = -jd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                    jd2Var3.presentFragment(eq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = jd2Var3.A0;
                                c5c c5cVar72 = jd2Var3.L;
                                yd2 yd2Var = new yd2(j4, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                yd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        yd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        yd2Var.k0(false);
                                    }
                                }
                                jd2Var3.presentFragment(yd2Var);
                                break;
                            case 18:
                                yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                yd2Var2.u0 = true;
                                jd2Var3.presentFragment(yd2Var2);
                                break;
                            case 19:
                                long j5 = jd2Var3.A0;
                                te2 te2Var = new te2(null);
                                te2Var.w = new ArrayList();
                                te2Var.S = false;
                                te2Var.T = false;
                                te2Var.I = j5;
                                TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                te2Var.f = N02;
                                te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                te2Var.h = jd2Var3.C0;
                                jd2Var3.presentFragment(te2Var);
                                break;
                            case 20:
                                j09 j09Var = new j09(jd2Var3.A0);
                                j09Var.s = new cd2(jd2Var3, b42);
                                jd2Var3.presentFragment(j09Var);
                                break;
                            case 21:
                                jd2Var3.m0();
                                break;
                            case 22:
                                qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                qo5Var.c = jd2Var3.Q0;
                                qo5Var.p0 = jd2Var3;
                                jd2Var3.presentFragment(qo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", jd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                qk2 qk2Var3 = new qk2(bundle4);
                                qk2Var3.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var3);
                                break;
                            case 24:
                                qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                jd2Var3.presentFragment(qx6Var);
                                break;
                            default:
                                if (!hh2.V(jd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", jd2Var3.A0);
                                    rh2 rh2Var = new rh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                    rh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (rh2Var.a == null) {
                                            rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                        }
                                        rh2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            rh2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            rh2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            rh2Var.w = (byte) 1;
                                        }
                                    }
                                    jd2Var3.presentFragment(rh2Var);
                                    break;
                                } else {
                                    jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (hh2.V(this.B0) && this.N0 && hh2.y(1, this.B0)) {
                c5c c5cVar11 = new c5c(context);
                this.P = c5cVar11;
                n9c.Q(c5cVar11, l8c.L0(true), n9c.M(i8), n9c.M(l8c.c6));
                this.P.s(xo6.L0(2131746657), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, mgf.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        xz5 xz5Var = null;
                        byte b42 = 4;
                        jd2 jd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dg9.i(9, "chatMode");
                                i92.putLong("chat_id", jd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                jd2Var3.presentFragment(new yx1(i92));
                                break;
                            case 1:
                                fd2 fd2Var = jd2Var3.V0;
                                long j32 = jd2Var3.G0;
                                if (!jd2Var3.s.g()) {
                                    TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                    if (a2 == null) {
                                        TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", jd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                qk2 qk2Var = new qk2(bundle);
                                qk2Var.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", jd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                qk2 qk2Var2 = new qk2(bundle2);
                                qk2Var2.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var2);
                                break;
                            case 4:
                                jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                break;
                            case 5:
                                jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                break;
                            case 6:
                                jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                break;
                            case 7:
                                jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", jd2Var3.G0);
                                jd2Var3.presentFragment(new ai1(bundle3));
                                break;
                            case 9:
                                jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                break;
                            case 10:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                jd2Var3.u0();
                                break;
                            case 13:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                break;
                            case 14:
                                jd2Var3.p0();
                                break;
                            case 15:
                                jd2 jd2Var4 = this.b;
                                el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(jd2Var3)) {
                                    eq6 eq6Var = new eq6(4);
                                    eq6Var.p0 = -jd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                    jd2Var3.presentFragment(eq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = jd2Var3.A0;
                                c5c c5cVar72 = jd2Var3.L;
                                yd2 yd2Var = new yd2(j4, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                yd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        yd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        yd2Var.k0(false);
                                    }
                                }
                                jd2Var3.presentFragment(yd2Var);
                                break;
                            case 18:
                                yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                yd2Var2.u0 = true;
                                jd2Var3.presentFragment(yd2Var2);
                                break;
                            case 19:
                                long j5 = jd2Var3.A0;
                                te2 te2Var = new te2(null);
                                te2Var.w = new ArrayList();
                                te2Var.S = false;
                                te2Var.T = false;
                                te2Var.I = j5;
                                TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                te2Var.f = N02;
                                te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                te2Var.h = jd2Var3.C0;
                                jd2Var3.presentFragment(te2Var);
                                break;
                            case 20:
                                j09 j09Var = new j09(jd2Var3.A0);
                                j09Var.s = new cd2(jd2Var3, b42);
                                jd2Var3.presentFragment(j09Var);
                                break;
                            case 21:
                                jd2Var3.m0();
                                break;
                            case 22:
                                qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                qo5Var.c = jd2Var3.Q0;
                                qo5Var.p0 = jd2Var3;
                                jd2Var3.presentFragment(qo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", jd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                qk2 qk2Var3 = new qk2(bundle4);
                                qk2Var3.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var3);
                                break;
                            case 24:
                                qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                jd2Var3.presentFragment(qx6Var);
                                break;
                            default:
                                if (!hh2.V(jd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", jd2Var3.A0);
                                    rh2 rh2Var = new rh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                    rh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (rh2Var.a == null) {
                                            rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                        }
                                        rh2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            rh2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            rh2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            rh2Var.w = (byte) 1;
                                        }
                                    }
                                    jd2Var3.presentFragment(rh2Var);
                                    break;
                                } else {
                                    jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (hh2.V(this.B0) && hh2.d(this.B0)) {
                i = i8;
                i2 = -2;
                hk8 hk8Var = new hk8(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = hk8Var;
                n9c.Q(hk8Var, l8c.L0(true), n9c.M(i), n9c.M(l8c.c6));
                this.J.addView(this.Q, mgf.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: wc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        xz5 xz5Var = null;
                        byte b42 = 4;
                        jd2 jd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dg9.i(9, "chatMode");
                                i92.putLong("chat_id", jd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                jd2Var3.presentFragment(new yx1(i92));
                                break;
                            case 1:
                                fd2 fd2Var = jd2Var3.V0;
                                long j32 = jd2Var3.G0;
                                if (!jd2Var3.s.g()) {
                                    TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                    if (a2 == null) {
                                        TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", jd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                qk2 qk2Var = new qk2(bundle);
                                qk2Var.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", jd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                qk2 qk2Var2 = new qk2(bundle2);
                                qk2Var2.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var2);
                                break;
                            case 4:
                                jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                break;
                            case 5:
                                jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                break;
                            case 6:
                                jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                break;
                            case 7:
                                jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", jd2Var3.G0);
                                jd2Var3.presentFragment(new ai1(bundle3));
                                break;
                            case 9:
                                jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                break;
                            case 10:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                jd2Var3.u0();
                                break;
                            case 13:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                break;
                            case 14:
                                jd2Var3.p0();
                                break;
                            case 15:
                                jd2 jd2Var4 = this.b;
                                el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(jd2Var3)) {
                                    eq6 eq6Var = new eq6(4);
                                    eq6Var.p0 = -jd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                    jd2Var3.presentFragment(eq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = jd2Var3.A0;
                                c5c c5cVar72 = jd2Var3.L;
                                yd2 yd2Var = new yd2(j4, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                yd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        yd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        yd2Var.k0(false);
                                    }
                                }
                                jd2Var3.presentFragment(yd2Var);
                                break;
                            case 18:
                                yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                yd2Var2.u0 = true;
                                jd2Var3.presentFragment(yd2Var2);
                                break;
                            case 19:
                                long j5 = jd2Var3.A0;
                                te2 te2Var = new te2(null);
                                te2Var.w = new ArrayList();
                                te2Var.S = false;
                                te2Var.T = false;
                                te2Var.I = j5;
                                TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                te2Var.f = N02;
                                te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                te2Var.h = jd2Var3.C0;
                                jd2Var3.presentFragment(te2Var);
                                break;
                            case 20:
                                j09 j09Var = new j09(jd2Var3.A0);
                                j09Var.s = new cd2(jd2Var3, b42);
                                jd2Var3.presentFragment(j09Var);
                                break;
                            case 21:
                                jd2Var3.m0();
                                break;
                            case 22:
                                qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                qo5Var.c = jd2Var3.Q0;
                                qo5Var.p0 = jd2Var3;
                                jd2Var3.presentFragment(qo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", jd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                qk2 qk2Var3 = new qk2(bundle4);
                                qk2Var3.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var3);
                                break;
                            case 24:
                                qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                jd2Var3.presentFragment(qx6Var);
                                break;
                            default:
                                if (!hh2.V(jd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", jd2Var3.A0);
                                    rh2 rh2Var = new rh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                    rh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (rh2Var.a == null) {
                                            rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                        }
                                        rh2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            rh2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            rh2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            rh2Var.w = (byte) 1;
                                        }
                                    }
                                    jd2Var3.presentFragment(rh2Var);
                                    break;
                                } else {
                                    jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!hh2.V(this.B0) || hh2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                jd2Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                c5c c5cVar12 = new c5c(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = c5cVar12;
                n9c.Q(c5cVar12, l8c.L0(true), n9c.M(i), n9c.M(l8c.c6));
                this.R.n(R.drawable.msg_translate, xo6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().H0().a(j4, new kyc(this) { // from class: xc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = this;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b11 = b10;
                        jd2 jd2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    jd2Var3.R.getCheckBox().setIcon(tL_premium_boostsStatus.level < jd2Var3.getMessagesController().r4.j2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                jd2Var3.Q0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, mgf.o(-1, i2));
                frameLayout = frameLayout2;
                jd2Var = this;
                this.R.setOnClickListener(new yh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!jd2Var.N0 && hh2.w(2, jd2Var.B0) && (hh2.T(jd2Var.B0) || jd2Var.B0.creator)) {
                c5c c5cVar13 = new c5c(context3);
                jd2Var.S = c5cVar13;
                n9c.Q(c5cVar13, l8c.L0(true), n9c.M(i), n9c.M(l8c.c6));
                jd2Var.J.addView(jd2Var.S, mgf.o(-1, i2));
                jd2Var.S.setOnClickListener(new ve1((Object) jd2Var, (Object) context3, (byte) 15));
            }
            if (hh2.n0(jd2Var.B0) && hh2.N(jd2Var.B0) && !hh2.Y(jd2Var.B0)) {
                final byte b11 = 1;
                pq7.v1(jd2Var.currentAccount).H0().a(-jd2Var.B0.id, new kyc(jd2Var) { // from class: xc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = jd2Var;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b112 = b11;
                        jd2 jd2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    jd2Var3.R.getCheckBox().setIcon(tL_premium_boostsStatus.level < jd2Var3.getMessagesController().r4.j2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                jd2Var3.Q0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                hk8 hk8Var2 = new hk8(jd2Var.currentAccount, -jd2Var.B0.id, jd2Var.getResourceProvider(), context3);
                jd2Var.Q = hk8Var2;
                n9c.Q(hk8Var2, l8c.L0(true), n9c.M(i), n9c.M(l8c.c6));
                jd2Var.J.addView(jd2Var.Q, mgf.o(-1, i2));
                final byte b12 = 22;
                jd2Var.Q.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = jd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        xz5 xz5Var = null;
                        byte b42 = 4;
                        jd2 jd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dg9.i(9, "chatMode");
                                i92.putLong("chat_id", jd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                jd2Var3.presentFragment(new yx1(i92));
                                break;
                            case 1:
                                fd2 fd2Var = jd2Var3.V0;
                                long j32 = jd2Var3.G0;
                                if (!jd2Var3.s.g()) {
                                    TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                    if (a2 == null) {
                                        TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, jd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", jd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                qk2 qk2Var = new qk2(bundle);
                                qk2Var.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", jd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                qk2 qk2Var2 = new qk2(bundle2);
                                qk2Var2.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var2);
                                break;
                            case 4:
                                jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                break;
                            case 5:
                                jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                break;
                            case 6:
                                jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                break;
                            case 7:
                                jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", jd2Var3.G0);
                                jd2Var3.presentFragment(new ai1(bundle3));
                                break;
                            case 9:
                                jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                break;
                            case 10:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                jd2Var3.u0();
                                break;
                            case 13:
                                m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                break;
                            case 14:
                                jd2Var3.p0();
                                break;
                            case 15:
                                jd2 jd2Var4 = this.b;
                                el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(jd2Var3)) {
                                    eq6 eq6Var = new eq6(4);
                                    eq6Var.p0 = -jd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                    jd2Var3.presentFragment(eq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = jd2Var3.A0;
                                c5c c5cVar72 = jd2Var3.L;
                                yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                yd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        yd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        yd2Var.k0(false);
                                    }
                                }
                                jd2Var3.presentFragment(yd2Var);
                                break;
                            case 18:
                                yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                yd2Var2.u0 = true;
                                jd2Var3.presentFragment(yd2Var2);
                                break;
                            case 19:
                                long j5 = jd2Var3.A0;
                                te2 te2Var = new te2(null);
                                te2Var.w = new ArrayList();
                                te2Var.S = false;
                                te2Var.T = false;
                                te2Var.I = j5;
                                TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                te2Var.f = N02;
                                te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                te2Var.h = jd2Var3.C0;
                                jd2Var3.presentFragment(te2Var);
                                break;
                            case 20:
                                j09 j09Var = new j09(jd2Var3.A0);
                                j09Var.s = new cd2(jd2Var3, b42);
                                jd2Var3.presentFragment(j09Var);
                                break;
                            case 21:
                                jd2Var3.m0();
                                break;
                            case 22:
                                qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                qo5Var.c = jd2Var3.Q0;
                                qo5Var.p0 = jd2Var3;
                                jd2Var3.presentFragment(qo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", jd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                qk2 qk2Var3 = new qk2(bundle4);
                                qk2Var3.J0(jd2Var3.C0);
                                jd2Var3.presentFragment(qk2Var3);
                                break;
                            case 24:
                                qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                jd2Var3.presentFragment(qx6Var);
                                break;
                            default:
                                if (!hh2.V(jd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", jd2Var3.A0);
                                    rh2 rh2Var = new rh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                    rh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (rh2Var.a == null) {
                                            rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                        }
                                        rh2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            rh2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            rh2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            rh2Var.w = (byte) 1;
                                        }
                                    }
                                    jd2Var3.presentFragment(rh2Var);
                                    break;
                                } else {
                                    jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (jd2Var.N0 || !jd2Var.B0.creator) {
                context2 = context;
            } else {
                c5c c5cVar14 = new c5c(23, null, context, false, true);
                context2 = context;
                jd2Var.V = c5cVar14;
                n9c.Q(c5cVar14, l8c.L0(true), n9c.M(i), n9c.M(l8c.c6));
                jd2Var.V.n(R.drawable.msg_topics, xo6.L0(2131752206), jd2Var.J0);
                jd2Var.V.getCheckBox().setIcon(jd2Var.K0 ? 0 : R.drawable.permission_locked);
                jd2Var.J.addView(jd2Var.V, mgf.c(-2.0f, -1));
                jd2Var.V.setOnClickListener(new ve1((Object) jd2Var, (Object) frameLayout, (byte) 16));
            }
            jd2Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            jd2Var = this;
        }
        jd2Var.simpleActionBar.E();
        if (jd2Var.H0 == null && !hh2.d(jd2Var.B0) && jd2Var.S == null) {
            j9cVar = null;
        } else {
            j9cVar = null;
            jd2Var.a = jd2Var.simpleActionBar.D(1, xo6.L0(2131745505), null, null);
        }
        if (jd2Var.L == null && jd2Var.S == null && jd2Var.M == null && jd2Var.N == null && jd2Var.O == null && jd2Var.V == null) {
            i3 = -1;
        } else {
            s5c s5cVar = new s5c(12, jd2Var.resourceProvider, context2);
            jd2Var.U = s5cVar;
            if (jd2Var.V != null) {
                s5cVar.setText(xo6.L0(2131750506));
            } else {
                s5cVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(jd2Var.U, mgf.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        jd2Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(jd2Var.W, mgf.o(i3, i2));
        if (jd2Var.B0 != null) {
            c5c c5cVar15 = new c5c(context2);
            jd2Var.c0 = c5cVar15;
            l4a L0 = l8c.L0(false);
            int i11 = l8c.c6;
            n9c.Q(c5cVar15, L0, j9cVar, n9c.M(i11));
            c5c c5cVar16 = jd2Var.c0;
            if (!hh2.T(jd2Var.B0)) {
                TLRPC.Chat chat6 = jd2Var.B0;
                if (!chat6.creator && (!hh2.N(chat6) || !hh2.d(jd2Var.B0))) {
                    i5 = 8;
                    c5cVar16.setVisibility(i5);
                    final byte b13 = 23;
                    jd2Var.c0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    c5c c5cVar17 = new c5c(context2);
                    jd2Var.a0 = c5cVar17;
                    n9c.Q(c5cVar17, l8c.L0(false), j9cVar, n9c.M(i11));
                    final byte b14 = 24;
                    jd2Var.a0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    c5c c5cVar18 = new c5c(context2);
                    jd2Var.T = c5cVar18;
                    n9c.Q(c5cVar18, l8c.L0(false), j9cVar, n9c.M(i11));
                    final byte b15 = 25;
                    jd2Var.T.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (hh2.y(28, jd2Var.B0)) {
                        z3 = false;
                    } else {
                        c5c c5cVar19 = new c5c(context2);
                        jd2Var.j0 = c5cVar19;
                        z3 = false;
                        n9c.Q(c5cVar19, l8c.L0(false), j9cVar, n9c.M(i11));
                        c5c c5cVar20 = jd2Var.j0;
                        final boolean z9 = false ? 1 : 0;
                        c5cVar20.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                            public final /* synthetic */ jd2 b;

                            {
                                this.b = jd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z9;
                                xz5 xz5Var = null;
                                byte b42 = 4;
                                jd2 jd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dg9.i(9, "chatMode");
                                        i92.putLong("chat_id", jd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                        jd2Var3.presentFragment(new yx1(i92));
                                        break;
                                    case 1:
                                        fd2 fd2Var = jd2Var3.V0;
                                        long j32 = jd2Var3.G0;
                                        if (!jd2Var3.s.g()) {
                                            TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                            if (a2 == null) {
                                                TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", jd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        qk2 qk2Var = new qk2(bundle);
                                        qk2Var.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", jd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        qk2 qk2Var2 = new qk2(bundle2);
                                        qk2Var2.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var2);
                                        break;
                                    case 4:
                                        jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                        break;
                                    case 5:
                                        jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                        break;
                                    case 6:
                                        jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                        break;
                                    case 7:
                                        jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", jd2Var3.G0);
                                        jd2Var3.presentFragment(new ai1(bundle3));
                                        break;
                                    case 9:
                                        jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                        break;
                                    case 10:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        jd2Var3.u0();
                                        break;
                                    case 13:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                        break;
                                    case 14:
                                        jd2Var3.p0();
                                        break;
                                    case 15:
                                        jd2 jd2Var4 = this.b;
                                        el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(jd2Var3)) {
                                            eq6 eq6Var = new eq6(4);
                                            eq6Var.p0 = -jd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                            jd2Var3.presentFragment(eq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = jd2Var3.A0;
                                        c5c c5cVar72 = jd2Var3.L;
                                        yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                        yd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                yd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                yd2Var.k0(false);
                                            }
                                        }
                                        jd2Var3.presentFragment(yd2Var);
                                        break;
                                    case 18:
                                        yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                        yd2Var2.u0 = true;
                                        jd2Var3.presentFragment(yd2Var2);
                                        break;
                                    case 19:
                                        long j5 = jd2Var3.A0;
                                        te2 te2Var = new te2(null);
                                        te2Var.w = new ArrayList();
                                        te2Var.S = false;
                                        te2Var.T = false;
                                        te2Var.I = j5;
                                        TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                        te2Var.f = N02;
                                        te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                        te2Var.h = jd2Var3.C0;
                                        jd2Var3.presentFragment(te2Var);
                                        break;
                                    case 20:
                                        j09 j09Var = new j09(jd2Var3.A0);
                                        j09Var.s = new cd2(jd2Var3, b42);
                                        jd2Var3.presentFragment(j09Var);
                                        break;
                                    case 21:
                                        jd2Var3.m0();
                                        break;
                                    case 22:
                                        qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                        qo5Var.c = jd2Var3.Q0;
                                        qo5Var.p0 = jd2Var3;
                                        jd2Var3.presentFragment(qo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", jd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                        qk2 qk2Var3 = new qk2(bundle4);
                                        qk2Var3.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var3);
                                        break;
                                    case 24:
                                        qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                        qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        jd2Var3.presentFragment(qx6Var);
                                        break;
                                    default:
                                        if (!hh2.V(jd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", jd2Var3.A0);
                                            rh2 rh2Var = new rh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                            rh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (rh2Var.a == null) {
                                                    rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                                }
                                                rh2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    rh2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    rh2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    rh2Var.w = (byte) 1;
                                                }
                                            }
                                            jd2Var3.presentFragment(rh2Var);
                                            break;
                                        } else {
                                            jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        jd2Var.k0();
                    }
                    c5c c5cVar21 = new c5c(context2);
                    jd2Var.b0 = c5cVar21;
                    n9c.Q(c5cVar21, l8c.L0(z3), j9cVar, n9c.M(i11));
                    final byte b16 = 2;
                    jd2Var.b0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    c5c c5cVar22 = new c5c(context2);
                    jd2Var.Y = c5cVar22;
                    n9c.Q(c5cVar22, l8c.L0(z3), j9cVar, n9c.M(i11));
                    final byte b17 = 3;
                    jd2Var.Y.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!hh2.V(jd2Var.B0)) {
                        c5c c5cVar23 = new c5c(context2);
                        jd2Var.Z = c5cVar23;
                        n9c.Q(c5cVar23, l8c.L0(false), j9cVar, n9c.M(i11));
                        final byte b18 = 4;
                        jd2Var.Z.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                            public final /* synthetic */ jd2 b;

                            {
                                this.b = jd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                xz5 xz5Var = null;
                                byte b42 = 4;
                                jd2 jd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dg9.i(9, "chatMode");
                                        i92.putLong("chat_id", jd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                        jd2Var3.presentFragment(new yx1(i92));
                                        break;
                                    case 1:
                                        fd2 fd2Var = jd2Var3.V0;
                                        long j32 = jd2Var3.G0;
                                        if (!jd2Var3.s.g()) {
                                            TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                            if (a2 == null) {
                                                TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", jd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        qk2 qk2Var = new qk2(bundle);
                                        qk2Var.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", jd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        qk2 qk2Var2 = new qk2(bundle2);
                                        qk2Var2.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var2);
                                        break;
                                    case 4:
                                        jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                        break;
                                    case 5:
                                        jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                        break;
                                    case 6:
                                        jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                        break;
                                    case 7:
                                        jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", jd2Var3.G0);
                                        jd2Var3.presentFragment(new ai1(bundle3));
                                        break;
                                    case 9:
                                        jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                        break;
                                    case 10:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        jd2Var3.u0();
                                        break;
                                    case 13:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                        break;
                                    case 14:
                                        jd2Var3.p0();
                                        break;
                                    case 15:
                                        jd2 jd2Var4 = this.b;
                                        el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(jd2Var3)) {
                                            eq6 eq6Var = new eq6(4);
                                            eq6Var.p0 = -jd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                            jd2Var3.presentFragment(eq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = jd2Var3.A0;
                                        c5c c5cVar72 = jd2Var3.L;
                                        yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                        yd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                yd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                yd2Var.k0(false);
                                            }
                                        }
                                        jd2Var3.presentFragment(yd2Var);
                                        break;
                                    case 18:
                                        yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                        yd2Var2.u0 = true;
                                        jd2Var3.presentFragment(yd2Var2);
                                        break;
                                    case 19:
                                        long j5 = jd2Var3.A0;
                                        te2 te2Var = new te2(null);
                                        te2Var.w = new ArrayList();
                                        te2Var.S = false;
                                        te2Var.T = false;
                                        te2Var.I = j5;
                                        TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                        te2Var.f = N02;
                                        te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                        te2Var.h = jd2Var3.C0;
                                        jd2Var3.presentFragment(te2Var);
                                        break;
                                    case 20:
                                        j09 j09Var = new j09(jd2Var3.A0);
                                        j09Var.s = new cd2(jd2Var3, b42);
                                        jd2Var3.presentFragment(j09Var);
                                        break;
                                    case 21:
                                        jd2Var3.m0();
                                        break;
                                    case 22:
                                        qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                        qo5Var.c = jd2Var3.Q0;
                                        qo5Var.p0 = jd2Var3;
                                        jd2Var3.presentFragment(qo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", jd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                        qk2 qk2Var3 = new qk2(bundle4);
                                        qk2Var3.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var3);
                                        break;
                                    case 24:
                                        qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                        qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        jd2Var3.presentFragment(qx6Var);
                                        break;
                                    default:
                                        if (!hh2.V(jd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", jd2Var3.A0);
                                            rh2 rh2Var = new rh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                            rh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (rh2Var.a == null) {
                                                    rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                                }
                                                rh2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    rh2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    rh2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    rh2Var.w = (byte) 1;
                                                }
                                            }
                                            jd2Var3.presentFragment(rh2Var);
                                            break;
                                        } else {
                                            jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    c5c c5cVar24 = new c5c(context2);
                    jd2Var.e0 = c5cVar24;
                    c5cVar24.o(R.drawable.menu_feature_premium, i0(xo6.L0(2131752408)), false);
                    n9c.Q(jd2Var.e0, l8c.L0(false), j9cVar, n9c.M(i11));
                    final byte b19 = 5;
                    jd2Var.e0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j5 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j5;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    jd2Var.e0.setVisibility(8);
                    if (!hh2.T(jd2Var.B0) || jd2Var.B0.gigagroup) {
                        c5c c5cVar25 = new c5c(context2);
                        jd2Var.d0 = c5cVar25;
                        c5cVar25.o(R.drawable.msg_log, xo6.L0(2131751002), false);
                        n9c.Q(jd2Var.d0, l8c.L0(false), j9cVar, n9c.M(i11));
                        final byte b20 = 6;
                        jd2Var.d0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                            public final /* synthetic */ jd2 b;

                            {
                                this.b = jd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                xz5 xz5Var = null;
                                byte b42 = 4;
                                jd2 jd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dg9.i(9, "chatMode");
                                        i92.putLong("chat_id", jd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                        jd2Var3.presentFragment(new yx1(i92));
                                        break;
                                    case 1:
                                        fd2 fd2Var = jd2Var3.V0;
                                        long j32 = jd2Var3.G0;
                                        if (!jd2Var3.s.g()) {
                                            TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                            if (a2 == null) {
                                                TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", jd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        qk2 qk2Var = new qk2(bundle);
                                        qk2Var.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", jd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        qk2 qk2Var2 = new qk2(bundle2);
                                        qk2Var2.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var2);
                                        break;
                                    case 4:
                                        jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                        break;
                                    case 5:
                                        jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                        break;
                                    case 6:
                                        jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                        break;
                                    case 7:
                                        jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", jd2Var3.G0);
                                        jd2Var3.presentFragment(new ai1(bundle3));
                                        break;
                                    case 9:
                                        jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                        break;
                                    case 10:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        jd2Var3.u0();
                                        break;
                                    case 13:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                        break;
                                    case 14:
                                        jd2Var3.p0();
                                        break;
                                    case 15:
                                        jd2 jd2Var4 = this.b;
                                        el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(jd2Var3)) {
                                            eq6 eq6Var = new eq6(4);
                                            eq6Var.p0 = -jd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                            jd2Var3.presentFragment(eq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = jd2Var3.A0;
                                        c5c c5cVar72 = jd2Var3.L;
                                        yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                        yd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                yd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                yd2Var.k0(false);
                                            }
                                        }
                                        jd2Var3.presentFragment(yd2Var);
                                        break;
                                    case 18:
                                        yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                        yd2Var2.u0 = true;
                                        jd2Var3.presentFragment(yd2Var2);
                                        break;
                                    case 19:
                                        long j5 = jd2Var3.A0;
                                        te2 te2Var = new te2(null);
                                        te2Var.w = new ArrayList();
                                        te2Var.S = false;
                                        te2Var.T = false;
                                        te2Var.I = j5;
                                        TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                        te2Var.f = N02;
                                        te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                        te2Var.h = jd2Var3.C0;
                                        jd2Var3.presentFragment(te2Var);
                                        break;
                                    case 20:
                                        j09 j09Var = new j09(jd2Var3.A0);
                                        j09Var.s = new cd2(jd2Var3, b42);
                                        jd2Var3.presentFragment(j09Var);
                                        break;
                                    case 21:
                                        jd2Var3.m0();
                                        break;
                                    case 22:
                                        qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                        qo5Var.c = jd2Var3.Q0;
                                        qo5Var.p0 = jd2Var3;
                                        jd2Var3.presentFragment(qo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", jd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                        qk2 qk2Var3 = new qk2(bundle4);
                                        qk2Var3.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var3);
                                        break;
                                    case 24:
                                        qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                        qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        jd2Var3.presentFragment(qx6Var);
                                        break;
                                    default:
                                        if (!hh2.V(jd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", jd2Var3.A0);
                                            rh2 rh2Var = new rh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                            rh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (rh2Var.a == null) {
                                                    rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                                }
                                                rh2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    rh2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    rh2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    rh2Var.w = (byte) 1;
                                                }
                                            }
                                            jd2Var3.presentFragment(rh2Var);
                                            break;
                                        } else {
                                            jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (hh2.R(jd2Var.B0)) {
                        c5c c5cVar26 = new c5c(context2);
                        jd2Var.f0 = c5cVar26;
                        c5cVar26.o(R.drawable.msg_stats, xo6.L0(2131744341), true);
                        n9c.Q(jd2Var.f0, l8c.L0(false), j9cVar, n9c.M(i11));
                        final byte b21 = 7;
                        jd2Var.f0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                            public final /* synthetic */ jd2 b;

                            {
                                this.b = jd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                xz5 xz5Var = null;
                                byte b42 = 4;
                                jd2 jd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dg9.i(9, "chatMode");
                                        i92.putLong("chat_id", jd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                        jd2Var3.presentFragment(new yx1(i92));
                                        break;
                                    case 1:
                                        fd2 fd2Var = jd2Var3.V0;
                                        long j32 = jd2Var3.G0;
                                        if (!jd2Var3.s.g()) {
                                            TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                            if (a2 == null) {
                                                TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, jd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", jd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        qk2 qk2Var = new qk2(bundle);
                                        qk2Var.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", jd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        qk2 qk2Var2 = new qk2(bundle2);
                                        qk2Var2.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var2);
                                        break;
                                    case 4:
                                        jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                        break;
                                    case 5:
                                        jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                        break;
                                    case 6:
                                        jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                        break;
                                    case 7:
                                        jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", jd2Var3.G0);
                                        jd2Var3.presentFragment(new ai1(bundle3));
                                        break;
                                    case 9:
                                        jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                        break;
                                    case 10:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        jd2Var3.u0();
                                        break;
                                    case 13:
                                        m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                        break;
                                    case 14:
                                        jd2Var3.p0();
                                        break;
                                    case 15:
                                        jd2 jd2Var4 = this.b;
                                        el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(jd2Var3)) {
                                            eq6 eq6Var = new eq6(4);
                                            eq6Var.p0 = -jd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                            jd2Var3.presentFragment(eq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = jd2Var3.A0;
                                        c5c c5cVar72 = jd2Var3.L;
                                        yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                        yd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                yd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                yd2Var.k0(false);
                                            }
                                        }
                                        jd2Var3.presentFragment(yd2Var);
                                        break;
                                    case 18:
                                        yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                        yd2Var2.u0 = true;
                                        jd2Var3.presentFragment(yd2Var2);
                                        break;
                                    case 19:
                                        long j5 = jd2Var3.A0;
                                        te2 te2Var = new te2(null);
                                        te2Var.w = new ArrayList();
                                        te2Var.S = false;
                                        te2Var.T = false;
                                        te2Var.I = j5;
                                        TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                                        te2Var.f = N02;
                                        te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                        te2Var.h = jd2Var3.C0;
                                        jd2Var3.presentFragment(te2Var);
                                        break;
                                    case 20:
                                        j09 j09Var = new j09(jd2Var3.A0);
                                        j09Var.s = new cd2(jd2Var3, b42);
                                        jd2Var3.presentFragment(j09Var);
                                        break;
                                    case 21:
                                        jd2Var3.m0();
                                        break;
                                    case 22:
                                        qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                        qo5Var.c = jd2Var3.Q0;
                                        qo5Var.p0 = jd2Var3;
                                        jd2Var3.presentFragment(qo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", jd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                        qk2 qk2Var3 = new qk2(bundle4);
                                        qk2Var3.J0(jd2Var3.C0);
                                        jd2Var3.presentFragment(qk2Var3);
                                        break;
                                    case 24:
                                        qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                        qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        jd2Var3.presentFragment(qx6Var);
                                        break;
                                    default:
                                        if (!hh2.V(jd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", jd2Var3.A0);
                                            rh2 rh2Var = new rh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                            rh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (rh2Var.a == null) {
                                                    rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                                }
                                                rh2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    rh2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    rh2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    rh2Var.w = (byte) 1;
                                                }
                                            }
                                            jd2Var3.presentFragment(rh2Var);
                                            break;
                                        } else {
                                            jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    jd2Var.W.addView(jd2Var.T, mgf.o(-1, i2));
                    c5cVar = jd2Var.j0;
                    if (c5cVar != null) {
                        jd2Var.W.addView(c5cVar, mgf.o(-1, i2));
                    }
                    if (!jd2Var.N0 && !jd2Var.B0.gigagroup) {
                        jd2Var.W.addView(jd2Var.c0, mgf.o(-1, i2));
                    }
                    if (!jd2Var.N0) {
                        jd2Var.W.addView(jd2Var.a0, mgf.o(-1, i2));
                    }
                    jd2Var.W.addView(jd2Var.b0, mgf.o(-1, i2));
                    jd2Var.W.addView(jd2Var.Y, mgf.o(-1, i2));
                    c5cVar2 = jd2Var.Z;
                    if (c5cVar2 != null && (chatFull2 = jd2Var.C0) != null && chatFull2.requests_pending > 0) {
                        jd2Var.W.addView(c5cVar2, mgf.o(-1, i2));
                    }
                    if (jd2Var.N0) {
                        jd2Var.W.addView(jd2Var.a0, mgf.o(-1, i2));
                    }
                    if (!jd2Var.N0 || jd2Var.B0.gigagroup) {
                        i6 = -1;
                        jd2Var.W.addView(jd2Var.c0, mgf.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    c5cVar3 = jd2Var.f0;
                    if (c5cVar3 != null) {
                        jd2Var.W.addView(c5cVar3, mgf.o(i6, i2));
                    }
                    c5cVar4 = jd2Var.d0;
                    if (c5cVar4 != null) {
                        jd2Var.W.addView(c5cVar4, mgf.o(i6, i2));
                    }
                    c5cVar5 = jd2Var.e0;
                    if (c5cVar5 != null) {
                        jd2Var.W.addView(c5cVar5, mgf.o(i6, i2));
                    }
                    if (jd2Var.e0 != null && jd2Var.getMessagesController().r4.R2.f() && hh2.V(jd2Var.B0)) {
                        jd2Var.e0.setVisibility(0);
                    }
                    c5cVar6 = jd2Var.d0;
                    if (c5cVar6 != null) {
                        c5c c5cVar27 = jd2Var.e0;
                        c5cVar6.setNeedDivider(c5cVar27 != null && c5cVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            c5cVar16.setVisibility(i5);
            final byte b132 = 23;
            jd2Var.c0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            c5c c5cVar172 = new c5c(context2);
            jd2Var.a0 = c5cVar172;
            n9c.Q(c5cVar172, l8c.L0(false), j9cVar, n9c.M(i11));
            final byte b142 = 24;
            jd2Var.a0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            c5c c5cVar182 = new c5c(context2);
            jd2Var.T = c5cVar182;
            n9c.Q(c5cVar182, l8c.L0(false), j9cVar, n9c.M(i11));
            final byte b152 = 25;
            jd2Var.T.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (hh2.y(28, jd2Var.B0)) {
            }
            c5c c5cVar212 = new c5c(context2);
            jd2Var.b0 = c5cVar212;
            n9c.Q(c5cVar212, l8c.L0(z3), j9cVar, n9c.M(i11));
            final byte b162 = 2;
            jd2Var.b0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            c5c c5cVar222 = new c5c(context2);
            jd2Var.Y = c5cVar222;
            n9c.Q(c5cVar222, l8c.L0(z3), j9cVar, n9c.M(i11));
            final byte b172 = 3;
            jd2Var.Y.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!hh2.V(jd2Var.B0)) {
            }
            c5c c5cVar242 = new c5c(context2);
            jd2Var.e0 = c5cVar242;
            c5cVar242.o(R.drawable.menu_feature_premium, i0(xo6.L0(2131752408)), false);
            n9c.Q(jd2Var.e0, l8c.L0(false), j9cVar, n9c.M(i11));
            final byte b192 = 5;
            jd2Var.e0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            jd2Var.e0.setVisibility(8);
            if (!hh2.T(jd2Var.B0)) {
            }
            c5c c5cVar252 = new c5c(context2);
            jd2Var.d0 = c5cVar252;
            c5cVar252.o(R.drawable.msg_log, xo6.L0(2131751002), false);
            n9c.Q(jd2Var.d0, l8c.L0(false), j9cVar, n9c.M(i11));
            final byte b202 = 6;
            jd2Var.d0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (hh2.R(jd2Var.B0)) {
            }
            jd2Var.W.addView(jd2Var.T, mgf.o(-1, i2));
            c5cVar = jd2Var.j0;
            if (c5cVar != null) {
            }
            if (!jd2Var.N0) {
                jd2Var.W.addView(jd2Var.c0, mgf.o(-1, i2));
            }
            if (!jd2Var.N0) {
            }
            jd2Var.W.addView(jd2Var.b0, mgf.o(-1, i2));
            jd2Var.W.addView(jd2Var.Y, mgf.o(-1, i2));
            c5cVar2 = jd2Var.Z;
            if (c5cVar2 != null) {
                jd2Var.W.addView(c5cVar2, mgf.o(-1, i2));
            }
            if (jd2Var.N0) {
            }
            if (jd2Var.N0) {
            }
            i6 = -1;
            jd2Var.W.addView(jd2Var.c0, mgf.o(-1, i2));
            c5cVar3 = jd2Var.f0;
            if (c5cVar3 != null) {
            }
            c5cVar4 = jd2Var.d0;
            if (c5cVar4 != null) {
            }
            c5cVar5 = jd2Var.e0;
            if (c5cVar5 != null) {
            }
            if (jd2Var.e0 != null) {
                jd2Var.e0.setVisibility(0);
            }
            c5cVar6 = jd2Var.d0;
            if (c5cVar6 != null) {
            }
        }
        if (jd2Var.H0 != null) {
            c5c c5cVar28 = new c5c(context2);
            jd2Var.p0 = c5cVar28;
            l4a L02 = l8c.L0(false);
            int i12 = l8c.c6;
            n9c.Q(c5cVar28, L02, j9cVar, n9c.M(i12));
            jd2Var.p0.setPrioritizeTitleOverValue(true);
            jd2Var.W.addView(jd2Var.p0, mgf.o(-1, i2));
            final byte b22 = 8;
            jd2Var.p0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            jd2Var.E0();
            c5c c5cVar29 = new c5c(context2);
            jd2Var.s0 = c5cVar29;
            n9c.Q(c5cVar29, l8c.L0(false), j9cVar, n9c.M(i12));
            jd2Var.s0.s(i0(xo6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            jd2Var.W.addView(jd2Var.s0, mgf.o(-1, i2));
            final byte b23 = 9;
            jd2Var.s0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            jd2Var.s0.h(45, jd2Var.I0 == null, false);
            TLRPC.UserFull userFull = jd2Var.I0;
            if (userFull != null) {
                c5c c5cVar30 = jd2Var.s0;
                if (userFull.starref_program == null) {
                    format = xo6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                c5cVar30.w(format, z2);
            }
            if (!jd2Var.getMessagesController().r4.Q2.f()) {
                jd2Var.s0.setVisibility(8);
            }
            c5c c5cVar31 = new c5c(context2);
            jd2Var.t0 = c5cVar31;
            n9c.Q(c5cVar31, l8c.L0(false), j9cVar, n9c.M(i12));
            jd2Var.t0.o(R.drawable.msg_log, xo6.L0(2131753047), true);
            jd2Var.W.addView(jd2Var.t0, mgf.o(-1, i2));
            final byte b24 = 10;
            jd2Var.t0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            c5c c5cVar32 = new c5c(context2);
            jd2Var.u0 = c5cVar32;
            n9c.Q(c5cVar32, l8c.L0(false), j9cVar, n9c.M(i12));
            jd2Var.u0.o(R.drawable.msg_media, xo6.L0(2131753048), true);
            jd2Var.W.addView(jd2Var.u0, mgf.o(-1, i2));
            final byte b25 = 11;
            jd2Var.u0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            c5c c5cVar33 = new c5c(context2);
            jd2Var.v0 = c5cVar33;
            n9c.Q(c5cVar33, l8c.L0(false), j9cVar, n9c.M(i12));
            jd2Var.v0.o(R.drawable.msg_bot, xo6.L0(2131753056), true);
            jd2Var.W.addView(jd2Var.v0, mgf.o(-1, i2));
            final byte b26 = 13;
            jd2Var.v0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        TLRPC.Chat chat7 = jd2Var.B0;
        final byte b27 = 14;
        if (chat7 != null) {
            if (!hh2.N(chat7)) {
                jd2Var.W.setVisibility(8);
                jd2Var.K.setVisibility(8);
            }
            t1Var.addView(new qva(context2), mgf.o(-1, i2));
        } else if (jd2Var.H0 != null) {
            jd2Var.w0 = new s5c(12, jd2Var.resourceProvider, context2);
            String L03 = xo6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new id2((byte) 0), indexOf, indexOf + 10, 33);
            }
            jd2Var.w0.setText(valueOf);
            t1Var.addView(jd2Var.w0, mgf.o(-1, i2));
            c5c c5cVar34 = new c5c(context2);
            jd2Var.y0 = c5cVar34;
            l4a L04 = l8c.L0(true);
            j9c M = n9c.M(i);
            int i13 = l8c.c6;
            n9c.Q(c5cVar34, L04, M, n9c.M(i13));
            jd2Var.y0.o(R.drawable.menu_factcheck, xo6.L0(2131752872), false);
            c5c c5cVar35 = jd2Var.y0;
            int i14 = l8c.k6;
            c5cVar35.g(i14, i14);
            t1Var.addView(jd2Var.y0, mgf.o(-1, i2));
            jd2Var.y0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j5 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j5;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j5));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            s5c s5cVar2 = new s5c(12, jd2Var.resourceProvider, context2);
            jd2Var.x0 = s5cVar2;
            s5cVar2.setFixedSize(12);
            t1Var.addView(jd2Var.x0, mgf.o(-1, i2));
            c5c c5cVar36 = jd2Var.y0;
            TLRPC.UserFull userFull2 = jd2Var.I0;
            c5cVar36.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            s5c s5cVar3 = jd2Var.x0;
            TLRPC.UserFull userFull3 = jd2Var.I0;
            s5cVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = jd2Var.H0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                jd2Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(jd2Var.X, mgf.o(-1, i2));
                xr5 xr5Var = new xr5(context2);
                xr5Var.setText(xo6.L0(2131753067));
                jd2Var.X.addView(xr5Var, mgf.o(-1, i2));
                c5c c5cVar37 = new c5c(context2);
                jd2Var.q0 = c5cVar37;
                n9c.Q(c5cVar37, l8c.L0(false), j9cVar, n9c.M(i13));
                jd2Var.q0.setPrioritizeTitleOverValue(true);
                jd2Var.X.addView(jd2Var.q0, mgf.o(-1, i2));
                final gw0 g = gw0.g(jd2Var.currentAccount);
                final byte b28 = 0;
                jd2Var.q0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: yc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = jd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        gw0 gw0Var = g;
                        jd2 jd2Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = jd2Var3.G0;
                                if (gw0Var.h(j5, false) != null) {
                                    jd2Var3.presentFragment(new wv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = jd2Var3.G0;
                                if (gw0Var.h(j6, false) != null) {
                                    jd2Var3.presentFragment(new wv0(0, j6));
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
                            jd2Var.q0.s(xo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    jd2Var.q0.s(xo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new go6(cn.M(30.0f), jd2Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    jd2Var.q0.s(xo6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                jd2Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                c5c c5cVar38 = new c5c(context2);
                jd2Var.r0 = c5cVar38;
                n9c.Q(c5cVar38, l8c.L0(false), null, n9c.M(i4));
                final byte b29 = 1;
                jd2Var.r0.setPrioritizeTitleOverValue(true);
                jd2Var.X.addView(jd2Var.r0, mgf.o(-1, -2));
                jd2Var.r0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: yc2
                    public final /* synthetic */ jd2 b;

                    {
                        this.b = jd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        gw0 gw0Var = g;
                        jd2 jd2Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = jd2Var3.G0;
                                if (gw0Var.h(j5, false) != null) {
                                    jd2Var3.presentFragment(new wv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = jd2Var3.G0;
                                if (gw0Var.h(j6, false) != null) {
                                    jd2Var3.presentFragment(new wv0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    c5c c5cVar39 = jd2Var.r0;
                    String L05 = xo6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        j1 = "";
                        z = false;
                    } else {
                        z = false;
                        j1 = djb.j1(false, TextUtils.concat("XTR", djb.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    c5cVar39.s(L05, j1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new go6(cn.M(30.0f), jd2Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    jd2Var.r0.s(xo6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                jd2Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                s5c s5cVar4 = new s5c(12, jd2Var.getResourceProvider(), context2);
                s5cVar4.setFixedSize(12);
                num2 = num;
                s5cVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(s5cVar4, mgf.o(-1, 12));
                jd2Var.X.setVisibility((jd2Var.r0.getVisibility() == 0 || jd2Var.q0.getVisibility() == 0) ? 0 : 8);
                chat = jd2Var.B0;
                if ((chat == null && chat.creator) || ((user = jd2Var.H0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = jd2Var.H0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z10 = jd2Var.H0 != null;
                    if (j6 != 0) {
                        ss2 ss2Var = new ss2(context2, jd2Var.resourceProvider);
                        jd2Var.l0 = ss2Var;
                        ss2Var.a(jd2Var.currentAccount, jd2Var.getMessagesController().N0(Long.valueOf(j6)));
                        ss2 ss2Var2 = jd2Var.l0;
                        final byte b30 = 0;
                        l4a L06 = l8c.L0(false);
                        int i16 = l8c.c6;
                        n9c.Q(ss2Var2, L06, null, n9c.M(i16));
                        jd2Var.l0.setOnClickListener(new View.OnClickListener(jd2Var) { // from class: zc2
                            public final /* synthetic */ jd2 b;

                            {
                                this.b = jd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        jd2 jd2Var3 = this.b;
                                        pq7 messagesController = jd2Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!hh2.N(messagesController.N0(Long.valueOf(j7)))) {
                                            jd2Var3.showDialog(new qt2(jd2Var3, j7, null, null));
                                            break;
                                        } else {
                                            jd2Var3.presentFragment(new qs2(yz6.i(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new js2(yz6.i(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(jd2Var.l0, mgf.o(-1, -2));
                        c5c c5cVar40 = new c5c(context2);
                        jd2Var.n0 = c5cVar40;
                        c5cVar40.o(R.drawable.outline_community_remove_24, xo6.L0(z10 ? 2131751807 : jd2Var.N0 ? 2131751806 : 2131751805), false);
                        c5c c5cVar41 = jd2Var.n0;
                        int i17 = l8c.j7;
                        c5cVar41.g(i17, i17);
                        n9c.Q(jd2Var.n0, l8c.L0(false), null, n9c.M(i16));
                        jd2Var2 = jd2Var;
                        jd2Var.n0.setOnClickListener(new View.OnClickListener() { // from class: ad2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = xo6.M0(2131751838, null);
                                jd2 jd2Var3 = jd2.this;
                                el.s0(jd2Var3, M0, xo6.M0(z10 ? 2131751840 : jd2Var3.N0 ? 2131751839 : 2131751837, null), xo6.M0(2131745882, null), true, new o50(jd2Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(jd2Var2.n0, mgf.o(-1, -2));
                        s5c s5cVar5 = new s5c(12, jd2Var2.getResourceProvider(), context2);
                        jd2Var2.o0 = s5cVar5;
                        s5cVar5.setFixedSize(14);
                        jd2Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(jd2Var2.o0, mgf.o(-1, 14));
                    } else {
                        jd2Var2 = jd2Var;
                        c5c c5cVar42 = new c5c(context2);
                        jd2Var2.k0 = c5cVar42;
                        c5cVar42.g(l8c.p6, l8c.o6);
                        n9c.V(jd2Var2.k0.getTextView(), l8c.Rl);
                        n9c.Q(jd2Var2.k0, l8c.L0(false), null, n9c.M(l8c.c6));
                        jd2Var2.k0.o(R.drawable.msg_groups, xo6.L0(z10 ? 2131751904 : jd2Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        jd2Var2.k0.setOnClickListener(new View.OnClickListener(jd2Var2) { // from class: zc2
                            public final /* synthetic */ jd2 b;

                            {
                                this.b = jd2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        jd2 jd2Var3 = this.b;
                                        pq7 messagesController = jd2Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!hh2.N(messagesController.N0(Long.valueOf(j7)))) {
                                            jd2Var3.showDialog(new qt2(jd2Var3, j7, null, null));
                                            break;
                                        } else {
                                            jd2Var3.presentFragment(new qs2(yz6.i(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new js2(yz6.i(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        s5c s5cVar6 = new s5c(12, jd2Var2.resourceProvider, context2);
                        jd2Var2.m0 = s5cVar6;
                        s5cVar6.setText(xo6.L0(z10 ? 2131751903 : jd2Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(jd2Var2.k0, mgf.o(-1, -2));
                        t1Var.addView(jd2Var2.m0, mgf.o(-1, -2));
                    }
                } else {
                    jd2Var2 = jd2Var;
                }
                chat2 = jd2Var2.B0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    jd2Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, mgf.o(-1, -2));
                    b7c b7cVar = new b7c(context2);
                    jd2Var2.i0 = b7cVar;
                    n9c.X(b7cVar.getTextView(), l8c.j7, null);
                    n9c.Q(jd2Var2.i0, l8c.L0(false), null, n9c.M(l8c.c6));
                    if (jd2Var2.H0 == null) {
                        jd2Var2.i0.b(xo6.L0(2131751489), false);
                    } else {
                        boolean z11 = jd2Var2.N0;
                        b7c b7cVar2 = jd2Var2.i0;
                        if (z11) {
                            b7cVar2.b(xo6.L0(2131752355), false);
                        } else {
                            b7cVar2.b(xo6.L0(2131751495), false);
                        }
                    }
                    jd2Var2.h0.addView(jd2Var2.i0, mgf.c(-2.0f, -1));
                    final byte b32 = 15;
                    jd2Var2.i0.setOnClickListener(new View.OnClickListener(jd2Var2) { // from class: wc2
                        public final /* synthetic */ jd2 b;

                        {
                            this.b = jd2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            xz5 xz5Var = null;
                            byte b42 = 4;
                            jd2 jd2Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle i92 = dg9.i(9, "chatMode");
                                    i92.putLong("chat_id", jd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                                    jd2Var3.presentFragment(new yx1(i92));
                                    break;
                                case 1:
                                    fd2 fd2Var = jd2Var3.V0;
                                    long j32 = jd2Var3.G0;
                                    if (!jd2Var3.s.g()) {
                                        TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                        if (a2 == null) {
                                            TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, jd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", jd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    qk2 qk2Var = new qk2(bundle);
                                    qk2Var.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", jd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    qk2 qk2Var2 = new qk2(bundle2);
                                    qk2Var2.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var2);
                                    break;
                                case 4:
                                    jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                                    break;
                                case 5:
                                    jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                                    break;
                                case 6:
                                    jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                                    break;
                                case 7:
                                    jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", jd2Var3.G0);
                                    jd2Var3.presentFragment(new ai1(bundle3));
                                    break;
                                case 9:
                                    jd2Var3.presentFragment(new fc(jd2Var3.G0));
                                    break;
                                case 10:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    jd2Var3.u0();
                                    break;
                                case 13:
                                    m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                                    break;
                                case 14:
                                    jd2Var3.p0();
                                    break;
                                case 15:
                                    jd2 jd2Var4 = this.b;
                                    el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(jd2Var3)) {
                                        eq6 eq6Var = new eq6(4);
                                        eq6Var.p0 = -jd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                        jd2Var3.presentFragment(eq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = jd2Var3.A0;
                                    c5c c5cVar72 = jd2Var3.L;
                                    yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                                    yd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            yd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            yd2Var.k0(false);
                                        }
                                    }
                                    jd2Var3.presentFragment(yd2Var);
                                    break;
                                case 18:
                                    yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                                    yd2Var2.u0 = true;
                                    jd2Var3.presentFragment(yd2Var2);
                                    break;
                                case 19:
                                    long j52 = jd2Var3.A0;
                                    te2 te2Var = new te2(null);
                                    te2Var.w = new ArrayList();
                                    te2Var.S = false;
                                    te2Var.T = false;
                                    te2Var.I = j52;
                                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j52));
                                    te2Var.f = N02;
                                    te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                                    te2Var.h = jd2Var3.C0;
                                    jd2Var3.presentFragment(te2Var);
                                    break;
                                case 20:
                                    j09 j09Var = new j09(jd2Var3.A0);
                                    j09Var.s = new cd2(jd2Var3, b42);
                                    jd2Var3.presentFragment(j09Var);
                                    break;
                                case 21:
                                    jd2Var3.m0();
                                    break;
                                case 22:
                                    qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                                    qo5Var.c = jd2Var3.Q0;
                                    qo5Var.p0 = jd2Var3;
                                    jd2Var3.presentFragment(qo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", jd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                                    qk2 qk2Var3 = new qk2(bundle4);
                                    qk2Var3.J0(jd2Var3.C0);
                                    jd2Var3.presentFragment(qk2Var3);
                                    break;
                                case 24:
                                    qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                                    qx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    jd2Var3.presentFragment(qx6Var);
                                    break;
                                default:
                                    if (!hh2.V(jd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", jd2Var3.A0);
                                        rh2 rh2Var = new rh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                        rh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (rh2Var.a == null) {
                                                rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                            }
                                            rh2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                rh2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                rh2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                rh2Var.w = (byte) 1;
                                            }
                                        }
                                        jd2Var3.presentFragment(rh2Var);
                                        break;
                                    } else {
                                        jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new qva(context2), mgf.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                jd2Var2.c = undoView;
                f11Var.addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                g14 g14Var6 = jd2Var2.w;
                TLRPC.User user4 = jd2Var2.H0;
                g14Var6.setText(u24.l(user4 == null ? j03.p(user4) : jd2Var2.B0.title, jd2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                g14 g14Var7 = jd2Var2.w;
                g14Var7.setSelection(g14Var7.p());
                chatFull = jd2Var2.C0;
                if (chatFull == null) {
                    jd2Var2.I.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = jd2Var2.I0;
                    if (userFull4 != null) {
                        jd2Var2.I.setText(userFull4.about);
                    }
                }
                jd2Var2.x0();
                jd2Var2.C0(true, false);
                return jd2Var2.fragmentView;
            }
        }
        num2 = num;
        chat = jd2Var.B0;
        if (chat == null) {
        }
        jd2Var2 = jd2Var;
        chat2 = jd2Var2.B0;
        if (chat2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            jd2Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, mgf.o(-1, -2));
            b7c b7cVar3 = new b7c(context2);
            jd2Var2.i0 = b7cVar3;
            n9c.X(b7cVar3.getTextView(), l8c.j7, null);
            n9c.Q(jd2Var2.i0, l8c.L0(false), null, n9c.M(l8c.c6));
            if (jd2Var2.H0 == null) {
            }
            jd2Var2.h0.addView(jd2Var2.i0, mgf.c(-2.0f, -1));
            final byte b322 = 15;
            jd2Var2.i0.setOnClickListener(new View.OnClickListener(jd2Var2) { // from class: wc2
                public final /* synthetic */ jd2 b;

                {
                    this.b = jd2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    xz5 xz5Var = null;
                    byte b42 = 4;
                    jd2 jd2Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle i92 = dg9.i(9, "chatMode");
                            i92.putLong("chat_id", jd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", jd2Var3.A0);
                            jd2Var3.presentFragment(new yx1(i92));
                            break;
                        case 1:
                            fd2 fd2Var = jd2Var3.V0;
                            long j32 = jd2Var3.G0;
                            if (!jd2Var3.s.g()) {
                                TLRPC.User a2 = j32 == 0 ? null : jd2Var3.getMessagesController().a2(Long.valueOf(j32));
                                if (a2 == null) {
                                    TLRPC.Chat N0 = jd2Var3.getMessagesController().N0(Long.valueOf(jd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = jd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                xz5Var = xz5.j(jd2Var3.C0.chat_photo.video_sizes.get(0), jd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, jd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, a2.photo.photo_big, null, null, null, null, null, 0, fd2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            qk2 qk2Var = new qk2(bundle);
                            qk2Var.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", jd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            qk2 qk2Var2 = new qk2(bundle2);
                            qk2Var2.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var2);
                            break;
                        case 4:
                            jd2Var3.presentFragment(new mx0(jd2Var3.A0));
                            break;
                        case 5:
                            jd2Var3.presentFragment(new rj1(-jd2Var3.A0));
                            break;
                        case 6:
                            jd2Var3.presentFragment(new aj1(jd2Var3.B0));
                            break;
                        case 7:
                            jd2Var3.presentFragment(llb.l0(jd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", jd2Var3.G0);
                            jd2Var3.presentFragment(new ai1(bundle3));
                            break;
                        case 9:
                            jd2Var3.presentFragment(new fc(jd2Var3.G0));
                            break;
                        case 10:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            jd2Var3.u0();
                            break;
                        case 13:
                            m31.u(view.getContext(), "https://t.me/BotFather?start=" + jd2.l0(jd2Var3.H0));
                            break;
                        case 14:
                            jd2Var3.p0();
                            break;
                        case 15:
                            jd2 jd2Var4 = this.b;
                            el.r(jd2Var4, false, jd2Var4.B0, null, false, true, true, false, new cd2(jd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(jd2Var3)) {
                                eq6 eq6Var = new eq6(4);
                                eq6Var.p0 = -jd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = jd2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        eq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                eq6Var.P0 = new cd2(jd2Var3, (byte) 7);
                                jd2Var3.presentFragment(eq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = jd2Var3.A0;
                            c5c c5cVar72 = jd2Var3.L;
                            yd2 yd2Var = new yd2(j42, c5cVar72 != null && c5cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = jd2Var3.C0;
                            yd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    yd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    yd2Var.k0(false);
                                }
                            }
                            jd2Var3.presentFragment(yd2Var);
                            break;
                        case 18:
                            yd2 yd2Var2 = new yd2(jd2Var3.A0, false);
                            yd2Var2.u0 = true;
                            jd2Var3.presentFragment(yd2Var2);
                            break;
                        case 19:
                            long j52 = jd2Var3.A0;
                            te2 te2Var = new te2(null);
                            te2Var.w = new ArrayList();
                            te2Var.S = false;
                            te2Var.T = false;
                            te2Var.I = j52;
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(j52));
                            te2Var.f = N02;
                            te2Var.s = hh2.T(N02) && !te2Var.f.megagroup;
                            te2Var.h = jd2Var3.C0;
                            jd2Var3.presentFragment(te2Var);
                            break;
                        case 20:
                            j09 j09Var = new j09(jd2Var3.A0);
                            j09Var.s = new cd2(jd2Var3, b42);
                            jd2Var3.presentFragment(j09Var);
                            break;
                        case 21:
                            jd2Var3.m0();
                            break;
                        case 22:
                            qo5 qo5Var = new qo5(-jd2Var3.B0.id);
                            qo5Var.c = jd2Var3.Q0;
                            qo5Var.p0 = jd2Var3;
                            jd2Var3.presentFragment(qo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", jd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(jd2Var3.N0 || jd2Var3.B0.gigagroup) || hh2.Y(jd2Var3.B0)) ? 3 : 0);
                            qk2 qk2Var3 = new qk2(bundle4);
                            qk2Var3.J0(jd2Var3.C0);
                            jd2Var3.presentFragment(qk2Var3);
                            break;
                        case 24:
                            qx6 qx6Var = new qx6(jd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = jd2Var3.C0;
                            qx6Var.t0(chatFull7, chatFull7.exported_invite);
                            jd2Var3.presentFragment(qx6Var);
                            break;
                        default:
                            if (!hh2.V(jd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", jd2Var3.A0);
                                rh2 rh2Var = new rh2(bundle5);
                                TLRPC.ChatFull chatFull8 = jd2Var3.C0;
                                rh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (rh2Var.a == null) {
                                        rh2Var.a = rh2Var.getMessagesController().N0(Long.valueOf(rh2Var.c));
                                    }
                                    rh2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        rh2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        rh2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                rh2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        rh2Var.w = (byte) 1;
                                    }
                                }
                                jd2Var3.presentFragment(rh2Var);
                                break;
                            } else {
                                jd2Var3.presentFragment(new vc2(jd2Var3.A0, jd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new qva(context2), mgf.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        jd2Var2.c = undoView2;
        f11Var.addView(undoView2, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g14 g14Var62 = jd2Var2.w;
        TLRPC.User user42 = jd2Var2.H0;
        g14Var62.setText(u24.l(user42 == null ? j03.p(user42) : jd2Var2.B0.title, jd2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        g14 g14Var72 = jd2Var2.w;
        g14Var72.setSelection(g14Var72.p());
        chatFull = jd2Var2.C0;
        if (chatFull == null) {
        }
        jd2Var2.x0();
        jd2Var2.C0(true, false);
        return jd2Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.D1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        c5c c5cVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = j38.V;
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
                        c5cVar = this.V;
                        if (c5cVar != null) {
                            c5cVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    c5cVar = this.V;
                    if (c5cVar != null) {
                    }
                }
                if (hh2.T(this.B0) && !this.C0.hidden_prehistory) {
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
        if (i == j38.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                c5c c5cVar2 = this.V;
                if (c5cVar2 != null) {
                    c5cVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = pq7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == j38.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.A0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.D0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            hx5 hx5Var = this.parentLayout;
            if (hx5Var == null || hx5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == j38.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                TLRPC.ChatFull O0 = getMessagesController().O0(longValue2);
                this.C0 = O0;
                if (O0 != null) {
                    this.P0 = O0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != j38.I3) {
            if (i == j38.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().b2(j));
                    return;
                }
                return;
            } else {
                if (i == j38.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == j38.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    hx5 hx5Var2 = this.parentLayout;
                    if (hx5Var2 == null || hx5Var2.getLastFragment() != this) {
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
                gw0 g = gw0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(djb.j1(false, TextUtils.concat("XTR", djb.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                c5c c5cVar3 = this.p0;
                if (c5cVar3 != null) {
                    c5cVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                gw0 g2 = gw0.g(this.currentAccount);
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
                c5c c5cVar4 = this.p0;
                if (c5cVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    c5cVar4.setNeedDivider(z2);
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

    @Override // l06
    public final boolean f() {
        return true;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final sga getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        gd2 gd2Var = this.g0;
        int i = l8c.c6;
        arrayList.add(new p9c(gd2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.g0, 4, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.o6));
        arrayList.add(new p9c(this.g0, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.p6));
        arrayList.add(new p9c(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        c5c c5cVar = this.Z;
        if (c5cVar != null) {
            arrayList.add(new p9c(c5cVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        arrayList.add(new p9c(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
        LinearLayout linearLayout = this.H;
        int i2 = l8c.X5;
        arrayList.add(new p9c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.i0, 4, new Class[]{b7c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        c5c c5cVar2 = this.P;
        if (c5cVar2 != null) {
            arrayList.add(new p9c(c5cVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        c5c c5cVar3 = this.f0;
        if (c5cVar3 != null) {
            arrayList.add(new p9c(c5cVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        g14 g14Var;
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
            g14 g14Var2 = this.w;
            if ((g14Var2 != null && !this.H0.first_name.equals(g14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131743172, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131752926, null);
                    alertDialog$Builder.j(xo6.M0(2131754169, null), new cd2(this, b2));
                    alertDialog$Builder.g(xo6.M0(2131747142, null), new cd2(this, b));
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
        if ((chatFull != null && hh2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((g14Var = this.w) != null && !this.B0.title.equals(g14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = xo6.M0(2131743172, "UserRestrictionsApplyChanges");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                if (this.N0) {
                    efVar2.X = xo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    efVar2.X = xo6.M0(2131749040, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(xo6.M0(2131754169, "ApplyTheme"), new cd2(this, (byte) 2));
                alertDialog$Builder2.g(xo6.M0(2131747142, "PassportDiscard"), new cd2(this, (byte) 3));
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
            fi7 fi7Var = (fi7) y50.g(1, arrayList);
            str = !TextUtils.isEmpty(fi7Var.z) ? fi7Var.z.toString() : !TextUtils.isEmpty(fi7Var.v) ? fi7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = xo6.M0(2131742235, null);
        }
        this.j0.u(xo6.M0(2131742241, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void m0() {
        al1 al1Var = new al1(-this.B0.id);
        al1Var.p0 = this;
        presentFragment(al1Var);
        pq7.v1(this.currentAccount).d4.edit().putInt("boostingappearance", pq7.v1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(ef efVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, ak1 ak1Var) {
        efVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        rh6 rh6Var = new rh6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        rh6Var.n1(ak1Var);
        rh6Var.m1(tL_premium_boostsStatus, true);
        rh6Var.o1(j);
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            rh6Var.K2 = new c12(this, N0, (byte) 25);
        }
        showDialog(rh6Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            d61.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? cn.W2(xo6.G(getMessagesController().r4.D1.f(), "ChannelTopicsForbidden", new Object[0])) : cn.W2(xo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        ia4 ia4Var = new ia4(null);
        ia4Var.a = j;
        ia4Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        pr0 pr0Var = new pr0(this, view, (byte) 1);
        ia4Var.c = z;
        ia4Var.d = z2;
        ia4Var.e = z3;
        ia4Var.h = pr0Var;
        presentFragment(ia4Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        g14 g14Var = this.w;
        if (g14Var == null || !g14Var.e) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        g14Var.m(true);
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
            TLRPC.User a2 = j2 == 0 ? null : getMessagesController().a2(Long.valueOf(j2));
            this.H0 = a2;
            if (a2 == null) {
                TLRPC.User j0 = et7.a0(this.currentAccount).j0(j2);
                this.H0 = j0;
                if (j0 != null) {
                    getMessagesController().n4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList O0 = et7.a0(this.currentAccount).O0(hashSet);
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
            m06 m06Var = this.s;
            m06Var.a = this;
            m06Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, j38.A1);
            getNotificationCenter().b(this, j38.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.A0));
        this.B0 = N0;
        if (N0 == null) {
            TLRPC.Chat Q = et7.a0(this.currentAccount).Q(this.A0);
            this.B0 = Q;
            if (Q != null) {
                getMessagesController().f4(this.B0, true);
                if (this.C0 == null) {
                    TLRPC.ChatFull H0 = et7.a0(this.currentAccount).H0(this.A0, hh2.T(this.B0), new CountDownLatch(1), false, false, 0);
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
            this.N0 = hh2.T(this.B0) && !this.B0.megagroup;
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
                getNotificationCenter().b(this, j38.V);
                getNotificationCenter().b(this, j38.A5);
                getNotificationCenter().b(this, j38.g5);
                getNotificationCenter().b(this, j38.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, j38.V);
            getNotificationCenter().b(this, j38.A5);
            getNotificationCenter().b(this, j38.g5);
            getNotificationCenter().b(this, j38.S3);
        } else {
            le0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, j38.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, j38.I3);
            }
        }
        m06 m06Var2 = this.s;
        m06Var2.a = this;
        m06Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, j38.A1);
        getNotificationCenter().b(this, j38.d1);
        if (this.C0 != null) {
            t0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m06 m06Var = this.s;
        if (m06Var != null) {
            m06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, j38.V);
            getNotificationCenter().n(this, j38.A5);
            getNotificationCenter().n(this, j38.g5);
            getNotificationCenter().n(this, j38.S3);
        } else {
            getNotificationCenter().n(this, j38.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, j38.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.A1);
        getNotificationCenter().n(this, j38.d1);
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.q();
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
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.u();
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
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.v();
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
                n9c.l(editTextBoldCursor, 30, l8c.A6, null);
            }
            ge0 ge0Var = this.e;
            if (ge0Var != null) {
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = rl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        gq3 gq3Var = new gq3(k);
        gq3Var.setCurrentAccount(i);
        gq3Var.H2 = new bh(gq3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(gq3Var);
    }

    public final void q0(long j, long j2) {
        pq7.v1(this.currentAccount).c3(j, j2, true, false, new pc2(this, (byte) 1));
    }

    public final /* synthetic */ void r0() {
        this.T0 = true;
        j38 f = j38.f(this.currentAccount);
        int i = pq7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.s;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            pq7.v1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.bot = getMessagesController().r1(j);
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new bd2(this, (byte) 2));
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
        m06 m06Var = this.s;
        if (m06Var != null && (str = m06Var.f) != null) {
            bundle.putString("path", str);
        }
        g14 g14Var = this.w;
        if (g14Var != null) {
            String obj = g14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
        tLMethod_messages_getExportedChatInvites.peer = getMessagesController().m1(-this.A0);
        tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().t1(getUserConfig().f());
        tLMethod_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new bd2(this, (byte) 0));
    }

    public final void u0() {
        this.s.n(this.z0 != null, new dd2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        g14 g14Var;
        String str;
        String str2;
        if (this.S0 || (g14Var = this.w) == null) {
            return;
        }
        if (g14Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            cn.D3(this.w);
            return;
        }
        this.S0 = true;
        String str3 = "";
        if (this.H0 != null) {
            TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = new TLMethod_bots_setBotInfo();
            tLMethod_bots_setBotInfo.bot = getMessagesController().t1(this.H0);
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
            this.b.setOnCancelListener(new cw0(this, getConnectionsManager().sendRequest(tLMethod_bots_setBotInfo, new ln(this, tLMethod_bots_setBotInfo, (byte) 20)), (byte) 4));
            this.b.show();
            return;
        }
        byte b = 6;
        if (!hh2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new cd2(this, b), null);
            return;
        }
        if (this.C0 != null && hh2.T(this.B0)) {
            TLRPC.ChatFull chatFull = this.C0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().u5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            ef efVar = new ef(3, null, getParentActivity());
            this.b = efVar;
            efVar.setOnCancelListener(new zu0(this, b));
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
            pq7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            TLRPC.ChatFull chatFull3 = this.C0;
            messagesController.getClass();
            TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
            tLMethod_messages_editChatAbout.peer = messagesController.m1(-j);
            tLMethod_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new zi5(messagesController, chatFull3, obj, (byte) 23), 64);
        }
        boolean z3 = this.J0;
        TLRPC.Chat chat = this.B0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.L0 != chat.forum_tabs || this.M0 != chat.forum_sidebar) {
            boolean z5 = this.L0 != chat.forum_tabs;
            boolean z6 = this.M0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().t5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof yx1) && ((yx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        hx5 parentLayout = getParentLayout();
                        HashSet hashSet = qkc.v1;
                        ((ActionBarLayout) parentLayout).b(i, qkc.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        xz5 m;
        if (this.e == null || this.T0) {
            return;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.A0));
        TLRPC.User a2 = this.G0 == 0 ? null : getMessagesController().a2(Long.valueOf(this.G0));
        if (N0 == null && a2 == null) {
            return;
        }
        this.H0 = a2;
        this.B0 = N0;
        if (a2 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.z0 = fileLocation;
                m = xz5.m(this.currentAccount, 1, a2);
                this.e.g(a2, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            TLRPC.ChatPhoto chatPhoto = N0.photo;
            if (chatPhoto != null) {
                TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                a2 = N0;
                fileLocation = fileLocation2;
                this.z0 = fileLocation;
                m = xz5.m(this.currentAccount, 1, a2);
                this.e.g(a2, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.g0 != null) {
            if (z || this.s.g()) {
                this.g0.o(R.drawable.msg_addphoto, xo6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, xo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new vj9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-cn.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().t();
        }
        if (this.e0 != null && getMessagesController().r4.R2.f && hh2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        rn m;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().N0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            this.O0 = !hh2.T(chat) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            TLRPC.Chat chat2 = this.B0;
            TLRPC.ChatFull chatFull2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && hh2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(hwc.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = rn.l(hwc.w0, rn.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? rn.m(hwc.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, rn.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = x57.e0(hwc.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            rn l = rn.l(hwc.w0, rn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.R2.f && hh2.V(this.B0)) {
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
                this.H0 = j == 0 ? null : getMessagesController().a2(Long.valueOf(j));
            }
            c5c c5cVar = this.s0;
            if (c5cVar != null) {
                c5cVar.h(45, this.I0 == null, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    this.s0.w(userFull2.starref_program == null ? xo6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            c5c c5cVar2 = this.y0;
            if (c5cVar2 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                c5cVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            s5c s5cVar = this.x0;
            if (s5cVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                s5cVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // l06
    public final void a0() {
    }
}
