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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class cb2 extends e implements kt5, nu7 {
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
    public mka H;
    public boolean H0;
    public btb I;
    public boolean I0;
    public btb J;
    public boolean J0;
    public btb K;
    public boolean K0;
    public btb L;
    public TLRPC.ChatReactions L0;
    public va8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public btb N;
    public boolean N0;
    public btb O;
    public boolean O0;
    public btb P;
    public boolean P0;
    public rtb Q;
    public final ArrayList Q0;
    public btb R;
    public final ya2 R0;
    public LinearLayout S;
    public z99 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public btb U;
    public btb V;
    public btb W;
    public btb X;
    public btb Y;
    public btb Z;
    public tta a;
    public btb a0;
    public ce b;
    public btb b0;
    public UndoView c;
    public za2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public uc0 e;
    public avb e0;
    public k91 f;
    public btb f0;
    public btb g0;
    public AnimatorSet h;
    public yp2 h0;
    public rtb i0;
    public btb j0;
    public rtb k0;
    public btb l0;
    public btb m0;
    public RadialProgressView n;
    public btb n0;
    public btb o0;
    public btb p0;
    public btb q0;
    public final zc0 r;
    public btb r0;
    public final lt5 s;
    public rtb s0;
    public rtb t0;
    public btb u0;
    public TLRPC.FileLocation v0;
    public vw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public c6a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public cb2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ya2(this);
        this.r = new zc0((ewb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new lt5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new lt5((M0 == null || !ve2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder c0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wi4 wi4Var = new wi4(10);
        wi4Var.a.setTypeface(am.q1("fonts/num.otf"));
        wi4Var.f = jwb.x0(null, jwb.Ak, false);
        wi4Var.n = false;
        spannableStringBuilder.setSpan(wi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // kt5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // kt5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // kt5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        am.f3(new kj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x09f5  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        final cb2 cb2Var;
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
        final cb2 cb2Var2;
        long j2;
        final long j3;
        boolean z2;
        String format;
        int i4;
        btb btbVar;
        btb btbVar2;
        int i5;
        btb btbVar3;
        btb btbVar4;
        btb btbVar5;
        btb btbVar6;
        TLRPC.ChatFull chatFull;
        boolean z3;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 25));
        rz0 rz0Var = new rz0(this, context, (byte) 2);
        rz0Var.setOnTouchListener(new y52((byte) 1));
        this.fragmentView = rz0Var;
        byte b2 = 9;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        c6a c6aVar = new c6a(context, this.x, this.resourceProvider, false);
        this.y = c6aVar;
        c6aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        rz0Var.addView(this.y, b1f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(jh6.L0(2131752381));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i6 = jwb.d6;
        hxb.h(i6, null, linearLayout2);
        u1Var.addView(this.d, b1f.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, b1f.o(-1, -2));
        uc0 uc0Var = new uc0((byte) 3, context, this);
        this.e = uc0Var;
        uc0Var.setRoundRadius(this.F0 ? am.M(16.0f) : am.M(32.0f));
        byte b3 = 4;
        if (this.D0 != null || ve2.d(this.x0)) {
            View view = this.e;
            boolean z4 = jh6.a0;
            frameLayout2.addView(view, b1f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(this, context, paint, b3);
            this.f = k91Var;
            boolean z5 = jh6.a0;
            frameLayout2.addView(k91Var, b1f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(am.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            View view2 = this.n;
            boolean z6 = jh6.a0;
            frameLayout2.addView(view2, b1f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            t0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b4 = b;
                    byte b5 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j4 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j4 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j4));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i7 = chatPhoto2.dc_id;
                                        if (i7 != 0) {
                                            chatPhoto2.photo_big.dc_id = i7;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i8 = userProfilePhoto2.dc_id;
                                        if (i8 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i8;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view3.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view3.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view3.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = cb2Var3.w0;
                            btb btbVar7 = cb2Var3.I;
                            boolean z7 = btbVar7 != null && btbVar7.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j5;
                            rb2Var.o0 = z7;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M02;
                            kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b5);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
        } else {
            View view3 = this.e;
            boolean z7 = jh6.a0;
            frameLayout2.addView(view3, b1f.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        vw3 vw3Var2 = new vw3(context, rz0Var, this);
        this.w = vw3Var2;
        long j4 = this.C0;
        if (j4 != 0) {
            vw3Var2.setHint(jh6.L0(2131752999));
        } else if (this.J0) {
            vw3Var2.setHint(jh6.M0(2131751083, "EnterChannelName"));
        } else {
            vw3Var2.setHint(jh6.M0(2131749152, "GroupName"));
        }
        vw3 vw3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        vw3Var3.setEnabled(chat != null || ve2.d(chat));
        vw3 vw3Var4 = this.w;
        vw3Var4.setFocusable(vw3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, b2));
        this.w.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        View view4 = this.w;
        boolean z8 = jh6.a0;
        frameLayout2.addView(view4, b1f.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, b1f.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || ve2.d(this.x0)) {
            za2 za2Var = new za2(context);
            this.c0 = za2Var;
            hxb.Q(za2Var, jwb.M0(false), null, hxb.M(jwb.i6));
            this.c0.g(jwb.v6, jwb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b4;
                    byte b5 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i7 = chatPhoto2.dc_id;
                                        if (i7 != 0) {
                                            chatPhoto2.photo_big.dc_id = i7;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i8 = userProfilePhoto2.dc_id;
                                        if (i8 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i8;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j5 = cb2Var3.w0;
                            btb btbVar7 = cb2Var3.I;
                            boolean z72 = btbVar7 != null && btbVar7.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j5;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M02;
                            kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b5);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, b1f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        hxb.E(this.F, jwb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i7 = jwb.G6;
        hxb.X(editTextBoldCursor2, i7, null);
        this.F.setPadding(0, 0, 0, am.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(jh6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || ve2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ru7.d4)});
        this.F.setHint(jh6.M0(2131751419, "DescriptionOptionalPlaceholder"));
        hxb.u(this.F, i7);
        this.F.setCursorSize(am.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, b1f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, b1f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new t6(this, (byte) 7));
        this.F.addTextChangedListener(new ab2());
        mka mkaVar = new mka(context);
        this.H = mkaVar;
        u1Var.addView(mkaVar, b1f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, b1f.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            final byte b5 = 15;
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                btb btbVar7 = new btb(context);
                this.I = btbVar7;
                z3 = true;
                hxb.Q(btbVar7, jwb.M0(true), hxb.M(i6), hxb.M(jwb.i6));
                this.G.addView(this.I, b1f.o(-1, -2));
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b5;
                        byte b52 = 4;
                        vs5 vs5Var = null;
                        cb2 cb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                zh2 zh2Var = new zh2(bundle);
                                zh2Var.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var);
                                break;
                            case 1:
                                ya2 ya2Var = cb2Var3.R0;
                                long j42 = cb2Var3.C0;
                                if (!cb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                zh2 zh2Var2 = new zh2(bundle2);
                                zh2Var2.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var2);
                                break;
                            case 3:
                                cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                break;
                            case 4:
                                cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                break;
                            case 5:
                                cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                break;
                            case 6:
                                cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cb2Var3.C0);
                                cb2Var3.presentFragment(new eg1(bundle3));
                                break;
                            case 8:
                                cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                break;
                            case 12:
                                cb2Var3.o0();
                                break;
                            case 13:
                                cb2Var3.j0();
                                break;
                            case 14:
                                cb2 cb2Var4 = this.b;
                                ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (am.K1(cb2Var3)) {
                                    pi6 pi6Var = new pi6(4);
                                    pi6Var.m0 = -cb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                    cb2Var3.presentFragment(pi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = cb2Var3.w0;
                                btb btbVar72 = cb2Var3.I;
                                boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.N = new ArrayList();
                                rb2Var.O = new ArrayList();
                                rb2Var.Q = new ArrayList();
                                rb2Var.d0 = true;
                                rb2Var.g0 = new ArrayList();
                                rb2Var.p0 = new HashMap();
                                rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                rb2Var.t0 = false;
                                rb2Var.a0 = j5;
                                rb2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                rb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        rb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        rb2Var.e0(false);
                                    }
                                }
                                cb2Var3.presentFragment(rb2Var);
                                break;
                            case 17:
                                long j6 = cb2Var3.w0;
                                kc2 kc2Var = new kc2(null);
                                kc2Var.w = new ArrayList();
                                kc2Var.P = false;
                                kc2Var.Q = false;
                                kc2Var.F = j6;
                                TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                kc2Var.f = M02;
                                kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                                kc2Var.h = cb2Var3.y0;
                                cb2Var3.presentFragment(kc2Var);
                                break;
                            case 18:
                                zq8 zq8Var = new zq8(cb2Var3.w0);
                                zq8Var.s = new va2(cb2Var3, b52);
                                cb2Var3.presentFragment(zq8Var);
                                break;
                            case 19:
                                cb2Var3.g0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                qh5Var.c = cb2Var3.M0;
                                qh5Var.m0 = cb2Var3;
                                cb2Var3.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                zh2 zh2Var3 = new zh2(bundle4);
                                zh2Var3.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var3);
                                break;
                            case 22:
                                zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                cb2Var3.presentFragment(zp6Var);
                                break;
                            case 23:
                                if (!ve2.V(cb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cb2Var3.w0);
                                    cf2 cf2Var = new cf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                    cf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (cf2Var.a == null) {
                                            cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                        }
                                        cf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            cf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            cf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            cf2Var.w = (byte) 1;
                                        }
                                    }
                                    cb2Var3.presentFragment(cf2Var);
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = xz6.j(9, "chatMode");
                                j7.putLong("chat_id", cb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                cb2Var3.presentFragment(new hw1(j7));
                                break;
                        }
                    }
                });
            } else {
                z3 = true;
            }
            final byte b6 = 16;
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                btb btbVar8 = new btb(context);
                this.J = btbVar8;
                hxb.Q(btbVar8, jwb.M0(z3), hxb.M(i6), hxb.M(jwb.i6));
                this.G.addView(this.J, b1f.o(-1, -2));
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b6;
                        byte b52 = 4;
                        vs5 vs5Var = null;
                        cb2 cb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                zh2 zh2Var = new zh2(bundle);
                                zh2Var.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var);
                                break;
                            case 1:
                                ya2 ya2Var = cb2Var3.R0;
                                long j42 = cb2Var3.C0;
                                if (!cb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                zh2 zh2Var2 = new zh2(bundle2);
                                zh2Var2.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var2);
                                break;
                            case 3:
                                cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                break;
                            case 4:
                                cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                break;
                            case 5:
                                cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                break;
                            case 6:
                                cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cb2Var3.C0);
                                cb2Var3.presentFragment(new eg1(bundle3));
                                break;
                            case 8:
                                cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                break;
                            case 12:
                                cb2Var3.o0();
                                break;
                            case 13:
                                cb2Var3.j0();
                                break;
                            case 14:
                                cb2 cb2Var4 = this.b;
                                ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (am.K1(cb2Var3)) {
                                    pi6 pi6Var = new pi6(4);
                                    pi6Var.m0 = -cb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                    cb2Var3.presentFragment(pi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = cb2Var3.w0;
                                btb btbVar72 = cb2Var3.I;
                                boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.N = new ArrayList();
                                rb2Var.O = new ArrayList();
                                rb2Var.Q = new ArrayList();
                                rb2Var.d0 = true;
                                rb2Var.g0 = new ArrayList();
                                rb2Var.p0 = new HashMap();
                                rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                rb2Var.t0 = false;
                                rb2Var.a0 = j5;
                                rb2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                rb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        rb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        rb2Var.e0(false);
                                    }
                                }
                                cb2Var3.presentFragment(rb2Var);
                                break;
                            case 17:
                                long j6 = cb2Var3.w0;
                                kc2 kc2Var = new kc2(null);
                                kc2Var.w = new ArrayList();
                                kc2Var.P = false;
                                kc2Var.Q = false;
                                kc2Var.F = j6;
                                TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                kc2Var.f = M02;
                                kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                                kc2Var.h = cb2Var3.y0;
                                cb2Var3.presentFragment(kc2Var);
                                break;
                            case 18:
                                zq8 zq8Var = new zq8(cb2Var3.w0);
                                zq8Var.s = new va2(cb2Var3, b52);
                                cb2Var3.presentFragment(zq8Var);
                                break;
                            case 19:
                                cb2Var3.g0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                qh5Var.c = cb2Var3.M0;
                                qh5Var.m0 = cb2Var3;
                                cb2Var3.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                zh2 zh2Var3 = new zh2(bundle4);
                                zh2Var3.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var3);
                                break;
                            case 22:
                                zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                cb2Var3.presentFragment(zp6Var);
                                break;
                            case 23:
                                if (!ve2.V(cb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cb2Var3.w0);
                                    cf2 cf2Var = new cf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                    cf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (cf2Var.a == null) {
                                            cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                        }
                                        cf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            cf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            cf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            cf2Var.w = (byte) 1;
                                        }
                                    }
                                    cb2Var3.presentFragment(cf2Var);
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = xz6.j(9, "chatMode");
                                j7.putLong("chat_id", cb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                cb2Var3.presentFragment(new hw1(j7));
                                break;
                        }
                    }
                });
            }
            if (ve2.T(this.x0) && ((this.J0 && ve2.y(z3 ? 1 : 0, this.x0)) || (!this.J0 && ve2.y(0, this.x0)))) {
                btb btbVar9 = new btb(context);
                this.K = btbVar9;
                hxb.Q(btbVar9, jwb.M0(true), hxb.M(i6), hxb.M(jwb.i6));
                this.G.addView(this.K, b1f.o(-1, -2));
                final byte b7 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b7;
                        byte b52 = 4;
                        vs5 vs5Var = null;
                        cb2 cb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                zh2 zh2Var = new zh2(bundle);
                                zh2Var.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var);
                                break;
                            case 1:
                                ya2 ya2Var = cb2Var3.R0;
                                long j42 = cb2Var3.C0;
                                if (!cb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                zh2 zh2Var2 = new zh2(bundle2);
                                zh2Var2.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var2);
                                break;
                            case 3:
                                cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                break;
                            case 4:
                                cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                break;
                            case 5:
                                cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                break;
                            case 6:
                                cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cb2Var3.C0);
                                cb2Var3.presentFragment(new eg1(bundle3));
                                break;
                            case 8:
                                cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                break;
                            case 12:
                                cb2Var3.o0();
                                break;
                            case 13:
                                cb2Var3.j0();
                                break;
                            case 14:
                                cb2 cb2Var4 = this.b;
                                ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (am.K1(cb2Var3)) {
                                    pi6 pi6Var = new pi6(4);
                                    pi6Var.m0 = -cb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                    cb2Var3.presentFragment(pi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = cb2Var3.w0;
                                btb btbVar72 = cb2Var3.I;
                                boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.N = new ArrayList();
                                rb2Var.O = new ArrayList();
                                rb2Var.Q = new ArrayList();
                                rb2Var.d0 = true;
                                rb2Var.g0 = new ArrayList();
                                rb2Var.p0 = new HashMap();
                                rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                rb2Var.t0 = false;
                                rb2Var.a0 = j5;
                                rb2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                rb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        rb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        rb2Var.e0(false);
                                    }
                                }
                                cb2Var3.presentFragment(rb2Var);
                                break;
                            case 17:
                                long j6 = cb2Var3.w0;
                                kc2 kc2Var = new kc2(null);
                                kc2Var.w = new ArrayList();
                                kc2Var.P = false;
                                kc2Var.Q = false;
                                kc2Var.F = j6;
                                TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                kc2Var.f = M02;
                                kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                                kc2Var.h = cb2Var3.y0;
                                cb2Var3.presentFragment(kc2Var);
                                break;
                            case 18:
                                zq8 zq8Var = new zq8(cb2Var3.w0);
                                zq8Var.s = new va2(cb2Var3, b52);
                                cb2Var3.presentFragment(zq8Var);
                                break;
                            case 19:
                                cb2Var3.g0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                qh5Var.c = cb2Var3.M0;
                                qh5Var.m0 = cb2Var3;
                                cb2Var3.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                zh2 zh2Var3 = new zh2(bundle4);
                                zh2Var3.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var3);
                                break;
                            case 22:
                                zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                cb2Var3.presentFragment(zp6Var);
                                break;
                            case 23:
                                if (!ve2.V(cb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cb2Var3.w0);
                                    cf2 cf2Var = new cf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                    cf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (cf2Var.a == null) {
                                            cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                        }
                                        cf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            cf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            cf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            cf2Var.w = (byte) 1;
                                        }
                                    }
                                    cb2Var3.presentFragment(cf2Var);
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = xz6.j(9, "chatMode");
                                j7.putLong("chat_id", cb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                cb2Var3.presentFragment(new hw1(j7));
                                break;
                        }
                    }
                });
            }
            if (ve2.V(this.x0) && this.J0 && ve2.y(1, this.x0)) {
                btb btbVar10 = new btb(context);
                this.L = btbVar10;
                hxb.Q(btbVar10, jwb.M0(true), hxb.M(i6), hxb.M(jwb.i6));
                this.L.s(jh6.L0(2131746754), "", R.drawable.msg_markunread, true);
                this.G.addView(this.L, b1f.o(-1, -2));
                final byte b8 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b8;
                        byte b52 = 4;
                        vs5 vs5Var = null;
                        cb2 cb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                zh2 zh2Var = new zh2(bundle);
                                zh2Var.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var);
                                break;
                            case 1:
                                ya2 ya2Var = cb2Var3.R0;
                                long j42 = cb2Var3.C0;
                                if (!cb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                zh2 zh2Var2 = new zh2(bundle2);
                                zh2Var2.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var2);
                                break;
                            case 3:
                                cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                break;
                            case 4:
                                cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                break;
                            case 5:
                                cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                break;
                            case 6:
                                cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cb2Var3.C0);
                                cb2Var3.presentFragment(new eg1(bundle3));
                                break;
                            case 8:
                                cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                break;
                            case 12:
                                cb2Var3.o0();
                                break;
                            case 13:
                                cb2Var3.j0();
                                break;
                            case 14:
                                cb2 cb2Var4 = this.b;
                                ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (am.K1(cb2Var3)) {
                                    pi6 pi6Var = new pi6(4);
                                    pi6Var.m0 = -cb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                    cb2Var3.presentFragment(pi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = cb2Var3.w0;
                                btb btbVar72 = cb2Var3.I;
                                boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.N = new ArrayList();
                                rb2Var.O = new ArrayList();
                                rb2Var.Q = new ArrayList();
                                rb2Var.d0 = true;
                                rb2Var.g0 = new ArrayList();
                                rb2Var.p0 = new HashMap();
                                rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                rb2Var.t0 = false;
                                rb2Var.a0 = j5;
                                rb2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                rb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        rb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        rb2Var.e0(false);
                                    }
                                }
                                cb2Var3.presentFragment(rb2Var);
                                break;
                            case 17:
                                long j6 = cb2Var3.w0;
                                kc2 kc2Var = new kc2(null);
                                kc2Var.w = new ArrayList();
                                kc2Var.P = false;
                                kc2Var.Q = false;
                                kc2Var.F = j6;
                                TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                kc2Var.f = M02;
                                kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                                kc2Var.h = cb2Var3.y0;
                                cb2Var3.presentFragment(kc2Var);
                                break;
                            case 18:
                                zq8 zq8Var = new zq8(cb2Var3.w0);
                                zq8Var.s = new va2(cb2Var3, b52);
                                cb2Var3.presentFragment(zq8Var);
                                break;
                            case 19:
                                cb2Var3.g0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                qh5Var.c = cb2Var3.M0;
                                qh5Var.m0 = cb2Var3;
                                cb2Var3.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                zh2 zh2Var3 = new zh2(bundle4);
                                zh2Var3.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var3);
                                break;
                            case 22:
                                zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                cb2Var3.presentFragment(zp6Var);
                                break;
                            case 23:
                                if (!ve2.V(cb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cb2Var3.w0);
                                    cf2 cf2Var = new cf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                    cf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (cf2Var.a == null) {
                                            cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                        }
                                        cf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            cf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            cf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            cf2Var.w = (byte) 1;
                                        }
                                    }
                                    cb2Var3.presentFragment(cf2Var);
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = xz6.j(9, "chatMode");
                                j7.putLong("chat_id", cb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                cb2Var3.presentFragment(new hw1(j7));
                                break;
                        }
                    }
                });
            }
            if (ve2.V(this.x0) && ve2.d(this.x0)) {
                j = j4;
                i = i6;
                va8 va8Var = new va8(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = va8Var;
                hxb.Q(va8Var, jwb.M0(true), hxb.M(i), hxb.M(jwb.i6));
                this.G.addView(this.M, b1f.o(-1, -2));
                final byte b9 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: pa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b9;
                        byte b52 = 4;
                        vs5 vs5Var = null;
                        cb2 cb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                zh2 zh2Var = new zh2(bundle);
                                zh2Var.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var);
                                break;
                            case 1:
                                ya2 ya2Var = cb2Var3.R0;
                                long j42 = cb2Var3.C0;
                                if (!cb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                zh2 zh2Var2 = new zh2(bundle2);
                                zh2Var2.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var2);
                                break;
                            case 3:
                                cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                break;
                            case 4:
                                cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                break;
                            case 5:
                                cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                break;
                            case 6:
                                cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cb2Var3.C0);
                                cb2Var3.presentFragment(new eg1(bundle3));
                                break;
                            case 8:
                                cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                break;
                            case 12:
                                cb2Var3.o0();
                                break;
                            case 13:
                                cb2Var3.j0();
                                break;
                            case 14:
                                cb2 cb2Var4 = this.b;
                                ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (am.K1(cb2Var3)) {
                                    pi6 pi6Var = new pi6(4);
                                    pi6Var.m0 = -cb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                    cb2Var3.presentFragment(pi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j5 = cb2Var3.w0;
                                btb btbVar72 = cb2Var3.I;
                                boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.N = new ArrayList();
                                rb2Var.O = new ArrayList();
                                rb2Var.Q = new ArrayList();
                                rb2Var.d0 = true;
                                rb2Var.g0 = new ArrayList();
                                rb2Var.p0 = new HashMap();
                                rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                rb2Var.t0 = false;
                                rb2Var.a0 = j5;
                                rb2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                rb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        rb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        rb2Var.e0(false);
                                    }
                                }
                                cb2Var3.presentFragment(rb2Var);
                                break;
                            case 17:
                                long j6 = cb2Var3.w0;
                                kc2 kc2Var = new kc2(null);
                                kc2Var.w = new ArrayList();
                                kc2Var.P = false;
                                kc2Var.Q = false;
                                kc2Var.F = j6;
                                TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                kc2Var.f = M02;
                                kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                                kc2Var.h = cb2Var3.y0;
                                cb2Var3.presentFragment(kc2Var);
                                break;
                            case 18:
                                zq8 zq8Var = new zq8(cb2Var3.w0);
                                zq8Var.s = new va2(cb2Var3, b52);
                                cb2Var3.presentFragment(zq8Var);
                                break;
                            case 19:
                                cb2Var3.g0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                qh5Var.c = cb2Var3.M0;
                                qh5Var.m0 = cb2Var3;
                                cb2Var3.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                zh2 zh2Var3 = new zh2(bundle4);
                                zh2Var3.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var3);
                                break;
                            case 22:
                                zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                cb2Var3.presentFragment(zp6Var);
                                break;
                            case 23:
                                if (!ve2.V(cb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cb2Var3.w0);
                                    cf2 cf2Var = new cf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                    cf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (cf2Var.a == null) {
                                            cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                        }
                                        cf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            cf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            cf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            cf2Var.w = (byte) 1;
                                        }
                                    }
                                    cb2Var3.presentFragment(cf2Var);
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = xz6.j(9, "chatMode");
                                j7.putLong("chat_id", cb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                cb2Var3.presentFragment(new hw1(j7));
                                break;
                        }
                    }
                });
            } else {
                i = i6;
                j = j4;
            }
            if (!ve2.V(this.x0) || ve2.Y(this.x0)) {
                context3 = context;
                frameLayout = frameLayout2;
                cb2Var = this;
            } else {
                long j5 = -this.x0.id;
                btb btbVar11 = new btb(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.N = btbVar11;
                hxb.Q(btbVar11, jwb.M0(true), hxb.M(i), hxb.M(jwb.i6));
                this.N.n(R.drawable.msg_translate, jh6.L0(2131752426), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j5, new xkc(this) { // from class: ta2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = this;
                    }

                    @Override // xkc
                    public final void a(Object obj) {
                        byte b11 = b10;
                        cb2 cb2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    cb2Var3.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < cb2Var3.getMessagesController().n4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                cb2Var3.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, b1f.o(-1, -2));
                frameLayout = frameLayout2;
                cb2Var = this;
                this.N.setOnClickListener(new wg(this, new boolean[]{false}, j5, (byte) 2));
            }
            if (!cb2Var.J0 && ve2.w(2, cb2Var.x0) && (ve2.T(cb2Var.x0) || cb2Var.x0.creator)) {
                btb btbVar12 = new btb(context3);
                cb2Var.O = btbVar12;
                hxb.Q(btbVar12, jwb.M0(true), hxb.M(i), hxb.M(jwb.i6));
                cb2Var.G.addView(cb2Var.O, b1f.o(-1, -2));
                cb2Var.O.setOnClickListener(new cd1((Object) cb2Var, (Object) context3, (byte) 15));
            }
            if (ve2.n0(cb2Var.x0) && ve2.N(cb2Var.x0) && !ve2.Y(cb2Var.x0)) {
                final byte b11 = 1;
                li7.s1(cb2Var.currentAccount).G0().a(-cb2Var.x0.id, new xkc(cb2Var) { // from class: ta2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = cb2Var;
                    }

                    @Override // xkc
                    public final void a(Object obj) {
                        byte b112 = b11;
                        cb2 cb2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    cb2Var3.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < cb2Var3.getMessagesController().n4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                cb2Var3.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                va8 va8Var2 = new va8(cb2Var.currentAccount, -cb2Var.x0.id, cb2Var.getResourceProvider(), context3);
                cb2Var.M = va8Var2;
                hxb.Q(va8Var2, jwb.M0(true), hxb.M(i), hxb.M(jwb.i6));
                cb2Var.G.addView(cb2Var.M, b1f.o(-1, -2));
                final byte b12 = 20;
                cb2Var.M.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = cb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        byte b42 = b12;
                        byte b52 = 4;
                        vs5 vs5Var = null;
                        cb2 cb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cb2Var3.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                zh2 zh2Var = new zh2(bundle);
                                zh2Var.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var);
                                break;
                            case 1:
                                ya2 ya2Var = cb2Var3.R0;
                                long j42 = cb2Var3.C0;
                                if (!cb2Var3.s.g()) {
                                    TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i72 = chatPhoto2.dc_id;
                                            if (i72 != 0) {
                                                chatPhoto2.photo_big.dc_id = i72;
                                            }
                                            TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, cb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i8 = userProfilePhoto2.dc_id;
                                            if (i8 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i8;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cb2Var3.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                zh2 zh2Var2 = new zh2(bundle2);
                                zh2Var2.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var2);
                                break;
                            case 3:
                                cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                break;
                            case 4:
                                cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                break;
                            case 5:
                                cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                break;
                            case 6:
                                cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cb2Var3.C0);
                                cb2Var3.presentFragment(new eg1(bundle3));
                                break;
                            case 8:
                                cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                break;
                            case 9:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                break;
                            case 12:
                                cb2Var3.o0();
                                break;
                            case 13:
                                cb2Var3.j0();
                                break;
                            case 14:
                                cb2 cb2Var4 = this.b;
                                ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                break;
                            case 15:
                                if (am.K1(cb2Var3)) {
                                    pi6 pi6Var = new pi6(4);
                                    pi6Var.m0 = -cb2Var3.w0;
                                    TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                    cb2Var3.presentFragment(pi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j52 = cb2Var3.w0;
                                btb btbVar72 = cb2Var3.I;
                                boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.N = new ArrayList();
                                rb2Var.O = new ArrayList();
                                rb2Var.Q = new ArrayList();
                                rb2Var.d0 = true;
                                rb2Var.g0 = new ArrayList();
                                rb2Var.p0 = new HashMap();
                                rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                rb2Var.t0 = false;
                                rb2Var.a0 = j52;
                                rb2Var.o0 = z72;
                                TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                rb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        rb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        rb2Var.e0(false);
                                    }
                                }
                                cb2Var3.presentFragment(rb2Var);
                                break;
                            case 17:
                                long j6 = cb2Var3.w0;
                                kc2 kc2Var = new kc2(null);
                                kc2Var.w = new ArrayList();
                                kc2Var.P = false;
                                kc2Var.Q = false;
                                kc2Var.F = j6;
                                TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                kc2Var.f = M02;
                                kc2Var.s = ve2.T(M02) && !kc2Var.f.megagroup;
                                kc2Var.h = cb2Var3.y0;
                                cb2Var3.presentFragment(kc2Var);
                                break;
                            case 18:
                                zq8 zq8Var = new zq8(cb2Var3.w0);
                                zq8Var.s = new va2(cb2Var3, b52);
                                cb2Var3.presentFragment(zq8Var);
                                break;
                            case 19:
                                cb2Var3.g0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                qh5Var.c = cb2Var3.M0;
                                qh5Var.m0 = cb2Var3;
                                cb2Var3.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cb2Var3.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                zh2 zh2Var3 = new zh2(bundle4);
                                zh2Var3.C0(cb2Var3.y0);
                                cb2Var3.presentFragment(zh2Var3);
                                break;
                            case 22:
                                zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                cb2Var3.presentFragment(zp6Var);
                                break;
                            case 23:
                                if (!ve2.V(cb2Var3.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cb2Var3.w0);
                                    cf2 cf2Var = new cf2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                    cf2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (cf2Var.a == null) {
                                            cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                        }
                                        cf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            cf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            cf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            cf2Var.w = (byte) 1;
                                        }
                                    }
                                    cb2Var3.presentFragment(cf2Var);
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                    break;
                                }
                            default:
                                Bundle j7 = xz6.j(9, "chatMode");
                                j7.putLong("chat_id", cb2Var3.w0);
                                j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                cb2Var3.presentFragment(new hw1(j7));
                                break;
                        }
                    }
                });
            }
            if (cb2Var.J0 || !cb2Var.x0.creator) {
                context2 = context;
            } else {
                btb btbVar13 = new btb(23, null, context, false, true);
                context2 = context;
                cb2Var.R = btbVar13;
                hxb.Q(btbVar13, jwb.M0(true), hxb.M(i), hxb.M(jwb.i6));
                cb2Var.R.n(R.drawable.msg_topics, jh6.L0(2131752241), cb2Var.F0);
                cb2Var.R.getCheckBox().setIcon(cb2Var.G0 ? 0 : R.drawable.permission_locked);
                cb2Var.G.addView(cb2Var.R, b1f.c(-2.0f, -1));
                cb2Var.R.setOnClickListener(new cd1((Object) cb2Var, (Object) frameLayout, (byte) 16));
            }
            cb2Var.u0();
        } else {
            cb2Var = this;
            i = i6;
            j = j4;
            context2 = context;
        }
        cb2Var.simpleActionBar.D();
        if (cb2Var.D0 != null || ve2.d(cb2Var.x0) || cb2Var.O != null) {
            cb2Var.a = cb2Var.simpleActionBar.C(1, jh6.L0(2131745602), null, null);
        }
        if (cb2Var.I == null && cb2Var.O == null && cb2Var.J == null && cb2Var.K == null && cb2Var.R == null) {
            i2 = -2;
        } else {
            rtb rtbVar = new rtb(12, cb2Var.resourceProvider, context2);
            cb2Var.Q = rtbVar;
            if (cb2Var.R != null) {
                rtbVar.setText(jh6.L0(2131750542));
            } else {
                rtbVar.setFixedSize(12);
            }
            i2 = -2;
            u1Var.addView(cb2Var.Q, b1f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        cb2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(cb2Var.S, b1f.o(-1, i2));
        final byte b13 = 8;
        if (cb2Var.x0 != null) {
            btb btbVar14 = new btb(context2);
            cb2Var.Y = btbVar14;
            pg0 M0 = jwb.M0(false);
            int i8 = jwb.i6;
            hxb.Q(btbVar14, M0, null, hxb.M(i8));
            btb btbVar15 = cb2Var.Y;
            if (!ve2.T(cb2Var.x0)) {
                TLRPC.Chat chat3 = cb2Var.x0;
                if (!chat3.creator && (!ve2.N(chat3) || !ve2.d(cb2Var.x0))) {
                    i4 = 8;
                    btbVar15.setVisibility(i4);
                    final byte b14 = 21;
                    cb2Var.Y.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                        public final /* synthetic */ cb2 b;

                        {
                            this.b = cb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b14;
                            byte b52 = 4;
                            vs5 vs5Var = null;
                            cb2 cb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    zh2 zh2Var = new zh2(bundle);
                                    zh2Var.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var);
                                    break;
                                case 1:
                                    ya2 ya2Var = cb2Var3.R0;
                                    long j42 = cb2Var3.C0;
                                    if (!cb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    zh2 zh2Var2 = new zh2(bundle2);
                                    zh2Var2.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var2);
                                    break;
                                case 3:
                                    cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                    break;
                                case 4:
                                    cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                    break;
                                case 5:
                                    cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                    break;
                                case 6:
                                    cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cb2Var3.C0);
                                    cb2Var3.presentFragment(new eg1(bundle3));
                                    break;
                                case 8:
                                    cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                    break;
                                case 12:
                                    cb2Var3.o0();
                                    break;
                                case 13:
                                    cb2Var3.j0();
                                    break;
                                case 14:
                                    cb2 cb2Var4 = this.b;
                                    ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (am.K1(cb2Var3)) {
                                        pi6 pi6Var = new pi6(4);
                                        pi6Var.m0 = -cb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                        cb2Var3.presentFragment(pi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = cb2Var3.w0;
                                    btb btbVar72 = cb2Var3.I;
                                    boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.N = new ArrayList();
                                    rb2Var.O = new ArrayList();
                                    rb2Var.Q = new ArrayList();
                                    rb2Var.d0 = true;
                                    rb2Var.g0 = new ArrayList();
                                    rb2Var.p0 = new HashMap();
                                    rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                    rb2Var.t0 = false;
                                    rb2Var.a0 = j52;
                                    rb2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                    rb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            rb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            rb2Var.e0(false);
                                        }
                                    }
                                    cb2Var3.presentFragment(rb2Var);
                                    break;
                                case 17:
                                    long j6 = cb2Var3.w0;
                                    kc2 kc2Var = new kc2(null);
                                    kc2Var.w = new ArrayList();
                                    kc2Var.P = false;
                                    kc2Var.Q = false;
                                    kc2Var.F = j6;
                                    TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    kc2Var.f = M022;
                                    kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                    kc2Var.h = cb2Var3.y0;
                                    cb2Var3.presentFragment(kc2Var);
                                    break;
                                case 18:
                                    zq8 zq8Var = new zq8(cb2Var3.w0);
                                    zq8Var.s = new va2(cb2Var3, b52);
                                    cb2Var3.presentFragment(zq8Var);
                                    break;
                                case 19:
                                    cb2Var3.g0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                    qh5Var.c = cb2Var3.M0;
                                    qh5Var.m0 = cb2Var3;
                                    cb2Var3.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                    zh2 zh2Var3 = new zh2(bundle4);
                                    zh2Var3.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var3);
                                    break;
                                case 22:
                                    zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                    zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                    cb2Var3.presentFragment(zp6Var);
                                    break;
                                case 23:
                                    if (!ve2.V(cb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cb2Var3.w0);
                                        cf2 cf2Var = new cf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                        cf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (cf2Var.a == null) {
                                                cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                            }
                                            cf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                cf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                cf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                cf2Var.w = (byte) 1;
                                            }
                                        }
                                        cb2Var3.presentFragment(cf2Var);
                                        break;
                                    } else {
                                        cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = xz6.j(9, "chatMode");
                                    j7.putLong("chat_id", cb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                    cb2Var3.presentFragment(new hw1(j7));
                                    break;
                            }
                        }
                    });
                    btb btbVar16 = new btb(context2);
                    cb2Var.W = btbVar16;
                    hxb.Q(btbVar16, jwb.M0(false), null, hxb.M(i8));
                    final byte b15 = 22;
                    cb2Var.W.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                        public final /* synthetic */ cb2 b;

                        {
                            this.b = cb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b15;
                            byte b52 = 4;
                            vs5 vs5Var = null;
                            cb2 cb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    zh2 zh2Var = new zh2(bundle);
                                    zh2Var.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var);
                                    break;
                                case 1:
                                    ya2 ya2Var = cb2Var3.R0;
                                    long j42 = cb2Var3.C0;
                                    if (!cb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    zh2 zh2Var2 = new zh2(bundle2);
                                    zh2Var2.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var2);
                                    break;
                                case 3:
                                    cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                    break;
                                case 4:
                                    cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                    break;
                                case 5:
                                    cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                    break;
                                case 6:
                                    cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cb2Var3.C0);
                                    cb2Var3.presentFragment(new eg1(bundle3));
                                    break;
                                case 8:
                                    cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                    break;
                                case 12:
                                    cb2Var3.o0();
                                    break;
                                case 13:
                                    cb2Var3.j0();
                                    break;
                                case 14:
                                    cb2 cb2Var4 = this.b;
                                    ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (am.K1(cb2Var3)) {
                                        pi6 pi6Var = new pi6(4);
                                        pi6Var.m0 = -cb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                        cb2Var3.presentFragment(pi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = cb2Var3.w0;
                                    btb btbVar72 = cb2Var3.I;
                                    boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.N = new ArrayList();
                                    rb2Var.O = new ArrayList();
                                    rb2Var.Q = new ArrayList();
                                    rb2Var.d0 = true;
                                    rb2Var.g0 = new ArrayList();
                                    rb2Var.p0 = new HashMap();
                                    rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                    rb2Var.t0 = false;
                                    rb2Var.a0 = j52;
                                    rb2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                    rb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            rb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            rb2Var.e0(false);
                                        }
                                    }
                                    cb2Var3.presentFragment(rb2Var);
                                    break;
                                case 17:
                                    long j6 = cb2Var3.w0;
                                    kc2 kc2Var = new kc2(null);
                                    kc2Var.w = new ArrayList();
                                    kc2Var.P = false;
                                    kc2Var.Q = false;
                                    kc2Var.F = j6;
                                    TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    kc2Var.f = M022;
                                    kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                    kc2Var.h = cb2Var3.y0;
                                    cb2Var3.presentFragment(kc2Var);
                                    break;
                                case 18:
                                    zq8 zq8Var = new zq8(cb2Var3.w0);
                                    zq8Var.s = new va2(cb2Var3, b52);
                                    cb2Var3.presentFragment(zq8Var);
                                    break;
                                case 19:
                                    cb2Var3.g0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                    qh5Var.c = cb2Var3.M0;
                                    qh5Var.m0 = cb2Var3;
                                    cb2Var3.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                    zh2 zh2Var3 = new zh2(bundle4);
                                    zh2Var3.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var3);
                                    break;
                                case 22:
                                    zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                    zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                    cb2Var3.presentFragment(zp6Var);
                                    break;
                                case 23:
                                    if (!ve2.V(cb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cb2Var3.w0);
                                        cf2 cf2Var = new cf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                        cf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (cf2Var.a == null) {
                                                cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                            }
                                            cf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                cf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                cf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                cf2Var.w = (byte) 1;
                                            }
                                        }
                                        cb2Var3.presentFragment(cf2Var);
                                        break;
                                    } else {
                                        cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = xz6.j(9, "chatMode");
                                    j7.putLong("chat_id", cb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                    cb2Var3.presentFragment(new hw1(j7));
                                    break;
                            }
                        }
                    });
                    btb btbVar17 = new btb(context2);
                    cb2Var.P = btbVar17;
                    hxb.Q(btbVar17, jwb.M0(false), null, hxb.M(i8));
                    final byte b16 = 23;
                    cb2Var.P.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                        public final /* synthetic */ cb2 b;

                        {
                            this.b = cb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b16;
                            byte b52 = 4;
                            vs5 vs5Var = null;
                            cb2 cb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    zh2 zh2Var = new zh2(bundle);
                                    zh2Var.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var);
                                    break;
                                case 1:
                                    ya2 ya2Var = cb2Var3.R0;
                                    long j42 = cb2Var3.C0;
                                    if (!cb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    zh2 zh2Var2 = new zh2(bundle2);
                                    zh2Var2.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var2);
                                    break;
                                case 3:
                                    cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                    break;
                                case 4:
                                    cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                    break;
                                case 5:
                                    cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                    break;
                                case 6:
                                    cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cb2Var3.C0);
                                    cb2Var3.presentFragment(new eg1(bundle3));
                                    break;
                                case 8:
                                    cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                    break;
                                case 12:
                                    cb2Var3.o0();
                                    break;
                                case 13:
                                    cb2Var3.j0();
                                    break;
                                case 14:
                                    cb2 cb2Var4 = this.b;
                                    ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (am.K1(cb2Var3)) {
                                        pi6 pi6Var = new pi6(4);
                                        pi6Var.m0 = -cb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                        cb2Var3.presentFragment(pi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = cb2Var3.w0;
                                    btb btbVar72 = cb2Var3.I;
                                    boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.N = new ArrayList();
                                    rb2Var.O = new ArrayList();
                                    rb2Var.Q = new ArrayList();
                                    rb2Var.d0 = true;
                                    rb2Var.g0 = new ArrayList();
                                    rb2Var.p0 = new HashMap();
                                    rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                    rb2Var.t0 = false;
                                    rb2Var.a0 = j52;
                                    rb2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                    rb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            rb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            rb2Var.e0(false);
                                        }
                                    }
                                    cb2Var3.presentFragment(rb2Var);
                                    break;
                                case 17:
                                    long j6 = cb2Var3.w0;
                                    kc2 kc2Var = new kc2(null);
                                    kc2Var.w = new ArrayList();
                                    kc2Var.P = false;
                                    kc2Var.Q = false;
                                    kc2Var.F = j6;
                                    TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    kc2Var.f = M022;
                                    kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                    kc2Var.h = cb2Var3.y0;
                                    cb2Var3.presentFragment(kc2Var);
                                    break;
                                case 18:
                                    zq8 zq8Var = new zq8(cb2Var3.w0);
                                    zq8Var.s = new va2(cb2Var3, b52);
                                    cb2Var3.presentFragment(zq8Var);
                                    break;
                                case 19:
                                    cb2Var3.g0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                    qh5Var.c = cb2Var3.M0;
                                    qh5Var.m0 = cb2Var3;
                                    cb2Var3.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                    zh2 zh2Var3 = new zh2(bundle4);
                                    zh2Var3.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var3);
                                    break;
                                case 22:
                                    zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                    zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                    cb2Var3.presentFragment(zp6Var);
                                    break;
                                case 23:
                                    if (!ve2.V(cb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cb2Var3.w0);
                                        cf2 cf2Var = new cf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                        cf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (cf2Var.a == null) {
                                                cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                            }
                                            cf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                cf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                cf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                cf2Var.w = (byte) 1;
                                            }
                                        }
                                        cb2Var3.presentFragment(cf2Var);
                                        break;
                                    } else {
                                        cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = xz6.j(9, "chatMode");
                                    j7.putLong("chat_id", cb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                    cb2Var3.presentFragment(new hw1(j7));
                                    break;
                            }
                        }
                    });
                    if (ve2.y(28, cb2Var.x0)) {
                        btb btbVar18 = new btb(context2);
                        cb2Var.f0 = btbVar18;
                        hxb.Q(btbVar18, jwb.M0(false), null, hxb.M(i8));
                        final byte b17 = 24;
                        cb2Var.f0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                            public final /* synthetic */ cb2 b;

                            {
                                this.b = cb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b17;
                                byte b52 = 4;
                                vs5 vs5Var = null;
                                cb2 cb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        zh2 zh2Var = new zh2(bundle);
                                        zh2Var.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var);
                                        break;
                                    case 1:
                                        ya2 ya2Var = cb2Var3.R0;
                                        long j42 = cb2Var3.C0;
                                        if (!cb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        zh2 zh2Var2 = new zh2(bundle2);
                                        zh2Var2.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var2);
                                        break;
                                    case 3:
                                        cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                        break;
                                    case 4:
                                        cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                        break;
                                    case 5:
                                        cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                        break;
                                    case 6:
                                        cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cb2Var3.C0);
                                        cb2Var3.presentFragment(new eg1(bundle3));
                                        break;
                                    case 8:
                                        cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                        break;
                                    case 12:
                                        cb2Var3.o0();
                                        break;
                                    case 13:
                                        cb2Var3.j0();
                                        break;
                                    case 14:
                                        cb2 cb2Var4 = this.b;
                                        ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (am.K1(cb2Var3)) {
                                            pi6 pi6Var = new pi6(4);
                                            pi6Var.m0 = -cb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                            cb2Var3.presentFragment(pi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = cb2Var3.w0;
                                        btb btbVar72 = cb2Var3.I;
                                        boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.N = new ArrayList();
                                        rb2Var.O = new ArrayList();
                                        rb2Var.Q = new ArrayList();
                                        rb2Var.d0 = true;
                                        rb2Var.g0 = new ArrayList();
                                        rb2Var.p0 = new HashMap();
                                        rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                        rb2Var.t0 = false;
                                        rb2Var.a0 = j52;
                                        rb2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                        rb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                rb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                rb2Var.e0(false);
                                            }
                                        }
                                        cb2Var3.presentFragment(rb2Var);
                                        break;
                                    case 17:
                                        long j6 = cb2Var3.w0;
                                        kc2 kc2Var = new kc2(null);
                                        kc2Var.w = new ArrayList();
                                        kc2Var.P = false;
                                        kc2Var.Q = false;
                                        kc2Var.F = j6;
                                        TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        kc2Var.f = M022;
                                        kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                        kc2Var.h = cb2Var3.y0;
                                        cb2Var3.presentFragment(kc2Var);
                                        break;
                                    case 18:
                                        zq8 zq8Var = new zq8(cb2Var3.w0);
                                        zq8Var.s = new va2(cb2Var3, b52);
                                        cb2Var3.presentFragment(zq8Var);
                                        break;
                                    case 19:
                                        cb2Var3.g0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                        qh5Var.c = cb2Var3.M0;
                                        qh5Var.m0 = cb2Var3;
                                        cb2Var3.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                        zh2 zh2Var3 = new zh2(bundle4);
                                        zh2Var3.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var3);
                                        break;
                                    case 22:
                                        zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                        zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                        cb2Var3.presentFragment(zp6Var);
                                        break;
                                    case 23:
                                        if (!ve2.V(cb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cb2Var3.w0);
                                            cf2 cf2Var = new cf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                            cf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (cf2Var.a == null) {
                                                    cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                                }
                                                cf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    cf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    cf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    cf2Var.w = (byte) 1;
                                                }
                                            }
                                            cb2Var3.presentFragment(cf2Var);
                                            break;
                                        } else {
                                            cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = xz6.j(9, "chatMode");
                                        j7.putLong("chat_id", cb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                        cb2Var3.presentFragment(new hw1(j7));
                                        break;
                                }
                            }
                        });
                        cb2Var.e0();
                    }
                    btb btbVar19 = new btb(context2);
                    cb2Var.X = btbVar19;
                    final byte b18 = 0;
                    hxb.Q(btbVar19, jwb.M0(false), null, hxb.M(i8));
                    cb2Var.X.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                        public final /* synthetic */ cb2 b;

                        {
                            this.b = cb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b18;
                            byte b52 = 4;
                            vs5 vs5Var = null;
                            cb2 cb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    zh2 zh2Var = new zh2(bundle);
                                    zh2Var.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var);
                                    break;
                                case 1:
                                    ya2 ya2Var = cb2Var3.R0;
                                    long j42 = cb2Var3.C0;
                                    if (!cb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    zh2 zh2Var2 = new zh2(bundle2);
                                    zh2Var2.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var2);
                                    break;
                                case 3:
                                    cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                    break;
                                case 4:
                                    cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                    break;
                                case 5:
                                    cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                    break;
                                case 6:
                                    cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cb2Var3.C0);
                                    cb2Var3.presentFragment(new eg1(bundle3));
                                    break;
                                case 8:
                                    cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                    break;
                                case 12:
                                    cb2Var3.o0();
                                    break;
                                case 13:
                                    cb2Var3.j0();
                                    break;
                                case 14:
                                    cb2 cb2Var4 = this.b;
                                    ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (am.K1(cb2Var3)) {
                                        pi6 pi6Var = new pi6(4);
                                        pi6Var.m0 = -cb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                        cb2Var3.presentFragment(pi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = cb2Var3.w0;
                                    btb btbVar72 = cb2Var3.I;
                                    boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.N = new ArrayList();
                                    rb2Var.O = new ArrayList();
                                    rb2Var.Q = new ArrayList();
                                    rb2Var.d0 = true;
                                    rb2Var.g0 = new ArrayList();
                                    rb2Var.p0 = new HashMap();
                                    rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                    rb2Var.t0 = false;
                                    rb2Var.a0 = j52;
                                    rb2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                    rb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            rb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            rb2Var.e0(false);
                                        }
                                    }
                                    cb2Var3.presentFragment(rb2Var);
                                    break;
                                case 17:
                                    long j6 = cb2Var3.w0;
                                    kc2 kc2Var = new kc2(null);
                                    kc2Var.w = new ArrayList();
                                    kc2Var.P = false;
                                    kc2Var.Q = false;
                                    kc2Var.F = j6;
                                    TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    kc2Var.f = M022;
                                    kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                    kc2Var.h = cb2Var3.y0;
                                    cb2Var3.presentFragment(kc2Var);
                                    break;
                                case 18:
                                    zq8 zq8Var = new zq8(cb2Var3.w0);
                                    zq8Var.s = new va2(cb2Var3, b52);
                                    cb2Var3.presentFragment(zq8Var);
                                    break;
                                case 19:
                                    cb2Var3.g0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                    qh5Var.c = cb2Var3.M0;
                                    qh5Var.m0 = cb2Var3;
                                    cb2Var3.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                    zh2 zh2Var3 = new zh2(bundle4);
                                    zh2Var3.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var3);
                                    break;
                                case 22:
                                    zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                    zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                    cb2Var3.presentFragment(zp6Var);
                                    break;
                                case 23:
                                    if (!ve2.V(cb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cb2Var3.w0);
                                        cf2 cf2Var = new cf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                        cf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (cf2Var.a == null) {
                                                cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                            }
                                            cf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                cf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                cf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                cf2Var.w = (byte) 1;
                                            }
                                        }
                                        cb2Var3.presentFragment(cf2Var);
                                        break;
                                    } else {
                                        cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = xz6.j(9, "chatMode");
                                    j7.putLong("chat_id", cb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                    cb2Var3.presentFragment(new hw1(j7));
                                    break;
                            }
                        }
                    });
                    btb btbVar20 = new btb(context2);
                    cb2Var.U = btbVar20;
                    hxb.Q(btbVar20, jwb.M0(false), null, hxb.M(i8));
                    final byte b19 = 2;
                    cb2Var.U.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                        public final /* synthetic */ cb2 b;

                        {
                            this.b = cb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b19;
                            byte b52 = 4;
                            vs5 vs5Var = null;
                            cb2 cb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    zh2 zh2Var = new zh2(bundle);
                                    zh2Var.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var);
                                    break;
                                case 1:
                                    ya2 ya2Var = cb2Var3.R0;
                                    long j42 = cb2Var3.C0;
                                    if (!cb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    zh2 zh2Var2 = new zh2(bundle2);
                                    zh2Var2.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var2);
                                    break;
                                case 3:
                                    cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                    break;
                                case 4:
                                    cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                    break;
                                case 5:
                                    cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                    break;
                                case 6:
                                    cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cb2Var3.C0);
                                    cb2Var3.presentFragment(new eg1(bundle3));
                                    break;
                                case 8:
                                    cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                    break;
                                case 12:
                                    cb2Var3.o0();
                                    break;
                                case 13:
                                    cb2Var3.j0();
                                    break;
                                case 14:
                                    cb2 cb2Var4 = this.b;
                                    ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (am.K1(cb2Var3)) {
                                        pi6 pi6Var = new pi6(4);
                                        pi6Var.m0 = -cb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                        cb2Var3.presentFragment(pi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = cb2Var3.w0;
                                    btb btbVar72 = cb2Var3.I;
                                    boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.N = new ArrayList();
                                    rb2Var.O = new ArrayList();
                                    rb2Var.Q = new ArrayList();
                                    rb2Var.d0 = true;
                                    rb2Var.g0 = new ArrayList();
                                    rb2Var.p0 = new HashMap();
                                    rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                    rb2Var.t0 = false;
                                    rb2Var.a0 = j52;
                                    rb2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                    rb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            rb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            rb2Var.e0(false);
                                        }
                                    }
                                    cb2Var3.presentFragment(rb2Var);
                                    break;
                                case 17:
                                    long j6 = cb2Var3.w0;
                                    kc2 kc2Var = new kc2(null);
                                    kc2Var.w = new ArrayList();
                                    kc2Var.P = false;
                                    kc2Var.Q = false;
                                    kc2Var.F = j6;
                                    TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    kc2Var.f = M022;
                                    kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                    kc2Var.h = cb2Var3.y0;
                                    cb2Var3.presentFragment(kc2Var);
                                    break;
                                case 18:
                                    zq8 zq8Var = new zq8(cb2Var3.w0);
                                    zq8Var.s = new va2(cb2Var3, b52);
                                    cb2Var3.presentFragment(zq8Var);
                                    break;
                                case 19:
                                    cb2Var3.g0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                    qh5Var.c = cb2Var3.M0;
                                    qh5Var.m0 = cb2Var3;
                                    cb2Var3.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                    zh2 zh2Var3 = new zh2(bundle4);
                                    zh2Var3.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var3);
                                    break;
                                case 22:
                                    zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                    zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                    cb2Var3.presentFragment(zp6Var);
                                    break;
                                case 23:
                                    if (!ve2.V(cb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cb2Var3.w0);
                                        cf2 cf2Var = new cf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                        cf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (cf2Var.a == null) {
                                                cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                            }
                                            cf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                cf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                cf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                cf2Var.w = (byte) 1;
                                            }
                                        }
                                        cb2Var3.presentFragment(cf2Var);
                                        break;
                                    } else {
                                        cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = xz6.j(9, "chatMode");
                                    j7.putLong("chat_id", cb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                    cb2Var3.presentFragment(new hw1(j7));
                                    break;
                            }
                        }
                    });
                    if (!ve2.V(cb2Var.x0)) {
                        btb btbVar21 = new btb(context2);
                        cb2Var.V = btbVar21;
                        hxb.Q(btbVar21, jwb.M0(false), null, hxb.M(i8));
                        final byte b20 = 3;
                        cb2Var.V.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                            public final /* synthetic */ cb2 b;

                            {
                                this.b = cb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b20;
                                byte b52 = 4;
                                vs5 vs5Var = null;
                                cb2 cb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        zh2 zh2Var = new zh2(bundle);
                                        zh2Var.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var);
                                        break;
                                    case 1:
                                        ya2 ya2Var = cb2Var3.R0;
                                        long j42 = cb2Var3.C0;
                                        if (!cb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        zh2 zh2Var2 = new zh2(bundle2);
                                        zh2Var2.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var2);
                                        break;
                                    case 3:
                                        cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                        break;
                                    case 4:
                                        cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                        break;
                                    case 5:
                                        cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                        break;
                                    case 6:
                                        cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cb2Var3.C0);
                                        cb2Var3.presentFragment(new eg1(bundle3));
                                        break;
                                    case 8:
                                        cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                        break;
                                    case 12:
                                        cb2Var3.o0();
                                        break;
                                    case 13:
                                        cb2Var3.j0();
                                        break;
                                    case 14:
                                        cb2 cb2Var4 = this.b;
                                        ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (am.K1(cb2Var3)) {
                                            pi6 pi6Var = new pi6(4);
                                            pi6Var.m0 = -cb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                            cb2Var3.presentFragment(pi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = cb2Var3.w0;
                                        btb btbVar72 = cb2Var3.I;
                                        boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.N = new ArrayList();
                                        rb2Var.O = new ArrayList();
                                        rb2Var.Q = new ArrayList();
                                        rb2Var.d0 = true;
                                        rb2Var.g0 = new ArrayList();
                                        rb2Var.p0 = new HashMap();
                                        rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                        rb2Var.t0 = false;
                                        rb2Var.a0 = j52;
                                        rb2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                        rb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                rb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                rb2Var.e0(false);
                                            }
                                        }
                                        cb2Var3.presentFragment(rb2Var);
                                        break;
                                    case 17:
                                        long j6 = cb2Var3.w0;
                                        kc2 kc2Var = new kc2(null);
                                        kc2Var.w = new ArrayList();
                                        kc2Var.P = false;
                                        kc2Var.Q = false;
                                        kc2Var.F = j6;
                                        TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        kc2Var.f = M022;
                                        kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                        kc2Var.h = cb2Var3.y0;
                                        cb2Var3.presentFragment(kc2Var);
                                        break;
                                    case 18:
                                        zq8 zq8Var = new zq8(cb2Var3.w0);
                                        zq8Var.s = new va2(cb2Var3, b52);
                                        cb2Var3.presentFragment(zq8Var);
                                        break;
                                    case 19:
                                        cb2Var3.g0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                        qh5Var.c = cb2Var3.M0;
                                        qh5Var.m0 = cb2Var3;
                                        cb2Var3.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                        zh2 zh2Var3 = new zh2(bundle4);
                                        zh2Var3.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var3);
                                        break;
                                    case 22:
                                        zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                        zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                        cb2Var3.presentFragment(zp6Var);
                                        break;
                                    case 23:
                                        if (!ve2.V(cb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cb2Var3.w0);
                                            cf2 cf2Var = new cf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                            cf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (cf2Var.a == null) {
                                                    cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                                }
                                                cf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    cf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    cf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    cf2Var.w = (byte) 1;
                                                }
                                            }
                                            cb2Var3.presentFragment(cf2Var);
                                            break;
                                        } else {
                                            cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = xz6.j(9, "chatMode");
                                        j7.putLong("chat_id", cb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                        cb2Var3.presentFragment(new hw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    btb btbVar22 = new btb(context2);
                    cb2Var.a0 = btbVar22;
                    btbVar22.o(R.drawable.menu_feature_premium, c0(jh6.L0(2131752440)), false);
                    hxb.Q(cb2Var.a0, jwb.M0(false), null, hxb.M(i8));
                    final byte b21 = 4;
                    cb2Var.a0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                        public final /* synthetic */ cb2 b;

                        {
                            this.b = cb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view32) {
                            byte b42 = b21;
                            byte b52 = 4;
                            vs5 vs5Var = null;
                            cb2 cb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cb2Var3.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    zh2 zh2Var = new zh2(bundle);
                                    zh2Var.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var);
                                    break;
                                case 1:
                                    ya2 ya2Var = cb2Var3.R0;
                                    long j42 = cb2Var3.C0;
                                    if (!cb2Var3.s.g()) {
                                        TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i72 = chatPhoto2.dc_id;
                                                if (i72 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i72;
                                                }
                                                TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, cb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i82 = userProfilePhoto2.dc_id;
                                                if (i82 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i82;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cb2Var3.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    zh2 zh2Var2 = new zh2(bundle2);
                                    zh2Var2.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var2);
                                    break;
                                case 3:
                                    cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                    break;
                                case 4:
                                    cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                    break;
                                case 5:
                                    cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                    break;
                                case 6:
                                    cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cb2Var3.C0);
                                    cb2Var3.presentFragment(new eg1(bundle3));
                                    break;
                                case 8:
                                    cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                    break;
                                case 9:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                    break;
                                case 12:
                                    cb2Var3.o0();
                                    break;
                                case 13:
                                    cb2Var3.j0();
                                    break;
                                case 14:
                                    cb2 cb2Var4 = this.b;
                                    ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                    break;
                                case 15:
                                    if (am.K1(cb2Var3)) {
                                        pi6 pi6Var = new pi6(4);
                                        pi6Var.m0 = -cb2Var3.w0;
                                        TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                        cb2Var3.presentFragment(pi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j52 = cb2Var3.w0;
                                    btb btbVar72 = cb2Var3.I;
                                    boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.N = new ArrayList();
                                    rb2Var.O = new ArrayList();
                                    rb2Var.Q = new ArrayList();
                                    rb2Var.d0 = true;
                                    rb2Var.g0 = new ArrayList();
                                    rb2Var.p0 = new HashMap();
                                    rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                    rb2Var.t0 = false;
                                    rb2Var.a0 = j52;
                                    rb2Var.o0 = z72;
                                    TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                    rb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            rb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            rb2Var.e0(false);
                                        }
                                    }
                                    cb2Var3.presentFragment(rb2Var);
                                    break;
                                case 17:
                                    long j6 = cb2Var3.w0;
                                    kc2 kc2Var = new kc2(null);
                                    kc2Var.w = new ArrayList();
                                    kc2Var.P = false;
                                    kc2Var.Q = false;
                                    kc2Var.F = j6;
                                    TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    kc2Var.f = M022;
                                    kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                    kc2Var.h = cb2Var3.y0;
                                    cb2Var3.presentFragment(kc2Var);
                                    break;
                                case 18:
                                    zq8 zq8Var = new zq8(cb2Var3.w0);
                                    zq8Var.s = new va2(cb2Var3, b52);
                                    cb2Var3.presentFragment(zq8Var);
                                    break;
                                case 19:
                                    cb2Var3.g0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                    qh5Var.c = cb2Var3.M0;
                                    qh5Var.m0 = cb2Var3;
                                    cb2Var3.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cb2Var3.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                    zh2 zh2Var3 = new zh2(bundle4);
                                    zh2Var3.C0(cb2Var3.y0);
                                    cb2Var3.presentFragment(zh2Var3);
                                    break;
                                case 22:
                                    zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                    zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                    cb2Var3.presentFragment(zp6Var);
                                    break;
                                case 23:
                                    if (!ve2.V(cb2Var3.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cb2Var3.w0);
                                        cf2 cf2Var = new cf2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                        cf2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (cf2Var.a == null) {
                                                cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                            }
                                            cf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                cf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                cf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                cf2Var.w = (byte) 1;
                                            }
                                        }
                                        cb2Var3.presentFragment(cf2Var);
                                        break;
                                    } else {
                                        cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                        break;
                                    }
                                default:
                                    Bundle j7 = xz6.j(9, "chatMode");
                                    j7.putLong("chat_id", cb2Var3.w0);
                                    j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                    cb2Var3.presentFragment(new hw1(j7));
                                    break;
                            }
                        }
                    });
                    cb2Var.a0.setVisibility(8);
                    if (!ve2.T(cb2Var.x0) || cb2Var.x0.gigagroup) {
                        btb btbVar23 = new btb(context2);
                        cb2Var.Z = btbVar23;
                        btbVar23.o(R.drawable.msg_log, jh6.L0(2131751038), false);
                        hxb.Q(cb2Var.Z, jwb.M0(false), null, hxb.M(i8));
                        final byte b22 = 5;
                        cb2Var.Z.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                            public final /* synthetic */ cb2 b;

                            {
                                this.b = cb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b22;
                                byte b52 = 4;
                                vs5 vs5Var = null;
                                cb2 cb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        zh2 zh2Var = new zh2(bundle);
                                        zh2Var.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var);
                                        break;
                                    case 1:
                                        ya2 ya2Var = cb2Var3.R0;
                                        long j42 = cb2Var3.C0;
                                        if (!cb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        zh2 zh2Var2 = new zh2(bundle2);
                                        zh2Var2.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var2);
                                        break;
                                    case 3:
                                        cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                        break;
                                    case 4:
                                        cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                        break;
                                    case 5:
                                        cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                        break;
                                    case 6:
                                        cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cb2Var3.C0);
                                        cb2Var3.presentFragment(new eg1(bundle3));
                                        break;
                                    case 8:
                                        cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                        break;
                                    case 12:
                                        cb2Var3.o0();
                                        break;
                                    case 13:
                                        cb2Var3.j0();
                                        break;
                                    case 14:
                                        cb2 cb2Var4 = this.b;
                                        ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (am.K1(cb2Var3)) {
                                            pi6 pi6Var = new pi6(4);
                                            pi6Var.m0 = -cb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                            cb2Var3.presentFragment(pi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = cb2Var3.w0;
                                        btb btbVar72 = cb2Var3.I;
                                        boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.N = new ArrayList();
                                        rb2Var.O = new ArrayList();
                                        rb2Var.Q = new ArrayList();
                                        rb2Var.d0 = true;
                                        rb2Var.g0 = new ArrayList();
                                        rb2Var.p0 = new HashMap();
                                        rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                        rb2Var.t0 = false;
                                        rb2Var.a0 = j52;
                                        rb2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                        rb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                rb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                rb2Var.e0(false);
                                            }
                                        }
                                        cb2Var3.presentFragment(rb2Var);
                                        break;
                                    case 17:
                                        long j6 = cb2Var3.w0;
                                        kc2 kc2Var = new kc2(null);
                                        kc2Var.w = new ArrayList();
                                        kc2Var.P = false;
                                        kc2Var.Q = false;
                                        kc2Var.F = j6;
                                        TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        kc2Var.f = M022;
                                        kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                        kc2Var.h = cb2Var3.y0;
                                        cb2Var3.presentFragment(kc2Var);
                                        break;
                                    case 18:
                                        zq8 zq8Var = new zq8(cb2Var3.w0);
                                        zq8Var.s = new va2(cb2Var3, b52);
                                        cb2Var3.presentFragment(zq8Var);
                                        break;
                                    case 19:
                                        cb2Var3.g0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                        qh5Var.c = cb2Var3.M0;
                                        qh5Var.m0 = cb2Var3;
                                        cb2Var3.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                        zh2 zh2Var3 = new zh2(bundle4);
                                        zh2Var3.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var3);
                                        break;
                                    case 22:
                                        zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                        zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                        cb2Var3.presentFragment(zp6Var);
                                        break;
                                    case 23:
                                        if (!ve2.V(cb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cb2Var3.w0);
                                            cf2 cf2Var = new cf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                            cf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (cf2Var.a == null) {
                                                    cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                                }
                                                cf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    cf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    cf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    cf2Var.w = (byte) 1;
                                                }
                                            }
                                            cb2Var3.presentFragment(cf2Var);
                                            break;
                                        } else {
                                            cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = xz6.j(9, "chatMode");
                                        j7.putLong("chat_id", cb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                        cb2Var3.presentFragment(new hw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    if (ve2.R(cb2Var.x0)) {
                        btb btbVar24 = new btb(context2);
                        cb2Var.b0 = btbVar24;
                        btbVar24.o(R.drawable.msg_stats, jh6.L0(2131744467), true);
                        hxb.Q(cb2Var.b0, jwb.M0(false), null, hxb.M(i8));
                        final byte b23 = 6;
                        cb2Var.b0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                            public final /* synthetic */ cb2 b;

                            {
                                this.b = cb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view32) {
                                byte b42 = b23;
                                byte b52 = 4;
                                vs5 vs5Var = null;
                                cb2 cb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cb2Var3.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        zh2 zh2Var = new zh2(bundle);
                                        zh2Var.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var);
                                        break;
                                    case 1:
                                        ya2 ya2Var = cb2Var3.R0;
                                        long j42 = cb2Var3.C0;
                                        if (!cb2Var3.s.g()) {
                                            TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i72 = chatPhoto2.dc_id;
                                                    if (i72 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i72;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, cb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i82 = userProfilePhoto2.dc_id;
                                                    if (i82 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i82;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cb2Var3.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        zh2 zh2Var2 = new zh2(bundle2);
                                        zh2Var2.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var2);
                                        break;
                                    case 3:
                                        cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                                        break;
                                    case 4:
                                        cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                                        break;
                                    case 5:
                                        cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                                        break;
                                    case 6:
                                        cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cb2Var3.C0);
                                        cb2Var3.presentFragment(new eg1(bundle3));
                                        break;
                                    case 8:
                                        cb2Var3.presentFragment(new ec(cb2Var3.C0));
                                        break;
                                    case 9:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                                        break;
                                    case 12:
                                        cb2Var3.o0();
                                        break;
                                    case 13:
                                        cb2Var3.j0();
                                        break;
                                    case 14:
                                        cb2 cb2Var4 = this.b;
                                        ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                                        break;
                                    case 15:
                                        if (am.K1(cb2Var3)) {
                                            pi6 pi6Var = new pi6(4);
                                            pi6Var.m0 = -cb2Var3.w0;
                                            TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                            cb2Var3.presentFragment(pi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j52 = cb2Var3.w0;
                                        btb btbVar72 = cb2Var3.I;
                                        boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.N = new ArrayList();
                                        rb2Var.O = new ArrayList();
                                        rb2Var.Q = new ArrayList();
                                        rb2Var.d0 = true;
                                        rb2Var.g0 = new ArrayList();
                                        rb2Var.p0 = new HashMap();
                                        rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                                        rb2Var.t0 = false;
                                        rb2Var.a0 = j52;
                                        rb2Var.o0 = z72;
                                        TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                                        rb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                rb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                rb2Var.e0(false);
                                            }
                                        }
                                        cb2Var3.presentFragment(rb2Var);
                                        break;
                                    case 17:
                                        long j6 = cb2Var3.w0;
                                        kc2 kc2Var = new kc2(null);
                                        kc2Var.w = new ArrayList();
                                        kc2Var.P = false;
                                        kc2Var.Q = false;
                                        kc2Var.F = j6;
                                        TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        kc2Var.f = M022;
                                        kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                                        kc2Var.h = cb2Var3.y0;
                                        cb2Var3.presentFragment(kc2Var);
                                        break;
                                    case 18:
                                        zq8 zq8Var = new zq8(cb2Var3.w0);
                                        zq8Var.s = new va2(cb2Var3, b52);
                                        cb2Var3.presentFragment(zq8Var);
                                        break;
                                    case 19:
                                        cb2Var3.g0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                                        qh5Var.c = cb2Var3.M0;
                                        qh5Var.m0 = cb2Var3;
                                        cb2Var3.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cb2Var3.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                                        zh2 zh2Var3 = new zh2(bundle4);
                                        zh2Var3.C0(cb2Var3.y0);
                                        cb2Var3.presentFragment(zh2Var3);
                                        break;
                                    case 22:
                                        zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                                        zp6Var.n0(chatFull7, chatFull7.exported_invite);
                                        cb2Var3.presentFragment(zp6Var);
                                        break;
                                    case 23:
                                        if (!ve2.V(cb2Var3.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cb2Var3.w0);
                                            cf2 cf2Var = new cf2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                            cf2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (cf2Var.a == null) {
                                                    cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                                }
                                                cf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    cf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    cf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    cf2Var.w = (byte) 1;
                                                }
                                            }
                                            cb2Var3.presentFragment(cf2Var);
                                            break;
                                        } else {
                                            cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j7 = xz6.j(9, "chatMode");
                                        j7.putLong("chat_id", cb2Var3.w0);
                                        j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                                        cb2Var3.presentFragment(new hw1(j7));
                                        break;
                                }
                            }
                        });
                    }
                    cb2Var.S.addView(cb2Var.P, b1f.o(-1, -2));
                    btbVar = cb2Var.f0;
                    if (btbVar != null) {
                        cb2Var.S.addView(btbVar, b1f.o(-1, -2));
                    }
                    if (!cb2Var.J0 && !cb2Var.x0.gigagroup) {
                        cb2Var.S.addView(cb2Var.Y, b1f.o(-1, -2));
                    }
                    if (!cb2Var.J0) {
                        cb2Var.S.addView(cb2Var.W, b1f.o(-1, -2));
                    }
                    cb2Var.S.addView(cb2Var.X, b1f.o(-1, -2));
                    cb2Var.S.addView(cb2Var.U, b1f.o(-1, -2));
                    btbVar2 = cb2Var.V;
                    if (btbVar2 != null && (chatFull = cb2Var.y0) != null && chatFull.requests_pending > 0) {
                        cb2Var.S.addView(btbVar2, b1f.o(-1, -2));
                    }
                    if (cb2Var.J0) {
                        cb2Var.S.addView(cb2Var.W, b1f.o(-1, -2));
                    }
                    if (!cb2Var.J0 || cb2Var.x0.gigagroup) {
                        i5 = -2;
                        cb2Var.S.addView(cb2Var.Y, b1f.o(-1, -2));
                    } else {
                        i5 = -2;
                    }
                    btbVar3 = cb2Var.b0;
                    if (btbVar3 != null) {
                        cb2Var.S.addView(btbVar3, b1f.o(-1, i5));
                    }
                    btbVar4 = cb2Var.Z;
                    if (btbVar4 != null) {
                        cb2Var.S.addView(btbVar4, b1f.o(-1, i5));
                    }
                    btbVar5 = cb2Var.a0;
                    if (btbVar5 != null) {
                        cb2Var.S.addView(btbVar5, b1f.o(-1, i5));
                    }
                    if (cb2Var.a0 != null && cb2Var.getMessagesController().n4.M2.f() && ve2.V(cb2Var.x0)) {
                        cb2Var.a0.setVisibility(0);
                    }
                    btbVar6 = cb2Var.Z;
                    if (btbVar6 != null) {
                        btb btbVar25 = cb2Var.a0;
                        btbVar6.setNeedDivider(btbVar25 != null && btbVar25.getVisibility() == 0);
                    }
                }
            }
            i4 = 0;
            btbVar15.setVisibility(i4);
            final byte b142 = 21;
            cb2Var.Y.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b142;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            btb btbVar162 = new btb(context2);
            cb2Var.W = btbVar162;
            hxb.Q(btbVar162, jwb.M0(false), null, hxb.M(i8));
            final byte b152 = 22;
            cb2Var.W.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b152;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            btb btbVar172 = new btb(context2);
            cb2Var.P = btbVar172;
            hxb.Q(btbVar172, jwb.M0(false), null, hxb.M(i8));
            final byte b162 = 23;
            cb2Var.P.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b162;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            if (ve2.y(28, cb2Var.x0)) {
            }
            btb btbVar192 = new btb(context2);
            cb2Var.X = btbVar192;
            final byte b182 = 0;
            hxb.Q(btbVar192, jwb.M0(false), null, hxb.M(i8));
            cb2Var.X.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b182;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            btb btbVar202 = new btb(context2);
            cb2Var.U = btbVar202;
            hxb.Q(btbVar202, jwb.M0(false), null, hxb.M(i8));
            final byte b192 = 2;
            cb2Var.U.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b192;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            if (!ve2.V(cb2Var.x0)) {
            }
            btb btbVar222 = new btb(context2);
            cb2Var.a0 = btbVar222;
            btbVar222.o(R.drawable.menu_feature_premium, c0(jh6.L0(2131752440)), false);
            hxb.Q(cb2Var.a0, jwb.M0(false), null, hxb.M(i8));
            final byte b212 = 4;
            cb2Var.a0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b212;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            cb2Var.a0.setVisibility(8);
            if (!ve2.T(cb2Var.x0)) {
            }
            btb btbVar232 = new btb(context2);
            cb2Var.Z = btbVar232;
            btbVar232.o(R.drawable.msg_log, jh6.L0(2131751038), false);
            hxb.Q(cb2Var.Z, jwb.M0(false), null, hxb.M(i8));
            final byte b222 = 5;
            cb2Var.Z.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b222;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M022 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M022;
                            kc2Var.s = ve2.T(M022) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            if (ve2.R(cb2Var.x0)) {
            }
            cb2Var.S.addView(cb2Var.P, b1f.o(-1, -2));
            btbVar = cb2Var.f0;
            if (btbVar != null) {
            }
            if (!cb2Var.J0) {
                cb2Var.S.addView(cb2Var.Y, b1f.o(-1, -2));
            }
            if (!cb2Var.J0) {
            }
            cb2Var.S.addView(cb2Var.X, b1f.o(-1, -2));
            cb2Var.S.addView(cb2Var.U, b1f.o(-1, -2));
            btbVar2 = cb2Var.V;
            if (btbVar2 != null) {
                cb2Var.S.addView(btbVar2, b1f.o(-1, -2));
            }
            if (cb2Var.J0) {
            }
            if (cb2Var.J0) {
            }
            i5 = -2;
            cb2Var.S.addView(cb2Var.Y, b1f.o(-1, -2));
            btbVar3 = cb2Var.b0;
            if (btbVar3 != null) {
            }
            btbVar4 = cb2Var.Z;
            if (btbVar4 != null) {
            }
            btbVar5 = cb2Var.a0;
            if (btbVar5 != null) {
            }
            if (cb2Var.a0 != null) {
                cb2Var.a0.setVisibility(0);
            }
            btbVar6 = cb2Var.Z;
            if (btbVar6 != null) {
            }
        }
        if (cb2Var.D0 != null) {
            btb btbVar26 = new btb(context2);
            cb2Var.l0 = btbVar26;
            pg0 M02 = jwb.M0(false);
            int i9 = jwb.i6;
            hxb.Q(btbVar26, M02, null, hxb.M(i9));
            cb2Var.l0.setPrioritizeTitleOverValue(true);
            cb2Var.S.addView(cb2Var.l0, b1f.o(-1, -2));
            final byte b24 = 7;
            cb2Var.l0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b24;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            cb2Var.x0();
            btb btbVar27 = new btb(context2);
            cb2Var.o0 = btbVar27;
            hxb.Q(btbVar27, jwb.M0(false), null, hxb.M(i9));
            cb2Var.o0.s(c0(jh6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            cb2Var.S.addView(cb2Var.o0, b1f.o(-1, -2));
            cb2Var.o0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b13;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            cb2Var.o0.h(45, cb2Var.E0 == null, false);
            TLRPC.UserFull userFull = cb2Var.E0;
            if (userFull != null) {
                btb btbVar28 = cb2Var.o0;
                if (userFull.starref_program == null) {
                    format = jh6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                btbVar28.w(format, z2);
            }
            if (!cb2Var.getMessagesController().n4.L2.f()) {
                cb2Var.o0.setVisibility(8);
            }
            btb btbVar29 = new btb(context2);
            cb2Var.p0 = btbVar29;
            hxb.Q(btbVar29, jwb.M0(false), null, hxb.M(i9));
            cb2Var.p0.o(R.drawable.msg_log, jh6.L0(2131753079), true);
            cb2Var.S.addView(cb2Var.p0, b1f.o(-1, -2));
            final byte b25 = 9;
            cb2Var.p0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b25;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            btb btbVar30 = new btb(context2);
            cb2Var.q0 = btbVar30;
            hxb.Q(btbVar30, jwb.M0(false), null, hxb.M(i9));
            cb2Var.q0.o(R.drawable.msg_media, jh6.L0(2131753080), true);
            cb2Var.S.addView(cb2Var.q0, b1f.o(-1, -2));
            final byte b26 = 10;
            cb2Var.q0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b26;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            btb btbVar31 = new btb(context2);
            cb2Var.r0 = btbVar31;
            hxb.Q(btbVar31, jwb.M0(false), null, hxb.M(i9));
            cb2Var.r0.o(R.drawable.msg_bot, jh6.L0(2131753088), true);
            cb2Var.S.addView(cb2Var.r0, b1f.o(-1, -2));
            final byte b27 = 11;
            cb2Var.r0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b27;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = cb2Var.x0;
        if (chat4 != null) {
            if (!ve2.N(chat4)) {
                cb2Var.S.setVisibility(8);
                cb2Var.H.setVisibility(8);
            }
            u1Var.addView(new mka(context2), b1f.o(-1, -2));
        } else if (cb2Var.D0 != null) {
            cb2Var.s0 = new rtb(12, cb2Var.resourceProvider, context2);
            String L0 = jh6.L0(2131753030);
            SpannableString valueOf = SpannableString.valueOf(L0);
            int indexOf = L0.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new bb2((byte) 0), indexOf, indexOf + 10, 33);
            }
            cb2Var.s0.setText(valueOf);
            u1Var.addView(cb2Var.s0, b1f.o(-1, -2));
            btb btbVar32 = new btb(context2);
            cb2Var.u0 = btbVar32;
            pg0 M03 = jwb.M0(true);
            dxb M = hxb.M(i);
            int i10 = jwb.i6;
            hxb.Q(btbVar32, M03, M, hxb.M(i10));
            cb2Var.u0.o(R.drawable.menu_factcheck, jh6.L0(2131752904), false);
            btb btbVar33 = cb2Var.u0;
            int i11 = jwb.q6;
            btbVar33.g(i11, i11);
            u1Var.addView(cb2Var.u0, b1f.o(-1, -2));
            final byte b28 = 13;
            cb2Var.u0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b28;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j6 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j6;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j6));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j7 = xz6.j(9, "chatMode");
                            j7.putLong("chat_id", cb2Var3.w0);
                            j7.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j7));
                            break;
                    }
                }
            });
            rtb rtbVar2 = new rtb(12, cb2Var.resourceProvider, context2);
            cb2Var.t0 = rtbVar2;
            rtbVar2.setFixedSize(12);
            u1Var.addView(cb2Var.t0, b1f.o(-1, -2));
            btb btbVar34 = cb2Var.u0;
            TLRPC.UserFull userFull2 = cb2Var.E0;
            btbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            rtb rtbVar3 = cb2Var.t0;
            TLRPC.UserFull userFull3 = cb2Var.E0;
            rtbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = cb2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                cb2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(cb2Var.T, b1f.o(-1, -2));
                yk5 yk5Var = new yk5(context2);
                yk5Var.setText(jh6.L0(2131753099));
                cb2Var.T.addView(yk5Var, b1f.o(-1, -2));
                btb btbVar35 = new btb(context2);
                cb2Var.m0 = btbVar35;
                hxb.Q(btbVar35, jwb.M0(false), null, hxb.M(i10));
                cb2Var.m0.setPrioritizeTitleOverValue(true);
                cb2Var.T.addView(cb2Var.m0, b1f.o(-1, -2));
                final tu0 g = tu0.g(cb2Var.currentAccount);
                final byte b29 = 0;
                cb2Var.m0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: qa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = cb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        byte b30 = b29;
                        tu0 tu0Var = g;
                        cb2 cb2Var3 = this.b;
                        switch (b30) {
                            case 0:
                                long j6 = cb2Var3.C0;
                                if (tu0Var.h(j6, false) != null) {
                                    cb2Var3.presentFragment(new ju0(1, j6));
                                    break;
                                }
                                break;
                            default:
                                long j7 = cb2Var3.C0;
                                if (tu0Var.h(j7, false) != null) {
                                    cb2Var3.presentFragment(new ju0(0, j7));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) am.p0((int) d, 0));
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
                            cb2Var.m0.s(jh6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i3 = i10;
                    charSequence = "";
                    cb2Var.m0.s(jh6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new sg6(am.M(30.0f), cb2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    cb2Var.m0.s(jh6.L0(2131753097), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i3 = i10;
                    charSequence = "";
                }
                cb2Var.m0.setVisibility(g.b(j6) ? 0 : 8);
                btb btbVar36 = new btb(context2);
                cb2Var.n0 = btbVar36;
                hxb.Q(btbVar36, jwb.M0(false), null, hxb.M(i3));
                final byte b30 = 1;
                cb2Var.n0.setPrioritizeTitleOverValue(true);
                cb2Var.T.addView(cb2Var.n0, b1f.o(-1, -2));
                cb2Var.n0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: qa2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = cb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        byte b302 = b30;
                        tu0 tu0Var = g;
                        cb2 cb2Var3 = this.b;
                        switch (b302) {
                            case 0:
                                long j62 = cb2Var3.C0;
                                if (tu0Var.h(j62, false) != null) {
                                    cb2Var3.presentFragment(new ju0(1, j62));
                                    break;
                                }
                                break;
                            default:
                                long j7 = cb2Var3.C0;
                                if (tu0Var.h(j7, false) != null) {
                                    cb2Var3.presentFragment(new ju0(0, j7));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j6, false) != null) {
                    btb btbVar37 = cb2Var.n0;
                    String L02 = jh6.L0(2131753098);
                    if (g.c(j6).amount <= 0) {
                        c1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        c1 = t7b.c1(false, TextUtils.concat("XTR", t7b.J0(g.c(j6), 0.85f, ' ')), 0.85f, null);
                    }
                    btbVar37.s(L02, c1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new sg6(am.M(30.0f), cb2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    cb2Var.n0.s(jh6.L0(2131753098), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                cb2Var.n0.setVisibility(g.a(j6) ? 0 : 8);
                rtb rtbVar4 = new rtb(12, cb2Var.getResourceProvider(), context2);
                rtbVar4.setFixedSize(12);
                rtbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(rtbVar4, b1f.o(-1, 12));
                cb2Var.T.setVisibility((cb2Var.n0.getVisibility() == 0 || cb2Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = cb2Var.x0;
        if ((chat5 == null || !chat5.creator) && !((user = cb2Var.D0) != null && user.bot && user.bot_can_edit)) {
            cb2Var2 = cb2Var;
        } else {
            if (chat5 != null) {
                j2 = chat5.linked_community_id;
                j3 = -chat5.id;
            } else {
                TLRPC.User user3 = cb2Var.D0;
                j2 = user3.linked_community_id;
                j3 = user3.id;
            }
            final long j7 = j2;
            final boolean z9 = cb2Var.D0 != null;
            if (j7 != 0) {
                yp2 yp2Var = new yp2(context2, cb2Var.resourceProvider);
                cb2Var.h0 = yp2Var;
                yp2Var.a(cb2Var.currentAccount, cb2Var.getMessagesController().M0(Long.valueOf(j7)));
                yp2 yp2Var2 = cb2Var.h0;
                final byte b31 = 0;
                pg0 M04 = jwb.M0(false);
                int i13 = jwb.i6;
                hxb.Q(yp2Var2, M04, null, hxb.M(i13));
                cb2Var.h0.setOnClickListener(new View.OnClickListener(cb2Var) { // from class: ra2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = cb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (b31) {
                            case 0:
                                cb2 cb2Var3 = this.b;
                                li7 messagesController = cb2Var3.getMessagesController();
                                long j8 = j7;
                                if (!ve2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    cb2Var3.showDialog(new wq2(cb2Var3, j8, null, null));
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new wp2(xz6.k(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new pp2(xz6.k(j7, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(cb2Var.h0, b1f.o(-1, -2));
                btb btbVar38 = new btb(context2);
                cb2Var.j0 = btbVar38;
                btbVar38.o(R.drawable.outline_community_remove_24, jh6.L0(z9 ? 2131751843 : cb2Var.J0 ? 2131751842 : 2131751841), false);
                btb btbVar39 = cb2Var.j0;
                int i14 = jwb.p7;
                btbVar39.g(i14, i14);
                hxb.Q(cb2Var.j0, jwb.M0(false), null, hxb.M(i13));
                cb2Var2 = cb2Var;
                cb2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: sa2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        String M05 = jh6.M0(2131751874, null);
                        cb2 cb2Var3 = cb2.this;
                        ck.s0(cb2Var3, M05, jh6.M0(z9 ? 2131751876 : cb2Var3.J0 ? 2131751875 : 2131751873, null), jh6.M0(2131745979, null), true, new e40(cb2Var3, j3, j7, (byte) 2));
                    }
                });
                u1Var.addView(cb2Var2.j0, b1f.o(-1, -2));
                rtb rtbVar5 = new rtb(12, cb2Var2.getResourceProvider(), context2);
                cb2Var2.k0 = rtbVar5;
                rtbVar5.setFixedSize(14);
                cb2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(cb2Var2.k0, b1f.o(-1, 14));
            } else {
                cb2Var2 = cb2Var;
                btb btbVar40 = new btb(context2);
                cb2Var2.g0 = btbVar40;
                btbVar40.g(jwb.v6, jwb.u6);
                hxb.V(cb2Var2.g0.getTextView(), jwb.Xl);
                hxb.Q(cb2Var2.g0, jwb.M0(false), null, hxb.M(jwb.i6));
                cb2Var2.g0.o(R.drawable.msg_groups, jh6.L0(z9 ? 2131751940 : cb2Var2.J0 ? 2131751938 : 2131751935), false);
                final byte b32 = 1;
                cb2Var2.g0.setOnClickListener(new View.OnClickListener(cb2Var2) { // from class: ra2
                    public final /* synthetic */ cb2 b;

                    {
                        this.b = cb2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (b32) {
                            case 0:
                                cb2 cb2Var3 = this.b;
                                li7 messagesController = cb2Var3.getMessagesController();
                                long j8 = j3;
                                if (!ve2.N(messagesController.M0(Long.valueOf(j8)))) {
                                    cb2Var3.showDialog(new wq2(cb2Var3, j8, null, null));
                                    break;
                                } else {
                                    cb2Var3.presentFragment(new wp2(xz6.k(j8, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new pp2(xz6.k(j3, "dialog_id")));
                                break;
                        }
                    }
                });
                rtb rtbVar6 = new rtb(12, cb2Var2.resourceProvider, context2);
                cb2Var2.i0 = rtbVar6;
                rtbVar6.setText(jh6.L0(z9 ? 2131751939 : cb2Var2.J0 ? 2131751937 : 2131751934));
                u1Var.addView(cb2Var2.g0, b1f.o(-1, -2));
                u1Var.addView(cb2Var2.i0, b1f.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = cb2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            cb2Var2.d0 = frameLayout3;
            u1Var.addView(frameLayout3, b1f.o(-1, -2));
            avb avbVar = new avb(context2);
            cb2Var2.e0 = avbVar;
            hxb.X(avbVar.getTextView(), jwb.p7, null);
            hxb.Q(cb2Var2.e0, jwb.M0(false), null, hxb.M(jwb.i6));
            if (cb2Var2.D0 != null) {
                cb2Var2.e0.b(jh6.L0(2131751525), false);
            } else {
                boolean z10 = cb2Var2.J0;
                avb avbVar2 = cb2Var2.e0;
                if (z10) {
                    avbVar2.b(jh6.L0(2131752390), false);
                } else {
                    avbVar2.b(jh6.L0(2131751531), false);
                }
            }
            cb2Var2.d0.addView(cb2Var2.e0, b1f.c(-2.0f, -1));
            final byte b33 = 14;
            cb2Var2.e0.setOnClickListener(new View.OnClickListener(cb2Var2) { // from class: pa2
                public final /* synthetic */ cb2 b;

                {
                    this.b = cb2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    byte b42 = b33;
                    byte b52 = 4;
                    vs5 vs5Var = null;
                    cb2 cb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cb2Var3.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            zh2 zh2Var = new zh2(bundle);
                            zh2Var.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var);
                            break;
                        case 1:
                            ya2 ya2Var = cb2Var3.R0;
                            long j42 = cb2Var3.C0;
                            if (!cb2Var3.s.g()) {
                                TLRPC.User X1 = j42 == 0 ? null : cb2Var3.getMessagesController().X1(Long.valueOf(j42));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = cb2Var3.getMessagesController().M0(Long.valueOf(cb2Var3.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i72 = chatPhoto2.dc_id;
                                        if (i72 != 0) {
                                            chatPhoto2.photo_big.dc_id = i72;
                                        }
                                        TLRPC.ChatFull chatFull4 = cb2Var3.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vs5Var = vs5.j(cb2Var3.y0.chat_photo.video_sizes.get(0), cb2Var3.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, vs5Var, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, cb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i82 = userProfilePhoto2.dc_id;
                                        if (i82 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i82;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ya2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cb2Var3.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            zh2 zh2Var2 = new zh2(bundle2);
                            zh2Var2.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var2);
                            break;
                        case 3:
                            cb2Var3.presentFragment(new zv0(cb2Var3.w0));
                            break;
                        case 4:
                            cb2Var3.presentFragment(new wh1(-cb2Var3.w0));
                            break;
                        case 5:
                            cb2Var3.presentFragment(new fh1(cb2Var3.x0));
                            break;
                        case 6:
                            cb2Var3.presentFragment(cab.f0(cb2Var3.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cb2Var3.C0);
                            cb2Var3.presentFragment(new eg1(bundle3));
                            break;
                        case 8:
                            cb2Var3.presentFragment(new ec(cb2Var3.C0));
                            break;
                        case 9:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view32.getContext(), "https://t.me/BotFather?start=" + cb2.f0(cb2Var3.D0));
                            break;
                        case 12:
                            cb2Var3.o0();
                            break;
                        case 13:
                            cb2Var3.j0();
                            break;
                        case 14:
                            cb2 cb2Var4 = this.b;
                            ck.r(cb2Var4, false, cb2Var4.x0, null, false, true, true, false, new va2(cb2Var4, (byte) 7));
                            break;
                        case 15:
                            if (am.K1(cb2Var3)) {
                                pi6 pi6Var = new pi6(4);
                                pi6Var.m0 = -cb2Var3.w0;
                                TLRPC.ChatFull chatFull5 = cb2Var3.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        pi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                pi6Var.M0 = new va2(cb2Var3, (byte) 6);
                                cb2Var3.presentFragment(pi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j52 = cb2Var3.w0;
                            btb btbVar72 = cb2Var3.I;
                            boolean z72 = btbVar72 != null && btbVar72.getVisibility() == 0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.N = new ArrayList();
                            rb2Var.O = new ArrayList();
                            rb2Var.Q = new ArrayList();
                            rb2Var.d0 = true;
                            rb2Var.g0 = new ArrayList();
                            rb2Var.p0 = new HashMap();
                            rb2Var.r0 = new eb2(rb2Var, (byte) 5);
                            rb2Var.t0 = false;
                            rb2Var.a0 = j52;
                            rb2Var.o0 = z72;
                            TLRPC.ChatFull chatFull6 = cb2Var3.y0;
                            rb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    rb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    rb2Var.e0(false);
                                }
                            }
                            cb2Var3.presentFragment(rb2Var);
                            break;
                        case 17:
                            long j62 = cb2Var3.w0;
                            kc2 kc2Var = new kc2(null);
                            kc2Var.w = new ArrayList();
                            kc2Var.P = false;
                            kc2Var.Q = false;
                            kc2Var.F = j62;
                            TLRPC.Chat M0222 = kc2Var.getMessagesController().M0(Long.valueOf(j62));
                            kc2Var.f = M0222;
                            kc2Var.s = ve2.T(M0222) && !kc2Var.f.megagroup;
                            kc2Var.h = cb2Var3.y0;
                            cb2Var3.presentFragment(kc2Var);
                            break;
                        case 18:
                            zq8 zq8Var = new zq8(cb2Var3.w0);
                            zq8Var.s = new va2(cb2Var3, b52);
                            cb2Var3.presentFragment(zq8Var);
                            break;
                        case 19:
                            cb2Var3.g0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-cb2Var3.x0.id);
                            qh5Var.c = cb2Var3.M0;
                            qh5Var.m0 = cb2Var3;
                            cb2Var3.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cb2Var3.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cb2Var3.J0 || cb2Var3.x0.gigagroup) || ve2.Y(cb2Var3.x0)) ? 3 : 0);
                            zh2 zh2Var3 = new zh2(bundle4);
                            zh2Var3.C0(cb2Var3.y0);
                            cb2Var3.presentFragment(zh2Var3);
                            break;
                        case 22:
                            zp6 zp6Var = new zp6(cb2Var3.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cb2Var3.y0;
                            zp6Var.n0(chatFull7, chatFull7.exported_invite);
                            cb2Var3.presentFragment(zp6Var);
                            break;
                        case 23:
                            if (!ve2.V(cb2Var3.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cb2Var3.w0);
                                cf2 cf2Var = new cf2(bundle5);
                                TLRPC.ChatFull chatFull8 = cb2Var3.y0;
                                cf2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (cf2Var.a == null) {
                                        cf2Var.a = cf2Var.getMessagesController().M0(Long.valueOf(cf2Var.c));
                                    }
                                    cf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        cf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        cf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                cf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        cf2Var.w = (byte) 1;
                                    }
                                }
                                cb2Var3.presentFragment(cf2Var);
                                break;
                            } else {
                                cb2Var3.presentFragment(new oa2(cb2Var3.w0, cb2Var3.y0));
                                break;
                            }
                        default:
                            Bundle j72 = xz6.j(9, "chatMode");
                            j72.putLong("chat_id", cb2Var3.w0);
                            j72.putLong("welcome_messages_chat_id", cb2Var3.w0);
                            cb2Var3.presentFragment(new hw1(j72));
                            break;
                    }
                }
            });
            u1Var.addView(new mka(context2), b1f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        cb2Var2.c = undoView;
        rz0Var.addView(undoView, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        vw3 vw3Var5 = cb2Var2.w;
        TLRPC.User user4 = cb2Var2.D0;
        vw3Var5.setText(ay3.l(user4 != null ? px2.p(user4) : cb2Var2.x0.title, cb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        vw3 vw3Var6 = cb2Var2.w;
        vw3Var6.setSelection(vw3Var6.p());
        TLRPC.ChatFull chatFull4 = cb2Var2.y0;
        if (chatFull4 != null) {
            cb2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = cb2Var2.E0;
            if (userFull4 != null) {
                cb2Var2.F.setText(userFull4.about);
            }
        }
        cb2Var2.q0();
        cb2Var2.v0(true, false);
        return cb2Var2.fragmentView;
    }

    public final boolean d0(boolean z) {
        vw3 vw3Var;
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
            vw3 vw3Var2 = this.w;
            if ((vw3Var2 != null && !this.D0.first_name.equals(vw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = jh6.M0(2131743300, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131752958, null);
                    alertDialog$Builder.j(jh6.M0(2131754201, null), new va2(this, b2));
                    alertDialog$Builder.g(jh6.M0(2131747238, null), new va2(this, b));
                    showDialog(ceVar);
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
        if ((chatFull != null && ve2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((vw3Var = this.w) != null && !this.x0.title.equals(vw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = jh6.M0(2131743300, "UserRestrictionsApplyChanges");
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M02;
                if (this.J0) {
                    ceVar2.U = jh6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    ceVar2.U = jh6.M0(2131749131, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(jh6.M0(2131754201, "ApplyTheme"), new va2(this, (byte) 2));
                alertDialog$Builder2.g(jh6.M0(2131747238, "PassportDiscard"), new va2(this, (byte) 3));
                showDialog(ceVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().n4.y1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        btb btbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = ru7.V;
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
                        btbVar = this.R;
                        if (btbVar != null) {
                            btbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    btbVar = this.R;
                    if (btbVar != null) {
                    }
                }
                if (ve2.T(this.x0) && !this.y0.hidden_prehistory) {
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
        if (i == ru7.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                btb btbVar2 = this.R;
                if (btbVar2 != null) {
                    btbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = li7.w5;
            if ((intValue & 2) != 0) {
                q0();
            }
            if ((intValue & 1) != 0) {
                x0();
                return;
            }
            return;
        }
        if (i == ru7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            iq5 iq5Var = this.parentLayout;
            if (iq5Var == null || iq5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == ru7.c5) {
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
        if (i != ru7.F3) {
            if (i == ru7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    s0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == ru7.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == ru7.A1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    iq5 iq5Var2 = this.parentLayout;
                    if (iq5Var2 == null || iq5Var2.getLastFragment() != this) {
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
                this.n0.w(t7b.c1(false, TextUtils.concat("XTR", t7b.I0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                btb btbVar3 = this.l0;
                if (btbVar3 != null) {
                    btbVar3.setNeedDivider(g.a(j) || g.b(j));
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
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) am.p0((int) d, 0));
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
                btb btbVar4 = this.l0;
                if (btbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    btbVar4.setNeedDivider(z2);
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

    @Override // kt5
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
            ca7 ca7Var = (ca7) j10.g(1, arrayList);
            str = !TextUtils.isEmpty(ca7Var.z) ? ca7Var.z.toString() : !TextUtils.isEmpty(ca7Var.v) ? ca7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = jh6.M0(2131742369, null);
        }
        this.f0.u(jh6.M0(2131742375, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void g0() {
        fj1 fj1Var = new fj1(-this.x0.id);
        fj1Var.m0 = this;
        presentFragment(fj1Var);
        li7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", li7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override // kt5
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override // kt5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final c6a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        za2 za2Var = this.c0;
        int i = jwb.i6;
        arrayList.add(new jxb(za2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.c0, 4, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.u6));
        arrayList.add(new jxb(this.c0, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.v6));
        arrayList.add(new jxb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        btb btbVar = this.V;
        if (btbVar != null) {
            arrayList.add(new jxb(btbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        arrayList.add(new jxb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = jwb.d6;
        arrayList.add(new jxb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.e0, 4, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        btb btbVar2 = this.L;
        if (btbVar2 != null) {
            arrayList.add(new jxb(btbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        btb btbVar3 = this.b0;
        if (btbVar3 != null) {
            arrayList.add(new jxb(btbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        return arrayList;
    }

    public final void h0(ce ceVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, fi1 fi1Var) {
        ceVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        da6 da6Var = new da6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        da6Var.m1(fi1Var);
        da6Var.l1(tL_premium_boostsStatus, true);
        da6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            da6Var.H2 = new gz1(this, M0, (byte) 25);
        }
        showDialog(da6Var);
    }

    public final void i0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            m41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? am.V2(jh6.G(getMessagesController().n4.y1.f(), "ChannelTopicsForbidden", new Object[0])) : am.V2(jh6.M0(2131752240, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        r54 r54Var = new r54(null);
        r54Var.a = j;
        r54Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        zp0 zp0Var = new zp0(this, view, (byte) 1);
        r54Var.c = z;
        r54Var.d = z2;
        r54Var.e = z3;
        r54Var.h = zp0Var;
        presentFragment(r54Var);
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
        Bundle j = ah4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        am3 am3Var = new am3(j);
        am3Var.setCurrentAccount(i);
        am3Var.E2 = new zf(am3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(am3Var);
    }

    public final void k0(long j, long j2) {
        li7.s1(this.currentAccount).Z2(j, j2, true, false, new ia2(this, (byte) 1));
    }

    public final /* synthetic */ void l0() {
        this.P0 = true;
        ru7 f = ru7.f(this.currentAccount);
        int i = li7.w5;
        f.k(2, 2);
    }

    public final /* synthetic */ void m0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            li7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ua2(this, (byte) 2));
        }
        t0(false, true);
        uc0 uc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        uc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void n0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ua2(this, (byte) 0));
    }

    public final void o0() {
        this.s.n(this.v0 != null, new wa2(this, (byte) 0), new o1(this, (byte) 18), 0);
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
        vw3 vw3Var = this.w;
        if (vw3Var == null || !vw3Var.e) {
            return d0(z);
        }
        if (!z) {
            return false;
        }
        vw3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().n4.y1.f()) goto L44;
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
                TLRPC.User j0 = zk7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList M0 = zk7.a0(this.currentAccount).M0(hashSet);
                        if (!M0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) M0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            zc0 zc0Var = this.r;
            if (chat == null) {
            }
            lt5 lt5Var = this.s;
            lt5Var.a = this;
            lt5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, ru7.A1);
            getNotificationCenter().b(this, ru7.d1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M02;
        if (M02 == null) {
            TLRPC.Chat Q = zk7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = zk7.a0(this.currentAccount).F0(this.w0, ve2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        zc0 zc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            zc0Var2.j(5L, this.x0.title, null, null);
            this.J0 = ve2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, ru7.V);
                getNotificationCenter().b(this, ru7.w5);
                getNotificationCenter().b(this, ru7.c5);
                getNotificationCenter().b(this, ru7.P3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, ru7.V);
            getNotificationCenter().b(this, ru7.w5);
            getNotificationCenter().b(this, ru7.c5);
            getNotificationCenter().b(this, ru7.P3);
        } else {
            zc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, ru7.G0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, ru7.F3);
            }
        }
        lt5 lt5Var2 = this.s;
        lt5Var2.a = this;
        lt5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ru7.A1);
        getNotificationCenter().b(this, ru7.d1);
        if (this.y0 != null) {
            n0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lt5 lt5Var = this.s;
        if (lt5Var != null) {
            lt5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ru7.V);
            getNotificationCenter().n(this, ru7.w5);
            getNotificationCenter().n(this, ru7.c5);
            getNotificationCenter().n(this, ru7.P3);
        } else {
            getNotificationCenter().n(this, ru7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ru7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ru7.A1);
        getNotificationCenter().n(this, ru7.d1);
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.q();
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
            ((pm) obj).n(null);
        }
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.u();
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
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.v();
            this.w.getEditText().requestFocus();
        }
        u0();
        am.Y2(getParentActivity(), this.classGuid);
        v0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                hxb.l(editTextBoldCursor, 30, jwb.G6, null);
            }
            uc0 uc0Var = this.e;
            if (uc0Var != null) {
                uc0Var.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        vw3 vw3Var;
        String str;
        String str2;
        if (this.O0 || (vw3Var = this.w) == null) {
            return;
        }
        if (vw3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            am.C3(this.w);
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
            this.b = new ce(3, null, getParentActivity());
            this.b.setOnCancelListener(new pu0(this, getConnectionsManager().sendRequest(setbotinfo, new jm(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        if (!ve2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new va2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && ve2.T(this.x0)) {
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
            ce ceVar = new ce(3, null, getParentActivity());
            this.b = ceVar;
            ceVar.setOnCancelListener(new lt0(this, (byte) 6));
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
            li7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zb5(messagesController, chatFull3, obj, b), 64);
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
                    if ((fragmentStack.get(i) instanceof hw1) && ((hw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).Z(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        iq5 parentLayout = getParentLayout();
                        HashSet hashSet = z7c.s1;
                        ((ActionBarLayout) parentLayout).b(i, z7c.G0(getMessagesController(), getMessagesStorage(), bundle));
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
        vs5 m;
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
                m = vs5.m(this.currentAccount, 1, X1);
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
                m = vs5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, jh6.M0(2131752172, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, jh6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new z99(R.raw.camera_outline, am.M(50.0f), am.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-am.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().s();
        }
        if (this.a0 != null && getMessagesController().n4.M2.f && ve2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        pm m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !ve2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && ve2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(djc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = pm.l(djc.t0, pm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? pm.m(djc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, pm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = rx6.d0(djc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            pm l = pm.l(djc.t0, pm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.M2.f && ve2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        lt5 lt5Var = this.s;
        if (lt5Var != null) {
            lt5Var.f = bundle.getString("path");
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
            btb btbVar = this.o0;
            if (btbVar != null) {
                btbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? jh6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            btb btbVar2 = this.u0;
            if (btbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                btbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            rtb rtbVar = this.t0;
            if (rtbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                rtbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        lt5 lt5Var = this.s;
        if (lt5Var != null && (str = lt5Var.f) != null) {
            bundle.putString("path", str);
        }
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            String obj = vw3Var.getText().toString();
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<k91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<k91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 16, (Object) this, z));
        this.h.start();
    }

    public final void u0() {
        btb btbVar;
        btb btbVar2;
        mb8 mb8Var;
        int w0;
        ArrayList<Integer> arrayList;
        va8 va8Var = this.M;
        if (va8Var != null) {
            TLRPC.Chat chat = this.x0;
            btb btbVar3 = this.O;
            boolean z = (btbVar3 != null && btbVar3.getVisibility() == 0) || ((btbVar = this.R) != null && btbVar.getVisibility() == 0) || ((ve2.n0(this.x0) && ve2.N(this.x0)) || ((btbVar2 = this.N) != null && btbVar2.getVisibility() == 0));
            Paint paint = va8Var.n;
            int i = va8Var.a;
            ewb ewbVar = va8Var.d;
            if (chat != null) {
                va8Var.w = z;
                va8Var.r = new ysb(ay3.m(chat.title, jwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, am.o());
                mb8 mb8Var2 = va8Var.x;
                if (mb8Var2 != null) {
                    mb8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = mb8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    mb8Var = new mb8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    va8Var.x = mb8Var;
                } else {
                    if (ve2.I(chat) >= 0) {
                        mb8 c = mb8.c(i, ve2.I(chat));
                        c.a = am.M(11.0f);
                        c.d();
                        mb8Var = c;
                    } else {
                        mb8Var = null;
                    }
                    va8Var.x = mb8Var;
                }
                if (mb8Var != null) {
                    mb8Var.e(va8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    va8Var.r.m(i4);
                    paint.setColor(jwb.r1(0.1f, i4));
                    mb8 mb8Var3 = new mb8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    mb8Var3.a = am.M(11.0f);
                    mb8Var3.d();
                    va8Var.y = mb8Var3;
                    mb8Var3.e(va8Var);
                    return;
                }
                int F = ve2.F(chat);
                if (F < 7) {
                    int i5 = jwb.r8[F];
                    va8Var.s = i5;
                    w0 = jwb.w0(i5, ewbVar);
                } else {
                    bi7 bi7Var = li7.s1(djc.t0).H3;
                    ai7 d = bi7Var != null ? bi7Var.d(F) : null;
                    if (d != null) {
                        va8Var.s = -1;
                        w0 = d.f();
                    } else {
                        int i6 = jwb.r8[0];
                        va8Var.s = i6;
                        w0 = jwb.w0(i6, ewbVar);
                    }
                }
                va8Var.r.m(w0);
                paint.setColor(jwb.r1(0.1f, w0));
                mb8 a = mb8.a(i, F);
                a.a = am.M(11.0f);
                a.d();
                va8Var.y = a;
                a.e(va8Var);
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
        btb btbVar;
        btb btbVar2;
        btb btbVar3;
        btb btbVar4;
        String str3;
        int i7;
        btb btbVar5;
        btb btbVar6;
        btb btbVar7;
        btb btbVar8;
        btb btbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ve2.t0(this.x0);
        rtb rtbVar = this.Q;
        if (rtbVar != null) {
            rtbVar.setVisibility((this.J != null || ((btbVar7 = this.K) != null && btbVar7.getVisibility() == 0) || (((btbVar8 = this.O) != null && btbVar8.getVisibility() == 0) || ((btbVar9 = this.I) != null && btbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        btb btbVar10 = this.Z;
        if (btbVar10 != null) {
            btbVar10.setVisibility(ve2.T(this.x0) ? 0 : 8);
        }
        btb btbVar11 = this.K;
        if (btbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                btbVar11.setVisibility(8);
            } else {
                btbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(jh6.M0(2131751348, "Discussion"), jh6.M0(2131751340, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ve2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        btb btbVar12 = this.K;
                        if (isEmpty) {
                            btbVar12.u(jh6.M0(2131751348, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            btbVar12.u(jh6.M0(2131751348, "Discussion"), j10.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = ve2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        btb btbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = jh6.M0(2131748610, "LinkedChannel");
                            String str4 = M03.title;
                            btb btbVar14 = this.R;
                            btbVar13.u(M04, str4, false, R.drawable.msg_channel, btbVar14 != null && btbVar14.getVisibility() == 0);
                        } else {
                            String M05 = jh6.M0(2131748610, "LinkedChannel");
                            String i8 = j10.i("@", K2);
                            btb btbVar15 = this.R;
                            btbVar13.u(M05, i8, false, R.drawable.msg_channel, btbVar15 != null && btbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        btb btbVar16 = this.I;
        if (btbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                btbVar16.setVisibility(8);
            } else {
                btbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                btb btbVar17 = this.I;
                if (z4) {
                    btbVar17.q(jh6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    btbVar17.q(jh6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743494;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743495;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743498;
                    }
                    M0 = jh6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743493;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743496;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743497;
                    }
                    M0 = jh6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                btb btbVar18 = this.J;
                if (z6) {
                    String M06 = jh6.M0(2131752236, "ChannelType");
                    btb btbVar19 = this.O;
                    btbVar18.u(M06, str5, false, R.drawable.msg_channel, (btbVar19 != null && btbVar19.getVisibility() == 0) || ((btbVar3 = this.K) != null && btbVar3.getVisibility() == 0) || ((btbVar4 = this.R) != null && btbVar4.getVisibility() == 0));
                } else {
                    String M07 = jh6.M0(2131749122, "GroupType");
                    btb btbVar20 = this.O;
                    btbVar18.u(M07, str5, false, R.drawable.msg_groups, (btbVar20 != null && btbVar20.getVisibility() == 0) || ((btbVar = this.K) != null && btbVar.getVisibility() == 0) || ((btbVar2 = this.R) != null && btbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? jh6.M0(2131743503, "TypeLocationGroupEdit") : String.format(j10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), ve2.K(this.x0, false));
                btb btbVar21 = this.J;
                String M09 = jh6.M0(2131743504, "TypeLocationGroup");
                btb btbVar22 = this.O;
                btbVar21.u(M09, M08, false, R.drawable.msg_channel, (btbVar22 != null && btbVar22.getVisibility() == 0) || ((btbVar5 = this.K) != null && btbVar5.getVisibility() == 0) || ((btbVar6 = this.R) != null && btbVar6.getVisibility() == 0));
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
            this.O.u(jh6.M0(2131752188, "ChatHistoryShort"), jh6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                int i9 = 0;
                boolean z8 = false;
                while (i9 < this.G.getChildCount()) {
                    LinearLayout linearLayout = this.G;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i9));
                    } else if (linearLayout.getChildAt(i9) == this.O) {
                        z8 = true;
                    }
                    i9++;
                    z8 = z8;
                }
                int i10 = 0;
                boolean z9 = false;
                while (i10 < this.x.getChildCount()) {
                    u1 u1Var = this.x;
                    if (z9) {
                        arrayList.add(u1Var.getChildAt(i10));
                    } else if (u1Var.getChildAt(i10) == this.G) {
                        z9 = true;
                    }
                    i10++;
                    z9 = z9;
                }
                if (this.O.getVisibility() != 0) {
                    this.O.setAlpha(0.0f);
                    this.O.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.O.setVisibility(0);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((View) arrayList.get(i11)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                }
                btb btbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(btbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new el(this, arrayList, (byte) 9));
                    this.T0.addListener(new mx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(r63.h);
                    this.T0.start();
                } else {
                    btbVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.O.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.O.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.O.setVisibility(z7 ? 0 : 8);
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ((View) arrayList.get(i12)).setTranslationY(0.0f);
                    }
                    this.T0 = null;
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                btb btbVar24 = this.V;
                if (btbVar24 != null) {
                    if (btbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, b1f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || ve2.Y(this.x0)) {
                    boolean T = ve2.T(this.x0);
                    btb btbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = jh6.M0(2131752343, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        btbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = jh6.M0(2131752343, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        btbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || ve2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = zh2.p0(tL_chatBannedRights) + i14;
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
                            i3 = i13;
                        } else {
                            i2 = i13;
                            i3 = i2;
                        }
                        btb btbVar26 = this.Y;
                        String M012 = jh6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        btbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        btb btbVar27 = this.Y;
                        CharSequence M013 = jh6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        btb btbVar28 = this.Z;
                        btbVar27.u(M013, format, false, R.drawable.msg_user_remove, (btbVar28 == null || btbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    btb btbVar29 = this.V;
                    if (btbVar29 != null) {
                        CharSequence M014 = jh6.M0(2131748362, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        btb btbVar30 = this.Z;
                        btbVar29.u(M014, format2, false, R.drawable.msg_requests, (btbVar30 == null || btbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    btb btbVar31 = this.U;
                    String M015 = jh6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    btbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    btb btbVar32 = this.Y;
                    CharSequence M016 = jh6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    btb btbVar33 = this.Z;
                    btbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (btbVar33 == null || btbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                btb btbVar34 = this.X;
                String M017 = jh6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = ve2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i15);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                btbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || ve2.Y(this.x0)) {
                    btb btbVar35 = this.U;
                    String M018 = jh6.M0(2131752343, "ChannelMembers");
                    btb btbVar36 = this.Z;
                    btbVar35.o(R.drawable.msg_groups, M018, btbVar36 != null && btbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    btb btbVar37 = this.Y;
                    if (z10) {
                        String M019 = jh6.M0(2131752421, null);
                        btb btbVar38 = this.Z;
                        btbVar37.o(R.drawable.msg_chats_remove, M019, btbVar38 != null && btbVar38.getVisibility() == 0);
                    } else {
                        btbVar37.o(R.drawable.msg_permissions, jh6.M0(2131752297, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, jh6.M0(2131752249, "ChannelSubscribers"), true);
                    btb btbVar39 = this.Y;
                    String M020 = jh6.M0(2131752421, null);
                    btb btbVar40 = this.Z;
                    btbVar39.o(R.drawable.msg_chats_remove, M020, btbVar40 != null && btbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, jh6.M0(2131752486, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(ve2.w(1, this.x0) ? i : 8);
            y0(z3);
            if (this.y0 == null || !ve2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                btb btbVar41 = this.W;
                if (i17 > 0) {
                    btbVar41.u(jh6.M0(2131748870, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    btbVar41.u(jh6.M0(2131748870, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            z0(null);
        }
    }

    public final void w0(boolean z) {
        am3 am3Var;
        sk3 sk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof hw1) {
                    hw1 hw1Var = (hw1) fragmentStack.get(i);
                    if (hw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(hw1Var, false);
                        hw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, hw1Var)) {
                            ru7.e().j(hw1Var.ja);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new z7c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof z7c)) {
                    z7c z7cVar = (z7c) fragmentStack.get(i);
                    if (z7cVar.f() != null && z7cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(z7cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof am3) && (am3Var = (am3) fragmentStack.get(i)) != null && (sk3Var = am3Var.H3) != null && sk3Var.c()) {
                    am3Var.H3.a();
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
            this.l0.u(jh6.M0(2131752980, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(jh6.M0(2131752979, null), jh6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // kt5
    public final boolean y() {
        return false;
    }

    public final void y0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ve2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = jh6.M0(2131746037, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(jh6.M0(2131746045, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? jh6.M0(2131746037, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? jh6.M0(2131746037, null) : jh6.a0(null, null, 2131746042, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = jh6.M0(2131746044, null);
        }
        str = str2;
        this.P.u(jh6.M0(2131746045, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void z0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(jh6.M0(2131746754, null), jh6.M0(2131746744, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(jh6.M0(2131746754, null), t7b.c1(false, jh6.a0(null, null, 2131746728, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // kt5
    public final void U() {
    }
}
