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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ja2 extends e implements tp5, kp7 {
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
    public kfa H;
    public boolean H0;
    public tnb I;
    public boolean I0;
    public tnb J;
    public boolean J0;
    public tnb K;
    public boolean K0;
    public tnb L;
    public TLRPC.ChatReactions L0;
    public s58 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public tnb N;
    public boolean N0;
    public tnb O;
    public boolean O0;
    public tnb P;
    public boolean P0;
    public job Q;
    public final ArrayList Q0;
    public tnb R;
    public final ga2 R0;
    public LinearLayout S;
    public q49 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public tnb U;
    public tnb V;
    public tnb W;
    public tnb X;
    public tnb Y;
    public tnb Z;
    public hoa a;
    public tnb a0;
    public ie b;
    public tnb b0;
    public UndoView c;
    public ha2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public mc0 e;
    public rpb e0;
    public b91 f;
    public tnb f0;
    public tnb g0;
    public AnimatorSet h;
    public fp2 h0;
    public job i0;
    public tnb j0;
    public job k0;
    public tnb l0;
    public tnb m0;
    public RadialProgressView n;
    public tnb n0;
    public tnb o0;
    public tnb p0;
    public tnb q0;
    public final rc0 r;
    public tnb r0;
    public final up5 s;
    public job s0;
    public job t0;
    public tnb u0;
    public TLRPC.FileLocation v0;
    public qv3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public g1a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ja2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ga2(this);
        this.r = new rc0((wqb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new up5(0, false, false);
        } else {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.w0));
            this.s = new up5((N0 == null || !de2.V(N0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pg4 pg4Var = new pg4(10);
        pg4Var.a.setTypeface(hm.n1("fonts/num.otf"));
        pg4Var.f = brb.w0(null, brb.Ck, false);
        pg4Var.n = false;
        spannableStringBuilder.setSpan(pg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // tp5
    public final void H(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // tp5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
    }

    public final boolean c0(boolean z) {
        qv3 qv3Var;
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
            qv3 qv3Var2 = this.w;
            if ((qv3Var2 != null && !this.D0.first_name.equals(qv3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = nd6.M0(2131743349, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131752932, null);
                    alertDialog$Builder.j(nd6.M0(2131754177, null), new da2(this, b2));
                    alertDialog$Builder.g(nd6.M0(2131747275, null), new da2(this, b));
                    showDialog(ieVar);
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
        if ((chatFull != null && de2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((qv3Var = this.w) != null && !this.x0.title.equals(qv3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = nd6.M0(2131743349, "UserRestrictionsApplyChanges");
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M02;
                if (this.J0) {
                    ieVar2.U = nd6.M0(2131752239, "ChannelSettingsChangedAlert");
                } else {
                    ieVar2.U = nd6.M0(2131749123, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(nd6.M0(2131754177, "ApplyTheme"), new da2(this, (byte) 2));
                alertDialog$Builder2.g(nd6.M0(2131747275, "PassportDiscard"), new da2(this, (byte) 3));
                showDialog(ieVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:376:0x044a, code lost:
    
        if (de2.y(0, r37.x0) != false) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x09c7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x09d4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0a0e  */
    /* JADX WARN: Type inference failed for: r22v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r22;
        final ja2 ja2Var;
        int i;
        int i2;
        Context context2;
        CharSequence charSequence;
        int i3;
        wrb wrbVar;
        int i4;
        CharSequence charSequence2;
        boolean z;
        CharSequence b1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final ja2 ja2Var2;
        float f;
        int i5;
        long j;
        long j2;
        boolean z2;
        String format;
        int i6;
        tnb tnbVar;
        tnb tnbVar2;
        int i7;
        tnb tnbVar3;
        tnb tnbVar4;
        tnb tnbVar5;
        tnb tnbVar6;
        TLRPC.ChatFull chatFull;
        int i8;
        int i9;
        Context context3;
        FrameLayout frameLayout;
        final ja2 ja2Var3;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.o();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        iz0 iz0Var = new iz0(this, context, (byte) 2);
        iz0Var.setOnTouchListener(new a12((byte) 3));
        this.fragmentView = iz0Var;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        g1a g1aVar = new g1a(context, this.x, this.resourceProvider, false);
        this.y = g1aVar;
        g1aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        iz0Var.addView(this.y, dve.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(nd6.L0(2131752355));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i10 = brb.d6;
        asb.h(i10, null, linearLayout2);
        u1Var.addView(this.d, dve.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, dve.o(-1, -2));
        mc0 mc0Var = new mc0((byte) 3, context, this);
        this.e = mc0Var;
        mc0Var.setRoundRadius(this.F0 ? hm.L(16.0f) : hm.L(32.0f));
        byte b2 = 4;
        if (this.D0 != null || de2.d(this.x0)) {
            mc0 mc0Var2 = this.e;
            boolean z3 = nd6.a0;
            frameLayout2.addView(mc0Var2, dve.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            b91 b91Var = new b91(this, context, paint, b2);
            this.f = b91Var;
            boolean z4 = nd6.a0;
            frameLayout2.addView(b91Var, dve.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(hm.L(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = nd6.a0;
            frameLayout2.addView(radialProgressView2, dve.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    byte b4 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j3 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j3 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j3));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ja2Var4.w0;
                            tnb tnbVar7 = ja2Var4.I;
                            boolean z6 = tnbVar7 != null && tnbVar7.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j4;
                            ya2Var.o0 = z6;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b4);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
        } else {
            mc0 mc0Var3 = this.e;
            boolean z6 = nd6.a0;
            frameLayout2.addView(mc0Var3, dve.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        qv3 qv3Var2 = new qv3(context, iz0Var, this);
        this.w = qv3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            qv3Var2.setHint(nd6.L0(2131752973));
        } else if (this.J0) {
            qv3Var2.setHint(nd6.M0(2131751057, "EnterChannelName"));
            r22 = false;
        } else {
            qv3Var2.setHint(nd6.M0(2131749144, "GroupName"));
            r22 = false;
        }
        qv3 qv3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        qv3Var3.setEnabled((chat != null || de2.d(chat)) ? true : r22);
        qv3 qv3Var4 = this.w;
        qv3Var4.setFocusable(qv3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 11));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        qv3 qv3Var5 = this.w;
        boolean z7 = nd6.a0;
        frameLayout2.addView(qv3Var5, dve.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, dve.o(-1, -2));
        final byte b3 = 12;
        if (this.D0 != null || de2.d(this.x0)) {
            ha2 ha2Var = new ha2(context);
            this.c0 = ha2Var;
            asb.Q(ha2Var, brb.L0(r22), null, asb.M(brb.i6));
            this.c0.g(brb.v6, brb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    byte b4 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ja2Var4.w0;
                            tnb tnbVar7 = ja2Var4.I;
                            boolean z62 = tnbVar7 != null && tnbVar7.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j4;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b4);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, dve.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        asb.E(this.F, brb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i11 = brb.G6;
        asb.X(editTextBoldCursor2, i11, null);
        int i12 = r22;
        this.F.setPadding(i12, i12, i12, hm.L(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(nd6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || de2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(op7.d4)});
        this.F.setHint(nd6.M0(2131751393, "DescriptionOptionalPlaceholder"));
        asb.u(this.F, i11);
        this.F.setCursorSize(hm.L(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, dve.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, dve.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 8));
        this.F.addTextChangedListener(new fj1((byte) 1));
        kfa kfaVar = new kfa(context);
        this.H = kfaVar;
        u1Var.addView(kfaVar, dve.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, dve.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                tnb tnbVar7 = new tnb(context);
                this.I = tnbVar7;
                asb.Q(tnbVar7, brb.L0(true), asb.M(i10), asb.M(brb.i6));
                this.G.addView(this.I, dve.o(-1, -2));
                final byte b4 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        byte b42 = 4;
                        ep5 ep5Var = null;
                        ja2 ja2Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ja2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hh2 hh2Var = new hh2(bundle);
                                hh2Var.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var);
                                break;
                            case 1:
                                ga2 ga2Var = ja2Var4.R0;
                                long j32 = ja2Var4.C0;
                                if (!ja2Var4.s.g()) {
                                    TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                    if (Y1 == null) {
                                        TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ja2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ja2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ja2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hh2 hh2Var2 = new hh2(bundle2);
                                hh2Var2.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var2);
                                break;
                            case 3:
                                ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                break;
                            case 4:
                                ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                break;
                            case 5:
                                ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                break;
                            case 6:
                                ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ja2Var4.C0);
                                ja2Var4.presentFragment(new vf1(bundle3));
                                break;
                            case 8:
                                ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                break;
                            case 9:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                break;
                            case 10:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                break;
                            case 11:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                break;
                            case 12:
                                ja2Var4.n0();
                                break;
                            case 13:
                                ja2Var4.i0();
                                break;
                            case 14:
                                ja2 ja2Var5 = this.b;
                                jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                break;
                            case 15:
                                if (hm.H1(ja2Var4)) {
                                    te6 te6Var = new te6(4);
                                    te6Var.m0 = -ja2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                    ja2Var4.presentFragment(te6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ja2Var4.w0;
                                tnb tnbVar72 = ja2Var4.I;
                                boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                ya2 ya2Var = new ya2(null);
                                ya2Var.N = new ArrayList();
                                ya2Var.O = new ArrayList();
                                ya2Var.Q = new ArrayList();
                                ya2Var.d0 = true;
                                ya2Var.g0 = new ArrayList();
                                ya2Var.p0 = new HashMap();
                                ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                ya2Var.t0 = false;
                                ya2Var.a0 = j4;
                                ya2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                ya2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ya2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ya2Var.d0(false);
                                    }
                                }
                                ja2Var4.presentFragment(ya2Var);
                                break;
                            case 17:
                                long j5 = ja2Var4.w0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.w = new ArrayList();
                                rb2Var.P = false;
                                rb2Var.Q = false;
                                rb2Var.F = j5;
                                TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                rb2Var.f = N02;
                                rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                rb2Var.h = ja2Var4.y0;
                                ja2Var4.presentFragment(rb2Var);
                                break;
                            case 18:
                                ul8 ul8Var = new ul8(ja2Var4.w0);
                                ul8Var.s = new da2(ja2Var4, b42);
                                ja2Var4.presentFragment(ul8Var);
                                break;
                            case 19:
                                ja2Var4.f0();
                                break;
                            case 20:
                                xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                xd5Var.c = ja2Var4.M0;
                                xd5Var.m0 = ja2Var4;
                                ja2Var4.presentFragment(xd5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ja2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                hh2 hh2Var3 = new hh2(bundle4);
                                hh2Var3.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var3);
                                break;
                            case 22:
                                cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                ja2Var4.presentFragment(cm6Var);
                                break;
                            case 23:
                                if (!de2.V(ja2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ja2Var4.w0);
                                    ke2 ke2Var = new ke2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                    ke2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ke2Var.a == null) {
                                            ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                        }
                                        ke2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ke2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ke2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ke2Var.w = (byte) 1;
                                        }
                                    }
                                    ja2Var4.presentFragment(ke2Var);
                                    break;
                                } else {
                                    ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ow6.j(9, "chatMode");
                                j6.putLong("chat_id", ja2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                ja2Var4.presentFragment(new zv1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                tnb tnbVar8 = new tnb(context);
                this.J = tnbVar8;
                asb.Q(tnbVar8, brb.L0(true), asb.M(i10), asb.M(brb.i6));
                this.G.addView(this.J, dve.o(-1, -2));
                final byte b5 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        byte b42 = 4;
                        ep5 ep5Var = null;
                        ja2 ja2Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ja2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hh2 hh2Var = new hh2(bundle);
                                hh2Var.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var);
                                break;
                            case 1:
                                ga2 ga2Var = ja2Var4.R0;
                                long j32 = ja2Var4.C0;
                                if (!ja2Var4.s.g()) {
                                    TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                    if (Y1 == null) {
                                        TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ja2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ja2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ja2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hh2 hh2Var2 = new hh2(bundle2);
                                hh2Var2.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var2);
                                break;
                            case 3:
                                ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                break;
                            case 4:
                                ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                break;
                            case 5:
                                ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                break;
                            case 6:
                                ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ja2Var4.C0);
                                ja2Var4.presentFragment(new vf1(bundle3));
                                break;
                            case 8:
                                ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                break;
                            case 9:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                break;
                            case 10:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                break;
                            case 11:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                break;
                            case 12:
                                ja2Var4.n0();
                                break;
                            case 13:
                                ja2Var4.i0();
                                break;
                            case 14:
                                ja2 ja2Var5 = this.b;
                                jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                break;
                            case 15:
                                if (hm.H1(ja2Var4)) {
                                    te6 te6Var = new te6(4);
                                    te6Var.m0 = -ja2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                    ja2Var4.presentFragment(te6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ja2Var4.w0;
                                tnb tnbVar72 = ja2Var4.I;
                                boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                ya2 ya2Var = new ya2(null);
                                ya2Var.N = new ArrayList();
                                ya2Var.O = new ArrayList();
                                ya2Var.Q = new ArrayList();
                                ya2Var.d0 = true;
                                ya2Var.g0 = new ArrayList();
                                ya2Var.p0 = new HashMap();
                                ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                ya2Var.t0 = false;
                                ya2Var.a0 = j4;
                                ya2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                ya2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ya2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ya2Var.d0(false);
                                    }
                                }
                                ja2Var4.presentFragment(ya2Var);
                                break;
                            case 17:
                                long j5 = ja2Var4.w0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.w = new ArrayList();
                                rb2Var.P = false;
                                rb2Var.Q = false;
                                rb2Var.F = j5;
                                TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                rb2Var.f = N02;
                                rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                rb2Var.h = ja2Var4.y0;
                                ja2Var4.presentFragment(rb2Var);
                                break;
                            case 18:
                                ul8 ul8Var = new ul8(ja2Var4.w0);
                                ul8Var.s = new da2(ja2Var4, b42);
                                ja2Var4.presentFragment(ul8Var);
                                break;
                            case 19:
                                ja2Var4.f0();
                                break;
                            case 20:
                                xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                xd5Var.c = ja2Var4.M0;
                                xd5Var.m0 = ja2Var4;
                                ja2Var4.presentFragment(xd5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ja2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                hh2 hh2Var3 = new hh2(bundle4);
                                hh2Var3.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var3);
                                break;
                            case 22:
                                cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                ja2Var4.presentFragment(cm6Var);
                                break;
                            case 23:
                                if (!de2.V(ja2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ja2Var4.w0);
                                    ke2 ke2Var = new ke2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                    ke2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ke2Var.a == null) {
                                            ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                        }
                                        ke2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ke2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ke2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ke2Var.w = (byte) 1;
                                        }
                                    }
                                    ja2Var4.presentFragment(ke2Var);
                                    break;
                                } else {
                                    ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ow6.j(9, "chatMode");
                                j6.putLong("chat_id", ja2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                ja2Var4.presentFragment(new zv1(j6));
                                break;
                        }
                    }
                });
            }
            if (de2.T(this.x0)) {
                if (this.J0 && de2.y(1, this.x0)) {
                    charSequence = "";
                } else if (!this.J0) {
                    charSequence = "";
                }
                tnb tnbVar9 = new tnb(context);
                this.K = tnbVar9;
                asb.Q(tnbVar9, brb.L0(true), asb.M(i10), asb.M(brb.i6));
                this.G.addView(this.K, dve.o(-1, -2));
                final byte b6 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        byte b42 = 4;
                        ep5 ep5Var = null;
                        ja2 ja2Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ja2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hh2 hh2Var = new hh2(bundle);
                                hh2Var.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var);
                                break;
                            case 1:
                                ga2 ga2Var = ja2Var4.R0;
                                long j32 = ja2Var4.C0;
                                if (!ja2Var4.s.g()) {
                                    TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                    if (Y1 == null) {
                                        TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = N0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ja2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, ja2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ja2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hh2 hh2Var2 = new hh2(bundle2);
                                hh2Var2.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var2);
                                break;
                            case 3:
                                ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                break;
                            case 4:
                                ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                break;
                            case 5:
                                ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                break;
                            case 6:
                                ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ja2Var4.C0);
                                ja2Var4.presentFragment(new vf1(bundle3));
                                break;
                            case 8:
                                ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                break;
                            case 9:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                break;
                            case 10:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                break;
                            case 11:
                                m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                break;
                            case 12:
                                ja2Var4.n0();
                                break;
                            case 13:
                                ja2Var4.i0();
                                break;
                            case 14:
                                ja2 ja2Var5 = this.b;
                                jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                break;
                            case 15:
                                if (hm.H1(ja2Var4)) {
                                    te6 te6Var = new te6(4);
                                    te6Var.m0 = -ja2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                    ja2Var4.presentFragment(te6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ja2Var4.w0;
                                tnb tnbVar72 = ja2Var4.I;
                                boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                ya2 ya2Var = new ya2(null);
                                ya2Var.N = new ArrayList();
                                ya2Var.O = new ArrayList();
                                ya2Var.Q = new ArrayList();
                                ya2Var.d0 = true;
                                ya2Var.g0 = new ArrayList();
                                ya2Var.p0 = new HashMap();
                                ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                ya2Var.t0 = false;
                                ya2Var.a0 = j4;
                                ya2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                ya2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ya2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ya2Var.d0(false);
                                    }
                                }
                                ja2Var4.presentFragment(ya2Var);
                                break;
                            case 17:
                                long j5 = ja2Var4.w0;
                                rb2 rb2Var = new rb2(null);
                                rb2Var.w = new ArrayList();
                                rb2Var.P = false;
                                rb2Var.Q = false;
                                rb2Var.F = j5;
                                TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                rb2Var.f = N02;
                                rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                rb2Var.h = ja2Var4.y0;
                                ja2Var4.presentFragment(rb2Var);
                                break;
                            case 18:
                                ul8 ul8Var = new ul8(ja2Var4.w0);
                                ul8Var.s = new da2(ja2Var4, b42);
                                ja2Var4.presentFragment(ul8Var);
                                break;
                            case 19:
                                ja2Var4.f0();
                                break;
                            case 20:
                                xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                xd5Var.c = ja2Var4.M0;
                                xd5Var.m0 = ja2Var4;
                                ja2Var4.presentFragment(xd5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ja2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                hh2 hh2Var3 = new hh2(bundle4);
                                hh2Var3.B0(ja2Var4.y0);
                                ja2Var4.presentFragment(hh2Var3);
                                break;
                            case 22:
                                cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                ja2Var4.presentFragment(cm6Var);
                                break;
                            case 23:
                                if (!de2.V(ja2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ja2Var4.w0);
                                    ke2 ke2Var = new ke2(bundle5);
                                    TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                    ke2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ke2Var.a == null) {
                                            ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                        }
                                        ke2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ke2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ke2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ke2Var.w = (byte) 1;
                                        }
                                    }
                                    ja2Var4.presentFragment(ke2Var);
                                    break;
                                } else {
                                    ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ow6.j(9, "chatMode");
                                j6.putLong("chat_id", ja2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                ja2Var4.presentFragment(new zv1(j6));
                                break;
                        }
                    }
                });
                if (!de2.V(this.x0) && this.J0 && de2.y(1, this.x0)) {
                    tnb tnbVar10 = new tnb(context);
                    this.L = tnbVar10;
                    asb.Q(tnbVar10, brb.L0(true), asb.M(i10), asb.M(brb.i6));
                    this.L.s(nd6.L0(2131746791), charSequence, R.drawable.msg_markunread, true);
                    i8 = -1;
                    this.G.addView(this.L, dve.o(-1, -2));
                    final byte b7 = 18;
                    this.L.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b7;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j4 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j4;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                } else {
                    i8 = -1;
                }
                if (de2.V(this.x0) || !de2.d(this.x0)) {
                    i = i10;
                    i9 = -2;
                } else {
                    i = i10;
                    i9 = -2;
                    s58 s58Var = new s58(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                    this.M = s58Var;
                    asb.Q(s58Var, brb.L0(true), asb.M(i), asb.M(brb.i6));
                    this.G.addView(this.M, dve.o(i8, -2));
                    final byte b8 = 19;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b8;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j4 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j4;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                }
                if (de2.V(this.x0) || de2.Y(this.x0)) {
                    context3 = context;
                    i2 = i9;
                    frameLayout = frameLayout2;
                    ja2Var3 = this;
                } else {
                    long j4 = -this.x0.id;
                    tnb tnbVar11 = new tnb(23, this.resourceProvider, context, false, true);
                    context3 = context;
                    this.N = tnbVar11;
                    asb.Q(tnbVar11, brb.L0(true), asb.M(i), asb.M(brb.i6));
                    this.N.n(R.drawable.msg_translate, nd6.L0(2131752400), this.x0.autotranslation);
                    final byte b9 = 0;
                    getMessagesController().H0().a(j4, new rfc(this) { // from class: ba2
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = this;
                        }

                        @Override // rfc
                        public final void a(Object obj) {
                            byte b10 = b9;
                            ja2 ja2Var4 = this.b;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                            switch (b10) {
                                case 0:
                                    if (tL_premium_boostsStatus != null) {
                                        ja2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ja2Var4.getMessagesController().m4.c2.f() ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                    break;
                                default:
                                    ja2Var4.M0 = tL_premium_boostsStatus;
                                    break;
                            }
                        }
                    });
                    this.G.addView(this.N, dve.o(-1, -2));
                    i2 = -2;
                    frameLayout = frameLayout2;
                    ja2Var3 = this;
                    this.N.setOnClickListener(new dh(this, new boolean[]{false}, j4, (byte) 2));
                }
                if (!ja2Var3.J0 && de2.w(2, ja2Var3.x0) && (de2.T(ja2Var3.x0) || ja2Var3.x0.creator)) {
                    tnb tnbVar12 = new tnb(context3);
                    ja2Var3.O = tnbVar12;
                    asb.Q(tnbVar12, brb.L0(true), asb.M(i), asb.M(brb.i6));
                    ja2Var3.G.addView(ja2Var3.O, dve.o(-1, i2));
                    ja2Var3.O.setOnClickListener(new tc1((Object) ja2Var3, (Object) context3, (byte) 15));
                }
                if (de2.n0(ja2Var3.x0) || !de2.N(ja2Var3.x0) || de2.Y(ja2Var3.x0)) {
                    ja2Var = ja2Var3;
                } else {
                    final byte b10 = 1;
                    ye7.t1(ja2Var3.currentAccount).H0().a(-ja2Var3.x0.id, new rfc(ja2Var3) { // from class: ba2
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var3;
                        }

                        @Override // rfc
                        public final void a(Object obj) {
                            byte b102 = b10;
                            ja2 ja2Var4 = this.b;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                            switch (b102) {
                                case 0:
                                    if (tL_premium_boostsStatus != null) {
                                        ja2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ja2Var4.getMessagesController().m4.c2.f() ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                    break;
                                default:
                                    ja2Var4.M0 = tL_premium_boostsStatus;
                                    break;
                            }
                        }
                    });
                    Context context4 = context3;
                    ja2Var = this;
                    s58 s58Var2 = new s58(ja2Var3.currentAccount, -ja2Var3.x0.id, getResourceProvider(), context4);
                    ja2Var.M = s58Var2;
                    asb.Q(s58Var2, brb.L0(true), asb.M(i), asb.M(brb.i6));
                    ja2Var.G.addView(ja2Var.M, dve.o(-1, i2));
                    final byte b11 = 20;
                    ja2Var.M.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b11;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                }
                if (ja2Var.J0 && ja2Var.x0.creator) {
                    tnb tnbVar13 = new tnb(23, null, context, false, true);
                    context2 = context;
                    ja2Var.R = tnbVar13;
                    asb.Q(tnbVar13, brb.L0(true), asb.M(i), asb.M(brb.i6));
                    ja2Var.R.n(R.drawable.msg_topics, nd6.L0(2131752215), ja2Var.F0);
                    ja2Var.R.getCheckBox().setIcon(ja2Var.G0 ? 0 : R.drawable.permission_locked);
                    ja2Var.G.addView(ja2Var.R, dve.c(-2.0f, -1));
                    ja2Var.R.setOnClickListener(new tc1((Object) ja2Var, (Object) frameLayout, (byte) 16));
                } else {
                    context2 = context;
                }
                ja2Var.t0();
            }
            charSequence = "";
            if (!de2.V(this.x0)) {
            }
            i8 = -1;
            if (de2.V(this.x0)) {
            }
            i = i10;
            i9 = -2;
            if (de2.V(this.x0)) {
            }
            context3 = context;
            i2 = i9;
            frameLayout = frameLayout2;
            ja2Var3 = this;
            if (!ja2Var3.J0) {
                tnb tnbVar122 = new tnb(context3);
                ja2Var3.O = tnbVar122;
                asb.Q(tnbVar122, brb.L0(true), asb.M(i), asb.M(brb.i6));
                ja2Var3.G.addView(ja2Var3.O, dve.o(-1, i2));
                ja2Var3.O.setOnClickListener(new tc1((Object) ja2Var3, (Object) context3, (byte) 15));
            }
            if (de2.n0(ja2Var3.x0)) {
            }
            ja2Var = ja2Var3;
            if (ja2Var.J0) {
            }
            context2 = context;
            ja2Var.t0();
        } else {
            ja2Var = this;
            i = i10;
            i2 = -2;
            context2 = context;
            charSequence = "";
        }
        ja2Var.simpleActionBar.v();
        if (ja2Var.D0 != null || de2.d(ja2Var.x0) || ja2Var.O != null) {
            ja2Var.a = ja2Var.simpleActionBar.u(nd6.L0(2131745642));
        }
        if (ja2Var.I == null && ja2Var.O == null && ja2Var.J == null && ja2Var.K == null && ja2Var.R == null) {
            i3 = -1;
        } else {
            job jobVar = new job(12, ja2Var.resourceProvider, context2);
            ja2Var.Q = jobVar;
            if (ja2Var.R != null) {
                jobVar.setText(nd6.L0(2131750516));
            } else {
                jobVar.setFixedSize(12);
            }
            i3 = -1;
            u1Var.addView(ja2Var.Q, dve.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ja2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(ja2Var.S, dve.o(i3, i2));
        if (ja2Var.x0 != null) {
            tnb tnbVar14 = new tnb(context2);
            ja2Var.Y = tnbVar14;
            hg0 L0 = brb.L0(false);
            int i13 = brb.i6;
            wrbVar = null;
            asb.Q(tnbVar14, L0, null, asb.M(i13));
            tnb tnbVar15 = ja2Var.Y;
            if (!de2.T(ja2Var.x0)) {
                TLRPC.Chat chat3 = ja2Var.x0;
                if (!chat3.creator && (!de2.N(chat3) || !de2.d(ja2Var.x0))) {
                    i6 = 8;
                    tnbVar15.setVisibility(i6);
                    final byte b12 = 21;
                    ja2Var.Y.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b12;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                    tnb tnbVar16 = new tnb(context2);
                    ja2Var.W = tnbVar16;
                    asb.Q(tnbVar16, brb.L0(false), null, asb.M(i13));
                    final byte b13 = 22;
                    ja2Var.W.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                    tnb tnbVar17 = new tnb(context2);
                    ja2Var.P = tnbVar17;
                    asb.Q(tnbVar17, brb.L0(false), null, asb.M(i13));
                    final byte b14 = 23;
                    ja2Var.P.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                    if (de2.y(28, ja2Var.x0)) {
                        tnb tnbVar18 = new tnb(context2);
                        ja2Var.f0 = tnbVar18;
                        asb.Q(tnbVar18, brb.L0(false), null, asb.M(i13));
                        final byte b15 = 24;
                        ja2Var.f0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                            public final /* synthetic */ ja2 b;

                            {
                                this.b = ja2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b15;
                                byte b42 = 4;
                                ep5 ep5Var = null;
                                ja2 ja2Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ja2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hh2 hh2Var = new hh2(bundle);
                                        hh2Var.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var);
                                        break;
                                    case 1:
                                        ga2 ga2Var = ja2Var4.R0;
                                        long j32 = ja2Var4.C0;
                                        if (!ja2Var4.s.g()) {
                                            TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                            if (Y1 == null) {
                                                TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ja2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hh2 hh2Var2 = new hh2(bundle2);
                                        hh2Var2.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var2);
                                        break;
                                    case 3:
                                        ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                        break;
                                    case 4:
                                        ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                        break;
                                    case 5:
                                        ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                        break;
                                    case 6:
                                        ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ja2Var4.C0);
                                        ja2Var4.presentFragment(new vf1(bundle3));
                                        break;
                                    case 8:
                                        ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                        break;
                                    case 9:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                        break;
                                    case 12:
                                        ja2Var4.n0();
                                        break;
                                    case 13:
                                        ja2Var4.i0();
                                        break;
                                    case 14:
                                        ja2 ja2Var5 = this.b;
                                        jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hm.H1(ja2Var4)) {
                                            te6 te6Var = new te6(4);
                                            te6Var.m0 = -ja2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                            ja2Var4.presentFragment(te6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ja2Var4.w0;
                                        tnb tnbVar72 = ja2Var4.I;
                                        boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                        ya2 ya2Var = new ya2(null);
                                        ya2Var.N = new ArrayList();
                                        ya2Var.O = new ArrayList();
                                        ya2Var.Q = new ArrayList();
                                        ya2Var.d0 = true;
                                        ya2Var.g0 = new ArrayList();
                                        ya2Var.p0 = new HashMap();
                                        ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                        ya2Var.t0 = false;
                                        ya2Var.a0 = j42;
                                        ya2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                        ya2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ya2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ya2Var.d0(false);
                                            }
                                        }
                                        ja2Var4.presentFragment(ya2Var);
                                        break;
                                    case 17:
                                        long j5 = ja2Var4.w0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.w = new ArrayList();
                                        rb2Var.P = false;
                                        rb2Var.Q = false;
                                        rb2Var.F = j5;
                                        TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                        rb2Var.f = N02;
                                        rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                        rb2Var.h = ja2Var4.y0;
                                        ja2Var4.presentFragment(rb2Var);
                                        break;
                                    case 18:
                                        ul8 ul8Var = new ul8(ja2Var4.w0);
                                        ul8Var.s = new da2(ja2Var4, b42);
                                        ja2Var4.presentFragment(ul8Var);
                                        break;
                                    case 19:
                                        ja2Var4.f0();
                                        break;
                                    case 20:
                                        xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                        xd5Var.c = ja2Var4.M0;
                                        xd5Var.m0 = ja2Var4;
                                        ja2Var4.presentFragment(xd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ja2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                        hh2 hh2Var3 = new hh2(bundle4);
                                        hh2Var3.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var3);
                                        break;
                                    case 22:
                                        cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                        cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ja2Var4.presentFragment(cm6Var);
                                        break;
                                    case 23:
                                        if (!de2.V(ja2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ja2Var4.w0);
                                            ke2 ke2Var = new ke2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                            ke2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ke2Var.a == null) {
                                                    ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                                }
                                                ke2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ke2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ke2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ke2Var.w = (byte) 1;
                                                }
                                            }
                                            ja2Var4.presentFragment(ke2Var);
                                            break;
                                        } else {
                                            ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ow6.j(9, "chatMode");
                                        j6.putLong("chat_id", ja2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                        ja2Var4.presentFragment(new zv1(j6));
                                        break;
                                }
                            }
                        });
                        ja2Var.d0();
                    }
                    tnb tnbVar19 = new tnb(context2);
                    ja2Var.X = tnbVar19;
                    final byte b16 = 0;
                    asb.Q(tnbVar19, brb.L0(false), null, asb.M(i13));
                    ja2Var.X.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                    tnb tnbVar20 = new tnb(context2);
                    ja2Var.U = tnbVar20;
                    asb.Q(tnbVar20, brb.L0(false), null, asb.M(i13));
                    final byte b17 = 2;
                    ja2Var.U.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                    if (!de2.V(ja2Var.x0)) {
                        tnb tnbVar21 = new tnb(context2);
                        ja2Var.V = tnbVar21;
                        asb.Q(tnbVar21, brb.L0(false), null, asb.M(i13));
                        final byte b18 = 3;
                        ja2Var.V.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                            public final /* synthetic */ ja2 b;

                            {
                                this.b = ja2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                byte b42 = 4;
                                ep5 ep5Var = null;
                                ja2 ja2Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ja2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hh2 hh2Var = new hh2(bundle);
                                        hh2Var.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var);
                                        break;
                                    case 1:
                                        ga2 ga2Var = ja2Var4.R0;
                                        long j32 = ja2Var4.C0;
                                        if (!ja2Var4.s.g()) {
                                            TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                            if (Y1 == null) {
                                                TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ja2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hh2 hh2Var2 = new hh2(bundle2);
                                        hh2Var2.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var2);
                                        break;
                                    case 3:
                                        ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                        break;
                                    case 4:
                                        ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                        break;
                                    case 5:
                                        ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                        break;
                                    case 6:
                                        ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ja2Var4.C0);
                                        ja2Var4.presentFragment(new vf1(bundle3));
                                        break;
                                    case 8:
                                        ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                        break;
                                    case 9:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                        break;
                                    case 12:
                                        ja2Var4.n0();
                                        break;
                                    case 13:
                                        ja2Var4.i0();
                                        break;
                                    case 14:
                                        ja2 ja2Var5 = this.b;
                                        jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hm.H1(ja2Var4)) {
                                            te6 te6Var = new te6(4);
                                            te6Var.m0 = -ja2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                            ja2Var4.presentFragment(te6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ja2Var4.w0;
                                        tnb tnbVar72 = ja2Var4.I;
                                        boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                        ya2 ya2Var = new ya2(null);
                                        ya2Var.N = new ArrayList();
                                        ya2Var.O = new ArrayList();
                                        ya2Var.Q = new ArrayList();
                                        ya2Var.d0 = true;
                                        ya2Var.g0 = new ArrayList();
                                        ya2Var.p0 = new HashMap();
                                        ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                        ya2Var.t0 = false;
                                        ya2Var.a0 = j42;
                                        ya2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                        ya2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ya2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ya2Var.d0(false);
                                            }
                                        }
                                        ja2Var4.presentFragment(ya2Var);
                                        break;
                                    case 17:
                                        long j5 = ja2Var4.w0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.w = new ArrayList();
                                        rb2Var.P = false;
                                        rb2Var.Q = false;
                                        rb2Var.F = j5;
                                        TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                        rb2Var.f = N02;
                                        rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                        rb2Var.h = ja2Var4.y0;
                                        ja2Var4.presentFragment(rb2Var);
                                        break;
                                    case 18:
                                        ul8 ul8Var = new ul8(ja2Var4.w0);
                                        ul8Var.s = new da2(ja2Var4, b42);
                                        ja2Var4.presentFragment(ul8Var);
                                        break;
                                    case 19:
                                        ja2Var4.f0();
                                        break;
                                    case 20:
                                        xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                        xd5Var.c = ja2Var4.M0;
                                        xd5Var.m0 = ja2Var4;
                                        ja2Var4.presentFragment(xd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ja2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                        hh2 hh2Var3 = new hh2(bundle4);
                                        hh2Var3.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var3);
                                        break;
                                    case 22:
                                        cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                        cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ja2Var4.presentFragment(cm6Var);
                                        break;
                                    case 23:
                                        if (!de2.V(ja2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ja2Var4.w0);
                                            ke2 ke2Var = new ke2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                            ke2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ke2Var.a == null) {
                                                    ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                                }
                                                ke2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ke2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ke2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ke2Var.w = (byte) 1;
                                                }
                                            }
                                            ja2Var4.presentFragment(ke2Var);
                                            break;
                                        } else {
                                            ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ow6.j(9, "chatMode");
                                        j6.putLong("chat_id", ja2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                        ja2Var4.presentFragment(new zv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    tnb tnbVar22 = new tnb(context2);
                    ja2Var.a0 = tnbVar22;
                    tnbVar22.o(R.drawable.menu_feature_premium, b0(nd6.L0(2131752414)), false);
                    asb.Q(ja2Var.a0, brb.L0(false), null, asb.M(i13));
                    final byte b19 = 4;
                    ja2Var.a0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                        public final /* synthetic */ ja2 b;

                        {
                            this.b = ja2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            byte b42 = 4;
                            ep5 ep5Var = null;
                            ja2 ja2Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ja2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hh2 hh2Var = new hh2(bundle);
                                    hh2Var.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var);
                                    break;
                                case 1:
                                    ga2 ga2Var = ja2Var4.R0;
                                    long j32 = ja2Var4.C0;
                                    if (!ja2Var4.s.g()) {
                                        TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                        if (Y1 == null) {
                                            TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, ja2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ja2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hh2 hh2Var2 = new hh2(bundle2);
                                    hh2Var2.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var2);
                                    break;
                                case 3:
                                    ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                    break;
                                case 4:
                                    ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                    break;
                                case 5:
                                    ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                    break;
                                case 6:
                                    ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ja2Var4.C0);
                                    ja2Var4.presentFragment(new vf1(bundle3));
                                    break;
                                case 8:
                                    ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                    break;
                                case 9:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                    break;
                                case 12:
                                    ja2Var4.n0();
                                    break;
                                case 13:
                                    ja2Var4.i0();
                                    break;
                                case 14:
                                    ja2 ja2Var5 = this.b;
                                    jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hm.H1(ja2Var4)) {
                                        te6 te6Var = new te6(4);
                                        te6Var.m0 = -ja2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                        ja2Var4.presentFragment(te6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ja2Var4.w0;
                                    tnb tnbVar72 = ja2Var4.I;
                                    boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                    ya2 ya2Var = new ya2(null);
                                    ya2Var.N = new ArrayList();
                                    ya2Var.O = new ArrayList();
                                    ya2Var.Q = new ArrayList();
                                    ya2Var.d0 = true;
                                    ya2Var.g0 = new ArrayList();
                                    ya2Var.p0 = new HashMap();
                                    ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                    ya2Var.t0 = false;
                                    ya2Var.a0 = j42;
                                    ya2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                    ya2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ya2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ya2Var.d0(false);
                                        }
                                    }
                                    ja2Var4.presentFragment(ya2Var);
                                    break;
                                case 17:
                                    long j5 = ja2Var4.w0;
                                    rb2 rb2Var = new rb2(null);
                                    rb2Var.w = new ArrayList();
                                    rb2Var.P = false;
                                    rb2Var.Q = false;
                                    rb2Var.F = j5;
                                    TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                    rb2Var.f = N02;
                                    rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                    rb2Var.h = ja2Var4.y0;
                                    ja2Var4.presentFragment(rb2Var);
                                    break;
                                case 18:
                                    ul8 ul8Var = new ul8(ja2Var4.w0);
                                    ul8Var.s = new da2(ja2Var4, b42);
                                    ja2Var4.presentFragment(ul8Var);
                                    break;
                                case 19:
                                    ja2Var4.f0();
                                    break;
                                case 20:
                                    xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                    xd5Var.c = ja2Var4.M0;
                                    xd5Var.m0 = ja2Var4;
                                    ja2Var4.presentFragment(xd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ja2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                    hh2 hh2Var3 = new hh2(bundle4);
                                    hh2Var3.B0(ja2Var4.y0);
                                    ja2Var4.presentFragment(hh2Var3);
                                    break;
                                case 22:
                                    cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                    cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                    ja2Var4.presentFragment(cm6Var);
                                    break;
                                case 23:
                                    if (!de2.V(ja2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ja2Var4.w0);
                                        ke2 ke2Var = new ke2(bundle5);
                                        TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                        ke2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ke2Var.a == null) {
                                                ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                            }
                                            ke2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ke2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ke2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ke2Var.w = (byte) 1;
                                            }
                                        }
                                        ja2Var4.presentFragment(ke2Var);
                                        break;
                                    } else {
                                        ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ow6.j(9, "chatMode");
                                    j6.putLong("chat_id", ja2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                    ja2Var4.presentFragment(new zv1(j6));
                                    break;
                            }
                        }
                    });
                    ja2Var.a0.setVisibility(8);
                    if (!de2.T(ja2Var.x0) || ja2Var.x0.gigagroup) {
                        tnb tnbVar23 = new tnb(context2);
                        ja2Var.Z = tnbVar23;
                        tnbVar23.o(R.drawable.msg_log, nd6.L0(2131751012), false);
                        asb.Q(ja2Var.Z, brb.L0(false), null, asb.M(i13));
                        final byte b20 = 5;
                        ja2Var.Z.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                            public final /* synthetic */ ja2 b;

                            {
                                this.b = ja2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                byte b42 = 4;
                                ep5 ep5Var = null;
                                ja2 ja2Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ja2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hh2 hh2Var = new hh2(bundle);
                                        hh2Var.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var);
                                        break;
                                    case 1:
                                        ga2 ga2Var = ja2Var4.R0;
                                        long j32 = ja2Var4.C0;
                                        if (!ja2Var4.s.g()) {
                                            TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                            if (Y1 == null) {
                                                TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ja2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hh2 hh2Var2 = new hh2(bundle2);
                                        hh2Var2.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var2);
                                        break;
                                    case 3:
                                        ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                        break;
                                    case 4:
                                        ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                        break;
                                    case 5:
                                        ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                        break;
                                    case 6:
                                        ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ja2Var4.C0);
                                        ja2Var4.presentFragment(new vf1(bundle3));
                                        break;
                                    case 8:
                                        ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                        break;
                                    case 9:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                        break;
                                    case 12:
                                        ja2Var4.n0();
                                        break;
                                    case 13:
                                        ja2Var4.i0();
                                        break;
                                    case 14:
                                        ja2 ja2Var5 = this.b;
                                        jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hm.H1(ja2Var4)) {
                                            te6 te6Var = new te6(4);
                                            te6Var.m0 = -ja2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                            ja2Var4.presentFragment(te6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ja2Var4.w0;
                                        tnb tnbVar72 = ja2Var4.I;
                                        boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                        ya2 ya2Var = new ya2(null);
                                        ya2Var.N = new ArrayList();
                                        ya2Var.O = new ArrayList();
                                        ya2Var.Q = new ArrayList();
                                        ya2Var.d0 = true;
                                        ya2Var.g0 = new ArrayList();
                                        ya2Var.p0 = new HashMap();
                                        ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                        ya2Var.t0 = false;
                                        ya2Var.a0 = j42;
                                        ya2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                        ya2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ya2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ya2Var.d0(false);
                                            }
                                        }
                                        ja2Var4.presentFragment(ya2Var);
                                        break;
                                    case 17:
                                        long j5 = ja2Var4.w0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.w = new ArrayList();
                                        rb2Var.P = false;
                                        rb2Var.Q = false;
                                        rb2Var.F = j5;
                                        TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                        rb2Var.f = N02;
                                        rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                        rb2Var.h = ja2Var4.y0;
                                        ja2Var4.presentFragment(rb2Var);
                                        break;
                                    case 18:
                                        ul8 ul8Var = new ul8(ja2Var4.w0);
                                        ul8Var.s = new da2(ja2Var4, b42);
                                        ja2Var4.presentFragment(ul8Var);
                                        break;
                                    case 19:
                                        ja2Var4.f0();
                                        break;
                                    case 20:
                                        xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                        xd5Var.c = ja2Var4.M0;
                                        xd5Var.m0 = ja2Var4;
                                        ja2Var4.presentFragment(xd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ja2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                        hh2 hh2Var3 = new hh2(bundle4);
                                        hh2Var3.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var3);
                                        break;
                                    case 22:
                                        cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                        cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ja2Var4.presentFragment(cm6Var);
                                        break;
                                    case 23:
                                        if (!de2.V(ja2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ja2Var4.w0);
                                            ke2 ke2Var = new ke2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                            ke2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ke2Var.a == null) {
                                                    ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                                }
                                                ke2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ke2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ke2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ke2Var.w = (byte) 1;
                                                }
                                            }
                                            ja2Var4.presentFragment(ke2Var);
                                            break;
                                        } else {
                                            ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ow6.j(9, "chatMode");
                                        j6.putLong("chat_id", ja2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                        ja2Var4.presentFragment(new zv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (de2.R(ja2Var.x0)) {
                        tnb tnbVar24 = new tnb(context2);
                        ja2Var.b0 = tnbVar24;
                        tnbVar24.o(R.drawable.msg_stats, nd6.L0(2131744516), true);
                        asb.Q(ja2Var.b0, brb.L0(false), null, asb.M(i13));
                        final byte b21 = 6;
                        ja2Var.b0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                            public final /* synthetic */ ja2 b;

                            {
                                this.b = ja2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                byte b42 = 4;
                                ep5 ep5Var = null;
                                ja2 ja2Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ja2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hh2 hh2Var = new hh2(bundle);
                                        hh2Var.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var);
                                        break;
                                    case 1:
                                        ga2 ga2Var = ja2Var4.R0;
                                        long j32 = ja2Var4.C0;
                                        if (!ja2Var4.s.g()) {
                                            TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                            if (Y1 == null) {
                                                TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = N0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, ja2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ja2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hh2 hh2Var2 = new hh2(bundle2);
                                        hh2Var2.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var2);
                                        break;
                                    case 3:
                                        ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                                        break;
                                    case 4:
                                        ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                                        break;
                                    case 5:
                                        ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                                        break;
                                    case 6:
                                        ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ja2Var4.C0);
                                        ja2Var4.presentFragment(new vf1(bundle3));
                                        break;
                                    case 8:
                                        ja2Var4.presentFragment(new cc(ja2Var4.C0));
                                        break;
                                    case 9:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                                        break;
                                    case 12:
                                        ja2Var4.n0();
                                        break;
                                    case 13:
                                        ja2Var4.i0();
                                        break;
                                    case 14:
                                        ja2 ja2Var5 = this.b;
                                        jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hm.H1(ja2Var4)) {
                                            te6 te6Var = new te6(4);
                                            te6Var.m0 = -ja2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                            ja2Var4.presentFragment(te6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ja2Var4.w0;
                                        tnb tnbVar72 = ja2Var4.I;
                                        boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                                        ya2 ya2Var = new ya2(null);
                                        ya2Var.N = new ArrayList();
                                        ya2Var.O = new ArrayList();
                                        ya2Var.Q = new ArrayList();
                                        ya2Var.d0 = true;
                                        ya2Var.g0 = new ArrayList();
                                        ya2Var.p0 = new HashMap();
                                        ya2Var.r0 = new la2(ya2Var, (byte) 5);
                                        ya2Var.t0 = false;
                                        ya2Var.a0 = j42;
                                        ya2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                                        ya2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ya2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ya2Var.d0(false);
                                            }
                                        }
                                        ja2Var4.presentFragment(ya2Var);
                                        break;
                                    case 17:
                                        long j5 = ja2Var4.w0;
                                        rb2 rb2Var = new rb2(null);
                                        rb2Var.w = new ArrayList();
                                        rb2Var.P = false;
                                        rb2Var.Q = false;
                                        rb2Var.F = j5;
                                        TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                                        rb2Var.f = N02;
                                        rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                                        rb2Var.h = ja2Var4.y0;
                                        ja2Var4.presentFragment(rb2Var);
                                        break;
                                    case 18:
                                        ul8 ul8Var = new ul8(ja2Var4.w0);
                                        ul8Var.s = new da2(ja2Var4, b42);
                                        ja2Var4.presentFragment(ul8Var);
                                        break;
                                    case 19:
                                        ja2Var4.f0();
                                        break;
                                    case 20:
                                        xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                                        xd5Var.c = ja2Var4.M0;
                                        xd5Var.m0 = ja2Var4;
                                        ja2Var4.presentFragment(xd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ja2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                                        hh2 hh2Var3 = new hh2(bundle4);
                                        hh2Var3.B0(ja2Var4.y0);
                                        ja2Var4.presentFragment(hh2Var3);
                                        break;
                                    case 22:
                                        cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                                        cm6Var.m0(chatFull7, chatFull7.exported_invite);
                                        ja2Var4.presentFragment(cm6Var);
                                        break;
                                    case 23:
                                        if (!de2.V(ja2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ja2Var4.w0);
                                            ke2 ke2Var = new ke2(bundle5);
                                            TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                            ke2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ke2Var.a == null) {
                                                    ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                                }
                                                ke2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ke2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ke2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ke2Var.w = (byte) 1;
                                                }
                                            }
                                            ja2Var4.presentFragment(ke2Var);
                                            break;
                                        } else {
                                            ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ow6.j(9, "chatMode");
                                        j6.putLong("chat_id", ja2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                                        ja2Var4.presentFragment(new zv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ja2Var.S.addView(ja2Var.P, dve.o(-1, i2));
                    tnbVar = ja2Var.f0;
                    if (tnbVar != null) {
                        ja2Var.S.addView(tnbVar, dve.o(-1, i2));
                    }
                    if (!ja2Var.J0 && !ja2Var.x0.gigagroup) {
                        ja2Var.S.addView(ja2Var.Y, dve.o(-1, i2));
                    }
                    if (!ja2Var.J0) {
                        ja2Var.S.addView(ja2Var.W, dve.o(-1, i2));
                    }
                    ja2Var.S.addView(ja2Var.X, dve.o(-1, i2));
                    ja2Var.S.addView(ja2Var.U, dve.o(-1, i2));
                    tnbVar2 = ja2Var.V;
                    if (tnbVar2 != null && (chatFull = ja2Var.y0) != null && chatFull.requests_pending > 0) {
                        ja2Var.S.addView(tnbVar2, dve.o(-1, i2));
                    }
                    if (ja2Var.J0) {
                        ja2Var.S.addView(ja2Var.W, dve.o(-1, i2));
                    }
                    if (!ja2Var.J0 || ja2Var.x0.gigagroup) {
                        i7 = -1;
                        ja2Var.S.addView(ja2Var.Y, dve.o(-1, i2));
                    } else {
                        i7 = -1;
                    }
                    tnbVar3 = ja2Var.b0;
                    if (tnbVar3 != null) {
                        ja2Var.S.addView(tnbVar3, dve.o(i7, i2));
                    }
                    tnbVar4 = ja2Var.Z;
                    if (tnbVar4 != null) {
                        ja2Var.S.addView(tnbVar4, dve.o(i7, i2));
                    }
                    tnbVar5 = ja2Var.a0;
                    if (tnbVar5 != null) {
                        ja2Var.S.addView(tnbVar5, dve.o(i7, i2));
                    }
                    if (ja2Var.a0 != null && ja2Var.getMessagesController().m4.K2.f() && de2.V(ja2Var.x0)) {
                        ja2Var.a0.setVisibility(0);
                    }
                    tnbVar6 = ja2Var.Z;
                    if (tnbVar6 != null) {
                        tnb tnbVar25 = ja2Var.a0;
                        tnbVar6.setNeedDivider(tnbVar25 != null && tnbVar25.getVisibility() == 0);
                    }
                }
            }
            i6 = 0;
            tnbVar15.setVisibility(i6);
            final byte b122 = 21;
            ja2Var.Y.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b122;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            tnb tnbVar162 = new tnb(context2);
            ja2Var.W = tnbVar162;
            asb.Q(tnbVar162, brb.L0(false), null, asb.M(i13));
            final byte b132 = 22;
            ja2Var.W.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            tnb tnbVar172 = new tnb(context2);
            ja2Var.P = tnbVar172;
            asb.Q(tnbVar172, brb.L0(false), null, asb.M(i13));
            final byte b142 = 23;
            ja2Var.P.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            if (de2.y(28, ja2Var.x0)) {
            }
            tnb tnbVar192 = new tnb(context2);
            ja2Var.X = tnbVar192;
            final byte b162 = 0;
            asb.Q(tnbVar192, brb.L0(false), null, asb.M(i13));
            ja2Var.X.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            tnb tnbVar202 = new tnb(context2);
            ja2Var.U = tnbVar202;
            asb.Q(tnbVar202, brb.L0(false), null, asb.M(i13));
            final byte b172 = 2;
            ja2Var.U.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            if (!de2.V(ja2Var.x0)) {
            }
            tnb tnbVar222 = new tnb(context2);
            ja2Var.a0 = tnbVar222;
            tnbVar222.o(R.drawable.menu_feature_premium, b0(nd6.L0(2131752414)), false);
            asb.Q(ja2Var.a0, brb.L0(false), null, asb.M(i13));
            final byte b192 = 4;
            ja2Var.a0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            ja2Var.a0.setVisibility(8);
            if (!de2.T(ja2Var.x0)) {
            }
            tnb tnbVar232 = new tnb(context2);
            ja2Var.Z = tnbVar232;
            tnbVar232.o(R.drawable.msg_log, nd6.L0(2131751012), false);
            asb.Q(ja2Var.Z, brb.L0(false), null, asb.M(i13));
            final byte b202 = 5;
            ja2Var.Z.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            if (de2.R(ja2Var.x0)) {
            }
            ja2Var.S.addView(ja2Var.P, dve.o(-1, i2));
            tnbVar = ja2Var.f0;
            if (tnbVar != null) {
            }
            if (!ja2Var.J0) {
                ja2Var.S.addView(ja2Var.Y, dve.o(-1, i2));
            }
            if (!ja2Var.J0) {
            }
            ja2Var.S.addView(ja2Var.X, dve.o(-1, i2));
            ja2Var.S.addView(ja2Var.U, dve.o(-1, i2));
            tnbVar2 = ja2Var.V;
            if (tnbVar2 != null) {
                ja2Var.S.addView(tnbVar2, dve.o(-1, i2));
            }
            if (ja2Var.J0) {
            }
            if (ja2Var.J0) {
            }
            i7 = -1;
            ja2Var.S.addView(ja2Var.Y, dve.o(-1, i2));
            tnbVar3 = ja2Var.b0;
            if (tnbVar3 != null) {
            }
            tnbVar4 = ja2Var.Z;
            if (tnbVar4 != null) {
            }
            tnbVar5 = ja2Var.a0;
            if (tnbVar5 != null) {
            }
            if (ja2Var.a0 != null) {
                ja2Var.a0.setVisibility(0);
            }
            tnbVar6 = ja2Var.Z;
            if (tnbVar6 != null) {
            }
        } else {
            wrbVar = null;
        }
        if (ja2Var.D0 != null) {
            tnb tnbVar26 = new tnb(context2);
            ja2Var.l0 = tnbVar26;
            hg0 L02 = brb.L0(false);
            int i14 = brb.i6;
            asb.Q(tnbVar26, L02, wrbVar, asb.M(i14));
            ja2Var.l0.setPrioritizeTitleOverValue(true);
            ja2Var.S.addView(ja2Var.l0, dve.o(-1, i2));
            final byte b22 = 7;
            ja2Var.l0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            ja2Var.w0();
            tnb tnbVar27 = new tnb(context2);
            ja2Var.o0 = tnbVar27;
            asb.Q(tnbVar27, brb.L0(false), wrbVar, asb.M(i14));
            ja2Var.o0.s(b0(nd6.L0(2131754339)), charSequence, R.drawable.msg_shareout, true);
            ja2Var.S.addView(ja2Var.o0, dve.o(-1, i2));
            final byte b23 = 8;
            ja2Var.o0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            ja2Var.o0.h(45, ja2Var.E0 == null, false);
            TLRPC.UserFull userFull = ja2Var.E0;
            if (userFull != null) {
                tnb tnbVar28 = ja2Var.o0;
                if (userFull.starref_program == null) {
                    format = nd6.L0(2131754338);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                tnbVar28.w(format, z2);
            }
            if (!ja2Var.getMessagesController().m4.J2.f()) {
                ja2Var.o0.setVisibility(8);
            }
            tnb tnbVar29 = new tnb(context2);
            ja2Var.p0 = tnbVar29;
            asb.Q(tnbVar29, brb.L0(false), wrbVar, asb.M(i14));
            ja2Var.p0.o(R.drawable.msg_log, nd6.L0(2131753053), true);
            ja2Var.S.addView(ja2Var.p0, dve.o(-1, -2));
            final byte b24 = 9;
            ja2Var.p0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            tnb tnbVar30 = new tnb(context2);
            ja2Var.q0 = tnbVar30;
            asb.Q(tnbVar30, brb.L0(false), wrbVar, asb.M(i14));
            ja2Var.q0.o(R.drawable.msg_media, nd6.L0(2131753054), true);
            ja2Var.S.addView(ja2Var.q0, dve.o(-1, -2));
            final byte b25 = 10;
            ja2Var.q0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            tnb tnbVar31 = new tnb(context2);
            ja2Var.r0 = tnbVar31;
            asb.Q(tnbVar31, brb.L0(false), wrbVar, asb.M(i14));
            ja2Var.r0.o(R.drawable.msg_bot, nd6.L0(2131753062), true);
            ja2Var.S.addView(ja2Var.r0, dve.o(-1, -2));
            final byte b26 = 11;
            ja2Var.r0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = ja2Var.x0;
        if (chat4 != null) {
            if (!de2.N(chat4)) {
                ja2Var.S.setVisibility(8);
                ja2Var.H.setVisibility(8);
            }
            u1Var.addView(new kfa(context2), dve.o(-1, -2));
        } else if (ja2Var.D0 != null) {
            ja2Var.s0 = new job(12, ja2Var.resourceProvider, context2);
            String L03 = nd6.L0(2131753004);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new ia2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ja2Var.s0.setText(valueOf);
            u1Var.addView(ja2Var.s0, dve.o(-1, -2));
            tnb tnbVar32 = new tnb(context2);
            ja2Var.u0 = tnbVar32;
            hg0 L04 = brb.L0(true);
            wrb M = asb.M(i);
            int i15 = brb.i6;
            asb.Q(tnbVar32, L04, M, asb.M(i15));
            ja2Var.u0.o(R.drawable.menu_factcheck, nd6.L0(2131752878), false);
            tnb tnbVar33 = ja2Var.u0;
            int i16 = brb.q6;
            tnbVar33.g(i16, i16);
            u1Var.addView(ja2Var.u0, dve.o(-1, -2));
            final byte b27 = 13;
            ja2Var.u0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j5 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j5;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j5));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ow6.j(9, "chatMode");
                            j6.putLong("chat_id", ja2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j6));
                            break;
                    }
                }
            });
            job jobVar2 = new job(12, ja2Var.resourceProvider, context2);
            ja2Var.t0 = jobVar2;
            jobVar2.setFixedSize(12);
            u1Var.addView(ja2Var.t0, dve.o(-1, -2));
            tnb tnbVar34 = ja2Var.u0;
            TLRPC.UserFull userFull2 = ja2Var.E0;
            tnbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            job jobVar3 = ja2Var.t0;
            TLRPC.UserFull userFull3 = ja2Var.E0;
            jobVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ja2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ja2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(ja2Var.T, dve.o(-1, -2));
                fh5 fh5Var = new fh5(context2);
                fh5Var.setText(nd6.L0(2131753073));
                ja2Var.T.addView(fh5Var, dve.o(-1, -2));
                tnb tnbVar35 = new tnb(context2);
                ja2Var.m0 = tnbVar35;
                asb.Q(tnbVar35, brb.L0(false), wrbVar, asb.M(i15));
                ja2Var.m0.setPrioritizeTitleOverValue(true);
                ja2Var.T.addView(ja2Var.m0, dve.o(-1, -2));
                final ku0 g = ku0.g(ja2Var.currentAccount);
                final byte b28 = 0;
                ja2Var.m0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: y92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = ja2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        ku0 ku0Var = g;
                        ja2 ja2Var4 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = ja2Var4.C0;
                                if (ku0Var.h(j5, false) != null) {
                                    ja2Var4.presentFragment(new au0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ja2Var4.C0;
                                if (ku0Var.h(j6, false) != null) {
                                    ja2Var4.presentFragment(new au0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) hm.o0((int) d, 0));
                        } else {
                            i4 = i15;
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            charSequence2 = charSequence;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            ja2Var.m0.s(nd6.L0(2131753071), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i15;
                    charSequence2 = charSequence;
                    ja2Var.m0.s(nd6.L0(2131753071), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new xc6(hm.L(30.0f), ja2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    ja2Var.m0.s(nd6.L0(2131753071), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i15;
                    charSequence2 = charSequence;
                }
                ja2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                tnb tnbVar36 = new tnb(context2);
                ja2Var.n0 = tnbVar36;
                asb.Q(tnbVar36, brb.L0(false), null, asb.M(i4));
                final byte b29 = 1;
                ja2Var.n0.setPrioritizeTitleOverValue(true);
                ja2Var.T.addView(ja2Var.n0, dve.o(-1, -2));
                ja2Var.n0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: y92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = ja2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        ku0 ku0Var = g;
                        ja2 ja2Var4 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = ja2Var4.C0;
                                if (ku0Var.h(j5, false) != null) {
                                    ja2Var4.presentFragment(new au0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ja2Var4.C0;
                                if (ku0Var.h(j6, false) != null) {
                                    ja2Var4.presentFragment(new au0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    tnb tnbVar37 = ja2Var.n0;
                    String L05 = nd6.L0(2131753072);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence2;
                        z = false;
                    } else {
                        z = false;
                        b1 = h2b.b1(false, TextUtils.concat("XTR", h2b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    tnbVar37.s(L05, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new xc6(hm.L(30.0f), ja2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    ja2Var.n0.s(nd6.L0(2131753072), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ja2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                job jobVar4 = new job(12, ja2Var.getResourceProvider(), context2);
                jobVar4.setFixedSize(12);
                jobVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(jobVar4, dve.o(-1, 12));
                ja2Var.T.setVisibility((ja2Var.n0.getVisibility() == 0 || ja2Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = ja2Var.x0;
        if ((chat5 == null || !chat5.creator) && !((user = ja2Var.D0) != null && user.bot && user.bot_can_edit)) {
            ja2Var2 = ja2Var;
            f = -2.0f;
            i5 = -2;
        } else {
            if (chat5 != null) {
                j = chat5.linked_community_id;
                j2 = -chat5.id;
            } else {
                TLRPC.User user3 = ja2Var.D0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j2;
            final long j6 = j;
            final boolean z8 = ja2Var.D0 != null;
            if (j6 != 0) {
                fp2 fp2Var = new fp2(context2, ja2Var.resourceProvider);
                ja2Var.h0 = fp2Var;
                fp2Var.a(ja2Var.currentAccount, ja2Var.getMessagesController().N0(Long.valueOf(j6)));
                fp2 fp2Var2 = ja2Var.h0;
                final byte b30 = 0;
                hg0 L06 = brb.L0(false);
                int i18 = brb.i6;
                asb.Q(fp2Var2, L06, null, asb.M(i18));
                ja2Var.h0.setOnClickListener(new View.OnClickListener(ja2Var) { // from class: z92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = ja2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b30) {
                            case 0:
                                ja2 ja2Var4 = this.b;
                                ye7 messagesController = ja2Var4.getMessagesController();
                                long j7 = j6;
                                if (!de2.N(messagesController.N0(Long.valueOf(j7)))) {
                                    ja2Var4.showDialog(new dq2(ja2Var4, j7, null, null));
                                    break;
                                } else {
                                    ja2Var4.presentFragment(new dp2(ow6.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new wo2(ow6.k(j6, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(ja2Var.h0, dve.o(-1, -2));
                tnb tnbVar38 = new tnb(context2);
                ja2Var.j0 = tnbVar38;
                tnbVar38.o(R.drawable.outline_community_remove_24, nd6.L0(z8 ? 2131751817 : ja2Var.J0 ? 2131751816 : 2131751815), false);
                tnb tnbVar39 = ja2Var.j0;
                int i19 = brb.p7;
                tnbVar39.g(i19, i19);
                asb.Q(ja2Var.j0, brb.L0(false), null, asb.M(i18));
                ja2Var2 = ja2Var;
                i5 = -2;
                f = -2.0f;
                ja2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: aa2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M0 = nd6.M0(2131751848, null);
                        ja2 ja2Var4 = ja2.this;
                        jk.s0(ja2Var4, M0, nd6.M0(z8 ? 2131751850 : ja2Var4.J0 ? 2131751849 : 2131751847, null), nd6.M0(2131746016, null), true, new w30(ja2Var4, j5, j6, (byte) 2));
                    }
                });
                u1Var.addView(ja2Var2.j0, dve.o(-1, -2));
                job jobVar5 = new job(12, ja2Var2.getResourceProvider(), context2);
                ja2Var2.k0 = jobVar5;
                jobVar5.setFixedSize(14);
                ja2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(ja2Var2.k0, dve.o(-1, 14));
            } else {
                ja2Var2 = ja2Var;
                f = -2.0f;
                i5 = -2;
                tnb tnbVar40 = new tnb(context2);
                ja2Var2.g0 = tnbVar40;
                tnbVar40.g(brb.v6, brb.u6);
                asb.V(ja2Var2.g0.getTextView(), brb.Zl);
                asb.Q(ja2Var2.g0, brb.L0(false), null, asb.M(brb.i6));
                ja2Var2.g0.o(R.drawable.msg_groups, nd6.L0(z8 ? 2131751914 : ja2Var2.J0 ? 2131751912 : 2131751909), false);
                final byte b31 = 1;
                ja2Var2.g0.setOnClickListener(new View.OnClickListener(ja2Var2) { // from class: z92
                    public final /* synthetic */ ja2 b;

                    {
                        this.b = ja2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b31) {
                            case 0:
                                ja2 ja2Var4 = this.b;
                                ye7 messagesController = ja2Var4.getMessagesController();
                                long j7 = j5;
                                if (!de2.N(messagesController.N0(Long.valueOf(j7)))) {
                                    ja2Var4.showDialog(new dq2(ja2Var4, j7, null, null));
                                    break;
                                } else {
                                    ja2Var4.presentFragment(new dp2(ow6.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new wo2(ow6.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                job jobVar6 = new job(12, ja2Var2.resourceProvider, context2);
                ja2Var2.i0 = jobVar6;
                jobVar6.setText(nd6.L0(z8 ? 2131751913 : ja2Var2.J0 ? 2131751911 : 2131751908));
                u1Var.addView(ja2Var2.g0, dve.o(-1, -2));
                u1Var.addView(ja2Var2.i0, dve.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = ja2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            ja2Var2.d0 = frameLayout3;
            u1Var.addView(frameLayout3, dve.o(-1, i5));
            rpb rpbVar = new rpb(context2);
            ja2Var2.e0 = rpbVar;
            asb.X(rpbVar.getTextView(), brb.p7, null);
            asb.Q(ja2Var2.e0, brb.L0(false), null, asb.M(brb.i6));
            if (ja2Var2.D0 != null) {
                ja2Var2.e0.b(nd6.L0(2131751499), false);
            } else {
                boolean z9 = ja2Var2.J0;
                rpb rpbVar2 = ja2Var2.e0;
                if (z9) {
                    rpbVar2.b(nd6.L0(2131752364), false);
                } else {
                    rpbVar2.b(nd6.L0(2131751505), false);
                }
            }
            ja2Var2.d0.addView(ja2Var2.e0, dve.c(f, -1));
            final byte b32 = 14;
            ja2Var2.e0.setOnClickListener(new View.OnClickListener(ja2Var2) { // from class: x92
                public final /* synthetic */ ja2 b;

                {
                    this.b = ja2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b322 = b32;
                    byte b42 = 4;
                    ep5 ep5Var = null;
                    ja2 ja2Var4 = this.b;
                    switch (b322) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ja2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hh2 hh2Var = new hh2(bundle);
                            hh2Var.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var);
                            break;
                        case 1:
                            ga2 ga2Var = ja2Var4.R0;
                            long j32 = ja2Var4.C0;
                            if (!ja2Var4.s.g()) {
                                TLRPC.User Y1 = j32 == 0 ? null : ja2Var4.getMessagesController().Y1(Long.valueOf(j32));
                                if (Y1 == null) {
                                    TLRPC.Chat N0 = ja2Var4.getMessagesController().N0(Long.valueOf(ja2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = ja2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ep5Var = ep5.j(ja2Var4.y0.chat_photo.video_sizes.get(0), ja2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, ja2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, Y1.photo.photo_big, null, null, null, null, null, 0, ga2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ja2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hh2 hh2Var2 = new hh2(bundle2);
                            hh2Var2.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var2);
                            break;
                        case 3:
                            ja2Var4.presentFragment(new qv0(ja2Var4.w0));
                            break;
                        case 4:
                            ja2Var4.presentFragment(new nh1(-ja2Var4.w0));
                            break;
                        case 5:
                            ja2Var4.presentFragment(new wg1(ja2Var4.x0));
                            break;
                        case 6:
                            ja2Var4.presentFragment(q4b.e0(ja2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ja2Var4.C0);
                            ja2Var4.presentFragment(new vf1(bundle3));
                            break;
                        case 8:
                            ja2Var4.presentFragment(new cc(ja2Var4.C0));
                            break;
                        case 9:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-intro");
                            break;
                        case 10:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0) + "-commands");
                            break;
                        case 11:
                            m11.u(view.getContext(), "https://t.me/BotFather?start=" + ja2.e0(ja2Var4.D0));
                            break;
                        case 12:
                            ja2Var4.n0();
                            break;
                        case 13:
                            ja2Var4.i0();
                            break;
                        case 14:
                            ja2 ja2Var5 = this.b;
                            jk.r(ja2Var5, false, ja2Var5.x0, null, false, true, true, false, new da2(ja2Var5, (byte) 7));
                            break;
                        case 15:
                            if (hm.H1(ja2Var4)) {
                                te6 te6Var = new te6(4);
                                te6Var.m0 = -ja2Var4.w0;
                                TLRPC.ChatFull chatFull5 = ja2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        te6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                te6Var.M0 = new da2(ja2Var4, (byte) 6);
                                ja2Var4.presentFragment(te6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ja2Var4.w0;
                            tnb tnbVar72 = ja2Var4.I;
                            boolean z62 = tnbVar72 != null && tnbVar72.getVisibility() == 0;
                            ya2 ya2Var = new ya2(null);
                            ya2Var.N = new ArrayList();
                            ya2Var.O = new ArrayList();
                            ya2Var.Q = new ArrayList();
                            ya2Var.d0 = true;
                            ya2Var.g0 = new ArrayList();
                            ya2Var.p0 = new HashMap();
                            ya2Var.r0 = new la2(ya2Var, (byte) 5);
                            ya2Var.t0 = false;
                            ya2Var.a0 = j42;
                            ya2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = ja2Var4.y0;
                            ya2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ya2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ya2Var.d0(false);
                                }
                            }
                            ja2Var4.presentFragment(ya2Var);
                            break;
                        case 17:
                            long j52 = ja2Var4.w0;
                            rb2 rb2Var = new rb2(null);
                            rb2Var.w = new ArrayList();
                            rb2Var.P = false;
                            rb2Var.Q = false;
                            rb2Var.F = j52;
                            TLRPC.Chat N02 = rb2Var.getMessagesController().N0(Long.valueOf(j52));
                            rb2Var.f = N02;
                            rb2Var.s = de2.T(N02) && !rb2Var.f.megagroup;
                            rb2Var.h = ja2Var4.y0;
                            ja2Var4.presentFragment(rb2Var);
                            break;
                        case 18:
                            ul8 ul8Var = new ul8(ja2Var4.w0);
                            ul8Var.s = new da2(ja2Var4, b42);
                            ja2Var4.presentFragment(ul8Var);
                            break;
                        case 19:
                            ja2Var4.f0();
                            break;
                        case 20:
                            xd5 xd5Var = new xd5(-ja2Var4.x0.id);
                            xd5Var.c = ja2Var4.M0;
                            xd5Var.m0 = ja2Var4;
                            ja2Var4.presentFragment(xd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ja2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ja2Var4.J0 || ja2Var4.x0.gigagroup) || de2.Y(ja2Var4.x0)) ? 3 : 0);
                            hh2 hh2Var3 = new hh2(bundle4);
                            hh2Var3.B0(ja2Var4.y0);
                            ja2Var4.presentFragment(hh2Var3);
                            break;
                        case 22:
                            cm6 cm6Var = new cm6(ja2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = ja2Var4.y0;
                            cm6Var.m0(chatFull7, chatFull7.exported_invite);
                            ja2Var4.presentFragment(cm6Var);
                            break;
                        case 23:
                            if (!de2.V(ja2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ja2Var4.w0);
                                ke2 ke2Var = new ke2(bundle5);
                                TLRPC.ChatFull chatFull8 = ja2Var4.y0;
                                ke2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ke2Var.a == null) {
                                        ke2Var.a = ke2Var.getMessagesController().N0(Long.valueOf(ke2Var.c));
                                    }
                                    ke2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ke2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ke2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ke2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ke2Var.w = (byte) 1;
                                    }
                                }
                                ja2Var4.presentFragment(ke2Var);
                                break;
                            } else {
                                ja2Var4.presentFragment(new w92(ja2Var4.w0, ja2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j62 = ow6.j(9, "chatMode");
                            j62.putLong("chat_id", ja2Var4.w0);
                            j62.putLong("welcome_messages_chat_id", ja2Var4.w0);
                            ja2Var4.presentFragment(new zv1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new kfa(context2), dve.o(-1, i5));
        }
        UndoView undoView = new UndoView(context2);
        ja2Var2.c = undoView;
        iz0Var.addView(undoView, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        qv3 qv3Var6 = ja2Var2.w;
        TLRPC.User user4 = ja2Var2.D0;
        qv3Var6.setText(uw3.l(user4 != null ? rw2.p(user4) : ja2Var2.x0.title, ja2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        qv3 qv3Var7 = ja2Var2.w;
        qv3Var7.setSelection(qv3Var7.n());
        TLRPC.ChatFull chatFull4 = ja2Var2.y0;
        if (chatFull4 != null) {
            ja2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = ja2Var2.E0;
            if (userFull4 != null) {
                ja2Var2.F.setText(userFull4.about);
            }
        }
        ja2Var2.p0();
        ja2Var2.u0(true, false);
        return ja2Var2.fragmentView;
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
            s67 s67Var = (s67) b10.g(1, arrayList);
            str = !TextUtils.isEmpty(s67Var.z) ? s67Var.z.toString() : !TextUtils.isEmpty(s67Var.v) ? s67Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = nd6.M0(2131742491, null);
        }
        this.f0.u(nd6.M0(2131742497, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().m4.w1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // kp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        tnb tnbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = op7.T;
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
                        tnbVar = this.R;
                        if (tnbVar != null) {
                            tnbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    tnbVar = this.R;
                    if (tnbVar != null) {
                    }
                }
                if (de2.T(this.x0) && !this.y0.hidden_prehistory) {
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
        if (i == op7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                tnb tnbVar2 = this.R;
                if (tnbVar2 != null) {
                    tnbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = ye7.t5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == op7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            qm5 qm5Var = this.parentLayout;
            if (qm5Var == null || qm5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == op7.a5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.w0) {
                TLRPC.ChatFull O0 = getMessagesController().O0(longValue2);
                this.y0 = O0;
                if (O0 != null) {
                    this.L0 = O0.available_reactions;
                }
                x0(true);
                return;
            }
            return;
        }
        if (i != op7.D3) {
            if (i == op7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Z1(j));
                    return;
                }
                return;
            } else {
                if (i == op7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == op7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    qm5 qm5Var2 = this.parentLayout;
                    if (qm5Var2 == null || qm5Var2.getLastFragment() != this) {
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
                ku0 g = ku0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(h2b.b1(false, TextUtils.concat("XTR", h2b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                tnb tnbVar3 = this.l0;
                if (tnbVar3 != null) {
                    tnbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                ku0 g2 = ku0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) hm.o0((int) d, 0));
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
                tnb tnbVar4 = this.l0;
                if (tnbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    tnbVar4.setNeedDivider(z2);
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

    @Override // tp5
    public final boolean f() {
        return true;
    }

    public final void f0() {
        wi1 wi1Var = new wi1(-this.x0.id);
        wi1Var.m0 = this;
        presentFragment(wi1Var);
        ye7.t1(this.currentAccount).Y3.edit().putInt("boostingappearance", ye7.t1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(ie ieVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, wh1 wh1Var) {
        ieVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        j66 j66Var = new j66(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        j66Var.s1(wh1Var);
        j66Var.r1(tL_premium_boostsStatus, true);
        j66Var.t1(j);
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            j66Var.L2 = new zy1(this, N0, (byte) 26);
        }
        showDialog(j66Var);
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g1a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ha2 ha2Var = this.c0;
        int i = brb.i6;
        arrayList.add(new csb(ha2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.c0, 4, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.u6));
        arrayList.add(new csb(this.c0, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.v6));
        arrayList.add(new csb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        tnb tnbVar = this.V;
        if (tnbVar != null) {
            arrayList.add(new csb(tnbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        arrayList.add(new csb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = brb.d6;
        arrayList.add(new csb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.e0, 4, new Class[]{rpb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        tnb tnbVar2 = this.L;
        if (tnbVar2 != null) {
            arrayList.add(new csb(tnbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        tnb tnbVar3 = this.b0;
        if (tnbVar3 != null) {
            arrayList.add(new csb(tnbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            d41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? hm.S2(nd6.G(getMessagesController().m4.w1.f(), "ChannelTopicsForbidden", new Object[0])) : hm.S2(nd6.M0(2131752214, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        m44 m44Var = new m44(null);
        m44Var.a = j;
        m44Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        qp0 qp0Var = new qp0(this, view, (byte) 1);
        m44Var.c = z;
        m44Var.d = z2;
        m44Var.e = z3;
        m44Var.h = qp0Var;
        presentFragment(m44Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = te4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        bl3 bl3Var = new bl3(j);
        bl3Var.setCurrentAccount(i);
        bl3Var.E2 = new gg(bl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(bl3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        ye7.t1(this.currentAccount).a3(j, j2, true, false, new q92(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        op7 f = op7.f(this.currentAccount);
        int i = ye7.t5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ye7.t1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().p1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ca2(this, (byte) 2));
        }
        s0(false, true);
        mc0 mc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        mc0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().k1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().r1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ca2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.v0 != null, new ea2(this, (byte) 0), new o1(this, (byte) 17), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void o0() {
        qv3 qv3Var;
        String str;
        String str2;
        if (this.O0 || (qv3Var = this.w) == null) {
            return;
        }
        if (qv3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            hm.z3(this.w);
            return;
        }
        this.O0 = true;
        byte b = 20;
        String str3 = "";
        if (this.D0 != null) {
            TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
            setbotinfo.bot = getMessagesController().r1(this.D0);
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
            this.b = new ie(3, null, getParentActivity());
            this.b.setOnCancelListener(new gu0(this, getConnectionsManager().sendRequest(setbotinfo, new qm(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        byte b3 = 5;
        if (!de2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new da2(this, b3), null);
            return;
        }
        if (this.y0 != null && de2.T(this.x0)) {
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
            ie ieVar = new ie(3, null, getParentActivity());
            this.b = ieVar;
            ieVar.setOnCancelListener(new dt0(this, b3));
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
            ye7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.k1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new e85(messagesController, chatFull3, obj, b), 64);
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
                    if ((fragmentStack.get(i) instanceof zv1) && ((zv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        qm5 parentLayout = getParentLayout();
                        HashSet hashSet = u2c.s1;
                        ((ActionBarLayout) parentLayout).b(i, u2c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        qv3 qv3Var = this.w;
        if (qv3Var == null || !qv3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        qv3Var.k(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().m4.w1.f()) goto L44;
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
            TLRPC.User Y1 = j2 == 0 ? null : getMessagesController().Y1(Long.valueOf(j2));
            this.D0 = Y1;
            if (Y1 == null) {
                TLRPC.User j0 = nh7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList L0 = nh7.a0(this.currentAccount).L0(hashSet);
                        if (!L0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) L0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            rc0 rc0Var = this.r;
            if (chat == null) {
            }
            up5 up5Var = this.s;
            up5Var.a = this;
            up5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, op7.y1);
            getNotificationCenter().b(this, op7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.w0));
        this.x0 = N0;
        if (N0 == null) {
            TLRPC.Chat Q = nh7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = nh7.a0(this.currentAccount).F0(this.w0, de2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        rc0 rc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            rc0Var2.j(5L, this.x0.title, null, null);
            this.J0 = de2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, op7.T);
                getNotificationCenter().b(this, op7.u5);
                getNotificationCenter().b(this, op7.a5);
                getNotificationCenter().b(this, op7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, op7.T);
            getNotificationCenter().b(this, op7.u5);
            getNotificationCenter().b(this, op7.a5);
            getNotificationCenter().b(this, op7.N3);
        } else {
            rc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, op7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, op7.D3);
            }
        }
        up5 up5Var2 = this.s;
        up5Var2.a = this;
        up5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.y1);
        getNotificationCenter().b(this, op7.b1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        up5 up5Var = this.s;
        if (up5Var != null) {
            up5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, op7.T);
            getNotificationCenter().n(this, op7.u5);
            getNotificationCenter().n(this, op7.a5);
            getNotificationCenter().n(this, op7.N3);
        } else {
            getNotificationCenter().n(this, op7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, op7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.y1);
        getNotificationCenter().n(this, op7.b1);
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.o();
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
            ((wm) obj).n(null);
        }
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.r();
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
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.s();
            this.w.getEditText().requestFocus();
        }
        t0();
        hm.V2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                asb.l(editTextBoldCursor, 30, brb.G6, null);
            }
            mc0 mc0Var = this.e;
            if (mc0Var != null) {
                mc0Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        ep5 m;
        if (this.e == null || this.P0) {
            return;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.w0));
        TLRPC.User Y1 = this.C0 == 0 ? null : getMessagesController().Y1(Long.valueOf(this.C0));
        if (N0 == null && Y1 == null) {
            return;
        }
        this.D0 = Y1;
        this.x0 = N0;
        if (Y1 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.v0 = fileLocation;
                m = ep5.m(this.currentAccount, 1, Y1);
                this.e.g(Y1, this.r);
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
                Y1 = N0;
                fileLocation = fileLocation2;
                this.v0 = fileLocation;
                m = ep5.m(this.currentAccount, 1, Y1);
                this.e.g(Y1, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.c0 != null) {
            if (z || this.s.g()) {
                this.c0.o(R.drawable.msg_addphoto, nd6.M0(2131752146, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, nd6.M0(2131752145, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new q49(R.raw.camera_outline, hm.L(50.0f), hm.L(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-hm.L(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().m4.K2.f && de2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        wm m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().N0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !de2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && de2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(aec.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = wm.l(aec.t0, wm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? wm.m(aec.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, wm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = iu6.d0(aec.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            wm l = wm.l(aec.t0, wm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().m4.K2.f && de2.V(this.x0)) {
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
                this.D0 = j == 0 ? null : getMessagesController().Y1(Long.valueOf(j));
            }
            tnb tnbVar = this.o0;
            if (tnbVar != null) {
                tnbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? nd6.M0(2131754338, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            tnb tnbVar2 = this.u0;
            if (tnbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                tnbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            job jobVar = this.t0;
            if (jobVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                jobVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.s;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<b91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<b91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.s;
        if (up5Var != null && (str = up5Var.f) != null) {
            bundle.putString("path", str);
        }
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            String obj = qv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        tnb tnbVar;
        tnb tnbVar2;
        j68 j68Var;
        int v0;
        ArrayList<Integer> arrayList;
        s58 s58Var = this.M;
        if (s58Var != null) {
            TLRPC.Chat chat = this.x0;
            tnb tnbVar3 = this.O;
            boolean z = (tnbVar3 != null && tnbVar3.getVisibility() == 0) || ((tnbVar = this.R) != null && tnbVar.getVisibility() == 0) || ((de2.n0(this.x0) && de2.N(this.x0)) || ((tnbVar2 = this.N) != null && tnbVar2.getVisibility() == 0));
            Paint paint = s58Var.n;
            int i = s58Var.a;
            wqb wqbVar = s58Var.d;
            if (chat != null) {
                s58Var.w = z;
                s58Var.r = new qnb(uw3.m(chat.title, brb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hm.o());
                j68 j68Var2 = s58Var.x;
                if (j68Var2 != null) {
                    j68Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = j68.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    j68Var = new j68(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    s58Var.x = j68Var;
                } else {
                    if (de2.I(chat) >= 0) {
                        j68 c = j68.c(i, de2.I(chat));
                        c.a = hm.L(11.0f);
                        c.d();
                        j68Var = c;
                    } else {
                        j68Var = null;
                    }
                    s58Var.x = j68Var;
                }
                if (j68Var != null) {
                    j68Var.e(s58Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    s58Var.r.m(i4);
                    paint.setColor(brb.p1(0.1f, i4));
                    j68 j68Var3 = new j68(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    j68Var3.a = hm.L(11.0f);
                    j68Var3.d();
                    s58Var.y = j68Var3;
                    j68Var3.e(s58Var);
                    return;
                }
                int F = de2.F(chat);
                if (F < 7) {
                    int i5 = brb.r8[F];
                    s58Var.s = i5;
                    v0 = brb.v0(i5, wqbVar);
                } else {
                    pe7 pe7Var = ye7.t1(aec.t0).F3;
                    oe7 d = pe7Var != null ? pe7Var.d(F) : null;
                    if (d != null) {
                        s58Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = brb.r8[0];
                        s58Var.s = i6;
                        v0 = brb.v0(i6, wqbVar);
                    }
                }
                s58Var.r.m(v0);
                paint.setColor(brb.p1(0.1f, v0));
                j68 a2 = j68.a(i, F);
                a2.a = hm.L(11.0f);
                a2.d();
                s58Var.y = a2;
                a2.e(s58Var);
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
        tnb tnbVar;
        tnb tnbVar2;
        tnb tnbVar3;
        tnb tnbVar4;
        String str3;
        int i7;
        tnb tnbVar5;
        tnb tnbVar6;
        tnb tnbVar7;
        tnb tnbVar8;
        tnb tnbVar9;
        TLRPC.Chat N0;
        if (z && (N0 = getMessagesController().N0(Long.valueOf(this.w0))) != null) {
            this.x0 = N0;
        }
        boolean t0 = de2.t0(this.x0);
        job jobVar = this.Q;
        byte b = 8;
        if (jobVar != null) {
            jobVar.setVisibility((this.J != null || ((tnbVar7 = this.K) != null && tnbVar7.getVisibility() == 0) || (((tnbVar8 = this.O) != null && tnbVar8.getVisibility() == 0) || ((tnbVar9 = this.I) != null && tnbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        tnb tnbVar10 = this.Z;
        if (tnbVar10 != null) {
            tnbVar10.setVisibility(de2.T(this.x0) ? 0 : 8);
        }
        tnb tnbVar11 = this.K;
        if (tnbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                tnbVar11.setVisibility(8);
            } else {
                tnbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(nd6.M0(2131751322, "Discussion"), nd6.M0(2131751314, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.y0.linked_chat_id));
                    if (N02 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = de2.K(N02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        tnb tnbVar12 = this.K;
                        if (isEmpty) {
                            tnbVar12.u(nd6.M0(2131751322, "Discussion"), N02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            tnbVar12.u(nd6.M0(2131751322, "Discussion"), b10.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = de2.K(N02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        tnb tnbVar13 = this.K;
                        if (isEmpty2) {
                            String M02 = nd6.M0(2131748605, "LinkedChannel");
                            String str4 = N02.title;
                            tnb tnbVar14 = this.R;
                            tnbVar13.u(M02, str4, false, R.drawable.msg_channel, tnbVar14 != null && tnbVar14.getVisibility() == 0);
                        } else {
                            String M03 = nd6.M0(2131748605, "LinkedChannel");
                            String i8 = b10.i("@", K2);
                            tnb tnbVar15 = this.R;
                            tnbVar13.u(M03, i8, false, R.drawable.msg_channel, tnbVar15 != null && tnbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        tnb tnbVar16 = this.I;
        if (tnbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                tnbVar16.setVisibility(8);
            } else {
                tnbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                tnb tnbVar17 = this.I;
                if (z4) {
                    tnbVar17.q(nd6.M0(2131753922, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    tnbVar17.q(nd6.M0(2131753922, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743543;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743544;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743547;
                    }
                    M0 = nd6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743542;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743545;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743546;
                    }
                    M0 = nd6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                tnb tnbVar18 = this.J;
                if (z6) {
                    String M04 = nd6.M0(2131752210, "ChannelType");
                    tnb tnbVar19 = this.O;
                    tnbVar18.u(M04, str5, false, R.drawable.msg_channel, (tnbVar19 != null && tnbVar19.getVisibility() == 0) || ((tnbVar3 = this.K) != null && tnbVar3.getVisibility() == 0) || ((tnbVar4 = this.R) != null && tnbVar4.getVisibility() == 0));
                } else {
                    String M05 = nd6.M0(2131749114, "GroupType");
                    tnb tnbVar20 = this.O;
                    tnbVar18.u(M05, str5, false, R.drawable.msg_groups, (tnbVar20 != null && tnbVar20.getVisibility() == 0) || ((tnbVar = this.K) != null && tnbVar.getVisibility() == 0) || ((tnbVar2 = this.R) != null && tnbVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? nd6.M0(2131743552, "TypeLocationGroupEdit") : String.format(b10.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), de2.K(this.x0, false));
                tnb tnbVar21 = this.J;
                String M07 = nd6.M0(2131743553, "TypeLocationGroup");
                tnb tnbVar22 = this.O;
                tnbVar21.u(M07, M06, false, R.drawable.msg_channel, (tnbVar22 != null && tnbVar22.getVisibility() == 0) || ((tnbVar5 = this.K) != null && tnbVar5.getVisibility() == 0) || ((tnbVar6 = this.R) != null && tnbVar6.getVisibility() == 0));
            }
        }
        byte b2 = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752161;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752165;
            }
            this.O.u(nd6.M0(2131752162, "ChatHistoryShort"), nd6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                tnb tnbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(tnbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new ll(this, arrayList, b));
                    this.T0.addListener(new qx(this, z7, arrayList, b2));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(r53.h);
                    this.T0.start();
                } else {
                    tnbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                tnb tnbVar24 = this.V;
                if (tnbVar24 != null) {
                    if (tnbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, dve.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || de2.Y(this.x0)) {
                    boolean T = de2.T(this.x0);
                    tnb tnbVar25 = this.U;
                    if (T) {
                        CharSequence M08 = nd6.M0(2131752317, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        tnbVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = nd6.M0(2131752317, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        tnbVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || de2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = hh2.o0(tL_chatBannedRights) + i14;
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
                        tnb tnbVar26 = this.Y;
                        String M010 = nd6.M0(2131752271, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        tnbVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        tnb tnbVar27 = this.Y;
                        CharSequence M011 = nd6.M0(2131752395, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        tnb tnbVar28 = this.Z;
                        tnbVar27.u(M011, format, false, R.drawable.msg_user_remove, (tnbVar28 == null || tnbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    tnb tnbVar29 = this.V;
                    if (tnbVar29 != null) {
                        CharSequence M012 = nd6.M0(2131748357, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        tnb tnbVar30 = this.Z;
                        tnbVar29.u(M012, format2, false, R.drawable.msg_requests, (tnbVar30 == null || tnbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    tnb tnbVar31 = this.U;
                    String M013 = nd6.M0(2131752223, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    tnbVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    tnb tnbVar32 = this.Y;
                    CharSequence M014 = nd6.M0(2131752395, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    tnb tnbVar33 = this.Z;
                    tnbVar32.u(M014, format3, false, R.drawable.msg_user_remove, (tnbVar33 == null || tnbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                tnb tnbVar34 = this.X;
                String M015 = nd6.M0(2131752460, "ChannelAdministrators");
                boolean T2 = de2.T(this.x0);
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
                tnbVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || de2.Y(this.x0)) {
                    tnb tnbVar35 = this.U;
                    String M016 = nd6.M0(2131752317, "ChannelMembers");
                    tnb tnbVar36 = this.Z;
                    tnbVar35.o(R.drawable.msg_groups, M016, tnbVar36 != null && tnbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    tnb tnbVar37 = this.Y;
                    if (z10) {
                        String M017 = nd6.M0(2131752395, null);
                        tnb tnbVar38 = this.Z;
                        tnbVar37.o(R.drawable.msg_chats_remove, M017, tnbVar38 != null && tnbVar38.getVisibility() == 0);
                    } else {
                        tnbVar37.o(R.drawable.msg_permissions, nd6.M0(2131752271, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, nd6.M0(2131752223, "ChannelSubscribers"), true);
                    tnb tnbVar39 = this.Y;
                    String M018 = nd6.M0(2131752395, null);
                    tnb tnbVar40 = this.Z;
                    tnbVar39.o(R.drawable.msg_chats_remove, M018, tnbVar40 != null && tnbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, nd6.M0(2131752460, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(de2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !de2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                tnb tnbVar41 = this.W;
                if (i17 > 0) {
                    tnbVar41.u(nd6.M0(2131748862, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    tnbVar41.u(nd6.M0(2131748862, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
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
        bl3 bl3Var;
        sj3 sj3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof zv1) {
                    zv1 zv1Var = (zv1) fragmentStack.get(i);
                    if (zv1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(zv1Var, false);
                        zv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, zv1Var)) {
                            op7.e().j(zv1Var.ea);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new u2c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof u2c)) {
                    u2c u2cVar = (u2c) fragmentStack.get(i);
                    if (u2cVar.e() != null && u2cVar.e().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(u2cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof bl3) && (bl3Var = (bl3) fragmentStack.get(i)) != null && (sj3Var = bl3Var.H3) != null && sj3Var.c()) {
                    bl3Var.H3.a();
                }
                i++;
            }
        }
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    public final void w0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(nd6.M0(2131752954, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(nd6.M0(2131752953, null), nd6.a0(null, null, 2131752952, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull O0 = getMessagesController().O0(this.w0);
        boolean V = de2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = nd6.M0(2131746074, null);
            if (O0 == null || !O0.paid_reactions_available) {
                str = M0;
                this.P.u(nd6.M0(2131746082, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? nd6.M0(2131746074, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? nd6.M0(2131746074, null) : nd6.a0(null, null, 2131746079, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = nd6.M0(2131746081, null);
        }
        str = str2;
        this.P.u(nd6.M0(2131746082, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(nd6.M0(2131746791, null), nd6.M0(2131746781, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (N0 != null) {
            j = N0.send_paid_messages_stars;
        }
        this.L.u(nd6.M0(2131746791, null), h2b.b1(false, nd6.a0(null, null, 2131746765, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // tp5
    public final void T() {
    }
}
