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
import java.util.HashMap;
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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ic2 extends e implements ez5, r18 {
    public TLRPC.Chat A0;
    public TLRPC.ChatFull B0;
    public TLRPC.TL_chatAdminRights C0;
    public TLRPC.TL_chatBannedRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public final long F0;
    public TLRPC.User G0;
    public LinearLayout H;
    public TLRPC.UserFull H0;
    public EditTextBoldCursor I;
    public boolean I0;
    public LinearLayout J;
    public boolean J0;
    public aua K;
    public boolean K0;
    public b3c L;
    public boolean L0;
    public b3c M;
    public boolean M0;
    public b3c N;
    public boolean N0;
    public b3c O;
    public TLRPC.ChatReactions O0;
    public ui8 P;
    public TL_stories.TL_premium_boostsStatus P0;
    public b3c Q;
    public boolean Q0;
    public b3c R;
    public boolean R0;
    public b3c S;
    public boolean S0;
    public r3c T;
    public final ArrayList T0;
    public b3c U;
    public final ec2 U0;
    public LinearLayout V;
    public bi9 V0;
    public LinearLayout W;
    public ValueAnimator W0;
    public b3c X;
    public b3c Y;
    public b3c Z;
    public c3b a;
    public b3c a0;
    public ee b;
    public b3c b0;
    public UndoView c;
    public b3c c0;
    public LinearLayout d;
    public b3c d0;
    public gd0 e;
    public b3c e0;
    public ea1 f;
    public fc2 f0;
    public FrameLayout g0;
    public AnimatorSet h;
    public z4c h0;
    public b3c i0;
    public b3c j0;
    public pr2 k0;
    public r3c l0;
    public b3c m0;
    public RadialProgressView n;
    public r3c n0;
    public b3c o0;
    public b3c p0;
    public b3c q0;
    public final ld0 r;
    public b3c r0;
    public final fz5 s;
    public b3c s0;
    public b3c t0;
    public b3c u0;
    public r3c v0;
    public yz3 w;
    public r3c w0;
    public t1 x;
    public b3c x0;
    public cfa y;
    public TLRPC.FileLocation y0;
    public long z0;

    public ic2(Bundle bundle) {
        super(bundle);
        this.T0 = new ArrayList();
        this.U0 = new ec2(this);
        this.r = new ld0((f6c) null);
        this.z0 = bundle.getLong("chat_id", 0L);
        this.F0 = bundle.getLong("user_id", 0L);
        if (this.z0 == 0) {
            this.s = new fz5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.z0));
            this.s = new fz5((M0 == null || !dg2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        zm4 zm4Var = new zm4(10);
        zm4Var.a.setTypeface(cm.q1("fonts/num.otf"));
        zm4Var.f = j6c.v0(null, j6c.uk, false);
        zm4Var.n = false;
        spannableStringBuilder.setSpan(zm4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // ez5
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<ea1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<ea1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 15, (Object) this, z));
        this.h.start();
    }

    public final void B0() {
        b3c b3cVar;
        b3c b3cVar2;
        kj8 kj8Var;
        int u0;
        ArrayList<Integer> arrayList;
        ui8 ui8Var = this.P;
        if (ui8Var != null) {
            TLRPC.Chat chat = this.A0;
            b3c b3cVar3 = this.R;
            boolean z = (b3cVar3 != null && b3cVar3.getVisibility() == 0) || ((b3cVar = this.U) != null && b3cVar.getVisibility() == 0) || ((dg2.n0(this.A0) && dg2.N(this.A0)) || ((b3cVar2 = this.Q) != null && b3cVar2.getVisibility() == 0));
            Paint paint = ui8Var.n;
            int i = ui8Var.a;
            f6c f6cVar = ui8Var.d;
            if (chat != null) {
                ui8Var.w = z;
                ui8Var.r = new y2c(m14.m(chat.title, j6c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cm.o());
                kj8 kj8Var2 = ui8Var.x;
                if (kj8Var2 != null) {
                    kj8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = kj8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    kj8Var = new kj8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    ui8Var.x = kj8Var;
                } else {
                    if (dg2.I(chat) >= 0) {
                        kj8 c = kj8.c(i, dg2.I(chat));
                        c.a = cm.M(11.0f);
                        c.d();
                        kj8Var = c;
                    } else {
                        kj8Var = null;
                    }
                    ui8Var.x = kj8Var;
                }
                if (kj8Var != null) {
                    kj8Var.e(ui8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    ui8Var.r.m(i4);
                    paint.setColor(j6c.p1(0.1f, i4));
                    kj8 kj8Var3 = new kj8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    kj8Var3.a = cm.M(11.0f);
                    kj8Var3.d();
                    ui8Var.y = kj8Var3;
                    kj8Var3.e(ui8Var);
                    return;
                }
                int F = dg2.F(chat);
                if (F < 7) {
                    int i5 = j6c.l8[F];
                    ui8Var.s = i5;
                    u0 = j6c.u0(i5, f6cVar);
                } else {
                    vo7 vo7Var = ep7.s1(ztc.w0).K3;
                    uo7 d = vo7Var != null ? vo7Var.d(F) : null;
                    if (d != null) {
                        ui8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = j6c.l8[0];
                        ui8Var.s = i6;
                        u0 = j6c.u0(i6, f6cVar);
                    }
                }
                ui8Var.r.m(u0);
                paint.setColor(j6c.p1(0.1f, u0));
                kj8 a2 = kj8.a(i, F);
                a2.a = cm.M(11.0f);
                a2.d();
                ui8Var.y = a2;
                a2.e(ui8Var);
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
        b3c b3cVar;
        b3c b3cVar2;
        b3c b3cVar3;
        b3c b3cVar4;
        String str3;
        int i7;
        b3c b3cVar5;
        b3c b3cVar6;
        b3c b3cVar7;
        b3c b3cVar8;
        b3c b3cVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.z0))) != null) {
            this.A0 = M02;
        }
        boolean t0 = dg2.t0(this.A0);
        r3c r3cVar = this.T;
        if (r3cVar != null) {
            r3cVar.setVisibility((this.M != null || ((b3cVar7 = this.N) != null && b3cVar7.getVisibility() == 0) || (((b3cVar8 = this.R) != null && b3cVar8.getVisibility() == 0) || ((b3cVar9 = this.L) != null && b3cVar9.getVisibility() == 0))) ? 0 : 8);
        }
        b3c b3cVar10 = this.c0;
        if (b3cVar10 != null) {
            b3cVar10.setVisibility(dg2.T(this.A0) ? 0 : 8);
        }
        b3c b3cVar11 = this.N;
        if (b3cVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.B0;
            if (chatFull2 == null || (!this.M0 && chatFull2.linked_chat_id == 0)) {
                b3cVar11.setVisibility(8);
            } else {
                b3cVar11.setVisibility(0);
                if (this.B0.linked_chat_id == 0) {
                    this.N.u(on6.M0(2131751348, "Discussion"), on6.M0(2131751340, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.B0.linked_chat_id));
                    if (M03 == null) {
                        this.N.setVisibility(8);
                    } else if (this.M0) {
                        String K = dg2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        b3c b3cVar12 = this.N;
                        if (isEmpty) {
                            b3cVar12.u(on6.M0(2131751348, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            b3cVar12.u(on6.M0(2131751348, "Discussion"), y40.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = dg2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        b3c b3cVar13 = this.N;
                        if (isEmpty2) {
                            String M04 = on6.M0(2131748565, "LinkedChannel");
                            String str4 = M03.title;
                            b3c b3cVar14 = this.U;
                            b3cVar13.u(M04, str4, false, R.drawable.msg_channel, b3cVar14 != null && b3cVar14.getVisibility() == 0);
                        } else {
                            String M05 = on6.M0(2131748565, "LinkedChannel");
                            String i8 = y40.i("@", K2);
                            b3c b3cVar15 = this.U;
                            b3cVar13.u(M05, i8, false, R.drawable.msg_channel, b3cVar15 != null && b3cVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        b3c b3cVar16 = this.L;
        if (b3cVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.B0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                b3cVar16.setVisibility(8);
            } else {
                b3cVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.B0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                b3c b3cVar17 = this.L;
                if (z4) {
                    b3cVar17.q(on6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    b3cVar17.q(on6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.B0;
            if (chatFull4 == null || !(chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                boolean z5 = this.A0.noforwards;
                if (this.M0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743442;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743443;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743446;
                    }
                    M0 = on6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743441;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743444;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743445;
                    }
                    M0 = on6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.M0;
                b3c b3cVar18 = this.M;
                if (z6) {
                    String M06 = on6.M0(2131752236, "ChannelType");
                    b3c b3cVar19 = this.R;
                    b3cVar18.u(M06, str5, false, R.drawable.msg_channel, (b3cVar19 != null && b3cVar19.getVisibility() == 0) || ((b3cVar3 = this.N) != null && b3cVar3.getVisibility() == 0) || ((b3cVar4 = this.U) != null && b3cVar4.getVisibility() == 0));
                } else {
                    String M07 = on6.M0(2131749077, "GroupType");
                    b3c b3cVar20 = this.R;
                    b3cVar18.u(M07, str5, false, R.drawable.msg_groups, (b3cVar20 != null && b3cVar20.getVisibility() == 0) || ((b3cVar = this.N) != null && b3cVar.getVisibility() == 0) || ((b3cVar2 = this.U) != null && b3cVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? on6.M0(2131743451, "TypeLocationGroupEdit") : String.format(y40.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), dg2.K(this.A0, false));
                b3c b3cVar21 = this.M;
                String M09 = on6.M0(2131743452, "TypeLocationGroup");
                b3c b3cVar22 = this.R;
                b3cVar21.u(M09, M08, false, R.drawable.msg_channel, (b3cVar22 != null && b3cVar22.getVisibility() == 0) || ((b3cVar5 = this.N) != null && b3cVar5.getVisibility() == 0) || ((b3cVar6 = this.U) != null && b3cVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.R != null) {
            if (!this.N0 || this.I0) {
                str = "ChatHistoryVisible";
                i5 = 2131752187;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752191;
            }
            this.R.u(on6.M0(2131752188, "ChatHistoryShort"), on6.M0(i5, str), z2, R.drawable.msg_discuss, this.U != null);
            this.R.setEnabled(!this.I0);
            boolean z7 = (this.I0 || t0 || ((chatFull = this.B0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.W0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.R.getAlpha() <= 0.0f && !z7) {
                this.R.setVisibility(8);
                B0();
            } else if (this.R.getVisibility() != 0 || this.R.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                boolean z8 = false;
                while (i9 < this.J.getChildCount()) {
                    LinearLayout linearLayout = this.J;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i9));
                    } else if (linearLayout.getChildAt(i9) == this.R) {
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
                if (this.R.getVisibility() != 0) {
                    this.R.setAlpha(0.0f);
                    this.R.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.R.setVisibility(0);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((View) arrayList.get(i11)).setTranslationY((1.0f - this.R.getAlpha()) * (-this.R.getHeight()));
                }
                b3c b3cVar23 = this.R;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(b3cVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.W0 = ofFloat;
                    ofFloat.addUpdateListener(new gl(this, arrayList, (byte) 9));
                    this.W0.addListener(new px(this, z7, arrayList, b));
                    this.W0.setDuration(320L);
                    this.W0.setInterpolator(i83.h);
                    this.W0.start();
                } else {
                    b3cVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.R.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.R.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.R.setVisibility(z7 ? 0 : 8);
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ((View) arrayList.get(i12)).setTranslationY(0.0f);
                    }
                    this.W0 = null;
                }
            }
        }
        if (this.X != null) {
            if (this.B0 != null) {
                b3c b3cVar24 = this.Y;
                if (b3cVar24 != null) {
                    if (b3cVar24.getParent() == null) {
                        i = 0;
                        this.V.addView(this.Y, this.V.indexOfChild(this.X) + 1, zdf.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Y.setVisibility(this.B0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.M0 || dg2.Y(this.A0)) {
                    boolean T = dg2.T(this.A0);
                    b3c b3cVar25 = this.X;
                    if (T) {
                        CharSequence M010 = on6.M0(2131752343, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.B0.participants_count);
                        b3cVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = on6.M0(2131752343, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.B0.participants.participants.size());
                        b3cVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Y.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.A0;
                    if (!chat.gigagroup || dg2.Y(chat)) {
                        int i13 = this.I0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.A0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = mj2.v0(tL_chatBannedRights) + i14;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.A0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.I0 && !tL_chatBannedRights2.manage_topics) {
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
                        b3c b3cVar26 = this.b0;
                        String M012 = on6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        b3cVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        b3c b3cVar27 = this.b0;
                        CharSequence M013 = on6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull5 = this.B0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        b3c b3cVar28 = this.c0;
                        b3cVar27.u(M013, format, false, R.drawable.msg_user_remove, (b3cVar28 == null || b3cVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    b3c b3cVar29 = this.Y;
                    if (b3cVar29 != null) {
                        CharSequence M014 = on6.M0(2131748317, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.B0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        b3c b3cVar30 = this.c0;
                        b3cVar29.u(M014, format2, false, R.drawable.msg_requests, (b3cVar30 == null || b3cVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    b3c b3cVar31 = this.X;
                    String M015 = on6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.B0.participants_count);
                    b3cVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    b3c b3cVar32 = this.b0;
                    CharSequence M016 = on6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull6 = this.B0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    b3c b3cVar33 = this.c0;
                    b3cVar32.u(M016, format3, false, R.drawable.msg_user_remove, (b3cVar33 == null || b3cVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                b3c b3cVar34 = this.a0;
                String M017 = on6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = dg2.T(this.A0);
                TLRPC.ChatFull chatFull7 = this.B0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.B0.participants.participants.get(i15);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                b3cVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.M0 || dg2.Y(this.A0)) {
                    b3c b3cVar35 = this.X;
                    String M018 = on6.M0(2131752343, "ChannelMembers");
                    b3c b3cVar36 = this.c0;
                    b3cVar35.o(R.drawable.msg_groups, M018, b3cVar36 != null && b3cVar36.getVisibility() == 0);
                    boolean z10 = this.A0.gigagroup;
                    b3c b3cVar37 = this.b0;
                    if (z10) {
                        String M019 = on6.M0(2131752421, null);
                        b3c b3cVar38 = this.c0;
                        b3cVar37.o(R.drawable.msg_chats_remove, M019, b3cVar38 != null && b3cVar38.getVisibility() == 0);
                    } else {
                        b3cVar37.o(R.drawable.msg_permissions, on6.M0(2131752297, null), true);
                    }
                } else {
                    this.X.o(R.drawable.msg_groups, on6.M0(2131752249, "ChannelSubscribers"), true);
                    b3c b3cVar39 = this.b0;
                    String M020 = on6.M0(2131752421, null);
                    b3c b3cVar40 = this.c0;
                    b3cVar39.o(R.drawable.msg_chats_remove, M020, b3cVar40 != null && b3cVar40.getVisibility() == 0);
                }
                this.a0.o(R.drawable.msg_admins, on6.M0(2131752486, "ChannelAdministrators"), true);
            }
            this.S.setVisibility(dg2.w(1, this.A0) ? i : 8);
            F0(z3);
            if (this.B0 == null || !dg2.y(3, this.A0) || (t0 && this.A0.creator)) {
                this.Z.setVisibility(8);
            } else {
                int i17 = this.B0.invitesCount;
                b3c b3cVar41 = this.Z;
                if (i17 > 0) {
                    b3cVar41.u(on6.M0(2131748825, "InviteLinks"), Integer.toString(this.B0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    b3cVar41.u(on6.M0(2131748825, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.O != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        bp3 bp3Var;
        tn3 tn3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof zw1) {
                    zw1 zw1Var = (zw1) fragmentStack.get(i);
                    if (zw1Var.getArguments().getLong("chat_id") == this.z0) {
                        ((ActionBarLayout) getParentLayout()).b0(zw1Var, false);
                        zw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, zw1Var)) {
                            v18.e().j(zw1Var.ma);
                        }
                        if (z && !this.K0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.z0);
                            ((ActionBarLayout) getParentLayout()).b(i, new lic(bundle));
                            i++;
                        }
                    }
                } else if (z && this.K0 && (fragmentStack.get(i) instanceof lic)) {
                    lic licVar = (lic) fragmentStack.get(i);
                    if (licVar.e() != null && licVar.e().id == this.z0) {
                        ((ActionBarLayout) getParentLayout()).b0(licVar, false);
                        i--;
                    }
                } else if (z && this.K0 && (fragmentStack.get(i) instanceof bp3) && (bp3Var = (bp3) fragmentStack.get(i)) != null && (tn3Var = bp3Var.K3) != null && tn3Var.c()) {
                    bp3Var.K3.a();
                }
                i++;
            }
        }
    }

    public final void E0() {
        if (this.o0 == null) {
            return;
        }
        if (this.G0.usernames.size() <= 1) {
            this.o0.u(on6.M0(2131752980, null), "t.me/" + this.G0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<TLRPC.TL_username> arrayList = this.G0.usernames;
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
        this.o0.u(on6.M0(2131752979, null), on6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.G0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.z0);
        boolean V = dg2.V(this.A0);
        TLRPC.ChatReactions chatReactions = this.O0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = on6.M0(2131745985, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.S.u(on6.M0(2131745993, null), str, z, R.drawable.msg_reactions2, true);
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
                if (N0 != null && N0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? on6.M0(2131745985, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? on6.M0(2131745985, null) : on6.a0(null, null, 2131745990, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = on6.M0(2131745992, null);
        }
        str = str2;
        this.S.u(on6.M0(2131745993, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        TLRPC.Chat chat = this.A0;
        if (chat == null || this.O == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.O.u(on6.M0(2131746702, null), on6.M0(2131746692, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.A0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.O.u(on6.M0(2131746702, null), fhb.j1(false, on6.a0(null, null, 2131746676, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // ez5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ez5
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
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
    }

    @Override // ez5
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0986  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x09ad  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x09c7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x09f4  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        final ic2 ic2Var;
        int i;
        long j;
        Context context2;
        int i2;
        int i3;
        CharSequence charSequence;
        boolean z;
        CharSequence j1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final ic2 ic2Var2;
        long j2;
        final long j3;
        boolean z2;
        String format;
        int i4;
        b3c b3cVar;
        b3c b3cVar2;
        int i5;
        b3c b3cVar3;
        b3c b3cVar4;
        b3c b3cVar5;
        b3c b3cVar6;
        TLRPC.ChatFull chatFull;
        boolean z3;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        f01 f01Var = new f01(this, context, (byte) 2);
        f01Var.setOnTouchListener(new a72((byte) 1));
        this.fragmentView = f01Var;
        byte b2 = 9;
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        cfa cfaVar = new cfa(context, this.x, this.resourceProvider, false);
        this.y = cfaVar;
        cfaVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        f01Var.addView(this.y, zdf.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(on6.L0(2131752381));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i6 = j6c.X5;
        m7c.h(i6, null, linearLayout2);
        t1Var.addView(this.d, zdf.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, zdf.o(-1, -2));
        byte b3 = 3;
        gd0 gd0Var = new gd0(b3, context, this);
        this.e = gd0Var;
        gd0Var.setRoundRadius(this.I0 ? cm.M(16.0f) : cm.M(32.0f));
        if (this.G0 != null || dg2.d(this.A0)) {
            View view = this.e;
            boolean z4 = on6.a0;
            frameLayout2.addView(view, zdf.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            ea1 ea1Var = new ea1(this, context, paint, b3);
            this.f = ea1Var;
            boolean z5 = on6.a0;
            frameLayout2.addView(ea1Var, zdf.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(cm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            View view2 = this.n;
            boolean z6 = on6.a0;
            frameLayout2.addView(view2, zdf.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b4 = b;
                    byte b5 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j4 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j4 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j4));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i7 = chatPhoto2.dc_id;
                                        if (i7 != 0) {
                                            chatPhoto2.photo_big.dc_id = i7;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i8 = userProfilePhoto2.dc_id;
                                        if (i8 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i8;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view3.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view3.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view3.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = ic2Var3.z0;
                            b3c b3cVar7 = ic2Var3.L;
                            boolean z7 = b3cVar7 != null && b3cVar7.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j5;
                            xc2Var.r0 = z7;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b5);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
        } else {
            View view3 = this.e;
            boolean z7 = on6.a0;
            frameLayout2.addView(view3, zdf.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        yz3 yz3Var2 = new yz3(context, f01Var, this);
        this.w = yz3Var2;
        long j4 = this.F0;
        if (j4 != 0) {
            yz3Var2.setHint(on6.L0(2131752999));
        } else if (this.M0) {
            yz3Var2.setHint(on6.M0(2131751083, "EnterChannelName"));
        } else {
            yz3Var2.setHint(on6.M0(2131749107, "GroupName"));
        }
        yz3 yz3Var3 = this.w;
        TLRPC.Chat chat = this.A0;
        yz3Var3.setEnabled(chat != null || dg2.d(chat));
        yz3 yz3Var4 = this.w;
        yz3Var4.setFocusable(yz3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, b2));
        this.w.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        View view4 = this.w;
        boolean z8 = on6.a0;
        frameLayout2.addView(view4, zdf.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, zdf.o(-1, -2));
        final byte b4 = 12;
        if (this.G0 != null || dg2.d(this.A0)) {
            fc2 fc2Var = new fc2(context);
            this.f0 = fc2Var;
            m7c.Q(fc2Var, j6c.K0(false), null, m7c.M(j6c.c6));
            this.f0.g(j6c.p6, j6c.o6);
            this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b4;
                    byte b5 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i7 = chatPhoto2.dc_id;
                                        if (i7 != 0) {
                                            chatPhoto2.photo_big.dc_id = i7;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i8 = userProfilePhoto2.dc_id;
                                        if (i8 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i8;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = ic2Var3.z0;
                            b3c b3cVar7 = ic2Var3.L;
                            boolean z72 = b3cVar7 != null && b3cVar7.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j5;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b5);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            this.H.addView(this.f0, zdf.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        m7c.E(this.I, j6c.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i7 = j6c.A6;
        m7c.X(editTextBoldCursor2, i7, null);
        this.I.setPadding(0, 0, 0, cm.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(on6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.G0 != null || dg2.d(this.A0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(v18.d4)});
        this.I.setHint(on6.M0(2131751419, "DescriptionOptionalPlaceholder"));
        m7c.u(this.I, i7);
        this.I.setCursorSize(cm.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, zdf.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, zdf.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new t6(this, (byte) 7));
        this.I.addTextChangedListener(new gc2());
        aua auaVar = new aua(context);
        this.K = auaVar;
        t1Var.addView(auaVar, zdf.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, zdf.o(-1, -2));
        TLRPC.Chat chat2 = this.A0;
        if (chat2 != null) {
            final byte b5 = 15;
            if (chat2.megagroup && ((chatFull3 = this.B0) == null || chatFull3.can_set_location)) {
                b3c b3cVar7 = new b3c(context);
                this.L = b3cVar7;
                z3 = true;
                m7c.Q(b3cVar7, j6c.K0(true), m7c.M(i6), m7c.M(j6c.c6));
                this.J.addView(this.L, zdf.o(-1, -2));
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b5;
                        byte b52 = 4;
                        qy5 qy5Var = null;
                        ic2 ic2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ic2Var3.z0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                mj2 mj2Var = new mj2(bundle);
                                mj2Var.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var);
                                break;
                            case 1:
                                ec2 ec2Var = ic2Var3.U0;
                                long j42 = ic2Var3.F0;
                                if (!ic2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ic2Var3.z0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                mj2 mj2Var2 = new mj2(bundle2);
                                mj2Var2.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var2);
                                break;
                            case 3:
                                ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                break;
                            case 4:
                                ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                break;
                            case 5:
                                ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                break;
                            case 6:
                                ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ic2Var3.F0);
                                ic2Var3.presentFragment(new ch1(bundle3));
                                break;
                            case 8:
                                ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                break;
                            case 9:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                break;
                            case 10:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                break;
                            case 11:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                break;
                            case 12:
                                ic2Var3.u0();
                                break;
                            case 13:
                                ic2Var3.p0();
                                break;
                            case 14:
                                ic2 ic2Var4 = this.b;
                                ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                break;
                            case 15:
                                if (cm.K1(ic2Var3)) {
                                    vo6 vo6Var = new vo6(4);
                                    vo6Var.p0 = -ic2Var3.z0;
                                    TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                    ic2Var3.presentFragment(vo6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = ic2Var3.z0;
                                b3c b3cVar72 = ic2Var3.L;
                                boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                xc2 xc2Var = new xc2(null);
                                xc2Var.Q = new ArrayList();
                                xc2Var.R = new ArrayList();
                                xc2Var.T = new ArrayList();
                                xc2Var.g0 = true;
                                xc2Var.j0 = new ArrayList();
                                xc2Var.s0 = new HashMap();
                                xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                xc2Var.w0 = false;
                                xc2Var.d0 = j5;
                                xc2Var.r0 = z72;
                                TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                xc2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xc2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xc2Var.k0(false);
                                    }
                                }
                                ic2Var3.presentFragment(xc2Var);
                                break;
                            case 17:
                                long j6 = ic2Var3.z0;
                                sd2 sd2Var = new sd2(null);
                                sd2Var.w = new ArrayList();
                                sd2Var.S = false;
                                sd2Var.T = false;
                                sd2Var.I = j6;
                                TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                sd2Var.f = M02;
                                sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                sd2Var.h = ic2Var3.B0;
                                ic2Var3.presentFragment(sd2Var);
                                break;
                            case 18:
                                wy8 wy8Var = new wy8(ic2Var3.z0);
                                wy8Var.s = new bc2(ic2Var3, b52);
                                ic2Var3.presentFragment(wy8Var);
                                break;
                            case 19:
                                ic2Var3.m0();
                                break;
                            case 20:
                                jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                jn5Var.c = ic2Var3.P0;
                                jn5Var.p0 = ic2Var3;
                                ic2Var3.presentFragment(jn5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ic2Var3.z0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                mj2 mj2Var3 = new mj2(bundle4);
                                mj2Var3.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var3);
                                break;
                            case 22:
                                fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                ic2Var3.presentFragment(fw6Var);
                                break;
                            case 23:
                                if (!dg2.V(ic2Var3.A0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ic2Var3.z0);
                                    ng2 ng2Var = new ng2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                    ng2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ng2Var.a == null) {
                                            ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                        }
                                        ng2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ng2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ng2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ng2Var.w = (byte) 1;
                                        }
                                    }
                                    ic2Var3.presentFragment(ng2Var);
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                    break;
                                }
                            default:
                                Bundle j7 = le9.j(9, "chatMode");
                                j7.putLong("chat_id", ic2Var3.z0);
                                j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                ic2Var3.presentFragment(new zw1(j7));
                                break;
                        }
                    }
                });
            } else {
                z3 = true;
            }
            final byte b6 = 16;
            if (this.A0.creator && ((chatFull2 = this.B0) == null || chatFull2.can_set_username)) {
                b3c b3cVar8 = new b3c(context);
                this.M = b3cVar8;
                m7c.Q(b3cVar8, j6c.K0(z3), m7c.M(i6), m7c.M(j6c.c6));
                this.J.addView(this.M, zdf.o(-1, -2));
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b6;
                        byte b52 = 4;
                        qy5 qy5Var = null;
                        ic2 ic2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ic2Var3.z0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                mj2 mj2Var = new mj2(bundle);
                                mj2Var.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var);
                                break;
                            case 1:
                                ec2 ec2Var = ic2Var3.U0;
                                long j42 = ic2Var3.F0;
                                if (!ic2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ic2Var3.z0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                mj2 mj2Var2 = new mj2(bundle2);
                                mj2Var2.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var2);
                                break;
                            case 3:
                                ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                break;
                            case 4:
                                ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                break;
                            case 5:
                                ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                break;
                            case 6:
                                ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ic2Var3.F0);
                                ic2Var3.presentFragment(new ch1(bundle3));
                                break;
                            case 8:
                                ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                break;
                            case 9:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                break;
                            case 10:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                break;
                            case 11:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                break;
                            case 12:
                                ic2Var3.u0();
                                break;
                            case 13:
                                ic2Var3.p0();
                                break;
                            case 14:
                                ic2 ic2Var4 = this.b;
                                ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                break;
                            case 15:
                                if (cm.K1(ic2Var3)) {
                                    vo6 vo6Var = new vo6(4);
                                    vo6Var.p0 = -ic2Var3.z0;
                                    TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                    ic2Var3.presentFragment(vo6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = ic2Var3.z0;
                                b3c b3cVar72 = ic2Var3.L;
                                boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                xc2 xc2Var = new xc2(null);
                                xc2Var.Q = new ArrayList();
                                xc2Var.R = new ArrayList();
                                xc2Var.T = new ArrayList();
                                xc2Var.g0 = true;
                                xc2Var.j0 = new ArrayList();
                                xc2Var.s0 = new HashMap();
                                xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                xc2Var.w0 = false;
                                xc2Var.d0 = j5;
                                xc2Var.r0 = z72;
                                TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                xc2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xc2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xc2Var.k0(false);
                                    }
                                }
                                ic2Var3.presentFragment(xc2Var);
                                break;
                            case 17:
                                long j6 = ic2Var3.z0;
                                sd2 sd2Var = new sd2(null);
                                sd2Var.w = new ArrayList();
                                sd2Var.S = false;
                                sd2Var.T = false;
                                sd2Var.I = j6;
                                TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                sd2Var.f = M02;
                                sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                sd2Var.h = ic2Var3.B0;
                                ic2Var3.presentFragment(sd2Var);
                                break;
                            case 18:
                                wy8 wy8Var = new wy8(ic2Var3.z0);
                                wy8Var.s = new bc2(ic2Var3, b52);
                                ic2Var3.presentFragment(wy8Var);
                                break;
                            case 19:
                                ic2Var3.m0();
                                break;
                            case 20:
                                jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                jn5Var.c = ic2Var3.P0;
                                jn5Var.p0 = ic2Var3;
                                ic2Var3.presentFragment(jn5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ic2Var3.z0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                mj2 mj2Var3 = new mj2(bundle4);
                                mj2Var3.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var3);
                                break;
                            case 22:
                                fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                ic2Var3.presentFragment(fw6Var);
                                break;
                            case 23:
                                if (!dg2.V(ic2Var3.A0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ic2Var3.z0);
                                    ng2 ng2Var = new ng2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                    ng2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ng2Var.a == null) {
                                            ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                        }
                                        ng2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ng2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ng2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ng2Var.w = (byte) 1;
                                        }
                                    }
                                    ic2Var3.presentFragment(ng2Var);
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                    break;
                                }
                            default:
                                Bundle j7 = le9.j(9, "chatMode");
                                j7.putLong("chat_id", ic2Var3.z0);
                                j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                ic2Var3.presentFragment(new zw1(j7));
                                break;
                        }
                    }
                });
            }
            if (dg2.T(this.A0) && ((this.M0 && dg2.y(z3 ? 1 : 0, this.A0)) || (!this.M0 && dg2.y(0, this.A0)))) {
                b3c b3cVar9 = new b3c(context);
                this.N = b3cVar9;
                m7c.Q(b3cVar9, j6c.K0(true), m7c.M(i6), m7c.M(j6c.c6));
                this.J.addView(this.N, zdf.o(-1, -2));
                final byte b7 = 17;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b7;
                        byte b52 = 4;
                        qy5 qy5Var = null;
                        ic2 ic2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ic2Var3.z0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                mj2 mj2Var = new mj2(bundle);
                                mj2Var.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var);
                                break;
                            case 1:
                                ec2 ec2Var = ic2Var3.U0;
                                long j42 = ic2Var3.F0;
                                if (!ic2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ic2Var3.z0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                mj2 mj2Var2 = new mj2(bundle2);
                                mj2Var2.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var2);
                                break;
                            case 3:
                                ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                break;
                            case 4:
                                ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                break;
                            case 5:
                                ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                break;
                            case 6:
                                ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ic2Var3.F0);
                                ic2Var3.presentFragment(new ch1(bundle3));
                                break;
                            case 8:
                                ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                break;
                            case 9:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                break;
                            case 10:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                break;
                            case 11:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                break;
                            case 12:
                                ic2Var3.u0();
                                break;
                            case 13:
                                ic2Var3.p0();
                                break;
                            case 14:
                                ic2 ic2Var4 = this.b;
                                ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                break;
                            case 15:
                                if (cm.K1(ic2Var3)) {
                                    vo6 vo6Var = new vo6(4);
                                    vo6Var.p0 = -ic2Var3.z0;
                                    TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                    ic2Var3.presentFragment(vo6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = ic2Var3.z0;
                                b3c b3cVar72 = ic2Var3.L;
                                boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                xc2 xc2Var = new xc2(null);
                                xc2Var.Q = new ArrayList();
                                xc2Var.R = new ArrayList();
                                xc2Var.T = new ArrayList();
                                xc2Var.g0 = true;
                                xc2Var.j0 = new ArrayList();
                                xc2Var.s0 = new HashMap();
                                xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                xc2Var.w0 = false;
                                xc2Var.d0 = j5;
                                xc2Var.r0 = z72;
                                TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                xc2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xc2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xc2Var.k0(false);
                                    }
                                }
                                ic2Var3.presentFragment(xc2Var);
                                break;
                            case 17:
                                long j6 = ic2Var3.z0;
                                sd2 sd2Var = new sd2(null);
                                sd2Var.w = new ArrayList();
                                sd2Var.S = false;
                                sd2Var.T = false;
                                sd2Var.I = j6;
                                TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                sd2Var.f = M02;
                                sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                sd2Var.h = ic2Var3.B0;
                                ic2Var3.presentFragment(sd2Var);
                                break;
                            case 18:
                                wy8 wy8Var = new wy8(ic2Var3.z0);
                                wy8Var.s = new bc2(ic2Var3, b52);
                                ic2Var3.presentFragment(wy8Var);
                                break;
                            case 19:
                                ic2Var3.m0();
                                break;
                            case 20:
                                jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                jn5Var.c = ic2Var3.P0;
                                jn5Var.p0 = ic2Var3;
                                ic2Var3.presentFragment(jn5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ic2Var3.z0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                mj2 mj2Var3 = new mj2(bundle4);
                                mj2Var3.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var3);
                                break;
                            case 22:
                                fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                ic2Var3.presentFragment(fw6Var);
                                break;
                            case 23:
                                if (!dg2.V(ic2Var3.A0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ic2Var3.z0);
                                    ng2 ng2Var = new ng2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                    ng2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ng2Var.a == null) {
                                            ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                        }
                                        ng2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ng2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ng2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ng2Var.w = (byte) 1;
                                        }
                                    }
                                    ic2Var3.presentFragment(ng2Var);
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                    break;
                                }
                            default:
                                Bundle j7 = le9.j(9, "chatMode");
                                j7.putLong("chat_id", ic2Var3.z0);
                                j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                ic2Var3.presentFragment(new zw1(j7));
                                break;
                        }
                    }
                });
            }
            if (dg2.V(this.A0) && this.M0 && dg2.y(1, this.A0)) {
                b3c b3cVar10 = new b3c(context);
                this.O = b3cVar10;
                m7c.Q(b3cVar10, j6c.K0(true), m7c.M(i6), m7c.M(j6c.c6));
                this.O.s(on6.L0(2131746702), "", R.drawable.msg_markunread, true);
                this.J.addView(this.O, zdf.o(-1, -2));
                final byte b8 = 18;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b8;
                        byte b52 = 4;
                        qy5 qy5Var = null;
                        ic2 ic2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ic2Var3.z0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                mj2 mj2Var = new mj2(bundle);
                                mj2Var.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var);
                                break;
                            case 1:
                                ec2 ec2Var = ic2Var3.U0;
                                long j42 = ic2Var3.F0;
                                if (!ic2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ic2Var3.z0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                mj2 mj2Var2 = new mj2(bundle2);
                                mj2Var2.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var2);
                                break;
                            case 3:
                                ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                break;
                            case 4:
                                ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                break;
                            case 5:
                                ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                break;
                            case 6:
                                ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ic2Var3.F0);
                                ic2Var3.presentFragment(new ch1(bundle3));
                                break;
                            case 8:
                                ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                break;
                            case 9:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                break;
                            case 10:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                break;
                            case 11:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                break;
                            case 12:
                                ic2Var3.u0();
                                break;
                            case 13:
                                ic2Var3.p0();
                                break;
                            case 14:
                                ic2 ic2Var4 = this.b;
                                ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                break;
                            case 15:
                                if (cm.K1(ic2Var3)) {
                                    vo6 vo6Var = new vo6(4);
                                    vo6Var.p0 = -ic2Var3.z0;
                                    TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                    ic2Var3.presentFragment(vo6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = ic2Var3.z0;
                                b3c b3cVar72 = ic2Var3.L;
                                boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                xc2 xc2Var = new xc2(null);
                                xc2Var.Q = new ArrayList();
                                xc2Var.R = new ArrayList();
                                xc2Var.T = new ArrayList();
                                xc2Var.g0 = true;
                                xc2Var.j0 = new ArrayList();
                                xc2Var.s0 = new HashMap();
                                xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                xc2Var.w0 = false;
                                xc2Var.d0 = j5;
                                xc2Var.r0 = z72;
                                TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                xc2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xc2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xc2Var.k0(false);
                                    }
                                }
                                ic2Var3.presentFragment(xc2Var);
                                break;
                            case 17:
                                long j6 = ic2Var3.z0;
                                sd2 sd2Var = new sd2(null);
                                sd2Var.w = new ArrayList();
                                sd2Var.S = false;
                                sd2Var.T = false;
                                sd2Var.I = j6;
                                TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                sd2Var.f = M02;
                                sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                sd2Var.h = ic2Var3.B0;
                                ic2Var3.presentFragment(sd2Var);
                                break;
                            case 18:
                                wy8 wy8Var = new wy8(ic2Var3.z0);
                                wy8Var.s = new bc2(ic2Var3, b52);
                                ic2Var3.presentFragment(wy8Var);
                                break;
                            case 19:
                                ic2Var3.m0();
                                break;
                            case 20:
                                jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                jn5Var.c = ic2Var3.P0;
                                jn5Var.p0 = ic2Var3;
                                ic2Var3.presentFragment(jn5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ic2Var3.z0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                mj2 mj2Var3 = new mj2(bundle4);
                                mj2Var3.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var3);
                                break;
                            case 22:
                                fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                ic2Var3.presentFragment(fw6Var);
                                break;
                            case 23:
                                if (!dg2.V(ic2Var3.A0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ic2Var3.z0);
                                    ng2 ng2Var = new ng2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                    ng2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ng2Var.a == null) {
                                            ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                        }
                                        ng2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ng2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ng2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ng2Var.w = (byte) 1;
                                        }
                                    }
                                    ic2Var3.presentFragment(ng2Var);
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                    break;
                                }
                            default:
                                Bundle j7 = le9.j(9, "chatMode");
                                j7.putLong("chat_id", ic2Var3.z0);
                                j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                ic2Var3.presentFragment(new zw1(j7));
                                break;
                        }
                    }
                });
            }
            if (dg2.V(this.A0) && dg2.d(this.A0)) {
                j = j4;
                i = i6;
                ui8 ui8Var = new ui8(this.currentAccount, -this.A0.id, getResourceProvider(), context);
                this.P = ui8Var;
                m7c.Q(ui8Var, j6c.K0(true), m7c.M(i), m7c.M(j6c.c6));
                this.J.addView(this.P, zdf.o(-1, -2));
                final byte b9 = 19;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: vb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b9;
                        byte b52 = 4;
                        qy5 qy5Var = null;
                        ic2 ic2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ic2Var3.z0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                mj2 mj2Var = new mj2(bundle);
                                mj2Var.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var);
                                break;
                            case 1:
                                ec2 ec2Var = ic2Var3.U0;
                                long j42 = ic2Var3.F0;
                                if (!ic2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ic2Var3.z0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                mj2 mj2Var2 = new mj2(bundle2);
                                mj2Var2.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var2);
                                break;
                            case 3:
                                ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                break;
                            case 4:
                                ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                break;
                            case 5:
                                ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                break;
                            case 6:
                                ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ic2Var3.F0);
                                ic2Var3.presentFragment(new ch1(bundle3));
                                break;
                            case 8:
                                ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                break;
                            case 9:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                break;
                            case 10:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                break;
                            case 11:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                break;
                            case 12:
                                ic2Var3.u0();
                                break;
                            case 13:
                                ic2Var3.p0();
                                break;
                            case 14:
                                ic2 ic2Var4 = this.b;
                                ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                break;
                            case 15:
                                if (cm.K1(ic2Var3)) {
                                    vo6 vo6Var = new vo6(4);
                                    vo6Var.p0 = -ic2Var3.z0;
                                    TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                    ic2Var3.presentFragment(vo6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = ic2Var3.z0;
                                b3c b3cVar72 = ic2Var3.L;
                                boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                xc2 xc2Var = new xc2(null);
                                xc2Var.Q = new ArrayList();
                                xc2Var.R = new ArrayList();
                                xc2Var.T = new ArrayList();
                                xc2Var.g0 = true;
                                xc2Var.j0 = new ArrayList();
                                xc2Var.s0 = new HashMap();
                                xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                xc2Var.w0 = false;
                                xc2Var.d0 = j5;
                                xc2Var.r0 = z72;
                                TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                xc2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xc2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xc2Var.k0(false);
                                    }
                                }
                                ic2Var3.presentFragment(xc2Var);
                                break;
                            case 17:
                                long j6 = ic2Var3.z0;
                                sd2 sd2Var = new sd2(null);
                                sd2Var.w = new ArrayList();
                                sd2Var.S = false;
                                sd2Var.T = false;
                                sd2Var.I = j6;
                                TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                sd2Var.f = M02;
                                sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                sd2Var.h = ic2Var3.B0;
                                ic2Var3.presentFragment(sd2Var);
                                break;
                            case 18:
                                wy8 wy8Var = new wy8(ic2Var3.z0);
                                wy8Var.s = new bc2(ic2Var3, b52);
                                ic2Var3.presentFragment(wy8Var);
                                break;
                            case 19:
                                ic2Var3.m0();
                                break;
                            case 20:
                                jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                jn5Var.c = ic2Var3.P0;
                                jn5Var.p0 = ic2Var3;
                                ic2Var3.presentFragment(jn5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ic2Var3.z0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                mj2 mj2Var3 = new mj2(bundle4);
                                mj2Var3.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var3);
                                break;
                            case 22:
                                fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                ic2Var3.presentFragment(fw6Var);
                                break;
                            case 23:
                                if (!dg2.V(ic2Var3.A0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ic2Var3.z0);
                                    ng2 ng2Var = new ng2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                    ng2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ng2Var.a == null) {
                                            ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                        }
                                        ng2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ng2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ng2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ng2Var.w = (byte) 1;
                                        }
                                    }
                                    ic2Var3.presentFragment(ng2Var);
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                    break;
                                }
                            default:
                                Bundle j7 = le9.j(9, "chatMode");
                                j7.putLong("chat_id", ic2Var3.z0);
                                j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                ic2Var3.presentFragment(new zw1(j7));
                                break;
                        }
                    }
                });
            } else {
                i = i6;
                j = j4;
            }
            if (!dg2.V(this.A0) || dg2.Y(this.A0)) {
                context3 = context;
                frameLayout = frameLayout2;
                ic2Var = this;
            } else {
                long j5 = -this.A0.id;
                b3c b3cVar11 = new b3c(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.Q = b3cVar11;
                m7c.Q(b3cVar11, j6c.K0(true), m7c.M(i), m7c.M(j6c.c6));
                this.Q.n(R.drawable.msg_translate, on6.L0(2131752426), this.A0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j5, new yvc(this) { // from class: zb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = this;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b11 = b10;
                        ic2 ic2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ic2Var3.Q.getCheckBox().setIcon(tL_premium_boostsStatus.level < ic2Var3.getMessagesController().q4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ic2Var3.P0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.J.addView(this.Q, zdf.o(-1, -2));
                frameLayout = frameLayout2;
                ic2Var = this;
                this.Q.setOnClickListener(new yg(this, new boolean[]{false}, j5, (byte) 2));
            }
            if (!ic2Var.M0 && dg2.w(2, ic2Var.A0) && (dg2.T(ic2Var.A0) || ic2Var.A0.creator)) {
                b3c b3cVar12 = new b3c(context3);
                ic2Var.R = b3cVar12;
                m7c.Q(b3cVar12, j6c.K0(true), m7c.M(i), m7c.M(j6c.c6));
                ic2Var.J.addView(ic2Var.R, zdf.o(-1, -2));
                ic2Var.R.setOnClickListener(new wd1((Object) ic2Var, (Object) context3, (byte) 15));
            }
            if (dg2.n0(ic2Var.A0) && dg2.N(ic2Var.A0) && !dg2.Y(ic2Var.A0)) {
                final byte b11 = 1;
                ep7.s1(ic2Var.currentAccount).G0().a(-ic2Var.A0.id, new yvc(ic2Var) { // from class: zb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = ic2Var;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b112 = b11;
                        ic2 ic2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ic2Var3.Q.getCheckBox().setIcon(tL_premium_boostsStatus.level < ic2Var3.getMessagesController().q4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ic2Var3.P0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                ui8 ui8Var2 = new ui8(ic2Var.currentAccount, -ic2Var.A0.id, ic2Var.getResourceProvider(), context3);
                ic2Var.P = ui8Var2;
                m7c.Q(ui8Var2, j6c.K0(true), m7c.M(i), m7c.M(j6c.c6));
                ic2Var.J.addView(ic2Var.P, zdf.o(-1, -2));
                final byte b12 = 20;
                ic2Var.P.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = ic2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b12;
                        byte b52 = 4;
                        qy5 qy5Var = null;
                        ic2 ic2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ic2Var3.z0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                mj2 mj2Var = new mj2(bundle);
                                mj2Var.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var);
                                break;
                            case 1:
                                ec2 ec2Var = ic2Var3.U0;
                                long j42 = ic2Var3.F0;
                                if (!ic2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, ic2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ic2Var3.z0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                mj2 mj2Var2 = new mj2(bundle2);
                                mj2Var2.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var2);
                                break;
                            case 3:
                                ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                break;
                            case 4:
                                ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                break;
                            case 5:
                                ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                break;
                            case 6:
                                ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ic2Var3.F0);
                                ic2Var3.presentFragment(new ch1(bundle3));
                                break;
                            case 8:
                                ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                break;
                            case 9:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                break;
                            case 10:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                break;
                            case 11:
                                l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                break;
                            case 12:
                                ic2Var3.u0();
                                break;
                            case 13:
                                ic2Var3.p0();
                                break;
                            case 14:
                                ic2 ic2Var4 = this.b;
                                ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                break;
                            case 15:
                                if (cm.K1(ic2Var3)) {
                                    vo6 vo6Var = new vo6(4);
                                    vo6Var.p0 = -ic2Var3.z0;
                                    TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                    ic2Var3.presentFragment(vo6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j52 = ic2Var3.z0;
                                b3c b3cVar72 = ic2Var3.L;
                                boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                xc2 xc2Var = new xc2(null);
                                xc2Var.Q = new ArrayList();
                                xc2Var.R = new ArrayList();
                                xc2Var.T = new ArrayList();
                                xc2Var.g0 = true;
                                xc2Var.j0 = new ArrayList();
                                xc2Var.s0 = new HashMap();
                                xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                xc2Var.w0 = false;
                                xc2Var.d0 = j52;
                                xc2Var.r0 = z72;
                                TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                xc2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xc2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xc2Var.k0(false);
                                    }
                                }
                                ic2Var3.presentFragment(xc2Var);
                                break;
                            case 17:
                                long j6 = ic2Var3.z0;
                                sd2 sd2Var = new sd2(null);
                                sd2Var.w = new ArrayList();
                                sd2Var.S = false;
                                sd2Var.T = false;
                                sd2Var.I = j6;
                                TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                sd2Var.f = M02;
                                sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                sd2Var.h = ic2Var3.B0;
                                ic2Var3.presentFragment(sd2Var);
                                break;
                            case 18:
                                wy8 wy8Var = new wy8(ic2Var3.z0);
                                wy8Var.s = new bc2(ic2Var3, b52);
                                ic2Var3.presentFragment(wy8Var);
                                break;
                            case 19:
                                ic2Var3.m0();
                                break;
                            case 20:
                                jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                jn5Var.c = ic2Var3.P0;
                                jn5Var.p0 = ic2Var3;
                                ic2Var3.presentFragment(jn5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ic2Var3.z0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                mj2 mj2Var3 = new mj2(bundle4);
                                mj2Var3.J0(ic2Var3.B0);
                                ic2Var3.presentFragment(mj2Var3);
                                break;
                            case 22:
                                fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                ic2Var3.presentFragment(fw6Var);
                                break;
                            case 23:
                                if (!dg2.V(ic2Var3.A0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ic2Var3.z0);
                                    ng2 ng2Var = new ng2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                    ng2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ng2Var.a == null) {
                                            ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                        }
                                        ng2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ng2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ng2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ng2Var.w = (byte) 1;
                                        }
                                    }
                                    ic2Var3.presentFragment(ng2Var);
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                    break;
                                }
                            default:
                                Bundle j7 = le9.j(9, "chatMode");
                                j7.putLong("chat_id", ic2Var3.z0);
                                j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                ic2Var3.presentFragment(new zw1(j7));
                                break;
                        }
                    }
                });
            }
            if (ic2Var.M0 || !ic2Var.A0.creator) {
                context2 = context;
            } else {
                b3c b3cVar13 = new b3c(23, null, context, false, true);
                context2 = context;
                ic2Var.U = b3cVar13;
                m7c.Q(b3cVar13, j6c.K0(true), m7c.M(i), m7c.M(j6c.c6));
                ic2Var.U.n(R.drawable.msg_topics, on6.L0(2131752241), ic2Var.I0);
                ic2Var.U.getCheckBox().setIcon(ic2Var.J0 ? 0 : R.drawable.permission_locked);
                ic2Var.J.addView(ic2Var.U, zdf.c(-2.0f, -1));
                ic2Var.U.setOnClickListener(new wd1((Object) ic2Var, (Object) frameLayout, (byte) 16));
            }
            ic2Var.B0();
        } else {
            ic2Var = this;
            i = i6;
            j = j4;
            context2 = context;
        }
        ic2Var.simpleActionBar.C();
        if (ic2Var.G0 != null || dg2.d(ic2Var.A0) || ic2Var.R != null) {
            ic2Var.a = ic2Var.simpleActionBar.B(1, on6.L0(2131745550), null, null);
        }
        if (ic2Var.L == null && ic2Var.R == null && ic2Var.M == null && ic2Var.N == null && ic2Var.U == null) {
            i2 = -2;
        } else {
            r3c r3cVar = new r3c(12, ic2Var.resourceProvider, context2);
            ic2Var.T = r3cVar;
            if (ic2Var.U != null) {
                r3cVar.setText(on6.L0(2131750542));
            } else {
                r3cVar.setFixedSize(12);
            }
            i2 = -2;
            t1Var.addView(ic2Var.T, zdf.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ic2Var.V = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(ic2Var.V, zdf.o(-1, i2));
        final byte b13 = 8;
        if (ic2Var.A0 != null) {
            b3c b3cVar14 = new b3c(context2);
            ic2Var.b0 = b3cVar14;
            w2a K0 = j6c.K0(false);
            int i8 = j6c.c6;
            m7c.Q(b3cVar14, K0, null, m7c.M(i8));
            b3c b3cVar15 = ic2Var.b0;
            if (!dg2.T(ic2Var.A0)) {
                TLRPC.Chat chat3 = ic2Var.A0;
                if (!chat3.creator && (!dg2.N(chat3) || !dg2.d(ic2Var.A0))) {
                    i4 = 8;
                    b3cVar15.setVisibility(i4);
                    final byte b14 = 21;
                    ic2Var.b0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                        public final /* synthetic */ ic2 b;

                        {
                            this.b = ic2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b14;
                            byte b52 = 4;
                            qy5 qy5Var = null;
                            ic2 ic2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ic2Var3.z0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    mj2 mj2Var = new mj2(bundle);
                                    mj2Var.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var);
                                    break;
                                case 1:
                                    ec2 ec2Var = ic2Var3.U0;
                                    long j42 = ic2Var3.F0;
                                    if (!ic2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ic2Var3.z0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    mj2 mj2Var2 = new mj2(bundle2);
                                    mj2Var2.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var2);
                                    break;
                                case 3:
                                    ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                    break;
                                case 4:
                                    ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                    break;
                                case 5:
                                    ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                    break;
                                case 6:
                                    ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ic2Var3.F0);
                                    ic2Var3.presentFragment(new ch1(bundle3));
                                    break;
                                case 8:
                                    ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                    break;
                                case 9:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                    break;
                                case 10:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                    break;
                                case 11:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                    break;
                                case 12:
                                    ic2Var3.u0();
                                    break;
                                case 13:
                                    ic2Var3.p0();
                                    break;
                                case 14:
                                    ic2 ic2Var4 = this.b;
                                    ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (cm.K1(ic2Var3)) {
                                        vo6 vo6Var = new vo6(4);
                                        vo6Var.p0 = -ic2Var3.z0;
                                        TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                        ic2Var3.presentFragment(vo6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = ic2Var3.z0;
                                    b3c b3cVar72 = ic2Var3.L;
                                    boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                    xc2 xc2Var = new xc2(null);
                                    xc2Var.Q = new ArrayList();
                                    xc2Var.R = new ArrayList();
                                    xc2Var.T = new ArrayList();
                                    xc2Var.g0 = true;
                                    xc2Var.j0 = new ArrayList();
                                    xc2Var.s0 = new HashMap();
                                    xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                    xc2Var.w0 = false;
                                    xc2Var.d0 = j52;
                                    xc2Var.r0 = z72;
                                    TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                    xc2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xc2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xc2Var.k0(false);
                                        }
                                    }
                                    ic2Var3.presentFragment(xc2Var);
                                    break;
                                case 17:
                                    long j6 = ic2Var3.z0;
                                    sd2 sd2Var = new sd2(null);
                                    sd2Var.w = new ArrayList();
                                    sd2Var.S = false;
                                    sd2Var.T = false;
                                    sd2Var.I = j6;
                                    TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                    sd2Var.f = M02;
                                    sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                    sd2Var.h = ic2Var3.B0;
                                    ic2Var3.presentFragment(sd2Var);
                                    break;
                                case 18:
                                    wy8 wy8Var = new wy8(ic2Var3.z0);
                                    wy8Var.s = new bc2(ic2Var3, b52);
                                    ic2Var3.presentFragment(wy8Var);
                                    break;
                                case 19:
                                    ic2Var3.m0();
                                    break;
                                case 20:
                                    jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                    jn5Var.c = ic2Var3.P0;
                                    jn5Var.p0 = ic2Var3;
                                    ic2Var3.presentFragment(jn5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ic2Var3.z0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                    mj2 mj2Var3 = new mj2(bundle4);
                                    mj2Var3.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var3);
                                    break;
                                case 22:
                                    fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                    fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                    ic2Var3.presentFragment(fw6Var);
                                    break;
                                case 23:
                                    if (!dg2.V(ic2Var3.A0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ic2Var3.z0);
                                        ng2 ng2Var = new ng2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                        ng2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ng2Var.a == null) {
                                                ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                            }
                                            ng2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ng2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ng2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ng2Var.w = (byte) 1;
                                            }
                                        }
                                        ic2Var3.presentFragment(ng2Var);
                                        break;
                                    } else {
                                        ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = le9.j(9, "chatMode");
                                    j7.putLong("chat_id", ic2Var3.z0);
                                    j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                    ic2Var3.presentFragment(new zw1(j7));
                                    break;
                            }
                        }
                    });
                    b3c b3cVar16 = new b3c(context2);
                    ic2Var.Z = b3cVar16;
                    m7c.Q(b3cVar16, j6c.K0(false), null, m7c.M(i8));
                    final byte b15 = 22;
                    ic2Var.Z.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                        public final /* synthetic */ ic2 b;

                        {
                            this.b = ic2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b15;
                            byte b52 = 4;
                            qy5 qy5Var = null;
                            ic2 ic2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ic2Var3.z0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    mj2 mj2Var = new mj2(bundle);
                                    mj2Var.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var);
                                    break;
                                case 1:
                                    ec2 ec2Var = ic2Var3.U0;
                                    long j42 = ic2Var3.F0;
                                    if (!ic2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ic2Var3.z0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    mj2 mj2Var2 = new mj2(bundle2);
                                    mj2Var2.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var2);
                                    break;
                                case 3:
                                    ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                    break;
                                case 4:
                                    ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                    break;
                                case 5:
                                    ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                    break;
                                case 6:
                                    ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ic2Var3.F0);
                                    ic2Var3.presentFragment(new ch1(bundle3));
                                    break;
                                case 8:
                                    ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                    break;
                                case 9:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                    break;
                                case 10:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                    break;
                                case 11:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                    break;
                                case 12:
                                    ic2Var3.u0();
                                    break;
                                case 13:
                                    ic2Var3.p0();
                                    break;
                                case 14:
                                    ic2 ic2Var4 = this.b;
                                    ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (cm.K1(ic2Var3)) {
                                        vo6 vo6Var = new vo6(4);
                                        vo6Var.p0 = -ic2Var3.z0;
                                        TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                        ic2Var3.presentFragment(vo6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = ic2Var3.z0;
                                    b3c b3cVar72 = ic2Var3.L;
                                    boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                    xc2 xc2Var = new xc2(null);
                                    xc2Var.Q = new ArrayList();
                                    xc2Var.R = new ArrayList();
                                    xc2Var.T = new ArrayList();
                                    xc2Var.g0 = true;
                                    xc2Var.j0 = new ArrayList();
                                    xc2Var.s0 = new HashMap();
                                    xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                    xc2Var.w0 = false;
                                    xc2Var.d0 = j52;
                                    xc2Var.r0 = z72;
                                    TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                    xc2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xc2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xc2Var.k0(false);
                                        }
                                    }
                                    ic2Var3.presentFragment(xc2Var);
                                    break;
                                case 17:
                                    long j6 = ic2Var3.z0;
                                    sd2 sd2Var = new sd2(null);
                                    sd2Var.w = new ArrayList();
                                    sd2Var.S = false;
                                    sd2Var.T = false;
                                    sd2Var.I = j6;
                                    TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                    sd2Var.f = M02;
                                    sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                    sd2Var.h = ic2Var3.B0;
                                    ic2Var3.presentFragment(sd2Var);
                                    break;
                                case 18:
                                    wy8 wy8Var = new wy8(ic2Var3.z0);
                                    wy8Var.s = new bc2(ic2Var3, b52);
                                    ic2Var3.presentFragment(wy8Var);
                                    break;
                                case 19:
                                    ic2Var3.m0();
                                    break;
                                case 20:
                                    jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                    jn5Var.c = ic2Var3.P0;
                                    jn5Var.p0 = ic2Var3;
                                    ic2Var3.presentFragment(jn5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ic2Var3.z0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                    mj2 mj2Var3 = new mj2(bundle4);
                                    mj2Var3.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var3);
                                    break;
                                case 22:
                                    fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                    fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                    ic2Var3.presentFragment(fw6Var);
                                    break;
                                case 23:
                                    if (!dg2.V(ic2Var3.A0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ic2Var3.z0);
                                        ng2 ng2Var = new ng2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                        ng2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ng2Var.a == null) {
                                                ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                            }
                                            ng2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ng2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ng2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ng2Var.w = (byte) 1;
                                            }
                                        }
                                        ic2Var3.presentFragment(ng2Var);
                                        break;
                                    } else {
                                        ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = le9.j(9, "chatMode");
                                    j7.putLong("chat_id", ic2Var3.z0);
                                    j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                    ic2Var3.presentFragment(new zw1(j7));
                                    break;
                            }
                        }
                    });
                    b3c b3cVar17 = new b3c(context2);
                    ic2Var.S = b3cVar17;
                    m7c.Q(b3cVar17, j6c.K0(false), null, m7c.M(i8));
                    final byte b16 = 23;
                    ic2Var.S.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                        public final /* synthetic */ ic2 b;

                        {
                            this.b = ic2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b16;
                            byte b52 = 4;
                            qy5 qy5Var = null;
                            ic2 ic2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ic2Var3.z0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    mj2 mj2Var = new mj2(bundle);
                                    mj2Var.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var);
                                    break;
                                case 1:
                                    ec2 ec2Var = ic2Var3.U0;
                                    long j42 = ic2Var3.F0;
                                    if (!ic2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ic2Var3.z0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    mj2 mj2Var2 = new mj2(bundle2);
                                    mj2Var2.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var2);
                                    break;
                                case 3:
                                    ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                    break;
                                case 4:
                                    ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                    break;
                                case 5:
                                    ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                    break;
                                case 6:
                                    ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ic2Var3.F0);
                                    ic2Var3.presentFragment(new ch1(bundle3));
                                    break;
                                case 8:
                                    ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                    break;
                                case 9:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                    break;
                                case 10:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                    break;
                                case 11:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                    break;
                                case 12:
                                    ic2Var3.u0();
                                    break;
                                case 13:
                                    ic2Var3.p0();
                                    break;
                                case 14:
                                    ic2 ic2Var4 = this.b;
                                    ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (cm.K1(ic2Var3)) {
                                        vo6 vo6Var = new vo6(4);
                                        vo6Var.p0 = -ic2Var3.z0;
                                        TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                        ic2Var3.presentFragment(vo6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = ic2Var3.z0;
                                    b3c b3cVar72 = ic2Var3.L;
                                    boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                    xc2 xc2Var = new xc2(null);
                                    xc2Var.Q = new ArrayList();
                                    xc2Var.R = new ArrayList();
                                    xc2Var.T = new ArrayList();
                                    xc2Var.g0 = true;
                                    xc2Var.j0 = new ArrayList();
                                    xc2Var.s0 = new HashMap();
                                    xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                    xc2Var.w0 = false;
                                    xc2Var.d0 = j52;
                                    xc2Var.r0 = z72;
                                    TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                    xc2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xc2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xc2Var.k0(false);
                                        }
                                    }
                                    ic2Var3.presentFragment(xc2Var);
                                    break;
                                case 17:
                                    long j6 = ic2Var3.z0;
                                    sd2 sd2Var = new sd2(null);
                                    sd2Var.w = new ArrayList();
                                    sd2Var.S = false;
                                    sd2Var.T = false;
                                    sd2Var.I = j6;
                                    TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                    sd2Var.f = M02;
                                    sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                    sd2Var.h = ic2Var3.B0;
                                    ic2Var3.presentFragment(sd2Var);
                                    break;
                                case 18:
                                    wy8 wy8Var = new wy8(ic2Var3.z0);
                                    wy8Var.s = new bc2(ic2Var3, b52);
                                    ic2Var3.presentFragment(wy8Var);
                                    break;
                                case 19:
                                    ic2Var3.m0();
                                    break;
                                case 20:
                                    jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                    jn5Var.c = ic2Var3.P0;
                                    jn5Var.p0 = ic2Var3;
                                    ic2Var3.presentFragment(jn5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ic2Var3.z0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                    mj2 mj2Var3 = new mj2(bundle4);
                                    mj2Var3.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var3);
                                    break;
                                case 22:
                                    fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                    fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                    ic2Var3.presentFragment(fw6Var);
                                    break;
                                case 23:
                                    if (!dg2.V(ic2Var3.A0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ic2Var3.z0);
                                        ng2 ng2Var = new ng2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                        ng2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ng2Var.a == null) {
                                                ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                            }
                                            ng2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ng2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ng2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ng2Var.w = (byte) 1;
                                            }
                                        }
                                        ic2Var3.presentFragment(ng2Var);
                                        break;
                                    } else {
                                        ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = le9.j(9, "chatMode");
                                    j7.putLong("chat_id", ic2Var3.z0);
                                    j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                    ic2Var3.presentFragment(new zw1(j7));
                                    break;
                            }
                        }
                    });
                    if (dg2.y(28, ic2Var.A0)) {
                        b3c b3cVar18 = new b3c(context2);
                        ic2Var.i0 = b3cVar18;
                        m7c.Q(b3cVar18, j6c.K0(false), null, m7c.M(i8));
                        final byte b17 = 24;
                        ic2Var.i0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                            public final /* synthetic */ ic2 b;

                            {
                                this.b = ic2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b17;
                                byte b52 = 4;
                                qy5 qy5Var = null;
                                ic2 ic2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ic2Var3.z0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        mj2 mj2Var = new mj2(bundle);
                                        mj2Var.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var);
                                        break;
                                    case 1:
                                        ec2 ec2Var = ic2Var3.U0;
                                        long j42 = ic2Var3.F0;
                                        if (!ic2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ic2Var3.z0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        mj2 mj2Var2 = new mj2(bundle2);
                                        mj2Var2.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var2);
                                        break;
                                    case 3:
                                        ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                        break;
                                    case 4:
                                        ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                        break;
                                    case 5:
                                        ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                        break;
                                    case 6:
                                        ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ic2Var3.F0);
                                        ic2Var3.presentFragment(new ch1(bundle3));
                                        break;
                                    case 8:
                                        ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                        break;
                                    case 9:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                        break;
                                    case 10:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                        break;
                                    case 11:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                        break;
                                    case 12:
                                        ic2Var3.u0();
                                        break;
                                    case 13:
                                        ic2Var3.p0();
                                        break;
                                    case 14:
                                        ic2 ic2Var4 = this.b;
                                        ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (cm.K1(ic2Var3)) {
                                            vo6 vo6Var = new vo6(4);
                                            vo6Var.p0 = -ic2Var3.z0;
                                            TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                            ic2Var3.presentFragment(vo6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = ic2Var3.z0;
                                        b3c b3cVar72 = ic2Var3.L;
                                        boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                        xc2 xc2Var = new xc2(null);
                                        xc2Var.Q = new ArrayList();
                                        xc2Var.R = new ArrayList();
                                        xc2Var.T = new ArrayList();
                                        xc2Var.g0 = true;
                                        xc2Var.j0 = new ArrayList();
                                        xc2Var.s0 = new HashMap();
                                        xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                        xc2Var.w0 = false;
                                        xc2Var.d0 = j52;
                                        xc2Var.r0 = z72;
                                        TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                        xc2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xc2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xc2Var.k0(false);
                                            }
                                        }
                                        ic2Var3.presentFragment(xc2Var);
                                        break;
                                    case 17:
                                        long j6 = ic2Var3.z0;
                                        sd2 sd2Var = new sd2(null);
                                        sd2Var.w = new ArrayList();
                                        sd2Var.S = false;
                                        sd2Var.T = false;
                                        sd2Var.I = j6;
                                        TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                        sd2Var.f = M02;
                                        sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                        sd2Var.h = ic2Var3.B0;
                                        ic2Var3.presentFragment(sd2Var);
                                        break;
                                    case 18:
                                        wy8 wy8Var = new wy8(ic2Var3.z0);
                                        wy8Var.s = new bc2(ic2Var3, b52);
                                        ic2Var3.presentFragment(wy8Var);
                                        break;
                                    case 19:
                                        ic2Var3.m0();
                                        break;
                                    case 20:
                                        jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                        jn5Var.c = ic2Var3.P0;
                                        jn5Var.p0 = ic2Var3;
                                        ic2Var3.presentFragment(jn5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ic2Var3.z0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                        mj2 mj2Var3 = new mj2(bundle4);
                                        mj2Var3.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var3);
                                        break;
                                    case 22:
                                        fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                        fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                        ic2Var3.presentFragment(fw6Var);
                                        break;
                                    case 23:
                                        if (!dg2.V(ic2Var3.A0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ic2Var3.z0);
                                            ng2 ng2Var = new ng2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                            ng2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ng2Var.a == null) {
                                                    ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                                }
                                                ng2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ng2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ng2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ng2Var.w = (byte) 1;
                                                }
                                            }
                                            ic2Var3.presentFragment(ng2Var);
                                            break;
                                        } else {
                                            ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = le9.j(9, "chatMode");
                                        j7.putLong("chat_id", ic2Var3.z0);
                                        j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                        ic2Var3.presentFragment(new zw1(j7));
                                        break;
                                }
                            }
                        });
                        ic2Var.k0();
                    }
                    b3c b3cVar19 = new b3c(context2);
                    ic2Var.a0 = b3cVar19;
                    final byte b18 = 0;
                    m7c.Q(b3cVar19, j6c.K0(false), null, m7c.M(i8));
                    ic2Var.a0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                        public final /* synthetic */ ic2 b;

                        {
                            this.b = ic2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b18;
                            byte b52 = 4;
                            qy5 qy5Var = null;
                            ic2 ic2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ic2Var3.z0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    mj2 mj2Var = new mj2(bundle);
                                    mj2Var.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var);
                                    break;
                                case 1:
                                    ec2 ec2Var = ic2Var3.U0;
                                    long j42 = ic2Var3.F0;
                                    if (!ic2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ic2Var3.z0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    mj2 mj2Var2 = new mj2(bundle2);
                                    mj2Var2.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var2);
                                    break;
                                case 3:
                                    ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                    break;
                                case 4:
                                    ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                    break;
                                case 5:
                                    ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                    break;
                                case 6:
                                    ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ic2Var3.F0);
                                    ic2Var3.presentFragment(new ch1(bundle3));
                                    break;
                                case 8:
                                    ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                    break;
                                case 9:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                    break;
                                case 10:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                    break;
                                case 11:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                    break;
                                case 12:
                                    ic2Var3.u0();
                                    break;
                                case 13:
                                    ic2Var3.p0();
                                    break;
                                case 14:
                                    ic2 ic2Var4 = this.b;
                                    ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (cm.K1(ic2Var3)) {
                                        vo6 vo6Var = new vo6(4);
                                        vo6Var.p0 = -ic2Var3.z0;
                                        TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                        ic2Var3.presentFragment(vo6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = ic2Var3.z0;
                                    b3c b3cVar72 = ic2Var3.L;
                                    boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                    xc2 xc2Var = new xc2(null);
                                    xc2Var.Q = new ArrayList();
                                    xc2Var.R = new ArrayList();
                                    xc2Var.T = new ArrayList();
                                    xc2Var.g0 = true;
                                    xc2Var.j0 = new ArrayList();
                                    xc2Var.s0 = new HashMap();
                                    xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                    xc2Var.w0 = false;
                                    xc2Var.d0 = j52;
                                    xc2Var.r0 = z72;
                                    TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                    xc2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xc2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xc2Var.k0(false);
                                        }
                                    }
                                    ic2Var3.presentFragment(xc2Var);
                                    break;
                                case 17:
                                    long j6 = ic2Var3.z0;
                                    sd2 sd2Var = new sd2(null);
                                    sd2Var.w = new ArrayList();
                                    sd2Var.S = false;
                                    sd2Var.T = false;
                                    sd2Var.I = j6;
                                    TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                    sd2Var.f = M02;
                                    sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                    sd2Var.h = ic2Var3.B0;
                                    ic2Var3.presentFragment(sd2Var);
                                    break;
                                case 18:
                                    wy8 wy8Var = new wy8(ic2Var3.z0);
                                    wy8Var.s = new bc2(ic2Var3, b52);
                                    ic2Var3.presentFragment(wy8Var);
                                    break;
                                case 19:
                                    ic2Var3.m0();
                                    break;
                                case 20:
                                    jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                    jn5Var.c = ic2Var3.P0;
                                    jn5Var.p0 = ic2Var3;
                                    ic2Var3.presentFragment(jn5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ic2Var3.z0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                    mj2 mj2Var3 = new mj2(bundle4);
                                    mj2Var3.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var3);
                                    break;
                                case 22:
                                    fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                    fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                    ic2Var3.presentFragment(fw6Var);
                                    break;
                                case 23:
                                    if (!dg2.V(ic2Var3.A0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ic2Var3.z0);
                                        ng2 ng2Var = new ng2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                        ng2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ng2Var.a == null) {
                                                ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                            }
                                            ng2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ng2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ng2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ng2Var.w = (byte) 1;
                                            }
                                        }
                                        ic2Var3.presentFragment(ng2Var);
                                        break;
                                    } else {
                                        ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = le9.j(9, "chatMode");
                                    j7.putLong("chat_id", ic2Var3.z0);
                                    j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                    ic2Var3.presentFragment(new zw1(j7));
                                    break;
                            }
                        }
                    });
                    b3c b3cVar20 = new b3c(context2);
                    ic2Var.X = b3cVar20;
                    m7c.Q(b3cVar20, j6c.K0(false), null, m7c.M(i8));
                    final byte b19 = 2;
                    ic2Var.X.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                        public final /* synthetic */ ic2 b;

                        {
                            this.b = ic2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b19;
                            byte b52 = 4;
                            qy5 qy5Var = null;
                            ic2 ic2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ic2Var3.z0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    mj2 mj2Var = new mj2(bundle);
                                    mj2Var.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var);
                                    break;
                                case 1:
                                    ec2 ec2Var = ic2Var3.U0;
                                    long j42 = ic2Var3.F0;
                                    if (!ic2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ic2Var3.z0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    mj2 mj2Var2 = new mj2(bundle2);
                                    mj2Var2.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var2);
                                    break;
                                case 3:
                                    ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                    break;
                                case 4:
                                    ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                    break;
                                case 5:
                                    ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                    break;
                                case 6:
                                    ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ic2Var3.F0);
                                    ic2Var3.presentFragment(new ch1(bundle3));
                                    break;
                                case 8:
                                    ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                    break;
                                case 9:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                    break;
                                case 10:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                    break;
                                case 11:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                    break;
                                case 12:
                                    ic2Var3.u0();
                                    break;
                                case 13:
                                    ic2Var3.p0();
                                    break;
                                case 14:
                                    ic2 ic2Var4 = this.b;
                                    ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (cm.K1(ic2Var3)) {
                                        vo6 vo6Var = new vo6(4);
                                        vo6Var.p0 = -ic2Var3.z0;
                                        TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                        ic2Var3.presentFragment(vo6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = ic2Var3.z0;
                                    b3c b3cVar72 = ic2Var3.L;
                                    boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                    xc2 xc2Var = new xc2(null);
                                    xc2Var.Q = new ArrayList();
                                    xc2Var.R = new ArrayList();
                                    xc2Var.T = new ArrayList();
                                    xc2Var.g0 = true;
                                    xc2Var.j0 = new ArrayList();
                                    xc2Var.s0 = new HashMap();
                                    xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                    xc2Var.w0 = false;
                                    xc2Var.d0 = j52;
                                    xc2Var.r0 = z72;
                                    TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                    xc2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xc2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xc2Var.k0(false);
                                        }
                                    }
                                    ic2Var3.presentFragment(xc2Var);
                                    break;
                                case 17:
                                    long j6 = ic2Var3.z0;
                                    sd2 sd2Var = new sd2(null);
                                    sd2Var.w = new ArrayList();
                                    sd2Var.S = false;
                                    sd2Var.T = false;
                                    sd2Var.I = j6;
                                    TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                    sd2Var.f = M02;
                                    sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                    sd2Var.h = ic2Var3.B0;
                                    ic2Var3.presentFragment(sd2Var);
                                    break;
                                case 18:
                                    wy8 wy8Var = new wy8(ic2Var3.z0);
                                    wy8Var.s = new bc2(ic2Var3, b52);
                                    ic2Var3.presentFragment(wy8Var);
                                    break;
                                case 19:
                                    ic2Var3.m0();
                                    break;
                                case 20:
                                    jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                    jn5Var.c = ic2Var3.P0;
                                    jn5Var.p0 = ic2Var3;
                                    ic2Var3.presentFragment(jn5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ic2Var3.z0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                    mj2 mj2Var3 = new mj2(bundle4);
                                    mj2Var3.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var3);
                                    break;
                                case 22:
                                    fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                    fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                    ic2Var3.presentFragment(fw6Var);
                                    break;
                                case 23:
                                    if (!dg2.V(ic2Var3.A0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ic2Var3.z0);
                                        ng2 ng2Var = new ng2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                        ng2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ng2Var.a == null) {
                                                ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                            }
                                            ng2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ng2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ng2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ng2Var.w = (byte) 1;
                                            }
                                        }
                                        ic2Var3.presentFragment(ng2Var);
                                        break;
                                    } else {
                                        ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = le9.j(9, "chatMode");
                                    j7.putLong("chat_id", ic2Var3.z0);
                                    j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                    ic2Var3.presentFragment(new zw1(j7));
                                    break;
                            }
                        }
                    });
                    if (!dg2.V(ic2Var.A0)) {
                        b3c b3cVar21 = new b3c(context2);
                        ic2Var.Y = b3cVar21;
                        m7c.Q(b3cVar21, j6c.K0(false), null, m7c.M(i8));
                        final byte b20 = 3;
                        ic2Var.Y.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                            public final /* synthetic */ ic2 b;

                            {
                                this.b = ic2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b20;
                                byte b52 = 4;
                                qy5 qy5Var = null;
                                ic2 ic2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ic2Var3.z0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        mj2 mj2Var = new mj2(bundle);
                                        mj2Var.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var);
                                        break;
                                    case 1:
                                        ec2 ec2Var = ic2Var3.U0;
                                        long j42 = ic2Var3.F0;
                                        if (!ic2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ic2Var3.z0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        mj2 mj2Var2 = new mj2(bundle2);
                                        mj2Var2.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var2);
                                        break;
                                    case 3:
                                        ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                        break;
                                    case 4:
                                        ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                        break;
                                    case 5:
                                        ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                        break;
                                    case 6:
                                        ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ic2Var3.F0);
                                        ic2Var3.presentFragment(new ch1(bundle3));
                                        break;
                                    case 8:
                                        ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                        break;
                                    case 9:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                        break;
                                    case 10:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                        break;
                                    case 11:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                        break;
                                    case 12:
                                        ic2Var3.u0();
                                        break;
                                    case 13:
                                        ic2Var3.p0();
                                        break;
                                    case 14:
                                        ic2 ic2Var4 = this.b;
                                        ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (cm.K1(ic2Var3)) {
                                            vo6 vo6Var = new vo6(4);
                                            vo6Var.p0 = -ic2Var3.z0;
                                            TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                            ic2Var3.presentFragment(vo6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = ic2Var3.z0;
                                        b3c b3cVar72 = ic2Var3.L;
                                        boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                        xc2 xc2Var = new xc2(null);
                                        xc2Var.Q = new ArrayList();
                                        xc2Var.R = new ArrayList();
                                        xc2Var.T = new ArrayList();
                                        xc2Var.g0 = true;
                                        xc2Var.j0 = new ArrayList();
                                        xc2Var.s0 = new HashMap();
                                        xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                        xc2Var.w0 = false;
                                        xc2Var.d0 = j52;
                                        xc2Var.r0 = z72;
                                        TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                        xc2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xc2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xc2Var.k0(false);
                                            }
                                        }
                                        ic2Var3.presentFragment(xc2Var);
                                        break;
                                    case 17:
                                        long j6 = ic2Var3.z0;
                                        sd2 sd2Var = new sd2(null);
                                        sd2Var.w = new ArrayList();
                                        sd2Var.S = false;
                                        sd2Var.T = false;
                                        sd2Var.I = j6;
                                        TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                        sd2Var.f = M02;
                                        sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                        sd2Var.h = ic2Var3.B0;
                                        ic2Var3.presentFragment(sd2Var);
                                        break;
                                    case 18:
                                        wy8 wy8Var = new wy8(ic2Var3.z0);
                                        wy8Var.s = new bc2(ic2Var3, b52);
                                        ic2Var3.presentFragment(wy8Var);
                                        break;
                                    case 19:
                                        ic2Var3.m0();
                                        break;
                                    case 20:
                                        jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                        jn5Var.c = ic2Var3.P0;
                                        jn5Var.p0 = ic2Var3;
                                        ic2Var3.presentFragment(jn5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ic2Var3.z0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                        mj2 mj2Var3 = new mj2(bundle4);
                                        mj2Var3.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var3);
                                        break;
                                    case 22:
                                        fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                        fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                        ic2Var3.presentFragment(fw6Var);
                                        break;
                                    case 23:
                                        if (!dg2.V(ic2Var3.A0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ic2Var3.z0);
                                            ng2 ng2Var = new ng2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                            ng2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ng2Var.a == null) {
                                                    ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                                }
                                                ng2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ng2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ng2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ng2Var.w = (byte) 1;
                                                }
                                            }
                                            ic2Var3.presentFragment(ng2Var);
                                            break;
                                        } else {
                                            ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = le9.j(9, "chatMode");
                                        j7.putLong("chat_id", ic2Var3.z0);
                                        j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                        ic2Var3.presentFragment(new zw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    b3c b3cVar22 = new b3c(context2);
                    ic2Var.d0 = b3cVar22;
                    b3cVar22.o(R.drawable.menu_feature_premium, i0(on6.L0(2131752440)), false);
                    m7c.Q(ic2Var.d0, j6c.K0(false), null, m7c.M(i8));
                    final byte b21 = 4;
                    ic2Var.d0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                        public final /* synthetic */ ic2 b;

                        {
                            this.b = ic2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b21;
                            byte b52 = 4;
                            qy5 qy5Var = null;
                            ic2 ic2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ic2Var3.z0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    mj2 mj2Var = new mj2(bundle);
                                    mj2Var.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var);
                                    break;
                                case 1:
                                    ec2 ec2Var = ic2Var3.U0;
                                    long j42 = ic2Var3.F0;
                                    if (!ic2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, ic2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ic2Var3.z0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    mj2 mj2Var2 = new mj2(bundle2);
                                    mj2Var2.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var2);
                                    break;
                                case 3:
                                    ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                    break;
                                case 4:
                                    ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                    break;
                                case 5:
                                    ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                    break;
                                case 6:
                                    ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ic2Var3.F0);
                                    ic2Var3.presentFragment(new ch1(bundle3));
                                    break;
                                case 8:
                                    ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                    break;
                                case 9:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                    break;
                                case 10:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                    break;
                                case 11:
                                    l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                    break;
                                case 12:
                                    ic2Var3.u0();
                                    break;
                                case 13:
                                    ic2Var3.p0();
                                    break;
                                case 14:
                                    ic2 ic2Var4 = this.b;
                                    ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (cm.K1(ic2Var3)) {
                                        vo6 vo6Var = new vo6(4);
                                        vo6Var.p0 = -ic2Var3.z0;
                                        TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                        ic2Var3.presentFragment(vo6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = ic2Var3.z0;
                                    b3c b3cVar72 = ic2Var3.L;
                                    boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                    xc2 xc2Var = new xc2(null);
                                    xc2Var.Q = new ArrayList();
                                    xc2Var.R = new ArrayList();
                                    xc2Var.T = new ArrayList();
                                    xc2Var.g0 = true;
                                    xc2Var.j0 = new ArrayList();
                                    xc2Var.s0 = new HashMap();
                                    xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                    xc2Var.w0 = false;
                                    xc2Var.d0 = j52;
                                    xc2Var.r0 = z72;
                                    TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                    xc2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xc2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xc2Var.k0(false);
                                        }
                                    }
                                    ic2Var3.presentFragment(xc2Var);
                                    break;
                                case 17:
                                    long j6 = ic2Var3.z0;
                                    sd2 sd2Var = new sd2(null);
                                    sd2Var.w = new ArrayList();
                                    sd2Var.S = false;
                                    sd2Var.T = false;
                                    sd2Var.I = j6;
                                    TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                    sd2Var.f = M02;
                                    sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                    sd2Var.h = ic2Var3.B0;
                                    ic2Var3.presentFragment(sd2Var);
                                    break;
                                case 18:
                                    wy8 wy8Var = new wy8(ic2Var3.z0);
                                    wy8Var.s = new bc2(ic2Var3, b52);
                                    ic2Var3.presentFragment(wy8Var);
                                    break;
                                case 19:
                                    ic2Var3.m0();
                                    break;
                                case 20:
                                    jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                    jn5Var.c = ic2Var3.P0;
                                    jn5Var.p0 = ic2Var3;
                                    ic2Var3.presentFragment(jn5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ic2Var3.z0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                    mj2 mj2Var3 = new mj2(bundle4);
                                    mj2Var3.J0(ic2Var3.B0);
                                    ic2Var3.presentFragment(mj2Var3);
                                    break;
                                case 22:
                                    fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                    fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                    ic2Var3.presentFragment(fw6Var);
                                    break;
                                case 23:
                                    if (!dg2.V(ic2Var3.A0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ic2Var3.z0);
                                        ng2 ng2Var = new ng2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                        ng2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ng2Var.a == null) {
                                                ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                            }
                                            ng2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ng2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ng2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ng2Var.w = (byte) 1;
                                            }
                                        }
                                        ic2Var3.presentFragment(ng2Var);
                                        break;
                                    } else {
                                        ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = le9.j(9, "chatMode");
                                    j7.putLong("chat_id", ic2Var3.z0);
                                    j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                    ic2Var3.presentFragment(new zw1(j7));
                                    break;
                            }
                        }
                    });
                    ic2Var.d0.setVisibility(8);
                    if (!dg2.T(ic2Var.A0) || ic2Var.A0.gigagroup) {
                        b3c b3cVar23 = new b3c(context2);
                        ic2Var.c0 = b3cVar23;
                        b3cVar23.o(R.drawable.msg_log, on6.L0(2131751038), false);
                        m7c.Q(ic2Var.c0, j6c.K0(false), null, m7c.M(i8));
                        final byte b22 = 5;
                        ic2Var.c0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                            public final /* synthetic */ ic2 b;

                            {
                                this.b = ic2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b22;
                                byte b52 = 4;
                                qy5 qy5Var = null;
                                ic2 ic2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ic2Var3.z0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        mj2 mj2Var = new mj2(bundle);
                                        mj2Var.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var);
                                        break;
                                    case 1:
                                        ec2 ec2Var = ic2Var3.U0;
                                        long j42 = ic2Var3.F0;
                                        if (!ic2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ic2Var3.z0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        mj2 mj2Var2 = new mj2(bundle2);
                                        mj2Var2.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var2);
                                        break;
                                    case 3:
                                        ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                        break;
                                    case 4:
                                        ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                        break;
                                    case 5:
                                        ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                        break;
                                    case 6:
                                        ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ic2Var3.F0);
                                        ic2Var3.presentFragment(new ch1(bundle3));
                                        break;
                                    case 8:
                                        ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                        break;
                                    case 9:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                        break;
                                    case 10:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                        break;
                                    case 11:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                        break;
                                    case 12:
                                        ic2Var3.u0();
                                        break;
                                    case 13:
                                        ic2Var3.p0();
                                        break;
                                    case 14:
                                        ic2 ic2Var4 = this.b;
                                        ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (cm.K1(ic2Var3)) {
                                            vo6 vo6Var = new vo6(4);
                                            vo6Var.p0 = -ic2Var3.z0;
                                            TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                            ic2Var3.presentFragment(vo6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = ic2Var3.z0;
                                        b3c b3cVar72 = ic2Var3.L;
                                        boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                        xc2 xc2Var = new xc2(null);
                                        xc2Var.Q = new ArrayList();
                                        xc2Var.R = new ArrayList();
                                        xc2Var.T = new ArrayList();
                                        xc2Var.g0 = true;
                                        xc2Var.j0 = new ArrayList();
                                        xc2Var.s0 = new HashMap();
                                        xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                        xc2Var.w0 = false;
                                        xc2Var.d0 = j52;
                                        xc2Var.r0 = z72;
                                        TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                        xc2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xc2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xc2Var.k0(false);
                                            }
                                        }
                                        ic2Var3.presentFragment(xc2Var);
                                        break;
                                    case 17:
                                        long j6 = ic2Var3.z0;
                                        sd2 sd2Var = new sd2(null);
                                        sd2Var.w = new ArrayList();
                                        sd2Var.S = false;
                                        sd2Var.T = false;
                                        sd2Var.I = j6;
                                        TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                        sd2Var.f = M02;
                                        sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                        sd2Var.h = ic2Var3.B0;
                                        ic2Var3.presentFragment(sd2Var);
                                        break;
                                    case 18:
                                        wy8 wy8Var = new wy8(ic2Var3.z0);
                                        wy8Var.s = new bc2(ic2Var3, b52);
                                        ic2Var3.presentFragment(wy8Var);
                                        break;
                                    case 19:
                                        ic2Var3.m0();
                                        break;
                                    case 20:
                                        jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                        jn5Var.c = ic2Var3.P0;
                                        jn5Var.p0 = ic2Var3;
                                        ic2Var3.presentFragment(jn5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ic2Var3.z0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                        mj2 mj2Var3 = new mj2(bundle4);
                                        mj2Var3.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var3);
                                        break;
                                    case 22:
                                        fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                        fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                        ic2Var3.presentFragment(fw6Var);
                                        break;
                                    case 23:
                                        if (!dg2.V(ic2Var3.A0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ic2Var3.z0);
                                            ng2 ng2Var = new ng2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                            ng2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ng2Var.a == null) {
                                                    ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                                }
                                                ng2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ng2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ng2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ng2Var.w = (byte) 1;
                                                }
                                            }
                                            ic2Var3.presentFragment(ng2Var);
                                            break;
                                        } else {
                                            ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = le9.j(9, "chatMode");
                                        j7.putLong("chat_id", ic2Var3.z0);
                                        j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                        ic2Var3.presentFragment(new zw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    if (dg2.R(ic2Var.A0)) {
                        b3c b3cVar24 = new b3c(context2);
                        ic2Var.e0 = b3cVar24;
                        b3cVar24.o(R.drawable.msg_stats, on6.L0(2131744415), true);
                        m7c.Q(ic2Var.e0, j6c.K0(false), null, m7c.M(i8));
                        final byte b23 = 6;
                        ic2Var.e0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                            public final /* synthetic */ ic2 b;

                            {
                                this.b = ic2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b23;
                                byte b52 = 4;
                                qy5 qy5Var = null;
                                ic2 ic2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ic2Var3.z0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        mj2 mj2Var = new mj2(bundle);
                                        mj2Var.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var);
                                        break;
                                    case 1:
                                        ec2 ec2Var = ic2Var3.U0;
                                        long j42 = ic2Var3.F0;
                                        if (!ic2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, ic2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ic2Var3.z0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        mj2 mj2Var2 = new mj2(bundle2);
                                        mj2Var2.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var2);
                                        break;
                                    case 3:
                                        ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                                        break;
                                    case 4:
                                        ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                                        break;
                                    case 5:
                                        ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                                        break;
                                    case 6:
                                        ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ic2Var3.F0);
                                        ic2Var3.presentFragment(new ch1(bundle3));
                                        break;
                                    case 8:
                                        ic2Var3.presentFragment(new fc(ic2Var3.F0));
                                        break;
                                    case 9:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                                        break;
                                    case 10:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                                        break;
                                    case 11:
                                        l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                                        break;
                                    case 12:
                                        ic2Var3.u0();
                                        break;
                                    case 13:
                                        ic2Var3.p0();
                                        break;
                                    case 14:
                                        ic2 ic2Var4 = this.b;
                                        ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (cm.K1(ic2Var3)) {
                                            vo6 vo6Var = new vo6(4);
                                            vo6Var.p0 = -ic2Var3.z0;
                                            TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                            ic2Var3.presentFragment(vo6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = ic2Var3.z0;
                                        b3c b3cVar72 = ic2Var3.L;
                                        boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                                        xc2 xc2Var = new xc2(null);
                                        xc2Var.Q = new ArrayList();
                                        xc2Var.R = new ArrayList();
                                        xc2Var.T = new ArrayList();
                                        xc2Var.g0 = true;
                                        xc2Var.j0 = new ArrayList();
                                        xc2Var.s0 = new HashMap();
                                        xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                                        xc2Var.w0 = false;
                                        xc2Var.d0 = j52;
                                        xc2Var.r0 = z72;
                                        TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                                        xc2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xc2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xc2Var.k0(false);
                                            }
                                        }
                                        ic2Var3.presentFragment(xc2Var);
                                        break;
                                    case 17:
                                        long j6 = ic2Var3.z0;
                                        sd2 sd2Var = new sd2(null);
                                        sd2Var.w = new ArrayList();
                                        sd2Var.S = false;
                                        sd2Var.T = false;
                                        sd2Var.I = j6;
                                        TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                                        sd2Var.f = M02;
                                        sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                                        sd2Var.h = ic2Var3.B0;
                                        ic2Var3.presentFragment(sd2Var);
                                        break;
                                    case 18:
                                        wy8 wy8Var = new wy8(ic2Var3.z0);
                                        wy8Var.s = new bc2(ic2Var3, b52);
                                        ic2Var3.presentFragment(wy8Var);
                                        break;
                                    case 19:
                                        ic2Var3.m0();
                                        break;
                                    case 20:
                                        jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                                        jn5Var.c = ic2Var3.P0;
                                        jn5Var.p0 = ic2Var3;
                                        ic2Var3.presentFragment(jn5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ic2Var3.z0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                                        mj2 mj2Var3 = new mj2(bundle4);
                                        mj2Var3.J0(ic2Var3.B0);
                                        ic2Var3.presentFragment(mj2Var3);
                                        break;
                                    case 22:
                                        fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                                        fw6Var.t0(chatFull7, chatFull7.exported_invite);
                                        ic2Var3.presentFragment(fw6Var);
                                        break;
                                    case 23:
                                        if (!dg2.V(ic2Var3.A0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ic2Var3.z0);
                                            ng2 ng2Var = new ng2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                            ng2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ng2Var.a == null) {
                                                    ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                                }
                                                ng2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ng2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ng2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ng2Var.w = (byte) 1;
                                                }
                                            }
                                            ic2Var3.presentFragment(ng2Var);
                                            break;
                                        } else {
                                            ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = le9.j(9, "chatMode");
                                        j7.putLong("chat_id", ic2Var3.z0);
                                        j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                                        ic2Var3.presentFragment(new zw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    ic2Var.V.addView(ic2Var.S, zdf.o(-1, -2));
                    b3cVar = ic2Var.i0;
                    if (b3cVar != null) {
                        ic2Var.V.addView(b3cVar, zdf.o(-1, -2));
                    }
                    if (!ic2Var.M0 && !ic2Var.A0.gigagroup) {
                        ic2Var.V.addView(ic2Var.b0, zdf.o(-1, -2));
                    }
                    if (!ic2Var.M0) {
                        ic2Var.V.addView(ic2Var.Z, zdf.o(-1, -2));
                    }
                    ic2Var.V.addView(ic2Var.a0, zdf.o(-1, -2));
                    ic2Var.V.addView(ic2Var.X, zdf.o(-1, -2));
                    b3cVar2 = ic2Var.Y;
                    if (b3cVar2 != null && (chatFull = ic2Var.B0) != null && chatFull.requests_pending > 0) {
                        ic2Var.V.addView(b3cVar2, zdf.o(-1, -2));
                    }
                    if (ic2Var.M0) {
                        ic2Var.V.addView(ic2Var.Z, zdf.o(-1, -2));
                    }
                    if (!ic2Var.M0 || ic2Var.A0.gigagroup) {
                        i5 = -2;
                        ic2Var.V.addView(ic2Var.b0, zdf.o(-1, -2));
                    } else {
                        i5 = -2;
                    }
                    b3cVar3 = ic2Var.e0;
                    if (b3cVar3 != null) {
                        ic2Var.V.addView(b3cVar3, zdf.o(-1, i5));
                    }
                    b3cVar4 = ic2Var.c0;
                    if (b3cVar4 != null) {
                        ic2Var.V.addView(b3cVar4, zdf.o(-1, i5));
                    }
                    b3cVar5 = ic2Var.d0;
                    if (b3cVar5 != null) {
                        ic2Var.V.addView(b3cVar5, zdf.o(-1, i5));
                    }
                    if (ic2Var.d0 != null && ic2Var.getMessagesController().q4.M2.f() && dg2.V(ic2Var.A0)) {
                        ic2Var.d0.setVisibility(0);
                    }
                    b3cVar6 = ic2Var.c0;
                    if (b3cVar6 != null) {
                        b3c b3cVar25 = ic2Var.d0;
                        b3cVar6.setNeedDivider(b3cVar25 != null && b3cVar25.getVisibility() == 0);
                    }
                }
            }
            i4 = 0;
            b3cVar15.setVisibility(i4);
            final byte b142 = 21;
            ic2Var.b0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b142;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            b3c b3cVar162 = new b3c(context2);
            ic2Var.Z = b3cVar162;
            m7c.Q(b3cVar162, j6c.K0(false), null, m7c.M(i8));
            final byte b152 = 22;
            ic2Var.Z.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b152;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            b3c b3cVar172 = new b3c(context2);
            ic2Var.S = b3cVar172;
            m7c.Q(b3cVar172, j6c.K0(false), null, m7c.M(i8));
            final byte b162 = 23;
            ic2Var.S.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b162;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            if (dg2.y(28, ic2Var.A0)) {
            }
            b3c b3cVar192 = new b3c(context2);
            ic2Var.a0 = b3cVar192;
            final byte b182 = 0;
            m7c.Q(b3cVar192, j6c.K0(false), null, m7c.M(i8));
            ic2Var.a0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b182;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            b3c b3cVar202 = new b3c(context2);
            ic2Var.X = b3cVar202;
            m7c.Q(b3cVar202, j6c.K0(false), null, m7c.M(i8));
            final byte b192 = 2;
            ic2Var.X.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b192;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            if (!dg2.V(ic2Var.A0)) {
            }
            b3c b3cVar222 = new b3c(context2);
            ic2Var.d0 = b3cVar222;
            b3cVar222.o(R.drawable.menu_feature_premium, i0(on6.L0(2131752440)), false);
            m7c.Q(ic2Var.d0, j6c.K0(false), null, m7c.M(i8));
            final byte b212 = 4;
            ic2Var.d0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b212;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            ic2Var.d0.setVisibility(8);
            if (!dg2.T(ic2Var.A0)) {
            }
            b3c b3cVar232 = new b3c(context2);
            ic2Var.c0 = b3cVar232;
            b3cVar232.o(R.drawable.msg_log, on6.L0(2131751038), false);
            m7c.Q(ic2Var.c0, j6c.K0(false), null, m7c.M(i8));
            final byte b222 = 5;
            ic2Var.c0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b222;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            if (dg2.R(ic2Var.A0)) {
            }
            ic2Var.V.addView(ic2Var.S, zdf.o(-1, -2));
            b3cVar = ic2Var.i0;
            if (b3cVar != null) {
            }
            if (!ic2Var.M0) {
                ic2Var.V.addView(ic2Var.b0, zdf.o(-1, -2));
            }
            if (!ic2Var.M0) {
            }
            ic2Var.V.addView(ic2Var.a0, zdf.o(-1, -2));
            ic2Var.V.addView(ic2Var.X, zdf.o(-1, -2));
            b3cVar2 = ic2Var.Y;
            if (b3cVar2 != null) {
                ic2Var.V.addView(b3cVar2, zdf.o(-1, -2));
            }
            if (ic2Var.M0) {
            }
            if (ic2Var.M0) {
            }
            i5 = -2;
            ic2Var.V.addView(ic2Var.b0, zdf.o(-1, -2));
            b3cVar3 = ic2Var.e0;
            if (b3cVar3 != null) {
            }
            b3cVar4 = ic2Var.c0;
            if (b3cVar4 != null) {
            }
            b3cVar5 = ic2Var.d0;
            if (b3cVar5 != null) {
            }
            if (ic2Var.d0 != null) {
                ic2Var.d0.setVisibility(0);
            }
            b3cVar6 = ic2Var.c0;
            if (b3cVar6 != null) {
            }
        }
        if (ic2Var.G0 != null) {
            b3c b3cVar26 = new b3c(context2);
            ic2Var.o0 = b3cVar26;
            w2a K02 = j6c.K0(false);
            int i9 = j6c.c6;
            m7c.Q(b3cVar26, K02, null, m7c.M(i9));
            ic2Var.o0.setPrioritizeTitleOverValue(true);
            ic2Var.V.addView(ic2Var.o0, zdf.o(-1, -2));
            final byte b24 = 7;
            ic2Var.o0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b24;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            ic2Var.E0();
            b3c b3cVar27 = new b3c(context2);
            ic2Var.r0 = b3cVar27;
            m7c.Q(b3cVar27, j6c.K0(false), null, m7c.M(i9));
            ic2Var.r0.s(i0(on6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            ic2Var.V.addView(ic2Var.r0, zdf.o(-1, -2));
            ic2Var.r0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b13;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            ic2Var.r0.h(45, ic2Var.H0 == null, false);
            TLRPC.UserFull userFull = ic2Var.H0;
            if (userFull != null) {
                b3c b3cVar28 = ic2Var.r0;
                if (userFull.starref_program == null) {
                    format = on6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                b3cVar28.w(format, z2);
            }
            if (!ic2Var.getMessagesController().q4.L2.f()) {
                ic2Var.r0.setVisibility(8);
            }
            b3c b3cVar29 = new b3c(context2);
            ic2Var.s0 = b3cVar29;
            m7c.Q(b3cVar29, j6c.K0(false), null, m7c.M(i9));
            ic2Var.s0.o(R.drawable.msg_log, on6.L0(2131753079), true);
            ic2Var.V.addView(ic2Var.s0, zdf.o(-1, -2));
            final byte b25 = 9;
            ic2Var.s0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b25;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            b3c b3cVar30 = new b3c(context2);
            ic2Var.t0 = b3cVar30;
            m7c.Q(b3cVar30, j6c.K0(false), null, m7c.M(i9));
            ic2Var.t0.o(R.drawable.msg_media, on6.L0(2131753080), true);
            ic2Var.V.addView(ic2Var.t0, zdf.o(-1, -2));
            final byte b26 = 10;
            ic2Var.t0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b26;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            b3c b3cVar31 = new b3c(context2);
            ic2Var.u0 = b3cVar31;
            m7c.Q(b3cVar31, j6c.K0(false), null, m7c.M(i9));
            ic2Var.u0.o(R.drawable.msg_bot, on6.L0(2131753088), true);
            ic2Var.V.addView(ic2Var.u0, zdf.o(-1, -2));
            final byte b27 = 11;
            ic2Var.u0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b27;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = ic2Var.A0;
        if (chat4 != null) {
            if (!dg2.N(chat4)) {
                ic2Var.V.setVisibility(8);
                ic2Var.K.setVisibility(8);
            }
            t1Var.addView(new aua(context2), zdf.o(-1, -2));
        } else if (ic2Var.G0 != null) {
            ic2Var.v0 = new r3c(12, ic2Var.resourceProvider, context2);
            String L0 = on6.L0(2131753030);
            SpannableString valueOf = SpannableString.valueOf(L0);
            int indexOf = L0.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new hc2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ic2Var.v0.setText(valueOf);
            t1Var.addView(ic2Var.v0, zdf.o(-1, -2));
            b3c b3cVar32 = new b3c(context2);
            ic2Var.x0 = b3cVar32;
            w2a K03 = j6c.K0(true);
            i7c M = m7c.M(i);
            int i10 = j6c.c6;
            m7c.Q(b3cVar32, K03, M, m7c.M(i10));
            ic2Var.x0.o(R.drawable.menu_factcheck, on6.L0(2131752904), false);
            b3c b3cVar33 = ic2Var.x0;
            int i11 = j6c.k6;
            b3cVar33.g(i11, i11);
            t1Var.addView(ic2Var.x0, zdf.o(-1, -2));
            final byte b28 = 13;
            ic2Var.x0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b28;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j6 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j6;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j6));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j7 = le9.j(9, "chatMode");
                            j7.putLong("chat_id", ic2Var3.z0);
                            j7.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j7));
                            break;
                    }
                }
            });
            r3c r3cVar2 = new r3c(12, ic2Var.resourceProvider, context2);
            ic2Var.w0 = r3cVar2;
            r3cVar2.setFixedSize(12);
            t1Var.addView(ic2Var.w0, zdf.o(-1, -2));
            b3c b3cVar34 = ic2Var.x0;
            TLRPC.UserFull userFull2 = ic2Var.H0;
            b3cVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            r3c r3cVar3 = ic2Var.w0;
            TLRPC.UserFull userFull3 = ic2Var.H0;
            r3cVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ic2Var.G0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ic2Var.W = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(ic2Var.W, zdf.o(-1, -2));
                qq5 qq5Var = new qq5(context2);
                qq5Var.setText(on6.L0(2131753099));
                ic2Var.W.addView(qq5Var, zdf.o(-1, -2));
                b3c b3cVar35 = new b3c(context2);
                ic2Var.p0 = b3cVar35;
                m7c.Q(b3cVar35, j6c.K0(false), null, m7c.M(i10));
                ic2Var.p0.setPrioritizeTitleOverValue(true);
                ic2Var.W.addView(ic2Var.p0, zdf.o(-1, -2));
                final hv0 g = hv0.g(ic2Var.currentAccount);
                final byte b29 = 0;
                ic2Var.p0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: wb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = ic2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        byte b30 = b29;
                        hv0 hv0Var = g;
                        ic2 ic2Var3 = this.b;
                        switch (b30) {
                            case 0:
                                long j6 = ic2Var3.F0;
                                if (hv0Var.h(j6, false) != null) {
                                    ic2Var3.presentFragment(new xu0(1, j6));
                                    break;
                                }
                                break;
                            default:
                                long j7 = ic2Var3.F0;
                                if (hv0Var.h(j7, false) != null) {
                                    ic2Var3.presentFragment(new xu0(0, j7));
                                    break;
                                }
                                break;
                        }
                    }
                });
                long j6 = j;
                if (g.m(j6)) {
                    long i12 = g.i(j6);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i12 > 0) {
                        double d = i12 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) cm.p0((int) d, 0));
                        } else {
                            i3 = i10;
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            charSequence = "";
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            ic2Var.p0.s(on6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i3 = i10;
                    charSequence = "";
                    ic2Var.p0.s(on6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new xm6(cm.M(30.0f), ic2Var.p0.c), 0, spannableStringBuilder2.length(), 33);
                    ic2Var.p0.s(on6.L0(2131753097), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i3 = i10;
                    charSequence = "";
                }
                ic2Var.p0.setVisibility(g.b(j6) ? 0 : 8);
                b3c b3cVar36 = new b3c(context2);
                ic2Var.q0 = b3cVar36;
                m7c.Q(b3cVar36, j6c.K0(false), null, m7c.M(i3));
                final byte b30 = 1;
                ic2Var.q0.setPrioritizeTitleOverValue(true);
                ic2Var.W.addView(ic2Var.q0, zdf.o(-1, -2));
                ic2Var.q0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: wb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = ic2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        byte b302 = b30;
                        hv0 hv0Var = g;
                        ic2 ic2Var3 = this.b;
                        switch (b302) {
                            case 0:
                                long j62 = ic2Var3.F0;
                                if (hv0Var.h(j62, false) != null) {
                                    ic2Var3.presentFragment(new xu0(1, j62));
                                    break;
                                }
                                break;
                            default:
                                long j7 = ic2Var3.F0;
                                if (hv0Var.h(j7, false) != null) {
                                    ic2Var3.presentFragment(new xu0(0, j7));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j6, false) != null) {
                    b3c b3cVar37 = ic2Var.q0;
                    String L02 = on6.L0(2131753098);
                    if (g.c(j6).amount <= 0) {
                        j1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        j1 = fhb.j1(false, TextUtils.concat("XTR", fhb.Q0(g.c(j6), 0.85f, ' ')), 0.85f, null);
                    }
                    b3cVar37.s(L02, j1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new xm6(cm.M(30.0f), ic2Var.q0.c), 0, spannableStringBuilder3.length(), 33);
                    ic2Var.q0.s(on6.L0(2131753098), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ic2Var.q0.setVisibility(g.a(j6) ? 0 : 8);
                r3c r3cVar4 = new r3c(12, ic2Var.getResourceProvider(), context2);
                r3cVar4.setFixedSize(12);
                r3cVar4.setTag(R.id.fit_width_tag, 1);
                t1Var.addView(r3cVar4, zdf.o(-1, 12));
                ic2Var.W.setVisibility((ic2Var.q0.getVisibility() == 0 || ic2Var.p0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = ic2Var.A0;
        if ((chat5 == null || !chat5.creator) && !((user = ic2Var.G0) != null && user.bot && user.bot_can_edit)) {
            ic2Var2 = ic2Var;
        } else {
            if (chat5 != null) {
                j2 = chat5.linked_community_id;
                j3 = -chat5.id;
            } else {
                TLRPC.User user3 = ic2Var.G0;
                j2 = user3.linked_community_id;
                j3 = user3.id;
            }
            final long j7 = j2;
            final boolean z9 = ic2Var.G0 != null;
            if (j7 != 0) {
                pr2 pr2Var = new pr2(context2, ic2Var.resourceProvider);
                ic2Var.k0 = pr2Var;
                pr2Var.a(ic2Var.currentAccount, ic2Var.getMessagesController().M0(Long.valueOf(j7)));
                pr2 pr2Var2 = ic2Var.k0;
                final byte b31 = 0;
                w2a K04 = j6c.K0(false);
                int i13 = j6c.c6;
                m7c.Q(pr2Var2, K04, null, m7c.M(i13));
                ic2Var.k0.setOnClickListener(new View.OnClickListener(ic2Var) { // from class: xb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = ic2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (b31) {
                            case 0:
                                ic2 ic2Var3 = this.b;
                                ep7 messagesController = ic2Var3.getMessagesController();
                                long j8 = j7;
                                if (!dg2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    ic2Var3.showDialog(new ns2(ic2Var3, j8, null, null));
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new nr2(ny6.i(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new gr2(ny6.i(j7, "dialog_id")));
                                break;
                        }
                    }
                });
                t1Var.addView(ic2Var.k0, zdf.o(-1, -2));
                b3c b3cVar38 = new b3c(context2);
                ic2Var.m0 = b3cVar38;
                b3cVar38.o(R.drawable.outline_community_remove_24, on6.L0(z9 ? 2131751843 : ic2Var.M0 ? 2131751842 : 2131751841), false);
                b3c b3cVar39 = ic2Var.m0;
                int i14 = j6c.j7;
                b3cVar39.g(i14, i14);
                m7c.Q(ic2Var.m0, j6c.K0(false), null, m7c.M(i13));
                ic2Var2 = ic2Var;
                ic2Var.m0.setOnClickListener(new View.OnClickListener() { // from class: yb2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        String M0 = on6.M0(2131751874, null);
                        ic2 ic2Var3 = ic2.this;
                        ek.s0(ic2Var3, M0, on6.M0(z9 ? 2131751876 : ic2Var3.M0 ? 2131751875 : 2131751873, null), on6.M0(2131745927, null), true, new o40(ic2Var3, j3, j7, (byte) 2));
                    }
                });
                t1Var.addView(ic2Var2.m0, zdf.o(-1, -2));
                r3c r3cVar5 = new r3c(12, ic2Var2.getResourceProvider(), context2);
                ic2Var2.n0 = r3cVar5;
                r3cVar5.setFixedSize(14);
                ic2Var2.n0.setTag(R.id.fit_width_tag, 1);
                t1Var.addView(ic2Var2.n0, zdf.o(-1, 14));
            } else {
                ic2Var2 = ic2Var;
                b3c b3cVar40 = new b3c(context2);
                ic2Var2.j0 = b3cVar40;
                b3cVar40.g(j6c.p6, j6c.o6);
                m7c.V(ic2Var2.j0.getTextView(), j6c.Rl);
                m7c.Q(ic2Var2.j0, j6c.K0(false), null, m7c.M(j6c.c6));
                ic2Var2.j0.o(R.drawable.msg_groups, on6.L0(z9 ? 2131751940 : ic2Var2.M0 ? 2131751938 : 2131751935), false);
                final byte b32 = 1;
                ic2Var2.j0.setOnClickListener(new View.OnClickListener(ic2Var2) { // from class: xb2
                    public final /* synthetic */ ic2 b;

                    {
                        this.b = ic2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (b32) {
                            case 0:
                                ic2 ic2Var3 = this.b;
                                ep7 messagesController = ic2Var3.getMessagesController();
                                long j8 = j3;
                                if (!dg2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    ic2Var3.showDialog(new ns2(ic2Var3, j8, null, null));
                                    break;
                                } else {
                                    ic2Var3.presentFragment(new nr2(ny6.i(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new gr2(ny6.i(j3, "dialog_id")));
                                break;
                        }
                    }
                });
                r3c r3cVar6 = new r3c(12, ic2Var2.resourceProvider, context2);
                ic2Var2.l0 = r3cVar6;
                r3cVar6.setText(on6.L0(z9 ? 2131751939 : ic2Var2.M0 ? 2131751937 : 2131751934));
                t1Var.addView(ic2Var2.j0, zdf.o(-1, -2));
                t1Var.addView(ic2Var2.l0, zdf.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = ic2Var2.A0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            ic2Var2.g0 = frameLayout3;
            t1Var.addView(frameLayout3, zdf.o(-1, -2));
            z4c z4cVar = new z4c(context2);
            ic2Var2.h0 = z4cVar;
            m7c.X(z4cVar.getTextView(), j6c.j7, null);
            m7c.Q(ic2Var2.h0, j6c.K0(false), null, m7c.M(j6c.c6));
            if (ic2Var2.G0 != null) {
                ic2Var2.h0.b(on6.L0(2131751525), false);
            } else {
                boolean z10 = ic2Var2.M0;
                z4c z4cVar2 = ic2Var2.h0;
                if (z10) {
                    z4cVar2.b(on6.L0(2131752390), false);
                } else {
                    z4cVar2.b(on6.L0(2131751531), false);
                }
            }
            ic2Var2.g0.addView(ic2Var2.h0, zdf.c(-2.0f, -1));
            final byte b33 = 14;
            ic2Var2.h0.setOnClickListener(new View.OnClickListener(ic2Var2) { // from class: vb2
                public final /* synthetic */ ic2 b;

                {
                    this.b = ic2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b33;
                    byte b52 = 4;
                    qy5 qy5Var = null;
                    ic2 ic2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ic2Var3.z0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            mj2 mj2Var = new mj2(bundle);
                            mj2Var.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var);
                            break;
                        case 1:
                            ec2 ec2Var = ic2Var3.U0;
                            long j42 = ic2Var3.F0;
                            if (!ic2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : ic2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ic2Var3.getMessagesController().M0(Long.valueOf(ic2Var3.z0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = ic2Var3.B0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                qy5Var = qy5.j(ic2Var3.B0.chat_photo.video_sizes.get(0), ic2Var3.B0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, ic2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ec2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ic2Var3.z0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            mj2 mj2Var2 = new mj2(bundle2);
                            mj2Var2.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var2);
                            break;
                        case 3:
                            ic2Var3.presentFragment(new nw0(ic2Var3.z0));
                            break;
                        case 4:
                            ic2Var3.presentFragment(new ti1(-ic2Var3.z0));
                            break;
                        case 5:
                            ic2Var3.presentFragment(new ci1(ic2Var3.A0));
                            break;
                        case 6:
                            ic2Var3.presentFragment(njb.l0(ic2Var3.A0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ic2Var3.F0);
                            ic2Var3.presentFragment(new ch1(bundle3));
                            break;
                        case 8:
                            ic2Var3.presentFragment(new fc(ic2Var3.F0));
                            break;
                        case 9:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-intro");
                            break;
                        case 10:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0) + "-commands");
                            break;
                        case 11:
                            l21.u(view32.getContext(), "https://t.me/BotFather?start=" + ic2.l0(ic2Var3.G0));
                            break;
                        case 12:
                            ic2Var3.u0();
                            break;
                        case 13:
                            ic2Var3.p0();
                            break;
                        case 14:
                            ic2 ic2Var4 = this.b;
                            ek.r(ic2Var4, false, ic2Var4.A0, null, false, true, true, false, new bc2(ic2Var4, (byte) 7));
                            break;
                        case 15:
                            if (cm.K1(ic2Var3)) {
                                vo6 vo6Var = new vo6(4);
                                vo6Var.p0 = -ic2Var3.z0;
                                TLRPC.ChatFull chatFull5 = ic2Var3.B0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vo6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vo6Var.P0 = new bc2(ic2Var3, (byte) 6);
                                ic2Var3.presentFragment(vo6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = ic2Var3.z0;
                            b3c b3cVar72 = ic2Var3.L;
                            boolean z72 = b3cVar72 != null && b3cVar72.getVisibility() == 0;
                            xc2 xc2Var = new xc2(null);
                            xc2Var.Q = new ArrayList();
                            xc2Var.R = new ArrayList();
                            xc2Var.T = new ArrayList();
                            xc2Var.g0 = true;
                            xc2Var.j0 = new ArrayList();
                            xc2Var.s0 = new HashMap();
                            xc2Var.u0 = new kc2(xc2Var, (byte) 5);
                            xc2Var.w0 = false;
                            xc2Var.d0 = j52;
                            xc2Var.r0 = z72;
                            TLRPC.ChatFull chatFull6 = ic2Var3.B0;
                            xc2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xc2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xc2Var.k0(false);
                                }
                            }
                            ic2Var3.presentFragment(xc2Var);
                            break;
                        case 17:
                            long j62 = ic2Var3.z0;
                            sd2 sd2Var = new sd2(null);
                            sd2Var.w = new ArrayList();
                            sd2Var.S = false;
                            sd2Var.T = false;
                            sd2Var.I = j62;
                            TLRPC.Chat M02 = sd2Var.getMessagesController().M0(Long.valueOf(j62));
                            sd2Var.f = M02;
                            sd2Var.s = dg2.T(M02) && !sd2Var.f.megagroup;
                            sd2Var.h = ic2Var3.B0;
                            ic2Var3.presentFragment(sd2Var);
                            break;
                        case 18:
                            wy8 wy8Var = new wy8(ic2Var3.z0);
                            wy8Var.s = new bc2(ic2Var3, b52);
                            ic2Var3.presentFragment(wy8Var);
                            break;
                        case 19:
                            ic2Var3.m0();
                            break;
                        case 20:
                            jn5 jn5Var = new jn5(-ic2Var3.A0.id);
                            jn5Var.c = ic2Var3.P0;
                            jn5Var.p0 = ic2Var3;
                            ic2Var3.presentFragment(jn5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ic2Var3.z0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ic2Var3.M0 || ic2Var3.A0.gigagroup) || dg2.Y(ic2Var3.A0)) ? 3 : 0);
                            mj2 mj2Var3 = new mj2(bundle4);
                            mj2Var3.J0(ic2Var3.B0);
                            ic2Var3.presentFragment(mj2Var3);
                            break;
                        case 22:
                            fw6 fw6Var = new fw6(ic2Var3.z0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ic2Var3.B0;
                            fw6Var.t0(chatFull7, chatFull7.exported_invite);
                            ic2Var3.presentFragment(fw6Var);
                            break;
                        case 23:
                            if (!dg2.V(ic2Var3.A0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ic2Var3.z0);
                                ng2 ng2Var = new ng2(bundle5);
                                TLRPC.ChatFull chatFull8 = ic2Var3.B0;
                                ng2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ng2Var.a == null) {
                                        ng2Var.a = ng2Var.getMessagesController().M0(Long.valueOf(ng2Var.c));
                                    }
                                    ng2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ng2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ng2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ng2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ng2Var.w = (byte) 1;
                                    }
                                }
                                ic2Var3.presentFragment(ng2Var);
                                break;
                            } else {
                                ic2Var3.presentFragment(new ub2(ic2Var3.z0, ic2Var3.B0));
                                break;
                            }
                        default:
                            Bundle j72 = le9.j(9, "chatMode");
                            j72.putLong("chat_id", ic2Var3.z0);
                            j72.putLong("welcome_messages_chat_id", ic2Var3.z0);
                            ic2Var3.presentFragment(new zw1(j72));
                            break;
                    }
                }
            });
            t1Var.addView(new aua(context2), zdf.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        ic2Var2.c = undoView;
        f01Var.addView(undoView, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        yz3 yz3Var5 = ic2Var2.w;
        TLRPC.User user4 = ic2Var2.G0;
        yz3Var5.setText(m14.l(user4 != null ? gz2.p(user4) : ic2Var2.A0.title, ic2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        yz3 yz3Var6 = ic2Var2.w;
        yz3Var6.setSelection(yz3Var6.p());
        TLRPC.ChatFull chatFull4 = ic2Var2.B0;
        if (chatFull4 != null) {
            ic2Var2.I.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = ic2Var2.H0;
            if (userFull4 != null) {
                ic2Var2.I.setText(userFull4.about);
            }
        }
        ic2Var2.w0();
        ic2Var2.C0(true, false);
        return ic2Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.A0.participants_count) >= getMessagesController().q4.y1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        b3c b3cVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = v18.V;
        boolean z2 = true;
        long j = this.F0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.z0) {
                if (this.B0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.B0 == null;
                this.B0 = chatFull;
                k0();
                if (j != 0) {
                    this.J0 = false;
                } else {
                    if (!this.I0) {
                        TLRPC.ChatFull chatFull2 = this.B0;
                    }
                    TLRPC.ChatFull chatFull3 = this.B0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.J0 = z;
                        b3cVar = this.U;
                        if (b3cVar != null) {
                            b3cVar.getCheckBox().setIcon(this.J0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.J0 = z;
                    b3cVar = this.U;
                    if (b3cVar != null) {
                    }
                }
                if (dg2.T(this.A0) && !this.B0.hidden_prehistory) {
                    z2 = false;
                }
                this.N0 = z2;
                C0(false, false);
                if (z3) {
                    t0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.z0 == longValue) {
                this.I0 = booleanValue;
                this.K0 = booleanValue2;
                if (objArr.length > 3) {
                    this.L0 = ((Boolean) objArr[3]).booleanValue();
                }
                b3c b3cVar2 = this.U;
                if (b3cVar2 != null) {
                    b3cVar2.setChecked(this.I0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = ep7.z5;
            if ((intValue & 2) != 0) {
                w0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == v18.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.z0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.C0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.D0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.E0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            aw5 aw5Var = this.parentLayout;
            if (aw5Var == null || aw5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == v18.c5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.z0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.B0 = N0;
                if (N0 != null) {
                    this.O0 = N0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != v18.F3) {
            if (i == v18.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    y0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == v18.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == v18.A1 && (-this.z0) == ((Long) objArr[0]).longValue()) {
                    aw5 aw5Var2 = this.parentLayout;
                    if (aw5Var2 == null || aw5Var2.getLastFragment() != this) {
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
            if (this.q0 != null) {
                hv0 g = hv0.g(this.currentAccount);
                this.q0.setVisibility(g.a(j) ? 0 : 8);
                this.q0.w(fhb.j1(false, TextUtils.concat("XTR", fhb.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                b3c b3cVar3 = this.o0;
                if (b3cVar3 != null) {
                    b3cVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.W.setVisibility((this.q0.getVisibility() == 0 || this.p0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.p0 != null) {
                hv0 g2 = hv0.g(this.currentAccount);
                this.p0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) cm.p0((int) d, 0));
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
                this.p0.w(spannableStringBuilder, true);
                b3c b3cVar4 = this.o0;
                if (b3cVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    b3cVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.W;
                if (this.q0.getVisibility() != 0 && this.p0.getVisibility() != 0) {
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

    @Override // ez5
    public final boolean f() {
        return true;
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cfa getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = this.f0;
        int i = j6c.c6;
        arrayList.add(new o7c(fc2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.f0, 4, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.o6));
        arrayList.add(new o7c(this.f0, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.p6));
        arrayList.add(new o7c(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        b3c b3cVar = this.Y;
        if (b3cVar != null) {
            arrayList.add(new o7c(b3cVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        arrayList.add(new o7c(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.R, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
        LinearLayout linearLayout = this.H;
        int i2 = j6c.X5;
        arrayList.add(new o7c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.V, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.h0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.h0, 4, new Class[]{z4c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        b3c b3cVar2 = this.O;
        if (b3cVar2 != null) {
            arrayList.add(new o7c(b3cVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        b3c b3cVar3 = this.e0;
        if (b3cVar3 != null) {
            arrayList.add(new o7c(b3cVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        yz3 yz3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.F0 != 0) {
            TLRPC.UserFull userFull = this.H0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            yz3 yz3Var2 = this.w;
            if ((yz3Var2 != null && !this.G0.first_name.equals(yz3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131743248, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131752958, null);
                    alertDialog$Builder.j(on6.M0(2131754201, null), new bc2(this, b2));
                    alertDialog$Builder.g(on6.M0(2131747186, null), new bc2(this, b));
                    showDialog(eeVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.B0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && dg2.T(this.A0) && this.B0.hidden_prehistory != this.N0) || (((yz3Var = this.w) != null && !this.A0.title.equals(yz3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.I0 != this.A0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = on6.M0(2131743248, "UserRestrictionsApplyChanges");
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                if (this.M0) {
                    eeVar2.X = on6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    eeVar2.X = on6.M0(2131749086, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(on6.M0(2131754201, "ApplyTheme"), new bc2(this, (byte) 2));
                alertDialog$Builder2.g(on6.M0(2131747186, "PassportDiscard"), new bc2(this, (byte) 3));
                showDialog(eeVar2);
            }
            return false;
        }
        return true;
    }

    public final void k0() {
        String str;
        if (this.i0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.z0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            ug7 ug7Var = (ug7) y40.g(1, arrayList);
            str = !TextUtils.isEmpty(ug7Var.z) ? ug7Var.z.toString() : !TextUtils.isEmpty(ug7Var.v) ? ug7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.B0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = on6.M0(2131742311, null);
        }
        this.i0.u(on6.M0(2131742317, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void m0() {
        ck1 ck1Var = new ck1(-this.A0.id);
        ck1Var.p0 = this;
        presentFragment(ck1Var);
        ep7.s1(this.currentAccount).d4.edit().putInt("boostingappearance", ep7.s1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(ee eeVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, cj1 cj1Var) {
        eeVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        ig6 ig6Var = new ig6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        ig6Var.m1(cj1Var);
        ig6Var.l1(tL_premium_boostsStatus, true);
        ig6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            ig6Var.K2 = new e02(this, M0, (byte) 24);
        }
        showDialog(ig6Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        if (!this.J0) {
            TLRPC.ChatFull chatFull = this.B0;
            d51.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? cm.V2(on6.G(getMessagesController().q4.y1.f(), "ChannelTopicsForbidden", new Object[0])) : cm.V2(on6.M0(2131752240, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.z0;
        b94 b94Var = new b94(null);
        b94Var.a = j;
        b94Var.setResourceProvider(this.resourceProvider);
        boolean z = this.I0;
        boolean z2 = this.K0;
        boolean z3 = this.L0;
        pq0 pq0Var = new pq0(this, view, (byte) 1);
        b94Var.c = z;
        b94Var.d = z2;
        b94Var.e = z3;
        b94Var.h = pq0Var;
        presentFragment(b94Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        yz3 yz3Var = this.w;
        if (yz3Var == null || !yz3Var.e) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        yz3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().q4.y1.f()) goto L44;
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
        long j = this.z0;
        long j2 = this.F0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User X1 = j2 == 0 ? null : getMessagesController().X1(Long.valueOf(j2));
            this.G0 = X1;
            if (X1 == null) {
                TLRPC.User j0 = sr7.a0(this.currentAccount).j0(j2);
                this.G0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.G0, true, false);
                    if (this.H0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList O0 = sr7.a0(this.currentAccount).O0(hashSet);
                        if (!O0.isEmpty()) {
                            this.H0 = (TLRPC.UserFull) O0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.A0;
            ld0 ld0Var = this.r;
            if (chat == null) {
            }
            fz5 fz5Var = this.s;
            fz5Var.a = this;
            fz5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, v18.A1);
            getNotificationCenter().b(this, v18.d1);
            if (this.B0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.z0));
        this.A0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = sr7.a0(this.currentAccount).Q(this.z0);
            this.A0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.A0, true);
                if (this.B0 == null) {
                    TLRPC.ChatFull H0 = sr7.a0(this.currentAccount).H0(this.z0, dg2.T(this.A0), new CountDownLatch(1), false, false, 0);
                    this.B0 = H0;
                }
            }
            return false;
        }
        chat = this.A0;
        ld0 ld0Var2 = this.r;
        if (chat == null) {
            this.C0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.D0 = TLRPC.TL_chatBannedRights.clone(this.A0.banned_rights);
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.A0.default_banned_rights);
            ld0Var2.j(5L, this.A0.title, null, null);
            this.M0 = dg2.T(this.A0) && !this.A0.megagroup;
            TLRPC.Chat chat2 = this.A0;
            boolean z2 = chat2.forum;
            this.I0 = z2;
            this.K0 = chat2.forum_tabs;
            this.L0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.B0;
                }
                TLRPC.ChatFull chatFull2 = this.B0;
                if (chatFull2 != null) {
                }
                this.J0 = z;
                getNotificationCenter().b(this, v18.V);
                getNotificationCenter().b(this, v18.w5);
                getNotificationCenter().b(this, v18.c5);
                getNotificationCenter().b(this, v18.P3);
            }
            z = false;
            this.J0 = z;
            getNotificationCenter().b(this, v18.V);
            getNotificationCenter().b(this, v18.w5);
            getNotificationCenter().b(this, v18.c5);
            getNotificationCenter().b(this, v18.P3);
        } else {
            ld0Var2.j(5L, this.G0.first_name, null, null);
            this.M0 = false;
            this.I0 = false;
            this.K0 = false;
            this.L0 = false;
            this.J0 = false;
            getNotificationCenter().b(this, v18.G0);
            if (this.G0.bot) {
                getNotificationCenter().b(this, v18.F3);
            }
        }
        fz5 fz5Var2 = this.s;
        fz5Var2.a = this;
        fz5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v18.A1);
        getNotificationCenter().b(this, v18.d1);
        if (this.B0 != null) {
            t0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fz5 fz5Var = this.s;
        if (fz5Var != null) {
            fz5Var.c();
        }
        if (this.A0 != null) {
            getNotificationCenter().n(this, v18.V);
            getNotificationCenter().n(this, v18.w5);
            getNotificationCenter().n(this, v18.c5);
            getNotificationCenter().n(this, v18.P3);
        } else {
            getNotificationCenter().n(this, v18.G0);
            if (this.G0.bot) {
                getNotificationCenter().n(this, v18.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.A1);
        getNotificationCenter().n(this, v18.d1);
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.q();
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
        ArrayList arrayList = this.T0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rm) obj).n(null);
        }
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.u();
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
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        cm.Y2(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                m7c.l(editTextBoldCursor, 30, j6c.A6, null);
            }
            gd0 gd0Var = this.e;
            if (gd0Var != null) {
                gd0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.H0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle k = nk4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        bp3 bp3Var = new bp3(k);
        bp3Var.setCurrentAccount(i);
        bp3Var.H2 = new bg(bp3Var, i, this.F0, botVerifierSettings);
        S.presentFragment(bp3Var);
    }

    public final void q0(long j, long j2) {
        ep7.s1(this.currentAccount).Z2(j, j2, true, false, new ob2(this, (byte) 1));
    }

    public final /* synthetic */ void r0() {
        this.S0 = true;
        v18 f = v18.f(this.currentAccount);
        int i = ep7.z5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.s;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.y0 = null;
        long j = this.F0;
        if (j == 0) {
            ep7.s1(this.currentAccount).z(this.z0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ac2(this, (byte) 2));
        }
        A0(false, true);
        gd0 gd0Var = this.e;
        Object obj = this.G0;
        if (obj == null) {
            obj = this.A0;
        }
        gd0Var.m(null, null, this.r, obj);
        this.V0.I(0);
        this.f0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.s;
        if (fz5Var != null && (str = fz5Var.f) != null) {
            bundle.putString("path", str);
        }
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            String obj = yz3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.z0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ac2(this, (byte) 0));
    }

    public final void u0() {
        this.s.n(this.y0 != null, new cc2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.V0.I(0);
        this.V0.L(43);
        this.f0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        yz3 yz3Var;
        String str;
        String str2;
        if (this.R0 || (yz3Var = this.w) == null) {
            return;
        }
        if (yz3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            cm.C3(this.w);
            return;
        }
        this.R0 = true;
        String str3 = "";
        if (this.G0 != null) {
            TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
            setbotinfo.bot = getMessagesController().q1(this.G0);
            byte b = 4;
            setbotinfo.flags |= 4;
            setbotinfo.lang_code = "";
            if (!this.G0.first_name.equals(this.w.getText().toString())) {
                setbotinfo.name = this.w.getText().toString();
                setbotinfo.flags |= 8;
            }
            TLRPC.UserFull userFull = this.H0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                setbotinfo.about = this.I.getText().toString();
                setbotinfo.flags |= 1;
            }
            this.b = new ee(3, null, getParentActivity());
            this.b.setOnCancelListener(new dv0(this, getConnectionsManager().sendRequest(setbotinfo, new lm(this, setbotinfo, (byte) 20)), b));
            this.b.show();
            return;
        }
        if (!dg2.T(this.A0) && (!this.N0 || this.I0)) {
            getMessagesController().R(getParentActivity(), this.z0, this, new bc2(this, (byte) 5), null);
            return;
        }
        if (this.B0 != null && dg2.T(this.A0)) {
            TLRPC.ChatFull chatFull = this.B0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.N0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().q5(this.z0, this.N0);
            }
        }
        if (this.s.g()) {
            this.Q0 = true;
            ee eeVar = new ee(3, null, getParentActivity());
            this.b = eeVar;
            eeVar.setOnCancelListener(new zt0(this, (byte) 6));
            this.b.show();
            return;
        }
        if (!this.A0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.z0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.B0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            ep7 messagesController = getMessagesController();
            long j = this.z0;
            String obj = this.I.getText().toString();
            TLRPC.ChatFull chatFull3 = this.B0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new sh5(messagesController, chatFull3, obj, (byte) 23), 64);
        }
        boolean z3 = this.I0;
        TLRPC.Chat chat = this.A0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.K0 != chat.forum_tabs || this.L0 != chat.forum_sidebar) {
            boolean z5 = this.K0 != chat.forum_tabs;
            boolean z6 = this.L0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().p5(this.z0, this.I0, this.K0, this.L0);
            if (this.I0 && !this.K0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof zw1) && ((zw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.z0) {
                        ((ActionBarLayout) getParentLayout()).Z(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.z0);
                        aw5 parentLayout = getParentLayout();
                        HashSet hashSet = lic.v1;
                        ((ActionBarLayout) parentLayout).b(i, lic.N0(getMessagesController(), getMessagesStorage(), bundle));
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
    public final void w0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        qy5 m;
        if (this.e == null || this.S0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.z0));
        TLRPC.User X1 = this.F0 == 0 ? null : getMessagesController().X1(Long.valueOf(this.F0));
        if (M0 == null && X1 == null) {
            return;
        }
        this.G0 = X1;
        this.A0 = M0;
        if (X1 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.y0 = fileLocation;
                m = qy5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            TLRPC.ChatPhoto chatPhoto = M0.photo;
            if (chatPhoto != null) {
                TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                X1 = M0;
                fileLocation = fileLocation2;
                this.y0 = fileLocation;
                m = qy5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.f0 != null) {
            if (z || this.s.g()) {
                this.f0.o(R.drawable.msg_addphoto, on6.M0(2131752172, "ChatSetNewPhoto"), true);
            } else {
                this.f0.o(R.drawable.msg_addphoto, on6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
            }
            if (this.V0 == null) {
                this.V0 = new bi9(R.raw.camera_outline, cm.M(50.0f), cm.M(50.0f), false, null);
            }
            this.f0.e.setTranslationX(-cm.M(8.0f));
            this.f0.e.setAnimation(this.V0);
        }
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().r();
        }
        if (this.d0 != null && getMessagesController().q4.M2.f && dg2.V(this.A0)) {
            this.d0.setVisibility(0);
        }
    }

    public final void x0(TLRPC.ChatFull chatFull) {
        rm m;
        this.B0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.A0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.z0));
                this.A0 = chat;
            }
            this.N0 = !dg2.T(chat) || this.B0.hidden_prehistory;
            this.O0 = this.B0.available_reactions;
            this.T0.clear();
            ArrayList arrayList = this.T0;
            TLRPC.Chat chat2 = this.A0;
            TLRPC.ChatFull chatFull2 = this.B0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && dg2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(ztc.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = rm.l(ztc.w0, rm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? rm.m(ztc.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, rm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = l47.d0(ztc.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            rm l = rm.l(ztc.w0, rm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.d0 != null && getMessagesController().q4.M2.f && dg2.V(this.A0)) {
                this.d0.setVisibility(0);
            }
        }
        k0();
    }

    public final void y0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.H0 = userFull;
        if (userFull != null) {
            if (this.G0 == null) {
                long j = this.F0;
                this.G0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            b3c b3cVar = this.r0;
            if (b3cVar != null) {
                b3cVar.h(45, this.H0 == null, true);
                TLRPC.UserFull userFull2 = this.H0;
                if (userFull2 != null) {
                    this.r0.w(userFull2.starref_program == null ? on6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            b3c b3cVar2 = this.x0;
            if (b3cVar2 != null) {
                TLRPC.UserFull userFull3 = this.H0;
                b3cVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            r3c r3cVar = this.w0;
            if (r3cVar != null) {
                TLRPC.UserFull userFull4 = this.H0;
                r3cVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // ez5
    public final void a0() {
    }
}
