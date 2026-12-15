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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class fb2 extends e implements ku5, qv7 {
    public TLRPC.TL_chatBannedRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public final long C0;
    public TLRPC.User D0;
    public LinearLayout E;
    public TLRPC.UserFull E0;
    public EditTextBoldCursor F;
    public boolean F0;
    public LinearLayout G;
    public boolean G0;
    public cma H;
    public boolean H0;
    public avb I;
    public boolean I0;
    public avb J;
    public boolean J0;
    public avb K;
    public boolean K0;
    public avb L;
    public TLRPC.ChatReactions L0;
    public dc8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public avb N;
    public boolean N0;
    public avb O;
    public boolean O0;
    public avb P;
    public boolean P0;
    public qvb Q;
    public final ArrayList Q0;
    public avb R;
    public final bb2 R0;
    public LinearLayout S;
    public gb9 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public avb U;
    public avb V;
    public avb W;
    public avb X;
    public avb Y;
    public avb Z;
    public hva a;
    public avb a0;
    public de b;
    public avb b0;
    public UndoView c;
    public cb2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public vc0 e;
    public ywb e0;
    public n91 f;
    public avb f0;
    public avb g0;
    public AnimatorSet h;
    public kq2 h0;
    public qvb i0;
    public avb j0;
    public qvb k0;
    public avb l0;
    public avb m0;
    public RadialProgressView n;
    public avb n0;
    public avb o0;
    public avb p0;
    public avb q0;
    public final ad0 r;
    public avb r0;
    public final lu5 s;
    public qvb s0;
    public qvb t0;
    public avb u0;
    public TLRPC.FileLocation v0;
    public mx3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public m7a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public fb2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new bb2(this);
        this.r = new ad0((cyb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new lu5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new lu5((M0 == null || !bf2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder c0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        lj4 lj4Var = new lj4(10);
        lj4Var.a.setTypeface(bm.q1("fonts/num.otf"));
        lj4Var.f = gyb.v0(null, gyb.uk, false);
        lj4Var.n = false;
        spannableStringBuilder.setSpan(lj4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String f0(TLRPC.User user) {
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

    @Override // ku5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ku5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // ku5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.qj));
        hashSet.add(Integer.valueOf(gyb.pj));
        hashSet.add(Integer.valueOf(gyb.oj));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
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
        final fb2 fb2Var;
        int i;
        long j;
        Context context2;
        int i2;
        int i3;
        CharSequence charSequence;
        boolean z;
        CharSequence c1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final fb2 fb2Var2;
        long j2;
        final long j3;
        boolean z2;
        String format;
        int i4;
        avb avbVar;
        avb avbVar2;
        int i5;
        avb avbVar3;
        avb avbVar4;
        avb avbVar5;
        avb avbVar6;
        TLRPC.ChatFull chatFull;
        boolean z3;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        rz0 rz0Var = new rz0(this, context, (byte) 2);
        rz0Var.setOnTouchListener(new y52((byte) 1));
        this.fragmentView = rz0Var;
        byte b2 = 9;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        m7a m7aVar = new m7a(context, this.x, this.resourceProvider, false);
        this.y = m7aVar;
        m7aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        rz0Var.addView(this.y, l3f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(ki6.L0(2131752381));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i6 = gyb.X5;
        izb.h(i6, null, linearLayout2);
        u1Var.addView(this.d, l3f.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, l3f.o(-1, -2));
        byte b3 = 3;
        vc0 vc0Var = new vc0(b3, context, this);
        this.e = vc0Var;
        vc0Var.setRoundRadius(this.F0 ? bm.M(16.0f) : bm.M(32.0f));
        if (this.D0 != null || bf2.d(this.x0)) {
            View view = this.e;
            boolean z4 = ki6.a0;
            frameLayout2.addView(view, l3f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            n91 n91Var = new n91(this, context, paint, b3);
            this.f = n91Var;
            boolean z5 = ki6.a0;
            frameLayout2.addView(n91Var, l3f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(bm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            View view2 = this.n;
            boolean z6 = ki6.a0;
            frameLayout2.addView(view2, l3f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            t0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b4 = b;
                    byte b5 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j4 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j4 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j4));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i7 = chatPhoto2.dc_id;
                                        if (i7 != 0) {
                                            chatPhoto2.photo_big.dc_id = i7;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i8 = userProfilePhoto2.dc_id;
                                        if (i8 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i8;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view3.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view3.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view3.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = fb2Var3.w0;
                            avb avbVar7 = fb2Var3.I;
                            boolean z7 = avbVar7 != null && avbVar7.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j5;
                            ub2Var.o0 = z7;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b5);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
        } else {
            View view3 = this.e;
            boolean z7 = ki6.a0;
            frameLayout2.addView(view3, l3f.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        mx3 mx3Var2 = new mx3(context, rz0Var, this);
        this.w = mx3Var2;
        long j4 = this.C0;
        if (j4 != 0) {
            mx3Var2.setHint(ki6.L0(2131752999));
        } else if (this.J0) {
            mx3Var2.setHint(ki6.M0(2131751083, "EnterChannelName"));
        } else {
            mx3Var2.setHint(ki6.M0(2131749143, "GroupName"));
        }
        mx3 mx3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        mx3Var3.setEnabled(chat != null || bf2.d(chat));
        mx3 mx3Var4 = this.w;
        mx3Var4.setFocusable(mx3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, b2));
        this.w.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        View view4 = this.w;
        boolean z8 = ki6.a0;
        frameLayout2.addView(view4, l3f.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, l3f.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || bf2.d(this.x0)) {
            cb2 cb2Var = new cb2(context);
            this.c0 = cb2Var;
            izb.Q(cb2Var, gyb.K0(false), null, izb.M(gyb.c6));
            this.c0.g(gyb.p6, gyb.o6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b4;
                    byte b5 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i7 = chatPhoto2.dc_id;
                                        if (i7 != 0) {
                                            chatPhoto2.photo_big.dc_id = i7;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i8 = userProfilePhoto2.dc_id;
                                        if (i8 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i8;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = fb2Var3.w0;
                            avb avbVar7 = fb2Var3.I;
                            boolean z72 = avbVar7 != null && avbVar7.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j5;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b5);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, l3f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        izb.E(this.F, gyb.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i7 = gyb.A6;
        izb.X(editTextBoldCursor2, i7, null);
        this.F.setPadding(0, 0, 0, bm.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(ki6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || bf2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(uv7.d4)});
        this.F.setHint(ki6.M0(2131751419, "DescriptionOptionalPlaceholder"));
        izb.u(this.F, i7);
        this.F.setCursorSize(bm.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, l3f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, l3f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new t6(this, (byte) 7));
        this.F.addTextChangedListener(new db2());
        cma cmaVar = new cma(context);
        this.H = cmaVar;
        u1Var.addView(cmaVar, l3f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, l3f.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            final byte b5 = 15;
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                avb avbVar7 = new avb(context);
                this.I = avbVar7;
                z3 = true;
                izb.Q(avbVar7, gyb.K0(true), izb.M(i6), izb.M(gyb.c6));
                this.G.addView(this.I, l3f.o(-1, -2));
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b5;
                        byte b52 = 4;
                        vt5 vt5Var = null;
                        fb2 fb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var);
                                break;
                            case 1:
                                bb2 bb2Var = fb2Var3.R0;
                                long j42 = fb2Var3.C0;
                                if (!fb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", fb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var2);
                                break;
                            case 3:
                                fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                break;
                            case 4:
                                fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                break;
                            case 5:
                                fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                break;
                            case 6:
                                fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", fb2Var3.C0);
                                fb2Var3.presentFragment(new ig1(bundle3));
                                break;
                            case 8:
                                fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                break;
                            case 12:
                                fb2Var3.o0();
                                break;
                            case 13:
                                fb2Var3.j0();
                                break;
                            case 14:
                                fb2 fb2Var4 = this.b;
                                dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(fb2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                avb avbVar72 = fb2Var3.I;
                                boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                ub2 ub2Var = new ub2(null);
                                ub2Var.N = new ArrayList();
                                ub2Var.O = new ArrayList();
                                ub2Var.Q = new ArrayList();
                                ub2Var.d0 = true;
                                ub2Var.g0 = new ArrayList();
                                ub2Var.p0 = new HashMap();
                                ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                ub2Var.t0 = false;
                                ub2Var.a0 = j5;
                                ub2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                ub2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ub2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ub2Var.e0(false);
                                    }
                                }
                                fb2Var3.presentFragment(ub2Var);
                                break;
                            case 17:
                                long j6 = fb2Var3.w0;
                                pc2 pc2Var = new pc2(null);
                                pc2Var.w = new ArrayList();
                                pc2Var.P = false;
                                pc2Var.Q = false;
                                pc2Var.F = j6;
                                TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                pc2Var.f = M02;
                                pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                pc2Var.h = fb2Var3.y0;
                                fb2Var3.presentFragment(pc2Var);
                                break;
                            case 18:
                                fs8 fs8Var = new fs8(fb2Var3.w0);
                                fs8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(fs8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                qi5Var.c = fb2Var3.M0;
                                qi5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(qi5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", fb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var3);
                                break;
                            case 22:
                                yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(yq6Var);
                                break;
                            case 23:
                                if (!bf2.V(fb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", fb2Var3.w0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                    lf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    fb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = g37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            } else {
                z3 = true;
            }
            final byte b6 = 16;
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                avb avbVar8 = new avb(context);
                this.J = avbVar8;
                izb.Q(avbVar8, gyb.K0(z3), izb.M(i6), izb.M(gyb.c6));
                this.G.addView(this.J, l3f.o(-1, -2));
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b6;
                        byte b52 = 4;
                        vt5 vt5Var = null;
                        fb2 fb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var);
                                break;
                            case 1:
                                bb2 bb2Var = fb2Var3.R0;
                                long j42 = fb2Var3.C0;
                                if (!fb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", fb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var2);
                                break;
                            case 3:
                                fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                break;
                            case 4:
                                fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                break;
                            case 5:
                                fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                break;
                            case 6:
                                fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", fb2Var3.C0);
                                fb2Var3.presentFragment(new ig1(bundle3));
                                break;
                            case 8:
                                fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                break;
                            case 12:
                                fb2Var3.o0();
                                break;
                            case 13:
                                fb2Var3.j0();
                                break;
                            case 14:
                                fb2 fb2Var4 = this.b;
                                dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(fb2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                avb avbVar72 = fb2Var3.I;
                                boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                ub2 ub2Var = new ub2(null);
                                ub2Var.N = new ArrayList();
                                ub2Var.O = new ArrayList();
                                ub2Var.Q = new ArrayList();
                                ub2Var.d0 = true;
                                ub2Var.g0 = new ArrayList();
                                ub2Var.p0 = new HashMap();
                                ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                ub2Var.t0 = false;
                                ub2Var.a0 = j5;
                                ub2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                ub2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ub2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ub2Var.e0(false);
                                    }
                                }
                                fb2Var3.presentFragment(ub2Var);
                                break;
                            case 17:
                                long j6 = fb2Var3.w0;
                                pc2 pc2Var = new pc2(null);
                                pc2Var.w = new ArrayList();
                                pc2Var.P = false;
                                pc2Var.Q = false;
                                pc2Var.F = j6;
                                TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                pc2Var.f = M02;
                                pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                pc2Var.h = fb2Var3.y0;
                                fb2Var3.presentFragment(pc2Var);
                                break;
                            case 18:
                                fs8 fs8Var = new fs8(fb2Var3.w0);
                                fs8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(fs8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                qi5Var.c = fb2Var3.M0;
                                qi5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(qi5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", fb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var3);
                                break;
                            case 22:
                                yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(yq6Var);
                                break;
                            case 23:
                                if (!bf2.V(fb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", fb2Var3.w0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                    lf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    fb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = g37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            }
            if (bf2.T(this.x0) && ((this.J0 && bf2.y(z3 ? 1 : 0, this.x0)) || (!this.J0 && bf2.y(0, this.x0)))) {
                avb avbVar9 = new avb(context);
                this.K = avbVar9;
                izb.Q(avbVar9, gyb.K0(true), izb.M(i6), izb.M(gyb.c6));
                this.G.addView(this.K, l3f.o(-1, -2));
                final byte b7 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b7;
                        byte b52 = 4;
                        vt5 vt5Var = null;
                        fb2 fb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var);
                                break;
                            case 1:
                                bb2 bb2Var = fb2Var3.R0;
                                long j42 = fb2Var3.C0;
                                if (!fb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", fb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var2);
                                break;
                            case 3:
                                fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                break;
                            case 4:
                                fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                break;
                            case 5:
                                fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                break;
                            case 6:
                                fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", fb2Var3.C0);
                                fb2Var3.presentFragment(new ig1(bundle3));
                                break;
                            case 8:
                                fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                break;
                            case 12:
                                fb2Var3.o0();
                                break;
                            case 13:
                                fb2Var3.j0();
                                break;
                            case 14:
                                fb2 fb2Var4 = this.b;
                                dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(fb2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                avb avbVar72 = fb2Var3.I;
                                boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                ub2 ub2Var = new ub2(null);
                                ub2Var.N = new ArrayList();
                                ub2Var.O = new ArrayList();
                                ub2Var.Q = new ArrayList();
                                ub2Var.d0 = true;
                                ub2Var.g0 = new ArrayList();
                                ub2Var.p0 = new HashMap();
                                ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                ub2Var.t0 = false;
                                ub2Var.a0 = j5;
                                ub2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                ub2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ub2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ub2Var.e0(false);
                                    }
                                }
                                fb2Var3.presentFragment(ub2Var);
                                break;
                            case 17:
                                long j6 = fb2Var3.w0;
                                pc2 pc2Var = new pc2(null);
                                pc2Var.w = new ArrayList();
                                pc2Var.P = false;
                                pc2Var.Q = false;
                                pc2Var.F = j6;
                                TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                pc2Var.f = M02;
                                pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                pc2Var.h = fb2Var3.y0;
                                fb2Var3.presentFragment(pc2Var);
                                break;
                            case 18:
                                fs8 fs8Var = new fs8(fb2Var3.w0);
                                fs8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(fs8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                qi5Var.c = fb2Var3.M0;
                                qi5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(qi5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", fb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var3);
                                break;
                            case 22:
                                yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(yq6Var);
                                break;
                            case 23:
                                if (!bf2.V(fb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", fb2Var3.w0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                    lf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    fb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = g37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            }
            if (bf2.V(this.x0) && this.J0 && bf2.y(1, this.x0)) {
                avb avbVar10 = new avb(context);
                this.L = avbVar10;
                izb.Q(avbVar10, gyb.K0(true), izb.M(i6), izb.M(gyb.c6));
                this.L.s(ki6.L0(2131746738), "", R.drawable.msg_markunread, true);
                this.G.addView(this.L, l3f.o(-1, -2));
                final byte b8 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b8;
                        byte b52 = 4;
                        vt5 vt5Var = null;
                        fb2 fb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var);
                                break;
                            case 1:
                                bb2 bb2Var = fb2Var3.R0;
                                long j42 = fb2Var3.C0;
                                if (!fb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", fb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var2);
                                break;
                            case 3:
                                fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                break;
                            case 4:
                                fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                break;
                            case 5:
                                fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                break;
                            case 6:
                                fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", fb2Var3.C0);
                                fb2Var3.presentFragment(new ig1(bundle3));
                                break;
                            case 8:
                                fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                break;
                            case 12:
                                fb2Var3.o0();
                                break;
                            case 13:
                                fb2Var3.j0();
                                break;
                            case 14:
                                fb2 fb2Var4 = this.b;
                                dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(fb2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                avb avbVar72 = fb2Var3.I;
                                boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                ub2 ub2Var = new ub2(null);
                                ub2Var.N = new ArrayList();
                                ub2Var.O = new ArrayList();
                                ub2Var.Q = new ArrayList();
                                ub2Var.d0 = true;
                                ub2Var.g0 = new ArrayList();
                                ub2Var.p0 = new HashMap();
                                ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                ub2Var.t0 = false;
                                ub2Var.a0 = j5;
                                ub2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                ub2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ub2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ub2Var.e0(false);
                                    }
                                }
                                fb2Var3.presentFragment(ub2Var);
                                break;
                            case 17:
                                long j6 = fb2Var3.w0;
                                pc2 pc2Var = new pc2(null);
                                pc2Var.w = new ArrayList();
                                pc2Var.P = false;
                                pc2Var.Q = false;
                                pc2Var.F = j6;
                                TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                pc2Var.f = M02;
                                pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                pc2Var.h = fb2Var3.y0;
                                fb2Var3.presentFragment(pc2Var);
                                break;
                            case 18:
                                fs8 fs8Var = new fs8(fb2Var3.w0);
                                fs8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(fs8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                qi5Var.c = fb2Var3.M0;
                                qi5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(qi5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", fb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var3);
                                break;
                            case 22:
                                yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(yq6Var);
                                break;
                            case 23:
                                if (!bf2.V(fb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", fb2Var3.w0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                    lf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    fb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = g37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            }
            if (bf2.V(this.x0) && bf2.d(this.x0)) {
                j = j4;
                i = i6;
                dc8 dc8Var = new dc8(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = dc8Var;
                izb.Q(dc8Var, gyb.K0(true), izb.M(i), izb.M(gyb.c6));
                this.G.addView(this.M, l3f.o(-1, -2));
                final byte b9 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b9;
                        byte b52 = 4;
                        vt5 vt5Var = null;
                        fb2 fb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var);
                                break;
                            case 1:
                                bb2 bb2Var = fb2Var3.R0;
                                long j42 = fb2Var3.C0;
                                if (!fb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", fb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var2);
                                break;
                            case 3:
                                fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                break;
                            case 4:
                                fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                break;
                            case 5:
                                fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                break;
                            case 6:
                                fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", fb2Var3.C0);
                                fb2Var3.presentFragment(new ig1(bundle3));
                                break;
                            case 8:
                                fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                break;
                            case 12:
                                fb2Var3.o0();
                                break;
                            case 13:
                                fb2Var3.j0();
                                break;
                            case 14:
                                fb2 fb2Var4 = this.b;
                                dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(fb2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                avb avbVar72 = fb2Var3.I;
                                boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                ub2 ub2Var = new ub2(null);
                                ub2Var.N = new ArrayList();
                                ub2Var.O = new ArrayList();
                                ub2Var.Q = new ArrayList();
                                ub2Var.d0 = true;
                                ub2Var.g0 = new ArrayList();
                                ub2Var.p0 = new HashMap();
                                ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                ub2Var.t0 = false;
                                ub2Var.a0 = j5;
                                ub2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                ub2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ub2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ub2Var.e0(false);
                                    }
                                }
                                fb2Var3.presentFragment(ub2Var);
                                break;
                            case 17:
                                long j6 = fb2Var3.w0;
                                pc2 pc2Var = new pc2(null);
                                pc2Var.w = new ArrayList();
                                pc2Var.P = false;
                                pc2Var.Q = false;
                                pc2Var.F = j6;
                                TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                pc2Var.f = M02;
                                pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                pc2Var.h = fb2Var3.y0;
                                fb2Var3.presentFragment(pc2Var);
                                break;
                            case 18:
                                fs8 fs8Var = new fs8(fb2Var3.w0);
                                fs8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(fs8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                qi5Var.c = fb2Var3.M0;
                                qi5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(qi5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", fb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var3);
                                break;
                            case 22:
                                yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(yq6Var);
                                break;
                            case 23:
                                if (!bf2.V(fb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", fb2Var3.w0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                    lf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    fb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = g37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            } else {
                i = i6;
                j = j4;
            }
            if (!bf2.V(this.x0) || bf2.Y(this.x0)) {
                context3 = context;
                frameLayout = frameLayout2;
                fb2Var = this;
            } else {
                long j5 = -this.x0.id;
                avb avbVar11 = new avb(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.N = avbVar11;
                izb.Q(avbVar11, gyb.K0(true), izb.M(i), izb.M(gyb.c6));
                this.N.n(R.drawable.msg_translate, ki6.L0(2131752426), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j5, new cnc(this) { // from class: wa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // cnc
                    public final void a(Object obj) {
                        byte b11 = b10;
                        fb2 fb2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    fb2Var3.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < fb2Var3.getMessagesController().n4.d2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                fb2Var3.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, l3f.o(-1, -2));
                frameLayout = frameLayout2;
                fb2Var = this;
                this.N.setOnClickListener(new xg(this, new boolean[]{false}, j5, (byte) 2));
            }
            if (!fb2Var.J0 && bf2.w(2, fb2Var.x0) && (bf2.T(fb2Var.x0) || fb2Var.x0.creator)) {
                avb avbVar12 = new avb(context3);
                fb2Var.O = avbVar12;
                izb.Q(avbVar12, gyb.K0(true), izb.M(i), izb.M(gyb.c6));
                fb2Var.G.addView(fb2Var.O, l3f.o(-1, -2));
                fb2Var.O.setOnClickListener(new fd1((Object) fb2Var, (Object) context3, (byte) 15));
            }
            if (bf2.n0(fb2Var.x0) && bf2.N(fb2Var.x0) && !bf2.Y(fb2Var.x0)) {
                final byte b11 = 1;
                oj7.s1(fb2Var.currentAccount).G0().a(-fb2Var.x0.id, new cnc(fb2Var) { // from class: wa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var;
                    }

                    @Override // cnc
                    public final void a(Object obj) {
                        byte b112 = b11;
                        fb2 fb2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    fb2Var3.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < fb2Var3.getMessagesController().n4.d2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                fb2Var3.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                dc8 dc8Var2 = new dc8(fb2Var.currentAccount, -fb2Var.x0.id, fb2Var.getResourceProvider(), context3);
                fb2Var.M = dc8Var2;
                izb.Q(dc8Var2, gyb.K0(true), izb.M(i), izb.M(gyb.c6));
                fb2Var.G.addView(fb2Var.M, l3f.o(-1, -2));
                final byte b12 = 20;
                fb2Var.M.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b12;
                        byte b52 = 4;
                        vt5 vt5Var = null;
                        fb2 fb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var);
                                break;
                            case 1:
                                bb2 bb2Var = fb2Var3.R0;
                                long j42 = fb2Var3.C0;
                                if (!fb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, fb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", fb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var2);
                                break;
                            case 3:
                                fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                break;
                            case 4:
                                fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                break;
                            case 5:
                                fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                break;
                            case 6:
                                fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", fb2Var3.C0);
                                fb2Var3.presentFragment(new ig1(bundle3));
                                break;
                            case 8:
                                fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                break;
                            case 12:
                                fb2Var3.o0();
                                break;
                            case 13:
                                fb2Var3.j0();
                                break;
                            case 14:
                                fb2 fb2Var4 = this.b;
                                dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(fb2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j52 = fb2Var3.w0;
                                avb avbVar72 = fb2Var3.I;
                                boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                ub2 ub2Var = new ub2(null);
                                ub2Var.N = new ArrayList();
                                ub2Var.O = new ArrayList();
                                ub2Var.Q = new ArrayList();
                                ub2Var.d0 = true;
                                ub2Var.g0 = new ArrayList();
                                ub2Var.p0 = new HashMap();
                                ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                ub2Var.t0 = false;
                                ub2Var.a0 = j52;
                                ub2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                ub2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ub2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ub2Var.e0(false);
                                    }
                                }
                                fb2Var3.presentFragment(ub2Var);
                                break;
                            case 17:
                                long j6 = fb2Var3.w0;
                                pc2 pc2Var = new pc2(null);
                                pc2Var.w = new ArrayList();
                                pc2Var.P = false;
                                pc2Var.Q = false;
                                pc2Var.F = j6;
                                TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                pc2Var.f = M02;
                                pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                pc2Var.h = fb2Var3.y0;
                                fb2Var3.presentFragment(pc2Var);
                                break;
                            case 18:
                                fs8 fs8Var = new fs8(fb2Var3.w0);
                                fs8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(fs8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                qi5Var.c = fb2Var3.M0;
                                qi5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(qi5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", fb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(fb2Var3.y0);
                                fb2Var3.presentFragment(ji2Var3);
                                break;
                            case 22:
                                yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(yq6Var);
                                break;
                            case 23:
                                if (!bf2.V(fb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", fb2Var3.w0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                    lf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    fb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = g37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            }
            if (fb2Var.J0 || !fb2Var.x0.creator) {
                context2 = context;
            } else {
                avb avbVar13 = new avb(23, null, context, false, true);
                context2 = context;
                fb2Var.R = avbVar13;
                izb.Q(avbVar13, gyb.K0(true), izb.M(i), izb.M(gyb.c6));
                fb2Var.R.n(R.drawable.msg_topics, ki6.L0(2131752241), fb2Var.F0);
                fb2Var.R.getCheckBox().setIcon(fb2Var.G0 ? 0 : R.drawable.permission_locked);
                fb2Var.G.addView(fb2Var.R, l3f.c(-2.0f, -1));
                fb2Var.R.setOnClickListener(new fd1((Object) fb2Var, (Object) frameLayout, (byte) 16));
            }
            fb2Var.u0();
        } else {
            fb2Var = this;
            i = i6;
            j = j4;
            context2 = context;
        }
        fb2Var.simpleActionBar.D();
        if (fb2Var.D0 != null || bf2.d(fb2Var.x0) || fb2Var.O != null) {
            fb2Var.a = fb2Var.simpleActionBar.C(1, ki6.L0(2131745586), null, null);
        }
        if (fb2Var.I == null && fb2Var.O == null && fb2Var.J == null && fb2Var.K == null && fb2Var.R == null) {
            i2 = -2;
        } else {
            qvb qvbVar = new qvb(12, fb2Var.resourceProvider, context2);
            fb2Var.Q = qvbVar;
            if (fb2Var.R != null) {
                qvbVar.setText(ki6.L0(2131750542));
            } else {
                qvbVar.setFixedSize(12);
            }
            i2 = -2;
            u1Var.addView(fb2Var.Q, l3f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        fb2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(fb2Var.S, l3f.o(-1, i2));
        final byte b13 = 8;
        if (fb2Var.x0 != null) {
            avb avbVar14 = new avb(context2);
            fb2Var.Y = avbVar14;
            zv9 K0 = gyb.K0(false);
            int i8 = gyb.c6;
            izb.Q(avbVar14, K0, null, izb.M(i8));
            avb avbVar15 = fb2Var.Y;
            if (!bf2.T(fb2Var.x0)) {
                TLRPC.Chat chat3 = fb2Var.x0;
                if (!chat3.creator && (!bf2.N(chat3) || !bf2.d(fb2Var.x0))) {
                    i4 = 8;
                    avbVar15.setVisibility(i4);
                    final byte b14 = 21;
                    fb2Var.Y.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b14;
                            byte b52 = 4;
                            vt5 vt5Var = null;
                            fb2 fb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", fb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = fb2Var3.R0;
                                    long j42 = fb2Var3.C0;
                                    if (!fb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", fb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 3:
                                    fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                    break;
                                case 4:
                                    fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                    break;
                                case 5:
                                    fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                    break;
                                case 6:
                                    fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", fb2Var3.C0);
                                    fb2Var3.presentFragment(new ig1(bundle3));
                                    break;
                                case 8:
                                    fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                    break;
                                case 12:
                                    fb2Var3.o0();
                                    break;
                                case 13:
                                    fb2Var3.j0();
                                    break;
                                case 14:
                                    fb2 fb2Var4 = this.b;
                                    dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(fb2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    avb avbVar72 = fb2Var3.I;
                                    boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                    ub2 ub2Var = new ub2(null);
                                    ub2Var.N = new ArrayList();
                                    ub2Var.O = new ArrayList();
                                    ub2Var.Q = new ArrayList();
                                    ub2Var.d0 = true;
                                    ub2Var.g0 = new ArrayList();
                                    ub2Var.p0 = new HashMap();
                                    ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                    ub2Var.t0 = false;
                                    ub2Var.a0 = j52;
                                    ub2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                    ub2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ub2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ub2Var.e0(false);
                                        }
                                    }
                                    fb2Var3.presentFragment(ub2Var);
                                    break;
                                case 17:
                                    long j6 = fb2Var3.w0;
                                    pc2 pc2Var = new pc2(null);
                                    pc2Var.w = new ArrayList();
                                    pc2Var.P = false;
                                    pc2Var.Q = false;
                                    pc2Var.F = j6;
                                    TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    pc2Var.f = M02;
                                    pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                    pc2Var.h = fb2Var3.y0;
                                    fb2Var3.presentFragment(pc2Var);
                                    break;
                                case 18:
                                    fs8 fs8Var = new fs8(fb2Var3.w0);
                                    fs8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(fs8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                    qi5Var.c = fb2Var3.M0;
                                    qi5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(qi5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", fb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 22:
                                    yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(yq6Var);
                                    break;
                                case 23:
                                    if (!bf2.V(fb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", fb2Var3.w0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                        lf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        fb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = g37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    avb avbVar16 = new avb(context2);
                    fb2Var.W = avbVar16;
                    izb.Q(avbVar16, gyb.K0(false), null, izb.M(i8));
                    final byte b15 = 22;
                    fb2Var.W.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b15;
                            byte b52 = 4;
                            vt5 vt5Var = null;
                            fb2 fb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", fb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = fb2Var3.R0;
                                    long j42 = fb2Var3.C0;
                                    if (!fb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", fb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 3:
                                    fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                    break;
                                case 4:
                                    fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                    break;
                                case 5:
                                    fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                    break;
                                case 6:
                                    fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", fb2Var3.C0);
                                    fb2Var3.presentFragment(new ig1(bundle3));
                                    break;
                                case 8:
                                    fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                    break;
                                case 12:
                                    fb2Var3.o0();
                                    break;
                                case 13:
                                    fb2Var3.j0();
                                    break;
                                case 14:
                                    fb2 fb2Var4 = this.b;
                                    dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(fb2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    avb avbVar72 = fb2Var3.I;
                                    boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                    ub2 ub2Var = new ub2(null);
                                    ub2Var.N = new ArrayList();
                                    ub2Var.O = new ArrayList();
                                    ub2Var.Q = new ArrayList();
                                    ub2Var.d0 = true;
                                    ub2Var.g0 = new ArrayList();
                                    ub2Var.p0 = new HashMap();
                                    ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                    ub2Var.t0 = false;
                                    ub2Var.a0 = j52;
                                    ub2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                    ub2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ub2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ub2Var.e0(false);
                                        }
                                    }
                                    fb2Var3.presentFragment(ub2Var);
                                    break;
                                case 17:
                                    long j6 = fb2Var3.w0;
                                    pc2 pc2Var = new pc2(null);
                                    pc2Var.w = new ArrayList();
                                    pc2Var.P = false;
                                    pc2Var.Q = false;
                                    pc2Var.F = j6;
                                    TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    pc2Var.f = M02;
                                    pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                    pc2Var.h = fb2Var3.y0;
                                    fb2Var3.presentFragment(pc2Var);
                                    break;
                                case 18:
                                    fs8 fs8Var = new fs8(fb2Var3.w0);
                                    fs8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(fs8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                    qi5Var.c = fb2Var3.M0;
                                    qi5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(qi5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", fb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 22:
                                    yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(yq6Var);
                                    break;
                                case 23:
                                    if (!bf2.V(fb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", fb2Var3.w0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                        lf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        fb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = g37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    avb avbVar17 = new avb(context2);
                    fb2Var.P = avbVar17;
                    izb.Q(avbVar17, gyb.K0(false), null, izb.M(i8));
                    final byte b16 = 23;
                    fb2Var.P.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b16;
                            byte b52 = 4;
                            vt5 vt5Var = null;
                            fb2 fb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", fb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = fb2Var3.R0;
                                    long j42 = fb2Var3.C0;
                                    if (!fb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", fb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 3:
                                    fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                    break;
                                case 4:
                                    fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                    break;
                                case 5:
                                    fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                    break;
                                case 6:
                                    fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", fb2Var3.C0);
                                    fb2Var3.presentFragment(new ig1(bundle3));
                                    break;
                                case 8:
                                    fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                    break;
                                case 12:
                                    fb2Var3.o0();
                                    break;
                                case 13:
                                    fb2Var3.j0();
                                    break;
                                case 14:
                                    fb2 fb2Var4 = this.b;
                                    dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(fb2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    avb avbVar72 = fb2Var3.I;
                                    boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                    ub2 ub2Var = new ub2(null);
                                    ub2Var.N = new ArrayList();
                                    ub2Var.O = new ArrayList();
                                    ub2Var.Q = new ArrayList();
                                    ub2Var.d0 = true;
                                    ub2Var.g0 = new ArrayList();
                                    ub2Var.p0 = new HashMap();
                                    ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                    ub2Var.t0 = false;
                                    ub2Var.a0 = j52;
                                    ub2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                    ub2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ub2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ub2Var.e0(false);
                                        }
                                    }
                                    fb2Var3.presentFragment(ub2Var);
                                    break;
                                case 17:
                                    long j6 = fb2Var3.w0;
                                    pc2 pc2Var = new pc2(null);
                                    pc2Var.w = new ArrayList();
                                    pc2Var.P = false;
                                    pc2Var.Q = false;
                                    pc2Var.F = j6;
                                    TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    pc2Var.f = M02;
                                    pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                    pc2Var.h = fb2Var3.y0;
                                    fb2Var3.presentFragment(pc2Var);
                                    break;
                                case 18:
                                    fs8 fs8Var = new fs8(fb2Var3.w0);
                                    fs8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(fs8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                    qi5Var.c = fb2Var3.M0;
                                    qi5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(qi5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", fb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 22:
                                    yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(yq6Var);
                                    break;
                                case 23:
                                    if (!bf2.V(fb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", fb2Var3.w0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                        lf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        fb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = g37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    if (bf2.y(28, fb2Var.x0)) {
                        avb avbVar18 = new avb(context2);
                        fb2Var.f0 = avbVar18;
                        izb.Q(avbVar18, gyb.K0(false), null, izb.M(i8));
                        final byte b17 = 24;
                        fb2Var.f0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                            public final /* synthetic */ fb2 b;

                            {
                                this.b = fb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b17;
                                byte b52 = 4;
                                vt5 vt5Var = null;
                                fb2 fb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", fb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = fb2Var3.R0;
                                        long j42 = fb2Var3.C0;
                                        if (!fb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", fb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 3:
                                        fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                        break;
                                    case 4:
                                        fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                        break;
                                    case 5:
                                        fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                        break;
                                    case 6:
                                        fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", fb2Var3.C0);
                                        fb2Var3.presentFragment(new ig1(bundle3));
                                        break;
                                    case 8:
                                        fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                        break;
                                    case 12:
                                        fb2Var3.o0();
                                        break;
                                    case 13:
                                        fb2Var3.j0();
                                        break;
                                    case 14:
                                        fb2 fb2Var4 = this.b;
                                        dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(fb2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        avb avbVar72 = fb2Var3.I;
                                        boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                        ub2 ub2Var = new ub2(null);
                                        ub2Var.N = new ArrayList();
                                        ub2Var.O = new ArrayList();
                                        ub2Var.Q = new ArrayList();
                                        ub2Var.d0 = true;
                                        ub2Var.g0 = new ArrayList();
                                        ub2Var.p0 = new HashMap();
                                        ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                        ub2Var.t0 = false;
                                        ub2Var.a0 = j52;
                                        ub2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                        ub2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ub2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ub2Var.e0(false);
                                            }
                                        }
                                        fb2Var3.presentFragment(ub2Var);
                                        break;
                                    case 17:
                                        long j6 = fb2Var3.w0;
                                        pc2 pc2Var = new pc2(null);
                                        pc2Var.w = new ArrayList();
                                        pc2Var.P = false;
                                        pc2Var.Q = false;
                                        pc2Var.F = j6;
                                        TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        pc2Var.f = M02;
                                        pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                        pc2Var.h = fb2Var3.y0;
                                        fb2Var3.presentFragment(pc2Var);
                                        break;
                                    case 18:
                                        fs8 fs8Var = new fs8(fb2Var3.w0);
                                        fs8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(fs8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                        qi5Var.c = fb2Var3.M0;
                                        qi5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(qi5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", fb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 22:
                                        yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(yq6Var);
                                        break;
                                    case 23:
                                        if (!bf2.V(fb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", fb2Var3.w0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                            lf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            fb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = g37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                        fb2Var.e0();
                    }
                    avb avbVar19 = new avb(context2);
                    fb2Var.X = avbVar19;
                    final byte b18 = 0;
                    izb.Q(avbVar19, gyb.K0(false), null, izb.M(i8));
                    fb2Var.X.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b18;
                            byte b52 = 4;
                            vt5 vt5Var = null;
                            fb2 fb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", fb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = fb2Var3.R0;
                                    long j42 = fb2Var3.C0;
                                    if (!fb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", fb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 3:
                                    fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                    break;
                                case 4:
                                    fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                    break;
                                case 5:
                                    fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                    break;
                                case 6:
                                    fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", fb2Var3.C0);
                                    fb2Var3.presentFragment(new ig1(bundle3));
                                    break;
                                case 8:
                                    fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                    break;
                                case 12:
                                    fb2Var3.o0();
                                    break;
                                case 13:
                                    fb2Var3.j0();
                                    break;
                                case 14:
                                    fb2 fb2Var4 = this.b;
                                    dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(fb2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    avb avbVar72 = fb2Var3.I;
                                    boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                    ub2 ub2Var = new ub2(null);
                                    ub2Var.N = new ArrayList();
                                    ub2Var.O = new ArrayList();
                                    ub2Var.Q = new ArrayList();
                                    ub2Var.d0 = true;
                                    ub2Var.g0 = new ArrayList();
                                    ub2Var.p0 = new HashMap();
                                    ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                    ub2Var.t0 = false;
                                    ub2Var.a0 = j52;
                                    ub2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                    ub2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ub2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ub2Var.e0(false);
                                        }
                                    }
                                    fb2Var3.presentFragment(ub2Var);
                                    break;
                                case 17:
                                    long j6 = fb2Var3.w0;
                                    pc2 pc2Var = new pc2(null);
                                    pc2Var.w = new ArrayList();
                                    pc2Var.P = false;
                                    pc2Var.Q = false;
                                    pc2Var.F = j6;
                                    TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    pc2Var.f = M02;
                                    pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                    pc2Var.h = fb2Var3.y0;
                                    fb2Var3.presentFragment(pc2Var);
                                    break;
                                case 18:
                                    fs8 fs8Var = new fs8(fb2Var3.w0);
                                    fs8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(fs8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                    qi5Var.c = fb2Var3.M0;
                                    qi5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(qi5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", fb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 22:
                                    yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(yq6Var);
                                    break;
                                case 23:
                                    if (!bf2.V(fb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", fb2Var3.w0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                        lf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        fb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = g37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    avb avbVar20 = new avb(context2);
                    fb2Var.U = avbVar20;
                    izb.Q(avbVar20, gyb.K0(false), null, izb.M(i8));
                    final byte b19 = 2;
                    fb2Var.U.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b19;
                            byte b52 = 4;
                            vt5 vt5Var = null;
                            fb2 fb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", fb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = fb2Var3.R0;
                                    long j42 = fb2Var3.C0;
                                    if (!fb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", fb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 3:
                                    fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                    break;
                                case 4:
                                    fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                    break;
                                case 5:
                                    fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                    break;
                                case 6:
                                    fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", fb2Var3.C0);
                                    fb2Var3.presentFragment(new ig1(bundle3));
                                    break;
                                case 8:
                                    fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                    break;
                                case 12:
                                    fb2Var3.o0();
                                    break;
                                case 13:
                                    fb2Var3.j0();
                                    break;
                                case 14:
                                    fb2 fb2Var4 = this.b;
                                    dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(fb2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    avb avbVar72 = fb2Var3.I;
                                    boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                    ub2 ub2Var = new ub2(null);
                                    ub2Var.N = new ArrayList();
                                    ub2Var.O = new ArrayList();
                                    ub2Var.Q = new ArrayList();
                                    ub2Var.d0 = true;
                                    ub2Var.g0 = new ArrayList();
                                    ub2Var.p0 = new HashMap();
                                    ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                    ub2Var.t0 = false;
                                    ub2Var.a0 = j52;
                                    ub2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                    ub2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ub2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ub2Var.e0(false);
                                        }
                                    }
                                    fb2Var3.presentFragment(ub2Var);
                                    break;
                                case 17:
                                    long j6 = fb2Var3.w0;
                                    pc2 pc2Var = new pc2(null);
                                    pc2Var.w = new ArrayList();
                                    pc2Var.P = false;
                                    pc2Var.Q = false;
                                    pc2Var.F = j6;
                                    TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    pc2Var.f = M02;
                                    pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                    pc2Var.h = fb2Var3.y0;
                                    fb2Var3.presentFragment(pc2Var);
                                    break;
                                case 18:
                                    fs8 fs8Var = new fs8(fb2Var3.w0);
                                    fs8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(fs8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                    qi5Var.c = fb2Var3.M0;
                                    qi5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(qi5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", fb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 22:
                                    yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(yq6Var);
                                    break;
                                case 23:
                                    if (!bf2.V(fb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", fb2Var3.w0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                        lf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        fb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = g37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    if (!bf2.V(fb2Var.x0)) {
                        avb avbVar21 = new avb(context2);
                        fb2Var.V = avbVar21;
                        izb.Q(avbVar21, gyb.K0(false), null, izb.M(i8));
                        final byte b20 = 3;
                        fb2Var.V.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                            public final /* synthetic */ fb2 b;

                            {
                                this.b = fb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b20;
                                byte b52 = 4;
                                vt5 vt5Var = null;
                                fb2 fb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", fb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = fb2Var3.R0;
                                        long j42 = fb2Var3.C0;
                                        if (!fb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", fb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 3:
                                        fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                        break;
                                    case 4:
                                        fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                        break;
                                    case 5:
                                        fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                        break;
                                    case 6:
                                        fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", fb2Var3.C0);
                                        fb2Var3.presentFragment(new ig1(bundle3));
                                        break;
                                    case 8:
                                        fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                        break;
                                    case 12:
                                        fb2Var3.o0();
                                        break;
                                    case 13:
                                        fb2Var3.j0();
                                        break;
                                    case 14:
                                        fb2 fb2Var4 = this.b;
                                        dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(fb2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        avb avbVar72 = fb2Var3.I;
                                        boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                        ub2 ub2Var = new ub2(null);
                                        ub2Var.N = new ArrayList();
                                        ub2Var.O = new ArrayList();
                                        ub2Var.Q = new ArrayList();
                                        ub2Var.d0 = true;
                                        ub2Var.g0 = new ArrayList();
                                        ub2Var.p0 = new HashMap();
                                        ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                        ub2Var.t0 = false;
                                        ub2Var.a0 = j52;
                                        ub2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                        ub2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ub2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ub2Var.e0(false);
                                            }
                                        }
                                        fb2Var3.presentFragment(ub2Var);
                                        break;
                                    case 17:
                                        long j6 = fb2Var3.w0;
                                        pc2 pc2Var = new pc2(null);
                                        pc2Var.w = new ArrayList();
                                        pc2Var.P = false;
                                        pc2Var.Q = false;
                                        pc2Var.F = j6;
                                        TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        pc2Var.f = M02;
                                        pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                        pc2Var.h = fb2Var3.y0;
                                        fb2Var3.presentFragment(pc2Var);
                                        break;
                                    case 18:
                                        fs8 fs8Var = new fs8(fb2Var3.w0);
                                        fs8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(fs8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                        qi5Var.c = fb2Var3.M0;
                                        qi5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(qi5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", fb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 22:
                                        yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(yq6Var);
                                        break;
                                    case 23:
                                        if (!bf2.V(fb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", fb2Var3.w0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                            lf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            fb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = g37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    avb avbVar22 = new avb(context2);
                    fb2Var.a0 = avbVar22;
                    avbVar22.o(R.drawable.menu_feature_premium, c0(ki6.L0(2131752440)), false);
                    izb.Q(fb2Var.a0, gyb.K0(false), null, izb.M(i8));
                    final byte b21 = 4;
                    fb2Var.a0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b21;
                            byte b52 = 4;
                            vt5 vt5Var = null;
                            fb2 fb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", fb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = fb2Var3.R0;
                                    long j42 = fb2Var3.C0;
                                    if (!fb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, fb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", fb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 3:
                                    fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                    break;
                                case 4:
                                    fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                    break;
                                case 5:
                                    fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                    break;
                                case 6:
                                    fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", fb2Var3.C0);
                                    fb2Var3.presentFragment(new ig1(bundle3));
                                    break;
                                case 8:
                                    fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                    break;
                                case 12:
                                    fb2Var3.o0();
                                    break;
                                case 13:
                                    fb2Var3.j0();
                                    break;
                                case 14:
                                    fb2 fb2Var4 = this.b;
                                    dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(fb2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    avb avbVar72 = fb2Var3.I;
                                    boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                    ub2 ub2Var = new ub2(null);
                                    ub2Var.N = new ArrayList();
                                    ub2Var.O = new ArrayList();
                                    ub2Var.Q = new ArrayList();
                                    ub2Var.d0 = true;
                                    ub2Var.g0 = new ArrayList();
                                    ub2Var.p0 = new HashMap();
                                    ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                    ub2Var.t0 = false;
                                    ub2Var.a0 = j52;
                                    ub2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                    ub2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ub2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ub2Var.e0(false);
                                        }
                                    }
                                    fb2Var3.presentFragment(ub2Var);
                                    break;
                                case 17:
                                    long j6 = fb2Var3.w0;
                                    pc2 pc2Var = new pc2(null);
                                    pc2Var.w = new ArrayList();
                                    pc2Var.P = false;
                                    pc2Var.Q = false;
                                    pc2Var.F = j6;
                                    TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    pc2Var.f = M02;
                                    pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                    pc2Var.h = fb2Var3.y0;
                                    fb2Var3.presentFragment(pc2Var);
                                    break;
                                case 18:
                                    fs8 fs8Var = new fs8(fb2Var3.w0);
                                    fs8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(fs8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                    qi5Var.c = fb2Var3.M0;
                                    qi5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(qi5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", fb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(fb2Var3.y0);
                                    fb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 22:
                                    yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(yq6Var);
                                    break;
                                case 23:
                                    if (!bf2.V(fb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", fb2Var3.w0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                        lf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        fb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = g37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    fb2Var.a0.setVisibility(8);
                    if (!bf2.T(fb2Var.x0) || fb2Var.x0.gigagroup) {
                        avb avbVar23 = new avb(context2);
                        fb2Var.Z = avbVar23;
                        avbVar23.o(R.drawable.msg_log, ki6.L0(2131751038), false);
                        izb.Q(fb2Var.Z, gyb.K0(false), null, izb.M(i8));
                        final byte b22 = 5;
                        fb2Var.Z.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                            public final /* synthetic */ fb2 b;

                            {
                                this.b = fb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b22;
                                byte b52 = 4;
                                vt5 vt5Var = null;
                                fb2 fb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", fb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = fb2Var3.R0;
                                        long j42 = fb2Var3.C0;
                                        if (!fb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", fb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 3:
                                        fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                        break;
                                    case 4:
                                        fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                        break;
                                    case 5:
                                        fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                        break;
                                    case 6:
                                        fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", fb2Var3.C0);
                                        fb2Var3.presentFragment(new ig1(bundle3));
                                        break;
                                    case 8:
                                        fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                        break;
                                    case 12:
                                        fb2Var3.o0();
                                        break;
                                    case 13:
                                        fb2Var3.j0();
                                        break;
                                    case 14:
                                        fb2 fb2Var4 = this.b;
                                        dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(fb2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        avb avbVar72 = fb2Var3.I;
                                        boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                        ub2 ub2Var = new ub2(null);
                                        ub2Var.N = new ArrayList();
                                        ub2Var.O = new ArrayList();
                                        ub2Var.Q = new ArrayList();
                                        ub2Var.d0 = true;
                                        ub2Var.g0 = new ArrayList();
                                        ub2Var.p0 = new HashMap();
                                        ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                        ub2Var.t0 = false;
                                        ub2Var.a0 = j52;
                                        ub2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                        ub2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ub2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ub2Var.e0(false);
                                            }
                                        }
                                        fb2Var3.presentFragment(ub2Var);
                                        break;
                                    case 17:
                                        long j6 = fb2Var3.w0;
                                        pc2 pc2Var = new pc2(null);
                                        pc2Var.w = new ArrayList();
                                        pc2Var.P = false;
                                        pc2Var.Q = false;
                                        pc2Var.F = j6;
                                        TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        pc2Var.f = M02;
                                        pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                        pc2Var.h = fb2Var3.y0;
                                        fb2Var3.presentFragment(pc2Var);
                                        break;
                                    case 18:
                                        fs8 fs8Var = new fs8(fb2Var3.w0);
                                        fs8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(fs8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                        qi5Var.c = fb2Var3.M0;
                                        qi5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(qi5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", fb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 22:
                                        yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(yq6Var);
                                        break;
                                    case 23:
                                        if (!bf2.V(fb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", fb2Var3.w0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                            lf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            fb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = g37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    if (bf2.R(fb2Var.x0)) {
                        avb avbVar24 = new avb(context2);
                        fb2Var.b0 = avbVar24;
                        avbVar24.o(R.drawable.msg_stats, ki6.L0(2131744451), true);
                        izb.Q(fb2Var.b0, gyb.K0(false), null, izb.M(i8));
                        final byte b23 = 6;
                        fb2Var.b0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                            public final /* synthetic */ fb2 b;

                            {
                                this.b = fb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b23;
                                byte b52 = 4;
                                vt5 vt5Var = null;
                                fb2 fb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", fb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = fb2Var3.R0;
                                        long j42 = fb2Var3.C0;
                                        if (!fb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, fb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", fb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 3:
                                        fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                                        break;
                                    case 4:
                                        fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                                        break;
                                    case 5:
                                        fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                                        break;
                                    case 6:
                                        fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", fb2Var3.C0);
                                        fb2Var3.presentFragment(new ig1(bundle3));
                                        break;
                                    case 8:
                                        fb2Var3.presentFragment(new fc(fb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                                        break;
                                    case 12:
                                        fb2Var3.o0();
                                        break;
                                    case 13:
                                        fb2Var3.j0();
                                        break;
                                    case 14:
                                        fb2 fb2Var4 = this.b;
                                        dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(fb2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        avb avbVar72 = fb2Var3.I;
                                        boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                                        ub2 ub2Var = new ub2(null);
                                        ub2Var.N = new ArrayList();
                                        ub2Var.O = new ArrayList();
                                        ub2Var.Q = new ArrayList();
                                        ub2Var.d0 = true;
                                        ub2Var.g0 = new ArrayList();
                                        ub2Var.p0 = new HashMap();
                                        ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                                        ub2Var.t0 = false;
                                        ub2Var.a0 = j52;
                                        ub2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                                        ub2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ub2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ub2Var.e0(false);
                                            }
                                        }
                                        fb2Var3.presentFragment(ub2Var);
                                        break;
                                    case 17:
                                        long j6 = fb2Var3.w0;
                                        pc2 pc2Var = new pc2(null);
                                        pc2Var.w = new ArrayList();
                                        pc2Var.P = false;
                                        pc2Var.Q = false;
                                        pc2Var.F = j6;
                                        TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        pc2Var.f = M02;
                                        pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                                        pc2Var.h = fb2Var3.y0;
                                        fb2Var3.presentFragment(pc2Var);
                                        break;
                                    case 18:
                                        fs8 fs8Var = new fs8(fb2Var3.w0);
                                        fs8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(fs8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                                        qi5Var.c = fb2Var3.M0;
                                        qi5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(qi5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", fb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(fb2Var3.y0);
                                        fb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 22:
                                        yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        yq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(yq6Var);
                                        break;
                                    case 23:
                                        if (!bf2.V(fb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", fb2Var3.w0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                            lf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            fb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = g37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    fb2Var.S.addView(fb2Var.P, l3f.o(-1, -2));
                    avbVar = fb2Var.f0;
                    if (avbVar != null) {
                        fb2Var.S.addView(avbVar, l3f.o(-1, -2));
                    }
                    if (!fb2Var.J0 && !fb2Var.x0.gigagroup) {
                        fb2Var.S.addView(fb2Var.Y, l3f.o(-1, -2));
                    }
                    if (!fb2Var.J0) {
                        fb2Var.S.addView(fb2Var.W, l3f.o(-1, -2));
                    }
                    fb2Var.S.addView(fb2Var.X, l3f.o(-1, -2));
                    fb2Var.S.addView(fb2Var.U, l3f.o(-1, -2));
                    avbVar2 = fb2Var.V;
                    if (avbVar2 != null && (chatFull = fb2Var.y0) != null && chatFull.requests_pending > 0) {
                        fb2Var.S.addView(avbVar2, l3f.o(-1, -2));
                    }
                    if (fb2Var.J0) {
                        fb2Var.S.addView(fb2Var.W, l3f.o(-1, -2));
                    }
                    if (!fb2Var.J0 || fb2Var.x0.gigagroup) {
                        i5 = -2;
                        fb2Var.S.addView(fb2Var.Y, l3f.o(-1, -2));
                    } else {
                        i5 = -2;
                    }
                    avbVar3 = fb2Var.b0;
                    if (avbVar3 != null) {
                        fb2Var.S.addView(avbVar3, l3f.o(-1, i5));
                    }
                    avbVar4 = fb2Var.Z;
                    if (avbVar4 != null) {
                        fb2Var.S.addView(avbVar4, l3f.o(-1, i5));
                    }
                    avbVar5 = fb2Var.a0;
                    if (avbVar5 != null) {
                        fb2Var.S.addView(avbVar5, l3f.o(-1, i5));
                    }
                    if (fb2Var.a0 != null && fb2Var.getMessagesController().n4.L2.f() && bf2.V(fb2Var.x0)) {
                        fb2Var.a0.setVisibility(0);
                    }
                    avbVar6 = fb2Var.Z;
                    if (avbVar6 != null) {
                        avb avbVar25 = fb2Var.a0;
                        avbVar6.setNeedDivider(avbVar25 != null && avbVar25.getVisibility() == 0);
                    }
                }
            }
            i4 = 0;
            avbVar15.setVisibility(i4);
            final byte b142 = 21;
            fb2Var.Y.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b142;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            avb avbVar162 = new avb(context2);
            fb2Var.W = avbVar162;
            izb.Q(avbVar162, gyb.K0(false), null, izb.M(i8));
            final byte b152 = 22;
            fb2Var.W.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b152;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            avb avbVar172 = new avb(context2);
            fb2Var.P = avbVar172;
            izb.Q(avbVar172, gyb.K0(false), null, izb.M(i8));
            final byte b162 = 23;
            fb2Var.P.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b162;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            if (bf2.y(28, fb2Var.x0)) {
            }
            avb avbVar192 = new avb(context2);
            fb2Var.X = avbVar192;
            final byte b182 = 0;
            izb.Q(avbVar192, gyb.K0(false), null, izb.M(i8));
            fb2Var.X.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b182;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            avb avbVar202 = new avb(context2);
            fb2Var.U = avbVar202;
            izb.Q(avbVar202, gyb.K0(false), null, izb.M(i8));
            final byte b192 = 2;
            fb2Var.U.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b192;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            if (!bf2.V(fb2Var.x0)) {
            }
            avb avbVar222 = new avb(context2);
            fb2Var.a0 = avbVar222;
            avbVar222.o(R.drawable.menu_feature_premium, c0(ki6.L0(2131752440)), false);
            izb.Q(fb2Var.a0, gyb.K0(false), null, izb.M(i8));
            final byte b212 = 4;
            fb2Var.a0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b212;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            fb2Var.a0.setVisibility(8);
            if (!bf2.T(fb2Var.x0)) {
            }
            avb avbVar232 = new avb(context2);
            fb2Var.Z = avbVar232;
            avbVar232.o(R.drawable.msg_log, ki6.L0(2131751038), false);
            izb.Q(fb2Var.Z, gyb.K0(false), null, izb.M(i8));
            final byte b222 = 5;
            fb2Var.Z.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b222;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            if (bf2.R(fb2Var.x0)) {
            }
            fb2Var.S.addView(fb2Var.P, l3f.o(-1, -2));
            avbVar = fb2Var.f0;
            if (avbVar != null) {
            }
            if (!fb2Var.J0) {
                fb2Var.S.addView(fb2Var.Y, l3f.o(-1, -2));
            }
            if (!fb2Var.J0) {
            }
            fb2Var.S.addView(fb2Var.X, l3f.o(-1, -2));
            fb2Var.S.addView(fb2Var.U, l3f.o(-1, -2));
            avbVar2 = fb2Var.V;
            if (avbVar2 != null) {
                fb2Var.S.addView(avbVar2, l3f.o(-1, -2));
            }
            if (fb2Var.J0) {
            }
            if (fb2Var.J0) {
            }
            i5 = -2;
            fb2Var.S.addView(fb2Var.Y, l3f.o(-1, -2));
            avbVar3 = fb2Var.b0;
            if (avbVar3 != null) {
            }
            avbVar4 = fb2Var.Z;
            if (avbVar4 != null) {
            }
            avbVar5 = fb2Var.a0;
            if (avbVar5 != null) {
            }
            if (fb2Var.a0 != null) {
                fb2Var.a0.setVisibility(0);
            }
            avbVar6 = fb2Var.Z;
            if (avbVar6 != null) {
            }
        }
        if (fb2Var.D0 != null) {
            avb avbVar26 = new avb(context2);
            fb2Var.l0 = avbVar26;
            zv9 K02 = gyb.K0(false);
            int i9 = gyb.c6;
            izb.Q(avbVar26, K02, null, izb.M(i9));
            fb2Var.l0.setPrioritizeTitleOverValue(true);
            fb2Var.S.addView(fb2Var.l0, l3f.o(-1, -2));
            final byte b24 = 7;
            fb2Var.l0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b24;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            fb2Var.x0();
            avb avbVar27 = new avb(context2);
            fb2Var.o0 = avbVar27;
            izb.Q(avbVar27, gyb.K0(false), null, izb.M(i9));
            fb2Var.o0.s(c0(ki6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            fb2Var.S.addView(fb2Var.o0, l3f.o(-1, -2));
            fb2Var.o0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b13;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            fb2Var.o0.h(45, fb2Var.E0 == null, false);
            TLRPC.UserFull userFull = fb2Var.E0;
            if (userFull != null) {
                avb avbVar28 = fb2Var.o0;
                if (userFull.starref_program == null) {
                    format = ki6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                avbVar28.w(format, z2);
            }
            if (!fb2Var.getMessagesController().n4.K2.f()) {
                fb2Var.o0.setVisibility(8);
            }
            avb avbVar29 = new avb(context2);
            fb2Var.p0 = avbVar29;
            izb.Q(avbVar29, gyb.K0(false), null, izb.M(i9));
            fb2Var.p0.o(R.drawable.msg_log, ki6.L0(2131753079), true);
            fb2Var.S.addView(fb2Var.p0, l3f.o(-1, -2));
            final byte b25 = 9;
            fb2Var.p0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b25;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            avb avbVar30 = new avb(context2);
            fb2Var.q0 = avbVar30;
            izb.Q(avbVar30, gyb.K0(false), null, izb.M(i9));
            fb2Var.q0.o(R.drawable.msg_media, ki6.L0(2131753080), true);
            fb2Var.S.addView(fb2Var.q0, l3f.o(-1, -2));
            final byte b26 = 10;
            fb2Var.q0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b26;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            avb avbVar31 = new avb(context2);
            fb2Var.r0 = avbVar31;
            izb.Q(avbVar31, gyb.K0(false), null, izb.M(i9));
            fb2Var.r0.o(R.drawable.msg_bot, ki6.L0(2131753088), true);
            fb2Var.S.addView(fb2Var.r0, l3f.o(-1, -2));
            final byte b27 = 11;
            fb2Var.r0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b27;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = fb2Var.x0;
        if (chat4 != null) {
            if (!bf2.N(chat4)) {
                fb2Var.S.setVisibility(8);
                fb2Var.H.setVisibility(8);
            }
            u1Var.addView(new cma(context2), l3f.o(-1, -2));
        } else if (fb2Var.D0 != null) {
            fb2Var.s0 = new qvb(12, fb2Var.resourceProvider, context2);
            String L0 = ki6.L0(2131753030);
            SpannableString valueOf = SpannableString.valueOf(L0);
            int indexOf = L0.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new eb2((byte) 0), indexOf, indexOf + 10, 33);
            }
            fb2Var.s0.setText(valueOf);
            u1Var.addView(fb2Var.s0, l3f.o(-1, -2));
            avb avbVar32 = new avb(context2);
            fb2Var.u0 = avbVar32;
            zv9 K03 = gyb.K0(true);
            ezb M = izb.M(i);
            int i10 = gyb.c6;
            izb.Q(avbVar32, K03, M, izb.M(i10));
            fb2Var.u0.o(R.drawable.menu_factcheck, ki6.L0(2131752904), false);
            avb avbVar33 = fb2Var.u0;
            int i11 = gyb.k6;
            avbVar33.g(i11, i11);
            u1Var.addView(fb2Var.u0, l3f.o(-1, -2));
            final byte b28 = 13;
            fb2Var.u0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b28;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j6 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j6;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j6));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = g37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            qvb qvbVar2 = new qvb(12, fb2Var.resourceProvider, context2);
            fb2Var.t0 = qvbVar2;
            qvbVar2.setFixedSize(12);
            u1Var.addView(fb2Var.t0, l3f.o(-1, -2));
            avb avbVar34 = fb2Var.u0;
            TLRPC.UserFull userFull2 = fb2Var.E0;
            avbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            qvb qvbVar3 = fb2Var.t0;
            TLRPC.UserFull userFull3 = fb2Var.E0;
            qvbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = fb2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                fb2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(fb2Var.T, l3f.o(-1, -2));
                yl5 yl5Var = new yl5(context2);
                yl5Var.setText(ki6.L0(2131753099));
                fb2Var.T.addView(yl5Var, l3f.o(-1, -2));
                avb avbVar35 = new avb(context2);
                fb2Var.m0 = avbVar35;
                izb.Q(avbVar35, gyb.K0(false), null, izb.M(i10));
                fb2Var.m0.setPrioritizeTitleOverValue(true);
                fb2Var.T.addView(fb2Var.m0, l3f.o(-1, -2));
                final tu0 g = tu0.g(fb2Var.currentAccount);
                final byte b29 = 0;
                fb2Var.m0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: ta2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        byte b30 = b29;
                        tu0 tu0Var = g;
                        fb2 fb2Var3 = this.b;
                        switch (b30) {
                            case 0:
                                long j6 = fb2Var3.C0;
                                if (tu0Var.h(j6, false) != null) {
                                    fb2Var3.presentFragment(new ju0(1, j6));
                                    break;
                                }
                                break;
                            default:
                                long j7 = fb2Var3.C0;
                                if (tu0Var.h(j7, false) != null) {
                                    fb2Var3.presentFragment(new ju0(0, j7));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d, 0));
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
                            fb2Var.m0.s(ki6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i3 = i10;
                    charSequence = "";
                    fb2Var.m0.s(ki6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new th6(bm.M(30.0f), fb2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    fb2Var.m0.s(ki6.L0(2131753097), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i3 = i10;
                    charSequence = "";
                }
                fb2Var.m0.setVisibility(g.b(j6) ? 0 : 8);
                avb avbVar36 = new avb(context2);
                fb2Var.n0 = avbVar36;
                izb.Q(avbVar36, gyb.K0(false), null, izb.M(i3));
                final byte b30 = 1;
                fb2Var.n0.setPrioritizeTitleOverValue(true);
                fb2Var.T.addView(fb2Var.n0, l3f.o(-1, -2));
                fb2Var.n0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: ta2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        byte b302 = b30;
                        tu0 tu0Var = g;
                        fb2 fb2Var3 = this.b;
                        switch (b302) {
                            case 0:
                                long j62 = fb2Var3.C0;
                                if (tu0Var.h(j62, false) != null) {
                                    fb2Var3.presentFragment(new ju0(1, j62));
                                    break;
                                }
                                break;
                            default:
                                long j7 = fb2Var3.C0;
                                if (tu0Var.h(j7, false) != null) {
                                    fb2Var3.presentFragment(new ju0(0, j7));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j6, false) != null) {
                    avb avbVar37 = fb2Var.n0;
                    String L02 = ki6.L0(2131753098);
                    if (g.c(j6).amount <= 0) {
                        c1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        c1 = m9b.c1(false, TextUtils.concat("XTR", m9b.J0(g.c(j6), 0.85f, ' ')), 0.85f, null);
                    }
                    avbVar37.s(L02, c1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new th6(bm.M(30.0f), fb2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    fb2Var.n0.s(ki6.L0(2131753098), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                fb2Var.n0.setVisibility(g.a(j6) ? 0 : 8);
                qvb qvbVar4 = new qvb(12, fb2Var.getResourceProvider(), context2);
                qvbVar4.setFixedSize(12);
                qvbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(qvbVar4, l3f.o(-1, 12));
                fb2Var.T.setVisibility((fb2Var.n0.getVisibility() == 0 || fb2Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = fb2Var.x0;
        if ((chat5 == null || !chat5.creator) && !((user = fb2Var.D0) != null && user.bot && user.bot_can_edit)) {
            fb2Var2 = fb2Var;
        } else {
            if (chat5 != null) {
                j2 = chat5.linked_community_id;
                j3 = -chat5.id;
            } else {
                TLRPC.User user3 = fb2Var.D0;
                j2 = user3.linked_community_id;
                j3 = user3.id;
            }
            final long j7 = j2;
            final boolean z9 = fb2Var.D0 != null;
            if (j7 != 0) {
                kq2 kq2Var = new kq2(context2, fb2Var.resourceProvider);
                fb2Var.h0 = kq2Var;
                kq2Var.a(fb2Var.currentAccount, fb2Var.getMessagesController().M0(Long.valueOf(j7)));
                kq2 kq2Var2 = fb2Var.h0;
                final byte b31 = 0;
                zv9 K04 = gyb.K0(false);
                int i13 = gyb.c6;
                izb.Q(kq2Var2, K04, null, izb.M(i13));
                fb2Var.h0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: ua2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (b31) {
                            case 0:
                                fb2 fb2Var3 = this.b;
                                oj7 messagesController = fb2Var3.getMessagesController();
                                long j8 = j7;
                                if (!bf2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    fb2Var3.showDialog(new ir2(fb2Var3, j8, null, null));
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new iq2(g37.k(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new bq2(g37.k(j7, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(fb2Var.h0, l3f.o(-1, -2));
                avb avbVar38 = new avb(context2);
                fb2Var.j0 = avbVar38;
                avbVar38.o(R.drawable.outline_community_remove_24, ki6.L0(z9 ? 2131751843 : fb2Var.J0 ? 2131751842 : 2131751841), false);
                avb avbVar39 = fb2Var.j0;
                int i14 = gyb.j7;
                avbVar39.g(i14, i14);
                izb.Q(fb2Var.j0, gyb.K0(false), null, izb.M(i13));
                fb2Var2 = fb2Var;
                fb2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: va2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        String M0 = ki6.M0(2131751874, null);
                        fb2 fb2Var3 = fb2.this;
                        dk.s0(fb2Var3, M0, ki6.M0(z9 ? 2131751876 : fb2Var3.J0 ? 2131751875 : 2131751873, null), ki6.M0(2131745963, null), true, new e40(fb2Var3, j3, j7, (byte) 2));
                    }
                });
                u1Var.addView(fb2Var2.j0, l3f.o(-1, -2));
                qvb qvbVar5 = new qvb(12, fb2Var2.getResourceProvider(), context2);
                fb2Var2.k0 = qvbVar5;
                qvbVar5.setFixedSize(14);
                fb2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(fb2Var2.k0, l3f.o(-1, 14));
            } else {
                fb2Var2 = fb2Var;
                avb avbVar40 = new avb(context2);
                fb2Var2.g0 = avbVar40;
                avbVar40.g(gyb.p6, gyb.o6);
                izb.V(fb2Var2.g0.getTextView(), gyb.Rl);
                izb.Q(fb2Var2.g0, gyb.K0(false), null, izb.M(gyb.c6));
                fb2Var2.g0.o(R.drawable.msg_groups, ki6.L0(z9 ? 2131751940 : fb2Var2.J0 ? 2131751938 : 2131751935), false);
                final byte b32 = 1;
                fb2Var2.g0.setOnClickListener(new View.OnClickListener(fb2Var2) { // from class: ua2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (b32) {
                            case 0:
                                fb2 fb2Var3 = this.b;
                                oj7 messagesController = fb2Var3.getMessagesController();
                                long j8 = j3;
                                if (!bf2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    fb2Var3.showDialog(new ir2(fb2Var3, j8, null, null));
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new iq2(g37.k(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new bq2(g37.k(j3, "dialog_id")));
                                break;
                        }
                    }
                });
                qvb qvbVar6 = new qvb(12, fb2Var2.resourceProvider, context2);
                fb2Var2.i0 = qvbVar6;
                qvbVar6.setText(ki6.L0(z9 ? 2131751939 : fb2Var2.J0 ? 2131751937 : 2131751934));
                u1Var.addView(fb2Var2.g0, l3f.o(-1, -2));
                u1Var.addView(fb2Var2.i0, l3f.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = fb2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            fb2Var2.d0 = frameLayout3;
            u1Var.addView(frameLayout3, l3f.o(-1, -2));
            ywb ywbVar = new ywb(context2);
            fb2Var2.e0 = ywbVar;
            izb.X(ywbVar.getTextView(), gyb.j7, null);
            izb.Q(fb2Var2.e0, gyb.K0(false), null, izb.M(gyb.c6));
            if (fb2Var2.D0 != null) {
                fb2Var2.e0.b(ki6.L0(2131751525), false);
            } else {
                boolean z10 = fb2Var2.J0;
                ywb ywbVar2 = fb2Var2.e0;
                if (z10) {
                    ywbVar2.b(ki6.L0(2131752390), false);
                } else {
                    ywbVar2.b(ki6.L0(2131751531), false);
                }
            }
            fb2Var2.d0.addView(fb2Var2.e0, l3f.c(-2.0f, -1));
            final byte b33 = 14;
            fb2Var2.e0.setOnClickListener(new View.OnClickListener(fb2Var2) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b33;
                    byte b52 = 4;
                    vt5 vt5Var = null;
                    fb2 fb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", fb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var);
                            break;
                        case 1:
                            bb2 bb2Var = fb2Var3.R0;
                            long j42 = fb2Var3.C0;
                            if (!fb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : fb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = fb2Var3.getMessagesController().M0(Long.valueOf(fb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = fb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vt5Var = vt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, fb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", fb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var2);
                            break;
                        case 3:
                            fb2Var3.presentFragment(new zv0(fb2Var3.w0));
                            break;
                        case 4:
                            fb2Var3.presentFragment(new zh1(-fb2Var3.w0));
                            break;
                        case 5:
                            fb2Var3.presentFragment(new ih1(fb2Var3.x0));
                            break;
                        case 6:
                            fb2Var3.presentFragment(vbb.f0(fb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", fb2Var3.C0);
                            fb2Var3.presentFragment(new ig1(bundle3));
                            break;
                        case 8:
                            fb2Var3.presentFragment(new fc(fb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + fb2.f0(fb2Var3.D0));
                            break;
                        case 12:
                            fb2Var3.o0();
                            break;
                        case 13:
                            fb2Var3.j0();
                            break;
                        case 14:
                            fb2 fb2Var4 = this.b;
                            dk.r(fb2Var4, false, fb2Var4.x0, null, false, true, true, false, new ya2(fb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(fb2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            avb avbVar72 = fb2Var3.I;
                            boolean z72 = avbVar72 != null && avbVar72.getVisibility() == 0;
                            ub2 ub2Var = new ub2(null);
                            ub2Var.N = new ArrayList();
                            ub2Var.O = new ArrayList();
                            ub2Var.Q = new ArrayList();
                            ub2Var.d0 = true;
                            ub2Var.g0 = new ArrayList();
                            ub2Var.p0 = new HashMap();
                            ub2Var.r0 = new hb2(ub2Var, (byte) 5);
                            ub2Var.t0 = false;
                            ub2Var.a0 = j52;
                            ub2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = fb2Var3.y0;
                            ub2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ub2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ub2Var.e0(false);
                                }
                            }
                            fb2Var3.presentFragment(ub2Var);
                            break;
                        case 17:
                            long j62 = fb2Var3.w0;
                            pc2 pc2Var = new pc2(null);
                            pc2Var.w = new ArrayList();
                            pc2Var.P = false;
                            pc2Var.Q = false;
                            pc2Var.F = j62;
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(j62));
                            pc2Var.f = M02;
                            pc2Var.s = bf2.T(M02) && !pc2Var.f.megagroup;
                            pc2Var.h = fb2Var3.y0;
                            fb2Var3.presentFragment(pc2Var);
                            break;
                        case 18:
                            fs8 fs8Var = new fs8(fb2Var3.w0);
                            fs8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(fs8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            qi5 qi5Var = new qi5(-fb2Var3.x0.id);
                            qi5Var.c = fb2Var3.M0;
                            qi5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(qi5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", fb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(fb2Var3.J0 || fb2Var3.x0.gigagroup) || bf2.Y(fb2Var3.x0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(fb2Var3.y0);
                            fb2Var3.presentFragment(ji2Var3);
                            break;
                        case 22:
                            yq6 yq6Var = new yq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            yq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(yq6Var);
                            break;
                        case 23:
                            if (!bf2.V(fb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", fb2Var3.w0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull8 = fb2Var3.y0;
                                lf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                fb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                fb2Var3.presentFragment(new ra2(fb2Var3.w0, fb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j72 = g37.j(9, "chatMode");
                            j72.putLong("chat_id", fb2Var3.w0);
                            j72.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j72));
                            break;
                    }
                }
            });
            u1Var.addView(new cma(context2), l3f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        fb2Var2.c = undoView;
        rz0Var.addView(undoView, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        mx3 mx3Var5 = fb2Var2.w;
        TLRPC.User user4 = fb2Var2.D0;
        mx3Var5.setText(ry3.l(user4 != null ? by2.p(user4) : fb2Var2.x0.title, fb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        mx3 mx3Var6 = fb2Var2.w;
        mx3Var6.setSelection(mx3Var6.p());
        TLRPC.ChatFull chatFull4 = fb2Var2.y0;
        if (chatFull4 != null) {
            fb2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = fb2Var2.E0;
            if (userFull4 != null) {
                fb2Var2.F.setText(userFull4.about);
            }
        }
        fb2Var2.q0();
        fb2Var2.v0(true, false);
        return fb2Var2.fragmentView;
    }

    public final boolean d0(boolean z) {
        mx3 mx3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.C0 != 0) {
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            mx3 mx3Var2 = this.w;
            if ((mx3Var2 != null && !this.D0.first_name.equals(mx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131743284, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ki6.M0(2131752958, null);
                    alertDialog$Builder.j(ki6.M0(2131754201, null), new ya2(this, b2));
                    alertDialog$Builder.g(ki6.M0(2131747222, null), new ya2(this, b));
                    showDialog(deVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && bf2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((mx3Var = this.w) != null && !this.x0.title.equals(mx3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ki6.M0(2131743284, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.J0) {
                    deVar2.U = ki6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = ki6.M0(2131749122, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ki6.M0(2131754201, "ApplyTheme"), new ya2(this, (byte) 2));
                alertDialog$Builder2.g(ki6.M0(2131747222, "PassportDiscard"), new ya2(this, (byte) 3));
                showDialog(deVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().n4.x1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // qv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        avb avbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = uv7.V;
        boolean z2 = true;
        long j = this.C0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.w0) {
                if (this.y0 == null && (editTextBoldCursor = this.F) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.y0 == null;
                this.y0 = chatFull;
                e0();
                if (j != 0) {
                    this.G0 = false;
                } else {
                    if (!this.F0) {
                        TLRPC.ChatFull chatFull2 = this.y0;
                    }
                    TLRPC.ChatFull chatFull3 = this.y0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.G0 = z;
                        avbVar = this.R;
                        if (avbVar != null) {
                            avbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    avbVar = this.R;
                    if (avbVar != null) {
                    }
                }
                if (bf2.T(this.x0) && !this.y0.hidden_prehistory) {
                    z2 = false;
                }
                this.K0 = z2;
                v0(false, false);
                if (z3) {
                    n0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == uv7.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                avb avbVar2 = this.R;
                if (avbVar2 != null) {
                    avbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = oj7.w5;
            if ((intValue & 2) != 0) {
                q0();
            }
            if ((intValue & 1) != 0) {
                x0();
                return;
            }
            return;
        }
        if (i == uv7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            ir5 ir5Var = this.parentLayout;
            if (ir5Var == null || ir5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == uv7.c5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.w0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.y0 = N0;
                if (N0 != null) {
                    this.L0 = N0.available_reactions;
                }
                y0(true);
                return;
            }
            return;
        }
        if (i != uv7.F3) {
            if (i == uv7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    s0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == uv7.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == uv7.A1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    ir5 ir5Var2 = this.parentLayout;
                    if (ir5Var2 == null || ir5Var2.getLastFragment() != this) {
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
            if (this.n0 != null) {
                tu0 g = tu0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(m9b.c1(false, TextUtils.concat("XTR", m9b.I0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                avb avbVar3 = this.l0;
                if (avbVar3 != null) {
                    avbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                tu0 g2 = tu0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d, 0));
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
                this.m0.w(spannableStringBuilder, true);
                avb avbVar4 = this.l0;
                if (avbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    avbVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.T;
                if (this.n0.getVisibility() != 0 && this.m0.getVisibility() != 0) {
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

    @Override // ku5
    public final boolean e() {
        return true;
    }

    public final void e0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            db7 db7Var = (db7) o40.h(1, arrayList);
            str = !TextUtils.isEmpty(db7Var.z) ? db7Var.z.toString() : !TextUtils.isEmpty(db7Var.v) ? db7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ki6.M0(2131742349, null);
        }
        this.f0.u(ki6.M0(2131742355, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void g0() {
        ij1 ij1Var = new ij1(-this.x0.id);
        ij1Var.m0 = this;
        presentFragment(ij1Var);
        oj7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", oj7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override // ku5
    public final bm8 getCloseIntoObject() {
        return null;
    }

    @Override // ku5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m7a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cb2 cb2Var = this.c0;
        int i = gyb.c6;
        arrayList.add(new kzb(cb2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.c0, 4, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.o6));
        arrayList.add(new kzb(this.c0, 0, new Class[]{avb.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.p6));
        arrayList.add(new kzb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        avb avbVar = this.V;
        if (avbVar != null) {
            arrayList.add(new kzb(avbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        arrayList.add(new kzb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.e6));
        arrayList.add(new kzb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f6));
        LinearLayout linearLayout = this.E;
        int i2 = gyb.X5;
        arrayList.add(new kzb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.e0, 4, new Class[]{ywb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.j7));
        arrayList.add(new kzb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        avb avbVar2 = this.L;
        if (avbVar2 != null) {
            arrayList.add(new kzb(avbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        avb avbVar3 = this.b0;
        if (avbVar3 != null) {
            arrayList.add(new kzb(avbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        return arrayList;
    }

    public final void h0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, ii1 ii1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        eb6 eb6Var = new eb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        eb6Var.m1(ii1Var);
        eb6Var.l1(tL_premium_boostsStatus, true);
        eb6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            eb6Var.H2 = new kz1(this, M0, (byte) 23);
        }
        showDialog(eb6Var);
    }

    public final void i0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            m41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? bm.V2(ki6.G(getMessagesController().n4.x1.f(), "ChannelTopicsForbidden", new Object[0])) : bm.V2(ki6.M0(2131752240, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        i64 i64Var = new i64(null);
        i64Var.a = j;
        i64Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        zp0 zp0Var = new zp0(this, view, (byte) 1);
        i64Var.c = z;
        i64Var.d = z2;
        i64Var.e = z3;
        i64Var.h = zp0Var;
        presentFragment(i64Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = jo4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        om3 om3Var = new om3(j);
        om3Var.setCurrentAccount(i);
        om3Var.E2 = new ag(om3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(om3Var);
    }

    public final void k0(long j, long j2) {
        oj7.s1(this.currentAccount).Z2(j, j2, true, false, new la2(this, (byte) 1));
    }

    public final /* synthetic */ void l0() {
        this.P0 = true;
        uv7 f = uv7.f(this.currentAccount);
        int i = oj7.w5;
        f.k(2, 2);
    }

    public final /* synthetic */ void m0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            oj7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xa2(this, (byte) 2));
        }
        t0(false, true);
        vc0 vc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        vc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void n0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new xa2(this, (byte) 0));
    }

    public final void o0() {
        this.s.n(this.v0 != null, new za2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        mx3 mx3Var = this.w;
        if (mx3Var == null || !mx3Var.e) {
            return d0(z);
        }
        if (!z) {
            return false;
        }
        mx3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().n4.x1.f()) goto L44;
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
        long j = this.w0;
        long j2 = this.C0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User X1 = j2 == 0 ? null : getMessagesController().X1(Long.valueOf(j2));
            this.D0 = X1;
            if (X1 == null) {
                TLRPC.User j0 = cm7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList O0 = cm7.a0(this.currentAccount).O0(hashSet);
                        if (!O0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) O0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            ad0 ad0Var = this.r;
            if (chat == null) {
            }
            lu5 lu5Var = this.s;
            lu5Var.a = this;
            lu5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, uv7.A1);
            getNotificationCenter().b(this, uv7.d1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = cm7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull H0 = cm7.a0(this.currentAccount).H0(this.w0, bf2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = H0;
                }
            }
            return false;
        }
        chat = this.x0;
        ad0 ad0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            ad0Var2.j(5L, this.x0.title, null, null);
            this.J0 = bf2.T(this.x0) && !this.x0.megagroup;
            TLRPC.Chat chat2 = this.x0;
            boolean z2 = chat2.forum;
            this.F0 = z2;
            this.H0 = chat2.forum_tabs;
            this.I0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.y0;
                }
                TLRPC.ChatFull chatFull2 = this.y0;
                if (chatFull2 != null) {
                }
                this.G0 = z;
                getNotificationCenter().b(this, uv7.V);
                getNotificationCenter().b(this, uv7.w5);
                getNotificationCenter().b(this, uv7.c5);
                getNotificationCenter().b(this, uv7.P3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, uv7.V);
            getNotificationCenter().b(this, uv7.w5);
            getNotificationCenter().b(this, uv7.c5);
            getNotificationCenter().b(this, uv7.P3);
        } else {
            ad0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, uv7.G0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, uv7.F3);
            }
        }
        lu5 lu5Var2 = this.s;
        lu5Var2.a = this;
        lu5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, uv7.A1);
        getNotificationCenter().b(this, uv7.d1);
        if (this.y0 != null) {
            n0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lu5 lu5Var = this.s;
        if (lu5Var != null) {
            lu5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, uv7.V);
            getNotificationCenter().n(this, uv7.w5);
            getNotificationCenter().n(this, uv7.c5);
            getNotificationCenter().n(this, uv7.P3);
        } else {
            getNotificationCenter().n(this, uv7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, uv7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, uv7.A1);
        getNotificationCenter().n(this, uv7.d1);
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.q();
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
        ArrayList arrayList = this.Q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qm) obj).n(null);
        }
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.u();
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
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.v();
            this.w.getEditText().requestFocus();
        }
        u0();
        bm.Y2(getParentActivity(), this.classGuid);
        v0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                izb.l(editTextBoldCursor, 30, gyb.A6, null);
            }
            vc0 vc0Var = this.e;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0() {
        mx3 mx3Var;
        String str;
        String str2;
        if (this.O0 || (mx3Var = this.w) == null) {
            return;
        }
        if (mx3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            bm.C3(this.w);
            return;
        }
        this.O0 = true;
        byte b = 20;
        String str3 = "";
        if (this.D0 != null) {
            TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
            setbotinfo.bot = getMessagesController().q1(this.D0);
            byte b2 = 4;
            setbotinfo.flags |= 4;
            setbotinfo.lang_code = "";
            if (!this.D0.first_name.equals(this.w.getText().toString())) {
                setbotinfo.name = this.w.getText().toString();
                setbotinfo.flags |= 8;
            }
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                setbotinfo.about = this.F.getText().toString();
                setbotinfo.flags |= 1;
            }
            this.b = new de(3, null, getParentActivity());
            this.b.setOnCancelListener(new pu0(this, getConnectionsManager().sendRequest(setbotinfo, new km(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        if (!bf2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new ya2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && bf2.T(this.x0)) {
            TLRPC.ChatFull chatFull = this.y0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.K0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().q5(this.w0, this.K0);
            }
        }
        if (this.s.g()) {
            this.N0 = true;
            de deVar = new de(3, null, getParentActivity());
            this.b = deVar;
            deVar.setOnCancelListener(new lt0(this, (byte) 6));
            this.b.show();
            return;
        }
        if (!this.x0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.w0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.y0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            oj7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zc5(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.F0;
        TLRPC.Chat chat = this.x0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
            boolean z5 = this.H0 != chat.forum_tabs;
            boolean z6 = this.I0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().p5(this.w0, this.F0, this.H0, this.I0);
            if (this.F0 && !this.H0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof gw1) && ((gw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).Z(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        ir5 parentLayout = getParentLayout();
                        HashSet hashSet = dac.s1;
                        ((ActionBarLayout) parentLayout).b(i, dac.G0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                w0(z5);
            }
        }
        finishFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        vt5 m;
        if (this.e == null || this.P0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        TLRPC.User X1 = this.C0 == 0 ? null : getMessagesController().X1(Long.valueOf(this.C0));
        if (M0 == null && X1 == null) {
            return;
        }
        this.D0 = X1;
        this.x0 = M0;
        if (X1 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.v0 = fileLocation;
                m = vt5.m(this.currentAccount, 1, X1);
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
                this.v0 = fileLocation;
                m = vt5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.c0 != null) {
            if (z || this.s.g()) {
                this.c0.o(R.drawable.msg_addphoto, ki6.M0(2131752172, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, ki6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new gb9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-bm.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().n4.L2.f && bf2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        qm m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !bf2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && bf2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(ilc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = qm.l(ilc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? qm.m(ilc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = sy6.d0(ilc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(ilc.t0, qm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.L2.f && bf2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        lu5 lu5Var = this.s;
        if (lu5Var != null) {
            lu5Var.f = bundle.getString("path");
        }
    }

    public final void s0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                this.D0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            avb avbVar = this.o0;
            if (avbVar != null) {
                avbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? ki6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            avb avbVar2 = this.u0;
            if (avbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                avbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            qvb qvbVar = this.t0;
            if (qvbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                qvbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        lu5 lu5Var = this.s;
        if (lu5Var != null && (str = lu5Var.f) != null) {
            bundle.putString("path", str);
        }
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            String obj = mx3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<n91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<n91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 16, (Object) this, z));
        this.h.start();
    }

    public final void u0() {
        avb avbVar;
        avb avbVar2;
        uc8 uc8Var;
        int u0;
        ArrayList<Integer> arrayList;
        dc8 dc8Var = this.M;
        if (dc8Var != null) {
            TLRPC.Chat chat = this.x0;
            avb avbVar3 = this.O;
            boolean z = (avbVar3 != null && avbVar3.getVisibility() == 0) || ((avbVar = this.R) != null && avbVar.getVisibility() == 0) || ((bf2.n0(this.x0) && bf2.N(this.x0)) || ((avbVar2 = this.N) != null && avbVar2.getVisibility() == 0));
            Paint paint = dc8Var.n;
            int i = dc8Var.a;
            cyb cybVar = dc8Var.d;
            if (chat != null) {
                dc8Var.w = z;
                dc8Var.r = new xub(ry3.m(chat.title, gyb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                uc8 uc8Var2 = dc8Var.x;
                if (uc8Var2 != null) {
                    uc8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = uc8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    uc8Var = new uc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    dc8Var.x = uc8Var;
                } else {
                    if (bf2.I(chat) >= 0) {
                        uc8 c = uc8.c(i, bf2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        uc8Var = c;
                    } else {
                        uc8Var = null;
                    }
                    dc8Var.x = uc8Var;
                }
                if (uc8Var != null) {
                    uc8Var.e(dc8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    dc8Var.r.m(i4);
                    paint.setColor(gyb.p1(0.1f, i4));
                    uc8 uc8Var3 = new uc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    uc8Var3.a = bm.M(11.0f);
                    uc8Var3.d();
                    dc8Var.y = uc8Var3;
                    uc8Var3.e(dc8Var);
                    return;
                }
                int F = bf2.F(chat);
                if (F < 7) {
                    int i5 = gyb.l8[F];
                    dc8Var.s = i5;
                    u0 = gyb.u0(i5, cybVar);
                } else {
                    ej7 ej7Var = oj7.s1(ilc.t0).H3;
                    dj7 d = ej7Var != null ? ej7Var.d(F) : null;
                    if (d != null) {
                        dc8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = gyb.l8[0];
                        dc8Var.s = i6;
                        u0 = gyb.u0(i6, cybVar);
                    }
                }
                dc8Var.r.m(u0);
                paint.setColor(gyb.p1(0.1f, u0));
                uc8 a2 = uc8.a(i, F);
                a2.a = bm.M(11.0f);
                a2.d();
                dc8Var.y = a2;
                a2.e(dc8Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(boolean z, boolean z2) {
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
        avb avbVar;
        avb avbVar2;
        avb avbVar3;
        avb avbVar4;
        String str3;
        int i7;
        avb avbVar5;
        avb avbVar6;
        avb avbVar7;
        avb avbVar8;
        avb avbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = bf2.t0(this.x0);
        qvb qvbVar = this.Q;
        if (qvbVar != null) {
            qvbVar.setVisibility((this.J != null || ((avbVar7 = this.K) != null && avbVar7.getVisibility() == 0) || (((avbVar8 = this.O) != null && avbVar8.getVisibility() == 0) || ((avbVar9 = this.I) != null && avbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        avb avbVar10 = this.Z;
        if (avbVar10 != null) {
            avbVar10.setVisibility(bf2.T(this.x0) ? 0 : 8);
        }
        avb avbVar11 = this.K;
        if (avbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                avbVar11.setVisibility(8);
            } else {
                avbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ki6.M0(2131751348, "Discussion"), ki6.M0(2131751340, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = bf2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        avb avbVar12 = this.K;
                        if (isEmpty) {
                            avbVar12.u(ki6.M0(2131751348, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            avbVar12.u(ki6.M0(2131751348, "Discussion"), o40.j("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = bf2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        avb avbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = ki6.M0(2131748601, "LinkedChannel");
                            String str4 = M03.title;
                            avb avbVar14 = this.R;
                            avbVar13.u(M04, str4, false, R.drawable.msg_channel, avbVar14 != null && avbVar14.getVisibility() == 0);
                        } else {
                            String M05 = ki6.M0(2131748601, "LinkedChannel");
                            String j = o40.j("@", K2);
                            avb avbVar15 = this.R;
                            avbVar13.u(M05, j, false, R.drawable.msg_channel, avbVar15 != null && avbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        avb avbVar16 = this.I;
        if (avbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                avbVar16.setVisibility(8);
            } else {
                avbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                avb avbVar17 = this.I;
                if (z4) {
                    avbVar17.q(ki6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    avbVar17.q(ki6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 == null || !(chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                boolean z5 = this.x0.noforwards;
                if (this.J0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743478;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743479;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743482;
                    }
                    M0 = ki6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743477;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743480;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743481;
                    }
                    M0 = ki6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                avb avbVar18 = this.J;
                if (z6) {
                    String M06 = ki6.M0(2131752236, "ChannelType");
                    avb avbVar19 = this.O;
                    avbVar18.u(M06, str5, false, R.drawable.msg_channel, (avbVar19 != null && avbVar19.getVisibility() == 0) || ((avbVar3 = this.K) != null && avbVar3.getVisibility() == 0) || ((avbVar4 = this.R) != null && avbVar4.getVisibility() == 0));
                } else {
                    String M07 = ki6.M0(2131749113, "GroupType");
                    avb avbVar20 = this.O;
                    avbVar18.u(M07, str5, false, R.drawable.msg_groups, (avbVar20 != null && avbVar20.getVisibility() == 0) || ((avbVar = this.K) != null && avbVar.getVisibility() == 0) || ((avbVar2 = this.R) != null && avbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? ki6.M0(2131743487, "TypeLocationGroupEdit") : String.format(o40.l(new StringBuilder("https://"), getMessagesController().P2, "/%s"), bf2.K(this.x0, false));
                avb avbVar21 = this.J;
                String M09 = ki6.M0(2131743488, "TypeLocationGroup");
                avb avbVar22 = this.O;
                avbVar21.u(M09, M08, false, R.drawable.msg_channel, (avbVar22 != null && avbVar22.getVisibility() == 0) || ((avbVar5 = this.K) != null && avbVar5.getVisibility() == 0) || ((avbVar6 = this.R) != null && avbVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752187;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752191;
            }
            this.O.u(ki6.M0(2131752188, "ChatHistoryShort"), ki6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
            this.O.setEnabled(!this.F0);
            boolean z7 = (this.F0 || t0 || ((chatFull = this.y0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.O.getAlpha() <= 0.0f && !z7) {
                this.O.setVisibility(8);
                u0();
            } else if (this.O.getVisibility() != 0 || this.O.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i8 = 0;
                boolean z8 = false;
                while (i8 < this.G.getChildCount()) {
                    LinearLayout linearLayout = this.G;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i8));
                    } else if (linearLayout.getChildAt(i8) == this.O) {
                        z8 = true;
                    }
                    i8++;
                    z8 = z8;
                }
                int i9 = 0;
                boolean z9 = false;
                while (i9 < this.x.getChildCount()) {
                    u1 u1Var = this.x;
                    if (z9) {
                        arrayList.add(u1Var.getChildAt(i9));
                    } else if (u1Var.getChildAt(i9) == this.G) {
                        z9 = true;
                    }
                    i9++;
                    z9 = z9;
                }
                if (this.O.getVisibility() != 0) {
                    this.O.setAlpha(0.0f);
                    this.O.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.O.setVisibility(0);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((View) arrayList.get(i10)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                }
                avb avbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(avbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                    this.T0.addListener(new nx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(f73.h);
                    this.T0.start();
                } else {
                    avbVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.O.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.O.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.O.setVisibility(z7 ? 0 : 8);
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ((View) arrayList.get(i11)).setTranslationY(0.0f);
                    }
                    this.T0 = null;
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                avb avbVar24 = this.V;
                if (avbVar24 != null) {
                    if (avbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, l3f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || bf2.Y(this.x0)) {
                    boolean T = bf2.T(this.x0);
                    avb avbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = ki6.M0(2131752343, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        avbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = ki6.M0(2131752343, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        avbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || bf2.Y(chat)) {
                        int i12 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i13 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i13++;
                            }
                            i2 = ji2.p0(tL_chatBannedRights) + i13;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.x0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.F0 && !tL_chatBannedRights2.manage_topics) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i2++;
                            }
                            i3 = i12;
                        } else {
                            i2 = i12;
                            i3 = i2;
                        }
                        avb avbVar26 = this.Y;
                        String M012 = ki6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        avbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        avb avbVar27 = this.Y;
                        CharSequence M013 = ki6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        avb avbVar28 = this.Z;
                        avbVar27.u(M013, format, false, R.drawable.msg_user_remove, (avbVar28 == null || avbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    avb avbVar29 = this.V;
                    if (avbVar29 != null) {
                        CharSequence M014 = ki6.M0(2131748353, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        avb avbVar30 = this.Z;
                        avbVar29.u(M014, format2, false, R.drawable.msg_requests, (avbVar30 == null || avbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    avb avbVar31 = this.U;
                    String M015 = ki6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    avbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    avb avbVar32 = this.Y;
                    CharSequence M016 = ki6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    avb avbVar33 = this.Z;
                    avbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (avbVar33 == null || avbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                avb avbVar34 = this.X;
                String M017 = ki6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = bf2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i14 = i;
                    int i15 = i14;
                    while (i14 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i14);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i15++;
                        }
                        i14++;
                    }
                    i4 = i15;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                avbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || bf2.Y(this.x0)) {
                    avb avbVar35 = this.U;
                    String M018 = ki6.M0(2131752343, "ChannelMembers");
                    avb avbVar36 = this.Z;
                    avbVar35.o(R.drawable.msg_groups, M018, avbVar36 != null && avbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    avb avbVar37 = this.Y;
                    if (z10) {
                        String M019 = ki6.M0(2131752421, null);
                        avb avbVar38 = this.Z;
                        avbVar37.o(R.drawable.msg_chats_remove, M019, avbVar38 != null && avbVar38.getVisibility() == 0);
                    } else {
                        avbVar37.o(R.drawable.msg_permissions, ki6.M0(2131752297, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, ki6.M0(2131752249, "ChannelSubscribers"), true);
                    avb avbVar39 = this.Y;
                    String M020 = ki6.M0(2131752421, null);
                    avb avbVar40 = this.Z;
                    avbVar39.o(R.drawable.msg_chats_remove, M020, avbVar40 != null && avbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, ki6.M0(2131752486, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(bf2.w(1, this.x0) ? i : 8);
            y0(z3);
            if (this.y0 == null || !bf2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i16 = this.y0.invitesCount;
                avb avbVar41 = this.W;
                if (i16 > 0) {
                    avbVar41.u(ki6.M0(2131748861, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    avbVar41.u(ki6.M0(2131748861, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            z0(null);
        }
    }

    public final void w0(boolean z) {
        om3 om3Var;
        gl3 gl3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof gw1) {
                    gw1 gw1Var = (gw1) fragmentStack.get(i);
                    if (gw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(gw1Var, false);
                        gw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, gw1Var)) {
                            uv7.e().j(gw1Var.ia);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new dac(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof dac)) {
                    dac dacVar = (dac) fragmentStack.get(i);
                    if (dacVar.f() != null && dacVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(dacVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof om3) && (om3Var = (om3) fragmentStack.get(i)) != null && (gl3Var = om3Var.H3) != null && gl3Var.c()) {
                    om3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void x0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(ki6.M0(2131752980, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<TLRPC.TL_username> arrayList = this.D0.usernames;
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
        this.l0.u(ki6.M0(2131752979, null), ki6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // ku5
    public final boolean y() {
        return false;
    }

    public final void y0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = bf2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = ki6.M0(2131746021, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(ki6.M0(2131746029, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? ki6.M0(2131746021, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? ki6.M0(2131746021, null) : ki6.a0(null, null, 2131746026, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = ki6.M0(2131746028, null);
        }
        str = str2;
        this.P.u(ki6.M0(2131746029, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void z0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(ki6.M0(2131746738, null), ki6.M0(2131746728, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(ki6.M0(2131746738, null), m9b.c1(false, ki6.a0(null, null, 2131746712, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // ku5
    public final void U() {
    }
}
