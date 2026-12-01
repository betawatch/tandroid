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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ha2 extends e implements yq5, jr7 {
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
    public oha H;
    public boolean H0;
    public vpb I;
    public boolean I0;
    public vpb J;
    public boolean J0;
    public vpb K;
    public boolean K0;
    public vpb L;
    public TLRPC.ChatReactions L0;
    public t78 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public vpb N;
    public boolean N0;
    public vpb O;
    public boolean O0;
    public vpb P;
    public boolean P0;
    public lqb Q;
    public final ArrayList Q0;
    public vpb R;
    public final ea2 R0;
    public LinearLayout S;
    public r69 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public vpb U;
    public vpb V;
    public vpb W;
    public vpb X;
    public vpb Y;
    public vpb Z;
    public nqa a;
    public vpb a0;
    public hd b;
    public vpb b0;
    public UndoView c;
    public fa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public wb0 e;
    public trb e0;
    public m81 f;
    public vpb f0;
    public vpb g0;
    public AnimatorSet h;
    public cp2 h0;
    public lqb i0;
    public vpb j0;
    public lqb k0;
    public vpb l0;
    public vpb m0;
    public RadialProgressView n;
    public vpb n0;
    public vpb o0;
    public vpb p0;
    public vpb q0;
    public final bc0 r;
    public vpb r0;
    public final zq5 s;
    public lqb s0;
    public lqb t0;
    public vpb u0;
    public TLRPC.FileLocation v0;
    public uv3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public h3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ha2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ea2(this);
        this.r = new bc0((ysb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new zq5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new zq5((M0 == null || !ae2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder a0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        kh4 kh4Var = new kh4(10);
        kh4Var.a.setTypeface(gl.o1("fonts/num.otf"));
        kh4Var.f = ctb.w0(null, ctb.Ck, false);
        kh4Var.n = false;
        spannableStringBuilder.setSpan(kh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String d0(TLRPC.User user) {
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

    @Override // yq5
    public final void H(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // yq5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // yq5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.yj));
        hashSet.add(Integer.valueOf(ctb.xj));
        hashSet.add(Integer.valueOf(ctb.wj));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
    }

    public final boolean b0(boolean z) {
        uv3 uv3Var;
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
            uv3 uv3Var2 = this.w;
            if ((uv3Var2 != null && !this.D0.first_name.equals(uv3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ve6.M0(2131743373, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131752956, null);
                    alertDialog$Builder.j(ve6.M0(2131754201, null), new ba2(this, b2));
                    alertDialog$Builder.g(ve6.M0(2131747299, null), new ba2(this, b));
                    showDialog(hdVar);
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
        if ((chatFull != null && ae2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((uv3Var = this.w) != null && !this.x0.title.equals(uv3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ve6.M0(2131743373, "UserRestrictionsApplyChanges");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                if (this.J0) {
                    hdVar2.U = ve6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    hdVar2.U = ve6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ve6.M0(2131754201, "ApplyTheme"), new ba2(this, (byte) 2));
                alertDialog$Builder2.g(ve6.M0(2131747299, "PassportDiscard"), new ba2(this, (byte) 3));
                showDialog(hdVar2);
            }
            return false;
        }
        return true;
    }

    public final void c0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            a87 a87Var = (a87) m00.g(1, arrayList);
            str = !TextUtils.isEmpty(a87Var.z) ? a87Var.z.toString() : !TextUtils.isEmpty(a87Var.v) ? a87Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ve6.M0(2131742442, null);
        }
        this.f0.u(ve6.M0(2131742448, null), str, false, R.drawable.menu_welcome_messages, true);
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
        uy0 uy0Var;
        int i2;
        final ha2 ha2Var;
        int i3;
        int i4;
        wtb wtbVar;
        Integer num2;
        boolean z;
        CharSequence a1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        final byte b;
        TLRPC.User user;
        final ha2 ha2Var2;
        Context context3;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        vpb vpbVar;
        vpb vpbVar2;
        int i6;
        vpb vpbVar3;
        vpb vpbVar4;
        vpb vpbVar5;
        vpb vpbVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        int i8;
        float f;
        Context context4;
        float f2;
        final ha2 ha2Var3;
        TLRPC.ChatFull chatFull3;
        TLRPC.ChatFull chatFull4;
        final byte b2 = 1;
        setHasOwnBackground(true);
        uv3 uv3Var = this.w;
        if (uv3Var != null) {
            uv3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        uy0 uy0Var2 = new uy0(this, context, (byte) 2);
        uy0Var2.setOnTouchListener(new q02((byte) 3));
        this.fragmentView = uy0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        h3a h3aVar = new h3a(context, this.x, this.resourceProvider, false);
        this.y = h3aVar;
        h3aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        uy0Var2.addView(this.y, uxe.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(ve6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i9 = ctb.d6;
        aub.h(i9, null, linearLayout2);
        u1Var.addView(this.d, uxe.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, uxe.o(-1, -2));
        wb0 wb0Var = new wb0((byte) 3, context, this);
        this.e = wb0Var;
        wb0Var.setRoundRadius(this.F0 ? gl.M(16.0f) : gl.M(32.0f));
        byte b3 = 4;
        if (this.D0 != null || ae2.d(this.x0)) {
            wb0 wb0Var2 = this.e;
            boolean z3 = ve6.a0;
            frameLayout.addView(wb0Var2, uxe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            m81 m81Var = new m81(this, context, paint, b3);
            this.f = m81Var;
            boolean z4 = ve6.a0;
            frameLayout.addView(m81Var, uxe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(gl.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = ve6.a0;
            frameLayout.addView(radialProgressView2, uxe.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            r0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    byte b5 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j3 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ha2Var4.w0;
                            vpb vpbVar7 = ha2Var4.I;
                            boolean z6 = vpbVar7 != null && vpbVar7.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j4;
                            wa2Var.o0 = z6;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b5);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
        } else {
            wb0 wb0Var3 = this.e;
            boolean z6 = ve6.a0;
            frameLayout.addView(wb0Var3, uxe.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        uv3 uv3Var2 = new uv3(context, uy0Var2, this);
        this.w = uv3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            uv3Var2.setHint(ve6.L0(2131752997));
        } else if (this.J0) {
            uv3Var2.setHint(ve6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            uv3Var2.setHint(ve6.M0(2131749168, "GroupName"));
            r22 = false;
        }
        uv3 uv3Var3 = this.w;
        TLRPC.Chat chat3 = this.x0;
        uv3Var3.setEnabled((chat3 != null || ae2.d(chat3)) ? true : r22);
        uv3 uv3Var4 = this.w;
        uv3Var4.setFocusable(uv3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        uv3 uv3Var5 = this.w;
        boolean z7 = ve6.a0;
        frameLayout.addView(uv3Var5, uxe.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, uxe.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || ae2.d(this.x0)) {
            fa2 fa2Var = new fa2(context);
            this.c0 = fa2Var;
            aub.Q(fa2Var, ctb.L0(r22), null, aub.M(ctb.i6));
            this.c0.g(ctb.v6, ctb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    byte b5 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ha2Var4.w0;
                            vpb vpbVar7 = ha2Var4.I;
                            boolean z62 = vpbVar7 != null && vpbVar7.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j4;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b5);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, uxe.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        aub.E(this.F, ctb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i10 = ctb.G6;
        aub.X(editTextBoldCursor2, i10, null);
        int i11 = r22;
        this.F.setPadding(i11, i11, i11, gl.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(ve6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || ae2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(nr7.d4)});
        this.F.setHint(ve6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        aub.u(this.F, i10);
        this.F.setCursorSize(gl.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, uxe.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, uxe.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new ti1((byte) 1));
        oha ohaVar = new oha(context);
        this.H = ohaVar;
        u1Var.addView(ohaVar, uxe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, uxe.o(-1, -2));
        TLRPC.Chat chat4 = this.x0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull4 = this.y0) == null || chatFull4.can_set_location)) {
                vpb vpbVar7 = new vpb(context);
                this.I = vpbVar7;
                aub.Q(vpbVar7, ctb.L0(true), aub.M(i9), aub.M(ctb.i6));
                this.G.addView(this.I, uxe.o(-1, -2));
                final byte b5 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b5;
                        byte b52 = 4;
                        jq5 jq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var);
                                break;
                            case 1:
                                ea2 ea2Var = ha2Var4.R0;
                                long j32 = ha2Var4.C0;
                                if (!ha2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ha2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                eh2 eh2Var2 = new eh2(bundle2);
                                eh2Var2.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var2);
                                break;
                            case 3:
                                ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                break;
                            case 4:
                                ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                break;
                            case 5:
                                ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                break;
                            case 6:
                                ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ha2Var4.C0);
                                ha2Var4.presentFragment(new jf1(bundle3));
                                break;
                            case 8:
                                ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                break;
                            case 9:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.m0();
                                break;
                            case 13:
                                ha2Var4.h0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    bg6 bg6Var = new bg6(4);
                                    bg6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(bg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                vpb vpbVar72 = ha2Var4.I;
                                boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.N = new ArrayList();
                                wa2Var.O = new ArrayList();
                                wa2Var.Q = new ArrayList();
                                wa2Var.d0 = true;
                                wa2Var.g0 = new ArrayList();
                                wa2Var.p0 = new HashMap();
                                wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                wa2Var.t0 = false;
                                wa2Var.a0 = j4;
                                wa2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                wa2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        wa2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        wa2Var.c0(false);
                                    }
                                }
                                ha2Var4.presentFragment(wa2Var);
                                break;
                            case 17:
                                long j5 = ha2Var4.w0;
                                pb2 pb2Var = new pb2(null);
                                pb2Var.w = new ArrayList();
                                pb2Var.P = false;
                                pb2Var.Q = false;
                                pb2Var.F = j5;
                                TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                pb2Var.f = M02;
                                pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                pb2Var.h = ha2Var4.y0;
                                ha2Var4.presentFragment(pb2Var);
                                break;
                            case 18:
                                yn8 yn8Var = new yn8(ha2Var4.w0);
                                yn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(yn8Var);
                                break;
                            case 19:
                                ha2Var4.e0();
                                break;
                            case 20:
                                ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                ef5Var.c = ha2Var4.M0;
                                ef5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(ef5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(jn6Var);
                                break;
                            case 23:
                                if (!ae2.V(ha2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ha2Var4.w0);
                                    he2 he2Var = new he2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                    he2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (he2Var.a == null) {
                                            he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                        }
                                        he2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            he2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            he2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            he2Var.w = (byte) 1;
                                        }
                                    }
                                    ha2Var4.presentFragment(he2Var);
                                    break;
                                } else {
                                    ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = sw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull3 = this.y0) == null || chatFull3.can_set_username)) {
                vpb vpbVar8 = new vpb(context);
                this.J = vpbVar8;
                aub.Q(vpbVar8, ctb.L0(true), aub.M(i9), aub.M(ctb.i6));
                this.G.addView(this.J, uxe.o(-1, -2));
                final byte b6 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b6;
                        byte b52 = 4;
                        jq5 jq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var);
                                break;
                            case 1:
                                ea2 ea2Var = ha2Var4.R0;
                                long j32 = ha2Var4.C0;
                                if (!ha2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ha2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                eh2 eh2Var2 = new eh2(bundle2);
                                eh2Var2.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var2);
                                break;
                            case 3:
                                ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                break;
                            case 4:
                                ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                break;
                            case 5:
                                ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                break;
                            case 6:
                                ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ha2Var4.C0);
                                ha2Var4.presentFragment(new jf1(bundle3));
                                break;
                            case 8:
                                ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                break;
                            case 9:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.m0();
                                break;
                            case 13:
                                ha2Var4.h0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    bg6 bg6Var = new bg6(4);
                                    bg6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(bg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                vpb vpbVar72 = ha2Var4.I;
                                boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.N = new ArrayList();
                                wa2Var.O = new ArrayList();
                                wa2Var.Q = new ArrayList();
                                wa2Var.d0 = true;
                                wa2Var.g0 = new ArrayList();
                                wa2Var.p0 = new HashMap();
                                wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                wa2Var.t0 = false;
                                wa2Var.a0 = j4;
                                wa2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                wa2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        wa2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        wa2Var.c0(false);
                                    }
                                }
                                ha2Var4.presentFragment(wa2Var);
                                break;
                            case 17:
                                long j5 = ha2Var4.w0;
                                pb2 pb2Var = new pb2(null);
                                pb2Var.w = new ArrayList();
                                pb2Var.P = false;
                                pb2Var.Q = false;
                                pb2Var.F = j5;
                                TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                pb2Var.f = M02;
                                pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                pb2Var.h = ha2Var4.y0;
                                ha2Var4.presentFragment(pb2Var);
                                break;
                            case 18:
                                yn8 yn8Var = new yn8(ha2Var4.w0);
                                yn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(yn8Var);
                                break;
                            case 19:
                                ha2Var4.e0();
                                break;
                            case 20:
                                ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                ef5Var.c = ha2Var4.M0;
                                ef5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(ef5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(jn6Var);
                                break;
                            case 23:
                                if (!ae2.V(ha2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ha2Var4.w0);
                                    he2 he2Var = new he2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                    he2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (he2Var.a == null) {
                                            he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                        }
                                        he2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            he2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            he2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            he2Var.w = (byte) 1;
                                        }
                                    }
                                    ha2Var4.presentFragment(he2Var);
                                    break;
                                } else {
                                    ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = sw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            }
            if (ae2.T(this.x0) && ((this.J0 && ae2.y(1, this.x0)) || (!this.J0 && ae2.y(0, this.x0)))) {
                vpb vpbVar9 = new vpb(context);
                this.K = vpbVar9;
                aub.Q(vpbVar9, ctb.L0(true), aub.M(i9), aub.M(ctb.i6));
                this.G.addView(this.K, uxe.o(-1, -2));
                final byte b7 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b7;
                        byte b52 = 4;
                        jq5 jq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var);
                                break;
                            case 1:
                                ea2 ea2Var = ha2Var4.R0;
                                long j32 = ha2Var4.C0;
                                if (!ha2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ha2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                eh2 eh2Var2 = new eh2(bundle2);
                                eh2Var2.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var2);
                                break;
                            case 3:
                                ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                break;
                            case 4:
                                ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                break;
                            case 5:
                                ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                break;
                            case 6:
                                ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ha2Var4.C0);
                                ha2Var4.presentFragment(new jf1(bundle3));
                                break;
                            case 8:
                                ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                break;
                            case 9:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.m0();
                                break;
                            case 13:
                                ha2Var4.h0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    bg6 bg6Var = new bg6(4);
                                    bg6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(bg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                vpb vpbVar72 = ha2Var4.I;
                                boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.N = new ArrayList();
                                wa2Var.O = new ArrayList();
                                wa2Var.Q = new ArrayList();
                                wa2Var.d0 = true;
                                wa2Var.g0 = new ArrayList();
                                wa2Var.p0 = new HashMap();
                                wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                wa2Var.t0 = false;
                                wa2Var.a0 = j4;
                                wa2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                wa2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        wa2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        wa2Var.c0(false);
                                    }
                                }
                                ha2Var4.presentFragment(wa2Var);
                                break;
                            case 17:
                                long j5 = ha2Var4.w0;
                                pb2 pb2Var = new pb2(null);
                                pb2Var.w = new ArrayList();
                                pb2Var.P = false;
                                pb2Var.Q = false;
                                pb2Var.F = j5;
                                TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                pb2Var.f = M02;
                                pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                pb2Var.h = ha2Var4.y0;
                                ha2Var4.presentFragment(pb2Var);
                                break;
                            case 18:
                                yn8 yn8Var = new yn8(ha2Var4.w0);
                                yn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(yn8Var);
                                break;
                            case 19:
                                ha2Var4.e0();
                                break;
                            case 20:
                                ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                ef5Var.c = ha2Var4.M0;
                                ef5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(ef5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(jn6Var);
                                break;
                            case 23:
                                if (!ae2.V(ha2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ha2Var4.w0);
                                    he2 he2Var = new he2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                    he2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (he2Var.a == null) {
                                            he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                        }
                                        he2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            he2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            he2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            he2Var.w = (byte) 1;
                                        }
                                    }
                                    ha2Var4.presentFragment(he2Var);
                                    break;
                                } else {
                                    ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = sw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            }
            if (ae2.V(this.x0) && this.J0 && ae2.y(1, this.x0)) {
                vpb vpbVar10 = new vpb(context);
                this.L = vpbVar10;
                aub.Q(vpbVar10, ctb.L0(true), aub.M(i9), aub.M(ctb.i6));
                this.L.s(ve6.L0(2131746815), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.G.addView(this.L, uxe.o(-1, -2));
                final byte b8 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b8;
                        byte b52 = 4;
                        jq5 jq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var);
                                break;
                            case 1:
                                ea2 ea2Var = ha2Var4.R0;
                                long j32 = ha2Var4.C0;
                                if (!ha2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ha2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                eh2 eh2Var2 = new eh2(bundle2);
                                eh2Var2.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var2);
                                break;
                            case 3:
                                ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                break;
                            case 4:
                                ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                break;
                            case 5:
                                ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                break;
                            case 6:
                                ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ha2Var4.C0);
                                ha2Var4.presentFragment(new jf1(bundle3));
                                break;
                            case 8:
                                ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                break;
                            case 9:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.m0();
                                break;
                            case 13:
                                ha2Var4.h0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    bg6 bg6Var = new bg6(4);
                                    bg6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(bg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                vpb vpbVar72 = ha2Var4.I;
                                boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.N = new ArrayList();
                                wa2Var.O = new ArrayList();
                                wa2Var.Q = new ArrayList();
                                wa2Var.d0 = true;
                                wa2Var.g0 = new ArrayList();
                                wa2Var.p0 = new HashMap();
                                wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                wa2Var.t0 = false;
                                wa2Var.a0 = j4;
                                wa2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                wa2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        wa2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        wa2Var.c0(false);
                                    }
                                }
                                ha2Var4.presentFragment(wa2Var);
                                break;
                            case 17:
                                long j5 = ha2Var4.w0;
                                pb2 pb2Var = new pb2(null);
                                pb2Var.w = new ArrayList();
                                pb2Var.P = false;
                                pb2Var.Q = false;
                                pb2Var.F = j5;
                                TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                pb2Var.f = M02;
                                pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                pb2Var.h = ha2Var4.y0;
                                ha2Var4.presentFragment(pb2Var);
                                break;
                            case 18:
                                yn8 yn8Var = new yn8(ha2Var4.w0);
                                yn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(yn8Var);
                                break;
                            case 19:
                                ha2Var4.e0();
                                break;
                            case 20:
                                ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                ef5Var.c = ha2Var4.M0;
                                ef5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(ef5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(jn6Var);
                                break;
                            case 23:
                                if (!ae2.V(ha2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ha2Var4.w0);
                                    he2 he2Var = new he2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                    he2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (he2Var.a == null) {
                                            he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                        }
                                        he2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            he2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            he2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            he2Var.w = (byte) 1;
                                        }
                                    }
                                    ha2Var4.presentFragment(he2Var);
                                    break;
                                } else {
                                    ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = sw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (ae2.V(this.x0) && ae2.d(this.x0)) {
                i = i9;
                charSequence = "";
                uy0Var = uy0Var2;
                i8 = 12;
                i3 = -1;
                f = -2.0f;
                t78 t78Var = new t78(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = t78Var;
                aub.Q(t78Var, ctb.L0(true), aub.M(i), aub.M(ctb.i6));
                this.G.addView(this.M, uxe.o(-1, -2));
                final byte b9 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b9;
                        byte b52 = 4;
                        jq5 jq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var);
                                break;
                            case 1:
                                ea2 ea2Var = ha2Var4.R0;
                                long j32 = ha2Var4.C0;
                                if (!ha2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ha2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                eh2 eh2Var2 = new eh2(bundle2);
                                eh2Var2.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var2);
                                break;
                            case 3:
                                ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                break;
                            case 4:
                                ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                break;
                            case 5:
                                ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                break;
                            case 6:
                                ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ha2Var4.C0);
                                ha2Var4.presentFragment(new jf1(bundle3));
                                break;
                            case 8:
                                ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                break;
                            case 9:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.m0();
                                break;
                            case 13:
                                ha2Var4.h0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    bg6 bg6Var = new bg6(4);
                                    bg6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(bg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                vpb vpbVar72 = ha2Var4.I;
                                boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.N = new ArrayList();
                                wa2Var.O = new ArrayList();
                                wa2Var.Q = new ArrayList();
                                wa2Var.d0 = true;
                                wa2Var.g0 = new ArrayList();
                                wa2Var.p0 = new HashMap();
                                wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                wa2Var.t0 = false;
                                wa2Var.a0 = j4;
                                wa2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                wa2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        wa2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        wa2Var.c0(false);
                                    }
                                }
                                ha2Var4.presentFragment(wa2Var);
                                break;
                            case 17:
                                long j5 = ha2Var4.w0;
                                pb2 pb2Var = new pb2(null);
                                pb2Var.w = new ArrayList();
                                pb2Var.P = false;
                                pb2Var.Q = false;
                                pb2Var.F = j5;
                                TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                pb2Var.f = M02;
                                pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                pb2Var.h = ha2Var4.y0;
                                ha2Var4.presentFragment(pb2Var);
                                break;
                            case 18:
                                yn8 yn8Var = new yn8(ha2Var4.w0);
                                yn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(yn8Var);
                                break;
                            case 19:
                                ha2Var4.e0();
                                break;
                            case 20:
                                ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                ef5Var.c = ha2Var4.M0;
                                ef5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(ef5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(jn6Var);
                                break;
                            case 23:
                                if (!ae2.V(ha2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ha2Var4.w0);
                                    he2 he2Var = new he2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                    he2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (he2Var.a == null) {
                                            he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                        }
                                        he2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            he2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            he2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            he2Var.w = (byte) 1;
                                        }
                                    }
                                    ha2Var4.presentFragment(he2Var);
                                    break;
                                } else {
                                    ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = sw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            } else {
                i = i9;
                charSequence = "";
                uy0Var = uy0Var2;
                i8 = 12;
                f = -2.0f;
                i3 = i7;
            }
            if (!ae2.V(this.x0) || ae2.Y(this.x0)) {
                context4 = context;
                num = 1;
                f2 = f;
                i2 = i8;
                ha2Var3 = this;
            } else {
                long j4 = -this.x0.id;
                num = 1;
                vpb vpbVar11 = new vpb(23, this.resourceProvider, context, false, true);
                context4 = context;
                this.N = vpbVar11;
                aub.Q(vpbVar11, ctb.L0(true), aub.M(i), aub.M(ctb.i6));
                this.N.n(R.drawable.msg_translate, ve6.L0(2131752424), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j4, new shc(this) { // from class: z92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // shc
                    public final void a(Object obj) {
                        byte b11 = b10;
                        ha2 ha2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ha2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ha2Var4.getMessagesController().l4.d2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ha2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, uxe.o(i3, -2));
                i2 = i8;
                f2 = f;
                ha2Var3 = this;
                this.N.setOnClickListener(new cg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!ha2Var3.J0 && ae2.w(2, ha2Var3.x0) && (ae2.T(ha2Var3.x0) || ha2Var3.x0.creator)) {
                vpb vpbVar12 = new vpb(context4);
                ha2Var3.O = vpbVar12;
                aub.Q(vpbVar12, ctb.L0(true), aub.M(i), aub.M(ctb.i6));
                ha2Var3.G.addView(ha2Var3.O, uxe.o(i3, -2));
                ha2Var3.O.setOnClickListener(new fc1((Object) ha2Var3, (Object) context4, (byte) 15));
            }
            if (ae2.n0(ha2Var3.x0) && ae2.N(ha2Var3.x0) && !ae2.Y(ha2Var3.x0)) {
                final byte b11 = 1;
                fg7.s1(ha2Var3.currentAccount).G0().a(-ha2Var3.x0.id, new shc(ha2Var3) { // from class: z92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = ha2Var3;
                    }

                    @Override // shc
                    public final void a(Object obj) {
                        byte b112 = b11;
                        ha2 ha2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ha2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ha2Var4.getMessagesController().l4.d2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ha2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                Context context5 = context4;
                ha2Var = this;
                t78 t78Var2 = new t78(ha2Var3.currentAccount, -ha2Var3.x0.id, getResourceProvider(), context5);
                ha2Var.M = t78Var2;
                aub.Q(t78Var2, ctb.L0(true), aub.M(i), aub.M(ctb.i6));
                ha2Var.G.addView(ha2Var.M, uxe.o(i3, -2));
                final byte b12 = 20;
                ha2Var.M.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = ha2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b12;
                        byte b52 = 4;
                        jq5 jq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var);
                                break;
                            case 1:
                                ea2 ea2Var = ha2Var4.R0;
                                long j32 = ha2Var4.C0;
                                if (!ha2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ha2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ha2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                eh2 eh2Var2 = new eh2(bundle2);
                                eh2Var2.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var2);
                                break;
                            case 3:
                                ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                break;
                            case 4:
                                ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                break;
                            case 5:
                                ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                break;
                            case 6:
                                ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ha2Var4.C0);
                                ha2Var4.presentFragment(new jf1(bundle3));
                                break;
                            case 8:
                                ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                break;
                            case 9:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.m0();
                                break;
                            case 13:
                                ha2Var4.h0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    bg6 bg6Var = new bg6(4);
                                    bg6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(bg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = ha2Var4.w0;
                                vpb vpbVar72 = ha2Var4.I;
                                boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.N = new ArrayList();
                                wa2Var.O = new ArrayList();
                                wa2Var.Q = new ArrayList();
                                wa2Var.d0 = true;
                                wa2Var.g0 = new ArrayList();
                                wa2Var.p0 = new HashMap();
                                wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                wa2Var.t0 = false;
                                wa2Var.a0 = j42;
                                wa2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                wa2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        wa2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        wa2Var.c0(false);
                                    }
                                }
                                ha2Var4.presentFragment(wa2Var);
                                break;
                            case 17:
                                long j5 = ha2Var4.w0;
                                pb2 pb2Var = new pb2(null);
                                pb2Var.w = new ArrayList();
                                pb2Var.P = false;
                                pb2Var.Q = false;
                                pb2Var.F = j5;
                                TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                pb2Var.f = M02;
                                pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                pb2Var.h = ha2Var4.y0;
                                ha2Var4.presentFragment(pb2Var);
                                break;
                            case 18:
                                yn8 yn8Var = new yn8(ha2Var4.w0);
                                yn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(yn8Var);
                                break;
                            case 19:
                                ha2Var4.e0();
                                break;
                            case 20:
                                ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                ef5Var.c = ha2Var4.M0;
                                ef5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(ef5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.A0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(jn6Var);
                                break;
                            case 23:
                                if (!ae2.V(ha2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ha2Var4.w0);
                                    he2 he2Var = new he2(bundle5);
                                    TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                    he2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (he2Var.a == null) {
                                            he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                        }
                                        he2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            he2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            he2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            he2Var.w = (byte) 1;
                                        }
                                    }
                                    ha2Var4.presentFragment(he2Var);
                                    break;
                                } else {
                                    ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = sw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            } else {
                ha2Var = ha2Var3;
            }
            if (ha2Var.J0 || !ha2Var.x0.creator) {
                context2 = context;
            } else {
                vpb vpbVar13 = new vpb(23, null, context, false, true);
                context2 = context;
                ha2Var.R = vpbVar13;
                aub.Q(vpbVar13, ctb.L0(true), aub.M(i), aub.M(ctb.i6));
                ha2Var.R.n(R.drawable.msg_topics, ve6.L0(2131752239), ha2Var.F0);
                ha2Var.R.getCheckBox().setIcon(ha2Var.G0 ? 0 : R.drawable.permission_locked);
                ha2Var.G.addView(ha2Var.R, uxe.c(f2, i3));
                ha2Var.R.setOnClickListener(new fc1((Object) ha2Var, (Object) frameLayout, (byte) 16));
            }
            ha2Var.s0();
        } else {
            i = i9;
            context2 = context;
            charSequence = "";
            num = 1;
            uy0Var = uy0Var2;
            i2 = 12;
            ha2Var = this;
            i3 = -1;
        }
        ha2Var.simpleActionBar.F();
        if (ha2Var.D0 != null || ae2.d(ha2Var.x0) || ha2Var.O != null) {
            ha2Var.a = ha2Var.simpleActionBar.E(ve6.L0(2131745666));
        }
        if (ha2Var.I == null && ha2Var.O == null && ha2Var.J == null && ha2Var.K == null && ha2Var.R == null) {
            i4 = -2;
        } else {
            lqb lqbVar = new lqb(i2, ha2Var.resourceProvider, context2);
            ha2Var.Q = lqbVar;
            if (ha2Var.R != null) {
                lqbVar.setText(ve6.L0(2131750540));
            } else {
                lqbVar.setFixedSize(i2);
            }
            i4 = -2;
            u1Var.addView(ha2Var.Q, uxe.o(i3, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ha2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(ha2Var.S, uxe.o(i3, i4));
        final byte b13 = 8;
        if (ha2Var.x0 != null) {
            vpb vpbVar14 = new vpb(context2);
            ha2Var.Y = vpbVar14;
            rf0 L0 = ctb.L0(false);
            int i12 = ctb.i6;
            wtbVar = null;
            aub.Q(vpbVar14, L0, null, aub.M(i12));
            vpb vpbVar15 = ha2Var.Y;
            if (!ae2.T(ha2Var.x0)) {
                TLRPC.Chat chat5 = ha2Var.x0;
                if (!chat5.creator && (!ae2.N(chat5) || !ae2.d(ha2Var.x0))) {
                    i5 = 8;
                    vpbVar15.setVisibility(i5);
                    final byte b14 = 21;
                    ha2Var.Y.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b14;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j5 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j5;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = sw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    vpb vpbVar16 = new vpb(context2);
                    ha2Var.W = vpbVar16;
                    aub.Q(vpbVar16, ctb.L0(false), null, aub.M(i12));
                    final byte b15 = 22;
                    ha2Var.W.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b15;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j5 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j5;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = sw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    vpb vpbVar17 = new vpb(context2);
                    ha2Var.P = vpbVar17;
                    aub.Q(vpbVar17, ctb.L0(false), null, aub.M(i12));
                    final byte b16 = 23;
                    ha2Var.P.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b16;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j5 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j5;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = sw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    if (ae2.y(28, ha2Var.x0)) {
                        vpb vpbVar18 = new vpb(context2);
                        ha2Var.f0 = vpbVar18;
                        aub.Q(vpbVar18, ctb.L0(false), null, aub.M(i12));
                        final byte b17 = 24;
                        ha2Var.f0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                            public final /* synthetic */ ha2 b;

                            {
                                this.b = ha2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b17;
                                byte b52 = 4;
                                jq5 jq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var);
                                        break;
                                    case 1:
                                        ea2 ea2Var = ha2Var4.R0;
                                        long j32 = ha2Var4.C0;
                                        if (!ha2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ha2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        eh2 eh2Var2 = new eh2(bundle2);
                                        eh2Var2.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var2);
                                        break;
                                    case 3:
                                        ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                        break;
                                    case 4:
                                        ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                        break;
                                    case 5:
                                        ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                        break;
                                    case 6:
                                        ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ha2Var4.C0);
                                        ha2Var4.presentFragment(new jf1(bundle3));
                                        break;
                                    case 8:
                                        ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                        break;
                                    case 9:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.m0();
                                        break;
                                    case 13:
                                        ha2Var4.h0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            bg6 bg6Var = new bg6(4);
                                            bg6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(bg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        vpb vpbVar72 = ha2Var4.I;
                                        boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.N = new ArrayList();
                                        wa2Var.O = new ArrayList();
                                        wa2Var.Q = new ArrayList();
                                        wa2Var.d0 = true;
                                        wa2Var.g0 = new ArrayList();
                                        wa2Var.p0 = new HashMap();
                                        wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                        wa2Var.t0 = false;
                                        wa2Var.a0 = j42;
                                        wa2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                        wa2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                wa2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                wa2Var.c0(false);
                                            }
                                        }
                                        ha2Var4.presentFragment(wa2Var);
                                        break;
                                    case 17:
                                        long j5 = ha2Var4.w0;
                                        pb2 pb2Var = new pb2(null);
                                        pb2Var.w = new ArrayList();
                                        pb2Var.P = false;
                                        pb2Var.Q = false;
                                        pb2Var.F = j5;
                                        TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                        pb2Var.f = M02;
                                        pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                        pb2Var.h = ha2Var4.y0;
                                        ha2Var4.presentFragment(pb2Var);
                                        break;
                                    case 18:
                                        yn8 yn8Var = new yn8(ha2Var4.w0);
                                        yn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(yn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.e0();
                                        break;
                                    case 20:
                                        ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                        ef5Var.c = ha2Var4.M0;
                                        ef5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(ef5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(jn6Var);
                                        break;
                                    case 23:
                                        if (!ae2.V(ha2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ha2Var4.w0);
                                            he2 he2Var = new he2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                            he2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (he2Var.a == null) {
                                                    he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                                }
                                                he2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    he2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    he2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    he2Var.w = (byte) 1;
                                                }
                                            }
                                            ha2Var4.presentFragment(he2Var);
                                            break;
                                        } else {
                                            ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = sw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                        ha2Var.c0();
                    }
                    vpb vpbVar19 = new vpb(context2);
                    ha2Var.X = vpbVar19;
                    final byte b18 = 0;
                    aub.Q(vpbVar19, ctb.L0(false), null, aub.M(i12));
                    ha2Var.X.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b18;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j5 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j5;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = sw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    vpb vpbVar20 = new vpb(context2);
                    ha2Var.U = vpbVar20;
                    aub.Q(vpbVar20, ctb.L0(false), null, aub.M(i12));
                    final byte b19 = 2;
                    ha2Var.U.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b19;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j5 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j5;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = sw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    if (!ae2.V(ha2Var.x0)) {
                        vpb vpbVar21 = new vpb(context2);
                        ha2Var.V = vpbVar21;
                        aub.Q(vpbVar21, ctb.L0(false), null, aub.M(i12));
                        final byte b20 = 3;
                        ha2Var.V.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                            public final /* synthetic */ ha2 b;

                            {
                                this.b = ha2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b20;
                                byte b52 = 4;
                                jq5 jq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var);
                                        break;
                                    case 1:
                                        ea2 ea2Var = ha2Var4.R0;
                                        long j32 = ha2Var4.C0;
                                        if (!ha2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ha2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        eh2 eh2Var2 = new eh2(bundle2);
                                        eh2Var2.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var2);
                                        break;
                                    case 3:
                                        ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                        break;
                                    case 4:
                                        ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                        break;
                                    case 5:
                                        ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                        break;
                                    case 6:
                                        ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ha2Var4.C0);
                                        ha2Var4.presentFragment(new jf1(bundle3));
                                        break;
                                    case 8:
                                        ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                        break;
                                    case 9:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.m0();
                                        break;
                                    case 13:
                                        ha2Var4.h0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            bg6 bg6Var = new bg6(4);
                                            bg6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(bg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        vpb vpbVar72 = ha2Var4.I;
                                        boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.N = new ArrayList();
                                        wa2Var.O = new ArrayList();
                                        wa2Var.Q = new ArrayList();
                                        wa2Var.d0 = true;
                                        wa2Var.g0 = new ArrayList();
                                        wa2Var.p0 = new HashMap();
                                        wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                        wa2Var.t0 = false;
                                        wa2Var.a0 = j42;
                                        wa2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                        wa2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                wa2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                wa2Var.c0(false);
                                            }
                                        }
                                        ha2Var4.presentFragment(wa2Var);
                                        break;
                                    case 17:
                                        long j5 = ha2Var4.w0;
                                        pb2 pb2Var = new pb2(null);
                                        pb2Var.w = new ArrayList();
                                        pb2Var.P = false;
                                        pb2Var.Q = false;
                                        pb2Var.F = j5;
                                        TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                        pb2Var.f = M02;
                                        pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                        pb2Var.h = ha2Var4.y0;
                                        ha2Var4.presentFragment(pb2Var);
                                        break;
                                    case 18:
                                        yn8 yn8Var = new yn8(ha2Var4.w0);
                                        yn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(yn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.e0();
                                        break;
                                    case 20:
                                        ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                        ef5Var.c = ha2Var4.M0;
                                        ef5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(ef5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(jn6Var);
                                        break;
                                    case 23:
                                        if (!ae2.V(ha2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ha2Var4.w0);
                                            he2 he2Var = new he2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                            he2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (he2Var.a == null) {
                                                    he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                                }
                                                he2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    he2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    he2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    he2Var.w = (byte) 1;
                                                }
                                            }
                                            ha2Var4.presentFragment(he2Var);
                                            break;
                                        } else {
                                            ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = sw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    vpb vpbVar22 = new vpb(context2);
                    ha2Var.a0 = vpbVar22;
                    vpbVar22.o(R.drawable.menu_feature_premium, a0(ve6.L0(2131752438)), false);
                    aub.Q(ha2Var.a0, ctb.L0(false), null, aub.M(i12));
                    final byte b21 = 4;
                    ha2Var.a0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b21;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j5 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j5;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = sw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    ha2Var.a0.setVisibility(8);
                    if (!ae2.T(ha2Var.x0) || ha2Var.x0.gigagroup) {
                        vpb vpbVar23 = new vpb(context2);
                        ha2Var.Z = vpbVar23;
                        vpbVar23.o(R.drawable.msg_log, ve6.L0(2131751036), false);
                        aub.Q(ha2Var.Z, ctb.L0(false), null, aub.M(i12));
                        final byte b22 = 5;
                        ha2Var.Z.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                            public final /* synthetic */ ha2 b;

                            {
                                this.b = ha2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b22;
                                byte b52 = 4;
                                jq5 jq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var);
                                        break;
                                    case 1:
                                        ea2 ea2Var = ha2Var4.R0;
                                        long j32 = ha2Var4.C0;
                                        if (!ha2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ha2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        eh2 eh2Var2 = new eh2(bundle2);
                                        eh2Var2.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var2);
                                        break;
                                    case 3:
                                        ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                        break;
                                    case 4:
                                        ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                        break;
                                    case 5:
                                        ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                        break;
                                    case 6:
                                        ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ha2Var4.C0);
                                        ha2Var4.presentFragment(new jf1(bundle3));
                                        break;
                                    case 8:
                                        ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                        break;
                                    case 9:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.m0();
                                        break;
                                    case 13:
                                        ha2Var4.h0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            bg6 bg6Var = new bg6(4);
                                            bg6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(bg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        vpb vpbVar72 = ha2Var4.I;
                                        boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.N = new ArrayList();
                                        wa2Var.O = new ArrayList();
                                        wa2Var.Q = new ArrayList();
                                        wa2Var.d0 = true;
                                        wa2Var.g0 = new ArrayList();
                                        wa2Var.p0 = new HashMap();
                                        wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                        wa2Var.t0 = false;
                                        wa2Var.a0 = j42;
                                        wa2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                        wa2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                wa2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                wa2Var.c0(false);
                                            }
                                        }
                                        ha2Var4.presentFragment(wa2Var);
                                        break;
                                    case 17:
                                        long j5 = ha2Var4.w0;
                                        pb2 pb2Var = new pb2(null);
                                        pb2Var.w = new ArrayList();
                                        pb2Var.P = false;
                                        pb2Var.Q = false;
                                        pb2Var.F = j5;
                                        TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                        pb2Var.f = M02;
                                        pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                        pb2Var.h = ha2Var4.y0;
                                        ha2Var4.presentFragment(pb2Var);
                                        break;
                                    case 18:
                                        yn8 yn8Var = new yn8(ha2Var4.w0);
                                        yn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(yn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.e0();
                                        break;
                                    case 20:
                                        ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                        ef5Var.c = ha2Var4.M0;
                                        ef5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(ef5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(jn6Var);
                                        break;
                                    case 23:
                                        if (!ae2.V(ha2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ha2Var4.w0);
                                            he2 he2Var = new he2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                            he2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (he2Var.a == null) {
                                                    he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                                }
                                                he2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    he2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    he2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    he2Var.w = (byte) 1;
                                                }
                                            }
                                            ha2Var4.presentFragment(he2Var);
                                            break;
                                        } else {
                                            ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = sw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (ae2.R(ha2Var.x0)) {
                        vpb vpbVar24 = new vpb(context2);
                        ha2Var.b0 = vpbVar24;
                        vpbVar24.o(R.drawable.msg_stats, ve6.L0(2131744540), true);
                        aub.Q(ha2Var.b0, ctb.L0(false), null, aub.M(i12));
                        final byte b23 = 6;
                        ha2Var.b0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                            public final /* synthetic */ ha2 b;

                            {
                                this.b = ha2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b23;
                                byte b52 = 4;
                                jq5 jq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var);
                                        break;
                                    case 1:
                                        ea2 ea2Var = ha2Var4.R0;
                                        long j32 = ha2Var4.C0;
                                        if (!ha2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ha2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ha2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        eh2 eh2Var2 = new eh2(bundle2);
                                        eh2Var2.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var2);
                                        break;
                                    case 3:
                                        ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                        break;
                                    case 4:
                                        ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                        break;
                                    case 5:
                                        ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                        break;
                                    case 6:
                                        ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ha2Var4.C0);
                                        ha2Var4.presentFragment(new jf1(bundle3));
                                        break;
                                    case 8:
                                        ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                        break;
                                    case 9:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.m0();
                                        break;
                                    case 13:
                                        ha2Var4.h0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            bg6 bg6Var = new bg6(4);
                                            bg6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(bg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        vpb vpbVar72 = ha2Var4.I;
                                        boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.N = new ArrayList();
                                        wa2Var.O = new ArrayList();
                                        wa2Var.Q = new ArrayList();
                                        wa2Var.d0 = true;
                                        wa2Var.g0 = new ArrayList();
                                        wa2Var.p0 = new HashMap();
                                        wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                        wa2Var.t0 = false;
                                        wa2Var.a0 = j42;
                                        wa2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                        wa2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                wa2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                wa2Var.c0(false);
                                            }
                                        }
                                        ha2Var4.presentFragment(wa2Var);
                                        break;
                                    case 17:
                                        long j5 = ha2Var4.w0;
                                        pb2 pb2Var = new pb2(null);
                                        pb2Var.w = new ArrayList();
                                        pb2Var.P = false;
                                        pb2Var.Q = false;
                                        pb2Var.F = j5;
                                        TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                                        pb2Var.f = M02;
                                        pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                        pb2Var.h = ha2Var4.y0;
                                        ha2Var4.presentFragment(pb2Var);
                                        break;
                                    case 18:
                                        yn8 yn8Var = new yn8(ha2Var4.w0);
                                        yn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(yn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.e0();
                                        break;
                                    case 20:
                                        ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                        ef5Var.c = ha2Var4.M0;
                                        ef5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(ef5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.A0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(jn6Var);
                                        break;
                                    case 23:
                                        if (!ae2.V(ha2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ha2Var4.w0);
                                            he2 he2Var = new he2(bundle5);
                                            TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                            he2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (he2Var.a == null) {
                                                    he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                                }
                                                he2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    he2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    he2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    he2Var.w = (byte) 1;
                                                }
                                            }
                                            ha2Var4.presentFragment(he2Var);
                                            break;
                                        } else {
                                            ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = sw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ha2Var.S.addView(ha2Var.P, uxe.o(i3, -2));
                    vpbVar = ha2Var.f0;
                    if (vpbVar != null) {
                        ha2Var.S.addView(vpbVar, uxe.o(i3, -2));
                    }
                    if (!ha2Var.J0 && !ha2Var.x0.gigagroup) {
                        ha2Var.S.addView(ha2Var.Y, uxe.o(i3, -2));
                    }
                    if (!ha2Var.J0) {
                        ha2Var.S.addView(ha2Var.W, uxe.o(i3, -2));
                    }
                    ha2Var.S.addView(ha2Var.X, uxe.o(i3, -2));
                    ha2Var.S.addView(ha2Var.U, uxe.o(i3, -2));
                    vpbVar2 = ha2Var.V;
                    if (vpbVar2 != null && (chatFull2 = ha2Var.y0) != null && chatFull2.requests_pending > 0) {
                        ha2Var.S.addView(vpbVar2, uxe.o(i3, -2));
                    }
                    if (ha2Var.J0) {
                        ha2Var.S.addView(ha2Var.W, uxe.o(i3, -2));
                    }
                    if (!ha2Var.J0 || ha2Var.x0.gigagroup) {
                        i6 = -2;
                        ha2Var.S.addView(ha2Var.Y, uxe.o(i3, -2));
                    } else {
                        i6 = -2;
                    }
                    vpbVar3 = ha2Var.b0;
                    if (vpbVar3 != null) {
                        ha2Var.S.addView(vpbVar3, uxe.o(i3, i6));
                    }
                    vpbVar4 = ha2Var.Z;
                    if (vpbVar4 != null) {
                        ha2Var.S.addView(vpbVar4, uxe.o(i3, i6));
                    }
                    vpbVar5 = ha2Var.a0;
                    if (vpbVar5 != null) {
                        ha2Var.S.addView(vpbVar5, uxe.o(i3, i6));
                    }
                    if (ha2Var.a0 != null && ha2Var.getMessagesController().l4.L2.f() && ae2.V(ha2Var.x0)) {
                        ha2Var.a0.setVisibility(0);
                    }
                    vpbVar6 = ha2Var.Z;
                    if (vpbVar6 != null) {
                        vpb vpbVar25 = ha2Var.a0;
                        vpbVar6.setNeedDivider(vpbVar25 != null && vpbVar25.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            vpbVar15.setVisibility(i5);
            final byte b142 = 21;
            ha2Var.Y.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b142;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            vpb vpbVar162 = new vpb(context2);
            ha2Var.W = vpbVar162;
            aub.Q(vpbVar162, ctb.L0(false), null, aub.M(i12));
            final byte b152 = 22;
            ha2Var.W.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b152;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            vpb vpbVar172 = new vpb(context2);
            ha2Var.P = vpbVar172;
            aub.Q(vpbVar172, ctb.L0(false), null, aub.M(i12));
            final byte b162 = 23;
            ha2Var.P.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b162;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            if (ae2.y(28, ha2Var.x0)) {
            }
            vpb vpbVar192 = new vpb(context2);
            ha2Var.X = vpbVar192;
            final byte b182 = 0;
            aub.Q(vpbVar192, ctb.L0(false), null, aub.M(i12));
            ha2Var.X.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b182;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            vpb vpbVar202 = new vpb(context2);
            ha2Var.U = vpbVar202;
            aub.Q(vpbVar202, ctb.L0(false), null, aub.M(i12));
            final byte b192 = 2;
            ha2Var.U.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b192;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            if (!ae2.V(ha2Var.x0)) {
            }
            vpb vpbVar222 = new vpb(context2);
            ha2Var.a0 = vpbVar222;
            vpbVar222.o(R.drawable.menu_feature_premium, a0(ve6.L0(2131752438)), false);
            aub.Q(ha2Var.a0, ctb.L0(false), null, aub.M(i12));
            final byte b212 = 4;
            ha2Var.a0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b212;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            ha2Var.a0.setVisibility(8);
            if (!ae2.T(ha2Var.x0)) {
            }
            vpb vpbVar232 = new vpb(context2);
            ha2Var.Z = vpbVar232;
            vpbVar232.o(R.drawable.msg_log, ve6.L0(2131751036), false);
            aub.Q(ha2Var.Z, ctb.L0(false), null, aub.M(i12));
            final byte b222 = 5;
            ha2Var.Z.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b222;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            if (ae2.R(ha2Var.x0)) {
            }
            ha2Var.S.addView(ha2Var.P, uxe.o(i3, -2));
            vpbVar = ha2Var.f0;
            if (vpbVar != null) {
            }
            if (!ha2Var.J0) {
                ha2Var.S.addView(ha2Var.Y, uxe.o(i3, -2));
            }
            if (!ha2Var.J0) {
            }
            ha2Var.S.addView(ha2Var.X, uxe.o(i3, -2));
            ha2Var.S.addView(ha2Var.U, uxe.o(i3, -2));
            vpbVar2 = ha2Var.V;
            if (vpbVar2 != null) {
                ha2Var.S.addView(vpbVar2, uxe.o(i3, -2));
            }
            if (ha2Var.J0) {
            }
            if (ha2Var.J0) {
            }
            i6 = -2;
            ha2Var.S.addView(ha2Var.Y, uxe.o(i3, -2));
            vpbVar3 = ha2Var.b0;
            if (vpbVar3 != null) {
            }
            vpbVar4 = ha2Var.Z;
            if (vpbVar4 != null) {
            }
            vpbVar5 = ha2Var.a0;
            if (vpbVar5 != null) {
            }
            if (ha2Var.a0 != null) {
                ha2Var.a0.setVisibility(0);
            }
            vpbVar6 = ha2Var.Z;
            if (vpbVar6 != null) {
            }
        } else {
            wtbVar = null;
        }
        if (ha2Var.D0 != null) {
            vpb vpbVar26 = new vpb(context2);
            ha2Var.l0 = vpbVar26;
            rf0 L02 = ctb.L0(false);
            int i13 = ctb.i6;
            aub.Q(vpbVar26, L02, wtbVar, aub.M(i13));
            ha2Var.l0.setPrioritizeTitleOverValue(true);
            ha2Var.S.addView(ha2Var.l0, uxe.o(i3, -2));
            final byte b24 = 7;
            ha2Var.l0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b24;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            ha2Var.v0();
            vpb vpbVar27 = new vpb(context2);
            ha2Var.o0 = vpbVar27;
            aub.Q(vpbVar27, ctb.L0(false), wtbVar, aub.M(i13));
            ha2Var.o0.s(a0(ve6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            ha2Var.S.addView(ha2Var.o0, uxe.o(i3, -2));
            ha2Var.o0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b13;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            ha2Var.o0.h(45, ha2Var.E0 == null, false);
            TLRPC.UserFull userFull = ha2Var.E0;
            if (userFull != null) {
                vpb vpbVar28 = ha2Var.o0;
                if (userFull.starref_program == null) {
                    format = ve6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r1.commission_permille / 10.0f));
                }
                vpbVar28.w(format, z2);
            }
            if (!ha2Var.getMessagesController().l4.K2.f()) {
                ha2Var.o0.setVisibility(8);
            }
            vpb vpbVar29 = new vpb(context2);
            ha2Var.p0 = vpbVar29;
            aub.Q(vpbVar29, ctb.L0(false), wtbVar, aub.M(i13));
            ha2Var.p0.o(R.drawable.msg_log, ve6.L0(2131753077), true);
            ha2Var.S.addView(ha2Var.p0, uxe.o(i3, -2));
            final byte b25 = 9;
            ha2Var.p0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b25;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            vpb vpbVar30 = new vpb(context2);
            ha2Var.q0 = vpbVar30;
            aub.Q(vpbVar30, ctb.L0(false), wtbVar, aub.M(i13));
            ha2Var.q0.o(R.drawable.msg_media, ve6.L0(2131753078), true);
            ha2Var.S.addView(ha2Var.q0, uxe.o(i3, -2));
            final byte b26 = 10;
            ha2Var.q0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b26;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            vpb vpbVar31 = new vpb(context2);
            ha2Var.r0 = vpbVar31;
            aub.Q(vpbVar31, ctb.L0(false), wtbVar, aub.M(i13));
            ha2Var.r0.o(R.drawable.msg_bot, ve6.L0(2131753086), true);
            ha2Var.S.addView(ha2Var.r0, uxe.o(i3, -2));
            final byte b27 = 11;
            ha2Var.r0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b27;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat6 = ha2Var.x0;
        if (chat6 != null) {
            if (!ae2.N(chat6)) {
                ha2Var.S.setVisibility(8);
                ha2Var.H.setVisibility(8);
            }
            u1Var.addView(new oha(context2), uxe.o(i3, -2));
        } else if (ha2Var.D0 != null) {
            ha2Var.s0 = new lqb(12, ha2Var.resourceProvider, context2);
            String L03 = ve6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != i3) {
                valueOf.setSpan(new ga2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ha2Var.s0.setText(valueOf);
            u1Var.addView(ha2Var.s0, uxe.o(i3, -2));
            vpb vpbVar32 = new vpb(context2);
            ha2Var.u0 = vpbVar32;
            rf0 L04 = ctb.L0(true);
            wtb M = aub.M(i);
            int i14 = ctb.i6;
            aub.Q(vpbVar32, L04, M, aub.M(i14));
            ha2Var.u0.o(R.drawable.menu_factcheck, ve6.L0(2131752902), false);
            vpb vpbVar33 = ha2Var.u0;
            int i15 = ctb.q6;
            vpbVar33.g(i15, i15);
            u1Var.addView(ha2Var.u0, uxe.o(i3, -2));
            final byte b28 = 13;
            ha2Var.u0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b28;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j5 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j5;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j5));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = sw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            lqb lqbVar2 = new lqb(12, ha2Var.resourceProvider, context2);
            ha2Var.t0 = lqbVar2;
            lqbVar2.setFixedSize(12);
            u1Var.addView(ha2Var.t0, uxe.o(i3, -2));
            vpb vpbVar34 = ha2Var.u0;
            TLRPC.UserFull userFull2 = ha2Var.E0;
            vpbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            lqb lqbVar3 = ha2Var.t0;
            TLRPC.UserFull userFull3 = ha2Var.E0;
            lqbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ha2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ha2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(ha2Var.T, uxe.o(i3, -2));
                mi5 mi5Var = new mi5(context2);
                mi5Var.setText(ve6.L0(2131753097));
                ha2Var.T.addView(mi5Var, uxe.o(i3, -2));
                vpb vpbVar35 = new vpb(context2);
                ha2Var.m0 = vpbVar35;
                aub.Q(vpbVar35, ctb.L0(false), wtbVar, aub.M(i14));
                ha2Var.m0.setPrioritizeTitleOverValue(true);
                ha2Var.T.addView(ha2Var.m0, uxe.o(i3, -2));
                final wt0 g = wt0.g(ha2Var.currentAccount);
                final byte b29 = 0;
                ha2Var.m0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: w92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = ha2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b30 = b29;
                        wt0 wt0Var = g;
                        ha2 ha2Var4 = this.b;
                        switch (b30) {
                            case 0:
                                long j5 = ha2Var4.C0;
                                if (wt0Var.h(j5, false) != null) {
                                    ha2Var4.presentFragment(new mt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ha2Var4.C0;
                                if (wt0Var.h(j6, false) != null) {
                                    ha2Var4.presentFragment(new mt0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) gl.p0((int) d, 0));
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
                    ha2Var.m0.s(ve6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new ee6(gl.M(30.0f), ha2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    ha2Var.m0.s(ve6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                }
                ha2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                vpb vpbVar36 = new vpb(context2);
                ha2Var.n0 = vpbVar36;
                aub.Q(vpbVar36, ctb.L0(false), null, aub.M(i14));
                final byte b30 = 1;
                ha2Var.n0.setPrioritizeTitleOverValue(true);
                ha2Var.T.addView(ha2Var.n0, uxe.o(-1, -2));
                ha2Var.n0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: w92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = ha2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b302 = b30;
                        wt0 wt0Var = g;
                        ha2 ha2Var4 = this.b;
                        switch (b302) {
                            case 0:
                                long j5 = ha2Var4.C0;
                                if (wt0Var.h(j5, false) != null) {
                                    ha2Var4.presentFragment(new mt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ha2Var4.C0;
                                if (wt0Var.h(j6, false) != null) {
                                    ha2Var4.presentFragment(new mt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    vpb vpbVar37 = ha2Var.n0;
                    String L05 = ve6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        a1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        a1 = l4b.a1(false, TextUtils.concat("XTR", l4b.H0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    vpbVar37.s(L05, a1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new ee6(gl.M(30.0f), ha2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    ha2Var.n0.s(ve6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ha2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                lqb lqbVar4 = new lqb(12, ha2Var.getResourceProvider(), context2);
                lqbVar4.setFixedSize(12);
                num2 = num;
                lqbVar4.setTag(R.id.fit_width_tag, num2);
                u1Var.addView(lqbVar4, uxe.o(-1, 12));
                ha2Var.T.setVisibility((ha2Var.n0.getVisibility() == 0 || ha2Var.m0.getVisibility() == 0) ? 0 : 8);
                chat = ha2Var.x0;
                b = 14;
                if ((chat == null && chat.creator) || ((user = ha2Var.D0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = ha2Var.D0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z8 = ha2Var.D0 != null;
                    if (j6 != 0) {
                        cp2 cp2Var = new cp2(context2, ha2Var.resourceProvider);
                        ha2Var.h0 = cp2Var;
                        cp2Var.a(ha2Var.currentAccount, ha2Var.getMessagesController().M0(Long.valueOf(j6)));
                        cp2 cp2Var2 = ha2Var.h0;
                        final byte b31 = 0;
                        rf0 L06 = ctb.L0(false);
                        int i17 = ctb.i6;
                        aub.Q(cp2Var2, L06, null, aub.M(i17));
                        ha2Var.h0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: x92
                            public final /* synthetic */ ha2 b;

                            {
                                this.b = ha2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        ha2 ha2Var4 = this.b;
                                        fg7 messagesController = ha2Var4.getMessagesController();
                                        long j7 = j6;
                                        if (!ae2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            ha2Var4.showDialog(new aq2(ha2Var4, j7, null, null));
                                            break;
                                        } else {
                                            ha2Var4.presentFragment(new ap2(sw6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new to2(sw6.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        u1Var.addView(ha2Var.h0, uxe.o(-1, -2));
                        vpb vpbVar38 = new vpb(context2);
                        ha2Var.j0 = vpbVar38;
                        vpbVar38.o(R.drawable.outline_community_remove_24, ve6.L0(z8 ? 2131751841 : ha2Var.J0 ? 2131751840 : 2131751839), false);
                        vpb vpbVar39 = ha2Var.j0;
                        int i18 = ctb.p7;
                        vpbVar39.g(i18, i18);
                        aub.Q(ha2Var.j0, ctb.L0(false), null, aub.M(i17));
                        vpb vpbVar40 = ha2Var.j0;
                        ha2Var2 = ha2Var;
                        context3 = context;
                        vpbVar40.setOnClickListener(new View.OnClickListener() { // from class: y92
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = ve6.M0(2131751872, null);
                                ha2 ha2Var4 = ha2.this;
                                ij.s0(ha2Var4, M0, ve6.M0(z8 ? 2131751874 : ha2Var4.J0 ? 2131751873 : 2131751871, null), ve6.M0(2131746040, null), true, new g30(ha2Var4, j5, j6, (byte) 2));
                            }
                        });
                        u1Var.addView(ha2Var2.j0, uxe.o(-1, -2));
                        lqb lqbVar5 = new lqb(12, ha2Var2.getResourceProvider(), context3);
                        ha2Var2.k0 = lqbVar5;
                        lqbVar5.setFixedSize(14);
                        ha2Var2.k0.setTag(R.id.fit_width_tag, num2);
                        u1Var.addView(ha2Var2.k0, uxe.o(-1, 14));
                    } else {
                        ha2Var2 = ha2Var;
                        context3 = context2;
                        vpb vpbVar41 = new vpb(context3);
                        ha2Var2.g0 = vpbVar41;
                        vpbVar41.g(ctb.v6, ctb.u6);
                        aub.V(ha2Var2.g0.getTextView(), ctb.Zl);
                        aub.Q(ha2Var2.g0, ctb.L0(false), null, aub.M(ctb.i6));
                        ha2Var2.g0.o(R.drawable.msg_groups, ve6.L0(z8 ? 2131751938 : ha2Var2.J0 ? 2131751936 : 2131751933), false);
                        final byte b32 = 1;
                        ha2Var2.g0.setOnClickListener(new View.OnClickListener(ha2Var2) { // from class: x92
                            public final /* synthetic */ ha2 b;

                            {
                                this.b = ha2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b32) {
                                    case 0:
                                        ha2 ha2Var4 = this.b;
                                        fg7 messagesController = ha2Var4.getMessagesController();
                                        long j7 = j5;
                                        if (!ae2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            ha2Var4.showDialog(new aq2(ha2Var4, j7, null, null));
                                            break;
                                        } else {
                                            ha2Var4.presentFragment(new ap2(sw6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new to2(sw6.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        lqb lqbVar6 = new lqb(12, ha2Var2.resourceProvider, context3);
                        ha2Var2.i0 = lqbVar6;
                        lqbVar6.setText(ve6.L0(z8 ? 2131751937 : ha2Var2.J0 ? 2131751935 : 2131751932));
                        u1Var.addView(ha2Var2.g0, uxe.o(-1, -2));
                        u1Var.addView(ha2Var2.i0, uxe.o(-1, -2));
                    }
                } else {
                    ha2Var2 = ha2Var;
                    context3 = context2;
                }
                chat2 = ha2Var2.x0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    ha2Var2.d0 = frameLayout2;
                    u1Var.addView(frameLayout2, uxe.o(-1, -2));
                    trb trbVar = new trb(context3);
                    ha2Var2.e0 = trbVar;
                    aub.X(trbVar.getTextView(), ctb.p7, null);
                    aub.Q(ha2Var2.e0, ctb.L0(false), null, aub.M(ctb.i6));
                    if (ha2Var2.D0 == null) {
                        ha2Var2.e0.b(ve6.L0(2131751523), false);
                    } else {
                        boolean z9 = ha2Var2.J0;
                        trb trbVar2 = ha2Var2.e0;
                        if (z9) {
                            trbVar2.b(ve6.L0(2131752388), false);
                        } else {
                            trbVar2.b(ve6.L0(2131751529), false);
                        }
                    }
                    ha2Var2.d0.addView(ha2Var2.e0, uxe.c(-2.0f, -1));
                    ha2Var2.e0.setOnClickListener(new View.OnClickListener(ha2Var2) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b;
                            byte b52 = 4;
                            jq5 jq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var);
                                    break;
                                case 1:
                                    ea2 ea2Var = ha2Var4.R0;
                                    long j32 = ha2Var4.C0;
                                    if (!ha2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ha2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ha2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    eh2 eh2Var2 = new eh2(bundle2);
                                    eh2Var2.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var2);
                                    break;
                                case 3:
                                    ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                                    break;
                                case 4:
                                    ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                                    break;
                                case 5:
                                    ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                                    break;
                                case 6:
                                    ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ha2Var4.C0);
                                    ha2Var4.presentFragment(new jf1(bundle3));
                                    break;
                                case 8:
                                    ha2Var4.presentFragment(new bc(ha2Var4.C0));
                                    break;
                                case 9:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.m0();
                                    break;
                                case 13:
                                    ha2Var4.h0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        bg6 bg6Var = new bg6(4);
                                        bg6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(bg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    vpb vpbVar72 = ha2Var4.I;
                                    boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.N = new ArrayList();
                                    wa2Var.O = new ArrayList();
                                    wa2Var.Q = new ArrayList();
                                    wa2Var.d0 = true;
                                    wa2Var.g0 = new ArrayList();
                                    wa2Var.p0 = new HashMap();
                                    wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                                    wa2Var.t0 = false;
                                    wa2Var.a0 = j42;
                                    wa2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                                    wa2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            wa2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            wa2Var.c0(false);
                                        }
                                    }
                                    ha2Var4.presentFragment(wa2Var);
                                    break;
                                case 17:
                                    long j52 = ha2Var4.w0;
                                    pb2 pb2Var = new pb2(null);
                                    pb2Var.w = new ArrayList();
                                    pb2Var.P = false;
                                    pb2Var.Q = false;
                                    pb2Var.F = j52;
                                    TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j52));
                                    pb2Var.f = M02;
                                    pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                                    pb2Var.h = ha2Var4.y0;
                                    ha2Var4.presentFragment(pb2Var);
                                    break;
                                case 18:
                                    yn8 yn8Var = new yn8(ha2Var4.w0);
                                    yn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(yn8Var);
                                    break;
                                case 19:
                                    ha2Var4.e0();
                                    break;
                                case 20:
                                    ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                                    ef5Var.c = ha2Var4.M0;
                                    ef5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(ef5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.A0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    jn6Var.l0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(jn6Var);
                                    break;
                                case 23:
                                    if (!ae2.V(ha2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ha2Var4.w0);
                                        he2 he2Var = new he2(bundle5);
                                        TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                        he2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (he2Var.a == null) {
                                                he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                            }
                                            he2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                he2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                he2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                he2Var.w = (byte) 1;
                                            }
                                        }
                                        ha2Var4.presentFragment(he2Var);
                                        break;
                                    } else {
                                        ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j62 = sw6.j(9, "chatMode");
                                    j62.putLong("chat_id", ha2Var4.w0);
                                    j62.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j62));
                                    break;
                            }
                        }
                    });
                    u1Var.addView(new oha(context3), uxe.o(-1, -2));
                }
                UndoView undoView = new UndoView(context3);
                ha2Var2.c = undoView;
                uy0Var.addView(undoView, uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                uv3 uv3Var6 = ha2Var2.w;
                TLRPC.User user4 = ha2Var2.D0;
                uv3Var6.setText(zw3.l(user4 == null ? pw2.p(user4) : ha2Var2.x0.title, ha2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                uv3 uv3Var7 = ha2Var2.w;
                uv3Var7.setSelection(uv3Var7.p());
                chatFull = ha2Var2.y0;
                if (chatFull == null) {
                    ha2Var2.F.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = ha2Var2.E0;
                    if (userFull4 != null) {
                        ha2Var2.F.setText(userFull4.about);
                    }
                }
                ha2Var2.o0();
                ha2Var2.t0(true, false);
                return ha2Var2.fragmentView;
            }
        }
        num2 = num;
        chat = ha2Var.x0;
        b = 14;
        if (chat == null) {
        }
        ha2Var2 = ha2Var;
        context3 = context2;
        chat2 = ha2Var2.x0;
        if (chat2 != null) {
            FrameLayout frameLayout22 = new FrameLayout(context3);
            ha2Var2.d0 = frameLayout22;
            u1Var.addView(frameLayout22, uxe.o(-1, -2));
            trb trbVar3 = new trb(context3);
            ha2Var2.e0 = trbVar3;
            aub.X(trbVar3.getTextView(), ctb.p7, null);
            aub.Q(ha2Var2.e0, ctb.L0(false), null, aub.M(ctb.i6));
            if (ha2Var2.D0 == null) {
            }
            ha2Var2.d0.addView(ha2Var2.e0, uxe.c(-2.0f, -1));
            ha2Var2.e0.setOnClickListener(new View.OnClickListener(ha2Var2) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    byte b52 = 4;
                    jq5 jq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var);
                            break;
                        case 1:
                            ea2 ea2Var = ha2Var4.R0;
                            long j32 = ha2Var4.C0;
                            if (!ha2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : ha2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = ha2Var4.getMessagesController().M0(Long.valueOf(ha2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = ha2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                jq5Var = jq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ha2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ha2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            eh2 eh2Var2 = new eh2(bundle2);
                            eh2Var2.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var2);
                            break;
                        case 3:
                            ha2Var4.presentFragment(new cv0(ha2Var4.w0));
                            break;
                        case 4:
                            ha2Var4.presentFragment(new bh1(-ha2Var4.w0));
                            break;
                        case 5:
                            ha2Var4.presentFragment(new kg1(ha2Var4.x0));
                            break;
                        case 6:
                            ha2Var4.presentFragment(v6b.d0(ha2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ha2Var4.C0);
                            ha2Var4.presentFragment(new jf1(bundle3));
                            break;
                        case 8:
                            ha2Var4.presentFragment(new bc(ha2Var4.C0));
                            break;
                        case 9:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.d0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.m0();
                            break;
                        case 13:
                            ha2Var4.h0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                bg6 bg6Var = new bg6(4);
                                bg6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bg6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(bg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            vpb vpbVar72 = ha2Var4.I;
                            boolean z62 = vpbVar72 != null && vpbVar72.getVisibility() == 0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.N = new ArrayList();
                            wa2Var.O = new ArrayList();
                            wa2Var.Q = new ArrayList();
                            wa2Var.d0 = true;
                            wa2Var.g0 = new ArrayList();
                            wa2Var.p0 = new HashMap();
                            wa2Var.r0 = new ja2(wa2Var, (byte) 5);
                            wa2Var.t0 = false;
                            wa2Var.a0 = j42;
                            wa2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = ha2Var4.y0;
                            wa2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    wa2Var.m0 = tL_chatInviteExported;
                                } else {
                                    wa2Var.c0(false);
                                }
                            }
                            ha2Var4.presentFragment(wa2Var);
                            break;
                        case 17:
                            long j52 = ha2Var4.w0;
                            pb2 pb2Var = new pb2(null);
                            pb2Var.w = new ArrayList();
                            pb2Var.P = false;
                            pb2Var.Q = false;
                            pb2Var.F = j52;
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(j52));
                            pb2Var.f = M02;
                            pb2Var.s = ae2.T(M02) && !pb2Var.f.megagroup;
                            pb2Var.h = ha2Var4.y0;
                            ha2Var4.presentFragment(pb2Var);
                            break;
                        case 18:
                            yn8 yn8Var = new yn8(ha2Var4.w0);
                            yn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(yn8Var);
                            break;
                        case 19:
                            ha2Var4.e0();
                            break;
                        case 20:
                            ef5 ef5Var = new ef5(-ha2Var4.x0.id);
                            ef5Var.c = ha2Var4.M0;
                            ef5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(ef5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.A0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            jn6 jn6Var = new jn6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            jn6Var.l0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(jn6Var);
                            break;
                        case 23:
                            if (!ae2.V(ha2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ha2Var4.w0);
                                he2 he2Var = new he2(bundle5);
                                TLRPC.ChatFull chatFull9 = ha2Var4.y0;
                                he2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (he2Var.a == null) {
                                        he2Var.a = he2Var.getMessagesController().M0(Long.valueOf(he2Var.c));
                                    }
                                    he2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        he2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        he2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                he2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        he2Var.w = (byte) 1;
                                    }
                                }
                                ha2Var4.presentFragment(he2Var);
                                break;
                            } else {
                                ha2Var4.presentFragment(new u92(ha2Var4.w0, ha2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j62 = sw6.j(9, "chatMode");
                            j62.putLong("chat_id", ha2Var4.w0);
                            j62.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new oha(context3), uxe.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context3);
        ha2Var2.c = undoView2;
        uy0Var.addView(undoView2, uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        uv3 uv3Var62 = ha2Var2.w;
        TLRPC.User user42 = ha2Var2.D0;
        uv3Var62.setText(zw3.l(user42 == null ? pw2.p(user42) : ha2Var2.x0.title, ha2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        uv3 uv3Var72 = ha2Var2.w;
        uv3Var72.setSelection(uv3Var72.p());
        chatFull = ha2Var2.y0;
        if (chatFull == null) {
        }
        ha2Var2.o0();
        ha2Var2.t0(true, false);
        return ha2Var2.fragmentView;
    }

    @Override // yq5
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().l4.x1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // jr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        vpb vpbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = nr7.T;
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
                c0();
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
                        vpbVar = this.R;
                        if (vpbVar != null) {
                            vpbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    vpbVar = this.R;
                    if (vpbVar != null) {
                    }
                }
                if (ae2.T(this.x0) && !this.y0.hidden_prehistory) {
                    z2 = false;
                }
                this.K0 = z2;
                t0(false, false);
                if (z3) {
                    l0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == nr7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                vpb vpbVar2 = this.R;
                if (vpbVar2 != null) {
                    vpbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = fg7.s5;
            if ((intValue & 2) != 0) {
                o0();
            }
            if ((intValue & 1) != 0) {
                v0();
                return;
            }
            return;
        }
        if (i == nr7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            xn5 xn5Var = this.parentLayout;
            if (xn5Var == null || xn5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == nr7.a5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.w0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.y0 = N0;
                if (N0 != null) {
                    this.L0 = N0.available_reactions;
                }
                w0(true);
                return;
            }
            return;
        }
        if (i != nr7.D3) {
            if (i == nr7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    q0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == nr7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == nr7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    xn5 xn5Var2 = this.parentLayout;
                    if (xn5Var2 == null || xn5Var2.getLastFragment() != this) {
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
                wt0 g = wt0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(l4b.a1(false, TextUtils.concat("XTR", l4b.G0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                vpb vpbVar3 = this.l0;
                if (vpbVar3 != null) {
                    vpbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                wt0 g2 = wt0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) gl.p0((int) d, 0));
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
                vpb vpbVar4 = this.l0;
                if (vpbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    vpbVar4.setNeedDivider(z2);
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

    public final void e0() {
        ki1 ki1Var = new ki1(-this.x0.id);
        ki1Var.m0 = this;
        presentFragment(ki1Var);
        fg7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", fg7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void f0(hd hdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, kh1 kh1Var) {
        hdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        p76 p76Var = new p76(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        p76Var.m1(kh1Var);
        p76Var.l1(tL_premium_boostsStatus, true);
        p76Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            p76Var.H2 = new sy1(this, M0, (byte) 24);
        }
        showDialog(p76Var);
    }

    public final void g0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            p31.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? gl.T2(ve6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0])) : gl.T2(ve6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        q44 q44Var = new q44(null);
        q44Var.a = j;
        q44Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        bp0 bp0Var = new bp0(this, view, (byte) 1);
        q44Var.c = z;
        q44Var.d = z2;
        q44Var.e = z3;
        q44Var.h = bp0Var;
        presentFragment(q44Var);
    }

    @Override // yq5
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override // yq5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fa2 fa2Var = this.c0;
        int i = ctb.i6;
        arrayList.add(new cub(fa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.c0, 4, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.u6));
        arrayList.add(new cub(this.c0, 0, new Class[]{vpb.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.v6));
        arrayList.add(new cub(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        vpb vpbVar = this.V;
        if (vpbVar != null) {
            arrayList.add(new cub(vpbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        arrayList.add(new cub(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
        arrayList.add(new cub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = ctb.d6;
        arrayList.add(new cub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.e0, 4, new Class[]{trb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        vpb vpbVar2 = this.L;
        if (vpbVar2 != null) {
            arrayList.add(new cub(vpbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        vpb vpbVar3 = this.b0;
        if (vpbVar3 != null) {
            arrayList.add(new cub(vpbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        return arrayList;
    }

    public final void h0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = of4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        yk3 yk3Var = new yk3(j);
        yk3Var.setCurrentAccount(i);
        yk3Var.E2 = new ef(yk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(yk3Var);
    }

    public final void i0(long j, long j2) {
        fg7.s1(this.currentAccount).Z2(j, j2, true, false, new o92(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        this.P0 = true;
        nr7 f = nr7.f(this.currentAccount);
        int i = fg7.s5;
        f.k(2, 2);
    }

    public final /* synthetic */ void k0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            fg7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new aa2(this, (byte) 2));
        }
        r0(false, true);
        wb0 wb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        wb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void l0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new aa2(this, (byte) 0));
    }

    public final void m0() {
        this.s.n(this.v0 != null, new ca2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void n0() {
        uv3 uv3Var;
        String str;
        String str2;
        if (this.O0 || (uv3Var = this.w) == null) {
            return;
        }
        if (uv3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            gl.A3(this.w);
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
            this.b = new hd(3, null, getParentActivity());
            this.b.setOnCancelListener(new st0(this, getConnectionsManager().sendRequest(setbotinfo, new pl(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        if (!ae2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new ba2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && ae2.T(this.x0)) {
            TLRPC.ChatFull chatFull = this.y0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.K0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().p5(this.w0, this.K0);
            }
        }
        if (this.s.g()) {
            this.N0 = true;
            hd hdVar = new hd(3, null, getParentActivity());
            this.b = hdVar;
            hdVar.setOnCancelListener(new os0(this, (byte) 6));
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
            fg7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new l95(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.F0;
        TLRPC.Chat chat = this.x0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
            boolean z5 = this.H0 != chat.forum_tabs;
            boolean z6 = this.I0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().o5(this.w0, this.F0, this.H0, this.I0);
            if (this.F0 && !this.H0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof ov1) && ((ov1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        xn5 parentLayout = getParentLayout();
                        HashSet hashSet = w4c.s1;
                        ((ActionBarLayout) parentLayout).b(i, w4c.E0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                u0(z5);
            }
        }
        finishFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        jq5 m;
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
                m = jq5.m(this.currentAccount, 1, X1);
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
                m = jq5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, ve6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, ve6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new r69(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-gl.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().l4.L2.f && ae2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        uv3 uv3Var = this.w;
        if (uv3Var == null || !uv3Var.e) {
            return b0(z);
        }
        if (!z) {
            return false;
        }
        uv3Var.m(true);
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
                TLRPC.User j0 = vi7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().i4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList L0 = vi7.a0(this.currentAccount).L0(hashSet);
                        if (!L0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) L0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            bc0 bc0Var = this.r;
            if (chat == null) {
            }
            zq5 zq5Var = this.s;
            zq5Var.a = this;
            zq5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, nr7.y1);
            getNotificationCenter().b(this, nr7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = vi7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().a4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = vi7.a0(this.currentAccount).F0(this.w0, ae2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        bc0 bc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            bc0Var2.j(5L, this.x0.title, null, null);
            this.J0 = ae2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, nr7.T);
                getNotificationCenter().b(this, nr7.u5);
                getNotificationCenter().b(this, nr7.a5);
                getNotificationCenter().b(this, nr7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, nr7.T);
            getNotificationCenter().b(this, nr7.u5);
            getNotificationCenter().b(this, nr7.a5);
            getNotificationCenter().b(this, nr7.N3);
        } else {
            bc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, nr7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, nr7.D3);
            }
        }
        zq5 zq5Var2 = this.s;
        zq5Var2.a = this;
        zq5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, nr7.y1);
        getNotificationCenter().b(this, nr7.b1);
        if (this.y0 != null) {
            l0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zq5 zq5Var = this.s;
        if (zq5Var != null) {
            zq5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, nr7.T);
            getNotificationCenter().n(this, nr7.u5);
            getNotificationCenter().n(this, nr7.a5);
            getNotificationCenter().n(this, nr7.N3);
        } else {
            getNotificationCenter().n(this, nr7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, nr7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, nr7.y1);
        getNotificationCenter().n(this, nr7.b1);
        uv3 uv3Var = this.w;
        if (uv3Var != null) {
            uv3Var.q();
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
            ((vl) obj).n(null);
        }
        uv3 uv3Var = this.w;
        if (uv3Var != null) {
            uv3Var.u();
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
        uv3 uv3Var = this.w;
        if (uv3Var != null) {
            uv3Var.v();
            this.w.getEditText().requestFocus();
        }
        s0();
        gl.W2(getParentActivity(), this.classGuid);
        t0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                aub.l(editTextBoldCursor, 30, ctb.G6, null);
            }
            wb0 wb0Var = this.e;
            if (wb0Var != null) {
                wb0Var.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void p0(TLRPC.ChatFull chatFull) {
        vl m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !ae2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && ae2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(bgc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = vl.l(bgc.t0, vl.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? vl.m(bgc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, vl.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = ov6.d0(bgc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            vl l = vl.l(bgc.t0, vl.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.L2.f && ae2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        c0();
    }

    public final void q0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                this.D0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            vpb vpbVar = this.o0;
            if (vpbVar != null) {
                vpbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? ve6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            vpb vpbVar2 = this.u0;
            if (vpbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                vpbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            lqb lqbVar = this.t0;
            if (lqbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                lqbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    public final void r0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<m81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<m81, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        zq5 zq5Var = this.s;
        if (zq5Var != null) {
            zq5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        vpb vpbVar;
        vpb vpbVar2;
        k88 k88Var;
        int v0;
        ArrayList<Integer> arrayList;
        t78 t78Var = this.M;
        if (t78Var != null) {
            TLRPC.Chat chat = this.x0;
            vpb vpbVar3 = this.O;
            boolean z = (vpbVar3 != null && vpbVar3.getVisibility() == 0) || ((vpbVar = this.R) != null && vpbVar.getVisibility() == 0) || ((ae2.n0(this.x0) && ae2.N(this.x0)) || ((vpbVar2 = this.N) != null && vpbVar2.getVisibility() == 0));
            Paint paint = t78Var.n;
            int i = t78Var.a;
            ysb ysbVar = t78Var.d;
            if (chat != null) {
                t78Var.w = z;
                t78Var.r = new spb(zw3.m(chat.title, ctb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
                k88 k88Var2 = t78Var.x;
                if (k88Var2 != null) {
                    k88Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = k88.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    k88Var = new k88(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    t78Var.x = k88Var;
                } else {
                    if (ae2.I(chat) >= 0) {
                        k88 c = k88.c(i, ae2.I(chat));
                        c.a = gl.M(11.0f);
                        c.d();
                        k88Var = c;
                    } else {
                        k88Var = null;
                    }
                    t78Var.x = k88Var;
                }
                if (k88Var != null) {
                    k88Var.e(t78Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = ysbVar != null ? ysbVar.b() : ctb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    t78Var.r.m(i4);
                    paint.setColor(ctb.p1(0.1f, i4));
                    k88 k88Var3 = new k88(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    k88Var3.a = gl.M(11.0f);
                    k88Var3.d();
                    t78Var.y = k88Var3;
                    k88Var3.e(t78Var);
                    return;
                }
                int F = ae2.F(chat);
                if (F < 7) {
                    int i5 = ctb.r8[F];
                    t78Var.s = i5;
                    v0 = ctb.v0(i5, ysbVar);
                } else {
                    wf7 wf7Var = fg7.s1(bgc.t0).F3;
                    vf7 d = wf7Var != null ? wf7Var.d(F) : null;
                    if (d != null) {
                        t78Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = ctb.r8[0];
                        t78Var.s = i6;
                        v0 = ctb.v0(i6, ysbVar);
                    }
                }
                t78Var.r.m(v0);
                paint.setColor(ctb.p1(0.1f, v0));
                k88 a = k88.a(i, F);
                a.a = gl.M(11.0f);
                a.d();
                t78Var.y = a;
                a.e(t78Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        zq5 zq5Var = this.s;
        if (zq5Var != null && (str = zq5Var.f) != null) {
            bundle.putString("path", str);
        }
        uv3 uv3Var = this.w;
        if (uv3Var != null) {
            String obj = uv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0(boolean z, boolean z2) {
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
        vpb vpbVar;
        vpb vpbVar2;
        vpb vpbVar3;
        vpb vpbVar4;
        String str3;
        int i7;
        vpb vpbVar5;
        vpb vpbVar6;
        vpb vpbVar7;
        vpb vpbVar8;
        vpb vpbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ae2.t0(this.x0);
        lqb lqbVar = this.Q;
        if (lqbVar != null) {
            lqbVar.setVisibility((this.J != null || ((vpbVar7 = this.K) != null && vpbVar7.getVisibility() == 0) || (((vpbVar8 = this.O) != null && vpbVar8.getVisibility() == 0) || ((vpbVar9 = this.I) != null && vpbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        vpb vpbVar10 = this.Z;
        if (vpbVar10 != null) {
            vpbVar10.setVisibility(ae2.T(this.x0) ? 0 : 8);
        }
        vpb vpbVar11 = this.K;
        if (vpbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                vpbVar11.setVisibility(8);
            } else {
                vpbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ve6.M0(2131751346, "Discussion"), ve6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ae2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        vpb vpbVar12 = this.K;
                        if (isEmpty) {
                            vpbVar12.u(ve6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            vpbVar12.u(ve6.M0(2131751346, "Discussion"), m00.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = ae2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        vpb vpbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = ve6.M0(2131748629, "LinkedChannel");
                            String str4 = M03.title;
                            vpb vpbVar14 = this.R;
                            vpbVar13.u(M04, str4, false, R.drawable.msg_channel, vpbVar14 != null && vpbVar14.getVisibility() == 0);
                        } else {
                            String M05 = ve6.M0(2131748629, "LinkedChannel");
                            String i8 = m00.i("@", K2);
                            vpb vpbVar15 = this.R;
                            vpbVar13.u(M05, i8, false, R.drawable.msg_channel, vpbVar15 != null && vpbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        vpb vpbVar16 = this.I;
        if (vpbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                vpbVar16.setVisibility(8);
            } else {
                vpbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                vpb vpbVar17 = this.I;
                if (z4) {
                    vpbVar17.q(ve6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    vpbVar17.q(ve6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743567;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743568;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743571;
                    }
                    M0 = ve6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743566;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743569;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743570;
                    }
                    M0 = ve6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                vpb vpbVar18 = this.J;
                if (z6) {
                    String M06 = ve6.M0(2131752234, "ChannelType");
                    vpb vpbVar19 = this.O;
                    vpbVar18.u(M06, str5, false, R.drawable.msg_channel, (vpbVar19 != null && vpbVar19.getVisibility() == 0) || ((vpbVar3 = this.K) != null && vpbVar3.getVisibility() == 0) || ((vpbVar4 = this.R) != null && vpbVar4.getVisibility() == 0));
                } else {
                    String M07 = ve6.M0(2131749138, "GroupType");
                    vpb vpbVar20 = this.O;
                    vpbVar18.u(M07, str5, false, R.drawable.msg_groups, (vpbVar20 != null && vpbVar20.getVisibility() == 0) || ((vpbVar = this.K) != null && vpbVar.getVisibility() == 0) || ((vpbVar2 = this.R) != null && vpbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? ve6.M0(2131743576, "TypeLocationGroupEdit") : String.format(m00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), ae2.K(this.x0, false));
                vpb vpbVar21 = this.J;
                String M09 = ve6.M0(2131743577, "TypeLocationGroup");
                vpb vpbVar22 = this.O;
                vpbVar21.u(M09, M08, false, R.drawable.msg_channel, (vpbVar22 != null && vpbVar22.getVisibility() == 0) || ((vpbVar5 = this.K) != null && vpbVar5.getVisibility() == 0) || ((vpbVar6 = this.R) != null && vpbVar6.getVisibility() == 0));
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
            this.O.u(ve6.M0(2131752186, "ChatHistoryShort"), ve6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
            this.O.setEnabled(!this.F0);
            boolean z7 = (this.F0 || t0 || ((chatFull = this.y0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.O.getAlpha() <= 0.0f && !z7) {
                this.O.setVisibility(8);
                s0();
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
                vpb vpbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(vpbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 9));
                    this.T0.addListener(new pw(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(q53.h);
                    this.T0.start();
                } else {
                    vpbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                vpb vpbVar24 = this.V;
                if (vpbVar24 != null) {
                    if (vpbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, uxe.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || ae2.Y(this.x0)) {
                    boolean T = ae2.T(this.x0);
                    vpb vpbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = ve6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        vpbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = ve6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        vpbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || ae2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = eh2.n0(tL_chatBannedRights) + i14;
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
                        vpb vpbVar26 = this.Y;
                        String M012 = ve6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        vpbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        vpb vpbVar27 = this.Y;
                        CharSequence M013 = ve6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        vpb vpbVar28 = this.Z;
                        vpbVar27.u(M013, format, false, R.drawable.msg_user_remove, (vpbVar28 == null || vpbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    vpb vpbVar29 = this.V;
                    if (vpbVar29 != null) {
                        CharSequence M014 = ve6.M0(2131748381, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        vpb vpbVar30 = this.Z;
                        vpbVar29.u(M014, format2, false, R.drawable.msg_requests, (vpbVar30 == null || vpbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    vpb vpbVar31 = this.U;
                    String M015 = ve6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    vpbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    vpb vpbVar32 = this.Y;
                    CharSequence M016 = ve6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    vpb vpbVar33 = this.Z;
                    vpbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (vpbVar33 == null || vpbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                vpb vpbVar34 = this.X;
                String M017 = ve6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = ae2.T(this.x0);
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
                vpbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || ae2.Y(this.x0)) {
                    vpb vpbVar35 = this.U;
                    String M018 = ve6.M0(2131752341, "ChannelMembers");
                    vpb vpbVar36 = this.Z;
                    vpbVar35.o(R.drawable.msg_groups, M018, vpbVar36 != null && vpbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    vpb vpbVar37 = this.Y;
                    if (z10) {
                        String M019 = ve6.M0(2131752419, null);
                        vpb vpbVar38 = this.Z;
                        vpbVar37.o(R.drawable.msg_chats_remove, M019, vpbVar38 != null && vpbVar38.getVisibility() == 0);
                    } else {
                        vpbVar37.o(R.drawable.msg_permissions, ve6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, ve6.M0(2131752247, "ChannelSubscribers"), true);
                    vpb vpbVar39 = this.Y;
                    String M020 = ve6.M0(2131752419, null);
                    vpb vpbVar40 = this.Z;
                    vpbVar39.o(R.drawable.msg_chats_remove, M020, vpbVar40 != null && vpbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, ve6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(ae2.w(1, this.x0) ? i : 8);
            w0(z3);
            if (this.y0 == null || !ae2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                vpb vpbVar41 = this.W;
                if (i17 > 0) {
                    vpbVar41.u(ve6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    vpbVar41.u(ve6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            x0(null);
        }
    }

    public final void u0(boolean z) {
        yk3 yk3Var;
        qj3 qj3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof ov1) {
                    ov1 ov1Var = (ov1) fragmentStack.get(i);
                    if (ov1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(ov1Var, false);
                        ov1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, ov1Var)) {
                            nr7.e().j(ov1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new w4c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof w4c)) {
                    w4c w4cVar = (w4c) fragmentStack.get(i);
                    if (w4cVar.f() != null && w4cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(w4cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof yk3) && (yk3Var = (yk3) fragmentStack.get(i)) != null && (qj3Var = yk3Var.H3) != null && qj3Var.c()) {
                    yk3Var.H3.a();
                }
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(ve6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(ve6.M0(2131752977, null), ve6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void w0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ae2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = ve6.M0(2131746098, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(ve6.M0(2131746106, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? ve6.M0(2131746098, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? ve6.M0(2131746098, null) : ve6.a0(null, null, 2131746103, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = ve6.M0(2131746105, null);
        }
        str = str2;
        this.P.u(ve6.M0(2131746106, null), str, z, R.drawable.msg_reactions2, true);
    }

    @Override // yq5
    public final boolean x() {
        return false;
    }

    public final void x0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(ve6.M0(2131746815, null), ve6.M0(2131746805, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(ve6.M0(2131746815, null), l4b.a1(false, ve6.a0(null, null, 2131746789, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // yq5
    public final void T() {
    }
}
