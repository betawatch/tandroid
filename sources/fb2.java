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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class fb2 extends e implements fu5, kv7 {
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
    public wla H;
    public boolean H0;
    public pub I;
    public boolean I0;
    public pub J;
    public boolean J0;
    public pub K;
    public boolean K0;
    public pub L;
    public TLRPC.ChatReactions L0;
    public xb8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public pub N;
    public boolean N0;
    public pub O;
    public boolean O0;
    public pub P;
    public boolean P0;
    public fvb Q;
    public final ArrayList Q0;
    public pub R;
    public final bb2 R0;
    public LinearLayout S;
    public ab9 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public pub U;
    public pub V;
    public pub W;
    public pub X;
    public pub Y;
    public pub Z;
    public bva a;
    public pub a0;
    public de b;
    public pub b0;
    public UndoView c;
    public cb2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public vc0 e;
    public nwb e0;
    public n91 f;
    public pub f0;
    public pub g0;
    public AnimatorSet h;
    public kq2 h0;
    public fvb i0;
    public pub j0;
    public fvb k0;
    public pub l0;
    public pub m0;
    public RadialProgressView n;
    public pub n0;
    public pub o0;
    public pub p0;
    public pub q0;
    public final ad0 r;
    public pub r0;
    public final gu5 s;
    public fvb s0;
    public fvb t0;
    public pub u0;
    public TLRPC.FileLocation v0;
    public jx3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public g7a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public fb2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new bb2(this);
        this.r = new ad0((rxb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new gu5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new gu5((M0 == null || !bf2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder c0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4(10);
        ij4Var.a.setTypeface(bm.q1("fonts/num.otf"));
        ij4Var.f = vxb.v0(null, vxb.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // fu5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // fu5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // fu5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.qj));
        hashSet.add(Integer.valueOf(vxb.pj));
        hashSet.add(Integer.valueOf(vxb.oj));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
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
        pub pubVar;
        pub pubVar2;
        int i5;
        pub pubVar3;
        pub pubVar4;
        pub pubVar5;
        pub pubVar6;
        TLRPC.ChatFull chatFull;
        boolean z3;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        rz0 rz0Var = new rz0(this, context, (byte) 2);
        rz0Var.setOnTouchListener(new y52((byte) 1));
        this.fragmentView = rz0Var;
        byte b2 = 9;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        g7a g7aVar = new g7a(context, this.x, this.resourceProvider, false);
        this.y = g7aVar;
        g7aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        rz0Var.addView(this.y, x2f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(fi6.L0(2131752381));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i6 = vxb.X5;
        xyb.h(i6, null, linearLayout2);
        u1Var.addView(this.d, x2f.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, x2f.o(-1, -2));
        byte b3 = 3;
        vc0 vc0Var = new vc0(b3, context, this);
        this.e = vc0Var;
        vc0Var.setRoundRadius(this.F0 ? bm.M(16.0f) : bm.M(32.0f));
        if (this.D0 != null || bf2.d(this.x0)) {
            View view = this.e;
            boolean z4 = fi6.a0;
            frameLayout2.addView(view, x2f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            n91 n91Var = new n91(this, context, paint, b3);
            this.f = n91Var;
            boolean z5 = fi6.a0;
            frameLayout2.addView(n91Var, x2f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(bm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            View view2 = this.n;
            boolean z6 = fi6.a0;
            frameLayout2.addView(view2, x2f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = fb2Var3.w0;
                            pub pubVar7 = fb2Var3.I;
                            boolean z7 = pubVar7 != null && pubVar7.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b5);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
        } else {
            View view3 = this.e;
            boolean z7 = fi6.a0;
            frameLayout2.addView(view3, x2f.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        jx3 jx3Var2 = new jx3(context, rz0Var, this);
        this.w = jx3Var2;
        long j4 = this.C0;
        if (j4 != 0) {
            jx3Var2.setHint(fi6.L0(2131752999));
        } else if (this.J0) {
            jx3Var2.setHint(fi6.M0(2131751083, "EnterChannelName"));
        } else {
            jx3Var2.setHint(fi6.M0(2131749143, "GroupName"));
        }
        jx3 jx3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        jx3Var3.setEnabled(chat != null || bf2.d(chat));
        jx3 jx3Var4 = this.w;
        jx3Var4.setFocusable(jx3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, b2));
        this.w.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        View view4 = this.w;
        boolean z8 = fi6.a0;
        frameLayout2.addView(view4, x2f.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, x2f.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || bf2.d(this.x0)) {
            cb2 cb2Var = new cb2(context);
            this.c0 = cb2Var;
            xyb.Q(cb2Var, vxb.K0(false), null, xyb.M(vxb.c6));
            this.c0.g(vxb.p6, vxb.o6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b4;
                    byte b5 = 4;
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = fb2Var3.w0;
                            pub pubVar7 = fb2Var3.I;
                            boolean z72 = pubVar7 != null && pubVar7.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b5);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, x2f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        xyb.E(this.F, vxb.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i7 = vxb.A6;
        xyb.X(editTextBoldCursor2, i7, null);
        this.F.setPadding(0, 0, 0, bm.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(fi6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || bf2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ov7.d4)});
        this.F.setHint(fi6.M0(2131751419, "DescriptionOptionalPlaceholder"));
        xyb.u(this.F, i7);
        this.F.setCursorSize(bm.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, x2f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, x2f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new t6(this, (byte) 7));
        this.F.addTextChangedListener(new db2());
        wla wlaVar = new wla(context);
        this.H = wlaVar;
        u1Var.addView(wlaVar, x2f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, x2f.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            final byte b5 = 15;
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                pub pubVar7 = new pub(context);
                this.I = pubVar7;
                z3 = true;
                xyb.Q(pubVar7, vxb.K0(true), xyb.M(i6), xyb.M(vxb.c6));
                this.G.addView(this.I, x2f.o(-1, -2));
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b5;
                        byte b52 = 4;
                        qt5 qt5Var = null;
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
                                                    qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                    lj6 lj6Var = new lj6(4);
                                    lj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(lj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                pub pubVar72 = fb2Var3.I;
                                boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                zr8 zr8Var = new zr8(fb2Var3.w0);
                                zr8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(zr8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                li5 li5Var = new li5(-fb2Var3.x0.id);
                                li5Var.c = fb2Var3.M0;
                                li5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(li5Var);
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
                                tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(tq6Var);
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
                                Bundle j7 = a37.j(9, "chatMode");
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
                pub pubVar8 = new pub(context);
                this.J = pubVar8;
                xyb.Q(pubVar8, vxb.K0(z3), xyb.M(i6), xyb.M(vxb.c6));
                this.G.addView(this.J, x2f.o(-1, -2));
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: sa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b6;
                        byte b52 = 4;
                        qt5 qt5Var = null;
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
                                                    qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                    lj6 lj6Var = new lj6(4);
                                    lj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(lj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                pub pubVar72 = fb2Var3.I;
                                boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                zr8 zr8Var = new zr8(fb2Var3.w0);
                                zr8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(zr8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                li5 li5Var = new li5(-fb2Var3.x0.id);
                                li5Var.c = fb2Var3.M0;
                                li5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(li5Var);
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
                                tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(tq6Var);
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
                                Bundle j7 = a37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            }
            if (bf2.T(this.x0) && ((this.J0 && bf2.y(z3 ? 1 : 0, this.x0)) || (!this.J0 && bf2.y(0, this.x0)))) {
                pub pubVar9 = new pub(context);
                this.K = pubVar9;
                xyb.Q(pubVar9, vxb.K0(true), xyb.M(i6), xyb.M(vxb.c6));
                this.G.addView(this.K, x2f.o(-1, -2));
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
                        qt5 qt5Var = null;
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
                                                    qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                    lj6 lj6Var = new lj6(4);
                                    lj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(lj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                pub pubVar72 = fb2Var3.I;
                                boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                zr8 zr8Var = new zr8(fb2Var3.w0);
                                zr8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(zr8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                li5 li5Var = new li5(-fb2Var3.x0.id);
                                li5Var.c = fb2Var3.M0;
                                li5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(li5Var);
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
                                tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(tq6Var);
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
                                Bundle j7 = a37.j(9, "chatMode");
                                j7.putLong("chat_id", fb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                fb2Var3.presentFragment(new gw1(j7));
                                break;
                        }
                    }
                });
            }
            if (bf2.V(this.x0) && this.J0 && bf2.y(1, this.x0)) {
                pub pubVar10 = new pub(context);
                this.L = pubVar10;
                xyb.Q(pubVar10, vxb.K0(true), xyb.M(i6), xyb.M(vxb.c6));
                this.L.s(fi6.L0(2131746738), "", R.drawable.msg_markunread, true);
                this.G.addView(this.L, x2f.o(-1, -2));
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
                        qt5 qt5Var = null;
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
                                                    qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                    lj6 lj6Var = new lj6(4);
                                    lj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(lj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                pub pubVar72 = fb2Var3.I;
                                boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                zr8 zr8Var = new zr8(fb2Var3.w0);
                                zr8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(zr8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                li5 li5Var = new li5(-fb2Var3.x0.id);
                                li5Var.c = fb2Var3.M0;
                                li5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(li5Var);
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
                                tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(tq6Var);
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
                                Bundle j7 = a37.j(9, "chatMode");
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
                xb8 xb8Var = new xb8(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = xb8Var;
                xyb.Q(xb8Var, vxb.K0(true), xyb.M(i), xyb.M(vxb.c6));
                this.G.addView(this.M, x2f.o(-1, -2));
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
                        qt5 qt5Var = null;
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
                                                    qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                    lj6 lj6Var = new lj6(4);
                                    lj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(lj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = fb2Var3.w0;
                                pub pubVar72 = fb2Var3.I;
                                boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                zr8 zr8Var = new zr8(fb2Var3.w0);
                                zr8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(zr8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                li5 li5Var = new li5(-fb2Var3.x0.id);
                                li5Var.c = fb2Var3.M0;
                                li5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(li5Var);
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
                                tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(tq6Var);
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
                                Bundle j7 = a37.j(9, "chatMode");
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
                pub pubVar11 = new pub(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.N = pubVar11;
                xyb.Q(pubVar11, vxb.K0(true), xyb.M(i), xyb.M(vxb.c6));
                this.N.n(R.drawable.msg_translate, fi6.L0(2131752426), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j5, new qmc(this) { // from class: wa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = this;
                    }

                    @Override // qmc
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
                this.G.addView(this.N, x2f.o(-1, -2));
                frameLayout = frameLayout2;
                fb2Var = this;
                this.N.setOnClickListener(new xg(this, new boolean[]{false}, j5, (byte) 2));
            }
            if (!fb2Var.J0 && bf2.w(2, fb2Var.x0) && (bf2.T(fb2Var.x0) || fb2Var.x0.creator)) {
                pub pubVar12 = new pub(context3);
                fb2Var.O = pubVar12;
                xyb.Q(pubVar12, vxb.K0(true), xyb.M(i), xyb.M(vxb.c6));
                fb2Var.G.addView(fb2Var.O, x2f.o(-1, -2));
                fb2Var.O.setOnClickListener(new fd1((Object) fb2Var, (Object) context3, (byte) 15));
            }
            if (bf2.n0(fb2Var.x0) && bf2.N(fb2Var.x0) && !bf2.Y(fb2Var.x0)) {
                final byte b11 = 1;
                ij7.s1(fb2Var.currentAccount).G0().a(-fb2Var.x0.id, new qmc(fb2Var) { // from class: wa2
                    public final /* synthetic */ fb2 b;

                    {
                        this.b = fb2Var;
                    }

                    @Override // qmc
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
                xb8 xb8Var2 = new xb8(fb2Var.currentAccount, -fb2Var.x0.id, fb2Var.getResourceProvider(), context3);
                fb2Var.M = xb8Var2;
                xyb.Q(xb8Var2, vxb.K0(true), xyb.M(i), xyb.M(vxb.c6));
                fb2Var.G.addView(fb2Var.M, x2f.o(-1, -2));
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
                        qt5 qt5Var = null;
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
                                                    qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                    lj6 lj6Var = new lj6(4);
                                    lj6Var.m0 = -fb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                    fb2Var3.presentFragment(lj6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j52 = fb2Var3.w0;
                                pub pubVar72 = fb2Var3.I;
                                boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                zr8 zr8Var = new zr8(fb2Var3.w0);
                                zr8Var.s = new ya2(fb2Var3, b52);
                                fb2Var3.presentFragment(zr8Var);
                                break;
                            case 19:
                                fb2Var3.g0();
                                break;
                            case 20:
                                li5 li5Var = new li5(-fb2Var3.x0.id);
                                li5Var.c = fb2Var3.M0;
                                li5Var.m0 = fb2Var3;
                                fb2Var3.presentFragment(li5Var);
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
                                tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                fb2Var3.presentFragment(tq6Var);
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
                                Bundle j7 = a37.j(9, "chatMode");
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
                pub pubVar13 = new pub(23, null, context, false, true);
                context2 = context;
                fb2Var.R = pubVar13;
                xyb.Q(pubVar13, vxb.K0(true), xyb.M(i), xyb.M(vxb.c6));
                fb2Var.R.n(R.drawable.msg_topics, fi6.L0(2131752241), fb2Var.F0);
                fb2Var.R.getCheckBox().setIcon(fb2Var.G0 ? 0 : R.drawable.permission_locked);
                fb2Var.G.addView(fb2Var.R, x2f.c(-2.0f, -1));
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
            fb2Var.a = fb2Var.simpleActionBar.C(1, fi6.L0(2131745586), null, null);
        }
        if (fb2Var.I == null && fb2Var.O == null && fb2Var.J == null && fb2Var.K == null && fb2Var.R == null) {
            i2 = -2;
        } else {
            fvb fvbVar = new fvb(12, fb2Var.resourceProvider, context2);
            fb2Var.Q = fvbVar;
            if (fb2Var.R != null) {
                fvbVar.setText(fi6.L0(2131750542));
            } else {
                fvbVar.setFixedSize(12);
            }
            i2 = -2;
            u1Var.addView(fb2Var.Q, x2f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        fb2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(fb2Var.S, x2f.o(-1, i2));
        final byte b13 = 8;
        if (fb2Var.x0 != null) {
            pub pubVar14 = new pub(context2);
            fb2Var.Y = pubVar14;
            tv9 K0 = vxb.K0(false);
            int i8 = vxb.c6;
            xyb.Q(pubVar14, K0, null, xyb.M(i8));
            pub pubVar15 = fb2Var.Y;
            if (!bf2.T(fb2Var.x0)) {
                TLRPC.Chat chat3 = fb2Var.x0;
                if (!chat3.creator && (!bf2.N(chat3) || !bf2.d(fb2Var.x0))) {
                    i4 = 8;
                    pubVar15.setVisibility(i4);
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
                            qt5 qt5Var = null;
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
                                                        qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                        lj6 lj6Var = new lj6(4);
                                        lj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(lj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    pub pubVar72 = fb2Var3.I;
                                    boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                    zr8 zr8Var = new zr8(fb2Var3.w0);
                                    zr8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(zr8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    li5 li5Var = new li5(-fb2Var3.x0.id);
                                    li5Var.c = fb2Var3.M0;
                                    li5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(li5Var);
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
                                    tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(tq6Var);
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
                                    Bundle j7 = a37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    pub pubVar16 = new pub(context2);
                    fb2Var.W = pubVar16;
                    xyb.Q(pubVar16, vxb.K0(false), null, xyb.M(i8));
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
                            qt5 qt5Var = null;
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
                                                        qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                        lj6 lj6Var = new lj6(4);
                                        lj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(lj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    pub pubVar72 = fb2Var3.I;
                                    boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                    zr8 zr8Var = new zr8(fb2Var3.w0);
                                    zr8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(zr8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    li5 li5Var = new li5(-fb2Var3.x0.id);
                                    li5Var.c = fb2Var3.M0;
                                    li5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(li5Var);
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
                                    tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(tq6Var);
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
                                    Bundle j7 = a37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    pub pubVar17 = new pub(context2);
                    fb2Var.P = pubVar17;
                    xyb.Q(pubVar17, vxb.K0(false), null, xyb.M(i8));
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
                            qt5 qt5Var = null;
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
                                                        qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                        lj6 lj6Var = new lj6(4);
                                        lj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(lj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    pub pubVar72 = fb2Var3.I;
                                    boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                    zr8 zr8Var = new zr8(fb2Var3.w0);
                                    zr8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(zr8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    li5 li5Var = new li5(-fb2Var3.x0.id);
                                    li5Var.c = fb2Var3.M0;
                                    li5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(li5Var);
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
                                    tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(tq6Var);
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
                                    Bundle j7 = a37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    if (bf2.y(28, fb2Var.x0)) {
                        pub pubVar18 = new pub(context2);
                        fb2Var.f0 = pubVar18;
                        xyb.Q(pubVar18, vxb.K0(false), null, xyb.M(i8));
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
                                qt5 qt5Var = null;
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
                                                            qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                            lj6 lj6Var = new lj6(4);
                                            lj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(lj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        pub pubVar72 = fb2Var3.I;
                                        boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                        zr8 zr8Var = new zr8(fb2Var3.w0);
                                        zr8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(zr8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        li5 li5Var = new li5(-fb2Var3.x0.id);
                                        li5Var.c = fb2Var3.M0;
                                        li5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(li5Var);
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
                                        tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(tq6Var);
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
                                        Bundle j7 = a37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                        fb2Var.e0();
                    }
                    pub pubVar19 = new pub(context2);
                    fb2Var.X = pubVar19;
                    final byte b18 = 0;
                    xyb.Q(pubVar19, vxb.K0(false), null, xyb.M(i8));
                    fb2Var.X.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                        public final /* synthetic */ fb2 b;

                        {
                            this.b = fb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b18;
                            byte b52 = 4;
                            qt5 qt5Var = null;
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
                                                        qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                        lj6 lj6Var = new lj6(4);
                                        lj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(lj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    pub pubVar72 = fb2Var3.I;
                                    boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                    zr8 zr8Var = new zr8(fb2Var3.w0);
                                    zr8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(zr8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    li5 li5Var = new li5(-fb2Var3.x0.id);
                                    li5Var.c = fb2Var3.M0;
                                    li5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(li5Var);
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
                                    tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(tq6Var);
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
                                    Bundle j7 = a37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    pub pubVar20 = new pub(context2);
                    fb2Var.U = pubVar20;
                    xyb.Q(pubVar20, vxb.K0(false), null, xyb.M(i8));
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
                            qt5 qt5Var = null;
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
                                                        qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                        lj6 lj6Var = new lj6(4);
                                        lj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(lj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    pub pubVar72 = fb2Var3.I;
                                    boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                    zr8 zr8Var = new zr8(fb2Var3.w0);
                                    zr8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(zr8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    li5 li5Var = new li5(-fb2Var3.x0.id);
                                    li5Var.c = fb2Var3.M0;
                                    li5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(li5Var);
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
                                    tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(tq6Var);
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
                                    Bundle j7 = a37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    if (!bf2.V(fb2Var.x0)) {
                        pub pubVar21 = new pub(context2);
                        fb2Var.V = pubVar21;
                        xyb.Q(pubVar21, vxb.K0(false), null, xyb.M(i8));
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
                                qt5 qt5Var = null;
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
                                                            qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                            lj6 lj6Var = new lj6(4);
                                            lj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(lj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        pub pubVar72 = fb2Var3.I;
                                        boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                        zr8 zr8Var = new zr8(fb2Var3.w0);
                                        zr8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(zr8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        li5 li5Var = new li5(-fb2Var3.x0.id);
                                        li5Var.c = fb2Var3.M0;
                                        li5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(li5Var);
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
                                        tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(tq6Var);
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
                                        Bundle j7 = a37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    pub pubVar22 = new pub(context2);
                    fb2Var.a0 = pubVar22;
                    pubVar22.o(R.drawable.menu_feature_premium, c0(fi6.L0(2131752440)), false);
                    xyb.Q(fb2Var.a0, vxb.K0(false), null, xyb.M(i8));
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
                            qt5 qt5Var = null;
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
                                                        qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                        lj6 lj6Var = new lj6(4);
                                        lj6Var.m0 = -fb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                        fb2Var3.presentFragment(lj6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = fb2Var3.w0;
                                    pub pubVar72 = fb2Var3.I;
                                    boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                    zr8 zr8Var = new zr8(fb2Var3.w0);
                                    zr8Var.s = new ya2(fb2Var3, b52);
                                    fb2Var3.presentFragment(zr8Var);
                                    break;
                                case 19:
                                    fb2Var3.g0();
                                    break;
                                case 20:
                                    li5 li5Var = new li5(-fb2Var3.x0.id);
                                    li5Var.c = fb2Var3.M0;
                                    li5Var.m0 = fb2Var3;
                                    fb2Var3.presentFragment(li5Var);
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
                                    tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                    tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                    fb2Var3.presentFragment(tq6Var);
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
                                    Bundle j7 = a37.j(9, "chatMode");
                                    j7.putLong("chat_id", fb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                    fb2Var3.presentFragment(new gw1(j7));
                                    break;
                            }
                        }
                    });
                    fb2Var.a0.setVisibility(8);
                    if (!bf2.T(fb2Var.x0) || fb2Var.x0.gigagroup) {
                        pub pubVar23 = new pub(context2);
                        fb2Var.Z = pubVar23;
                        pubVar23.o(R.drawable.msg_log, fi6.L0(2131751038), false);
                        xyb.Q(fb2Var.Z, vxb.K0(false), null, xyb.M(i8));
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
                                qt5 qt5Var = null;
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
                                                            qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                            lj6 lj6Var = new lj6(4);
                                            lj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(lj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        pub pubVar72 = fb2Var3.I;
                                        boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                        zr8 zr8Var = new zr8(fb2Var3.w0);
                                        zr8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(zr8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        li5 li5Var = new li5(-fb2Var3.x0.id);
                                        li5Var.c = fb2Var3.M0;
                                        li5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(li5Var);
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
                                        tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(tq6Var);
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
                                        Bundle j7 = a37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    if (bf2.R(fb2Var.x0)) {
                        pub pubVar24 = new pub(context2);
                        fb2Var.b0 = pubVar24;
                        pubVar24.o(R.drawable.msg_stats, fi6.L0(2131744451), true);
                        xyb.Q(fb2Var.b0, vxb.K0(false), null, xyb.M(i8));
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
                                qt5 qt5Var = null;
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
                                                            qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                            lj6 lj6Var = new lj6(4);
                                            lj6Var.m0 = -fb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                            fb2Var3.presentFragment(lj6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = fb2Var3.w0;
                                        pub pubVar72 = fb2Var3.I;
                                        boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                                        zr8 zr8Var = new zr8(fb2Var3.w0);
                                        zr8Var.s = new ya2(fb2Var3, b52);
                                        fb2Var3.presentFragment(zr8Var);
                                        break;
                                    case 19:
                                        fb2Var3.g0();
                                        break;
                                    case 20:
                                        li5 li5Var = new li5(-fb2Var3.x0.id);
                                        li5Var.c = fb2Var3.M0;
                                        li5Var.m0 = fb2Var3;
                                        fb2Var3.presentFragment(li5Var);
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
                                        tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                                        tq6Var.n0(chatFull7, chatFull7.exported_invite);
                                        fb2Var3.presentFragment(tq6Var);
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
                                        Bundle j7 = a37.j(9, "chatMode");
                                        j7.putLong("chat_id", fb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                                        fb2Var3.presentFragment(new gw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    fb2Var.S.addView(fb2Var.P, x2f.o(-1, -2));
                    pubVar = fb2Var.f0;
                    if (pubVar != null) {
                        fb2Var.S.addView(pubVar, x2f.o(-1, -2));
                    }
                    if (!fb2Var.J0 && !fb2Var.x0.gigagroup) {
                        fb2Var.S.addView(fb2Var.Y, x2f.o(-1, -2));
                    }
                    if (!fb2Var.J0) {
                        fb2Var.S.addView(fb2Var.W, x2f.o(-1, -2));
                    }
                    fb2Var.S.addView(fb2Var.X, x2f.o(-1, -2));
                    fb2Var.S.addView(fb2Var.U, x2f.o(-1, -2));
                    pubVar2 = fb2Var.V;
                    if (pubVar2 != null && (chatFull = fb2Var.y0) != null && chatFull.requests_pending > 0) {
                        fb2Var.S.addView(pubVar2, x2f.o(-1, -2));
                    }
                    if (fb2Var.J0) {
                        fb2Var.S.addView(fb2Var.W, x2f.o(-1, -2));
                    }
                    if (!fb2Var.J0 || fb2Var.x0.gigagroup) {
                        i5 = -2;
                        fb2Var.S.addView(fb2Var.Y, x2f.o(-1, -2));
                    } else {
                        i5 = -2;
                    }
                    pubVar3 = fb2Var.b0;
                    if (pubVar3 != null) {
                        fb2Var.S.addView(pubVar3, x2f.o(-1, i5));
                    }
                    pubVar4 = fb2Var.Z;
                    if (pubVar4 != null) {
                        fb2Var.S.addView(pubVar4, x2f.o(-1, i5));
                    }
                    pubVar5 = fb2Var.a0;
                    if (pubVar5 != null) {
                        fb2Var.S.addView(pubVar5, x2f.o(-1, i5));
                    }
                    if (fb2Var.a0 != null && fb2Var.getMessagesController().n4.L2.f() && bf2.V(fb2Var.x0)) {
                        fb2Var.a0.setVisibility(0);
                    }
                    pubVar6 = fb2Var.Z;
                    if (pubVar6 != null) {
                        pub pubVar25 = fb2Var.a0;
                        pubVar6.setNeedDivider(pubVar25 != null && pubVar25.getVisibility() == 0);
                    }
                }
            }
            i4 = 0;
            pubVar15.setVisibility(i4);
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            pub pubVar162 = new pub(context2);
            fb2Var.W = pubVar162;
            xyb.Q(pubVar162, vxb.K0(false), null, xyb.M(i8));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            pub pubVar172 = new pub(context2);
            fb2Var.P = pubVar172;
            xyb.Q(pubVar172, vxb.K0(false), null, xyb.M(i8));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            if (bf2.y(28, fb2Var.x0)) {
            }
            pub pubVar192 = new pub(context2);
            fb2Var.X = pubVar192;
            final byte b182 = 0;
            xyb.Q(pubVar192, vxb.K0(false), null, xyb.M(i8));
            fb2Var.X.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b182;
                    byte b52 = 4;
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            pub pubVar202 = new pub(context2);
            fb2Var.U = pubVar202;
            xyb.Q(pubVar202, vxb.K0(false), null, xyb.M(i8));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            if (!bf2.V(fb2Var.x0)) {
            }
            pub pubVar222 = new pub(context2);
            fb2Var.a0 = pubVar222;
            pubVar222.o(R.drawable.menu_feature_premium, c0(fi6.L0(2131752440)), false);
            xyb.Q(fb2Var.a0, vxb.K0(false), null, xyb.M(i8));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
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
            pub pubVar232 = new pub(context2);
            fb2Var.Z = pubVar232;
            pubVar232.o(R.drawable.msg_log, fi6.L0(2131751038), false);
            xyb.Q(fb2Var.Z, vxb.K0(false), null, xyb.M(i8));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            if (bf2.R(fb2Var.x0)) {
            }
            fb2Var.S.addView(fb2Var.P, x2f.o(-1, -2));
            pubVar = fb2Var.f0;
            if (pubVar != null) {
            }
            if (!fb2Var.J0) {
                fb2Var.S.addView(fb2Var.Y, x2f.o(-1, -2));
            }
            if (!fb2Var.J0) {
            }
            fb2Var.S.addView(fb2Var.X, x2f.o(-1, -2));
            fb2Var.S.addView(fb2Var.U, x2f.o(-1, -2));
            pubVar2 = fb2Var.V;
            if (pubVar2 != null) {
                fb2Var.S.addView(pubVar2, x2f.o(-1, -2));
            }
            if (fb2Var.J0) {
            }
            if (fb2Var.J0) {
            }
            i5 = -2;
            fb2Var.S.addView(fb2Var.Y, x2f.o(-1, -2));
            pubVar3 = fb2Var.b0;
            if (pubVar3 != null) {
            }
            pubVar4 = fb2Var.Z;
            if (pubVar4 != null) {
            }
            pubVar5 = fb2Var.a0;
            if (pubVar5 != null) {
            }
            if (fb2Var.a0 != null) {
                fb2Var.a0.setVisibility(0);
            }
            pubVar6 = fb2Var.Z;
            if (pubVar6 != null) {
            }
        }
        if (fb2Var.D0 != null) {
            pub pubVar26 = new pub(context2);
            fb2Var.l0 = pubVar26;
            tv9 K02 = vxb.K0(false);
            int i9 = vxb.c6;
            xyb.Q(pubVar26, K02, null, xyb.M(i9));
            fb2Var.l0.setPrioritizeTitleOverValue(true);
            fb2Var.S.addView(fb2Var.l0, x2f.o(-1, -2));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            fb2Var.x0();
            pub pubVar27 = new pub(context2);
            fb2Var.o0 = pubVar27;
            xyb.Q(pubVar27, vxb.K0(false), null, xyb.M(i9));
            fb2Var.o0.s(c0(fi6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            fb2Var.S.addView(fb2Var.o0, x2f.o(-1, -2));
            fb2Var.o0.setOnClickListener(new View.OnClickListener(fb2Var) { // from class: sa2
                public final /* synthetic */ fb2 b;

                {
                    this.b = fb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b13;
                    byte b52 = 4;
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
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
                pub pubVar28 = fb2Var.o0;
                if (userFull.starref_program == null) {
                    format = fi6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                pubVar28.w(format, z2);
            }
            if (!fb2Var.getMessagesController().n4.K2.f()) {
                fb2Var.o0.setVisibility(8);
            }
            pub pubVar29 = new pub(context2);
            fb2Var.p0 = pubVar29;
            xyb.Q(pubVar29, vxb.K0(false), null, xyb.M(i9));
            fb2Var.p0.o(R.drawable.msg_log, fi6.L0(2131753079), true);
            fb2Var.S.addView(fb2Var.p0, x2f.o(-1, -2));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            pub pubVar30 = new pub(context2);
            fb2Var.q0 = pubVar30;
            xyb.Q(pubVar30, vxb.K0(false), null, xyb.M(i9));
            fb2Var.q0.o(R.drawable.msg_media, fi6.L0(2131753080), true);
            fb2Var.S.addView(fb2Var.q0, x2f.o(-1, -2));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            pub pubVar31 = new pub(context2);
            fb2Var.r0 = pubVar31;
            xyb.Q(pubVar31, vxb.K0(false), null, xyb.M(i9));
            fb2Var.r0.o(R.drawable.msg_bot, fi6.L0(2131753088), true);
            fb2Var.S.addView(fb2Var.r0, x2f.o(-1, -2));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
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
            u1Var.addView(new wla(context2), x2f.o(-1, -2));
        } else if (fb2Var.D0 != null) {
            fb2Var.s0 = new fvb(12, fb2Var.resourceProvider, context2);
            String L0 = fi6.L0(2131753030);
            SpannableString valueOf = SpannableString.valueOf(L0);
            int indexOf = L0.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new eb2((byte) 0), indexOf, indexOf + 10, 33);
            }
            fb2Var.s0.setText(valueOf);
            u1Var.addView(fb2Var.s0, x2f.o(-1, -2));
            pub pubVar32 = new pub(context2);
            fb2Var.u0 = pubVar32;
            tv9 K03 = vxb.K0(true);
            tyb M = xyb.M(i);
            int i10 = vxb.c6;
            xyb.Q(pubVar32, K03, M, xyb.M(i10));
            fb2Var.u0.o(R.drawable.menu_factcheck, fi6.L0(2131752904), false);
            pub pubVar33 = fb2Var.u0;
            int i11 = vxb.k6;
            pubVar33.g(i11, i11);
            u1Var.addView(fb2Var.u0, x2f.o(-1, -2));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j7 = a37.j(9, "chatMode");
                            j7.putLong("chat_id", fb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j7));
                            break;
                    }
                }
            });
            fvb fvbVar2 = new fvb(12, fb2Var.resourceProvider, context2);
            fb2Var.t0 = fvbVar2;
            fvbVar2.setFixedSize(12);
            u1Var.addView(fb2Var.t0, x2f.o(-1, -2));
            pub pubVar34 = fb2Var.u0;
            TLRPC.UserFull userFull2 = fb2Var.E0;
            pubVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            fvb fvbVar3 = fb2Var.t0;
            TLRPC.UserFull userFull3 = fb2Var.E0;
            fvbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = fb2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                fb2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(fb2Var.T, x2f.o(-1, -2));
                tl5 tl5Var = new tl5(context2);
                tl5Var.setText(fi6.L0(2131753099));
                fb2Var.T.addView(tl5Var, x2f.o(-1, -2));
                pub pubVar35 = new pub(context2);
                fb2Var.m0 = pubVar35;
                xyb.Q(pubVar35, vxb.K0(false), null, xyb.M(i10));
                fb2Var.m0.setPrioritizeTitleOverValue(true);
                fb2Var.T.addView(fb2Var.m0, x2f.o(-1, -2));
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
                            fb2Var.m0.s(fi6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i3 = i10;
                    charSequence = "";
                    fb2Var.m0.s(fi6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new oh6(bm.M(30.0f), fb2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    fb2Var.m0.s(fi6.L0(2131753097), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i3 = i10;
                    charSequence = "";
                }
                fb2Var.m0.setVisibility(g.b(j6) ? 0 : 8);
                pub pubVar36 = new pub(context2);
                fb2Var.n0 = pubVar36;
                xyb.Q(pubVar36, vxb.K0(false), null, xyb.M(i3));
                final byte b30 = 1;
                fb2Var.n0.setPrioritizeTitleOverValue(true);
                fb2Var.T.addView(fb2Var.n0, x2f.o(-1, -2));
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
                    pub pubVar37 = fb2Var.n0;
                    String L02 = fi6.L0(2131753098);
                    if (g.c(j6).amount <= 0) {
                        c1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        c1 = g9b.c1(false, TextUtils.concat("XTR", g9b.J0(g.c(j6), 0.85f, ' ')), 0.85f, null);
                    }
                    pubVar37.s(L02, c1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new oh6(bm.M(30.0f), fb2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    fb2Var.n0.s(fi6.L0(2131753098), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                fb2Var.n0.setVisibility(g.a(j6) ? 0 : 8);
                fvb fvbVar4 = new fvb(12, fb2Var.getResourceProvider(), context2);
                fvbVar4.setFixedSize(12);
                fvbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(fvbVar4, x2f.o(-1, 12));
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
                tv9 K04 = vxb.K0(false);
                int i13 = vxb.c6;
                xyb.Q(kq2Var2, K04, null, xyb.M(i13));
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
                                ij7 messagesController = fb2Var3.getMessagesController();
                                long j8 = j7;
                                if (!bf2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    fb2Var3.showDialog(new ir2(fb2Var3, j8, null, null));
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new iq2(a37.k(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new bq2(a37.k(j7, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(fb2Var.h0, x2f.o(-1, -2));
                pub pubVar38 = new pub(context2);
                fb2Var.j0 = pubVar38;
                pubVar38.o(R.drawable.outline_community_remove_24, fi6.L0(z9 ? 2131751843 : fb2Var.J0 ? 2131751842 : 2131751841), false);
                pub pubVar39 = fb2Var.j0;
                int i14 = vxb.j7;
                pubVar39.g(i14, i14);
                xyb.Q(fb2Var.j0, vxb.K0(false), null, xyb.M(i13));
                fb2Var2 = fb2Var;
                fb2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: va2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        String M0 = fi6.M0(2131751874, null);
                        fb2 fb2Var3 = fb2.this;
                        dk.s0(fb2Var3, M0, fi6.M0(z9 ? 2131751876 : fb2Var3.J0 ? 2131751875 : 2131751873, null), fi6.M0(2131745963, null), true, new e40(fb2Var3, j3, j7, (byte) 2));
                    }
                });
                u1Var.addView(fb2Var2.j0, x2f.o(-1, -2));
                fvb fvbVar5 = new fvb(12, fb2Var2.getResourceProvider(), context2);
                fb2Var2.k0 = fvbVar5;
                fvbVar5.setFixedSize(14);
                fb2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(fb2Var2.k0, x2f.o(-1, 14));
            } else {
                fb2Var2 = fb2Var;
                pub pubVar40 = new pub(context2);
                fb2Var2.g0 = pubVar40;
                pubVar40.g(vxb.p6, vxb.o6);
                xyb.V(fb2Var2.g0.getTextView(), vxb.Rl);
                xyb.Q(fb2Var2.g0, vxb.K0(false), null, xyb.M(vxb.c6));
                fb2Var2.g0.o(R.drawable.msg_groups, fi6.L0(z9 ? 2131751940 : fb2Var2.J0 ? 2131751938 : 2131751935), false);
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
                                ij7 messagesController = fb2Var3.getMessagesController();
                                long j8 = j3;
                                if (!bf2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    fb2Var3.showDialog(new ir2(fb2Var3, j8, null, null));
                                    break;
                                } else {
                                    fb2Var3.presentFragment(new iq2(a37.k(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new bq2(a37.k(j3, "dialog_id")));
                                break;
                        }
                    }
                });
                fvb fvbVar6 = new fvb(12, fb2Var2.resourceProvider, context2);
                fb2Var2.i0 = fvbVar6;
                fvbVar6.setText(fi6.L0(z9 ? 2131751939 : fb2Var2.J0 ? 2131751937 : 2131751934));
                u1Var.addView(fb2Var2.g0, x2f.o(-1, -2));
                u1Var.addView(fb2Var2.i0, x2f.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = fb2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            fb2Var2.d0 = frameLayout3;
            u1Var.addView(frameLayout3, x2f.o(-1, -2));
            nwb nwbVar = new nwb(context2);
            fb2Var2.e0 = nwbVar;
            xyb.X(nwbVar.getTextView(), vxb.j7, null);
            xyb.Q(fb2Var2.e0, vxb.K0(false), null, xyb.M(vxb.c6));
            if (fb2Var2.D0 != null) {
                fb2Var2.e0.b(fi6.L0(2131751525), false);
            } else {
                boolean z10 = fb2Var2.J0;
                nwb nwbVar2 = fb2Var2.e0;
                if (z10) {
                    nwbVar2.b(fi6.L0(2131752390), false);
                } else {
                    nwbVar2.b(fi6.L0(2131751531), false);
                }
            }
            fb2Var2.d0.addView(fb2Var2.e0, x2f.c(-2.0f, -1));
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
                    qt5 qt5Var = null;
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
                                                qt5Var = qt5.j(fb2Var3.y0.chat_photo.video_sizes.get(0), fb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, qt5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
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
                            fb2Var3.presentFragment(pbb.f0(fb2Var3.x0, false));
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
                                lj6 lj6Var = new lj6(4);
                                lj6Var.m0 = -fb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = fb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lj6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lj6Var.M0 = new ya2(fb2Var3, (byte) 6);
                                fb2Var3.presentFragment(lj6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = fb2Var3.w0;
                            pub pubVar72 = fb2Var3.I;
                            boolean z72 = pubVar72 != null && pubVar72.getVisibility() == 0;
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
                            zr8 zr8Var = new zr8(fb2Var3.w0);
                            zr8Var.s = new ya2(fb2Var3, b52);
                            fb2Var3.presentFragment(zr8Var);
                            break;
                        case 19:
                            fb2Var3.g0();
                            break;
                        case 20:
                            li5 li5Var = new li5(-fb2Var3.x0.id);
                            li5Var.c = fb2Var3.M0;
                            li5Var.m0 = fb2Var3;
                            fb2Var3.presentFragment(li5Var);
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
                            tq6 tq6Var = new tq6(fb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = fb2Var3.y0;
                            tq6Var.n0(chatFull7, chatFull7.exported_invite);
                            fb2Var3.presentFragment(tq6Var);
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
                            Bundle j72 = a37.j(9, "chatMode");
                            j72.putLong("chat_id", fb2Var3.w0);
                            j72.putLong("welcome_messages_chat_id", fb2Var3.w0);
                            fb2Var3.presentFragment(new gw1(j72));
                            break;
                    }
                }
            });
            u1Var.addView(new wla(context2), x2f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        fb2Var2.c = undoView;
        rz0Var.addView(undoView, x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        jx3 jx3Var5 = fb2Var2.w;
        TLRPC.User user4 = fb2Var2.D0;
        jx3Var5.setText(oy3.l(user4 != null ? by2.p(user4) : fb2Var2.x0.title, fb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        jx3 jx3Var6 = fb2Var2.w;
        jx3Var6.setSelection(jx3Var6.p());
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
        jx3 jx3Var;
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
            jx3 jx3Var2 = this.w;
            if ((jx3Var2 != null && !this.D0.first_name.equals(jx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fi6.M0(2131743284, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131752958, null);
                    alertDialog$Builder.j(fi6.M0(2131754201, null), new ya2(this, b2));
                    alertDialog$Builder.g(fi6.M0(2131747222, null), new ya2(this, b));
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
        if ((chatFull != null && bf2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((jx3Var = this.w) != null && !this.x0.title.equals(jx3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fi6.M0(2131743284, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.J0) {
                    deVar2.U = fi6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = fi6.M0(2131749122, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(fi6.M0(2131754201, "ApplyTheme"), new ya2(this, (byte) 2));
                alertDialog$Builder2.g(fi6.M0(2131747222, "PassportDiscard"), new ya2(this, (byte) 3));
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
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        pub pubVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = ov7.V;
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
                        pubVar = this.R;
                        if (pubVar != null) {
                            pubVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    pubVar = this.R;
                    if (pubVar != null) {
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
        if (i == ov7.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                pub pubVar2 = this.R;
                if (pubVar2 != null) {
                    pubVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = ij7.w5;
            if ((intValue & 2) != 0) {
                q0();
            }
            if ((intValue & 1) != 0) {
                x0();
                return;
            }
            return;
        }
        if (i == ov7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            dr5 dr5Var = this.parentLayout;
            if (dr5Var == null || dr5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == ov7.c5) {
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
        if (i != ov7.F3) {
            if (i == ov7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    s0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == ov7.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == ov7.A1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    dr5 dr5Var2 = this.parentLayout;
                    if (dr5Var2 == null || dr5Var2.getLastFragment() != this) {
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
                this.n0.w(g9b.c1(false, TextUtils.concat("XTR", g9b.I0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                pub pubVar3 = this.l0;
                if (pubVar3 != null) {
                    pubVar3.setNeedDivider(g.a(j) || g.b(j));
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
                pub pubVar4 = this.l0;
                if (pubVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    pubVar4.setNeedDivider(z2);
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

    @Override // fu5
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
            xa7 xa7Var = (xa7) o40.h(1, arrayList);
            str = !TextUtils.isEmpty(xa7Var.z) ? xa7Var.z.toString() : !TextUtils.isEmpty(xa7Var.v) ? xa7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = fi6.M0(2131742349, null);
        }
        this.f0.u(fi6.M0(2131742355, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void g0() {
        ij1 ij1Var = new ij1(-this.x0.id);
        ij1Var.m0 = this;
        presentFragment(ij1Var);
        ij7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", ij7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override // fu5
    public final vl8 getCloseIntoObject() {
        return null;
    }

    @Override // fu5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g7a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cb2 cb2Var = this.c0;
        int i = vxb.c6;
        arrayList.add(new zyb(cb2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.c0, 4, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.o6));
        arrayList.add(new zyb(this.c0, 0, new Class[]{pub.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.p6));
        arrayList.add(new zyb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        pub pubVar = this.V;
        if (pubVar != null) {
            arrayList.add(new zyb(pubVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        arrayList.add(new zyb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e6));
        arrayList.add(new zyb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f6));
        LinearLayout linearLayout = this.E;
        int i2 = vxb.X5;
        arrayList.add(new zyb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.e0, 4, new Class[]{nwb.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        pub pubVar2 = this.L;
        if (pubVar2 != null) {
            arrayList.add(new zyb(pubVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        pub pubVar3 = this.b0;
        if (pubVar3 != null) {
            arrayList.add(new zyb(pubVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        return arrayList;
    }

    public final void h0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, ii1 ii1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        za6 za6Var = new za6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        za6Var.m1(ii1Var);
        za6Var.l1(tL_premium_boostsStatus, true);
        za6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            za6Var.H2 = new kz1(this, M0, (byte) 23);
        }
        showDialog(za6Var);
    }

    public final void i0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            m41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? bm.V2(fi6.G(getMessagesController().n4.x1.f(), "ChannelTopicsForbidden", new Object[0])) : bm.V2(fi6.M0(2131752240, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        f64 f64Var = new f64(null);
        f64Var.a = j;
        f64Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        zp0 zp0Var = new zp0(this, view, (byte) 1);
        f64Var.c = z;
        f64Var.d = z2;
        f64Var.e = z3;
        f64Var.h = zp0Var;
        presentFragment(f64Var);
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
        Bundle j = go4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        nm3 nm3Var = new nm3(j);
        nm3Var.setCurrentAccount(i);
        nm3Var.E2 = new ag(nm3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(nm3Var);
    }

    public final void k0(long j, long j2) {
        ij7.s1(this.currentAccount).Z2(j, j2, true, false, new la2(this, (byte) 1));
    }

    public final /* synthetic */ void l0() {
        this.P0 = true;
        ov7 f = ov7.f(this.currentAccount);
        int i = ij7.w5;
        f.k(2, 2);
    }

    public final /* synthetic */ void m0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ij7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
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
        jx3 jx3Var = this.w;
        if (jx3Var == null || !jx3Var.e) {
            return d0(z);
        }
        if (!z) {
            return false;
        }
        jx3Var.m(true);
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
                TLRPC.User j0 = wl7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList N0 = wl7.a0(this.currentAccount).N0(hashSet);
                        if (!N0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) N0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            ad0 ad0Var = this.r;
            if (chat == null) {
            }
            gu5 gu5Var = this.s;
            gu5Var.a = this;
            gu5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, ov7.A1);
            getNotificationCenter().b(this, ov7.d1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = wl7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull G0 = wl7.a0(this.currentAccount).G0(this.w0, bf2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = G0;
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
                getNotificationCenter().b(this, ov7.V);
                getNotificationCenter().b(this, ov7.w5);
                getNotificationCenter().b(this, ov7.c5);
                getNotificationCenter().b(this, ov7.P3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, ov7.V);
            getNotificationCenter().b(this, ov7.w5);
            getNotificationCenter().b(this, ov7.c5);
            getNotificationCenter().b(this, ov7.P3);
        } else {
            ad0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, ov7.G0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, ov7.F3);
            }
        }
        gu5 gu5Var2 = this.s;
        gu5Var2.a = this;
        gu5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ov7.A1);
        getNotificationCenter().b(this, ov7.d1);
        if (this.y0 != null) {
            n0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gu5 gu5Var = this.s;
        if (gu5Var != null) {
            gu5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ov7.V);
            getNotificationCenter().n(this, ov7.w5);
            getNotificationCenter().n(this, ov7.c5);
            getNotificationCenter().n(this, ov7.P3);
        } else {
            getNotificationCenter().n(this, ov7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ov7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ov7.A1);
        getNotificationCenter().n(this, ov7.d1);
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.q();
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
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.u();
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
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.v();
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
                xyb.l(editTextBoldCursor, 30, vxb.A6, null);
            }
            vc0 vc0Var = this.e;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0() {
        jx3 jx3Var;
        String str;
        String str2;
        if (this.O0 || (jx3Var = this.w) == null) {
            return;
        }
        if (jx3Var.a.length() == 0) {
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
            ij7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new uc5(messagesController, chatFull3, obj, b), 64);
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
                        dr5 parentLayout = getParentLayout();
                        HashSet hashSet = s9c.s1;
                        ((ActionBarLayout) parentLayout).b(i, s9c.G0(getMessagesController(), getMessagesStorage(), bundle));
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
        qt5 m;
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
                m = qt5.m(this.currentAccount, 1, X1);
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
                m = qt5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, fi6.M0(2131752172, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, fi6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new ab9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(wkc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = qm.l(wkc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? qm.m(wkc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = my6.d0(wkc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(wkc.t0, qm.f(), tL_availableReaction2.activate_animation);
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
        gu5 gu5Var = this.s;
        if (gu5Var != null) {
            gu5Var.f = bundle.getString("path");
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
            pub pubVar = this.o0;
            if (pubVar != null) {
                pubVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? fi6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            pub pubVar2 = this.u0;
            if (pubVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                pubVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            fvb fvbVar = this.t0;
            if (fvbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                fvbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        gu5 gu5Var = this.s;
        if (gu5Var != null && (str = gu5Var.f) != null) {
            bundle.putString("path", str);
        }
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            String obj = jx3Var.getText().toString();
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
        pub pubVar;
        pub pubVar2;
        oc8 oc8Var;
        int u0;
        ArrayList<Integer> arrayList;
        xb8 xb8Var = this.M;
        if (xb8Var != null) {
            TLRPC.Chat chat = this.x0;
            pub pubVar3 = this.O;
            boolean z = (pubVar3 != null && pubVar3.getVisibility() == 0) || ((pubVar = this.R) != null && pubVar.getVisibility() == 0) || ((bf2.n0(this.x0) && bf2.N(this.x0)) || ((pubVar2 = this.N) != null && pubVar2.getVisibility() == 0));
            Paint paint = xb8Var.n;
            int i = xb8Var.a;
            rxb rxbVar = xb8Var.d;
            if (chat != null) {
                xb8Var.w = z;
                xb8Var.r = new mub(oy3.m(chat.title, vxb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                oc8 oc8Var2 = xb8Var.x;
                if (oc8Var2 != null) {
                    oc8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = oc8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    oc8Var = new oc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    xb8Var.x = oc8Var;
                } else {
                    if (bf2.I(chat) >= 0) {
                        oc8 c = oc8.c(i, bf2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        oc8Var = c;
                    } else {
                        oc8Var = null;
                    }
                    xb8Var.x = oc8Var;
                }
                if (oc8Var != null) {
                    oc8Var.e(xb8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    xb8Var.r.m(i4);
                    paint.setColor(vxb.p1(0.1f, i4));
                    oc8 oc8Var3 = new oc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    oc8Var3.a = bm.M(11.0f);
                    oc8Var3.d();
                    xb8Var.y = oc8Var3;
                    oc8Var3.e(xb8Var);
                    return;
                }
                int F = bf2.F(chat);
                if (F < 7) {
                    int i5 = vxb.l8[F];
                    xb8Var.s = i5;
                    u0 = vxb.u0(i5, rxbVar);
                } else {
                    yi7 yi7Var = ij7.s1(wkc.t0).H3;
                    xi7 d = yi7Var != null ? yi7Var.d(F) : null;
                    if (d != null) {
                        xb8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = vxb.l8[0];
                        xb8Var.s = i6;
                        u0 = vxb.u0(i6, rxbVar);
                    }
                }
                xb8Var.r.m(u0);
                paint.setColor(vxb.p1(0.1f, u0));
                oc8 a2 = oc8.a(i, F);
                a2.a = bm.M(11.0f);
                a2.d();
                xb8Var.y = a2;
                a2.e(xb8Var);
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
        pub pubVar;
        pub pubVar2;
        pub pubVar3;
        pub pubVar4;
        String str3;
        int i7;
        pub pubVar5;
        pub pubVar6;
        pub pubVar7;
        pub pubVar8;
        pub pubVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = bf2.t0(this.x0);
        fvb fvbVar = this.Q;
        if (fvbVar != null) {
            fvbVar.setVisibility((this.J != null || ((pubVar7 = this.K) != null && pubVar7.getVisibility() == 0) || (((pubVar8 = this.O) != null && pubVar8.getVisibility() == 0) || ((pubVar9 = this.I) != null && pubVar9.getVisibility() == 0))) ? 0 : 8);
        }
        pub pubVar10 = this.Z;
        if (pubVar10 != null) {
            pubVar10.setVisibility(bf2.T(this.x0) ? 0 : 8);
        }
        pub pubVar11 = this.K;
        if (pubVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                pubVar11.setVisibility(8);
            } else {
                pubVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(fi6.M0(2131751348, "Discussion"), fi6.M0(2131751340, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = bf2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pub pubVar12 = this.K;
                        if (isEmpty) {
                            pubVar12.u(fi6.M0(2131751348, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            pubVar12.u(fi6.M0(2131751348, "Discussion"), o40.j("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = bf2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pub pubVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = fi6.M0(2131748601, "LinkedChannel");
                            String str4 = M03.title;
                            pub pubVar14 = this.R;
                            pubVar13.u(M04, str4, false, R.drawable.msg_channel, pubVar14 != null && pubVar14.getVisibility() == 0);
                        } else {
                            String M05 = fi6.M0(2131748601, "LinkedChannel");
                            String j = o40.j("@", K2);
                            pub pubVar15 = this.R;
                            pubVar13.u(M05, j, false, R.drawable.msg_channel, pubVar15 != null && pubVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        pub pubVar16 = this.I;
        if (pubVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                pubVar16.setVisibility(8);
            } else {
                pubVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                pub pubVar17 = this.I;
                if (z4) {
                    pubVar17.q(fi6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    pubVar17.q(fi6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                    M0 = fi6.M0(i7, str3);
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
                    M0 = fi6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                pub pubVar18 = this.J;
                if (z6) {
                    String M06 = fi6.M0(2131752236, "ChannelType");
                    pub pubVar19 = this.O;
                    pubVar18.u(M06, str5, false, R.drawable.msg_channel, (pubVar19 != null && pubVar19.getVisibility() == 0) || ((pubVar3 = this.K) != null && pubVar3.getVisibility() == 0) || ((pubVar4 = this.R) != null && pubVar4.getVisibility() == 0));
                } else {
                    String M07 = fi6.M0(2131749113, "GroupType");
                    pub pubVar20 = this.O;
                    pubVar18.u(M07, str5, false, R.drawable.msg_groups, (pubVar20 != null && pubVar20.getVisibility() == 0) || ((pubVar = this.K) != null && pubVar.getVisibility() == 0) || ((pubVar2 = this.R) != null && pubVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? fi6.M0(2131743487, "TypeLocationGroupEdit") : String.format(o40.l(new StringBuilder("https://"), getMessagesController().P2, "/%s"), bf2.K(this.x0, false));
                pub pubVar21 = this.J;
                String M09 = fi6.M0(2131743488, "TypeLocationGroup");
                pub pubVar22 = this.O;
                pubVar21.u(M09, M08, false, R.drawable.msg_channel, (pubVar22 != null && pubVar22.getVisibility() == 0) || ((pubVar5 = this.K) != null && pubVar5.getVisibility() == 0) || ((pubVar6 = this.R) != null && pubVar6.getVisibility() == 0));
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
            this.O.u(fi6.M0(2131752188, "ChatHistoryShort"), fi6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                pub pubVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pubVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                    this.T0.addListener(new nx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(f73.h);
                    this.T0.start();
                } else {
                    pubVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                pub pubVar24 = this.V;
                if (pubVar24 != null) {
                    if (pubVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, x2f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || bf2.Y(this.x0)) {
                    boolean T = bf2.T(this.x0);
                    pub pubVar25 = this.U;
                    if (T) {
                        CharSequence M010 = fi6.M0(2131752343, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        pubVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = fi6.M0(2131752343, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        pubVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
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
                        pub pubVar26 = this.Y;
                        String M012 = fi6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        pubVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        pub pubVar27 = this.Y;
                        CharSequence M013 = fi6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        pub pubVar28 = this.Z;
                        pubVar27.u(M013, format, false, R.drawable.msg_user_remove, (pubVar28 == null || pubVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    pub pubVar29 = this.V;
                    if (pubVar29 != null) {
                        CharSequence M014 = fi6.M0(2131748353, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        pub pubVar30 = this.Z;
                        pubVar29.u(M014, format2, false, R.drawable.msg_requests, (pubVar30 == null || pubVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    pub pubVar31 = this.U;
                    String M015 = fi6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    pubVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    pub pubVar32 = this.Y;
                    CharSequence M016 = fi6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    pub pubVar33 = this.Z;
                    pubVar32.u(M016, format3, false, R.drawable.msg_user_remove, (pubVar33 == null || pubVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                pub pubVar34 = this.X;
                String M017 = fi6.M0(2131752486, "ChannelAdministrators");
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
                pubVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || bf2.Y(this.x0)) {
                    pub pubVar35 = this.U;
                    String M018 = fi6.M0(2131752343, "ChannelMembers");
                    pub pubVar36 = this.Z;
                    pubVar35.o(R.drawable.msg_groups, M018, pubVar36 != null && pubVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    pub pubVar37 = this.Y;
                    if (z10) {
                        String M019 = fi6.M0(2131752421, null);
                        pub pubVar38 = this.Z;
                        pubVar37.o(R.drawable.msg_chats_remove, M019, pubVar38 != null && pubVar38.getVisibility() == 0);
                    } else {
                        pubVar37.o(R.drawable.msg_permissions, fi6.M0(2131752297, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, fi6.M0(2131752249, "ChannelSubscribers"), true);
                    pub pubVar39 = this.Y;
                    String M020 = fi6.M0(2131752421, null);
                    pub pubVar40 = this.Z;
                    pubVar39.o(R.drawable.msg_chats_remove, M020, pubVar40 != null && pubVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, fi6.M0(2131752486, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(bf2.w(1, this.x0) ? i : 8);
            y0(z3);
            if (this.y0 == null || !bf2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i16 = this.y0.invitesCount;
                pub pubVar41 = this.W;
                if (i16 > 0) {
                    pubVar41.u(fi6.M0(2131748861, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    pubVar41.u(fi6.M0(2131748861, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            z0(null);
        }
    }

    public final void w0(boolean z) {
        nm3 nm3Var;
        fl3 fl3Var;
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
                            ov7.e().j(gw1Var.ia);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new s9c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof s9c)) {
                    s9c s9cVar = (s9c) fragmentStack.get(i);
                    if (s9cVar.f() != null && s9cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(s9cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof nm3) && (nm3Var = (nm3) fragmentStack.get(i)) != null && (fl3Var = nm3Var.H3) != null && fl3Var.c()) {
                    nm3Var.H3.a();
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
            this.l0.u(fi6.M0(2131752980, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(fi6.M0(2131752979, null), fi6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // fu5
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
            String M0 = fi6.M0(2131746021, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(fi6.M0(2131746029, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? fi6.M0(2131746021, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? fi6.M0(2131746021, null) : fi6.a0(null, null, 2131746026, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = fi6.M0(2131746028, null);
        }
        str = str2;
        this.P.u(fi6.M0(2131746029, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void z0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(fi6.M0(2131746738, null), fi6.M0(2131746728, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(fi6.M0(2131746738, null), g9b.c1(false, fi6.a0(null, null, 2131746712, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // fu5
    public final void U() {
    }
}
