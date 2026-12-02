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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class ha2 extends e implements xq5, kr7 {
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
    public pha H;
    public boolean H0;
    public xpb I;
    public boolean I0;
    public xpb J;
    public boolean J0;
    public xpb K;
    public boolean K0;
    public xpb L;
    public TLRPC.ChatReactions L0;
    public u78 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public xpb N;
    public boolean N0;
    public xpb O;
    public boolean O0;
    public xpb P;
    public boolean P0;
    public nqb Q;
    public final ArrayList Q0;
    public xpb R;
    public final ea2 R0;
    public LinearLayout S;
    public t69 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public xpb U;
    public xpb V;
    public xpb W;
    public xpb X;
    public xpb Y;
    public xpb Z;
    public oqa a;
    public xpb a0;
    public hd b;
    public xpb b0;
    public UndoView c;
    public fa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public wb0 e;
    public vrb e0;
    public m81 f;
    public xpb f0;
    public xpb g0;
    public AnimatorSet h;
    public cp2 h0;
    public nqb i0;
    public xpb j0;
    public nqb k0;
    public xpb l0;
    public xpb m0;
    public RadialProgressView n;
    public xpb n0;
    public xpb o0;
    public xpb p0;
    public xpb q0;
    public final bc0 r;
    public xpb r0;
    public final yq5 s;
    public nqb s0;
    public nqb t0;
    public xpb u0;
    public TLRPC.FileLocation v0;
    public tv3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public i3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ha2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ea2(this);
        this.r = new bc0((atb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new yq5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new yq5((M0 == null || !ae2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        jh4 jh4Var = new jh4(10);
        jh4Var.a.setTypeface(gl.o1("fonts/num.otf"));
        jh4Var.f = etb.w0(null, etb.Ck, false);
        jh4Var.n = false;
        spannableStringBuilder.setSpan(jh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // xq5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // xq5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // xq5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.xj));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
    }

    public final boolean c0(boolean z) {
        tv3 tv3Var;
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
            tv3 tv3Var2 = this.w;
            if ((tv3Var2 != null && !this.D0.first_name.equals(tv3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ue6.M0(2131743368, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131752956, null);
                    alertDialog$Builder.j(ue6.M0(2131754201, null), new ba2(this, b2));
                    alertDialog$Builder.g(ue6.M0(2131747294, null), new ba2(this, b));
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
        if ((chatFull != null && ae2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((tv3Var = this.w) != null && !this.x0.title.equals(tv3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ue6.M0(2131743368, "UserRestrictionsApplyChanges");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                if (this.J0) {
                    hdVar2.U = ue6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    hdVar2.U = ue6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ue6.M0(2131754201, "ApplyTheme"), new ba2(this, (byte) 2));
                alertDialog$Builder2.g(ue6.M0(2131747294, "PassportDiscard"), new ba2(this, (byte) 3));
                showDialog(hdVar2);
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
        uy0 uy0Var;
        int i2;
        final ha2 ha2Var;
        int i3;
        int i4;
        ytb ytbVar;
        Integer num2;
        boolean z;
        CharSequence b1;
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
        xpb xpbVar;
        xpb xpbVar2;
        int i6;
        xpb xpbVar3;
        xpb xpbVar4;
        xpb xpbVar5;
        xpb xpbVar6;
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
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        uy0 uy0Var2 = new uy0(this, context, (byte) 2);
        uy0Var2.setOnTouchListener(new q02((byte) 3));
        this.fragmentView = uy0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        i3a i3aVar = new i3a(context, this.x, this.resourceProvider, false);
        this.y = i3aVar;
        i3aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        uy0Var2.addView(this.y, vxe.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(ue6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i9 = etb.d6;
        cub.h(i9, null, linearLayout2);
        u1Var.addView(this.d, vxe.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, vxe.o(-1, -2));
        wb0 wb0Var = new wb0((byte) 3, context, this);
        this.e = wb0Var;
        wb0Var.setRoundRadius(this.F0 ? gl.M(16.0f) : gl.M(32.0f));
        byte b3 = 4;
        if (this.D0 != null || ae2.d(this.x0)) {
            wb0 wb0Var2 = this.e;
            boolean z3 = ue6.a0;
            frameLayout.addView(wb0Var2, vxe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            m81 m81Var = new m81(this, context, paint, b3);
            this.f = m81Var;
            boolean z4 = ue6.a0;
            frameLayout.addView(m81Var, vxe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(gl.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = ue6.a0;
            frameLayout.addView(radialProgressView2, vxe.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    byte b5 = 4;
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ha2Var4.w0;
                            xpb xpbVar7 = ha2Var4.I;
                            boolean z6 = xpbVar7 != null && xpbVar7.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b5);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
        } else {
            wb0 wb0Var3 = this.e;
            boolean z6 = ue6.a0;
            frameLayout.addView(wb0Var3, vxe.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        tv3 tv3Var2 = new tv3(context, uy0Var2, this);
        this.w = tv3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            tv3Var2.setHint(ue6.L0(2131752997));
        } else if (this.J0) {
            tv3Var2.setHint(ue6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            tv3Var2.setHint(ue6.M0(2131749168, "GroupName"));
            r22 = false;
        }
        tv3 tv3Var3 = this.w;
        TLRPC.Chat chat3 = this.x0;
        tv3Var3.setEnabled((chat3 != null || ae2.d(chat3)) ? true : r22);
        tv3 tv3Var4 = this.w;
        tv3Var4.setFocusable(tv3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        tv3 tv3Var5 = this.w;
        boolean z7 = ue6.a0;
        frameLayout.addView(tv3Var5, vxe.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, vxe.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || ae2.d(this.x0)) {
            fa2 fa2Var = new fa2(context);
            this.c0 = fa2Var;
            cub.Q(fa2Var, etb.L0(r22), null, cub.M(etb.i6));
            this.c0.g(etb.v6, etb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    byte b5 = 4;
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ha2Var4.w0;
                            xpb xpbVar7 = ha2Var4.I;
                            boolean z62 = xpbVar7 != null && xpbVar7.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b5);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, vxe.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        cub.E(this.F, etb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i10 = etb.G6;
        cub.X(editTextBoldCursor2, i10, null);
        int i11 = r22;
        this.F.setPadding(i11, i11, i11, gl.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(ue6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || ae2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(or7.d4)});
        this.F.setHint(ue6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        cub.u(this.F, i10);
        this.F.setCursorSize(gl.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, vxe.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, vxe.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new ti1((byte) 1));
        pha phaVar = new pha(context);
        this.H = phaVar;
        u1Var.addView(phaVar, vxe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, vxe.o(-1, -2));
        TLRPC.Chat chat4 = this.x0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull4 = this.y0) == null || chatFull4.can_set_location)) {
                xpb xpbVar7 = new xpb(context);
                this.I = xpbVar7;
                cub.Q(xpbVar7, etb.L0(true), cub.M(i9), cub.M(etb.i6));
                this.G.addView(this.I, vxe.o(-1, -2));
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
                        iq5 iq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.B0(ha2Var4.y0);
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
                                                    iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                eh2Var2.B0(ha2Var4.y0);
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
                                ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.n0();
                                break;
                            case 13:
                                ha2Var4.i0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    ag6 ag6Var = new ag6(4);
                                    ag6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(ag6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                xpb xpbVar72 = ha2Var4.I;
                                boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                        wa2Var.d0(false);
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
                                zn8 zn8Var = new zn8(ha2Var4.w0);
                                zn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(zn8Var);
                                break;
                            case 19:
                                ha2Var4.f0();
                                break;
                            case 20:
                                df5 df5Var = new df5(-ha2Var4.x0.id);
                                df5Var.c = ha2Var4.M0;
                                df5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(df5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.B0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                in6Var.m0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(in6Var);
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
                                Bundle j6 = rw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull3 = this.y0) == null || chatFull3.can_set_username)) {
                xpb xpbVar8 = new xpb(context);
                this.J = xpbVar8;
                cub.Q(xpbVar8, etb.L0(true), cub.M(i9), cub.M(etb.i6));
                this.G.addView(this.J, vxe.o(-1, -2));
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
                        iq5 iq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.B0(ha2Var4.y0);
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
                                                    iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                eh2Var2.B0(ha2Var4.y0);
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
                                ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.n0();
                                break;
                            case 13:
                                ha2Var4.i0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    ag6 ag6Var = new ag6(4);
                                    ag6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(ag6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                xpb xpbVar72 = ha2Var4.I;
                                boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                        wa2Var.d0(false);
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
                                zn8 zn8Var = new zn8(ha2Var4.w0);
                                zn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(zn8Var);
                                break;
                            case 19:
                                ha2Var4.f0();
                                break;
                            case 20:
                                df5 df5Var = new df5(-ha2Var4.x0.id);
                                df5Var.c = ha2Var4.M0;
                                df5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(df5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.B0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                in6Var.m0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(in6Var);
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
                                Bundle j6 = rw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            }
            if (ae2.T(this.x0) && ((this.J0 && ae2.y(1, this.x0)) || (!this.J0 && ae2.y(0, this.x0)))) {
                xpb xpbVar9 = new xpb(context);
                this.K = xpbVar9;
                cub.Q(xpbVar9, etb.L0(true), cub.M(i9), cub.M(etb.i6));
                this.G.addView(this.K, vxe.o(-1, -2));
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
                        iq5 iq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.B0(ha2Var4.y0);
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
                                                    iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                eh2Var2.B0(ha2Var4.y0);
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
                                ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.n0();
                                break;
                            case 13:
                                ha2Var4.i0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    ag6 ag6Var = new ag6(4);
                                    ag6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(ag6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                xpb xpbVar72 = ha2Var4.I;
                                boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                        wa2Var.d0(false);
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
                                zn8 zn8Var = new zn8(ha2Var4.w0);
                                zn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(zn8Var);
                                break;
                            case 19:
                                ha2Var4.f0();
                                break;
                            case 20:
                                df5 df5Var = new df5(-ha2Var4.x0.id);
                                df5Var.c = ha2Var4.M0;
                                df5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(df5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.B0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                in6Var.m0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(in6Var);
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
                                Bundle j6 = rw6.j(9, "chatMode");
                                j6.putLong("chat_id", ha2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                ha2Var4.presentFragment(new ov1(j6));
                                break;
                        }
                    }
                });
            }
            if (ae2.V(this.x0) && this.J0 && ae2.y(1, this.x0)) {
                xpb xpbVar10 = new xpb(context);
                this.L = xpbVar10;
                cub.Q(xpbVar10, etb.L0(true), cub.M(i9), cub.M(etb.i6));
                this.L.s(ue6.L0(2131746810), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.G.addView(this.L, vxe.o(-1, -2));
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
                        iq5 iq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.B0(ha2Var4.y0);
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
                                                    iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                eh2Var2.B0(ha2Var4.y0);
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
                                ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.n0();
                                break;
                            case 13:
                                ha2Var4.i0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    ag6 ag6Var = new ag6(4);
                                    ag6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(ag6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                xpb xpbVar72 = ha2Var4.I;
                                boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                        wa2Var.d0(false);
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
                                zn8 zn8Var = new zn8(ha2Var4.w0);
                                zn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(zn8Var);
                                break;
                            case 19:
                                ha2Var4.f0();
                                break;
                            case 20:
                                df5 df5Var = new df5(-ha2Var4.x0.id);
                                df5Var.c = ha2Var4.M0;
                                df5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(df5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.B0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                in6Var.m0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(in6Var);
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
                                Bundle j6 = rw6.j(9, "chatMode");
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
                u78 u78Var = new u78(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = u78Var;
                cub.Q(u78Var, etb.L0(true), cub.M(i), cub.M(etb.i6));
                this.G.addView(this.M, vxe.o(-1, -2));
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
                        iq5 iq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.B0(ha2Var4.y0);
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
                                                    iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                eh2Var2.B0(ha2Var4.y0);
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
                                ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.n0();
                                break;
                            case 13:
                                ha2Var4.i0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    ag6 ag6Var = new ag6(4);
                                    ag6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(ag6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ha2Var4.w0;
                                xpb xpbVar72 = ha2Var4.I;
                                boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                        wa2Var.d0(false);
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
                                zn8 zn8Var = new zn8(ha2Var4.w0);
                                zn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(zn8Var);
                                break;
                            case 19:
                                ha2Var4.f0();
                                break;
                            case 20:
                                df5 df5Var = new df5(-ha2Var4.x0.id);
                                df5Var.c = ha2Var4.M0;
                                df5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(df5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.B0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                in6Var.m0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(in6Var);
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
                                Bundle j6 = rw6.j(9, "chatMode");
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
                xpb xpbVar11 = new xpb(23, this.resourceProvider, context, false, true);
                context4 = context;
                this.N = xpbVar11;
                cub.Q(xpbVar11, etb.L0(true), cub.M(i), cub.M(etb.i6));
                this.N.n(R.drawable.msg_translate, ue6.L0(2131752424), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j4, new vhc(this) { // from class: z92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = this;
                    }

                    @Override // vhc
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
                this.G.addView(this.N, vxe.o(i3, -2));
                i2 = i8;
                f2 = f;
                ha2Var3 = this;
                this.N.setOnClickListener(new cg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!ha2Var3.J0 && ae2.w(2, ha2Var3.x0) && (ae2.T(ha2Var3.x0) || ha2Var3.x0.creator)) {
                xpb xpbVar12 = new xpb(context4);
                ha2Var3.O = xpbVar12;
                cub.Q(xpbVar12, etb.L0(true), cub.M(i), cub.M(etb.i6));
                ha2Var3.G.addView(ha2Var3.O, vxe.o(i3, -2));
                ha2Var3.O.setOnClickListener(new fc1((Object) ha2Var3, (Object) context4, (byte) 15));
            }
            if (ae2.n0(ha2Var3.x0) && ae2.N(ha2Var3.x0) && !ae2.Y(ha2Var3.x0)) {
                final byte b11 = 1;
                fg7.s1(ha2Var3.currentAccount).G0().a(-ha2Var3.x0.id, new vhc(ha2Var3) { // from class: z92
                    public final /* synthetic */ ha2 b;

                    {
                        this.b = ha2Var3;
                    }

                    @Override // vhc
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
                u78 u78Var2 = new u78(ha2Var3.currentAccount, -ha2Var3.x0.id, getResourceProvider(), context5);
                ha2Var.M = u78Var2;
                cub.Q(u78Var2, etb.L0(true), cub.M(i), cub.M(etb.i6));
                ha2Var.G.addView(ha2Var.M, vxe.o(i3, -2));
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
                        iq5 iq5Var = null;
                        ha2 ha2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ha2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                eh2 eh2Var = new eh2(bundle);
                                eh2Var.B0(ha2Var4.y0);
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
                                                    iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                eh2Var2.B0(ha2Var4.y0);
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
                                ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                break;
                            case 10:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                break;
                            case 11:
                                y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                break;
                            case 12:
                                ha2Var4.n0();
                                break;
                            case 13:
                                ha2Var4.i0();
                                break;
                            case 14:
                                ha2 ha2Var5 = this.b;
                                ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(ha2Var4)) {
                                    ag6 ag6Var = new ag6(4);
                                    ag6Var.m0 = -ha2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                    ha2Var4.presentFragment(ag6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = ha2Var4.w0;
                                xpb xpbVar72 = ha2Var4.I;
                                boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                        wa2Var.d0(false);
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
                                zn8 zn8Var = new zn8(ha2Var4.w0);
                                zn8Var.s = new ba2(ha2Var4, b52);
                                ha2Var4.presentFragment(zn8Var);
                                break;
                            case 19:
                                ha2Var4.f0();
                                break;
                            case 20:
                                df5 df5Var = new df5(-ha2Var4.x0.id);
                                df5Var.c = ha2Var4.M0;
                                df5Var.m0 = ha2Var4;
                                ha2Var4.presentFragment(df5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ha2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                eh2 eh2Var3 = new eh2(bundle4);
                                eh2Var3.B0(ha2Var4.y0);
                                ha2Var4.presentFragment(eh2Var3);
                                break;
                            case 22:
                                in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                in6Var.m0(chatFull8, chatFull8.exported_invite);
                                ha2Var4.presentFragment(in6Var);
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
                                Bundle j6 = rw6.j(9, "chatMode");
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
                xpb xpbVar13 = new xpb(23, null, context, false, true);
                context2 = context;
                ha2Var.R = xpbVar13;
                cub.Q(xpbVar13, etb.L0(true), cub.M(i), cub.M(etb.i6));
                ha2Var.R.n(R.drawable.msg_topics, ue6.L0(2131752239), ha2Var.F0);
                ha2Var.R.getCheckBox().setIcon(ha2Var.G0 ? 0 : R.drawable.permission_locked);
                ha2Var.G.addView(ha2Var.R, vxe.c(f2, i3));
                ha2Var.R.setOnClickListener(new fc1((Object) ha2Var, (Object) frameLayout, (byte) 16));
            }
            ha2Var.t0();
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
            ha2Var.a = ha2Var.simpleActionBar.E(ue6.L0(2131745661));
        }
        if (ha2Var.I == null && ha2Var.O == null && ha2Var.J == null && ha2Var.K == null && ha2Var.R == null) {
            i4 = -2;
        } else {
            nqb nqbVar = new nqb(i2, ha2Var.resourceProvider, context2);
            ha2Var.Q = nqbVar;
            if (ha2Var.R != null) {
                nqbVar.setText(ue6.L0(2131750540));
            } else {
                nqbVar.setFixedSize(i2);
            }
            i4 = -2;
            u1Var.addView(ha2Var.Q, vxe.o(i3, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ha2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(ha2Var.S, vxe.o(i3, i4));
        final byte b13 = 8;
        if (ha2Var.x0 != null) {
            xpb xpbVar14 = new xpb(context2);
            ha2Var.Y = xpbVar14;
            rf0 L0 = etb.L0(false);
            int i12 = etb.i6;
            ytbVar = null;
            cub.Q(xpbVar14, L0, null, cub.M(i12));
            xpb xpbVar15 = ha2Var.Y;
            if (!ae2.T(ha2Var.x0)) {
                TLRPC.Chat chat5 = ha2Var.x0;
                if (!chat5.creator && (!ae2.N(chat5) || !ae2.d(ha2Var.x0))) {
                    i5 = 8;
                    xpbVar15.setVisibility(i5);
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
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j6 = rw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    xpb xpbVar16 = new xpb(context2);
                    ha2Var.W = xpbVar16;
                    cub.Q(xpbVar16, etb.L0(false), null, cub.M(i12));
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
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j6 = rw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    xpb xpbVar17 = new xpb(context2);
                    ha2Var.P = xpbVar17;
                    cub.Q(xpbVar17, etb.L0(false), null, cub.M(i12));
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
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j6 = rw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    if (ae2.y(28, ha2Var.x0)) {
                        xpb xpbVar18 = new xpb(context2);
                        ha2Var.f0 = xpbVar18;
                        cub.Q(xpbVar18, etb.L0(false), null, cub.M(i12));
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
                                iq5 iq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.B0(ha2Var4.y0);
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
                                                            iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        eh2Var2.B0(ha2Var4.y0);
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
                                        ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.n0();
                                        break;
                                    case 13:
                                        ha2Var4.i0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            ag6 ag6Var = new ag6(4);
                                            ag6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(ag6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        xpb xpbVar72 = ha2Var4.I;
                                        boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                                wa2Var.d0(false);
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
                                        zn8 zn8Var = new zn8(ha2Var4.w0);
                                        zn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(zn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.f0();
                                        break;
                                    case 20:
                                        df5 df5Var = new df5(-ha2Var4.x0.id);
                                        df5Var.c = ha2Var4.M0;
                                        df5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(df5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.B0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        in6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(in6Var);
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
                                        Bundle j6 = rw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                        ha2Var.d0();
                    }
                    xpb xpbVar19 = new xpb(context2);
                    ha2Var.X = xpbVar19;
                    final byte b18 = 0;
                    cub.Q(xpbVar19, etb.L0(false), null, cub.M(i12));
                    ha2Var.X.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b18;
                            byte b52 = 4;
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j6 = rw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    xpb xpbVar20 = new xpb(context2);
                    ha2Var.U = xpbVar20;
                    cub.Q(xpbVar20, etb.L0(false), null, cub.M(i12));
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
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j6 = rw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    if (!ae2.V(ha2Var.x0)) {
                        xpb xpbVar21 = new xpb(context2);
                        ha2Var.V = xpbVar21;
                        cub.Q(xpbVar21, etb.L0(false), null, cub.M(i12));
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
                                iq5 iq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.B0(ha2Var4.y0);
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
                                                            iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        eh2Var2.B0(ha2Var4.y0);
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
                                        ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.n0();
                                        break;
                                    case 13:
                                        ha2Var4.i0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            ag6 ag6Var = new ag6(4);
                                            ag6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(ag6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        xpb xpbVar72 = ha2Var4.I;
                                        boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                                wa2Var.d0(false);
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
                                        zn8 zn8Var = new zn8(ha2Var4.w0);
                                        zn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(zn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.f0();
                                        break;
                                    case 20:
                                        df5 df5Var = new df5(-ha2Var4.x0.id);
                                        df5Var.c = ha2Var4.M0;
                                        df5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(df5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.B0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        in6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(in6Var);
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
                                        Bundle j6 = rw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    xpb xpbVar22 = new xpb(context2);
                    ha2Var.a0 = xpbVar22;
                    xpbVar22.o(R.drawable.menu_feature_premium, b0(ue6.L0(2131752438)), false);
                    cub.Q(ha2Var.a0, etb.L0(false), null, cub.M(i12));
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
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j6 = rw6.j(9, "chatMode");
                                    j6.putLong("chat_id", ha2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j6));
                                    break;
                            }
                        }
                    });
                    ha2Var.a0.setVisibility(8);
                    if (!ae2.T(ha2Var.x0) || ha2Var.x0.gigagroup) {
                        xpb xpbVar23 = new xpb(context2);
                        ha2Var.Z = xpbVar23;
                        xpbVar23.o(R.drawable.msg_log, ue6.L0(2131751036), false);
                        cub.Q(ha2Var.Z, etb.L0(false), null, cub.M(i12));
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
                                iq5 iq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.B0(ha2Var4.y0);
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
                                                            iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        eh2Var2.B0(ha2Var4.y0);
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
                                        ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.n0();
                                        break;
                                    case 13:
                                        ha2Var4.i0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            ag6 ag6Var = new ag6(4);
                                            ag6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(ag6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        xpb xpbVar72 = ha2Var4.I;
                                        boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                                wa2Var.d0(false);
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
                                        zn8 zn8Var = new zn8(ha2Var4.w0);
                                        zn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(zn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.f0();
                                        break;
                                    case 20:
                                        df5 df5Var = new df5(-ha2Var4.x0.id);
                                        df5Var.c = ha2Var4.M0;
                                        df5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(df5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.B0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        in6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(in6Var);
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
                                        Bundle j6 = rw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (ae2.R(ha2Var.x0)) {
                        xpb xpbVar24 = new xpb(context2);
                        ha2Var.b0 = xpbVar24;
                        xpbVar24.o(R.drawable.msg_stats, ue6.L0(2131744535), true);
                        cub.Q(ha2Var.b0, etb.L0(false), null, cub.M(i12));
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
                                iq5 iq5Var = null;
                                ha2 ha2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ha2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        eh2 eh2Var = new eh2(bundle);
                                        eh2Var.B0(ha2Var4.y0);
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
                                                            iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        eh2Var2.B0(ha2Var4.y0);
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
                                        ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                        break;
                                    case 12:
                                        ha2Var4.n0();
                                        break;
                                    case 13:
                                        ha2Var4.i0();
                                        break;
                                    case 14:
                                        ha2 ha2Var5 = this.b;
                                        ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(ha2Var4)) {
                                            ag6 ag6Var = new ag6(4);
                                            ag6Var.m0 = -ha2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                            ha2Var4.presentFragment(ag6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ha2Var4.w0;
                                        xpb xpbVar72 = ha2Var4.I;
                                        boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                                wa2Var.d0(false);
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
                                        zn8 zn8Var = new zn8(ha2Var4.w0);
                                        zn8Var.s = new ba2(ha2Var4, b52);
                                        ha2Var4.presentFragment(zn8Var);
                                        break;
                                    case 19:
                                        ha2Var4.f0();
                                        break;
                                    case 20:
                                        df5 df5Var = new df5(-ha2Var4.x0.id);
                                        df5Var.c = ha2Var4.M0;
                                        df5Var.m0 = ha2Var4;
                                        ha2Var4.presentFragment(df5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ha2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                        eh2 eh2Var3 = new eh2(bundle4);
                                        eh2Var3.B0(ha2Var4.y0);
                                        ha2Var4.presentFragment(eh2Var3);
                                        break;
                                    case 22:
                                        in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                        in6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ha2Var4.presentFragment(in6Var);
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
                                        Bundle j6 = rw6.j(9, "chatMode");
                                        j6.putLong("chat_id", ha2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                        ha2Var4.presentFragment(new ov1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ha2Var.S.addView(ha2Var.P, vxe.o(i3, -2));
                    xpbVar = ha2Var.f0;
                    if (xpbVar != null) {
                        ha2Var.S.addView(xpbVar, vxe.o(i3, -2));
                    }
                    if (!ha2Var.J0 && !ha2Var.x0.gigagroup) {
                        ha2Var.S.addView(ha2Var.Y, vxe.o(i3, -2));
                    }
                    if (!ha2Var.J0) {
                        ha2Var.S.addView(ha2Var.W, vxe.o(i3, -2));
                    }
                    ha2Var.S.addView(ha2Var.X, vxe.o(i3, -2));
                    ha2Var.S.addView(ha2Var.U, vxe.o(i3, -2));
                    xpbVar2 = ha2Var.V;
                    if (xpbVar2 != null && (chatFull2 = ha2Var.y0) != null && chatFull2.requests_pending > 0) {
                        ha2Var.S.addView(xpbVar2, vxe.o(i3, -2));
                    }
                    if (ha2Var.J0) {
                        ha2Var.S.addView(ha2Var.W, vxe.o(i3, -2));
                    }
                    if (!ha2Var.J0 || ha2Var.x0.gigagroup) {
                        i6 = -2;
                        ha2Var.S.addView(ha2Var.Y, vxe.o(i3, -2));
                    } else {
                        i6 = -2;
                    }
                    xpbVar3 = ha2Var.b0;
                    if (xpbVar3 != null) {
                        ha2Var.S.addView(xpbVar3, vxe.o(i3, i6));
                    }
                    xpbVar4 = ha2Var.Z;
                    if (xpbVar4 != null) {
                        ha2Var.S.addView(xpbVar4, vxe.o(i3, i6));
                    }
                    xpbVar5 = ha2Var.a0;
                    if (xpbVar5 != null) {
                        ha2Var.S.addView(xpbVar5, vxe.o(i3, i6));
                    }
                    if (ha2Var.a0 != null && ha2Var.getMessagesController().l4.L2.f() && ae2.V(ha2Var.x0)) {
                        ha2Var.a0.setVisibility(0);
                    }
                    xpbVar6 = ha2Var.Z;
                    if (xpbVar6 != null) {
                        xpb xpbVar25 = ha2Var.a0;
                        xpbVar6.setNeedDivider(xpbVar25 != null && xpbVar25.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            xpbVar15.setVisibility(i5);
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            xpb xpbVar162 = new xpb(context2);
            ha2Var.W = xpbVar162;
            cub.Q(xpbVar162, etb.L0(false), null, cub.M(i12));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            xpb xpbVar172 = new xpb(context2);
            ha2Var.P = xpbVar172;
            cub.Q(xpbVar172, etb.L0(false), null, cub.M(i12));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            if (ae2.y(28, ha2Var.x0)) {
            }
            xpb xpbVar192 = new xpb(context2);
            ha2Var.X = xpbVar192;
            final byte b182 = 0;
            cub.Q(xpbVar192, etb.L0(false), null, cub.M(i12));
            ha2Var.X.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b182;
                    byte b52 = 4;
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            xpb xpbVar202 = new xpb(context2);
            ha2Var.U = xpbVar202;
            cub.Q(xpbVar202, etb.L0(false), null, cub.M(i12));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            if (!ae2.V(ha2Var.x0)) {
            }
            xpb xpbVar222 = new xpb(context2);
            ha2Var.a0 = xpbVar222;
            xpbVar222.o(R.drawable.menu_feature_premium, b0(ue6.L0(2131752438)), false);
            cub.Q(ha2Var.a0, etb.L0(false), null, cub.M(i12));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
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
            xpb xpbVar232 = new xpb(context2);
            ha2Var.Z = xpbVar232;
            xpbVar232.o(R.drawable.msg_log, ue6.L0(2131751036), false);
            cub.Q(ha2Var.Z, etb.L0(false), null, cub.M(i12));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            if (ae2.R(ha2Var.x0)) {
            }
            ha2Var.S.addView(ha2Var.P, vxe.o(i3, -2));
            xpbVar = ha2Var.f0;
            if (xpbVar != null) {
            }
            if (!ha2Var.J0) {
                ha2Var.S.addView(ha2Var.Y, vxe.o(i3, -2));
            }
            if (!ha2Var.J0) {
            }
            ha2Var.S.addView(ha2Var.X, vxe.o(i3, -2));
            ha2Var.S.addView(ha2Var.U, vxe.o(i3, -2));
            xpbVar2 = ha2Var.V;
            if (xpbVar2 != null) {
                ha2Var.S.addView(xpbVar2, vxe.o(i3, -2));
            }
            if (ha2Var.J0) {
            }
            if (ha2Var.J0) {
            }
            i6 = -2;
            ha2Var.S.addView(ha2Var.Y, vxe.o(i3, -2));
            xpbVar3 = ha2Var.b0;
            if (xpbVar3 != null) {
            }
            xpbVar4 = ha2Var.Z;
            if (xpbVar4 != null) {
            }
            xpbVar5 = ha2Var.a0;
            if (xpbVar5 != null) {
            }
            if (ha2Var.a0 != null) {
                ha2Var.a0.setVisibility(0);
            }
            xpbVar6 = ha2Var.Z;
            if (xpbVar6 != null) {
            }
        } else {
            ytbVar = null;
        }
        if (ha2Var.D0 != null) {
            xpb xpbVar26 = new xpb(context2);
            ha2Var.l0 = xpbVar26;
            rf0 L02 = etb.L0(false);
            int i13 = etb.i6;
            cub.Q(xpbVar26, L02, ytbVar, cub.M(i13));
            ha2Var.l0.setPrioritizeTitleOverValue(true);
            ha2Var.S.addView(ha2Var.l0, vxe.o(i3, -2));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            ha2Var.w0();
            xpb xpbVar27 = new xpb(context2);
            ha2Var.o0 = xpbVar27;
            cub.Q(xpbVar27, etb.L0(false), ytbVar, cub.M(i13));
            ha2Var.o0.s(b0(ue6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            ha2Var.S.addView(ha2Var.o0, vxe.o(i3, -2));
            ha2Var.o0.setOnClickListener(new View.OnClickListener(ha2Var) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b13;
                    byte b52 = 4;
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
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
                xpb xpbVar28 = ha2Var.o0;
                if (userFull.starref_program == null) {
                    format = ue6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r1.commission_permille / 10.0f));
                }
                xpbVar28.w(format, z2);
            }
            if (!ha2Var.getMessagesController().l4.K2.f()) {
                ha2Var.o0.setVisibility(8);
            }
            xpb xpbVar29 = new xpb(context2);
            ha2Var.p0 = xpbVar29;
            cub.Q(xpbVar29, etb.L0(false), ytbVar, cub.M(i13));
            ha2Var.p0.o(R.drawable.msg_log, ue6.L0(2131753077), true);
            ha2Var.S.addView(ha2Var.p0, vxe.o(i3, -2));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            xpb xpbVar30 = new xpb(context2);
            ha2Var.q0 = xpbVar30;
            cub.Q(xpbVar30, etb.L0(false), ytbVar, cub.M(i13));
            ha2Var.q0.o(R.drawable.msg_media, ue6.L0(2131753078), true);
            ha2Var.S.addView(ha2Var.q0, vxe.o(i3, -2));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            xpb xpbVar31 = new xpb(context2);
            ha2Var.r0 = xpbVar31;
            cub.Q(xpbVar31, etb.L0(false), ytbVar, cub.M(i13));
            ha2Var.r0.o(R.drawable.msg_bot, ue6.L0(2131753086), true);
            ha2Var.S.addView(ha2Var.r0, vxe.o(i3, -2));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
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
            u1Var.addView(new pha(context2), vxe.o(i3, -2));
        } else if (ha2Var.D0 != null) {
            ha2Var.s0 = new nqb(12, ha2Var.resourceProvider, context2);
            String L03 = ue6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != i3) {
                valueOf.setSpan(new ga2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ha2Var.s0.setText(valueOf);
            u1Var.addView(ha2Var.s0, vxe.o(i3, -2));
            xpb xpbVar32 = new xpb(context2);
            ha2Var.u0 = xpbVar32;
            rf0 L04 = etb.L0(true);
            ytb M = cub.M(i);
            int i14 = etb.i6;
            cub.Q(xpbVar32, L04, M, cub.M(i14));
            ha2Var.u0.o(R.drawable.menu_factcheck, ue6.L0(2131752902), false);
            xpb xpbVar33 = ha2Var.u0;
            int i15 = etb.q6;
            xpbVar33.g(i15, i15);
            u1Var.addView(ha2Var.u0, vxe.o(i3, -2));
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
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j6 = rw6.j(9, "chatMode");
                            j6.putLong("chat_id", ha2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j6));
                            break;
                    }
                }
            });
            nqb nqbVar2 = new nqb(12, ha2Var.resourceProvider, context2);
            ha2Var.t0 = nqbVar2;
            nqbVar2.setFixedSize(12);
            u1Var.addView(ha2Var.t0, vxe.o(i3, -2));
            xpb xpbVar34 = ha2Var.u0;
            TLRPC.UserFull userFull2 = ha2Var.E0;
            xpbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            nqb nqbVar3 = ha2Var.t0;
            TLRPC.UserFull userFull3 = ha2Var.E0;
            nqbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ha2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ha2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(ha2Var.T, vxe.o(i3, -2));
                li5 li5Var = new li5(context2);
                li5Var.setText(ue6.L0(2131753097));
                ha2Var.T.addView(li5Var, vxe.o(i3, -2));
                xpb xpbVar35 = new xpb(context2);
                ha2Var.m0 = xpbVar35;
                cub.Q(xpbVar35, etb.L0(false), ytbVar, cub.M(i14));
                ha2Var.m0.setPrioritizeTitleOverValue(true);
                ha2Var.T.addView(ha2Var.m0, vxe.o(i3, -2));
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
                    ha2Var.m0.s(ue6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new de6(gl.M(30.0f), ha2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    ha2Var.m0.s(ue6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                }
                ha2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                xpb xpbVar36 = new xpb(context2);
                ha2Var.n0 = xpbVar36;
                cub.Q(xpbVar36, etb.L0(false), null, cub.M(i14));
                final byte b30 = 1;
                ha2Var.n0.setPrioritizeTitleOverValue(true);
                ha2Var.T.addView(ha2Var.n0, vxe.o(-1, -2));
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
                    xpb xpbVar37 = ha2Var.n0;
                    String L05 = ue6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = m4b.b1(false, TextUtils.concat("XTR", m4b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    xpbVar37.s(L05, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new de6(gl.M(30.0f), ha2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    ha2Var.n0.s(ue6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ha2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                nqb nqbVar4 = new nqb(12, ha2Var.getResourceProvider(), context2);
                nqbVar4.setFixedSize(12);
                num2 = num;
                nqbVar4.setTag(R.id.fit_width_tag, num2);
                u1Var.addView(nqbVar4, vxe.o(-1, 12));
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
                        rf0 L06 = etb.L0(false);
                        int i17 = etb.i6;
                        cub.Q(cp2Var2, L06, null, cub.M(i17));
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
                                            ha2Var4.presentFragment(new ap2(rw6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new to2(rw6.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        u1Var.addView(ha2Var.h0, vxe.o(-1, -2));
                        xpb xpbVar38 = new xpb(context2);
                        ha2Var.j0 = xpbVar38;
                        xpbVar38.o(R.drawable.outline_community_remove_24, ue6.L0(z8 ? 2131751841 : ha2Var.J0 ? 2131751840 : 2131751839), false);
                        xpb xpbVar39 = ha2Var.j0;
                        int i18 = etb.p7;
                        xpbVar39.g(i18, i18);
                        cub.Q(ha2Var.j0, etb.L0(false), null, cub.M(i17));
                        xpb xpbVar40 = ha2Var.j0;
                        ha2Var2 = ha2Var;
                        context3 = context;
                        xpbVar40.setOnClickListener(new View.OnClickListener() { // from class: y92
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = ue6.M0(2131751872, null);
                                ha2 ha2Var4 = ha2.this;
                                ij.s0(ha2Var4, M0, ue6.M0(z8 ? 2131751874 : ha2Var4.J0 ? 2131751873 : 2131751871, null), ue6.M0(2131746035, null), true, new g30(ha2Var4, j5, j6, (byte) 2));
                            }
                        });
                        u1Var.addView(ha2Var2.j0, vxe.o(-1, -2));
                        nqb nqbVar5 = new nqb(12, ha2Var2.getResourceProvider(), context3);
                        ha2Var2.k0 = nqbVar5;
                        nqbVar5.setFixedSize(14);
                        ha2Var2.k0.setTag(R.id.fit_width_tag, num2);
                        u1Var.addView(ha2Var2.k0, vxe.o(-1, 14));
                    } else {
                        ha2Var2 = ha2Var;
                        context3 = context2;
                        xpb xpbVar41 = new xpb(context3);
                        ha2Var2.g0 = xpbVar41;
                        xpbVar41.g(etb.v6, etb.u6);
                        cub.V(ha2Var2.g0.getTextView(), etb.Zl);
                        cub.Q(ha2Var2.g0, etb.L0(false), null, cub.M(etb.i6));
                        ha2Var2.g0.o(R.drawable.msg_groups, ue6.L0(z8 ? 2131751938 : ha2Var2.J0 ? 2131751936 : 2131751933), false);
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
                                            ha2Var4.presentFragment(new ap2(rw6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new to2(rw6.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        nqb nqbVar6 = new nqb(12, ha2Var2.resourceProvider, context3);
                        ha2Var2.i0 = nqbVar6;
                        nqbVar6.setText(ue6.L0(z8 ? 2131751937 : ha2Var2.J0 ? 2131751935 : 2131751932));
                        u1Var.addView(ha2Var2.g0, vxe.o(-1, -2));
                        u1Var.addView(ha2Var2.i0, vxe.o(-1, -2));
                    }
                } else {
                    ha2Var2 = ha2Var;
                    context3 = context2;
                }
                chat2 = ha2Var2.x0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    ha2Var2.d0 = frameLayout2;
                    u1Var.addView(frameLayout2, vxe.o(-1, -2));
                    vrb vrbVar = new vrb(context3);
                    ha2Var2.e0 = vrbVar;
                    cub.X(vrbVar.getTextView(), etb.p7, null);
                    cub.Q(ha2Var2.e0, etb.L0(false), null, cub.M(etb.i6));
                    if (ha2Var2.D0 == null) {
                        ha2Var2.e0.b(ue6.L0(2131751523), false);
                    } else {
                        boolean z9 = ha2Var2.J0;
                        vrb vrbVar2 = ha2Var2.e0;
                        if (z9) {
                            vrbVar2.b(ue6.L0(2131752388), false);
                        } else {
                            vrbVar2.b(ue6.L0(2131751529), false);
                        }
                    }
                    ha2Var2.d0.addView(ha2Var2.e0, vxe.c(-2.0f, -1));
                    ha2Var2.e0.setOnClickListener(new View.OnClickListener(ha2Var2) { // from class: v92
                        public final /* synthetic */ ha2 b;

                        {
                            this.b = ha2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b;
                            byte b52 = 4;
                            iq5 iq5Var = null;
                            ha2 ha2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ha2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    eh2 eh2Var = new eh2(bundle);
                                    eh2Var.B0(ha2Var4.y0);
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
                                                        iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    eh2Var2.B0(ha2Var4.y0);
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
                                    ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                                    break;
                                case 12:
                                    ha2Var4.n0();
                                    break;
                                case 13:
                                    ha2Var4.i0();
                                    break;
                                case 14:
                                    ha2 ha2Var5 = this.b;
                                    ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(ha2Var4)) {
                                        ag6 ag6Var = new ag6(4);
                                        ag6Var.m0 = -ha2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                        ha2Var4.presentFragment(ag6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ha2Var4.w0;
                                    xpb xpbVar72 = ha2Var4.I;
                                    boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                            wa2Var.d0(false);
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
                                    zn8 zn8Var = new zn8(ha2Var4.w0);
                                    zn8Var.s = new ba2(ha2Var4, b52);
                                    ha2Var4.presentFragment(zn8Var);
                                    break;
                                case 19:
                                    ha2Var4.f0();
                                    break;
                                case 20:
                                    df5 df5Var = new df5(-ha2Var4.x0.id);
                                    df5Var.c = ha2Var4.M0;
                                    df5Var.m0 = ha2Var4;
                                    ha2Var4.presentFragment(df5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ha2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                                    eh2 eh2Var3 = new eh2(bundle4);
                                    eh2Var3.B0(ha2Var4.y0);
                                    ha2Var4.presentFragment(eh2Var3);
                                    break;
                                case 22:
                                    in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                                    in6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ha2Var4.presentFragment(in6Var);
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
                                    Bundle j62 = rw6.j(9, "chatMode");
                                    j62.putLong("chat_id", ha2Var4.w0);
                                    j62.putLong("welcome_messages_chat_id", ha2Var4.w0);
                                    ha2Var4.presentFragment(new ov1(j62));
                                    break;
                            }
                        }
                    });
                    u1Var.addView(new pha(context3), vxe.o(-1, -2));
                }
                UndoView undoView = new UndoView(context3);
                ha2Var2.c = undoView;
                uy0Var.addView(undoView, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                tv3 tv3Var6 = ha2Var2.w;
                TLRPC.User user4 = ha2Var2.D0;
                tv3Var6.setText(yw3.l(user4 == null ? pw2.p(user4) : ha2Var2.x0.title, ha2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                tv3 tv3Var7 = ha2Var2.w;
                tv3Var7.setSelection(tv3Var7.p());
                chatFull = ha2Var2.y0;
                if (chatFull == null) {
                    ha2Var2.F.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = ha2Var2.E0;
                    if (userFull4 != null) {
                        ha2Var2.F.setText(userFull4.about);
                    }
                }
                ha2Var2.p0();
                ha2Var2.u0(true, false);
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
            u1Var.addView(frameLayout22, vxe.o(-1, -2));
            vrb vrbVar3 = new vrb(context3);
            ha2Var2.e0 = vrbVar3;
            cub.X(vrbVar3.getTextView(), etb.p7, null);
            cub.Q(ha2Var2.e0, etb.L0(false), null, cub.M(etb.i6));
            if (ha2Var2.D0 == null) {
            }
            ha2Var2.d0.addView(ha2Var2.e0, vxe.c(-2.0f, -1));
            ha2Var2.e0.setOnClickListener(new View.OnClickListener(ha2Var2) { // from class: v92
                public final /* synthetic */ ha2 b;

                {
                    this.b = ha2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    byte b52 = 4;
                    iq5 iq5Var = null;
                    ha2 ha2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ha2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            eh2 eh2Var = new eh2(bundle);
                            eh2Var.B0(ha2Var4.y0);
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
                                                iq5Var = iq5.j(ha2Var4.y0.chat_photo.video_sizes.get(0), ha2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, ea2Var, null, 0L, 0L, 0L, true, null, null);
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
                            eh2Var2.B0(ha2Var4.y0);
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
                            ha2Var4.presentFragment(w6b.e0(ha2Var4.x0, false));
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
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-intro");
                            break;
                        case 10:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0) + "-commands");
                            break;
                        case 11:
                            y01.u(view.getContext(), "https://t.me/BotFather?start=" + ha2.e0(ha2Var4.D0));
                            break;
                        case 12:
                            ha2Var4.n0();
                            break;
                        case 13:
                            ha2Var4.i0();
                            break;
                        case 14:
                            ha2 ha2Var5 = this.b;
                            ij.r(ha2Var5, false, ha2Var5.x0, null, false, true, true, false, new ba2(ha2Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(ha2Var4)) {
                                ag6 ag6Var = new ag6(4);
                                ag6Var.m0 = -ha2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ha2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ag6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ag6Var.M0 = new ba2(ha2Var4, (byte) 6);
                                ha2Var4.presentFragment(ag6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ha2Var4.w0;
                            xpb xpbVar72 = ha2Var4.I;
                            boolean z62 = xpbVar72 != null && xpbVar72.getVisibility() == 0;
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
                                    wa2Var.d0(false);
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
                            zn8 zn8Var = new zn8(ha2Var4.w0);
                            zn8Var.s = new ba2(ha2Var4, b52);
                            ha2Var4.presentFragment(zn8Var);
                            break;
                        case 19:
                            ha2Var4.f0();
                            break;
                        case 20:
                            df5 df5Var = new df5(-ha2Var4.x0.id);
                            df5Var.c = ha2Var4.M0;
                            df5Var.m0 = ha2Var4;
                            ha2Var4.presentFragment(df5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ha2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ha2Var4.J0 || ha2Var4.x0.gigagroup) || ae2.Y(ha2Var4.x0)) ? 3 : 0);
                            eh2 eh2Var3 = new eh2(bundle4);
                            eh2Var3.B0(ha2Var4.y0);
                            ha2Var4.presentFragment(eh2Var3);
                            break;
                        case 22:
                            in6 in6Var = new in6(ha2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ha2Var4.y0;
                            in6Var.m0(chatFull8, chatFull8.exported_invite);
                            ha2Var4.presentFragment(in6Var);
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
                            Bundle j62 = rw6.j(9, "chatMode");
                            j62.putLong("chat_id", ha2Var4.w0);
                            j62.putLong("welcome_messages_chat_id", ha2Var4.w0);
                            ha2Var4.presentFragment(new ov1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new pha(context3), vxe.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context3);
        ha2Var2.c = undoView2;
        uy0Var.addView(undoView2, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        tv3 tv3Var62 = ha2Var2.w;
        TLRPC.User user42 = ha2Var2.D0;
        tv3Var62.setText(yw3.l(user42 == null ? pw2.p(user42) : ha2Var2.x0.title, ha2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        tv3 tv3Var72 = ha2Var2.w;
        tv3Var72.setSelection(tv3Var72.p());
        chatFull = ha2Var2.y0;
        if (chatFull == null) {
        }
        ha2Var2.p0();
        ha2Var2.u0(true, false);
        return ha2Var2.fragmentView;
    }

    @Override // xq5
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
            z77 z77Var = (z77) m00.g(1, arrayList);
            str = !TextUtils.isEmpty(z77Var.z) ? z77Var.z.toString() : !TextUtils.isEmpty(z77Var.v) ? z77Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ue6.M0(2131742437, null);
        }
        this.f0.u(ue6.M0(2131742443, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().l4.x1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // kr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        xpb xpbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = or7.T;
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
                        xpbVar = this.R;
                        if (xpbVar != null) {
                            xpbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    xpbVar = this.R;
                    if (xpbVar != null) {
                    }
                }
                if (ae2.T(this.x0) && !this.y0.hidden_prehistory) {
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
        if (i == or7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                xpb xpbVar2 = this.R;
                if (xpbVar2 != null) {
                    xpbVar2.setChecked(this.F0);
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
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == or7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            wn5 wn5Var = this.parentLayout;
            if (wn5Var == null || wn5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == or7.a5) {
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
        if (i != or7.D3) {
            if (i == or7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == or7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == or7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    wn5 wn5Var2 = this.parentLayout;
                    if (wn5Var2 == null || wn5Var2.getLastFragment() != this) {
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
                this.n0.w(m4b.b1(false, TextUtils.concat("XTR", m4b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                xpb xpbVar3 = this.l0;
                if (xpbVar3 != null) {
                    xpbVar3.setNeedDivider(g.a(j) || g.b(j));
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
                xpb xpbVar4 = this.l0;
                if (xpbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    xpbVar4.setNeedDivider(z2);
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
        ki1 ki1Var = new ki1(-this.x0.id);
        ki1Var.m0 = this;
        presentFragment(ki1Var);
        fg7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", fg7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(hd hdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, kh1 kh1Var) {
        hdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        o76 o76Var = new o76(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        o76Var.m1(kh1Var);
        o76Var.l1(tL_premium_boostsStatus, true);
        o76Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            o76Var.H2 = new sy1(this, M0, (byte) 24);
        }
        showDialog(o76Var);
    }

    @Override // xq5
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override // xq5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final i3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fa2 fa2Var = this.c0;
        int i = etb.i6;
        arrayList.add(new eub(fa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.c0, 4, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.u6));
        arrayList.add(new eub(this.c0, 0, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.v6));
        arrayList.add(new eub(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        xpb xpbVar = this.V;
        if (xpbVar != null) {
            arrayList.add(new eub(xpbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        arrayList.add(new eub(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = etb.d6;
        arrayList.add(new eub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.e0, 4, new Class[]{vrb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        xpb xpbVar2 = this.L;
        if (xpbVar2 != null) {
            arrayList.add(new eub(xpbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        xpb xpbVar3 = this.b0;
        if (xpbVar3 != null) {
            arrayList.add(new eub(xpbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            p31.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? gl.T2(ue6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0])) : gl.T2(ue6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        p44 p44Var = new p44(null);
        p44Var.a = j;
        p44Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        bp0 bp0Var = new bp0(this, view, (byte) 1);
        p44Var.c = z;
        p44Var.d = z2;
        p44Var.e = z3;
        p44Var.h = bp0Var;
        presentFragment(p44Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = nf4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        yk3 yk3Var = new yk3(j);
        yk3Var.setCurrentAccount(i);
        yk3Var.E2 = new ef(yk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(yk3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        fg7.s1(this.currentAccount).Z2(j, j2, true, false, new o92(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        or7 f = or7.f(this.currentAccount);
        int i = fg7.s5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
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
        s0(false, true);
        wb0 wb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        wb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new aa2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.v0 != null, new ca2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void o0() {
        tv3 tv3Var;
        String str;
        String str2;
        if (this.O0 || (tv3Var = this.w) == null) {
            return;
        }
        if (tv3Var.a.length() == 0) {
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
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new k95(messagesController, chatFull3, obj, b), 64);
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
                        wn5 parentLayout = getParentLayout();
                        HashSet hashSet = y4c.s1;
                        ((ActionBarLayout) parentLayout).b(i, y4c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        tv3 tv3Var = this.w;
        if (tv3Var == null || !tv3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        tv3Var.m(true);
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
            yq5 yq5Var = this.s;
            yq5Var.a = this;
            yq5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, or7.y1);
            getNotificationCenter().b(this, or7.b1);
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
                getNotificationCenter().b(this, or7.T);
                getNotificationCenter().b(this, or7.u5);
                getNotificationCenter().b(this, or7.a5);
                getNotificationCenter().b(this, or7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, or7.T);
            getNotificationCenter().b(this, or7.u5);
            getNotificationCenter().b(this, or7.a5);
            getNotificationCenter().b(this, or7.N3);
        } else {
            bc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, or7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, or7.D3);
            }
        }
        yq5 yq5Var2 = this.s;
        yq5Var2.a = this;
        yq5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, or7.y1);
        getNotificationCenter().b(this, or7.b1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yq5 yq5Var = this.s;
        if (yq5Var != null) {
            yq5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, or7.T);
            getNotificationCenter().n(this, or7.u5);
            getNotificationCenter().n(this, or7.a5);
            getNotificationCenter().n(this, or7.N3);
        } else {
            getNotificationCenter().n(this, or7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, or7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, or7.y1);
        getNotificationCenter().n(this, or7.b1);
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.q();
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
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.u();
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
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        gl.W2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                cub.l(editTextBoldCursor, 30, etb.G6, null);
            }
            wb0 wb0Var = this.e;
            if (wb0Var != null) {
                wb0Var.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        iq5 m;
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
                m = iq5.m(this.currentAccount, 1, X1);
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
                m = iq5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, ue6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, ue6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new t69(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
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

    public final void q0(TLRPC.ChatFull chatFull) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(dgc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = vl.l(dgc.t0, vl.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? vl.m(dgc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, vl.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = nv6.d0(dgc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            vl l = vl.l(dgc.t0, vl.f(), tL_availableReaction2.activate_animation);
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
            xpb xpbVar = this.o0;
            if (xpbVar != null) {
                xpbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? ue6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            xpb xpbVar2 = this.u0;
            if (xpbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                xpbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            nqb nqbVar = this.t0;
            if (nqbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                nqbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yq5 yq5Var = this.s;
        if (yq5Var != null) {
            yq5Var.f = bundle.getString("path");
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
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yq5 yq5Var = this.s;
        if (yq5Var != null && (str = yq5Var.f) != null) {
            bundle.putString("path", str);
        }
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            String obj = tv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        xpb xpbVar;
        xpb xpbVar2;
        l88 l88Var;
        int v0;
        ArrayList<Integer> arrayList;
        u78 u78Var = this.M;
        if (u78Var != null) {
            TLRPC.Chat chat = this.x0;
            xpb xpbVar3 = this.O;
            boolean z = (xpbVar3 != null && xpbVar3.getVisibility() == 0) || ((xpbVar = this.R) != null && xpbVar.getVisibility() == 0) || ((ae2.n0(this.x0) && ae2.N(this.x0)) || ((xpbVar2 = this.N) != null && xpbVar2.getVisibility() == 0));
            Paint paint = u78Var.n;
            int i = u78Var.a;
            atb atbVar = u78Var.d;
            if (chat != null) {
                u78Var.w = z;
                u78Var.r = new upb(yw3.m(chat.title, etb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
                l88 l88Var2 = u78Var.x;
                if (l88Var2 != null) {
                    l88Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = l88.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    l88Var = new l88(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    u78Var.x = l88Var;
                } else {
                    if (ae2.I(chat) >= 0) {
                        l88 c = l88.c(i, ae2.I(chat));
                        c.a = gl.M(11.0f);
                        c.d();
                        l88Var = c;
                    } else {
                        l88Var = null;
                    }
                    u78Var.x = l88Var;
                }
                if (l88Var != null) {
                    l88Var.e(u78Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = atbVar != null ? atbVar.b() : etb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    u78Var.r.m(i4);
                    paint.setColor(etb.p1(0.1f, i4));
                    l88 l88Var3 = new l88(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    l88Var3.a = gl.M(11.0f);
                    l88Var3.d();
                    u78Var.y = l88Var3;
                    l88Var3.e(u78Var);
                    return;
                }
                int F = ae2.F(chat);
                if (F < 7) {
                    int i5 = etb.r8[F];
                    u78Var.s = i5;
                    v0 = etb.v0(i5, atbVar);
                } else {
                    wf7 wf7Var = fg7.s1(dgc.t0).F3;
                    vf7 d = wf7Var != null ? wf7Var.d(F) : null;
                    if (d != null) {
                        u78Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = etb.r8[0];
                        u78Var.s = i6;
                        v0 = etb.v0(i6, atbVar);
                    }
                }
                u78Var.r.m(v0);
                paint.setColor(etb.p1(0.1f, v0));
                l88 a = l88.a(i, F);
                a.a = gl.M(11.0f);
                a.d();
                u78Var.y = a;
                a.e(u78Var);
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
        xpb xpbVar;
        xpb xpbVar2;
        xpb xpbVar3;
        xpb xpbVar4;
        String str3;
        int i7;
        xpb xpbVar5;
        xpb xpbVar6;
        xpb xpbVar7;
        xpb xpbVar8;
        xpb xpbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ae2.t0(this.x0);
        nqb nqbVar = this.Q;
        if (nqbVar != null) {
            nqbVar.setVisibility((this.J != null || ((xpbVar7 = this.K) != null && xpbVar7.getVisibility() == 0) || (((xpbVar8 = this.O) != null && xpbVar8.getVisibility() == 0) || ((xpbVar9 = this.I) != null && xpbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        xpb xpbVar10 = this.Z;
        if (xpbVar10 != null) {
            xpbVar10.setVisibility(ae2.T(this.x0) ? 0 : 8);
        }
        xpb xpbVar11 = this.K;
        if (xpbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                xpbVar11.setVisibility(8);
            } else {
                xpbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ue6.M0(2131751346, "Discussion"), ue6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ae2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        xpb xpbVar12 = this.K;
                        if (isEmpty) {
                            xpbVar12.u(ue6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            xpbVar12.u(ue6.M0(2131751346, "Discussion"), m00.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = ae2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        xpb xpbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = ue6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            xpb xpbVar14 = this.R;
                            xpbVar13.u(M04, str4, false, R.drawable.msg_channel, xpbVar14 != null && xpbVar14.getVisibility() == 0);
                        } else {
                            String M05 = ue6.M0(2131748626, "LinkedChannel");
                            String i8 = m00.i("@", K2);
                            xpb xpbVar15 = this.R;
                            xpbVar13.u(M05, i8, false, R.drawable.msg_channel, xpbVar15 != null && xpbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        xpb xpbVar16 = this.I;
        if (xpbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                xpbVar16.setVisibility(8);
            } else {
                xpbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                xpb xpbVar17 = this.I;
                if (z4) {
                    xpbVar17.q(ue6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    xpbVar17.q(ue6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743562;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743563;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743566;
                    }
                    M0 = ue6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743561;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743564;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743565;
                    }
                    M0 = ue6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                xpb xpbVar18 = this.J;
                if (z6) {
                    String M06 = ue6.M0(2131752234, "ChannelType");
                    xpb xpbVar19 = this.O;
                    xpbVar18.u(M06, str5, false, R.drawable.msg_channel, (xpbVar19 != null && xpbVar19.getVisibility() == 0) || ((xpbVar3 = this.K) != null && xpbVar3.getVisibility() == 0) || ((xpbVar4 = this.R) != null && xpbVar4.getVisibility() == 0));
                } else {
                    String M07 = ue6.M0(2131749138, "GroupType");
                    xpb xpbVar20 = this.O;
                    xpbVar18.u(M07, str5, false, R.drawable.msg_groups, (xpbVar20 != null && xpbVar20.getVisibility() == 0) || ((xpbVar = this.K) != null && xpbVar.getVisibility() == 0) || ((xpbVar2 = this.R) != null && xpbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? ue6.M0(2131743571, "TypeLocationGroupEdit") : String.format(m00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), ae2.K(this.x0, false));
                xpb xpbVar21 = this.J;
                String M09 = ue6.M0(2131743572, "TypeLocationGroup");
                xpb xpbVar22 = this.O;
                xpbVar21.u(M09, M08, false, R.drawable.msg_channel, (xpbVar22 != null && xpbVar22.getVisibility() == 0) || ((xpbVar5 = this.K) != null && xpbVar5.getVisibility() == 0) || ((xpbVar6 = this.R) != null && xpbVar6.getVisibility() == 0));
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
            this.O.u(ue6.M0(2131752186, "ChatHistoryShort"), ue6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                xpb xpbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(xpbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 9));
                    this.T0.addListener(new pw(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(q53.h);
                    this.T0.start();
                } else {
                    xpbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                xpb xpbVar24 = this.V;
                if (xpbVar24 != null) {
                    if (xpbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, vxe.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || ae2.Y(this.x0)) {
                    boolean T = ae2.T(this.x0);
                    xpb xpbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = ue6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        xpbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = ue6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        xpbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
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
                            i2 = eh2.o0(tL_chatBannedRights) + i14;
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
                        xpb xpbVar26 = this.Y;
                        String M012 = ue6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        xpbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        xpb xpbVar27 = this.Y;
                        CharSequence M013 = ue6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        xpb xpbVar28 = this.Z;
                        xpbVar27.u(M013, format, false, R.drawable.msg_user_remove, (xpbVar28 == null || xpbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    xpb xpbVar29 = this.V;
                    if (xpbVar29 != null) {
                        CharSequence M014 = ue6.M0(2131748378, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        xpb xpbVar30 = this.Z;
                        xpbVar29.u(M014, format2, false, R.drawable.msg_requests, (xpbVar30 == null || xpbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    xpb xpbVar31 = this.U;
                    String M015 = ue6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    xpbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    xpb xpbVar32 = this.Y;
                    CharSequence M016 = ue6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    xpb xpbVar33 = this.Z;
                    xpbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (xpbVar33 == null || xpbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                xpb xpbVar34 = this.X;
                String M017 = ue6.M0(2131752484, "ChannelAdministrators");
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
                xpbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || ae2.Y(this.x0)) {
                    xpb xpbVar35 = this.U;
                    String M018 = ue6.M0(2131752341, "ChannelMembers");
                    xpb xpbVar36 = this.Z;
                    xpbVar35.o(R.drawable.msg_groups, M018, xpbVar36 != null && xpbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    xpb xpbVar37 = this.Y;
                    if (z10) {
                        String M019 = ue6.M0(2131752419, null);
                        xpb xpbVar38 = this.Z;
                        xpbVar37.o(R.drawable.msg_chats_remove, M019, xpbVar38 != null && xpbVar38.getVisibility() == 0);
                    } else {
                        xpbVar37.o(R.drawable.msg_permissions, ue6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, ue6.M0(2131752247, "ChannelSubscribers"), true);
                    xpb xpbVar39 = this.Y;
                    String M020 = ue6.M0(2131752419, null);
                    xpb xpbVar40 = this.Z;
                    xpbVar39.o(R.drawable.msg_chats_remove, M020, xpbVar40 != null && xpbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, ue6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(ae2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !ae2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                xpb xpbVar41 = this.W;
                if (i17 > 0) {
                    xpbVar41.u(ue6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    xpbVar41.u(ue6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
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
                            or7.e().j(ov1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new y4c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof y4c)) {
                    y4c y4cVar = (y4c) fragmentStack.get(i);
                    if (y4cVar.f() != null && y4cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(y4cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof yk3) && (yk3Var = (yk3) fragmentStack.get(i)) != null && (qj3Var = yk3Var.H3) != null && qj3Var.c()) {
                    yk3Var.H3.a();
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
            this.l0.u(ue6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(ue6.M0(2131752977, null), ue6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // xq5
    public final boolean x() {
        return false;
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ae2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = ue6.M0(2131746093, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(ue6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? ue6.M0(2131746093, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? ue6.M0(2131746093, null) : ue6.a0(null, null, 2131746098, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = ue6.M0(2131746100, null);
        }
        str = str2;
        this.P.u(ue6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(ue6.M0(2131746810, null), ue6.M0(2131746800, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(ue6.M0(2131746810, null), m4b.b1(false, ue6.a0(null, null, 2131746784, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // xq5
    public final void U() {
    }
}
