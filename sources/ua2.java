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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ua2 extends e implements as5, nt7 {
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
    public mja H;
    public boolean H0;
    public dsb I;
    public boolean I0;
    public dsb J;
    public boolean J0;
    public dsb K;
    public boolean K0;
    public dsb L;
    public TLRPC.ChatReactions L0;
    public s98 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public dsb N;
    public boolean N0;
    public dsb O;
    public boolean O0;
    public dsb P;
    public boolean P0;
    public tsb Q;
    public final ArrayList Q0;
    public dsb R;
    public final ra2 R0;
    public LinearLayout S;
    public u89 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public dsb U;
    public dsb V;
    public dsb W;
    public dsb X;
    public dsb Y;
    public dsb Z;
    public qsa a;
    public dsb a0;
    public qd b;
    public dsb b0;
    public UndoView c;
    public sa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public kc0 e;
    public bub e0;
    public z81 f;
    public dsb f0;
    public dsb g0;
    public AnimatorSet h;
    public qp2 h0;
    public tsb i0;
    public dsb j0;
    public tsb k0;
    public dsb l0;
    public dsb m0;
    public RadialProgressView n;
    public dsb n0;
    public dsb o0;
    public dsb p0;
    public dsb q0;
    public final pc0 r;
    public dsb r0;
    public final bs5 s;
    public tsb s0;
    public tsb t0;
    public dsb u0;
    public TLRPC.FileLocation v0;
    public pw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public g5a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ua2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ra2(this);
        this.r = new pc0((hvb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new bs5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new bs5((M0 == null || !ne2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pi4 pi4Var = new pi4(10);
        pi4Var.a.setTypeface(pl.p1("fonts/num.otf"));
        pi4Var.f = lvb.w0(null, lvb.Ck, false);
        pi4Var.n = false;
        spannableStringBuilder.setSpan(pi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String e0(TLRPC.User user) {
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

    @Override // as5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // as5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
    }

    public final boolean c0(boolean z) {
        pw3 pw3Var;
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
            pw3 pw3Var2 = this.w;
            if ((pw3Var2 != null && !this.D0.first_name.equals(pw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ag6.M0(2131743322, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131752956, null);
                    alertDialog$Builder.j(ag6.M0(2131754201, null), new oa2(this, b2));
                    alertDialog$Builder.g(ag6.M0(2131747254, null), new oa2(this, b));
                    showDialog(qdVar);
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
        if ((chatFull != null && ne2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((pw3Var = this.w) != null && !this.x0.title.equals(pw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ag6.M0(2131743322, "UserRestrictionsApplyChanges");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                if (this.J0) {
                    qdVar2.U = ag6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    qdVar2.U = ag6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ag6.M0(2131754201, "ApplyTheme"), new oa2(this, (byte) 2));
                alertDialog$Builder2.g(ag6.M0(2131747254, "PassportDiscard"), new oa2(this, (byte) 3));
                showDialog(qdVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0a14  */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v23 */
    /* JADX WARN: Type inference failed for: r23v24 */
    /* JADX WARN: Type inference failed for: r23v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r23;
        final ua2 ua2Var;
        int i;
        CharSequence charSequence;
        hz0 hz0Var;
        int i2;
        Context context2;
        fwb fwbVar;
        int i3;
        int i4;
        int i5;
        boolean z;
        CharSequence b1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final ua2 ua2Var2;
        long j;
        final long j2;
        boolean z2;
        String format;
        int i6;
        dsb dsbVar;
        dsb dsbVar2;
        int i7;
        int i8;
        dsb dsbVar3;
        dsb dsbVar4;
        dsb dsbVar5;
        dsb dsbVar6;
        TLRPC.ChatFull chatFull;
        int i9;
        byte b;
        Context context3;
        final ua2 ua2Var3;
        byte b2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b3 = 1;
        setHasOwnBackground(true);
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 24));
        hz0 hz0Var2 = new hz0(this, context, (byte) 2);
        hz0Var2.setOnTouchListener(new d12((byte) 3));
        this.fragmentView = hz0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        g5a g5aVar = new g5a(context, this.x, this.resourceProvider, false);
        this.y = g5aVar;
        g5aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        hz0Var2.addView(this.y, j0f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(ag6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i10 = lvb.d6;
        jwb.h(i10, null, linearLayout2);
        u1Var.addView(this.d, j0f.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, j0f.o(-1, -2));
        kc0 kc0Var = new kc0((byte) 3, context, this);
        this.e = kc0Var;
        kc0Var.setRoundRadius(this.F0 ? pl.M(16.0f) : pl.M(32.0f));
        byte b4 = 4;
        if (this.D0 != null || ne2.d(this.x0)) {
            kc0 kc0Var2 = this.e;
            boolean z3 = ag6.a0;
            frameLayout.addView(kc0Var2, j0f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            z81 z81Var = new z81(this, context, paint, b4);
            this.f = z81Var;
            boolean z4 = ag6.a0;
            frameLayout.addView(z81Var, j0f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(pl.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = ag6.a0;
            frameLayout.addView(radialProgressView2, j0f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b3;
                    byte b6 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b5) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j3 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ua2Var4.w0;
                            dsb dsbVar7 = ua2Var4.I;
                            boolean z6 = dsbVar7 != null && dsbVar7.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j4;
                            jb2Var.o0 = z6;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b6);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
        } else {
            kc0 kc0Var3 = this.e;
            boolean z6 = ag6.a0;
            frameLayout.addView(kc0Var3, j0f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        pw3 pw3Var2 = new pw3(context, hz0Var2, this);
        this.w = pw3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r23 = 0;
            pw3Var2.setHint(ag6.L0(2131752997));
        } else if (this.J0) {
            pw3Var2.setHint(ag6.M0(2131751081, "EnterChannelName"));
            r23 = false;
        } else {
            pw3Var2.setHint(ag6.M0(2131749168, "GroupName"));
            r23 = false;
        }
        pw3 pw3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        pw3Var3.setEnabled((chat != null || ne2.d(chat)) ? true : r23);
        pw3 pw3Var4 = this.w;
        pw3Var4.setFocusable(pw3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new c7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r23] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        pw3 pw3Var5 = this.w;
        boolean z7 = ag6.a0;
        frameLayout.addView(pw3Var5, j0f.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, j0f.o(-1, -2));
        final byte b5 = 12;
        if (this.D0 != null || ne2.d(this.x0)) {
            sa2 sa2Var = new sa2(context);
            this.c0 = sa2Var;
            jwb.Q(sa2Var, lvb.L0(r23), null, jwb.M(lvb.i6));
            this.c0.g(lvb.v6, lvb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b5;
                    byte b6 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ua2Var4.w0;
                            dsb dsbVar7 = ua2Var4.I;
                            boolean z62 = dsbVar7 != null && dsbVar7.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j4;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b6);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, j0f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        jwb.E(this.F, lvb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i11 = lvb.G6;
        jwb.X(editTextBoldCursor2, i11, null);
        int i12 = r23;
        this.F.setPadding(i12, i12, i12, pl.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(ag6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        byte b6 = 6;
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || ne2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(rt7.d4)});
        this.F.setHint(ag6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        jwb.u(this.F, i11);
        this.F.setCursorSize(pl.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, j0f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, j0f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new s6(this, b6));
        this.F.addTextChangedListener(new gj1((byte) 1));
        mja mjaVar = new mja(context);
        this.H = mjaVar;
        u1Var.addView(mjaVar, j0f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, j0f.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                dsb dsbVar7 = new dsb(context);
                this.I = dsbVar7;
                jwb.Q(dsbVar7, lvb.L0(true), jwb.M(i10), jwb.M(lvb.i6));
                this.G.addView(this.I, j0f.o(-1, -2));
                final byte b7 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b7;
                        byte b62 = 4;
                        lr5 lr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ua2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                rh2 rh2Var = new rh2(bundle);
                                rh2Var.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var);
                                break;
                            case 1:
                                ra2 ra2Var = ua2Var4.R0;
                                long j32 = ua2Var4.C0;
                                if (!ua2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ua2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                rh2 rh2Var2 = new rh2(bundle2);
                                rh2Var2.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var2);
                                break;
                            case 3:
                                ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ua2Var4.C0);
                                ua2Var4.presentFragment(new wf1(bundle3));
                                break;
                            case 8:
                                ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(ua2Var4)) {
                                    gh6 gh6Var = new gh6(4);
                                    gh6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(gh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                dsb dsbVar72 = ua2Var4.I;
                                boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                jb2 jb2Var = new jb2(null);
                                jb2Var.N = new ArrayList();
                                jb2Var.O = new ArrayList();
                                jb2Var.Q = new ArrayList();
                                jb2Var.d0 = true;
                                jb2Var.g0 = new ArrayList();
                                jb2Var.p0 = new HashMap();
                                jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                jb2Var.t0 = false;
                                jb2Var.a0 = j4;
                                jb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                jb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        jb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        jb2Var.d0(false);
                                    }
                                }
                                ua2Var4.presentFragment(jb2Var);
                                break;
                            case 17:
                                long j5 = ua2Var4.w0;
                                cc2 cc2Var = new cc2(null);
                                cc2Var.w = new ArrayList();
                                cc2Var.P = false;
                                cc2Var.Q = false;
                                cc2Var.F = j5;
                                TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                cc2Var.f = M02;
                                cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                cc2Var.h = ua2Var4.y0;
                                ua2Var4.presentFragment(cc2Var);
                                break;
                            case 18:
                                xp8 xp8Var = new xp8(ua2Var4.w0);
                                xp8Var.s = new oa2(ua2Var4, b62);
                                ua2Var4.presentFragment(xp8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                gg5Var.c = ua2Var4.M0;
                                gg5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(gg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ua2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                rh2 rh2Var3 = new rh2(bundle4);
                                rh2Var3.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var3);
                                break;
                            case 22:
                                no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                no6Var.m0(chatFull7, chatFull7.exported_invite);
                                ua2Var4.presentFragment(no6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    ue2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ue2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ue2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ue2Var.w = (byte) 1;
                                        }
                                    }
                                    ua2Var4.presentFragment(ue2Var);
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = wx6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                dsb dsbVar8 = new dsb(context);
                this.J = dsbVar8;
                jwb.Q(dsbVar8, lvb.L0(true), jwb.M(i10), jwb.M(lvb.i6));
                this.G.addView(this.J, j0f.o(-1, -2));
                final byte b8 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 4;
                        lr5 lr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ua2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                rh2 rh2Var = new rh2(bundle);
                                rh2Var.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var);
                                break;
                            case 1:
                                ra2 ra2Var = ua2Var4.R0;
                                long j32 = ua2Var4.C0;
                                if (!ua2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ua2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                rh2 rh2Var2 = new rh2(bundle2);
                                rh2Var2.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var2);
                                break;
                            case 3:
                                ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ua2Var4.C0);
                                ua2Var4.presentFragment(new wf1(bundle3));
                                break;
                            case 8:
                                ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(ua2Var4)) {
                                    gh6 gh6Var = new gh6(4);
                                    gh6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(gh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                dsb dsbVar72 = ua2Var4.I;
                                boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                jb2 jb2Var = new jb2(null);
                                jb2Var.N = new ArrayList();
                                jb2Var.O = new ArrayList();
                                jb2Var.Q = new ArrayList();
                                jb2Var.d0 = true;
                                jb2Var.g0 = new ArrayList();
                                jb2Var.p0 = new HashMap();
                                jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                jb2Var.t0 = false;
                                jb2Var.a0 = j4;
                                jb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                jb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        jb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        jb2Var.d0(false);
                                    }
                                }
                                ua2Var4.presentFragment(jb2Var);
                                break;
                            case 17:
                                long j5 = ua2Var4.w0;
                                cc2 cc2Var = new cc2(null);
                                cc2Var.w = new ArrayList();
                                cc2Var.P = false;
                                cc2Var.Q = false;
                                cc2Var.F = j5;
                                TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                cc2Var.f = M02;
                                cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                cc2Var.h = ua2Var4.y0;
                                ua2Var4.presentFragment(cc2Var);
                                break;
                            case 18:
                                xp8 xp8Var = new xp8(ua2Var4.w0);
                                xp8Var.s = new oa2(ua2Var4, b62);
                                ua2Var4.presentFragment(xp8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                gg5Var.c = ua2Var4.M0;
                                gg5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(gg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ua2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                rh2 rh2Var3 = new rh2(bundle4);
                                rh2Var3.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var3);
                                break;
                            case 22:
                                no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                no6Var.m0(chatFull7, chatFull7.exported_invite);
                                ua2Var4.presentFragment(no6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    ue2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ue2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ue2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ue2Var.w = (byte) 1;
                                        }
                                    }
                                    ua2Var4.presentFragment(ue2Var);
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = wx6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.T(this.x0) && ((this.J0 && ne2.y(1, this.x0)) || (!this.J0 && ne2.y(0, this.x0)))) {
                dsb dsbVar9 = new dsb(context);
                this.K = dsbVar9;
                jwb.Q(dsbVar9, lvb.L0(true), jwb.M(i10), jwb.M(lvb.i6));
                this.G.addView(this.K, j0f.o(-1, -2));
                final byte b9 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 4;
                        lr5 lr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ua2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                rh2 rh2Var = new rh2(bundle);
                                rh2Var.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var);
                                break;
                            case 1:
                                ra2 ra2Var = ua2Var4.R0;
                                long j32 = ua2Var4.C0;
                                if (!ua2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ua2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                rh2 rh2Var2 = new rh2(bundle2);
                                rh2Var2.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var2);
                                break;
                            case 3:
                                ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ua2Var4.C0);
                                ua2Var4.presentFragment(new wf1(bundle3));
                                break;
                            case 8:
                                ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(ua2Var4)) {
                                    gh6 gh6Var = new gh6(4);
                                    gh6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(gh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                dsb dsbVar72 = ua2Var4.I;
                                boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                jb2 jb2Var = new jb2(null);
                                jb2Var.N = new ArrayList();
                                jb2Var.O = new ArrayList();
                                jb2Var.Q = new ArrayList();
                                jb2Var.d0 = true;
                                jb2Var.g0 = new ArrayList();
                                jb2Var.p0 = new HashMap();
                                jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                jb2Var.t0 = false;
                                jb2Var.a0 = j4;
                                jb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                jb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        jb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        jb2Var.d0(false);
                                    }
                                }
                                ua2Var4.presentFragment(jb2Var);
                                break;
                            case 17:
                                long j5 = ua2Var4.w0;
                                cc2 cc2Var = new cc2(null);
                                cc2Var.w = new ArrayList();
                                cc2Var.P = false;
                                cc2Var.Q = false;
                                cc2Var.F = j5;
                                TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                cc2Var.f = M02;
                                cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                cc2Var.h = ua2Var4.y0;
                                ua2Var4.presentFragment(cc2Var);
                                break;
                            case 18:
                                xp8 xp8Var = new xp8(ua2Var4.w0);
                                xp8Var.s = new oa2(ua2Var4, b62);
                                ua2Var4.presentFragment(xp8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                gg5Var.c = ua2Var4.M0;
                                gg5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(gg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ua2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                rh2 rh2Var3 = new rh2(bundle4);
                                rh2Var3.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var3);
                                break;
                            case 22:
                                no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                no6Var.m0(chatFull7, chatFull7.exported_invite);
                                ua2Var4.presentFragment(no6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    ue2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ue2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ue2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ue2Var.w = (byte) 1;
                                        }
                                    }
                                    ua2Var4.presentFragment(ue2Var);
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = wx6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.V(this.x0) && this.J0 && ne2.y(1, this.x0)) {
                dsb dsbVar10 = new dsb(context);
                this.L = dsbVar10;
                jwb.Q(dsbVar10, lvb.L0(true), jwb.M(i10), jwb.M(lvb.i6));
                this.L.s(ag6.L0(2131746770), "", R.drawable.msg_markunread, true);
                this.G.addView(this.L, j0f.o(-1, -2));
                final byte b10 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b10;
                        byte b62 = 4;
                        lr5 lr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ua2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                rh2 rh2Var = new rh2(bundle);
                                rh2Var.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var);
                                break;
                            case 1:
                                ra2 ra2Var = ua2Var4.R0;
                                long j32 = ua2Var4.C0;
                                if (!ua2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ua2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                rh2 rh2Var2 = new rh2(bundle2);
                                rh2Var2.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var2);
                                break;
                            case 3:
                                ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ua2Var4.C0);
                                ua2Var4.presentFragment(new wf1(bundle3));
                                break;
                            case 8:
                                ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(ua2Var4)) {
                                    gh6 gh6Var = new gh6(4);
                                    gh6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(gh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                dsb dsbVar72 = ua2Var4.I;
                                boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                jb2 jb2Var = new jb2(null);
                                jb2Var.N = new ArrayList();
                                jb2Var.O = new ArrayList();
                                jb2Var.Q = new ArrayList();
                                jb2Var.d0 = true;
                                jb2Var.g0 = new ArrayList();
                                jb2Var.p0 = new HashMap();
                                jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                jb2Var.t0 = false;
                                jb2Var.a0 = j4;
                                jb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                jb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        jb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        jb2Var.d0(false);
                                    }
                                }
                                ua2Var4.presentFragment(jb2Var);
                                break;
                            case 17:
                                long j5 = ua2Var4.w0;
                                cc2 cc2Var = new cc2(null);
                                cc2Var.w = new ArrayList();
                                cc2Var.P = false;
                                cc2Var.Q = false;
                                cc2Var.F = j5;
                                TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                cc2Var.f = M02;
                                cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                cc2Var.h = ua2Var4.y0;
                                ua2Var4.presentFragment(cc2Var);
                                break;
                            case 18:
                                xp8 xp8Var = new xp8(ua2Var4.w0);
                                xp8Var.s = new oa2(ua2Var4, b62);
                                ua2Var4.presentFragment(xp8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                gg5Var.c = ua2Var4.M0;
                                gg5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(gg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ua2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                rh2 rh2Var3 = new rh2(bundle4);
                                rh2Var3.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var3);
                                break;
                            case 22:
                                no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                no6Var.m0(chatFull7, chatFull7.exported_invite);
                                ua2Var4.presentFragment(no6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    ue2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ue2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ue2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ue2Var.w = (byte) 1;
                                        }
                                    }
                                    ua2Var4.presentFragment(ue2Var);
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = wx6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.V(this.x0) && ne2.d(this.x0)) {
                i = i10;
                charSequence = "";
                hz0Var = hz0Var2;
                i9 = 12;
                b = 15;
                s98 s98Var = new s98(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = s98Var;
                jwb.Q(s98Var, lvb.L0(true), jwb.M(i), jwb.M(lvb.i6));
                this.G.addView(this.M, j0f.o(-1, -2));
                final byte b11 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b11;
                        byte b62 = 4;
                        lr5 lr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ua2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                rh2 rh2Var = new rh2(bundle);
                                rh2Var.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var);
                                break;
                            case 1:
                                ra2 ra2Var = ua2Var4.R0;
                                long j32 = ua2Var4.C0;
                                if (!ua2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ua2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                rh2 rh2Var2 = new rh2(bundle2);
                                rh2Var2.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var2);
                                break;
                            case 3:
                                ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ua2Var4.C0);
                                ua2Var4.presentFragment(new wf1(bundle3));
                                break;
                            case 8:
                                ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(ua2Var4)) {
                                    gh6 gh6Var = new gh6(4);
                                    gh6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(gh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                dsb dsbVar72 = ua2Var4.I;
                                boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                jb2 jb2Var = new jb2(null);
                                jb2Var.N = new ArrayList();
                                jb2Var.O = new ArrayList();
                                jb2Var.Q = new ArrayList();
                                jb2Var.d0 = true;
                                jb2Var.g0 = new ArrayList();
                                jb2Var.p0 = new HashMap();
                                jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                jb2Var.t0 = false;
                                jb2Var.a0 = j4;
                                jb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                jb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        jb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        jb2Var.d0(false);
                                    }
                                }
                                ua2Var4.presentFragment(jb2Var);
                                break;
                            case 17:
                                long j5 = ua2Var4.w0;
                                cc2 cc2Var = new cc2(null);
                                cc2Var.w = new ArrayList();
                                cc2Var.P = false;
                                cc2Var.Q = false;
                                cc2Var.F = j5;
                                TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                cc2Var.f = M02;
                                cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                cc2Var.h = ua2Var4.y0;
                                ua2Var4.presentFragment(cc2Var);
                                break;
                            case 18:
                                xp8 xp8Var = new xp8(ua2Var4.w0);
                                xp8Var.s = new oa2(ua2Var4, b62);
                                ua2Var4.presentFragment(xp8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                gg5Var.c = ua2Var4.M0;
                                gg5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(gg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ua2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                rh2 rh2Var3 = new rh2(bundle4);
                                rh2Var3.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var3);
                                break;
                            case 22:
                                no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                no6Var.m0(chatFull7, chatFull7.exported_invite);
                                ua2Var4.presentFragment(no6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    ue2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ue2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ue2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ue2Var.w = (byte) 1;
                                        }
                                    }
                                    ua2Var4.presentFragment(ue2Var);
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = wx6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i = i10;
                charSequence = "";
                hz0Var = hz0Var2;
                i9 = 12;
                b = 15;
            }
            if (!ne2.V(this.x0) || ne2.Y(this.x0)) {
                context3 = context;
                i2 = i9;
                ua2Var3 = this;
                b2 = b;
            } else {
                long j4 = -this.x0.id;
                dsb dsbVar11 = new dsb(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.N = dsbVar11;
                jwb.Q(dsbVar11, lvb.L0(true), jwb.M(i), jwb.M(lvb.i6));
                this.N.n(R.drawable.msg_translate, ag6.L0(2131752424), this.x0.autotranslation);
                final byte b12 = 0;
                getMessagesController().G0().a(j4, new fkc(this) { // from class: ma2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // fkc
                    public final void a(Object obj) {
                        byte b13 = b12;
                        ua2 ua2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b13) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ua2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ua2Var4.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ua2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, j0f.o(-1, -2));
                b2 = b;
                i2 = 12;
                ua2Var3 = this;
                this.N.setOnClickListener(new lg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!ua2Var3.J0 && ne2.w(2, ua2Var3.x0) && (ne2.T(ua2Var3.x0) || ua2Var3.x0.creator)) {
                dsb dsbVar12 = new dsb(context3);
                ua2Var3.O = dsbVar12;
                jwb.Q(dsbVar12, lvb.L0(true), jwb.M(i), jwb.M(lvb.i6));
                ua2Var3.G.addView(ua2Var3.O, j0f.o(-1, -2));
                ua2Var3.O.setOnClickListener(new sc1(ua2Var3, context3, b2));
            }
            if (ne2.n0(ua2Var3.x0) && ne2.N(ua2Var3.x0) && !ne2.Y(ua2Var3.x0)) {
                final byte b13 = 1;
                kh7.s1(ua2Var3.currentAccount).G0().a(-ua2Var3.x0.id, new fkc(ua2Var3) { // from class: ma2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var3;
                    }

                    @Override // fkc
                    public final void a(Object obj) {
                        byte b132 = b13;
                        ua2 ua2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b132) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ua2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ua2Var4.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ua2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                Context context4 = context3;
                ua2Var = this;
                s98 s98Var2 = new s98(ua2Var3.currentAccount, -ua2Var3.x0.id, getResourceProvider(), context4);
                ua2Var.M = s98Var2;
                jwb.Q(s98Var2, lvb.L0(true), jwb.M(i), jwb.M(lvb.i6));
                ua2Var.G.addView(ua2Var.M, j0f.o(-1, -2));
                final byte b14 = 20;
                ua2Var.M.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b14;
                        byte b62 = 4;
                        lr5 lr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ua2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                rh2 rh2Var = new rh2(bundle);
                                rh2Var.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var);
                                break;
                            case 1:
                                ra2 ra2Var = ua2Var4.R0;
                                long j32 = ua2Var4.C0;
                                if (!ua2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ua2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                rh2 rh2Var2 = new rh2(bundle2);
                                rh2Var2.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var2);
                                break;
                            case 3:
                                ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ua2Var4.C0);
                                ua2Var4.presentFragment(new wf1(bundle3));
                                break;
                            case 8:
                                ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(ua2Var4)) {
                                    gh6 gh6Var = new gh6(4);
                                    gh6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(gh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = ua2Var4.w0;
                                dsb dsbVar72 = ua2Var4.I;
                                boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                jb2 jb2Var = new jb2(null);
                                jb2Var.N = new ArrayList();
                                jb2Var.O = new ArrayList();
                                jb2Var.Q = new ArrayList();
                                jb2Var.d0 = true;
                                jb2Var.g0 = new ArrayList();
                                jb2Var.p0 = new HashMap();
                                jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                jb2Var.t0 = false;
                                jb2Var.a0 = j42;
                                jb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                jb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        jb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        jb2Var.d0(false);
                                    }
                                }
                                ua2Var4.presentFragment(jb2Var);
                                break;
                            case 17:
                                long j5 = ua2Var4.w0;
                                cc2 cc2Var = new cc2(null);
                                cc2Var.w = new ArrayList();
                                cc2Var.P = false;
                                cc2Var.Q = false;
                                cc2Var.F = j5;
                                TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                cc2Var.f = M02;
                                cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                cc2Var.h = ua2Var4.y0;
                                ua2Var4.presentFragment(cc2Var);
                                break;
                            case 18:
                                xp8 xp8Var = new xp8(ua2Var4.w0);
                                xp8Var.s = new oa2(ua2Var4, b62);
                                ua2Var4.presentFragment(xp8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                gg5Var.c = ua2Var4.M0;
                                gg5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(gg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ua2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                rh2 rh2Var3 = new rh2(bundle4);
                                rh2Var3.B0(ua2Var4.y0);
                                ua2Var4.presentFragment(rh2Var3);
                                break;
                            case 22:
                                no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                no6Var.m0(chatFull7, chatFull7.exported_invite);
                                ua2Var4.presentFragment(no6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    ue2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ue2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ue2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ue2Var.w = (byte) 1;
                                        }
                                    }
                                    ua2Var4.presentFragment(ue2Var);
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = wx6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            } else {
                ua2Var = ua2Var3;
            }
            if (ua2Var.J0 || !ua2Var.x0.creator) {
                context2 = context;
            } else {
                dsb dsbVar13 = new dsb(23, null, context, false, true);
                context2 = context;
                ua2Var.R = dsbVar13;
                jwb.Q(dsbVar13, lvb.L0(true), jwb.M(i), jwb.M(lvb.i6));
                ua2Var.R.n(R.drawable.msg_topics, ag6.L0(2131752239), ua2Var.F0);
                ua2Var.R.getCheckBox().setIcon(ua2Var.G0 ? 0 : R.drawable.permission_locked);
                ua2Var.G.addView(ua2Var.R, j0f.c(-2.0f, -1));
                ua2Var.R.setOnClickListener(new sc1((Object) ua2Var, (Object) frameLayout, (byte) 16));
            }
            ua2Var.t0();
        } else {
            ua2Var = this;
            i = i10;
            charSequence = "";
            hz0Var = hz0Var2;
            i2 = 12;
            context2 = context;
        }
        ua2Var.simpleActionBar.D();
        if (ua2Var.D0 == null && !ne2.d(ua2Var.x0) && ua2Var.O == null) {
            fwbVar = null;
        } else {
            fwbVar = null;
            ua2Var.a = ua2Var.simpleActionBar.C(1, ag6.L0(2131745618), null, null);
        }
        if (ua2Var.I == null && ua2Var.O == null && ua2Var.J == null && ua2Var.K == null && ua2Var.R == null) {
            i3 = -2;
            i4 = -1;
        } else {
            tsb tsbVar = new tsb(i2, ua2Var.resourceProvider, context2);
            ua2Var.Q = tsbVar;
            if (ua2Var.R != null) {
                tsbVar.setText(ag6.L0(2131750540));
            } else {
                tsbVar.setFixedSize(i2);
            }
            i3 = -2;
            i4 = -1;
            u1Var.addView(ua2Var.Q, j0f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ua2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(ua2Var.S, j0f.o(i4, i3));
        final byte b15 = 8;
        if (ua2Var.x0 != null) {
            dsb dsbVar14 = new dsb(context2);
            ua2Var.Y = dsbVar14;
            fg0 L0 = lvb.L0(false);
            int i13 = lvb.i6;
            jwb.Q(dsbVar14, L0, fwbVar, jwb.M(i13));
            dsb dsbVar15 = ua2Var.Y;
            if (!ne2.T(ua2Var.x0)) {
                TLRPC.Chat chat3 = ua2Var.x0;
                if (!chat3.creator && (!ne2.N(chat3) || !ne2.d(ua2Var.x0))) {
                    i6 = 8;
                    dsbVar15.setVisibility(i6);
                    final byte b16 = 21;
                    ua2Var.Y.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b16;
                            byte b62 = 4;
                            lr5 lr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ua2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    rh2 rh2Var = new rh2(bundle);
                                    rh2Var.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var);
                                    break;
                                case 1:
                                    ra2 ra2Var = ua2Var4.R0;
                                    long j32 = ua2Var4.C0;
                                    if (!ua2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ua2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    rh2 rh2Var2 = new rh2(bundle2);
                                    rh2Var2.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var2);
                                    break;
                                case 3:
                                    ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ua2Var4.C0);
                                    ua2Var4.presentFragment(new wf1(bundle3));
                                    break;
                                case 8:
                                    ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(ua2Var4)) {
                                        gh6 gh6Var = new gh6(4);
                                        gh6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(gh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    dsb dsbVar72 = ua2Var4.I;
                                    boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                    jb2 jb2Var = new jb2(null);
                                    jb2Var.N = new ArrayList();
                                    jb2Var.O = new ArrayList();
                                    jb2Var.Q = new ArrayList();
                                    jb2Var.d0 = true;
                                    jb2Var.g0 = new ArrayList();
                                    jb2Var.p0 = new HashMap();
                                    jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                    jb2Var.t0 = false;
                                    jb2Var.a0 = j42;
                                    jb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    jb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            jb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            jb2Var.d0(false);
                                        }
                                    }
                                    ua2Var4.presentFragment(jb2Var);
                                    break;
                                case 17:
                                    long j5 = ua2Var4.w0;
                                    cc2 cc2Var = new cc2(null);
                                    cc2Var.w = new ArrayList();
                                    cc2Var.P = false;
                                    cc2Var.Q = false;
                                    cc2Var.F = j5;
                                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    cc2Var.f = M02;
                                    cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                    cc2Var.h = ua2Var4.y0;
                                    ua2Var4.presentFragment(cc2Var);
                                    break;
                                case 18:
                                    xp8 xp8Var = new xp8(ua2Var4.w0);
                                    xp8Var.s = new oa2(ua2Var4, b62);
                                    ua2Var4.presentFragment(xp8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                    gg5Var.c = ua2Var4.M0;
                                    gg5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(gg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ua2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                    rh2 rh2Var3 = new rh2(bundle4);
                                    rh2Var3.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var3);
                                    break;
                                case 22:
                                    no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    no6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ua2Var4.presentFragment(no6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        ue2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ue2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ue2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ue2Var.w = (byte) 1;
                                            }
                                        }
                                        ua2Var4.presentFragment(ue2Var);
                                        break;
                                    } else {
                                        ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = wx6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    dsb dsbVar16 = new dsb(context2);
                    ua2Var.W = dsbVar16;
                    jwb.Q(dsbVar16, lvb.L0(false), fwbVar, jwb.M(i13));
                    final byte b17 = 22;
                    ua2Var.W.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b17;
                            byte b62 = 4;
                            lr5 lr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ua2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    rh2 rh2Var = new rh2(bundle);
                                    rh2Var.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var);
                                    break;
                                case 1:
                                    ra2 ra2Var = ua2Var4.R0;
                                    long j32 = ua2Var4.C0;
                                    if (!ua2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ua2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    rh2 rh2Var2 = new rh2(bundle2);
                                    rh2Var2.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var2);
                                    break;
                                case 3:
                                    ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ua2Var4.C0);
                                    ua2Var4.presentFragment(new wf1(bundle3));
                                    break;
                                case 8:
                                    ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(ua2Var4)) {
                                        gh6 gh6Var = new gh6(4);
                                        gh6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(gh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    dsb dsbVar72 = ua2Var4.I;
                                    boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                    jb2 jb2Var = new jb2(null);
                                    jb2Var.N = new ArrayList();
                                    jb2Var.O = new ArrayList();
                                    jb2Var.Q = new ArrayList();
                                    jb2Var.d0 = true;
                                    jb2Var.g0 = new ArrayList();
                                    jb2Var.p0 = new HashMap();
                                    jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                    jb2Var.t0 = false;
                                    jb2Var.a0 = j42;
                                    jb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    jb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            jb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            jb2Var.d0(false);
                                        }
                                    }
                                    ua2Var4.presentFragment(jb2Var);
                                    break;
                                case 17:
                                    long j5 = ua2Var4.w0;
                                    cc2 cc2Var = new cc2(null);
                                    cc2Var.w = new ArrayList();
                                    cc2Var.P = false;
                                    cc2Var.Q = false;
                                    cc2Var.F = j5;
                                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    cc2Var.f = M02;
                                    cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                    cc2Var.h = ua2Var4.y0;
                                    ua2Var4.presentFragment(cc2Var);
                                    break;
                                case 18:
                                    xp8 xp8Var = new xp8(ua2Var4.w0);
                                    xp8Var.s = new oa2(ua2Var4, b62);
                                    ua2Var4.presentFragment(xp8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                    gg5Var.c = ua2Var4.M0;
                                    gg5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(gg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ua2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                    rh2 rh2Var3 = new rh2(bundle4);
                                    rh2Var3.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var3);
                                    break;
                                case 22:
                                    no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    no6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ua2Var4.presentFragment(no6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        ue2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ue2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ue2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ue2Var.w = (byte) 1;
                                            }
                                        }
                                        ua2Var4.presentFragment(ue2Var);
                                        break;
                                    } else {
                                        ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = wx6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    dsb dsbVar17 = new dsb(context2);
                    ua2Var.P = dsbVar17;
                    jwb.Q(dsbVar17, lvb.L0(false), fwbVar, jwb.M(i13));
                    final byte b18 = 23;
                    ua2Var.P.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b18;
                            byte b62 = 4;
                            lr5 lr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ua2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    rh2 rh2Var = new rh2(bundle);
                                    rh2Var.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var);
                                    break;
                                case 1:
                                    ra2 ra2Var = ua2Var4.R0;
                                    long j32 = ua2Var4.C0;
                                    if (!ua2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ua2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    rh2 rh2Var2 = new rh2(bundle2);
                                    rh2Var2.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var2);
                                    break;
                                case 3:
                                    ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ua2Var4.C0);
                                    ua2Var4.presentFragment(new wf1(bundle3));
                                    break;
                                case 8:
                                    ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(ua2Var4)) {
                                        gh6 gh6Var = new gh6(4);
                                        gh6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(gh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    dsb dsbVar72 = ua2Var4.I;
                                    boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                    jb2 jb2Var = new jb2(null);
                                    jb2Var.N = new ArrayList();
                                    jb2Var.O = new ArrayList();
                                    jb2Var.Q = new ArrayList();
                                    jb2Var.d0 = true;
                                    jb2Var.g0 = new ArrayList();
                                    jb2Var.p0 = new HashMap();
                                    jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                    jb2Var.t0 = false;
                                    jb2Var.a0 = j42;
                                    jb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    jb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            jb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            jb2Var.d0(false);
                                        }
                                    }
                                    ua2Var4.presentFragment(jb2Var);
                                    break;
                                case 17:
                                    long j5 = ua2Var4.w0;
                                    cc2 cc2Var = new cc2(null);
                                    cc2Var.w = new ArrayList();
                                    cc2Var.P = false;
                                    cc2Var.Q = false;
                                    cc2Var.F = j5;
                                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    cc2Var.f = M02;
                                    cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                    cc2Var.h = ua2Var4.y0;
                                    ua2Var4.presentFragment(cc2Var);
                                    break;
                                case 18:
                                    xp8 xp8Var = new xp8(ua2Var4.w0);
                                    xp8Var.s = new oa2(ua2Var4, b62);
                                    ua2Var4.presentFragment(xp8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                    gg5Var.c = ua2Var4.M0;
                                    gg5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(gg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ua2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                    rh2 rh2Var3 = new rh2(bundle4);
                                    rh2Var3.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var3);
                                    break;
                                case 22:
                                    no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    no6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ua2Var4.presentFragment(no6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        ue2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ue2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ue2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ue2Var.w = (byte) 1;
                                            }
                                        }
                                        ua2Var4.presentFragment(ue2Var);
                                        break;
                                    } else {
                                        ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = wx6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    if (ne2.y(28, ua2Var.x0)) {
                        dsb dsbVar18 = new dsb(context2);
                        ua2Var.f0 = dsbVar18;
                        jwb.Q(dsbVar18, lvb.L0(false), fwbVar, jwb.M(i13));
                        final byte b19 = 24;
                        ua2Var.f0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b19;
                                byte b62 = 4;
                                lr5 lr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ua2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        rh2 rh2Var = new rh2(bundle);
                                        rh2Var.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var);
                                        break;
                                    case 1:
                                        ra2 ra2Var = ua2Var4.R0;
                                        long j32 = ua2Var4.C0;
                                        if (!ua2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ua2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        rh2 rh2Var2 = new rh2(bundle2);
                                        rh2Var2.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var2);
                                        break;
                                    case 3:
                                        ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ua2Var4.C0);
                                        ua2Var4.presentFragment(new wf1(bundle3));
                                        break;
                                    case 8:
                                        ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(ua2Var4)) {
                                            gh6 gh6Var = new gh6(4);
                                            gh6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(gh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        dsb dsbVar72 = ua2Var4.I;
                                        boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                        jb2 jb2Var = new jb2(null);
                                        jb2Var.N = new ArrayList();
                                        jb2Var.O = new ArrayList();
                                        jb2Var.Q = new ArrayList();
                                        jb2Var.d0 = true;
                                        jb2Var.g0 = new ArrayList();
                                        jb2Var.p0 = new HashMap();
                                        jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                        jb2Var.t0 = false;
                                        jb2Var.a0 = j42;
                                        jb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        jb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                jb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                jb2Var.d0(false);
                                            }
                                        }
                                        ua2Var4.presentFragment(jb2Var);
                                        break;
                                    case 17:
                                        long j5 = ua2Var4.w0;
                                        cc2 cc2Var = new cc2(null);
                                        cc2Var.w = new ArrayList();
                                        cc2Var.P = false;
                                        cc2Var.Q = false;
                                        cc2Var.F = j5;
                                        TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        cc2Var.f = M02;
                                        cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                        cc2Var.h = ua2Var4.y0;
                                        ua2Var4.presentFragment(cc2Var);
                                        break;
                                    case 18:
                                        xp8 xp8Var = new xp8(ua2Var4.w0);
                                        xp8Var.s = new oa2(ua2Var4, b62);
                                        ua2Var4.presentFragment(xp8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                        gg5Var.c = ua2Var4.M0;
                                        gg5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(gg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ua2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                        rh2 rh2Var3 = new rh2(bundle4);
                                        rh2Var3.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var3);
                                        break;
                                    case 22:
                                        no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        no6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ua2Var4.presentFragment(no6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                            ue2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ue2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ue2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ue2Var.w = (byte) 1;
                                                }
                                            }
                                            ua2Var4.presentFragment(ue2Var);
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = wx6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                        ua2Var.d0();
                    }
                    dsb dsbVar19 = new dsb(context2);
                    ua2Var.X = dsbVar19;
                    final byte b20 = 0;
                    jwb.Q(dsbVar19, lvb.L0(false), fwbVar, jwb.M(i13));
                    ua2Var.X.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b20;
                            byte b62 = 4;
                            lr5 lr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ua2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    rh2 rh2Var = new rh2(bundle);
                                    rh2Var.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var);
                                    break;
                                case 1:
                                    ra2 ra2Var = ua2Var4.R0;
                                    long j32 = ua2Var4.C0;
                                    if (!ua2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ua2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    rh2 rh2Var2 = new rh2(bundle2);
                                    rh2Var2.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var2);
                                    break;
                                case 3:
                                    ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ua2Var4.C0);
                                    ua2Var4.presentFragment(new wf1(bundle3));
                                    break;
                                case 8:
                                    ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(ua2Var4)) {
                                        gh6 gh6Var = new gh6(4);
                                        gh6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(gh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    dsb dsbVar72 = ua2Var4.I;
                                    boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                    jb2 jb2Var = new jb2(null);
                                    jb2Var.N = new ArrayList();
                                    jb2Var.O = new ArrayList();
                                    jb2Var.Q = new ArrayList();
                                    jb2Var.d0 = true;
                                    jb2Var.g0 = new ArrayList();
                                    jb2Var.p0 = new HashMap();
                                    jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                    jb2Var.t0 = false;
                                    jb2Var.a0 = j42;
                                    jb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    jb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            jb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            jb2Var.d0(false);
                                        }
                                    }
                                    ua2Var4.presentFragment(jb2Var);
                                    break;
                                case 17:
                                    long j5 = ua2Var4.w0;
                                    cc2 cc2Var = new cc2(null);
                                    cc2Var.w = new ArrayList();
                                    cc2Var.P = false;
                                    cc2Var.Q = false;
                                    cc2Var.F = j5;
                                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    cc2Var.f = M02;
                                    cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                    cc2Var.h = ua2Var4.y0;
                                    ua2Var4.presentFragment(cc2Var);
                                    break;
                                case 18:
                                    xp8 xp8Var = new xp8(ua2Var4.w0);
                                    xp8Var.s = new oa2(ua2Var4, b62);
                                    ua2Var4.presentFragment(xp8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                    gg5Var.c = ua2Var4.M0;
                                    gg5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(gg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ua2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                    rh2 rh2Var3 = new rh2(bundle4);
                                    rh2Var3.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var3);
                                    break;
                                case 22:
                                    no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    no6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ua2Var4.presentFragment(no6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        ue2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ue2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ue2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ue2Var.w = (byte) 1;
                                            }
                                        }
                                        ua2Var4.presentFragment(ue2Var);
                                        break;
                                    } else {
                                        ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = wx6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    dsb dsbVar20 = new dsb(context2);
                    ua2Var.U = dsbVar20;
                    jwb.Q(dsbVar20, lvb.L0(false), fwbVar, jwb.M(i13));
                    final byte b21 = 2;
                    ua2Var.U.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b21;
                            byte b62 = 4;
                            lr5 lr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ua2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    rh2 rh2Var = new rh2(bundle);
                                    rh2Var.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var);
                                    break;
                                case 1:
                                    ra2 ra2Var = ua2Var4.R0;
                                    long j32 = ua2Var4.C0;
                                    if (!ua2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ua2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    rh2 rh2Var2 = new rh2(bundle2);
                                    rh2Var2.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var2);
                                    break;
                                case 3:
                                    ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ua2Var4.C0);
                                    ua2Var4.presentFragment(new wf1(bundle3));
                                    break;
                                case 8:
                                    ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(ua2Var4)) {
                                        gh6 gh6Var = new gh6(4);
                                        gh6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(gh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    dsb dsbVar72 = ua2Var4.I;
                                    boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                    jb2 jb2Var = new jb2(null);
                                    jb2Var.N = new ArrayList();
                                    jb2Var.O = new ArrayList();
                                    jb2Var.Q = new ArrayList();
                                    jb2Var.d0 = true;
                                    jb2Var.g0 = new ArrayList();
                                    jb2Var.p0 = new HashMap();
                                    jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                    jb2Var.t0 = false;
                                    jb2Var.a0 = j42;
                                    jb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    jb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            jb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            jb2Var.d0(false);
                                        }
                                    }
                                    ua2Var4.presentFragment(jb2Var);
                                    break;
                                case 17:
                                    long j5 = ua2Var4.w0;
                                    cc2 cc2Var = new cc2(null);
                                    cc2Var.w = new ArrayList();
                                    cc2Var.P = false;
                                    cc2Var.Q = false;
                                    cc2Var.F = j5;
                                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    cc2Var.f = M02;
                                    cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                    cc2Var.h = ua2Var4.y0;
                                    ua2Var4.presentFragment(cc2Var);
                                    break;
                                case 18:
                                    xp8 xp8Var = new xp8(ua2Var4.w0);
                                    xp8Var.s = new oa2(ua2Var4, b62);
                                    ua2Var4.presentFragment(xp8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                    gg5Var.c = ua2Var4.M0;
                                    gg5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(gg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ua2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                    rh2 rh2Var3 = new rh2(bundle4);
                                    rh2Var3.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var3);
                                    break;
                                case 22:
                                    no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    no6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ua2Var4.presentFragment(no6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        ue2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ue2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ue2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ue2Var.w = (byte) 1;
                                            }
                                        }
                                        ua2Var4.presentFragment(ue2Var);
                                        break;
                                    } else {
                                        ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = wx6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    if (!ne2.V(ua2Var.x0)) {
                        dsb dsbVar21 = new dsb(context2);
                        ua2Var.V = dsbVar21;
                        jwb.Q(dsbVar21, lvb.L0(false), fwbVar, jwb.M(i13));
                        final byte b22 = 3;
                        ua2Var.V.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b22;
                                byte b62 = 4;
                                lr5 lr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ua2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        rh2 rh2Var = new rh2(bundle);
                                        rh2Var.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var);
                                        break;
                                    case 1:
                                        ra2 ra2Var = ua2Var4.R0;
                                        long j32 = ua2Var4.C0;
                                        if (!ua2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ua2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        rh2 rh2Var2 = new rh2(bundle2);
                                        rh2Var2.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var2);
                                        break;
                                    case 3:
                                        ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ua2Var4.C0);
                                        ua2Var4.presentFragment(new wf1(bundle3));
                                        break;
                                    case 8:
                                        ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(ua2Var4)) {
                                            gh6 gh6Var = new gh6(4);
                                            gh6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(gh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        dsb dsbVar72 = ua2Var4.I;
                                        boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                        jb2 jb2Var = new jb2(null);
                                        jb2Var.N = new ArrayList();
                                        jb2Var.O = new ArrayList();
                                        jb2Var.Q = new ArrayList();
                                        jb2Var.d0 = true;
                                        jb2Var.g0 = new ArrayList();
                                        jb2Var.p0 = new HashMap();
                                        jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                        jb2Var.t0 = false;
                                        jb2Var.a0 = j42;
                                        jb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        jb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                jb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                jb2Var.d0(false);
                                            }
                                        }
                                        ua2Var4.presentFragment(jb2Var);
                                        break;
                                    case 17:
                                        long j5 = ua2Var4.w0;
                                        cc2 cc2Var = new cc2(null);
                                        cc2Var.w = new ArrayList();
                                        cc2Var.P = false;
                                        cc2Var.Q = false;
                                        cc2Var.F = j5;
                                        TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        cc2Var.f = M02;
                                        cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                        cc2Var.h = ua2Var4.y0;
                                        ua2Var4.presentFragment(cc2Var);
                                        break;
                                    case 18:
                                        xp8 xp8Var = new xp8(ua2Var4.w0);
                                        xp8Var.s = new oa2(ua2Var4, b62);
                                        ua2Var4.presentFragment(xp8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                        gg5Var.c = ua2Var4.M0;
                                        gg5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(gg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ua2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                        rh2 rh2Var3 = new rh2(bundle4);
                                        rh2Var3.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var3);
                                        break;
                                    case 22:
                                        no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        no6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ua2Var4.presentFragment(no6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                            ue2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ue2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ue2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ue2Var.w = (byte) 1;
                                                }
                                            }
                                            ua2Var4.presentFragment(ue2Var);
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = wx6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    dsb dsbVar22 = new dsb(context2);
                    ua2Var.a0 = dsbVar22;
                    dsbVar22.o(R.drawable.menu_feature_premium, b0(ag6.L0(2131752438)), false);
                    jwb.Q(ua2Var.a0, lvb.L0(false), fwbVar, jwb.M(i13));
                    final byte b23 = 4;
                    ua2Var.a0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b23;
                            byte b62 = 4;
                            lr5 lr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ua2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    rh2 rh2Var = new rh2(bundle);
                                    rh2Var.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var);
                                    break;
                                case 1:
                                    ra2 ra2Var = ua2Var4.R0;
                                    long j32 = ua2Var4.C0;
                                    if (!ua2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ua2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    rh2 rh2Var2 = new rh2(bundle2);
                                    rh2Var2.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var2);
                                    break;
                                case 3:
                                    ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ua2Var4.C0);
                                    ua2Var4.presentFragment(new wf1(bundle3));
                                    break;
                                case 8:
                                    ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(ua2Var4)) {
                                        gh6 gh6Var = new gh6(4);
                                        gh6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(gh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    dsb dsbVar72 = ua2Var4.I;
                                    boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                    jb2 jb2Var = new jb2(null);
                                    jb2Var.N = new ArrayList();
                                    jb2Var.O = new ArrayList();
                                    jb2Var.Q = new ArrayList();
                                    jb2Var.d0 = true;
                                    jb2Var.g0 = new ArrayList();
                                    jb2Var.p0 = new HashMap();
                                    jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                    jb2Var.t0 = false;
                                    jb2Var.a0 = j42;
                                    jb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    jb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            jb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            jb2Var.d0(false);
                                        }
                                    }
                                    ua2Var4.presentFragment(jb2Var);
                                    break;
                                case 17:
                                    long j5 = ua2Var4.w0;
                                    cc2 cc2Var = new cc2(null);
                                    cc2Var.w = new ArrayList();
                                    cc2Var.P = false;
                                    cc2Var.Q = false;
                                    cc2Var.F = j5;
                                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    cc2Var.f = M02;
                                    cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                    cc2Var.h = ua2Var4.y0;
                                    ua2Var4.presentFragment(cc2Var);
                                    break;
                                case 18:
                                    xp8 xp8Var = new xp8(ua2Var4.w0);
                                    xp8Var.s = new oa2(ua2Var4, b62);
                                    ua2Var4.presentFragment(xp8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                    gg5Var.c = ua2Var4.M0;
                                    gg5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(gg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ua2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                    rh2 rh2Var3 = new rh2(bundle4);
                                    rh2Var3.B0(ua2Var4.y0);
                                    ua2Var4.presentFragment(rh2Var3);
                                    break;
                                case 22:
                                    no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    no6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ua2Var4.presentFragment(no6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        ue2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ue2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ue2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ue2Var.w = (byte) 1;
                                            }
                                        }
                                        ua2Var4.presentFragment(ue2Var);
                                        break;
                                    } else {
                                        ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = wx6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    ua2Var.a0.setVisibility(8);
                    if (!ne2.T(ua2Var.x0) || ua2Var.x0.gigagroup) {
                        dsb dsbVar23 = new dsb(context2);
                        ua2Var.Z = dsbVar23;
                        dsbVar23.o(R.drawable.msg_log, ag6.L0(2131751036), false);
                        jwb.Q(ua2Var.Z, lvb.L0(false), fwbVar, jwb.M(i13));
                        final byte b24 = 5;
                        ua2Var.Z.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b24;
                                byte b62 = 4;
                                lr5 lr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ua2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        rh2 rh2Var = new rh2(bundle);
                                        rh2Var.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var);
                                        break;
                                    case 1:
                                        ra2 ra2Var = ua2Var4.R0;
                                        long j32 = ua2Var4.C0;
                                        if (!ua2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ua2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        rh2 rh2Var2 = new rh2(bundle2);
                                        rh2Var2.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var2);
                                        break;
                                    case 3:
                                        ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ua2Var4.C0);
                                        ua2Var4.presentFragment(new wf1(bundle3));
                                        break;
                                    case 8:
                                        ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(ua2Var4)) {
                                            gh6 gh6Var = new gh6(4);
                                            gh6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(gh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        dsb dsbVar72 = ua2Var4.I;
                                        boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                        jb2 jb2Var = new jb2(null);
                                        jb2Var.N = new ArrayList();
                                        jb2Var.O = new ArrayList();
                                        jb2Var.Q = new ArrayList();
                                        jb2Var.d0 = true;
                                        jb2Var.g0 = new ArrayList();
                                        jb2Var.p0 = new HashMap();
                                        jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                        jb2Var.t0 = false;
                                        jb2Var.a0 = j42;
                                        jb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        jb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                jb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                jb2Var.d0(false);
                                            }
                                        }
                                        ua2Var4.presentFragment(jb2Var);
                                        break;
                                    case 17:
                                        long j5 = ua2Var4.w0;
                                        cc2 cc2Var = new cc2(null);
                                        cc2Var.w = new ArrayList();
                                        cc2Var.P = false;
                                        cc2Var.Q = false;
                                        cc2Var.F = j5;
                                        TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        cc2Var.f = M02;
                                        cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                        cc2Var.h = ua2Var4.y0;
                                        ua2Var4.presentFragment(cc2Var);
                                        break;
                                    case 18:
                                        xp8 xp8Var = new xp8(ua2Var4.w0);
                                        xp8Var.s = new oa2(ua2Var4, b62);
                                        ua2Var4.presentFragment(xp8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                        gg5Var.c = ua2Var4.M0;
                                        gg5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(gg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ua2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                        rh2 rh2Var3 = new rh2(bundle4);
                                        rh2Var3.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var3);
                                        break;
                                    case 22:
                                        no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        no6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ua2Var4.presentFragment(no6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                            ue2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ue2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ue2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ue2Var.w = (byte) 1;
                                                }
                                            }
                                            ua2Var4.presentFragment(ue2Var);
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = wx6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (ne2.R(ua2Var.x0)) {
                        dsb dsbVar24 = new dsb(context2);
                        ua2Var.b0 = dsbVar24;
                        dsbVar24.o(R.drawable.msg_stats, ag6.L0(2131744489), true);
                        jwb.Q(ua2Var.b0, lvb.L0(false), fwbVar, jwb.M(i13));
                        final byte b25 = 6;
                        ua2Var.b0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b25;
                                byte b62 = 4;
                                lr5 lr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ua2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        rh2 rh2Var = new rh2(bundle);
                                        rh2Var.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var);
                                        break;
                                    case 1:
                                        ra2 ra2Var = ua2Var4.R0;
                                        long j32 = ua2Var4.C0;
                                        if (!ua2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ua2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        rh2 rh2Var2 = new rh2(bundle2);
                                        rh2Var2.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var2);
                                        break;
                                    case 3:
                                        ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ua2Var4.C0);
                                        ua2Var4.presentFragment(new wf1(bundle3));
                                        break;
                                    case 8:
                                        ua2Var4.presentFragment(new cc(ua2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(ua2Var4)) {
                                            gh6 gh6Var = new gh6(4);
                                            gh6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(gh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        dsb dsbVar72 = ua2Var4.I;
                                        boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                                        jb2 jb2Var = new jb2(null);
                                        jb2Var.N = new ArrayList();
                                        jb2Var.O = new ArrayList();
                                        jb2Var.Q = new ArrayList();
                                        jb2Var.d0 = true;
                                        jb2Var.g0 = new ArrayList();
                                        jb2Var.p0 = new HashMap();
                                        jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                                        jb2Var.t0 = false;
                                        jb2Var.a0 = j42;
                                        jb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        jb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                jb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                jb2Var.d0(false);
                                            }
                                        }
                                        ua2Var4.presentFragment(jb2Var);
                                        break;
                                    case 17:
                                        long j5 = ua2Var4.w0;
                                        cc2 cc2Var = new cc2(null);
                                        cc2Var.w = new ArrayList();
                                        cc2Var.P = false;
                                        cc2Var.Q = false;
                                        cc2Var.F = j5;
                                        TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        cc2Var.f = M02;
                                        cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                                        cc2Var.h = ua2Var4.y0;
                                        ua2Var4.presentFragment(cc2Var);
                                        break;
                                    case 18:
                                        xp8 xp8Var = new xp8(ua2Var4.w0);
                                        xp8Var.s = new oa2(ua2Var4, b62);
                                        ua2Var4.presentFragment(xp8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                                        gg5Var.c = ua2Var4.M0;
                                        gg5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(gg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ua2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                                        rh2 rh2Var3 = new rh2(bundle4);
                                        rh2Var3.B0(ua2Var4.y0);
                                        ua2Var4.presentFragment(rh2Var3);
                                        break;
                                    case 22:
                                        no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        no6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ua2Var4.presentFragment(no6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                            ue2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ue2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ue2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ue2Var.w = (byte) 1;
                                                }
                                            }
                                            ua2Var4.presentFragment(ue2Var);
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = wx6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ua2Var.S.addView(ua2Var.P, j0f.o(-1, -2));
                    dsbVar = ua2Var.f0;
                    if (dsbVar != null) {
                        ua2Var.S.addView(dsbVar, j0f.o(-1, -2));
                    }
                    if (!ua2Var.J0 && !ua2Var.x0.gigagroup) {
                        ua2Var.S.addView(ua2Var.Y, j0f.o(-1, -2));
                    }
                    if (!ua2Var.J0) {
                        ua2Var.S.addView(ua2Var.W, j0f.o(-1, -2));
                    }
                    ua2Var.S.addView(ua2Var.X, j0f.o(-1, -2));
                    ua2Var.S.addView(ua2Var.U, j0f.o(-1, -2));
                    dsbVar2 = ua2Var.V;
                    if (dsbVar2 != null && (chatFull = ua2Var.y0) != null && chatFull.requests_pending > 0) {
                        ua2Var.S.addView(dsbVar2, j0f.o(-1, -2));
                    }
                    if (ua2Var.J0) {
                        ua2Var.S.addView(ua2Var.W, j0f.o(-1, -2));
                    }
                    if (!ua2Var.J0 || ua2Var.x0.gigagroup) {
                        i7 = -2;
                        i8 = -1;
                        ua2Var.S.addView(ua2Var.Y, j0f.o(-1, -2));
                    } else {
                        i7 = -2;
                        i8 = -1;
                    }
                    dsbVar3 = ua2Var.b0;
                    if (dsbVar3 != null) {
                        ua2Var.S.addView(dsbVar3, j0f.o(i8, i7));
                    }
                    dsbVar4 = ua2Var.Z;
                    if (dsbVar4 != null) {
                        ua2Var.S.addView(dsbVar4, j0f.o(i8, i7));
                    }
                    dsbVar5 = ua2Var.a0;
                    if (dsbVar5 != null) {
                        ua2Var.S.addView(dsbVar5, j0f.o(i8, i7));
                    }
                    if (ua2Var.a0 != null && ua2Var.getMessagesController().n4.N2.f() && ne2.V(ua2Var.x0)) {
                        ua2Var.a0.setVisibility(0);
                    }
                    dsbVar6 = ua2Var.Z;
                    if (dsbVar6 != null) {
                        dsb dsbVar25 = ua2Var.a0;
                        dsbVar6.setNeedDivider(dsbVar25 != null && dsbVar25.getVisibility() == 0);
                    }
                }
            }
            i6 = 0;
            dsbVar15.setVisibility(i6);
            final byte b162 = 21;
            ua2Var.Y.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b162;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            dsb dsbVar162 = new dsb(context2);
            ua2Var.W = dsbVar162;
            jwb.Q(dsbVar162, lvb.L0(false), fwbVar, jwb.M(i13));
            final byte b172 = 22;
            ua2Var.W.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b172;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            dsb dsbVar172 = new dsb(context2);
            ua2Var.P = dsbVar172;
            jwb.Q(dsbVar172, lvb.L0(false), fwbVar, jwb.M(i13));
            final byte b182 = 23;
            ua2Var.P.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b182;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (ne2.y(28, ua2Var.x0)) {
            }
            dsb dsbVar192 = new dsb(context2);
            ua2Var.X = dsbVar192;
            final byte b202 = 0;
            jwb.Q(dsbVar192, lvb.L0(false), fwbVar, jwb.M(i13));
            ua2Var.X.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b202;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            dsb dsbVar202 = new dsb(context2);
            ua2Var.U = dsbVar202;
            jwb.Q(dsbVar202, lvb.L0(false), fwbVar, jwb.M(i13));
            final byte b212 = 2;
            ua2Var.U.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b212;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (!ne2.V(ua2Var.x0)) {
            }
            dsb dsbVar222 = new dsb(context2);
            ua2Var.a0 = dsbVar222;
            dsbVar222.o(R.drawable.menu_feature_premium, b0(ag6.L0(2131752438)), false);
            jwb.Q(ua2Var.a0, lvb.L0(false), fwbVar, jwb.M(i13));
            final byte b232 = 4;
            ua2Var.a0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b232;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            ua2Var.a0.setVisibility(8);
            if (!ne2.T(ua2Var.x0)) {
            }
            dsb dsbVar232 = new dsb(context2);
            ua2Var.Z = dsbVar232;
            dsbVar232.o(R.drawable.msg_log, ag6.L0(2131751036), false);
            jwb.Q(ua2Var.Z, lvb.L0(false), fwbVar, jwb.M(i13));
            final byte b242 = 5;
            ua2Var.Z.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b242;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (ne2.R(ua2Var.x0)) {
            }
            ua2Var.S.addView(ua2Var.P, j0f.o(-1, -2));
            dsbVar = ua2Var.f0;
            if (dsbVar != null) {
            }
            if (!ua2Var.J0) {
                ua2Var.S.addView(ua2Var.Y, j0f.o(-1, -2));
            }
            if (!ua2Var.J0) {
            }
            ua2Var.S.addView(ua2Var.X, j0f.o(-1, -2));
            ua2Var.S.addView(ua2Var.U, j0f.o(-1, -2));
            dsbVar2 = ua2Var.V;
            if (dsbVar2 != null) {
                ua2Var.S.addView(dsbVar2, j0f.o(-1, -2));
            }
            if (ua2Var.J0) {
            }
            if (ua2Var.J0) {
            }
            i7 = -2;
            i8 = -1;
            ua2Var.S.addView(ua2Var.Y, j0f.o(-1, -2));
            dsbVar3 = ua2Var.b0;
            if (dsbVar3 != null) {
            }
            dsbVar4 = ua2Var.Z;
            if (dsbVar4 != null) {
            }
            dsbVar5 = ua2Var.a0;
            if (dsbVar5 != null) {
            }
            if (ua2Var.a0 != null) {
                ua2Var.a0.setVisibility(0);
            }
            dsbVar6 = ua2Var.Z;
            if (dsbVar6 != null) {
            }
        }
        if (ua2Var.D0 != null) {
            dsb dsbVar26 = new dsb(context2);
            ua2Var.l0 = dsbVar26;
            fg0 L02 = lvb.L0(false);
            int i14 = lvb.i6;
            jwb.Q(dsbVar26, L02, fwbVar, jwb.M(i14));
            ua2Var.l0.setPrioritizeTitleOverValue(true);
            ua2Var.S.addView(ua2Var.l0, j0f.o(-1, -2));
            final byte b26 = 7;
            ua2Var.l0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b26;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            ua2Var.w0();
            dsb dsbVar27 = new dsb(context2);
            ua2Var.o0 = dsbVar27;
            jwb.Q(dsbVar27, lvb.L0(false), fwbVar, jwb.M(i14));
            ua2Var.o0.s(b0(ag6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            ua2Var.S.addView(ua2Var.o0, j0f.o(-1, -2));
            ua2Var.o0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b15;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            ua2Var.o0.h(45, ua2Var.E0 == null, false);
            TLRPC.UserFull userFull = ua2Var.E0;
            if (userFull != null) {
                dsb dsbVar28 = ua2Var.o0;
                if (userFull.starref_program == null) {
                    format = ag6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                dsbVar28.w(format, z2);
            }
            if (!ua2Var.getMessagesController().n4.M2.f()) {
                ua2Var.o0.setVisibility(8);
            }
            dsb dsbVar29 = new dsb(context2);
            ua2Var.p0 = dsbVar29;
            jwb.Q(dsbVar29, lvb.L0(false), fwbVar, jwb.M(i14));
            ua2Var.p0.o(R.drawable.msg_log, ag6.L0(2131753077), true);
            ua2Var.S.addView(ua2Var.p0, j0f.o(-1, -2));
            final byte b27 = 9;
            ua2Var.p0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b27;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            dsb dsbVar30 = new dsb(context2);
            ua2Var.q0 = dsbVar30;
            jwb.Q(dsbVar30, lvb.L0(false), fwbVar, jwb.M(i14));
            ua2Var.q0.o(R.drawable.msg_media, ag6.L0(2131753078), true);
            ua2Var.S.addView(ua2Var.q0, j0f.o(-1, -2));
            final byte b28 = 10;
            ua2Var.q0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b28;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            dsb dsbVar31 = new dsb(context2);
            ua2Var.r0 = dsbVar31;
            jwb.Q(dsbVar31, lvb.L0(false), fwbVar, jwb.M(i14));
            ua2Var.r0.o(R.drawable.msg_bot, ag6.L0(2131753086), true);
            ua2Var.S.addView(ua2Var.r0, j0f.o(-1, -2));
            final byte b29 = 11;
            ua2Var.r0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b29;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = ua2Var.x0;
        if (chat4 != null) {
            if (!ne2.N(chat4)) {
                ua2Var.S.setVisibility(8);
                ua2Var.H.setVisibility(8);
            }
            u1Var.addView(new mja(context2), j0f.o(-1, -2));
        } else if (ua2Var.D0 != null) {
            ua2Var.s0 = new tsb(12, ua2Var.resourceProvider, context2);
            String L03 = ag6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new ta2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ua2Var.s0.setText(valueOf);
            u1Var.addView(ua2Var.s0, j0f.o(-1, -2));
            dsb dsbVar32 = new dsb(context2);
            ua2Var.u0 = dsbVar32;
            fg0 L04 = lvb.L0(true);
            fwb M = jwb.M(i);
            int i15 = lvb.i6;
            jwb.Q(dsbVar32, L04, M, jwb.M(i15));
            ua2Var.u0.o(R.drawable.menu_factcheck, ag6.L0(2131752902), false);
            dsb dsbVar33 = ua2Var.u0;
            int i16 = lvb.q6;
            dsbVar33.g(i16, i16);
            u1Var.addView(ua2Var.u0, j0f.o(-1, -2));
            final byte b30 = 13;
            ua2Var.u0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b30;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j5 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j5;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j5));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            tsb tsbVar2 = new tsb(12, ua2Var.resourceProvider, context2);
            ua2Var.t0 = tsbVar2;
            tsbVar2.setFixedSize(12);
            u1Var.addView(ua2Var.t0, j0f.o(-1, -2));
            dsb dsbVar34 = ua2Var.u0;
            TLRPC.UserFull userFull2 = ua2Var.E0;
            dsbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            tsb tsbVar3 = ua2Var.t0;
            TLRPC.UserFull userFull3 = ua2Var.E0;
            tsbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ua2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ua2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(ua2Var.T, j0f.o(-1, -2));
                pj5 pj5Var = new pj5(context2);
                pj5Var.setText(ag6.L0(2131753097));
                ua2Var.T.addView(pj5Var, j0f.o(-1, -2));
                dsb dsbVar35 = new dsb(context2);
                ua2Var.m0 = dsbVar35;
                jwb.Q(dsbVar35, lvb.L0(false), fwbVar, jwb.M(i15));
                ua2Var.m0.setPrioritizeTitleOverValue(true);
                ua2Var.T.addView(ua2Var.m0, j0f.o(-1, -2));
                final ju0 g = ju0.g(ua2Var.currentAccount);
                final byte b31 = 0;
                ua2Var.m0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ja2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b31;
                        ju0 ju0Var = g;
                        ua2 ua2Var4 = this.b;
                        switch (b32) {
                            case 0:
                                long j5 = ua2Var4.C0;
                                if (ju0Var.h(j5, false) != null) {
                                    ua2Var4.presentFragment(new zt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ua2Var4.C0;
                                if (ju0Var.h(j6, false) != null) {
                                    ua2Var4.presentFragment(new zt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i17 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i17 > 0) {
                        double d = i17 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pl.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i5 = i15;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            ua2Var.m0.s(ag6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i5 = i15;
                    ua2Var.m0.s(ag6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new jf6(pl.M(30.0f), ua2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    ua2Var.m0.s(ag6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i5 = i15;
                }
                ua2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                dsb dsbVar36 = new dsb(context2);
                ua2Var.n0 = dsbVar36;
                jwb.Q(dsbVar36, lvb.L0(false), null, jwb.M(i5));
                final byte b32 = 1;
                ua2Var.n0.setPrioritizeTitleOverValue(true);
                ua2Var.T.addView(ua2Var.n0, j0f.o(-1, -2));
                ua2Var.n0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ja2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        ju0 ju0Var = g;
                        ua2 ua2Var4 = this.b;
                        switch (b322) {
                            case 0:
                                long j5 = ua2Var4.C0;
                                if (ju0Var.h(j5, false) != null) {
                                    ua2Var4.presentFragment(new zt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ua2Var4.C0;
                                if (ju0Var.h(j6, false) != null) {
                                    ua2Var4.presentFragment(new zt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    dsb dsbVar37 = ua2Var.n0;
                    String L05 = ag6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = t6b.b1(false, TextUtils.concat("XTR", t6b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    dsbVar37.s(L05, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new jf6(pl.M(30.0f), ua2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    ua2Var.n0.s(ag6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ua2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                tsb tsbVar4 = new tsb(12, ua2Var.getResourceProvider(), context2);
                tsbVar4.setFixedSize(12);
                tsbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(tsbVar4, j0f.o(-1, 12));
                ua2Var.T.setVisibility((ua2Var.n0.getVisibility() == 0 || ua2Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = ua2Var.x0;
        final byte b33 = 14;
        if ((chat5 == null || !chat5.creator) && !((user = ua2Var.D0) != null && user.bot && user.bot_can_edit)) {
            ua2Var2 = ua2Var;
        } else {
            if (chat5 != null) {
                j = chat5.linked_community_id;
                j2 = -chat5.id;
            } else {
                TLRPC.User user3 = ua2Var.D0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j;
            final boolean z8 = ua2Var.D0 != null;
            if (j5 != 0) {
                qp2 qp2Var = new qp2(context2, ua2Var.resourceProvider);
                ua2Var.h0 = qp2Var;
                qp2Var.a(ua2Var.currentAccount, ua2Var.getMessagesController().M0(Long.valueOf(j5)));
                qp2 qp2Var2 = ua2Var.h0;
                final byte b34 = 0;
                fg0 L06 = lvb.L0(false);
                int i18 = lvb.i6;
                jwb.Q(qp2Var2, L06, null, jwb.M(i18));
                ua2Var.h0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ka2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b34) {
                            case 0:
                                ua2 ua2Var4 = this.b;
                                kh7 messagesController = ua2Var4.getMessagesController();
                                long j6 = j5;
                                if (!ne2.N(messagesController.M0(Long.valueOf(j6)))) {
                                    ua2Var4.showDialog(new oq2(ua2Var4, j6, null, null));
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new op2(wx6.k(j6, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new hp2(wx6.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(ua2Var.h0, j0f.o(-1, -2));
                dsb dsbVar38 = new dsb(context2);
                ua2Var.j0 = dsbVar38;
                dsbVar38.o(R.drawable.outline_community_remove_24, ag6.L0(z8 ? 2131751841 : ua2Var.J0 ? 2131751840 : 2131751839), false);
                dsb dsbVar39 = ua2Var.j0;
                int i19 = lvb.p7;
                dsbVar39.g(i19, i19);
                jwb.Q(ua2Var.j0, lvb.L0(false), null, jwb.M(i18));
                ua2Var2 = ua2Var;
                ua2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: la2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M0 = ag6.M0(2131751872, null);
                        ua2 ua2Var4 = ua2.this;
                        rj.s0(ua2Var4, M0, ag6.M0(z8 ? 2131751874 : ua2Var4.J0 ? 2131751873 : 2131751871, null), ag6.M0(2131745995, null), true, new u30(ua2Var4, j2, j5, (byte) 2));
                    }
                });
                u1Var.addView(ua2Var2.j0, j0f.o(-1, -2));
                tsb tsbVar5 = new tsb(12, ua2Var2.getResourceProvider(), context2);
                ua2Var2.k0 = tsbVar5;
                tsbVar5.setFixedSize(14);
                ua2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(ua2Var2.k0, j0f.o(-1, 14));
            } else {
                ua2Var2 = ua2Var;
                dsb dsbVar40 = new dsb(context2);
                ua2Var2.g0 = dsbVar40;
                dsbVar40.g(lvb.v6, lvb.u6);
                jwb.V(ua2Var2.g0.getTextView(), lvb.Zl);
                jwb.Q(ua2Var2.g0, lvb.L0(false), null, jwb.M(lvb.i6));
                ua2Var2.g0.o(R.drawable.msg_groups, ag6.L0(z8 ? 2131751938 : ua2Var2.J0 ? 2131751936 : 2131751933), false);
                final byte b35 = 1;
                ua2Var2.g0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ka2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b35) {
                            case 0:
                                ua2 ua2Var4 = this.b;
                                kh7 messagesController = ua2Var4.getMessagesController();
                                long j6 = j2;
                                if (!ne2.N(messagesController.M0(Long.valueOf(j6)))) {
                                    ua2Var4.showDialog(new oq2(ua2Var4, j6, null, null));
                                    break;
                                } else {
                                    ua2Var4.presentFragment(new op2(wx6.k(j6, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new hp2(wx6.k(j2, "dialog_id")));
                                break;
                        }
                    }
                });
                tsb tsbVar6 = new tsb(12, ua2Var2.resourceProvider, context2);
                ua2Var2.i0 = tsbVar6;
                tsbVar6.setText(ag6.L0(z8 ? 2131751937 : ua2Var2.J0 ? 2131751935 : 2131751932));
                u1Var.addView(ua2Var2.g0, j0f.o(-1, -2));
                u1Var.addView(ua2Var2.i0, j0f.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = ua2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout2 = new FrameLayout(context2);
            ua2Var2.d0 = frameLayout2;
            u1Var.addView(frameLayout2, j0f.o(-1, -2));
            bub bubVar = new bub(context2);
            ua2Var2.e0 = bubVar;
            jwb.X(bubVar.getTextView(), lvb.p7, null);
            jwb.Q(ua2Var2.e0, lvb.L0(false), null, jwb.M(lvb.i6));
            if (ua2Var2.D0 != null) {
                ua2Var2.e0.b(ag6.L0(2131751523), false);
            } else {
                boolean z9 = ua2Var2.J0;
                bub bubVar2 = ua2Var2.e0;
                if (z9) {
                    bubVar2.b(ag6.L0(2131752388), false);
                } else {
                    bubVar2.b(ag6.L0(2131751529), false);
                }
            }
            ua2Var2.d0.addView(ua2Var2.e0, j0f.c(-2.0f, -1));
            ua2Var2.e0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b33;
                    byte b62 = 4;
                    lr5 lr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ua2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            rh2 rh2Var = new rh2(bundle);
                            rh2Var.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var);
                            break;
                        case 1:
                            ra2 ra2Var = ua2Var4.R0;
                            long j32 = ua2Var4.C0;
                            if (!ua2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ua2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ua2Var4.getMessagesController().M0(Long.valueOf(ua2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ua2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                lr5Var = lr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ua2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            rh2 rh2Var2 = new rh2(bundle2);
                            rh2Var2.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var2);
                            break;
                        case 3:
                            ua2Var4.presentFragment(new pv0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(c9b.e0(ua2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ua2Var4.C0);
                            ua2Var4.presentFragment(new wf1(bundle3));
                            break;
                        case 8:
                            ua2Var4.presentFragment(new cc(ua2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            rj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(ua2Var4)) {
                                gh6 gh6Var = new gh6(4);
                                gh6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        gh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                gh6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(gh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            dsb dsbVar72 = ua2Var4.I;
                            boolean z62 = dsbVar72 != null && dsbVar72.getVisibility() == 0;
                            jb2 jb2Var = new jb2(null);
                            jb2Var.N = new ArrayList();
                            jb2Var.O = new ArrayList();
                            jb2Var.Q = new ArrayList();
                            jb2Var.d0 = true;
                            jb2Var.g0 = new ArrayList();
                            jb2Var.p0 = new HashMap();
                            jb2Var.r0 = new wa2(jb2Var, (byte) 5);
                            jb2Var.t0 = false;
                            jb2Var.a0 = j42;
                            jb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                            jb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    jb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    jb2Var.d0(false);
                                }
                            }
                            ua2Var4.presentFragment(jb2Var);
                            break;
                        case 17:
                            long j52 = ua2Var4.w0;
                            cc2 cc2Var = new cc2(null);
                            cc2Var.w = new ArrayList();
                            cc2Var.P = false;
                            cc2Var.Q = false;
                            cc2Var.F = j52;
                            TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(j52));
                            cc2Var.f = M02;
                            cc2Var.s = ne2.T(M02) && !cc2Var.f.megagroup;
                            cc2Var.h = ua2Var4.y0;
                            ua2Var4.presentFragment(cc2Var);
                            break;
                        case 18:
                            xp8 xp8Var = new xp8(ua2Var4.w0);
                            xp8Var.s = new oa2(ua2Var4, b62);
                            ua2Var4.presentFragment(xp8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            gg5 gg5Var = new gg5(-ua2Var4.x0.id);
                            gg5Var.c = ua2Var4.M0;
                            gg5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(gg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ua2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ua2Var4.J0 || ua2Var4.x0.gigagroup) || ne2.Y(ua2Var4.x0)) ? 3 : 0);
                            rh2 rh2Var3 = new rh2(bundle4);
                            rh2Var3.B0(ua2Var4.y0);
                            ua2Var4.presentFragment(rh2Var3);
                            break;
                        case 22:
                            no6 no6Var = new no6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            no6Var.m0(chatFull7, chatFull7.exported_invite);
                            ua2Var4.presentFragment(no6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                ue2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ue2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ue2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ue2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ue2Var.w = (byte) 1;
                                    }
                                }
                                ua2Var4.presentFragment(ue2Var);
                                break;
                            } else {
                                ua2Var4.presentFragment(new ha2(ua2Var4.w0, ua2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = wx6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            u1Var.addView(new mja(context2), j0f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        ua2Var2.c = undoView;
        hz0Var.addView(undoView, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        pw3 pw3Var6 = ua2Var2.w;
        TLRPC.User user4 = ua2Var2.D0;
        pw3Var6.setText(ux3.l(user4 != null ? ix2.p(user4) : ua2Var2.x0.title, ua2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        pw3 pw3Var7 = ua2Var2.w;
        pw3Var7.setSelection(pw3Var7.p());
        TLRPC.ChatFull chatFull4 = ua2Var2.y0;
        if (chatFull4 != null) {
            ua2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = ua2Var2.E0;
            if (userFull4 != null) {
                ua2Var2.F.setText(userFull4.about);
            }
        }
        ua2Var2.p0();
        ua2Var2.u0(true, false);
        return ua2Var2.fragmentView;
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            e97 e97Var = (e97) a10.g(1, arrayList);
            str = !TextUtils.isEmpty(e97Var.z) ? e97Var.z.toString() : !TextUtils.isEmpty(e97Var.v) ? e97Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ag6.M0(2131742391, null);
        }
        this.f0.u(ag6.M0(2131742397, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().n4.z1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        dsb dsbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = rt7.V;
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
                d0();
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
                        dsbVar = this.R;
                        if (dsbVar != null) {
                            dsbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    dsbVar = this.R;
                    if (dsbVar != null) {
                    }
                }
                if (ne2.T(this.x0) && !this.y0.hidden_prehistory) {
                    z2 = false;
                }
                this.K0 = z2;
                u0(false, false);
                if (z3) {
                    m0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                dsb dsbVar2 = this.R;
                if (dsbVar2 != null) {
                    dsbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = kh7.u5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == rt7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            zo5 zo5Var = this.parentLayout;
            if (zo5Var == null || zo5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == rt7.c5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.w0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.y0 = N0;
                if (N0 != null) {
                    this.L0 = N0.available_reactions;
                }
                x0(true);
                return;
            }
            return;
        }
        if (i != rt7.F3) {
            if (i == rt7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == rt7.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == rt7.A1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    zo5 zo5Var2 = this.parentLayout;
                    if (zo5Var2 == null || zo5Var2.getLastFragment() != this) {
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
                ju0 g = ju0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(t6b.b1(false, TextUtils.concat("XTR", t6b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                dsb dsbVar3 = this.l0;
                if (dsbVar3 != null) {
                    dsbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                ju0 g2 = ju0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pl.p0((int) d, 0));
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
                dsb dsbVar4 = this.l0;
                if (dsbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    dsbVar4.setNeedDivider(z2);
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

    public final void f0() {
        xi1 xi1Var = new xi1(-this.x0.id);
        xi1Var.m0 = this;
        presentFragment(xi1Var);
        kh7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", kh7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(qd qdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, xh1 xh1Var) {
        qdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        u86 u86Var = new u86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        u86Var.m1(xh1Var);
        u86Var.l1(tL_premium_boostsStatus, true);
        u86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            u86Var.H2 = new fz1(this, M0, (byte) 24);
        }
        showDialog(u86Var);
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g5a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sa2 sa2Var = this.c0;
        int i = lvb.i6;
        arrayList.add(new lwb(sa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.c0, 4, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.u6));
        arrayList.add(new lwb(this.c0, 0, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.v6));
        arrayList.add(new lwb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        dsb dsbVar = this.V;
        if (dsbVar != null) {
            arrayList.add(new lwb(dsbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        arrayList.add(new lwb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = lvb.d6;
        arrayList.add(new lwb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.e0, 4, new Class[]{bub.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        dsb dsbVar2 = this.L;
        if (dsbVar2 != null) {
            arrayList.add(new lwb(dsbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        dsb dsbVar3 = this.b0;
        if (dsbVar3 != null) {
            arrayList.add(new lwb(dsbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            c41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? pl.U2(ag6.G(getMessagesController().n4.z1.f(), "ChannelTopicsForbidden", new Object[0])) : pl.U2(ag6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        l54 l54Var = new l54(null);
        l54Var.a = j;
        l54Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        op0 op0Var = new op0(this, view, (byte) 1);
        l54Var.c = z;
        l54Var.d = z2;
        l54Var.e = z3;
        l54Var.h = op0Var;
        presentFragment(l54Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = tg4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        rl3 rl3Var = new rl3(j);
        rl3Var.setCurrentAccount(i);
        rl3Var.E2 = new of(rl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(rl3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        kh7.s1(this.currentAccount).Z2(j, j2, true, false, new ba2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        rt7 f = rt7.f(this.currentAccount);
        int i = kh7.u5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            kh7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new na2(this, (byte) 2));
        }
        s0(false, true);
        kc0 kc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        kc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new na2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.v0 != null, new pa2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        pw3 pw3Var;
        String str;
        String str2;
        if (this.O0 || (pw3Var = this.w) == null) {
            return;
        }
        if (pw3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            pl.B3(this.w);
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
            this.b = new qd(3, null, getParentActivity());
            this.b.setOnCancelListener(new fu0(this, getConnectionsManager().sendRequest(setbotinfo, new yl(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        if (!ne2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new oa2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && ne2.T(this.x0)) {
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
            qd qdVar = new qd(3, null, getParentActivity());
            this.b = qdVar;
            qdVar.setOnCancelListener(new bt0(this, (byte) 6));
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
            kh7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new oa5(messagesController, chatFull3, obj, b), 64);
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
                    if ((fragmentStack.get(i) instanceof bw1) && ((bw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        zo5 parentLayout = getParentLayout();
                        HashSet hashSet = f7c.s1;
                        ((ActionBarLayout) parentLayout).b(i, f7c.F0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                v0(z5);
            }
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        pw3 pw3Var = this.w;
        if (pw3Var == null || !pw3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        pw3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().n4.z1.f()) goto L44;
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
                TLRPC.User j0 = ak7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList M0 = ak7.a0(this.currentAccount).M0(hashSet);
                        if (!M0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) M0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            pc0 pc0Var = this.r;
            if (chat == null) {
            }
            bs5 bs5Var = this.s;
            bs5Var.a = this;
            bs5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, rt7.A1);
            getNotificationCenter().b(this, rt7.d1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M02;
        if (M02 == null) {
            TLRPC.Chat Q = ak7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = ak7.a0(this.currentAccount).F0(this.w0, ne2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        pc0 pc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            pc0Var2.j(5L, this.x0.title, null, null);
            this.J0 = ne2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, rt7.V);
                getNotificationCenter().b(this, rt7.w5);
                getNotificationCenter().b(this, rt7.c5);
                getNotificationCenter().b(this, rt7.P3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, rt7.V);
            getNotificationCenter().b(this, rt7.w5);
            getNotificationCenter().b(this, rt7.c5);
            getNotificationCenter().b(this, rt7.P3);
        } else {
            pc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, rt7.G0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, rt7.F3);
            }
        }
        bs5 bs5Var2 = this.s;
        bs5Var2.a = this;
        bs5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, rt7.A1);
        getNotificationCenter().b(this, rt7.d1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bs5 bs5Var = this.s;
        if (bs5Var != null) {
            bs5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, rt7.V);
            getNotificationCenter().n(this, rt7.w5);
            getNotificationCenter().n(this, rt7.c5);
            getNotificationCenter().n(this, rt7.P3);
        } else {
            getNotificationCenter().n(this, rt7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, rt7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.A1);
        getNotificationCenter().n(this, rt7.d1);
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.q();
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
            ((em) obj).n(null);
        }
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.u();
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
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        pl.X2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                jwb.l(editTextBoldCursor, 30, lvb.G6, null);
            }
            kc0 kc0Var = this.e;
            if (kc0Var != null) {
                kc0Var.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        lr5 m;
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
                m = lr5.m(this.currentAccount, 1, X1);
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
                m = lr5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, ag6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, ag6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new u89(R.raw.camera_outline, pl.M(50.0f), pl.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-pl.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().s();
        }
        if (this.a0 != null && getMessagesController().n4.N2.f && ne2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        em m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !ne2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && ne2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(nic.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = em.l(nic.t0, em.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? em.m(nic.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, em.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = sw6.d0(nic.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            em l = em.l(nic.t0, em.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.N2.f && ne2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        d0();
    }

    public final void r0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                this.D0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            dsb dsbVar = this.o0;
            if (dsbVar != null) {
                dsbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? ag6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            dsb dsbVar2 = this.u0;
            if (dsbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                dsbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            tsb tsbVar = this.t0;
            if (tsbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                tsbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.s;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
        }
    }

    public final void s0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<z81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<z81, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new z7((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        bs5 bs5Var = this.s;
        if (bs5Var != null && (str = bs5Var.f) != null) {
            bundle.putString("path", str);
        }
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            String obj = pw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        dsb dsbVar;
        dsb dsbVar2;
        ja8 ja8Var;
        int v0;
        ArrayList<Integer> arrayList;
        s98 s98Var = this.M;
        if (s98Var != null) {
            TLRPC.Chat chat = this.x0;
            dsb dsbVar3 = this.O;
            boolean z = (dsbVar3 != null && dsbVar3.getVisibility() == 0) || ((dsbVar = this.R) != null && dsbVar.getVisibility() == 0) || ((ne2.n0(this.x0) && ne2.N(this.x0)) || ((dsbVar2 = this.N) != null && dsbVar2.getVisibility() == 0));
            Paint paint = s98Var.n;
            int i = s98Var.a;
            hvb hvbVar = s98Var.d;
            if (chat != null) {
                s98Var.w = z;
                s98Var.r = new asb(ux3.m(chat.title, lvb.o2.getFontMetricsInt(), false, null, 0), 13.0f, pl.o());
                ja8 ja8Var2 = s98Var.x;
                if (ja8Var2 != null) {
                    ja8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = ja8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    ja8Var = new ja8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    s98Var.x = ja8Var;
                } else {
                    if (ne2.I(chat) >= 0) {
                        ja8 c = ja8.c(i, ne2.I(chat));
                        c.a = pl.M(11.0f);
                        c.d();
                        ja8Var = c;
                    } else {
                        ja8Var = null;
                    }
                    s98Var.x = ja8Var;
                }
                if (ja8Var != null) {
                    ja8Var.e(s98Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    s98Var.r.m(i4);
                    paint.setColor(lvb.p1(0.1f, i4));
                    ja8 ja8Var3 = new ja8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    ja8Var3.a = pl.M(11.0f);
                    ja8Var3.d();
                    s98Var.y = ja8Var3;
                    ja8Var3.e(s98Var);
                    return;
                }
                int F = ne2.F(chat);
                if (F < 7) {
                    int i5 = lvb.r8[F];
                    s98Var.s = i5;
                    v0 = lvb.v0(i5, hvbVar);
                } else {
                    bh7 bh7Var = kh7.s1(nic.t0).H3;
                    ah7 d = bh7Var != null ? bh7Var.d(F) : null;
                    if (d != null) {
                        s98Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = lvb.r8[0];
                        s98Var.s = i6;
                        v0 = lvb.v0(i6, hvbVar);
                    }
                }
                s98Var.r.m(v0);
                paint.setColor(lvb.p1(0.1f, v0));
                ja8 a = ja8.a(i, F);
                a.a = pl.M(11.0f);
                a.d();
                s98Var.y = a;
                a.e(s98Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(boolean z, boolean z2) {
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
        dsb dsbVar;
        dsb dsbVar2;
        dsb dsbVar3;
        dsb dsbVar4;
        String str3;
        int i7;
        dsb dsbVar5;
        dsb dsbVar6;
        dsb dsbVar7;
        dsb dsbVar8;
        dsb dsbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ne2.t0(this.x0);
        tsb tsbVar = this.Q;
        if (tsbVar != null) {
            tsbVar.setVisibility((this.J != null || ((dsbVar7 = this.K) != null && dsbVar7.getVisibility() == 0) || (((dsbVar8 = this.O) != null && dsbVar8.getVisibility() == 0) || ((dsbVar9 = this.I) != null && dsbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        dsb dsbVar10 = this.Z;
        if (dsbVar10 != null) {
            dsbVar10.setVisibility(ne2.T(this.x0) ? 0 : 8);
        }
        dsb dsbVar11 = this.K;
        if (dsbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                dsbVar11.setVisibility(8);
            } else {
                dsbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ag6.M0(2131751346, "Discussion"), ag6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ne2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        dsb dsbVar12 = this.K;
                        if (isEmpty) {
                            dsbVar12.u(ag6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            dsbVar12.u(ag6.M0(2131751346, "Discussion"), a10.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = ne2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        dsb dsbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = ag6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            dsb dsbVar14 = this.R;
                            dsbVar13.u(M04, str4, false, R.drawable.msg_channel, dsbVar14 != null && dsbVar14.getVisibility() == 0);
                        } else {
                            String M05 = ag6.M0(2131748626, "LinkedChannel");
                            String i8 = a10.i("@", K2);
                            dsb dsbVar15 = this.R;
                            dsbVar13.u(M05, i8, false, R.drawable.msg_channel, dsbVar15 != null && dsbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        dsb dsbVar16 = this.I;
        if (dsbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                dsbVar16.setVisibility(8);
            } else {
                dsbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                dsb dsbVar17 = this.I;
                if (z4) {
                    dsbVar17.q(ag6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    dsbVar17.q(ag6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743516;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743517;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743520;
                    }
                    M0 = ag6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743515;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743518;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743519;
                    }
                    M0 = ag6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                dsb dsbVar18 = this.J;
                if (z6) {
                    String M06 = ag6.M0(2131752234, "ChannelType");
                    dsb dsbVar19 = this.O;
                    dsbVar18.u(M06, str5, false, R.drawable.msg_channel, (dsbVar19 != null && dsbVar19.getVisibility() == 0) || ((dsbVar3 = this.K) != null && dsbVar3.getVisibility() == 0) || ((dsbVar4 = this.R) != null && dsbVar4.getVisibility() == 0));
                } else {
                    String M07 = ag6.M0(2131749138, "GroupType");
                    dsb dsbVar20 = this.O;
                    dsbVar18.u(M07, str5, false, R.drawable.msg_groups, (dsbVar20 != null && dsbVar20.getVisibility() == 0) || ((dsbVar = this.K) != null && dsbVar.getVisibility() == 0) || ((dsbVar2 = this.R) != null && dsbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? ag6.M0(2131743525, "TypeLocationGroupEdit") : String.format(a10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), ne2.K(this.x0, false));
                dsb dsbVar21 = this.J;
                String M09 = ag6.M0(2131743526, "TypeLocationGroup");
                dsb dsbVar22 = this.O;
                dsbVar21.u(M09, M08, false, R.drawable.msg_channel, (dsbVar22 != null && dsbVar22.getVisibility() == 0) || ((dsbVar5 = this.K) != null && dsbVar5.getVisibility() == 0) || ((dsbVar6 = this.R) != null && dsbVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752185;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752189;
            }
            this.O.u(ag6.M0(2131752186, "ChatHistoryShort"), ag6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
            this.O.setEnabled(!this.F0);
            boolean z7 = (this.F0 || t0 || ((chatFull = this.y0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.O.getAlpha() <= 0.0f && !z7) {
                this.O.setVisibility(8);
                t0();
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
                dsb dsbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(dsbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new tk(this, arrayList, (byte) 9));
                    this.T0.addListener(new dx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(j63.h);
                    this.T0.start();
                } else {
                    dsbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                dsb dsbVar24 = this.V;
                if (dsbVar24 != null) {
                    if (dsbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, j0f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || ne2.Y(this.x0)) {
                    boolean T = ne2.T(this.x0);
                    dsb dsbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = ag6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        dsbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = ag6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        dsbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || ne2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = rh2.o0(tL_chatBannedRights) + i14;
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
                        dsb dsbVar26 = this.Y;
                        String M012 = ag6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        dsbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        dsb dsbVar27 = this.Y;
                        CharSequence M013 = ag6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        dsb dsbVar28 = this.Z;
                        dsbVar27.u(M013, format, false, R.drawable.msg_user_remove, (dsbVar28 == null || dsbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    dsb dsbVar29 = this.V;
                    if (dsbVar29 != null) {
                        CharSequence M014 = ag6.M0(2131748378, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        dsb dsbVar30 = this.Z;
                        dsbVar29.u(M014, format2, false, R.drawable.msg_requests, (dsbVar30 == null || dsbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    dsb dsbVar31 = this.U;
                    String M015 = ag6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    dsbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    dsb dsbVar32 = this.Y;
                    CharSequence M016 = ag6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    dsb dsbVar33 = this.Z;
                    dsbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (dsbVar33 == null || dsbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                dsb dsbVar34 = this.X;
                String M017 = ag6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = ne2.T(this.x0);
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
                dsbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || ne2.Y(this.x0)) {
                    dsb dsbVar35 = this.U;
                    String M018 = ag6.M0(2131752341, "ChannelMembers");
                    dsb dsbVar36 = this.Z;
                    dsbVar35.o(R.drawable.msg_groups, M018, dsbVar36 != null && dsbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    dsb dsbVar37 = this.Y;
                    if (z10) {
                        String M019 = ag6.M0(2131752419, null);
                        dsb dsbVar38 = this.Z;
                        dsbVar37.o(R.drawable.msg_chats_remove, M019, dsbVar38 != null && dsbVar38.getVisibility() == 0);
                    } else {
                        dsbVar37.o(R.drawable.msg_permissions, ag6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, ag6.M0(2131752247, "ChannelSubscribers"), true);
                    dsb dsbVar39 = this.Y;
                    String M020 = ag6.M0(2131752419, null);
                    dsb dsbVar40 = this.Z;
                    dsbVar39.o(R.drawable.msg_chats_remove, M020, dsbVar40 != null && dsbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, ag6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(ne2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !ne2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                dsb dsbVar41 = this.W;
                if (i17 > 0) {
                    dsbVar41.u(ag6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    dsbVar41.u(ag6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            y0(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        rl3 rl3Var;
        jk3 jk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof bw1) {
                    bw1 bw1Var = (bw1) fragmentStack.get(i);
                    if (bw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(bw1Var, false);
                        bw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, bw1Var)) {
                            rt7.e().j(bw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new f7c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof f7c)) {
                    f7c f7cVar = (f7c) fragmentStack.get(i);
                    if (f7cVar.f() != null && f7cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(f7cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof rl3) && (rl3Var = (rl3) fragmentStack.get(i)) != null && (jk3Var = rl3Var.H3) != null && jk3Var.c()) {
                    rl3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void w0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(ag6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(ag6.M0(2131752977, null), ag6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ne2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = ag6.M0(2131746053, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(ag6.M0(2131746061, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? ag6.M0(2131746053, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? ag6.M0(2131746053, null) : ag6.a0(null, null, 2131746058, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = ag6.M0(2131746060, null);
        }
        str = str2;
        this.P.u(ag6.M0(2131746061, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(ag6.M0(2131746770, null), ag6.M0(2131746760, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(ag6.M0(2131746770, null), t6b.b1(false, ag6.a0(null, null, 2131746744, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // as5
    public final void U() {
    }
}
