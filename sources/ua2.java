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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class ua2 extends e implements sr5, as7 {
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
    public fia H;
    public boolean H0;
    public qqb I;
    public boolean I0;
    public qqb J;
    public boolean J0;
    public qqb K;
    public boolean K0;
    public qqb L;
    public TLRPC.ChatReactions L0;
    public k88 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public qqb N;
    public boolean N0;
    public qqb O;
    public boolean O0;
    public qqb P;
    public boolean P0;
    public grb Q;
    public final ArrayList Q0;
    public qqb R;
    public final ra2 R0;
    public LinearLayout S;
    public l79 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public qqb U;
    public qqb V;
    public qqb W;
    public qqb X;
    public qqb Y;
    public qqb Z;
    public era a;
    public qqb a0;
    public pd b;
    public qqb b0;
    public UndoView c;
    public sa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public jc0 e;
    public osb e0;
    public y81 f;
    public qqb f0;
    public qqb g0;
    public AnimatorSet h;
    public pp2 h0;
    public grb i0;
    public qqb j0;
    public grb k0;
    public qqb l0;
    public qqb m0;
    public RadialProgressView n;
    public qqb n0;
    public qqb o0;
    public qqb p0;
    public qqb q0;
    public final oc0 r;
    public qqb r0;
    public final tr5 s;
    public grb s0;
    public grb t0;
    public qqb u0;
    public TLRPC.FileLocation v0;
    public nw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public y3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ua2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ra2(this);
        this.r = new oc0((stb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new tr5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new tr5((M0 == null || !ne2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fi4 fi4Var = new fi4(10);
        fi4Var.a.setTypeface(ol.o1("fonts/num.otf"));
        fi4Var.f = xtb.w0(null, xtb.Ck, false);
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // sr5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // sr5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // sr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.yj));
        hashSet.add(Integer.valueOf(xtb.xj));
        hashSet.add(Integer.valueOf(xtb.wj));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
    }

    public final boolean c0(boolean z) {
        nw3 nw3Var;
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
            nw3 nw3Var2 = this.w;
            if ((nw3Var2 != null && !this.D0.first_name.equals(nw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = pf6.M0(2131743367, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = pf6.M0(2131752956, null);
                    alertDialog$Builder.j(pf6.M0(2131754201, null), new oa2(this, b2));
                    alertDialog$Builder.g(pf6.M0(2131747294, null), new oa2(this, b));
                    showDialog(pdVar);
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
        if ((chatFull != null && ne2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((nw3Var = this.w) != null && !this.x0.title.equals(nw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = pf6.M0(2131743367, "UserRestrictionsApplyChanges");
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                if (this.J0) {
                    pdVar2.U = pf6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    pdVar2.U = pf6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(pf6.M0(2131754201, "ApplyTheme"), new oa2(this, (byte) 2));
                alertDialog$Builder2.g(pf6.M0(2131747294, "PassportDiscard"), new oa2(this, (byte) 3));
                showDialog(pdVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x1037  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x1044  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x10a6  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x10d2  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x10da  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x10ab  */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r22;
        int i;
        Context context2;
        CharSequence charSequence;
        Integer num;
        gz0 gz0Var;
        int i2;
        final ua2 ua2Var;
        int i3;
        int i4;
        rub rubVar;
        Integer num2;
        boolean z;
        CharSequence b1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        final byte b;
        TLRPC.User user;
        final ua2 ua2Var2;
        Context context3;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        qqb qqbVar;
        qqb qqbVar2;
        int i6;
        qqb qqbVar3;
        qqb qqbVar4;
        qqb qqbVar5;
        qqb qqbVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        int i8;
        float f;
        Context context4;
        float f2;
        final ua2 ua2Var3;
        TLRPC.ChatFull chatFull3;
        TLRPC.ChatFull chatFull4;
        final byte b2 = 1;
        setHasOwnBackground(true);
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        gz0 gz0Var2 = new gz0(this, context, (byte) 2);
        gz0Var2.setOnTouchListener(new d12((byte) 3));
        this.fragmentView = gz0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        y3a y3aVar = new y3a(context, this.x, this.resourceProvider, false);
        this.y = y3aVar;
        y3aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        gz0Var2.addView(this.y, tye.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(pf6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i9 = xtb.d6;
        vub.h(i9, null, linearLayout2);
        u1Var.addView(this.d, tye.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, tye.o(-1, -2));
        jc0 jc0Var = new jc0((byte) 3, context, this);
        this.e = jc0Var;
        jc0Var.setRoundRadius(this.F0 ? ol.M(16.0f) : ol.M(32.0f));
        byte b3 = 4;
        if (this.D0 != null || ne2.d(this.x0)) {
            jc0 jc0Var2 = this.e;
            boolean z3 = pf6.a0;
            frameLayout.addView(jc0Var2, tye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            y81 y81Var = new y81(this, context, paint, b3);
            this.f = y81Var;
            boolean z4 = pf6.a0;
            frameLayout.addView(y81Var, tye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(ol.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = pf6.a0;
            frameLayout.addView(radialProgressView2, tye.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    byte b5 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b4) {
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
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ua2Var4.w0;
                            qqb qqbVar7 = ua2Var4.I;
                            boolean z6 = qqbVar7 != null && qqbVar7.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b5);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
        } else {
            jc0 jc0Var3 = this.e;
            boolean z6 = pf6.a0;
            frameLayout.addView(jc0Var3, tye.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        nw3 nw3Var2 = new nw3(context, gz0Var2, this);
        this.w = nw3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            nw3Var2.setHint(pf6.L0(2131752997));
        } else if (this.J0) {
            nw3Var2.setHint(pf6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            nw3Var2.setHint(pf6.M0(2131749168, "GroupName"));
            r22 = false;
        }
        nw3 nw3Var3 = this.w;
        TLRPC.Chat chat3 = this.x0;
        nw3Var3.setEnabled((chat3 != null || ne2.d(chat3)) ? true : r22);
        nw3 nw3Var4 = this.w;
        nw3Var4.setFocusable(nw3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        nw3 nw3Var5 = this.w;
        boolean z7 = pf6.a0;
        frameLayout.addView(nw3Var5, tye.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, tye.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || ne2.d(this.x0)) {
            sa2 sa2Var = new sa2(context);
            this.c0 = sa2Var;
            vub.Q(sa2Var, xtb.L0(r22), null, vub.M(xtb.i6));
            this.c0.g(xtb.v6, xtb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    byte b5 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ua2Var4.w0;
                            qqb qqbVar7 = ua2Var4.I;
                            boolean z62 = qqbVar7 != null && qqbVar7.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b5);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, tye.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        vub.E(this.F, xtb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i10 = xtb.G6;
        vub.X(editTextBoldCursor2, i10, null);
        int i11 = r22;
        this.F.setPadding(i11, i11, i11, ol.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(pf6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || ne2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(es7.d4)});
        this.F.setHint(pf6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        vub.u(this.F, i10);
        this.F.setCursorSize(ol.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, tye.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, tye.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new gj1((byte) 1));
        fia fiaVar = new fia(context);
        this.H = fiaVar;
        u1Var.addView(fiaVar, tye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, tye.o(-1, -2));
        TLRPC.Chat chat4 = this.x0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull4 = this.y0) == null || chatFull4.can_set_location)) {
                qqb qqbVar7 = new qqb(context);
                this.I = qqbVar7;
                vub.Q(qqbVar7, xtb.L0(true), vub.M(i9), vub.M(xtb.i6));
                this.G.addView(this.I, tye.o(-1, -2));
                final byte b5 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b5;
                        byte b52 = 4;
                        dr5 dr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b42) {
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
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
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
                                ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ol.I1(ua2Var4)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                qqb qqbVar72 = ua2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                jb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                oo8 oo8Var = new oo8(ua2Var4.w0);
                                oo8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                yf5Var.c = ua2Var4.M0;
                                yf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(yf5Var);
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
                                co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                co6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(co6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                    ue2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                Bundle j6 = ny6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull3 = this.y0) == null || chatFull3.can_set_username)) {
                qqb qqbVar8 = new qqb(context);
                this.J = qqbVar8;
                vub.Q(qqbVar8, xtb.L0(true), vub.M(i9), vub.M(xtb.i6));
                this.G.addView(this.J, tye.o(-1, -2));
                final byte b6 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b6;
                        byte b52 = 4;
                        dr5 dr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b42) {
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
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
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
                                ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ol.I1(ua2Var4)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                qqb qqbVar72 = ua2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                jb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                oo8 oo8Var = new oo8(ua2Var4.w0);
                                oo8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                yf5Var.c = ua2Var4.M0;
                                yf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(yf5Var);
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
                                co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                co6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(co6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                    ue2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                Bundle j6 = ny6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.T(this.x0) && ((this.J0 && ne2.y(1, this.x0)) || (!this.J0 && ne2.y(0, this.x0)))) {
                qqb qqbVar9 = new qqb(context);
                this.K = qqbVar9;
                vub.Q(qqbVar9, xtb.L0(true), vub.M(i9), vub.M(xtb.i6));
                this.G.addView(this.K, tye.o(-1, -2));
                final byte b7 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b7;
                        byte b52 = 4;
                        dr5 dr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b42) {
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
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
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
                                ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ol.I1(ua2Var4)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                qqb qqbVar72 = ua2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                jb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                oo8 oo8Var = new oo8(ua2Var4.w0);
                                oo8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                yf5Var.c = ua2Var4.M0;
                                yf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(yf5Var);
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
                                co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                co6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(co6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                    ue2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                Bundle j6 = ny6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.V(this.x0) && this.J0 && ne2.y(1, this.x0)) {
                qqb qqbVar10 = new qqb(context);
                this.L = qqbVar10;
                vub.Q(qqbVar10, xtb.L0(true), vub.M(i9), vub.M(xtb.i6));
                this.L.s(pf6.L0(2131746810), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.G.addView(this.L, tye.o(-1, -2));
                final byte b8 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b8;
                        byte b52 = 4;
                        dr5 dr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b42) {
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
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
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
                                ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ol.I1(ua2Var4)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                qqb qqbVar72 = ua2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                jb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                oo8 oo8Var = new oo8(ua2Var4.w0);
                                oo8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                yf5Var.c = ua2Var4.M0;
                                yf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(yf5Var);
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
                                co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                co6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(co6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                    ue2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                Bundle j6 = ny6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (ne2.V(this.x0) && ne2.d(this.x0)) {
                i = i9;
                charSequence = "";
                gz0Var = gz0Var2;
                i8 = 12;
                i3 = -1;
                f = -2.0f;
                k88 k88Var = new k88(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = k88Var;
                vub.Q(k88Var, xtb.L0(true), vub.M(i), vub.M(xtb.i6));
                this.G.addView(this.M, tye.o(-1, -2));
                final byte b9 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b9;
                        byte b52 = 4;
                        dr5 dr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b42) {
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
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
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
                                ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ol.I1(ua2Var4)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                qqb qqbVar72 = ua2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                jb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                oo8 oo8Var = new oo8(ua2Var4.w0);
                                oo8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                yf5Var.c = ua2Var4.M0;
                                yf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(yf5Var);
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
                                co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                co6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(co6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                    ue2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                Bundle j6 = ny6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i = i9;
                charSequence = "";
                gz0Var = gz0Var2;
                i8 = 12;
                f = -2.0f;
                i3 = i7;
            }
            if (!ne2.V(this.x0) || ne2.Y(this.x0)) {
                context4 = context;
                num = 1;
                f2 = f;
                i2 = i8;
                ua2Var3 = this;
            } else {
                long j4 = -this.x0.id;
                num = 1;
                qqb qqbVar11 = new qqb(23, this.resourceProvider, context, false, true);
                context4 = context;
                this.N = qqbVar11;
                vub.Q(qqbVar11, xtb.L0(true), vub.M(i), vub.M(xtb.i6));
                this.N.n(R.drawable.msg_translate, pf6.L0(2131752424), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j4, new qic(this) { // from class: ma2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b11 = b10;
                        ua2 ua2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ua2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ua2Var4.getMessagesController().l4.d2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ua2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, tye.o(i3, -2));
                i2 = i8;
                f2 = f;
                ua2Var3 = this;
                this.N.setOnClickListener(new kg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!ua2Var3.J0 && ne2.w(2, ua2Var3.x0) && (ne2.T(ua2Var3.x0) || ua2Var3.x0.creator)) {
                qqb qqbVar12 = new qqb(context4);
                ua2Var3.O = qqbVar12;
                vub.Q(qqbVar12, xtb.L0(true), vub.M(i), vub.M(xtb.i6));
                ua2Var3.G.addView(ua2Var3.O, tye.o(i3, -2));
                ua2Var3.O.setOnClickListener(new rc1((Object) ua2Var3, (Object) context4, (byte) 15));
            }
            if (ne2.n0(ua2Var3.x0) && ne2.N(ua2Var3.x0) && !ne2.Y(ua2Var3.x0)) {
                final byte b11 = 1;
                zg7.s1(ua2Var3.currentAccount).G0().a(-ua2Var3.x0.id, new qic(ua2Var3) { // from class: ma2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var3;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b112 = b11;
                        ua2 ua2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ua2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ua2Var4.getMessagesController().l4.d2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ua2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                Context context5 = context4;
                ua2Var = this;
                k88 k88Var2 = new k88(ua2Var3.currentAccount, -ua2Var3.x0.id, getResourceProvider(), context5);
                ua2Var.M = k88Var2;
                vub.Q(k88Var2, xtb.L0(true), vub.M(i), vub.M(xtb.i6));
                ua2Var.G.addView(ua2Var.M, tye.o(i3, -2));
                final byte b12 = 20;
                ua2Var.M.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b12;
                        byte b52 = 4;
                        dr5 dr5Var = null;
                        ua2 ua2Var4 = this.b;
                        switch (b42) {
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
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ua2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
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
                                ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                break;
                            case 4:
                                ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                break;
                            case 5:
                                ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                break;
                            case 6:
                                ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                break;
                            case 10:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                break;
                            case 11:
                                k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                break;
                            case 12:
                                ua2Var4.n0();
                                break;
                            case 13:
                                ua2Var4.i0();
                                break;
                            case 14:
                                ua2 ua2Var5 = this.b;
                                qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ol.I1(ua2Var4)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = ua2Var4.w0;
                                qqb qqbVar72 = ua2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                jb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                oo8 oo8Var = new oo8(ua2Var4.w0);
                                oo8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                yf5Var.c = ua2Var4.M0;
                                yf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(yf5Var);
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
                                co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                co6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(co6Var);
                                break;
                            case 23:
                                if (!ne2.V(ua2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ua2Var4.w0);
                                    ue2 ue2Var = new ue2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                    ue2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ue2Var.a == null) {
                                            ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                        }
                                        ue2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                Bundle j6 = ny6.j(9, "chatMode");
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
                qqb qqbVar13 = new qqb(23, null, context, false, true);
                context2 = context;
                ua2Var.R = qqbVar13;
                vub.Q(qqbVar13, xtb.L0(true), vub.M(i), vub.M(xtb.i6));
                ua2Var.R.n(R.drawable.msg_topics, pf6.L0(2131752239), ua2Var.F0);
                ua2Var.R.getCheckBox().setIcon(ua2Var.G0 ? 0 : R.drawable.permission_locked);
                ua2Var.G.addView(ua2Var.R, tye.c(f2, i3));
                ua2Var.R.setOnClickListener(new rc1((Object) ua2Var, (Object) frameLayout, (byte) 16));
            }
            ua2Var.t0();
        } else {
            i = i9;
            context2 = context;
            charSequence = "";
            num = 1;
            gz0Var = gz0Var2;
            i2 = 12;
            ua2Var = this;
            i3 = -1;
        }
        ua2Var.simpleActionBar.E();
        if (ua2Var.D0 != null || ne2.d(ua2Var.x0) || ua2Var.O != null) {
            ua2Var.a = ua2Var.simpleActionBar.C(pf6.L0(2131745661));
        }
        if (ua2Var.I == null && ua2Var.O == null && ua2Var.J == null && ua2Var.K == null && ua2Var.R == null) {
            i4 = -2;
        } else {
            grb grbVar = new grb(i2, ua2Var.resourceProvider, context2);
            ua2Var.Q = grbVar;
            if (ua2Var.R != null) {
                grbVar.setText(pf6.L0(2131750540));
            } else {
                grbVar.setFixedSize(i2);
            }
            i4 = -2;
            u1Var.addView(ua2Var.Q, tye.o(i3, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ua2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(ua2Var.S, tye.o(i3, i4));
        final byte b13 = 8;
        if (ua2Var.x0 != null) {
            qqb qqbVar14 = new qqb(context2);
            ua2Var.Y = qqbVar14;
            eg0 L0 = xtb.L0(false);
            int i12 = xtb.i6;
            rubVar = null;
            vub.Q(qqbVar14, L0, null, vub.M(i12));
            qqb qqbVar15 = ua2Var.Y;
            if (!ne2.T(ua2Var.x0)) {
                TLRPC.Chat chat5 = ua2Var.x0;
                if (!chat5.creator && (!ne2.N(chat5) || !ne2.d(ua2Var.x0))) {
                    i5 = 8;
                    qqbVar15.setVisibility(i5);
                    final byte b14 = 21;
                    ua2Var.Y.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b14;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j6 = ny6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    qqb qqbVar16 = new qqb(context2);
                    ua2Var.W = qqbVar16;
                    vub.Q(qqbVar16, xtb.L0(false), null, vub.M(i12));
                    final byte b15 = 22;
                    ua2Var.W.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b15;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j6 = ny6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    qqb qqbVar17 = new qqb(context2);
                    ua2Var.P = qqbVar17;
                    vub.Q(qqbVar17, xtb.L0(false), null, vub.M(i12));
                    final byte b16 = 23;
                    ua2Var.P.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b16;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j6 = ny6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    if (ne2.y(28, ua2Var.x0)) {
                        qqb qqbVar18 = new qqb(context2);
                        ua2Var.f0 = qqbVar18;
                        vub.Q(qqbVar18, xtb.L0(false), null, vub.M(i12));
                        final byte b17 = 24;
                        ua2Var.f0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b17;
                                byte b52 = 4;
                                dr5 dr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b42) {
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
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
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
                                        ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ol.I1(ua2Var4)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        qqb qqbVar72 = ua2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        jb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                        oo8 oo8Var = new oo8(ua2Var4.w0);
                                        oo8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                        yf5Var.c = ua2Var4.M0;
                                        yf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(yf5Var);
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
                                        co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        co6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(co6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                            ue2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                        Bundle j6 = ny6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                        ua2Var.d0();
                    }
                    qqb qqbVar19 = new qqb(context2);
                    ua2Var.X = qqbVar19;
                    final byte b18 = 0;
                    vub.Q(qqbVar19, xtb.L0(false), null, vub.M(i12));
                    ua2Var.X.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b18;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j6 = ny6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    qqb qqbVar20 = new qqb(context2);
                    ua2Var.U = qqbVar20;
                    vub.Q(qqbVar20, xtb.L0(false), null, vub.M(i12));
                    final byte b19 = 2;
                    ua2Var.U.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b19;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j6 = ny6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    if (!ne2.V(ua2Var.x0)) {
                        qqb qqbVar21 = new qqb(context2);
                        ua2Var.V = qqbVar21;
                        vub.Q(qqbVar21, xtb.L0(false), null, vub.M(i12));
                        final byte b20 = 3;
                        ua2Var.V.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b20;
                                byte b52 = 4;
                                dr5 dr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b42) {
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
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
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
                                        ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ol.I1(ua2Var4)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        qqb qqbVar72 = ua2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        jb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                        oo8 oo8Var = new oo8(ua2Var4.w0);
                                        oo8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                        yf5Var.c = ua2Var4.M0;
                                        yf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(yf5Var);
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
                                        co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        co6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(co6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                            ue2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                        Bundle j6 = ny6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    qqb qqbVar22 = new qqb(context2);
                    ua2Var.a0 = qqbVar22;
                    qqbVar22.o(R.drawable.menu_feature_premium, b0(pf6.L0(2131752438)), false);
                    vub.Q(ua2Var.a0, xtb.L0(false), null, vub.M(i12));
                    final byte b21 = 4;
                    ua2Var.a0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b21;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j6 = ny6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    ua2Var.a0.setVisibility(8);
                    if (!ne2.T(ua2Var.x0) || ua2Var.x0.gigagroup) {
                        qqb qqbVar23 = new qqb(context2);
                        ua2Var.Z = qqbVar23;
                        qqbVar23.o(R.drawable.msg_log, pf6.L0(2131751036), false);
                        vub.Q(ua2Var.Z, xtb.L0(false), null, vub.M(i12));
                        final byte b22 = 5;
                        ua2Var.Z.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b22;
                                byte b52 = 4;
                                dr5 dr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b42) {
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
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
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
                                        ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ol.I1(ua2Var4)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        qqb qqbVar72 = ua2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        jb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                        oo8 oo8Var = new oo8(ua2Var4.w0);
                                        oo8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                        yf5Var.c = ua2Var4.M0;
                                        yf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(yf5Var);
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
                                        co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        co6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(co6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                            ue2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                        Bundle j6 = ny6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (ne2.R(ua2Var.x0)) {
                        qqb qqbVar24 = new qqb(context2);
                        ua2Var.b0 = qqbVar24;
                        qqbVar24.o(R.drawable.msg_stats, pf6.L0(2131744534), true);
                        vub.Q(ua2Var.b0, xtb.L0(false), null, vub.M(i12));
                        final byte b23 = 6;
                        ua2Var.b0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b23;
                                byte b52 = 4;
                                dr5 dr5Var = null;
                                ua2 ua2Var4 = this.b;
                                switch (b42) {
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
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ua2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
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
                                        ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                        break;
                                    case 4:
                                        ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                        break;
                                    case 5:
                                        ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                        break;
                                    case 6:
                                        ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                        break;
                                    case 12:
                                        ua2Var4.n0();
                                        break;
                                    case 13:
                                        ua2Var4.i0();
                                        break;
                                    case 14:
                                        ua2 ua2Var5 = this.b;
                                        qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ol.I1(ua2Var4)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        qqb qqbVar72 = ua2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                        TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                        jb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                        oo8 oo8Var = new oo8(ua2Var4.w0);
                                        oo8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                        yf5Var.c = ua2Var4.M0;
                                        yf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(yf5Var);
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
                                        co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        co6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(co6Var);
                                        break;
                                    case 23:
                                        if (!ne2.V(ua2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ua2Var4.w0);
                                            ue2 ue2Var = new ue2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                            ue2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ue2Var.a == null) {
                                                    ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                                }
                                                ue2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                        Bundle j6 = ny6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ua2Var.S.addView(ua2Var.P, tye.o(i3, -2));
                    qqbVar = ua2Var.f0;
                    if (qqbVar != null) {
                        ua2Var.S.addView(qqbVar, tye.o(i3, -2));
                    }
                    if (!ua2Var.J0 && !ua2Var.x0.gigagroup) {
                        ua2Var.S.addView(ua2Var.Y, tye.o(i3, -2));
                    }
                    if (!ua2Var.J0) {
                        ua2Var.S.addView(ua2Var.W, tye.o(i3, -2));
                    }
                    ua2Var.S.addView(ua2Var.X, tye.o(i3, -2));
                    ua2Var.S.addView(ua2Var.U, tye.o(i3, -2));
                    qqbVar2 = ua2Var.V;
                    if (qqbVar2 != null && (chatFull2 = ua2Var.y0) != null && chatFull2.requests_pending > 0) {
                        ua2Var.S.addView(qqbVar2, tye.o(i3, -2));
                    }
                    if (ua2Var.J0) {
                        ua2Var.S.addView(ua2Var.W, tye.o(i3, -2));
                    }
                    if (!ua2Var.J0 || ua2Var.x0.gigagroup) {
                        i6 = -2;
                        ua2Var.S.addView(ua2Var.Y, tye.o(i3, -2));
                    } else {
                        i6 = -2;
                    }
                    qqbVar3 = ua2Var.b0;
                    if (qqbVar3 != null) {
                        ua2Var.S.addView(qqbVar3, tye.o(i3, i6));
                    }
                    qqbVar4 = ua2Var.Z;
                    if (qqbVar4 != null) {
                        ua2Var.S.addView(qqbVar4, tye.o(i3, i6));
                    }
                    qqbVar5 = ua2Var.a0;
                    if (qqbVar5 != null) {
                        ua2Var.S.addView(qqbVar5, tye.o(i3, i6));
                    }
                    if (ua2Var.a0 != null && ua2Var.getMessagesController().l4.L2.f() && ne2.V(ua2Var.x0)) {
                        ua2Var.a0.setVisibility(0);
                    }
                    qqbVar6 = ua2Var.Z;
                    if (qqbVar6 != null) {
                        qqb qqbVar25 = ua2Var.a0;
                        qqbVar6.setNeedDivider(qqbVar25 != null && qqbVar25.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            qqbVar15.setVisibility(i5);
            final byte b142 = 21;
            ua2Var.Y.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b142;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar162 = new qqb(context2);
            ua2Var.W = qqbVar162;
            vub.Q(qqbVar162, xtb.L0(false), null, vub.M(i12));
            final byte b152 = 22;
            ua2Var.W.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b152;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar172 = new qqb(context2);
            ua2Var.P = qqbVar172;
            vub.Q(qqbVar172, xtb.L0(false), null, vub.M(i12));
            final byte b162 = 23;
            ua2Var.P.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b162;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (ne2.y(28, ua2Var.x0)) {
            }
            qqb qqbVar192 = new qqb(context2);
            ua2Var.X = qqbVar192;
            final byte b182 = 0;
            vub.Q(qqbVar192, xtb.L0(false), null, vub.M(i12));
            ua2Var.X.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b182;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar202 = new qqb(context2);
            ua2Var.U = qqbVar202;
            vub.Q(qqbVar202, xtb.L0(false), null, vub.M(i12));
            final byte b192 = 2;
            ua2Var.U.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b192;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (!ne2.V(ua2Var.x0)) {
            }
            qqb qqbVar222 = new qqb(context2);
            ua2Var.a0 = qqbVar222;
            qqbVar222.o(R.drawable.menu_feature_premium, b0(pf6.L0(2131752438)), false);
            vub.Q(ua2Var.a0, xtb.L0(false), null, vub.M(i12));
            final byte b212 = 4;
            ua2Var.a0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b212;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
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
            qqb qqbVar232 = new qqb(context2);
            ua2Var.Z = qqbVar232;
            qqbVar232.o(R.drawable.msg_log, pf6.L0(2131751036), false);
            vub.Q(ua2Var.Z, xtb.L0(false), null, vub.M(i12));
            final byte b222 = 5;
            ua2Var.Z.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b222;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (ne2.R(ua2Var.x0)) {
            }
            ua2Var.S.addView(ua2Var.P, tye.o(i3, -2));
            qqbVar = ua2Var.f0;
            if (qqbVar != null) {
            }
            if (!ua2Var.J0) {
                ua2Var.S.addView(ua2Var.Y, tye.o(i3, -2));
            }
            if (!ua2Var.J0) {
            }
            ua2Var.S.addView(ua2Var.X, tye.o(i3, -2));
            ua2Var.S.addView(ua2Var.U, tye.o(i3, -2));
            qqbVar2 = ua2Var.V;
            if (qqbVar2 != null) {
                ua2Var.S.addView(qqbVar2, tye.o(i3, -2));
            }
            if (ua2Var.J0) {
            }
            if (ua2Var.J0) {
            }
            i6 = -2;
            ua2Var.S.addView(ua2Var.Y, tye.o(i3, -2));
            qqbVar3 = ua2Var.b0;
            if (qqbVar3 != null) {
            }
            qqbVar4 = ua2Var.Z;
            if (qqbVar4 != null) {
            }
            qqbVar5 = ua2Var.a0;
            if (qqbVar5 != null) {
            }
            if (ua2Var.a0 != null) {
                ua2Var.a0.setVisibility(0);
            }
            qqbVar6 = ua2Var.Z;
            if (qqbVar6 != null) {
            }
        } else {
            rubVar = null;
        }
        if (ua2Var.D0 != null) {
            qqb qqbVar26 = new qqb(context2);
            ua2Var.l0 = qqbVar26;
            eg0 L02 = xtb.L0(false);
            int i13 = xtb.i6;
            vub.Q(qqbVar26, L02, rubVar, vub.M(i13));
            ua2Var.l0.setPrioritizeTitleOverValue(true);
            ua2Var.S.addView(ua2Var.l0, tye.o(i3, -2));
            final byte b24 = 7;
            ua2Var.l0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b24;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            ua2Var.w0();
            qqb qqbVar27 = new qqb(context2);
            ua2Var.o0 = qqbVar27;
            vub.Q(qqbVar27, xtb.L0(false), rubVar, vub.M(i13));
            ua2Var.o0.s(b0(pf6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            ua2Var.S.addView(ua2Var.o0, tye.o(i3, -2));
            ua2Var.o0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b13;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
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
                qqb qqbVar28 = ua2Var.o0;
                if (userFull.starref_program == null) {
                    format = pf6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r1.commission_permille / 10.0f));
                }
                qqbVar28.w(format, z2);
            }
            if (!ua2Var.getMessagesController().l4.K2.f()) {
                ua2Var.o0.setVisibility(8);
            }
            qqb qqbVar29 = new qqb(context2);
            ua2Var.p0 = qqbVar29;
            vub.Q(qqbVar29, xtb.L0(false), rubVar, vub.M(i13));
            ua2Var.p0.o(R.drawable.msg_log, pf6.L0(2131753077), true);
            ua2Var.S.addView(ua2Var.p0, tye.o(i3, -2));
            final byte b25 = 9;
            ua2Var.p0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b25;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar30 = new qqb(context2);
            ua2Var.q0 = qqbVar30;
            vub.Q(qqbVar30, xtb.L0(false), rubVar, vub.M(i13));
            ua2Var.q0.o(R.drawable.msg_media, pf6.L0(2131753078), true);
            ua2Var.S.addView(ua2Var.q0, tye.o(i3, -2));
            final byte b26 = 10;
            ua2Var.q0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b26;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar31 = new qqb(context2);
            ua2Var.r0 = qqbVar31;
            vub.Q(qqbVar31, xtb.L0(false), rubVar, vub.M(i13));
            ua2Var.r0.o(R.drawable.msg_bot, pf6.L0(2131753086), true);
            ua2Var.S.addView(ua2Var.r0, tye.o(i3, -2));
            final byte b27 = 11;
            ua2Var.r0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b27;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat6 = ua2Var.x0;
        if (chat6 != null) {
            if (!ne2.N(chat6)) {
                ua2Var.S.setVisibility(8);
                ua2Var.H.setVisibility(8);
            }
            u1Var.addView(new fia(context2), tye.o(i3, -2));
        } else if (ua2Var.D0 != null) {
            ua2Var.s0 = new grb(12, ua2Var.resourceProvider, context2);
            String L03 = pf6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != i3) {
                valueOf.setSpan(new ta2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ua2Var.s0.setText(valueOf);
            u1Var.addView(ua2Var.s0, tye.o(i3, -2));
            qqb qqbVar32 = new qqb(context2);
            ua2Var.u0 = qqbVar32;
            eg0 L04 = xtb.L0(true);
            rub M = vub.M(i);
            int i14 = xtb.i6;
            vub.Q(qqbVar32, L04, M, vub.M(i14));
            ua2Var.u0.o(R.drawable.menu_factcheck, pf6.L0(2131752902), false);
            qqb qqbVar33 = ua2Var.u0;
            int i15 = xtb.q6;
            qqbVar33.g(i15, i15);
            u1Var.addView(ua2Var.u0, tye.o(i3, -2));
            final byte b28 = 13;
            ua2Var.u0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b28;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j6 = ny6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            grb grbVar2 = new grb(12, ua2Var.resourceProvider, context2);
            ua2Var.t0 = grbVar2;
            grbVar2.setFixedSize(12);
            u1Var.addView(ua2Var.t0, tye.o(i3, -2));
            qqb qqbVar34 = ua2Var.u0;
            TLRPC.UserFull userFull2 = ua2Var.E0;
            qqbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            grb grbVar3 = ua2Var.t0;
            TLRPC.UserFull userFull3 = ua2Var.E0;
            grbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ua2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ua2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(ua2Var.T, tye.o(i3, -2));
                gj5 gj5Var = new gj5(context2);
                gj5Var.setText(pf6.L0(2131753097));
                ua2Var.T.addView(gj5Var, tye.o(i3, -2));
                qqb qqbVar35 = new qqb(context2);
                ua2Var.m0 = qqbVar35;
                vub.Q(qqbVar35, xtb.L0(false), rubVar, vub.M(i14));
                ua2Var.m0.setPrioritizeTitleOverValue(true);
                ua2Var.T.addView(ua2Var.m0, tye.o(i3, -2));
                final iu0 g = iu0.g(ua2Var.currentAccount);
                final byte b29 = 0;
                ua2Var.m0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ja2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b30 = b29;
                        iu0 iu0Var = g;
                        ua2 ua2Var4 = this.b;
                        switch (b30) {
                            case 0:
                                long j5 = ua2Var4.C0;
                                if (iu0Var.h(j5, false) != null) {
                                    ua2Var4.presentFragment(new yt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ua2Var4.C0;
                                if (iu0Var.h(j6, false) != null) {
                                    ua2Var4.presentFragment(new yt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i16 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i16 > 0) {
                        double d = i16 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) ol.p0((int) d, 0));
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
                    ua2Var.m0.s(pf6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new ye6(ol.M(30.0f), ua2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    ua2Var.m0.s(pf6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                }
                ua2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                qqb qqbVar36 = new qqb(context2);
                ua2Var.n0 = qqbVar36;
                vub.Q(qqbVar36, xtb.L0(false), null, vub.M(i14));
                final byte b30 = 1;
                ua2Var.n0.setPrioritizeTitleOverValue(true);
                ua2Var.T.addView(ua2Var.n0, tye.o(-1, -2));
                ua2Var.n0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ja2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b302 = b30;
                        iu0 iu0Var = g;
                        ua2 ua2Var4 = this.b;
                        switch (b302) {
                            case 0:
                                long j5 = ua2Var4.C0;
                                if (iu0Var.h(j5, false) != null) {
                                    ua2Var4.presentFragment(new yt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ua2Var4.C0;
                                if (iu0Var.h(j6, false) != null) {
                                    ua2Var4.presentFragment(new yt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    qqb qqbVar37 = ua2Var.n0;
                    String L05 = pf6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = f5b.b1(false, TextUtils.concat("XTR", f5b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    qqbVar37.s(L05, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new ye6(ol.M(30.0f), ua2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    ua2Var.n0.s(pf6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ua2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                grb grbVar4 = new grb(12, ua2Var.getResourceProvider(), context2);
                grbVar4.setFixedSize(12);
                num2 = num;
                grbVar4.setTag(R.id.fit_width_tag, num2);
                u1Var.addView(grbVar4, tye.o(-1, 12));
                ua2Var.T.setVisibility((ua2Var.n0.getVisibility() == 0 || ua2Var.m0.getVisibility() == 0) ? 0 : 8);
                chat = ua2Var.x0;
                b = 14;
                if ((chat == null && chat.creator) || ((user = ua2Var.D0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = ua2Var.D0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z8 = ua2Var.D0 != null;
                    if (j6 != 0) {
                        pp2 pp2Var = new pp2(context2, ua2Var.resourceProvider);
                        ua2Var.h0 = pp2Var;
                        pp2Var.a(ua2Var.currentAccount, ua2Var.getMessagesController().M0(Long.valueOf(j6)));
                        pp2 pp2Var2 = ua2Var.h0;
                        final byte b31 = 0;
                        eg0 L06 = xtb.L0(false);
                        int i17 = xtb.i6;
                        vub.Q(pp2Var2, L06, null, vub.M(i17));
                        ua2Var.h0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ka2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        ua2 ua2Var4 = this.b;
                                        zg7 messagesController = ua2Var4.getMessagesController();
                                        long j7 = j6;
                                        if (!ne2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            ua2Var4.showDialog(new nq2(ua2Var4, j7, null, null));
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new np2(ny6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new gp2(ny6.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        u1Var.addView(ua2Var.h0, tye.o(-1, -2));
                        qqb qqbVar38 = new qqb(context2);
                        ua2Var.j0 = qqbVar38;
                        qqbVar38.o(R.drawable.outline_community_remove_24, pf6.L0(z8 ? 2131751841 : ua2Var.J0 ? 2131751840 : 2131751839), false);
                        qqb qqbVar39 = ua2Var.j0;
                        int i18 = xtb.p7;
                        qqbVar39.g(i18, i18);
                        vub.Q(ua2Var.j0, xtb.L0(false), null, vub.M(i17));
                        qqb qqbVar40 = ua2Var.j0;
                        ua2Var2 = ua2Var;
                        context3 = context;
                        qqbVar40.setOnClickListener(new View.OnClickListener() { // from class: la2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = pf6.M0(2131751872, null);
                                ua2 ua2Var4 = ua2.this;
                                qj.s0(ua2Var4, M0, pf6.M0(z8 ? 2131751874 : ua2Var4.J0 ? 2131751873 : 2131751871, null), pf6.M0(2131746035, null), true, new t30(ua2Var4, j5, j6, (byte) 2));
                            }
                        });
                        u1Var.addView(ua2Var2.j0, tye.o(-1, -2));
                        grb grbVar5 = new grb(12, ua2Var2.getResourceProvider(), context3);
                        ua2Var2.k0 = grbVar5;
                        grbVar5.setFixedSize(14);
                        ua2Var2.k0.setTag(R.id.fit_width_tag, num2);
                        u1Var.addView(ua2Var2.k0, tye.o(-1, 14));
                    } else {
                        ua2Var2 = ua2Var;
                        context3 = context2;
                        qqb qqbVar41 = new qqb(context3);
                        ua2Var2.g0 = qqbVar41;
                        qqbVar41.g(xtb.v6, xtb.u6);
                        vub.V(ua2Var2.g0.getTextView(), xtb.Zl);
                        vub.Q(ua2Var2.g0, xtb.L0(false), null, vub.M(xtb.i6));
                        ua2Var2.g0.o(R.drawable.msg_groups, pf6.L0(z8 ? 2131751938 : ua2Var2.J0 ? 2131751936 : 2131751933), false);
                        final byte b32 = 1;
                        ua2Var2.g0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ka2
                            public final /* synthetic */ ua2 b;

                            {
                                this.b = ua2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b32) {
                                    case 0:
                                        ua2 ua2Var4 = this.b;
                                        zg7 messagesController = ua2Var4.getMessagesController();
                                        long j7 = j5;
                                        if (!ne2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            ua2Var4.showDialog(new nq2(ua2Var4, j7, null, null));
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new np2(ny6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new gp2(ny6.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        grb grbVar6 = new grb(12, ua2Var2.resourceProvider, context3);
                        ua2Var2.i0 = grbVar6;
                        grbVar6.setText(pf6.L0(z8 ? 2131751937 : ua2Var2.J0 ? 2131751935 : 2131751932));
                        u1Var.addView(ua2Var2.g0, tye.o(-1, -2));
                        u1Var.addView(ua2Var2.i0, tye.o(-1, -2));
                    }
                } else {
                    ua2Var2 = ua2Var;
                    context3 = context2;
                }
                chat2 = ua2Var2.x0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    ua2Var2.d0 = frameLayout2;
                    u1Var.addView(frameLayout2, tye.o(-1, -2));
                    osb osbVar = new osb(context3);
                    ua2Var2.e0 = osbVar;
                    vub.X(osbVar.getTextView(), xtb.p7, null);
                    vub.Q(ua2Var2.e0, xtb.L0(false), null, vub.M(xtb.i6));
                    if (ua2Var2.D0 == null) {
                        ua2Var2.e0.b(pf6.L0(2131751523), false);
                    } else {
                        boolean z9 = ua2Var2.J0;
                        osb osbVar2 = ua2Var2.e0;
                        if (z9) {
                            osbVar2.b(pf6.L0(2131752388), false);
                        } else {
                            osbVar2.b(pf6.L0(2131751529), false);
                        }
                    }
                    ua2Var2.d0.addView(ua2Var2.e0, tye.c(-2.0f, -1));
                    ua2Var2.e0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b;
                            byte b52 = 4;
                            dr5 dr5Var = null;
                            ua2 ua2Var4 = this.b;
                            switch (b42) {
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
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ua2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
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
                                    ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                                    break;
                                case 4:
                                    ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                                    break;
                                case 5:
                                    ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                                    break;
                                case 6:
                                    ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                                    break;
                                case 12:
                                    ua2Var4.n0();
                                    break;
                                case 13:
                                    ua2Var4.i0();
                                    break;
                                case 14:
                                    ua2 ua2Var5 = this.b;
                                    qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ol.I1(ua2Var4)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    qqb qqbVar72 = ua2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                                    TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                                    jb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                                    oo8 oo8Var = new oo8(ua2Var4.w0);
                                    oo8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                                    yf5Var.c = ua2Var4.M0;
                                    yf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(yf5Var);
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
                                    co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    co6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(co6Var);
                                    break;
                                case 23:
                                    if (!ne2.V(ua2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ua2Var4.w0);
                                        ue2 ue2Var = new ue2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                        ue2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ue2Var.a == null) {
                                                ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                            }
                                            ue2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                                    Bundle j62 = ny6.j(9, "chatMode");
                                    j62.putLong("chat_id", ua2Var4.w0);
                                    j62.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j62));
                                    break;
                            }
                        }
                    });
                    u1Var.addView(new fia(context3), tye.o(-1, -2));
                }
                UndoView undoView = new UndoView(context3);
                ua2Var2.c = undoView;
                gz0Var.addView(undoView, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                nw3 nw3Var6 = ua2Var2.w;
                TLRPC.User user4 = ua2Var2.D0;
                nw3Var6.setText(sx3.l(user4 == null ? ix2.p(user4) : ua2Var2.x0.title, ua2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                nw3 nw3Var7 = ua2Var2.w;
                nw3Var7.setSelection(nw3Var7.p());
                chatFull = ua2Var2.y0;
                if (chatFull == null) {
                    ua2Var2.F.setText(chatFull.about);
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
        }
        num2 = num;
        chat = ua2Var.x0;
        b = 14;
        if (chat == null) {
        }
        ua2Var2 = ua2Var;
        context3 = context2;
        chat2 = ua2Var2.x0;
        if (chat2 != null) {
            FrameLayout frameLayout22 = new FrameLayout(context3);
            ua2Var2.d0 = frameLayout22;
            u1Var.addView(frameLayout22, tye.o(-1, -2));
            osb osbVar3 = new osb(context3);
            ua2Var2.e0 = osbVar3;
            vub.X(osbVar3.getTextView(), xtb.p7, null);
            vub.Q(ua2Var2.e0, xtb.L0(false), null, vub.M(xtb.i6));
            if (ua2Var2.D0 == null) {
            }
            ua2Var2.d0.addView(ua2Var2.e0, tye.c(-2.0f, -1));
            ua2Var2.e0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    byte b52 = 4;
                    dr5 dr5Var = null;
                    ua2 ua2Var4 = this.b;
                    switch (b42) {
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
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ua2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                dr5Var = dr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, dr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ua2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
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
                            ua2Var4.presentFragment(new ov0(ua2Var4.w0));
                            break;
                        case 4:
                            ua2Var4.presentFragment(new oh1(-ua2Var4.w0));
                            break;
                        case 5:
                            ua2Var4.presentFragment(new xg1(ua2Var4.x0));
                            break;
                        case 6:
                            ua2Var4.presentFragment(p7b.e0(ua2Var4.x0, false));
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
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-intro");
                            break;
                        case 10:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0) + "-commands");
                            break;
                        case 11:
                            k11.u(view.getContext(), "https://t.me/BotFather?start=" + ua2.e0(ua2Var4.D0));
                            break;
                        case 12:
                            ua2Var4.n0();
                            break;
                        case 13:
                            ua2Var4.i0();
                            break;
                        case 14:
                            ua2 ua2Var5 = this.b;
                            qj.r(ua2Var5, false, ua2Var5.x0, null, false, true, true, false, new oa2(ua2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ol.I1(ua2Var4)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        vg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                vg6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            qqb qqbVar72 = ua2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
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
                            TLRPC.ChatFull chatFull7 = ua2Var4.y0;
                            jb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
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
                            oo8 oo8Var = new oo8(ua2Var4.w0);
                            oo8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            yf5 yf5Var = new yf5(-ua2Var4.x0.id);
                            yf5Var.c = ua2Var4.M0;
                            yf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(yf5Var);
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
                            co6 co6Var = new co6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            co6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(co6Var);
                            break;
                        case 23:
                            if (!ne2.V(ua2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ua2Var4.w0);
                                ue2 ue2Var = new ue2(bundle5);
                                TLRPC.ChatFull chatFull9 = ua2Var4.y0;
                                ue2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ue2Var.a == null) {
                                        ue2Var.a = ue2Var.getMessagesController().M0(Long.valueOf(ue2Var.c));
                                    }
                                    ue2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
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
                            Bundle j62 = ny6.j(9, "chatMode");
                            j62.putLong("chat_id", ua2Var4.w0);
                            j62.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new fia(context3), tye.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context3);
        ua2Var2.c = undoView2;
        gz0Var.addView(undoView2, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        nw3 nw3Var62 = ua2Var2.w;
        TLRPC.User user42 = ua2Var2.D0;
        nw3Var62.setText(sx3.l(user42 == null ? ix2.p(user42) : ua2Var2.x0.title, ua2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        nw3 nw3Var72 = ua2Var2.w;
        nw3Var72.setSelection(nw3Var72.p());
        chatFull = ua2Var2.y0;
        if (chatFull == null) {
        }
        ua2Var2.p0();
        ua2Var2.u0(true, false);
        return ua2Var2.fragmentView;
    }

    @Override // sr5
    public final boolean d() {
        return true;
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            t87 t87Var = (t87) z00.g(1, arrayList);
            str = !TextUtils.isEmpty(t87Var.z) ? t87Var.z.toString() : !TextUtils.isEmpty(t87Var.v) ? t87Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = pf6.M0(2131742436, null);
        }
        this.f0.u(pf6.M0(2131742442, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().l4.x1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        qqb qqbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = es7.T;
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
                        qqbVar = this.R;
                        if (qqbVar != null) {
                            qqbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    qqbVar = this.R;
                    if (qqbVar != null) {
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
        if (i == es7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                qqb qqbVar2 = this.R;
                if (qqbVar2 != null) {
                    qqbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = zg7.s5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == es7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            ro5 ro5Var = this.parentLayout;
            if (ro5Var == null || ro5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == es7.a5) {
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
        if (i != es7.D3) {
            if (i == es7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == es7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == es7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    ro5 ro5Var2 = this.parentLayout;
                    if (ro5Var2 == null || ro5Var2.getLastFragment() != this) {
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
                iu0 g = iu0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(f5b.b1(false, TextUtils.concat("XTR", f5b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                qqb qqbVar3 = this.l0;
                if (qqbVar3 != null) {
                    qqbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                iu0 g2 = iu0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) ol.p0((int) d, 0));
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
                qqb qqbVar4 = this.l0;
                if (qqbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    qqbVar4.setNeedDivider(z2);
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
        zg7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", zg7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(pd pdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, xh1 xh1Var) {
        pdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        j86 j86Var = new j86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        j86Var.m1(xh1Var);
        j86Var.l1(tL_premium_boostsStatus, true);
        j86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            j86Var.H2 = new fz1(this, M0, (byte) 24);
        }
        showDialog(j86Var);
    }

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sa2 sa2Var = this.c0;
        int i = xtb.i6;
        arrayList.add(new xub(sa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.c0, 4, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.u6));
        arrayList.add(new xub(this.c0, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.v6));
        arrayList.add(new xub(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        qqb qqbVar = this.V;
        if (qqbVar != null) {
            arrayList.add(new xub(qqbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        arrayList.add(new xub(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
        arrayList.add(new xub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = xtb.d6;
        arrayList.add(new xub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.e0, 4, new Class[]{osb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.p7));
        arrayList.add(new xub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        qqb qqbVar2 = this.L;
        if (qqbVar2 != null) {
            arrayList.add(new xub(qqbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        qqb qqbVar3 = this.b0;
        if (qqbVar3 != null) {
            arrayList.add(new xub(qqbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            b41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? ol.T2(pf6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0])) : ol.T2(pf6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        k54 k54Var = new k54(null);
        k54Var.a = j;
        k54Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        np0 np0Var = new np0(this, view, (byte) 1);
        k54Var.c = z;
        k54Var.d = z2;
        k54Var.e = z3;
        k54Var.h = np0Var;
        presentFragment(k54Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = jg4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        rl3 rl3Var = new rl3(j);
        rl3Var.setCurrentAccount(i);
        rl3Var.E2 = new nf(rl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(rl3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        zg7.s1(this.currentAccount).Y2(j, j2, true, false, new ba2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        es7 f = es7.f(this.currentAccount);
        int i = zg7.s5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            zg7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new na2(this, (byte) 2));
        }
        s0(false, true);
        jc0 jc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        jc0Var.n(null, null, this.r, obj);
        this.S0.H(0);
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
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void o0() {
        nw3 nw3Var;
        String str;
        String str2;
        if (this.O0 || (nw3Var = this.w) == null) {
            return;
        }
        if (nw3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            ol.A3(this.w);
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
            this.b = new pd(3, null, getParentActivity());
            this.b.setOnCancelListener(new eu0(this, getConnectionsManager().sendRequest(setbotinfo, new xl(this, setbotinfo, b)), b2));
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
                getMessagesController().o5(this.w0, this.K0);
            }
        }
        if (this.s.g()) {
            this.N0 = true;
            pd pdVar = new pd(3, null, getParentActivity());
            this.b = pdVar;
            pdVar.setOnCancelListener(new at0(this, (byte) 6));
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
            zg7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new fa5(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.F0;
        TLRPC.Chat chat = this.x0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
            boolean z5 = this.H0 != chat.forum_tabs;
            boolean z6 = this.I0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().n5(this.w0, this.F0, this.H0, this.I0);
            if (this.F0 && !this.H0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof bw1) && ((bw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        ro5 parentLayout = getParentLayout();
                        HashSet hashSet = r5c.s1;
                        ((ActionBarLayout) parentLayout).b(i, r5c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        nw3 nw3Var = this.w;
        if (nw3Var == null || !nw3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        nw3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().l4.x1.f()) goto L44;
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
                TLRPC.User j0 = pj7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().h4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList L0 = pj7.a0(this.currentAccount).L0(hashSet);
                        if (!L0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) L0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            oc0 oc0Var = this.r;
            if (chat == null) {
            }
            tr5 tr5Var = this.s;
            tr5Var.a = this;
            tr5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, es7.y1);
            getNotificationCenter().b(this, es7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = pj7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().Z3(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = pj7.a0(this.currentAccount).F0(this.w0, ne2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        oc0 oc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            oc0Var2.j(5L, this.x0.title, null, null);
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
                getNotificationCenter().b(this, es7.T);
                getNotificationCenter().b(this, es7.u5);
                getNotificationCenter().b(this, es7.a5);
                getNotificationCenter().b(this, es7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, es7.T);
            getNotificationCenter().b(this, es7.u5);
            getNotificationCenter().b(this, es7.a5);
            getNotificationCenter().b(this, es7.N3);
        } else {
            oc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, es7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, es7.D3);
            }
        }
        tr5 tr5Var2 = this.s;
        tr5Var2.a = this;
        tr5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.y1);
        getNotificationCenter().b(this, es7.b1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        tr5 tr5Var = this.s;
        if (tr5Var != null) {
            tr5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, es7.T);
            getNotificationCenter().n(this, es7.u5);
            getNotificationCenter().n(this, es7.a5);
            getNotificationCenter().n(this, es7.N3);
        } else {
            getNotificationCenter().n(this, es7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, es7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.y1);
        getNotificationCenter().n(this, es7.b1);
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.q();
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
            ((dm) obj).n(null);
        }
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.u();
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
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        ol.W2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                vub.l(editTextBoldCursor, 30, xtb.G6, null);
            }
            jc0 jc0Var = this.e;
            if (jc0Var != null) {
                jc0Var.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        dr5 m;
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
                m = dr5.m(this.currentAccount, 1, X1);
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
                m = dr5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, pf6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, pf6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new l79(R.raw.camera_outline, ol.M(50.0f), ol.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-ol.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().l4.L2.f && ne2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        dm m;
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(ygc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = dm.l(ygc.t0, dm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? dm.m(ygc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, dm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = hw6.d0(ygc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            dm l = dm.l(ygc.t0, dm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.L2.f && ne2.V(this.x0)) {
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
            qqb qqbVar = this.o0;
            if (qqbVar != null) {
                qqbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? pf6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            qqb qqbVar2 = this.u0;
            if (qqbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                qqbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            grb grbVar = this.t0;
            if (grbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                grbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        tr5 tr5Var = this.s;
        if (tr5Var != null) {
            tr5Var.f = bundle.getString("path");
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<y81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<y81, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        tr5 tr5Var = this.s;
        if (tr5Var != null && (str = tr5Var.f) != null) {
            bundle.putString("path", str);
        }
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            String obj = nw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        qqb qqbVar;
        qqb qqbVar2;
        b98 b98Var;
        int v0;
        ArrayList<Integer> arrayList;
        k88 k88Var = this.M;
        if (k88Var != null) {
            TLRPC.Chat chat = this.x0;
            qqb qqbVar3 = this.O;
            boolean z = (qqbVar3 != null && qqbVar3.getVisibility() == 0) || ((qqbVar = this.R) != null && qqbVar.getVisibility() == 0) || ((ne2.n0(this.x0) && ne2.N(this.x0)) || ((qqbVar2 = this.N) != null && qqbVar2.getVisibility() == 0));
            Paint paint = k88Var.n;
            int i = k88Var.a;
            stb stbVar = k88Var.d;
            if (chat != null) {
                k88Var.w = z;
                k88Var.r = new nqb(sx3.m(chat.title, xtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ol.o());
                b98 b98Var2 = k88Var.x;
                if (b98Var2 != null) {
                    b98Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = b98.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    b98Var = new b98(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    k88Var.x = b98Var;
                } else {
                    if (ne2.I(chat) >= 0) {
                        b98 c = b98.c(i, ne2.I(chat));
                        c.a = ol.M(11.0f);
                        c.d();
                        b98Var = c;
                    } else {
                        b98Var = null;
                    }
                    k88Var.x = b98Var;
                }
                if (b98Var != null) {
                    b98Var.e(k88Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    k88Var.r.m(i4);
                    paint.setColor(xtb.p1(0.1f, i4));
                    b98 b98Var3 = new b98(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    b98Var3.a = ol.M(11.0f);
                    b98Var3.d();
                    k88Var.y = b98Var3;
                    b98Var3.e(k88Var);
                    return;
                }
                int F = ne2.F(chat);
                if (F < 7) {
                    int i5 = xtb.r8[F];
                    k88Var.s = i5;
                    v0 = xtb.v0(i5, stbVar);
                } else {
                    qg7 qg7Var = zg7.s1(ygc.t0).F3;
                    pg7 d = qg7Var != null ? qg7Var.d(F) : null;
                    if (d != null) {
                        k88Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = xtb.r8[0];
                        k88Var.s = i6;
                        v0 = xtb.v0(i6, stbVar);
                    }
                }
                k88Var.r.m(v0);
                paint.setColor(xtb.p1(0.1f, v0));
                b98 a = b98.a(i, F);
                a.a = ol.M(11.0f);
                a.d();
                k88Var.y = a;
                a.e(k88Var);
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
        qqb qqbVar;
        qqb qqbVar2;
        qqb qqbVar3;
        qqb qqbVar4;
        String str3;
        int i7;
        qqb qqbVar5;
        qqb qqbVar6;
        qqb qqbVar7;
        qqb qqbVar8;
        qqb qqbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ne2.t0(this.x0);
        grb grbVar = this.Q;
        if (grbVar != null) {
            grbVar.setVisibility((this.J != null || ((qqbVar7 = this.K) != null && qqbVar7.getVisibility() == 0) || (((qqbVar8 = this.O) != null && qqbVar8.getVisibility() == 0) || ((qqbVar9 = this.I) != null && qqbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        qqb qqbVar10 = this.Z;
        if (qqbVar10 != null) {
            qqbVar10.setVisibility(ne2.T(this.x0) ? 0 : 8);
        }
        qqb qqbVar11 = this.K;
        if (qqbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                qqbVar11.setVisibility(8);
            } else {
                qqbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(pf6.M0(2131751346, "Discussion"), pf6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ne2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        qqb qqbVar12 = this.K;
                        if (isEmpty) {
                            qqbVar12.u(pf6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            qqbVar12.u(pf6.M0(2131751346, "Discussion"), z00.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = ne2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        qqb qqbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = pf6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            qqb qqbVar14 = this.R;
                            qqbVar13.u(M04, str4, false, R.drawable.msg_channel, qqbVar14 != null && qqbVar14.getVisibility() == 0);
                        } else {
                            String M05 = pf6.M0(2131748626, "LinkedChannel");
                            String i8 = z00.i("@", K2);
                            qqb qqbVar15 = this.R;
                            qqbVar13.u(M05, i8, false, R.drawable.msg_channel, qqbVar15 != null && qqbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        qqb qqbVar16 = this.I;
        if (qqbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                qqbVar16.setVisibility(8);
            } else {
                qqbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                qqb qqbVar17 = this.I;
                if (z4) {
                    qqbVar17.q(pf6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    qqbVar17.q(pf6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743561;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743562;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743565;
                    }
                    M0 = pf6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743560;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743563;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743564;
                    }
                    M0 = pf6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                qqb qqbVar18 = this.J;
                if (z6) {
                    String M06 = pf6.M0(2131752234, "ChannelType");
                    qqb qqbVar19 = this.O;
                    qqbVar18.u(M06, str5, false, R.drawable.msg_channel, (qqbVar19 != null && qqbVar19.getVisibility() == 0) || ((qqbVar3 = this.K) != null && qqbVar3.getVisibility() == 0) || ((qqbVar4 = this.R) != null && qqbVar4.getVisibility() == 0));
                } else {
                    String M07 = pf6.M0(2131749138, "GroupType");
                    qqb qqbVar20 = this.O;
                    qqbVar18.u(M07, str5, false, R.drawable.msg_groups, (qqbVar20 != null && qqbVar20.getVisibility() == 0) || ((qqbVar = this.K) != null && qqbVar.getVisibility() == 0) || ((qqbVar2 = this.R) != null && qqbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? pf6.M0(2131743570, "TypeLocationGroupEdit") : String.format(z00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), ne2.K(this.x0, false));
                qqb qqbVar21 = this.J;
                String M09 = pf6.M0(2131743571, "TypeLocationGroup");
                qqb qqbVar22 = this.O;
                qqbVar21.u(M09, M08, false, R.drawable.msg_channel, (qqbVar22 != null && qqbVar22.getVisibility() == 0) || ((qqbVar5 = this.K) != null && qqbVar5.getVisibility() == 0) || ((qqbVar6 = this.R) != null && qqbVar6.getVisibility() == 0));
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
            this.O.u(pf6.M0(2131752186, "ChatHistoryShort"), pf6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                qqb qqbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qqbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new sk(this, arrayList, (byte) 9));
                    this.T0.addListener(new cx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(j63.h);
                    this.T0.start();
                } else {
                    qqbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                qqb qqbVar24 = this.V;
                if (qqbVar24 != null) {
                    if (qqbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, tye.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || ne2.Y(this.x0)) {
                    boolean T = ne2.T(this.x0);
                    qqb qqbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = pf6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        qqbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = pf6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        qqbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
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
                        qqb qqbVar26 = this.Y;
                        String M012 = pf6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        qqbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        qqb qqbVar27 = this.Y;
                        CharSequence M013 = pf6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        qqb qqbVar28 = this.Z;
                        qqbVar27.u(M013, format, false, R.drawable.msg_user_remove, (qqbVar28 == null || qqbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    qqb qqbVar29 = this.V;
                    if (qqbVar29 != null) {
                        CharSequence M014 = pf6.M0(2131748378, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        qqb qqbVar30 = this.Z;
                        qqbVar29.u(M014, format2, false, R.drawable.msg_requests, (qqbVar30 == null || qqbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    qqb qqbVar31 = this.U;
                    String M015 = pf6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    qqbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    qqb qqbVar32 = this.Y;
                    CharSequence M016 = pf6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    qqb qqbVar33 = this.Z;
                    qqbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (qqbVar33 == null || qqbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                qqb qqbVar34 = this.X;
                String M017 = pf6.M0(2131752484, "ChannelAdministrators");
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
                qqbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || ne2.Y(this.x0)) {
                    qqb qqbVar35 = this.U;
                    String M018 = pf6.M0(2131752341, "ChannelMembers");
                    qqb qqbVar36 = this.Z;
                    qqbVar35.o(R.drawable.msg_groups, M018, qqbVar36 != null && qqbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    qqb qqbVar37 = this.Y;
                    if (z10) {
                        String M019 = pf6.M0(2131752419, null);
                        qqb qqbVar38 = this.Z;
                        qqbVar37.o(R.drawable.msg_chats_remove, M019, qqbVar38 != null && qqbVar38.getVisibility() == 0);
                    } else {
                        qqbVar37.o(R.drawable.msg_permissions, pf6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, pf6.M0(2131752247, "ChannelSubscribers"), true);
                    qqb qqbVar39 = this.Y;
                    String M020 = pf6.M0(2131752419, null);
                    qqb qqbVar40 = this.Z;
                    qqbVar39.o(R.drawable.msg_chats_remove, M020, qqbVar40 != null && qqbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, pf6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(ne2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !ne2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                qqb qqbVar41 = this.W;
                if (i17 > 0) {
                    qqbVar41.u(pf6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    qqbVar41.u(pf6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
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
                            es7.e().j(bw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new r5c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof r5c)) {
                    r5c r5cVar = (r5c) fragmentStack.get(i);
                    if (r5cVar.f() != null && r5cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(r5cVar, false);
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
            this.l0.u(pf6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(pf6.M0(2131752977, null), pf6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // sr5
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
            String M0 = pf6.M0(2131746093, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(pf6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? pf6.M0(2131746093, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? pf6.M0(2131746093, null) : pf6.a0(null, null, 2131746098, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = pf6.M0(2131746100, null);
        }
        str = str2;
        this.P.u(pf6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(pf6.M0(2131746810, null), pf6.M0(2131746800, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(pf6.M0(2131746810, null), f5b.b1(false, pf6.a0(null, null, 2131746784, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // sr5
    public final void U() {
    }
}
