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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class m92 extends e implements xo5, ap7 {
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
    public efa H;
    public boolean H0;
    public hnb I;
    public boolean I0;
    public hnb J;
    public boolean J0;
    public hnb K;
    public boolean K0;
    public hnb L;
    public TLRPC.ChatReactions L0;
    public j58 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public hnb N;
    public boolean N0;
    public hnb O;
    public boolean O0;
    public hnb P;
    public boolean P0;
    public xnb Q;
    public final ArrayList Q0;
    public hnb R;
    public final j92 R0;
    public LinearLayout S;
    public j49 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public hnb U;
    public hnb V;
    public hnb W;
    public hnb X;
    public hnb Y;
    public hnb Z;
    public yna a;
    public hnb a0;
    public hd b;
    public hnb b0;
    public UndoView c;
    public k92 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public mb0 e;
    public gpb e0;
    public b81 f;
    public hnb f0;
    public hnb g0;
    public AnimatorSet h;
    public io2 h0;
    public xnb i0;
    public hnb j0;
    public xnb k0;
    public hnb l0;
    public hnb m0;
    public RadialProgressView n;
    public hnb n0;
    public hnb o0;
    public hnb p0;
    public hnb q0;
    public final rb0 r;
    public hnb r0;
    public final yo5 s;
    public xnb s0;
    public xnb t0;
    public hnb u0;
    public TLRPC.FileLocation v0;
    public su3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public y0a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public m92(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new j92(this);
        this.r = new rb0((kqb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new yo5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new yo5((M0 == null || !fd2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder Z(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ig4 ig4Var = new ig4(10);
        ig4Var.a.setTypeface(gl.o1("fonts/num.otf"));
        ig4Var.f = pqb.w0(null, pqb.Ck, false);
        ig4Var.n = false;
        spannableStringBuilder.setSpan(ig4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String c0(TLRPC.User user) {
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

    @Override // xo5
    public final void G(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // xo5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    public final boolean a0(boolean z) {
        su3 su3Var;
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
            su3 su3Var2 = this.w;
            if ((su3Var2 != null && !this.D0.first_name.equals(su3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = sc6.M0(2131743373, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131752956, null);
                    alertDialog$Builder.j(sc6.M0(2131754201, null), new g92(this, b2));
                    alertDialog$Builder.g(sc6.M0(2131747299, null), new g92(this, b));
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
        if ((chatFull != null && fd2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((su3Var = this.w) != null && !this.x0.title.equals(su3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = sc6.M0(2131743373, "UserRestrictionsApplyChanges");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                if (this.J0) {
                    hdVar2.U = sc6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    hdVar2.U = sc6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(sc6.M0(2131754201, "ApplyTheme"), new g92(this, (byte) 2));
                alertDialog$Builder2.g(sc6.M0(2131747299, "PassportDiscard"), new g92(this, (byte) 3));
                showDialog(hdVar2);
            }
            return false;
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
    }

    public final void b0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            y57 y57Var = (y57) b00.g(1, arrayList);
            str = !TextUtils.isEmpty(y57Var.z) ? y57Var.z.toString() : !TextUtils.isEmpty(y57Var.v) ? y57Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = sc6.M0(2131742515, null);
        }
        this.f0.u(sc6.M0(2131742521, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:376:0x0449, code lost:
    
        if (fd2.y(0, r37.x0) != false) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x099f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0a0f  */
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
        final m92 m92Var;
        int i;
        int i2;
        Context context2;
        CharSequence charSequence;
        int i3;
        jrb jrbVar;
        int i4;
        CharSequence charSequence2;
        boolean z;
        CharSequence a1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final m92 m92Var2;
        float f;
        int i5;
        long j;
        long j2;
        boolean z2;
        String format;
        int i6;
        hnb hnbVar;
        hnb hnbVar2;
        int i7;
        int i8;
        hnb hnbVar3;
        hnb hnbVar4;
        hnb hnbVar5;
        hnb hnbVar6;
        TLRPC.ChatFull chatFull;
        int i9;
        int i10;
        Context context3;
        FrameLayout frameLayout;
        final m92 m92Var3;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.o();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        jy0 jy0Var = new jy0(this, context, (byte) 2);
        jy0Var.setOnTouchListener(new e02((byte) 3));
        this.fragmentView = jy0Var;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        y0a y0aVar = new y0a(context, this.x, this.resourceProvider, false);
        this.y = y0aVar;
        y0aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        jy0Var.addView(this.y, que.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(sc6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i11 = pqb.d6;
        nrb.h(i11, null, linearLayout2);
        u1Var.addView(this.d, que.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, que.o(-1, -2));
        mb0 mb0Var = new mb0((byte) 3, context, this);
        this.e = mb0Var;
        mb0Var.setRoundRadius(this.F0 ? gl.M(16.0f) : gl.M(32.0f));
        byte b2 = 4;
        if (this.D0 != null || fd2.d(this.x0)) {
            mb0 mb0Var2 = this.e;
            boolean z3 = sc6.a0;
            frameLayout2.addView(mb0Var2, que.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            b81 b81Var = new b81(this, context, paint, b2);
            this.f = b81Var;
            boolean z4 = sc6.a0;
            frameLayout2.addView(b81Var, que.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(gl.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = sc6.a0;
            frameLayout2.addView(radialProgressView2, que.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            q0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    byte b4 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j3 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i12 = chatPhoto2.dc_id;
                                        if (i12 != 0) {
                                            chatPhoto2.photo_big.dc_id = i12;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i13 = userProfilePhoto2.dc_id;
                                        if (i13 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i13;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = m92Var4.w0;
                            hnb hnbVar7 = m92Var4.I;
                            boolean z6 = hnbVar7 != null && hnbVar7.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j4;
                            ba2Var.o0 = z6;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b4);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
        } else {
            mb0 mb0Var3 = this.e;
            boolean z6 = sc6.a0;
            frameLayout2.addView(mb0Var3, que.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        su3 su3Var2 = new su3(context, jy0Var, this);
        this.w = su3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            su3Var2.setHint(sc6.L0(2131752997));
        } else if (this.J0) {
            su3Var2.setHint(sc6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            su3Var2.setHint(sc6.M0(2131749168, "GroupName"));
            r22 = false;
        }
        su3 su3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        su3Var3.setEnabled((chat != null || fd2.d(chat)) ? true : r22);
        su3 su3Var4 = this.w;
        su3Var4.setFocusable(su3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        su3 su3Var5 = this.w;
        boolean z7 = sc6.a0;
        frameLayout2.addView(su3Var5, que.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, que.o(-1, -2));
        final byte b3 = 12;
        if (this.D0 != null || fd2.d(this.x0)) {
            k92 k92Var = new k92(context);
            this.c0 = k92Var;
            nrb.Q(k92Var, pqb.L0(r22), null, nrb.M(pqb.i6));
            this.c0.g(pqb.v6, pqb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    byte b4 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i12 = chatPhoto2.dc_id;
                                        if (i12 != 0) {
                                            chatPhoto2.photo_big.dc_id = i12;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i13 = userProfilePhoto2.dc_id;
                                        if (i13 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i13;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = m92Var4.w0;
                            hnb hnbVar7 = m92Var4.I;
                            boolean z62 = hnbVar7 != null && hnbVar7.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j4;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b4);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, que.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        nrb.E(this.F, pqb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i12 = pqb.G6;
        nrb.X(editTextBoldCursor2, i12, null);
        int i13 = r22;
        this.F.setPadding(i13, i13, i13, gl.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(sc6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || fd2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ep7.d4)});
        this.F.setHint(sc6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        nrb.u(this.F, i12);
        this.F.setCursorSize(gl.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, que.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, que.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new hi1((byte) 1));
        efa efaVar = new efa(context);
        this.H = efaVar;
        u1Var.addView(efaVar, que.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, que.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                hnb hnbVar7 = new hnb(context);
                this.I = hnbVar7;
                nrb.Q(hnbVar7, pqb.L0(true), nrb.M(i11), nrb.M(pqb.i6));
                this.G.addView(this.I, que.o(-1, -2));
                final byte b4 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        byte b42 = 4;
                        io5 io5Var = null;
                        m92 m92Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", m92Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                kg2 kg2Var = new kg2(bundle);
                                kg2Var.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var);
                                break;
                            case 1:
                                j92 j92Var = m92Var4.R0;
                                long j32 = m92Var4.C0;
                                if (!m92Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, m92Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i122 = chatPhoto2.dc_id;
                                            if (i122 != 0) {
                                                chatPhoto2.photo_big.dc_id = i122;
                                            }
                                            TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, m92Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i132 = userProfilePhoto2.dc_id;
                                            if (i132 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i132;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", m92Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                kg2 kg2Var2 = new kg2(bundle2);
                                kg2Var2.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var2);
                                break;
                            case 3:
                                m92Var4.presentFragment(new qu0(m92Var4.w0));
                                break;
                            case 4:
                                m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                break;
                            case 5:
                                m92Var4.presentFragment(new yf1(m92Var4.x0));
                                break;
                            case 6:
                                m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", m92Var4.C0);
                                m92Var4.presentFragment(new xe1(bundle3));
                                break;
                            case 8:
                                m92Var4.presentFragment(new bc(m92Var4.C0));
                                break;
                            case 9:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                break;
                            case 10:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                break;
                            case 11:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                break;
                            case 12:
                                m92Var4.l0();
                                break;
                            case 13:
                                m92Var4.g0();
                                break;
                            case 14:
                                m92 m92Var5 = this.b;
                                ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(m92Var4)) {
                                    yd6 yd6Var = new yd6(4);
                                    yd6Var.m0 = -m92Var4.w0;
                                    TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                    m92Var4.presentFragment(yd6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = m92Var4.w0;
                                hnb hnbVar72 = m92Var4.I;
                                boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.N = new ArrayList();
                                ba2Var.O = new ArrayList();
                                ba2Var.Q = new ArrayList();
                                ba2Var.d0 = true;
                                ba2Var.g0 = new ArrayList();
                                ba2Var.p0 = new HashMap();
                                ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                ba2Var.t0 = false;
                                ba2Var.a0 = j4;
                                ba2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                ba2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ba2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ba2Var.b0(false);
                                    }
                                }
                                m92Var4.presentFragment(ba2Var);
                                break;
                            case 17:
                                long j5 = m92Var4.w0;
                                ua2 ua2Var = new ua2(null);
                                ua2Var.w = new ArrayList();
                                ua2Var.P = false;
                                ua2Var.Q = false;
                                ua2Var.F = j5;
                                TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                ua2Var.f = M02;
                                ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                ua2Var.h = m92Var4.y0;
                                m92Var4.presentFragment(ua2Var);
                                break;
                            case 18:
                                kl8 kl8Var = new kl8(m92Var4.w0);
                                kl8Var.s = new g92(m92Var4, b42);
                                m92Var4.presentFragment(kl8Var);
                                break;
                            case 19:
                                m92Var4.d0();
                                break;
                            case 20:
                                bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                bd5Var.c = m92Var4.M0;
                                bd5Var.m0 = m92Var4;
                                m92Var4.presentFragment(bd5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", m92Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                kg2 kg2Var3 = new kg2(bundle4);
                                kg2Var3.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var3);
                                break;
                            case 22:
                                hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                m92Var4.presentFragment(hl6Var);
                                break;
                            case 23:
                                if (!fd2.V(m92Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", m92Var4.w0);
                                    md2 md2Var = new md2(bundle5);
                                    TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                    md2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (md2Var.a == null) {
                                            md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                        }
                                        md2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            md2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            md2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            md2Var.w = (byte) 1;
                                        }
                                    }
                                    m92Var4.presentFragment(md2Var);
                                    break;
                                } else {
                                    m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = uv6.j(9, "chatMode");
                                j6.putLong("chat_id", m92Var4.w0);
                                j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                m92Var4.presentFragment(new cv1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                hnb hnbVar8 = new hnb(context);
                this.J = hnbVar8;
                nrb.Q(hnbVar8, pqb.L0(true), nrb.M(i11), nrb.M(pqb.i6));
                this.G.addView(this.J, que.o(-1, -2));
                final byte b5 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        byte b42 = 4;
                        io5 io5Var = null;
                        m92 m92Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", m92Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                kg2 kg2Var = new kg2(bundle);
                                kg2Var.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var);
                                break;
                            case 1:
                                j92 j92Var = m92Var4.R0;
                                long j32 = m92Var4.C0;
                                if (!m92Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, m92Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i122 = chatPhoto2.dc_id;
                                            if (i122 != 0) {
                                                chatPhoto2.photo_big.dc_id = i122;
                                            }
                                            TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, m92Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i132 = userProfilePhoto2.dc_id;
                                            if (i132 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i132;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", m92Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                kg2 kg2Var2 = new kg2(bundle2);
                                kg2Var2.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var2);
                                break;
                            case 3:
                                m92Var4.presentFragment(new qu0(m92Var4.w0));
                                break;
                            case 4:
                                m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                break;
                            case 5:
                                m92Var4.presentFragment(new yf1(m92Var4.x0));
                                break;
                            case 6:
                                m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", m92Var4.C0);
                                m92Var4.presentFragment(new xe1(bundle3));
                                break;
                            case 8:
                                m92Var4.presentFragment(new bc(m92Var4.C0));
                                break;
                            case 9:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                break;
                            case 10:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                break;
                            case 11:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                break;
                            case 12:
                                m92Var4.l0();
                                break;
                            case 13:
                                m92Var4.g0();
                                break;
                            case 14:
                                m92 m92Var5 = this.b;
                                ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(m92Var4)) {
                                    yd6 yd6Var = new yd6(4);
                                    yd6Var.m0 = -m92Var4.w0;
                                    TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                    m92Var4.presentFragment(yd6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = m92Var4.w0;
                                hnb hnbVar72 = m92Var4.I;
                                boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.N = new ArrayList();
                                ba2Var.O = new ArrayList();
                                ba2Var.Q = new ArrayList();
                                ba2Var.d0 = true;
                                ba2Var.g0 = new ArrayList();
                                ba2Var.p0 = new HashMap();
                                ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                ba2Var.t0 = false;
                                ba2Var.a0 = j4;
                                ba2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                ba2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ba2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ba2Var.b0(false);
                                    }
                                }
                                m92Var4.presentFragment(ba2Var);
                                break;
                            case 17:
                                long j5 = m92Var4.w0;
                                ua2 ua2Var = new ua2(null);
                                ua2Var.w = new ArrayList();
                                ua2Var.P = false;
                                ua2Var.Q = false;
                                ua2Var.F = j5;
                                TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                ua2Var.f = M02;
                                ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                ua2Var.h = m92Var4.y0;
                                m92Var4.presentFragment(ua2Var);
                                break;
                            case 18:
                                kl8 kl8Var = new kl8(m92Var4.w0);
                                kl8Var.s = new g92(m92Var4, b42);
                                m92Var4.presentFragment(kl8Var);
                                break;
                            case 19:
                                m92Var4.d0();
                                break;
                            case 20:
                                bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                bd5Var.c = m92Var4.M0;
                                bd5Var.m0 = m92Var4;
                                m92Var4.presentFragment(bd5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", m92Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                kg2 kg2Var3 = new kg2(bundle4);
                                kg2Var3.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var3);
                                break;
                            case 22:
                                hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                m92Var4.presentFragment(hl6Var);
                                break;
                            case 23:
                                if (!fd2.V(m92Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", m92Var4.w0);
                                    md2 md2Var = new md2(bundle5);
                                    TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                    md2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (md2Var.a == null) {
                                            md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                        }
                                        md2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            md2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            md2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            md2Var.w = (byte) 1;
                                        }
                                    }
                                    m92Var4.presentFragment(md2Var);
                                    break;
                                } else {
                                    m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = uv6.j(9, "chatMode");
                                j6.putLong("chat_id", m92Var4.w0);
                                j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                m92Var4.presentFragment(new cv1(j6));
                                break;
                        }
                    }
                });
            }
            if (fd2.T(this.x0)) {
                if (this.J0 && fd2.y(1, this.x0)) {
                    charSequence = "";
                } else if (!this.J0) {
                    charSequence = "";
                }
                hnb hnbVar9 = new hnb(context);
                this.K = hnbVar9;
                nrb.Q(hnbVar9, pqb.L0(true), nrb.M(i11), nrb.M(pqb.i6));
                this.G.addView(this.K, que.o(-1, -2));
                final byte b6 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        byte b42 = 4;
                        io5 io5Var = null;
                        m92 m92Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", m92Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                kg2 kg2Var = new kg2(bundle);
                                kg2Var.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var);
                                break;
                            case 1:
                                j92 j92Var = m92Var4.R0;
                                long j32 = m92Var4.C0;
                                if (!m92Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, m92Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i122 = chatPhoto2.dc_id;
                                            if (i122 != 0) {
                                                chatPhoto2.photo_big.dc_id = i122;
                                            }
                                            TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.q0().T1(null, m92Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i132 = userProfilePhoto2.dc_id;
                                            if (i132 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i132;
                                            }
                                            PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", m92Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                kg2 kg2Var2 = new kg2(bundle2);
                                kg2Var2.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var2);
                                break;
                            case 3:
                                m92Var4.presentFragment(new qu0(m92Var4.w0));
                                break;
                            case 4:
                                m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                break;
                            case 5:
                                m92Var4.presentFragment(new yf1(m92Var4.x0));
                                break;
                            case 6:
                                m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", m92Var4.C0);
                                m92Var4.presentFragment(new xe1(bundle3));
                                break;
                            case 8:
                                m92Var4.presentFragment(new bc(m92Var4.C0));
                                break;
                            case 9:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                break;
                            case 10:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                break;
                            case 11:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                break;
                            case 12:
                                m92Var4.l0();
                                break;
                            case 13:
                                m92Var4.g0();
                                break;
                            case 14:
                                m92 m92Var5 = this.b;
                                ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                break;
                            case 15:
                                if (gl.I1(m92Var4)) {
                                    yd6 yd6Var = new yd6(4);
                                    yd6Var.m0 = -m92Var4.w0;
                                    TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                    m92Var4.presentFragment(yd6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = m92Var4.w0;
                                hnb hnbVar72 = m92Var4.I;
                                boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.N = new ArrayList();
                                ba2Var.O = new ArrayList();
                                ba2Var.Q = new ArrayList();
                                ba2Var.d0 = true;
                                ba2Var.g0 = new ArrayList();
                                ba2Var.p0 = new HashMap();
                                ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                ba2Var.t0 = false;
                                ba2Var.a0 = j4;
                                ba2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                ba2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ba2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ba2Var.b0(false);
                                    }
                                }
                                m92Var4.presentFragment(ba2Var);
                                break;
                            case 17:
                                long j5 = m92Var4.w0;
                                ua2 ua2Var = new ua2(null);
                                ua2Var.w = new ArrayList();
                                ua2Var.P = false;
                                ua2Var.Q = false;
                                ua2Var.F = j5;
                                TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                ua2Var.f = M02;
                                ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                ua2Var.h = m92Var4.y0;
                                m92Var4.presentFragment(ua2Var);
                                break;
                            case 18:
                                kl8 kl8Var = new kl8(m92Var4.w0);
                                kl8Var.s = new g92(m92Var4, b42);
                                m92Var4.presentFragment(kl8Var);
                                break;
                            case 19:
                                m92Var4.d0();
                                break;
                            case 20:
                                bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                bd5Var.c = m92Var4.M0;
                                bd5Var.m0 = m92Var4;
                                m92Var4.presentFragment(bd5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", m92Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                kg2 kg2Var3 = new kg2(bundle4);
                                kg2Var3.A0(m92Var4.y0);
                                m92Var4.presentFragment(kg2Var3);
                                break;
                            case 22:
                                hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                m92Var4.presentFragment(hl6Var);
                                break;
                            case 23:
                                if (!fd2.V(m92Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", m92Var4.w0);
                                    md2 md2Var = new md2(bundle5);
                                    TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                    md2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (md2Var.a == null) {
                                            md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                        }
                                        md2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            md2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            md2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            md2Var.w = (byte) 1;
                                        }
                                    }
                                    m92Var4.presentFragment(md2Var);
                                    break;
                                } else {
                                    m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = uv6.j(9, "chatMode");
                                j6.putLong("chat_id", m92Var4.w0);
                                j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                m92Var4.presentFragment(new cv1(j6));
                                break;
                        }
                    }
                });
                if (!fd2.V(this.x0) && this.J0 && fd2.y(1, this.x0)) {
                    hnb hnbVar10 = new hnb(context);
                    this.L = hnbVar10;
                    nrb.Q(hnbVar10, pqb.L0(true), nrb.M(i11), nrb.M(pqb.i6));
                    this.L.s(sc6.L0(2131746815), charSequence, R.drawable.msg_markunread, true);
                    i9 = -1;
                    this.G.addView(this.L, que.o(-1, -2));
                    final byte b7 = 18;
                    this.L.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b7;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j4 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j4;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                } else {
                    i9 = -1;
                }
                if (fd2.V(this.x0) || !fd2.d(this.x0)) {
                    i = i11;
                    i10 = -2;
                } else {
                    i = i11;
                    i10 = -2;
                    j58 j58Var = new j58(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                    this.M = j58Var;
                    nrb.Q(j58Var, pqb.L0(true), nrb.M(i), nrb.M(pqb.i6));
                    this.G.addView(this.M, que.o(i9, -2));
                    final byte b8 = 19;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b8;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j4 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j4;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                }
                if (fd2.V(this.x0) || fd2.Y(this.x0)) {
                    context3 = context;
                    i2 = i10;
                    frameLayout = frameLayout2;
                    m92Var3 = this;
                } else {
                    long j4 = -this.x0.id;
                    hnb hnbVar11 = new hnb(23, this.resourceProvider, context, false, true);
                    context3 = context;
                    this.N = hnbVar11;
                    nrb.Q(hnbVar11, pqb.L0(true), nrb.M(i), nrb.M(pqb.i6));
                    this.N.n(R.drawable.msg_translate, sc6.L0(2131752424), this.x0.autotranslation);
                    final byte b9 = 0;
                    getMessagesController().G0().a(j4, new gfc(this) { // from class: e92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = this;
                        }

                        @Override // gfc
                        public final void a(Object obj) {
                            byte b10 = b9;
                            m92 m92Var4 = this.b;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                            switch (b10) {
                                case 0:
                                    if (tL_premium_boostsStatus != null) {
                                        m92Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < m92Var4.getMessagesController().l4.c2.f() ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                    break;
                                default:
                                    m92Var4.M0 = tL_premium_boostsStatus;
                                    break;
                            }
                        }
                    });
                    this.G.addView(this.N, que.o(-1, -2));
                    i2 = -2;
                    frameLayout = frameLayout2;
                    m92Var3 = this;
                    this.N.setOnClickListener(new cg(this, new boolean[]{false}, j4, (byte) 2));
                }
                if (!m92Var3.J0 && fd2.w(2, m92Var3.x0) && (fd2.T(m92Var3.x0) || m92Var3.x0.creator)) {
                    hnb hnbVar12 = new hnb(context3);
                    m92Var3.O = hnbVar12;
                    nrb.Q(hnbVar12, pqb.L0(true), nrb.M(i), nrb.M(pqb.i6));
                    m92Var3.G.addView(m92Var3.O, que.o(-1, i2));
                    m92Var3.O.setOnClickListener(new ub1((Object) m92Var3, (Object) context3, (byte) 15));
                }
                if (fd2.n0(m92Var3.x0) || !fd2.N(m92Var3.x0) || fd2.Y(m92Var3.x0)) {
                    m92Var = m92Var3;
                } else {
                    final byte b10 = 1;
                    ce7.s1(m92Var3.currentAccount).G0().a(-m92Var3.x0.id, new gfc(m92Var3) { // from class: e92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var3;
                        }

                        @Override // gfc
                        public final void a(Object obj) {
                            byte b102 = b10;
                            m92 m92Var4 = this.b;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                            switch (b102) {
                                case 0:
                                    if (tL_premium_boostsStatus != null) {
                                        m92Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < m92Var4.getMessagesController().l4.c2.f() ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                    break;
                                default:
                                    m92Var4.M0 = tL_premium_boostsStatus;
                                    break;
                            }
                        }
                    });
                    Context context4 = context3;
                    m92Var = this;
                    j58 j58Var2 = new j58(m92Var3.currentAccount, -m92Var3.x0.id, getResourceProvider(), context4);
                    m92Var.M = j58Var2;
                    nrb.Q(j58Var2, pqb.L0(true), nrb.M(i), nrb.M(pqb.i6));
                    m92Var.G.addView(m92Var.M, que.o(-1, i2));
                    final byte b11 = 20;
                    m92Var.M.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b11;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                }
                if (m92Var.J0 && m92Var.x0.creator) {
                    hnb hnbVar13 = new hnb(23, null, context, false, true);
                    context2 = context;
                    m92Var.R = hnbVar13;
                    nrb.Q(hnbVar13, pqb.L0(true), nrb.M(i), nrb.M(pqb.i6));
                    m92Var.R.n(R.drawable.msg_topics, sc6.L0(2131752239), m92Var.F0);
                    m92Var.R.getCheckBox().setIcon(m92Var.G0 ? 0 : R.drawable.permission_locked);
                    m92Var.G.addView(m92Var.R, que.c(-2.0f, -1));
                    m92Var.R.setOnClickListener(new ub1((Object) m92Var, (Object) frameLayout, (byte) 16));
                } else {
                    context2 = context;
                }
                m92Var.r0();
            }
            charSequence = "";
            if (!fd2.V(this.x0)) {
            }
            i9 = -1;
            if (fd2.V(this.x0)) {
            }
            i = i11;
            i10 = -2;
            if (fd2.V(this.x0)) {
            }
            context3 = context;
            i2 = i10;
            frameLayout = frameLayout2;
            m92Var3 = this;
            if (!m92Var3.J0) {
                hnb hnbVar122 = new hnb(context3);
                m92Var3.O = hnbVar122;
                nrb.Q(hnbVar122, pqb.L0(true), nrb.M(i), nrb.M(pqb.i6));
                m92Var3.G.addView(m92Var3.O, que.o(-1, i2));
                m92Var3.O.setOnClickListener(new ub1((Object) m92Var3, (Object) context3, (byte) 15));
            }
            if (fd2.n0(m92Var3.x0)) {
            }
            m92Var = m92Var3;
            if (m92Var.J0) {
            }
            context2 = context;
            m92Var.r0();
        } else {
            m92Var = this;
            i = i11;
            i2 = -2;
            context2 = context;
            charSequence = "";
        }
        m92Var.simpleActionBar.v();
        if (m92Var.D0 != null || fd2.d(m92Var.x0) || m92Var.O != null) {
            m92Var.a = m92Var.simpleActionBar.u(sc6.L0(2131745666));
        }
        if (m92Var.I == null && m92Var.O == null && m92Var.J == null && m92Var.K == null && m92Var.R == null) {
            i3 = -1;
        } else {
            xnb xnbVar = new xnb(12, m92Var.resourceProvider, context2);
            m92Var.Q = xnbVar;
            if (m92Var.R != null) {
                xnbVar.setText(sc6.L0(2131750540));
            } else {
                xnbVar.setFixedSize(12);
            }
            i3 = -1;
            u1Var.addView(m92Var.Q, que.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        m92Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(m92Var.S, que.o(i3, i2));
        final byte b12 = 8;
        if (m92Var.x0 != null) {
            hnb hnbVar14 = new hnb(context2);
            m92Var.Y = hnbVar14;
            hf0 L0 = pqb.L0(false);
            int i14 = pqb.i6;
            jrbVar = null;
            nrb.Q(hnbVar14, L0, null, nrb.M(i14));
            hnb hnbVar15 = m92Var.Y;
            if (!fd2.T(m92Var.x0)) {
                TLRPC.Chat chat3 = m92Var.x0;
                if (!chat3.creator && (!fd2.N(chat3) || !fd2.d(m92Var.x0))) {
                    i6 = 8;
                    hnbVar15.setVisibility(i6);
                    final byte b13 = 21;
                    m92Var.Y.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    hnb hnbVar16 = new hnb(context2);
                    m92Var.W = hnbVar16;
                    nrb.Q(hnbVar16, pqb.L0(false), null, nrb.M(i14));
                    final byte b14 = 22;
                    m92Var.W.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    hnb hnbVar17 = new hnb(context2);
                    m92Var.P = hnbVar17;
                    nrb.Q(hnbVar17, pqb.L0(false), null, nrb.M(i14));
                    final byte b15 = 23;
                    m92Var.P.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    if (fd2.y(28, m92Var.x0)) {
                        hnb hnbVar18 = new hnb(context2);
                        m92Var.f0 = hnbVar18;
                        nrb.Q(hnbVar18, pqb.L0(false), null, nrb.M(i14));
                        final byte b16 = 24;
                        m92Var.f0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                            public final /* synthetic */ m92 b;

                            {
                                this.b = m92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b16;
                                byte b42 = 4;
                                io5 io5Var = null;
                                m92 m92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", m92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        kg2 kg2Var = new kg2(bundle);
                                        kg2Var.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var);
                                        break;
                                    case 1:
                                        j92 j92Var = m92Var4.R0;
                                        long j32 = m92Var4.C0;
                                        if (!m92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", m92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        kg2 kg2Var2 = new kg2(bundle2);
                                        kg2Var2.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var2);
                                        break;
                                    case 3:
                                        m92Var4.presentFragment(new qu0(m92Var4.w0));
                                        break;
                                    case 4:
                                        m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                        break;
                                    case 5:
                                        m92Var4.presentFragment(new yf1(m92Var4.x0));
                                        break;
                                    case 6:
                                        m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", m92Var4.C0);
                                        m92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        m92Var4.presentFragment(new bc(m92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                        break;
                                    case 12:
                                        m92Var4.l0();
                                        break;
                                    case 13:
                                        m92Var4.g0();
                                        break;
                                    case 14:
                                        m92 m92Var5 = this.b;
                                        ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(m92Var4)) {
                                            yd6 yd6Var = new yd6(4);
                                            yd6Var.m0 = -m92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                            m92Var4.presentFragment(yd6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = m92Var4.w0;
                                        hnb hnbVar72 = m92Var4.I;
                                        boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.N = new ArrayList();
                                        ba2Var.O = new ArrayList();
                                        ba2Var.Q = new ArrayList();
                                        ba2Var.d0 = true;
                                        ba2Var.g0 = new ArrayList();
                                        ba2Var.p0 = new HashMap();
                                        ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                        ba2Var.t0 = false;
                                        ba2Var.a0 = j42;
                                        ba2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                        ba2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ba2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ba2Var.b0(false);
                                            }
                                        }
                                        m92Var4.presentFragment(ba2Var);
                                        break;
                                    case 17:
                                        long j5 = m92Var4.w0;
                                        ua2 ua2Var = new ua2(null);
                                        ua2Var.w = new ArrayList();
                                        ua2Var.P = false;
                                        ua2Var.Q = false;
                                        ua2Var.F = j5;
                                        TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                        ua2Var.f = M02;
                                        ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                        ua2Var.h = m92Var4.y0;
                                        m92Var4.presentFragment(ua2Var);
                                        break;
                                    case 18:
                                        kl8 kl8Var = new kl8(m92Var4.w0);
                                        kl8Var.s = new g92(m92Var4, b42);
                                        m92Var4.presentFragment(kl8Var);
                                        break;
                                    case 19:
                                        m92Var4.d0();
                                        break;
                                    case 20:
                                        bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                        bd5Var.c = m92Var4.M0;
                                        bd5Var.m0 = m92Var4;
                                        m92Var4.presentFragment(bd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", m92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                        kg2 kg2Var3 = new kg2(bundle4);
                                        kg2Var3.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var3);
                                        break;
                                    case 22:
                                        hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                        hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                        m92Var4.presentFragment(hl6Var);
                                        break;
                                    case 23:
                                        if (!fd2.V(m92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", m92Var4.w0);
                                            md2 md2Var = new md2(bundle5);
                                            TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                            md2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (md2Var.a == null) {
                                                    md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                                }
                                                md2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    md2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    md2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    md2Var.w = (byte) 1;
                                                }
                                            }
                                            m92Var4.presentFragment(md2Var);
                                            break;
                                        } else {
                                            m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", m92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                        m92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                        m92Var.b0();
                    }
                    hnb hnbVar19 = new hnb(context2);
                    m92Var.X = hnbVar19;
                    final byte b17 = 0;
                    nrb.Q(hnbVar19, pqb.L0(false), null, nrb.M(i14));
                    m92Var.X.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    hnb hnbVar20 = new hnb(context2);
                    m92Var.U = hnbVar20;
                    nrb.Q(hnbVar20, pqb.L0(false), null, nrb.M(i14));
                    final byte b18 = 2;
                    m92Var.U.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b18;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    if (!fd2.V(m92Var.x0)) {
                        hnb hnbVar21 = new hnb(context2);
                        m92Var.V = hnbVar21;
                        nrb.Q(hnbVar21, pqb.L0(false), null, nrb.M(i14));
                        final byte b19 = 3;
                        m92Var.V.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                            public final /* synthetic */ m92 b;

                            {
                                this.b = m92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b19;
                                byte b42 = 4;
                                io5 io5Var = null;
                                m92 m92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", m92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        kg2 kg2Var = new kg2(bundle);
                                        kg2Var.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var);
                                        break;
                                    case 1:
                                        j92 j92Var = m92Var4.R0;
                                        long j32 = m92Var4.C0;
                                        if (!m92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", m92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        kg2 kg2Var2 = new kg2(bundle2);
                                        kg2Var2.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var2);
                                        break;
                                    case 3:
                                        m92Var4.presentFragment(new qu0(m92Var4.w0));
                                        break;
                                    case 4:
                                        m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                        break;
                                    case 5:
                                        m92Var4.presentFragment(new yf1(m92Var4.x0));
                                        break;
                                    case 6:
                                        m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", m92Var4.C0);
                                        m92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        m92Var4.presentFragment(new bc(m92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                        break;
                                    case 12:
                                        m92Var4.l0();
                                        break;
                                    case 13:
                                        m92Var4.g0();
                                        break;
                                    case 14:
                                        m92 m92Var5 = this.b;
                                        ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(m92Var4)) {
                                            yd6 yd6Var = new yd6(4);
                                            yd6Var.m0 = -m92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                            m92Var4.presentFragment(yd6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = m92Var4.w0;
                                        hnb hnbVar72 = m92Var4.I;
                                        boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.N = new ArrayList();
                                        ba2Var.O = new ArrayList();
                                        ba2Var.Q = new ArrayList();
                                        ba2Var.d0 = true;
                                        ba2Var.g0 = new ArrayList();
                                        ba2Var.p0 = new HashMap();
                                        ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                        ba2Var.t0 = false;
                                        ba2Var.a0 = j42;
                                        ba2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                        ba2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ba2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ba2Var.b0(false);
                                            }
                                        }
                                        m92Var4.presentFragment(ba2Var);
                                        break;
                                    case 17:
                                        long j5 = m92Var4.w0;
                                        ua2 ua2Var = new ua2(null);
                                        ua2Var.w = new ArrayList();
                                        ua2Var.P = false;
                                        ua2Var.Q = false;
                                        ua2Var.F = j5;
                                        TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                        ua2Var.f = M02;
                                        ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                        ua2Var.h = m92Var4.y0;
                                        m92Var4.presentFragment(ua2Var);
                                        break;
                                    case 18:
                                        kl8 kl8Var = new kl8(m92Var4.w0);
                                        kl8Var.s = new g92(m92Var4, b42);
                                        m92Var4.presentFragment(kl8Var);
                                        break;
                                    case 19:
                                        m92Var4.d0();
                                        break;
                                    case 20:
                                        bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                        bd5Var.c = m92Var4.M0;
                                        bd5Var.m0 = m92Var4;
                                        m92Var4.presentFragment(bd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", m92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                        kg2 kg2Var3 = new kg2(bundle4);
                                        kg2Var3.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var3);
                                        break;
                                    case 22:
                                        hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                        hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                        m92Var4.presentFragment(hl6Var);
                                        break;
                                    case 23:
                                        if (!fd2.V(m92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", m92Var4.w0);
                                            md2 md2Var = new md2(bundle5);
                                            TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                            md2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (md2Var.a == null) {
                                                    md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                                }
                                                md2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    md2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    md2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    md2Var.w = (byte) 1;
                                                }
                                            }
                                            m92Var4.presentFragment(md2Var);
                                            break;
                                        } else {
                                            m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", m92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                        m92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    hnb hnbVar22 = new hnb(context2);
                    m92Var.a0 = hnbVar22;
                    hnbVar22.o(R.drawable.menu_feature_premium, Z(sc6.L0(2131752438)), false);
                    nrb.Q(m92Var.a0, pqb.L0(false), null, nrb.M(i14));
                    final byte b20 = 4;
                    m92Var.a0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                        public final /* synthetic */ m92 b;

                        {
                            this.b = m92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b20;
                            byte b42 = 4;
                            io5 io5Var = null;
                            m92 m92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", m92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    kg2 kg2Var = new kg2(bundle);
                                    kg2Var.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var);
                                    break;
                                case 1:
                                    j92 j92Var = m92Var4.R0;
                                    long j32 = m92Var4.C0;
                                    if (!m92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.q0().T1(null, m92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", m92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    kg2 kg2Var2 = new kg2(bundle2);
                                    kg2Var2.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var2);
                                    break;
                                case 3:
                                    m92Var4.presentFragment(new qu0(m92Var4.w0));
                                    break;
                                case 4:
                                    m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                    break;
                                case 5:
                                    m92Var4.presentFragment(new yf1(m92Var4.x0));
                                    break;
                                case 6:
                                    m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", m92Var4.C0);
                                    m92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    m92Var4.presentFragment(new bc(m92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                    break;
                                case 12:
                                    m92Var4.l0();
                                    break;
                                case 13:
                                    m92Var4.g0();
                                    break;
                                case 14:
                                    m92 m92Var5 = this.b;
                                    ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (gl.I1(m92Var4)) {
                                        yd6 yd6Var = new yd6(4);
                                        yd6Var.m0 = -m92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                        m92Var4.presentFragment(yd6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = m92Var4.w0;
                                    hnb hnbVar72 = m92Var4.I;
                                    boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.N = new ArrayList();
                                    ba2Var.O = new ArrayList();
                                    ba2Var.Q = new ArrayList();
                                    ba2Var.d0 = true;
                                    ba2Var.g0 = new ArrayList();
                                    ba2Var.p0 = new HashMap();
                                    ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                    ba2Var.t0 = false;
                                    ba2Var.a0 = j42;
                                    ba2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                    ba2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ba2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ba2Var.b0(false);
                                        }
                                    }
                                    m92Var4.presentFragment(ba2Var);
                                    break;
                                case 17:
                                    long j5 = m92Var4.w0;
                                    ua2 ua2Var = new ua2(null);
                                    ua2Var.w = new ArrayList();
                                    ua2Var.P = false;
                                    ua2Var.Q = false;
                                    ua2Var.F = j5;
                                    TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                    ua2Var.f = M02;
                                    ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                    ua2Var.h = m92Var4.y0;
                                    m92Var4.presentFragment(ua2Var);
                                    break;
                                case 18:
                                    kl8 kl8Var = new kl8(m92Var4.w0);
                                    kl8Var.s = new g92(m92Var4, b42);
                                    m92Var4.presentFragment(kl8Var);
                                    break;
                                case 19:
                                    m92Var4.d0();
                                    break;
                                case 20:
                                    bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                    bd5Var.c = m92Var4.M0;
                                    bd5Var.m0 = m92Var4;
                                    m92Var4.presentFragment(bd5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", m92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                    kg2 kg2Var3 = new kg2(bundle4);
                                    kg2Var3.A0(m92Var4.y0);
                                    m92Var4.presentFragment(kg2Var3);
                                    break;
                                case 22:
                                    hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                    hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                    m92Var4.presentFragment(hl6Var);
                                    break;
                                case 23:
                                    if (!fd2.V(m92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", m92Var4.w0);
                                        md2 md2Var = new md2(bundle5);
                                        TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                        md2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (md2Var.a == null) {
                                                md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                            }
                                            md2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                md2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                md2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                md2Var.w = (byte) 1;
                                            }
                                        }
                                        m92Var4.presentFragment(md2Var);
                                        break;
                                    } else {
                                        m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", m92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                    m92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    m92Var.a0.setVisibility(8);
                    if (!fd2.T(m92Var.x0) || m92Var.x0.gigagroup) {
                        hnb hnbVar23 = new hnb(context2);
                        m92Var.Z = hnbVar23;
                        hnbVar23.o(R.drawable.msg_log, sc6.L0(2131751036), false);
                        nrb.Q(m92Var.Z, pqb.L0(false), null, nrb.M(i14));
                        final byte b21 = 5;
                        m92Var.Z.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                            public final /* synthetic */ m92 b;

                            {
                                this.b = m92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                byte b42 = 4;
                                io5 io5Var = null;
                                m92 m92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", m92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        kg2 kg2Var = new kg2(bundle);
                                        kg2Var.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var);
                                        break;
                                    case 1:
                                        j92 j92Var = m92Var4.R0;
                                        long j32 = m92Var4.C0;
                                        if (!m92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", m92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        kg2 kg2Var2 = new kg2(bundle2);
                                        kg2Var2.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var2);
                                        break;
                                    case 3:
                                        m92Var4.presentFragment(new qu0(m92Var4.w0));
                                        break;
                                    case 4:
                                        m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                        break;
                                    case 5:
                                        m92Var4.presentFragment(new yf1(m92Var4.x0));
                                        break;
                                    case 6:
                                        m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", m92Var4.C0);
                                        m92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        m92Var4.presentFragment(new bc(m92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                        break;
                                    case 12:
                                        m92Var4.l0();
                                        break;
                                    case 13:
                                        m92Var4.g0();
                                        break;
                                    case 14:
                                        m92 m92Var5 = this.b;
                                        ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(m92Var4)) {
                                            yd6 yd6Var = new yd6(4);
                                            yd6Var.m0 = -m92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                            m92Var4.presentFragment(yd6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = m92Var4.w0;
                                        hnb hnbVar72 = m92Var4.I;
                                        boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.N = new ArrayList();
                                        ba2Var.O = new ArrayList();
                                        ba2Var.Q = new ArrayList();
                                        ba2Var.d0 = true;
                                        ba2Var.g0 = new ArrayList();
                                        ba2Var.p0 = new HashMap();
                                        ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                        ba2Var.t0 = false;
                                        ba2Var.a0 = j42;
                                        ba2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                        ba2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ba2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ba2Var.b0(false);
                                            }
                                        }
                                        m92Var4.presentFragment(ba2Var);
                                        break;
                                    case 17:
                                        long j5 = m92Var4.w0;
                                        ua2 ua2Var = new ua2(null);
                                        ua2Var.w = new ArrayList();
                                        ua2Var.P = false;
                                        ua2Var.Q = false;
                                        ua2Var.F = j5;
                                        TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                        ua2Var.f = M02;
                                        ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                        ua2Var.h = m92Var4.y0;
                                        m92Var4.presentFragment(ua2Var);
                                        break;
                                    case 18:
                                        kl8 kl8Var = new kl8(m92Var4.w0);
                                        kl8Var.s = new g92(m92Var4, b42);
                                        m92Var4.presentFragment(kl8Var);
                                        break;
                                    case 19:
                                        m92Var4.d0();
                                        break;
                                    case 20:
                                        bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                        bd5Var.c = m92Var4.M0;
                                        bd5Var.m0 = m92Var4;
                                        m92Var4.presentFragment(bd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", m92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                        kg2 kg2Var3 = new kg2(bundle4);
                                        kg2Var3.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var3);
                                        break;
                                    case 22:
                                        hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                        hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                        m92Var4.presentFragment(hl6Var);
                                        break;
                                    case 23:
                                        if (!fd2.V(m92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", m92Var4.w0);
                                            md2 md2Var = new md2(bundle5);
                                            TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                            md2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (md2Var.a == null) {
                                                    md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                                }
                                                md2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    md2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    md2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    md2Var.w = (byte) 1;
                                                }
                                            }
                                            m92Var4.presentFragment(md2Var);
                                            break;
                                        } else {
                                            m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", m92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                        m92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (fd2.R(m92Var.x0)) {
                        hnb hnbVar24 = new hnb(context2);
                        m92Var.b0 = hnbVar24;
                        hnbVar24.o(R.drawable.msg_stats, sc6.L0(2131744540), true);
                        nrb.Q(m92Var.b0, pqb.L0(false), null, nrb.M(i14));
                        final byte b22 = 6;
                        m92Var.b0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                            public final /* synthetic */ m92 b;

                            {
                                this.b = m92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b22;
                                byte b42 = 4;
                                io5 io5Var = null;
                                m92 m92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", m92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        kg2 kg2Var = new kg2(bundle);
                                        kg2Var.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var);
                                        break;
                                    case 1:
                                        j92 j92Var = m92Var4.R0;
                                        long j32 = m92Var4.C0;
                                        if (!m92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.q0().T1(null, m92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", m92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        kg2 kg2Var2 = new kg2(bundle2);
                                        kg2Var2.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var2);
                                        break;
                                    case 3:
                                        m92Var4.presentFragment(new qu0(m92Var4.w0));
                                        break;
                                    case 4:
                                        m92Var4.presentFragment(new pg1(-m92Var4.w0));
                                        break;
                                    case 5:
                                        m92Var4.presentFragment(new yf1(m92Var4.x0));
                                        break;
                                    case 6:
                                        m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", m92Var4.C0);
                                        m92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        m92Var4.presentFragment(new bc(m92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                                        break;
                                    case 12:
                                        m92Var4.l0();
                                        break;
                                    case 13:
                                        m92Var4.g0();
                                        break;
                                    case 14:
                                        m92 m92Var5 = this.b;
                                        ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (gl.I1(m92Var4)) {
                                            yd6 yd6Var = new yd6(4);
                                            yd6Var.m0 = -m92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                            m92Var4.presentFragment(yd6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = m92Var4.w0;
                                        hnb hnbVar72 = m92Var4.I;
                                        boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.N = new ArrayList();
                                        ba2Var.O = new ArrayList();
                                        ba2Var.Q = new ArrayList();
                                        ba2Var.d0 = true;
                                        ba2Var.g0 = new ArrayList();
                                        ba2Var.p0 = new HashMap();
                                        ba2Var.r0 = new o92(ba2Var, (byte) 5);
                                        ba2Var.t0 = false;
                                        ba2Var.a0 = j42;
                                        ba2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = m92Var4.y0;
                                        ba2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ba2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ba2Var.b0(false);
                                            }
                                        }
                                        m92Var4.presentFragment(ba2Var);
                                        break;
                                    case 17:
                                        long j5 = m92Var4.w0;
                                        ua2 ua2Var = new ua2(null);
                                        ua2Var.w = new ArrayList();
                                        ua2Var.P = false;
                                        ua2Var.Q = false;
                                        ua2Var.F = j5;
                                        TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                                        ua2Var.f = M02;
                                        ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                                        ua2Var.h = m92Var4.y0;
                                        m92Var4.presentFragment(ua2Var);
                                        break;
                                    case 18:
                                        kl8 kl8Var = new kl8(m92Var4.w0);
                                        kl8Var.s = new g92(m92Var4, b42);
                                        m92Var4.presentFragment(kl8Var);
                                        break;
                                    case 19:
                                        m92Var4.d0();
                                        break;
                                    case 20:
                                        bd5 bd5Var = new bd5(-m92Var4.x0.id);
                                        bd5Var.c = m92Var4.M0;
                                        bd5Var.m0 = m92Var4;
                                        m92Var4.presentFragment(bd5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", m92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                                        kg2 kg2Var3 = new kg2(bundle4);
                                        kg2Var3.A0(m92Var4.y0);
                                        m92Var4.presentFragment(kg2Var3);
                                        break;
                                    case 22:
                                        hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = m92Var4.y0;
                                        hl6Var.k0(chatFull7, chatFull7.exported_invite);
                                        m92Var4.presentFragment(hl6Var);
                                        break;
                                    case 23:
                                        if (!fd2.V(m92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", m92Var4.w0);
                                            md2 md2Var = new md2(bundle5);
                                            TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                            md2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (md2Var.a == null) {
                                                    md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                                }
                                                md2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    md2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    md2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    md2Var.w = (byte) 1;
                                                }
                                            }
                                            m92Var4.presentFragment(md2Var);
                                            break;
                                        } else {
                                            m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", m92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                                        m92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    m92Var.S.addView(m92Var.P, que.o(-1, -2));
                    hnbVar = m92Var.f0;
                    if (hnbVar != null) {
                        m92Var.S.addView(hnbVar, que.o(-1, -2));
                    }
                    if (!m92Var.J0 && !m92Var.x0.gigagroup) {
                        m92Var.S.addView(m92Var.Y, que.o(-1, -2));
                    }
                    if (!m92Var.J0) {
                        m92Var.S.addView(m92Var.W, que.o(-1, -2));
                    }
                    m92Var.S.addView(m92Var.X, que.o(-1, -2));
                    m92Var.S.addView(m92Var.U, que.o(-1, -2));
                    hnbVar2 = m92Var.V;
                    if (hnbVar2 != null && (chatFull = m92Var.y0) != null && chatFull.requests_pending > 0) {
                        m92Var.S.addView(hnbVar2, que.o(-1, -2));
                    }
                    if (m92Var.J0) {
                        m92Var.S.addView(m92Var.W, que.o(-1, -2));
                    }
                    if (!m92Var.J0 || m92Var.x0.gigagroup) {
                        i7 = -2;
                        i8 = -1;
                        m92Var.S.addView(m92Var.Y, que.o(-1, -2));
                    } else {
                        i7 = -2;
                        i8 = -1;
                    }
                    hnbVar3 = m92Var.b0;
                    if (hnbVar3 != null) {
                        m92Var.S.addView(hnbVar3, que.o(i8, i7));
                    }
                    hnbVar4 = m92Var.Z;
                    if (hnbVar4 != null) {
                        m92Var.S.addView(hnbVar4, que.o(i8, i7));
                    }
                    hnbVar5 = m92Var.a0;
                    if (hnbVar5 != null) {
                        m92Var.S.addView(hnbVar5, que.o(i8, i7));
                    }
                    if (m92Var.a0 != null && m92Var.getMessagesController().l4.K2.f() && fd2.V(m92Var.x0)) {
                        m92Var.a0.setVisibility(0);
                    }
                    hnbVar6 = m92Var.Z;
                    if (hnbVar6 != null) {
                        hnb hnbVar25 = m92Var.a0;
                        hnbVar6.setNeedDivider(hnbVar25 != null && hnbVar25.getVisibility() == 0);
                    }
                }
            }
            i6 = 0;
            hnbVar15.setVisibility(i6);
            final byte b132 = 21;
            m92Var.Y.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            hnb hnbVar162 = new hnb(context2);
            m92Var.W = hnbVar162;
            nrb.Q(hnbVar162, pqb.L0(false), null, nrb.M(i14));
            final byte b142 = 22;
            m92Var.W.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            hnb hnbVar172 = new hnb(context2);
            m92Var.P = hnbVar172;
            nrb.Q(hnbVar172, pqb.L0(false), null, nrb.M(i14));
            final byte b152 = 23;
            m92Var.P.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            if (fd2.y(28, m92Var.x0)) {
            }
            hnb hnbVar192 = new hnb(context2);
            m92Var.X = hnbVar192;
            final byte b172 = 0;
            nrb.Q(hnbVar192, pqb.L0(false), null, nrb.M(i14));
            m92Var.X.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            hnb hnbVar202 = new hnb(context2);
            m92Var.U = hnbVar202;
            nrb.Q(hnbVar202, pqb.L0(false), null, nrb.M(i14));
            final byte b182 = 2;
            m92Var.U.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b182;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            if (!fd2.V(m92Var.x0)) {
            }
            hnb hnbVar222 = new hnb(context2);
            m92Var.a0 = hnbVar222;
            hnbVar222.o(R.drawable.menu_feature_premium, Z(sc6.L0(2131752438)), false);
            nrb.Q(m92Var.a0, pqb.L0(false), null, nrb.M(i14));
            final byte b202 = 4;
            m92Var.a0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            m92Var.a0.setVisibility(8);
            if (!fd2.T(m92Var.x0)) {
            }
            hnb hnbVar232 = new hnb(context2);
            m92Var.Z = hnbVar232;
            hnbVar232.o(R.drawable.msg_log, sc6.L0(2131751036), false);
            nrb.Q(m92Var.Z, pqb.L0(false), null, nrb.M(i14));
            final byte b212 = 5;
            m92Var.Z.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b212;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            if (fd2.R(m92Var.x0)) {
            }
            m92Var.S.addView(m92Var.P, que.o(-1, -2));
            hnbVar = m92Var.f0;
            if (hnbVar != null) {
            }
            if (!m92Var.J0) {
                m92Var.S.addView(m92Var.Y, que.o(-1, -2));
            }
            if (!m92Var.J0) {
            }
            m92Var.S.addView(m92Var.X, que.o(-1, -2));
            m92Var.S.addView(m92Var.U, que.o(-1, -2));
            hnbVar2 = m92Var.V;
            if (hnbVar2 != null) {
                m92Var.S.addView(hnbVar2, que.o(-1, -2));
            }
            if (m92Var.J0) {
            }
            if (m92Var.J0) {
            }
            i7 = -2;
            i8 = -1;
            m92Var.S.addView(m92Var.Y, que.o(-1, -2));
            hnbVar3 = m92Var.b0;
            if (hnbVar3 != null) {
            }
            hnbVar4 = m92Var.Z;
            if (hnbVar4 != null) {
            }
            hnbVar5 = m92Var.a0;
            if (hnbVar5 != null) {
            }
            if (m92Var.a0 != null) {
                m92Var.a0.setVisibility(0);
            }
            hnbVar6 = m92Var.Z;
            if (hnbVar6 != null) {
            }
        } else {
            jrbVar = null;
        }
        if (m92Var.D0 != null) {
            hnb hnbVar26 = new hnb(context2);
            m92Var.l0 = hnbVar26;
            hf0 L02 = pqb.L0(false);
            int i15 = pqb.i6;
            nrb.Q(hnbVar26, L02, jrbVar, nrb.M(i15));
            m92Var.l0.setPrioritizeTitleOverValue(true);
            m92Var.S.addView(m92Var.l0, que.o(-1, -2));
            final byte b23 = 7;
            m92Var.l0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            m92Var.u0();
            hnb hnbVar27 = new hnb(context2);
            m92Var.o0 = hnbVar27;
            nrb.Q(hnbVar27, pqb.L0(false), jrbVar, nrb.M(i15));
            m92Var.o0.s(Z(sc6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            m92Var.S.addView(m92Var.o0, que.o(-1, -2));
            m92Var.o0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b12;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            m92Var.o0.h(45, m92Var.E0 == null, false);
            TLRPC.UserFull userFull = m92Var.E0;
            if (userFull != null) {
                hnb hnbVar28 = m92Var.o0;
                if (userFull.starref_program == null) {
                    format = sc6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                hnbVar28.w(format, z2);
            }
            if (!m92Var.getMessagesController().l4.J2.f()) {
                m92Var.o0.setVisibility(8);
            }
            hnb hnbVar29 = new hnb(context2);
            m92Var.p0 = hnbVar29;
            nrb.Q(hnbVar29, pqb.L0(false), jrbVar, nrb.M(i15));
            m92Var.p0.o(R.drawable.msg_log, sc6.L0(2131753077), true);
            m92Var.S.addView(m92Var.p0, que.o(-1, -2));
            final byte b24 = 9;
            m92Var.p0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            hnb hnbVar30 = new hnb(context2);
            m92Var.q0 = hnbVar30;
            nrb.Q(hnbVar30, pqb.L0(false), jrbVar, nrb.M(i15));
            m92Var.q0.o(R.drawable.msg_media, sc6.L0(2131753078), true);
            m92Var.S.addView(m92Var.q0, que.o(-1, -2));
            final byte b25 = 10;
            m92Var.q0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            hnb hnbVar31 = new hnb(context2);
            m92Var.r0 = hnbVar31;
            nrb.Q(hnbVar31, pqb.L0(false), jrbVar, nrb.M(i15));
            m92Var.r0.o(R.drawable.msg_bot, sc6.L0(2131753086), true);
            m92Var.S.addView(m92Var.r0, que.o(-1, -2));
            final byte b26 = 11;
            m92Var.r0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = m92Var.x0;
        if (chat4 != null) {
            if (!fd2.N(chat4)) {
                m92Var.S.setVisibility(8);
                m92Var.H.setVisibility(8);
            }
            u1Var.addView(new efa(context2), que.o(-1, -2));
        } else if (m92Var.D0 != null) {
            m92Var.s0 = new xnb(12, m92Var.resourceProvider, context2);
            String L03 = sc6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new l92((byte) 0), indexOf, indexOf + 10, 33);
            }
            m92Var.s0.setText(valueOf);
            u1Var.addView(m92Var.s0, que.o(-1, -2));
            hnb hnbVar32 = new hnb(context2);
            m92Var.u0 = hnbVar32;
            hf0 L04 = pqb.L0(true);
            jrb M = nrb.M(i);
            int i16 = pqb.i6;
            nrb.Q(hnbVar32, L04, M, nrb.M(i16));
            m92Var.u0.o(R.drawable.menu_factcheck, sc6.L0(2131752902), false);
            hnb hnbVar33 = m92Var.u0;
            int i17 = pqb.q6;
            hnbVar33.g(i17, i17);
            u1Var.addView(m92Var.u0, que.o(-1, -2));
            final byte b27 = 13;
            m92Var.u0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j5 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j5;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j5));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", m92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            xnb xnbVar2 = new xnb(12, m92Var.resourceProvider, context2);
            m92Var.t0 = xnbVar2;
            xnbVar2.setFixedSize(12);
            u1Var.addView(m92Var.t0, que.o(-1, -2));
            hnb hnbVar34 = m92Var.u0;
            TLRPC.UserFull userFull2 = m92Var.E0;
            hnbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            xnb xnbVar3 = m92Var.t0;
            TLRPC.UserFull userFull3 = m92Var.E0;
            xnbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = m92Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                m92Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(m92Var.T, que.o(-1, -2));
                kg5 kg5Var = new kg5(context2);
                kg5Var.setText(sc6.L0(2131753097));
                m92Var.T.addView(kg5Var, que.o(-1, -2));
                hnb hnbVar35 = new hnb(context2);
                m92Var.m0 = hnbVar35;
                nrb.Q(hnbVar35, pqb.L0(false), jrbVar, nrb.M(i16));
                m92Var.m0.setPrioritizeTitleOverValue(true);
                m92Var.T.addView(m92Var.m0, que.o(-1, -2));
                final kt0 g = kt0.g(m92Var.currentAccount);
                final byte b28 = 0;
                m92Var.m0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: b92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = m92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        kt0 kt0Var = g;
                        m92 m92Var4 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = m92Var4.C0;
                                if (kt0Var.h(j5, false) != null) {
                                    m92Var4.presentFragment(new at0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = m92Var4.C0;
                                if (kt0Var.h(j6, false) != null) {
                                    m92Var4.presentFragment(new at0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i18 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i18 > 0) {
                        double d = i18 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) gl.p0((int) d, 0));
                        } else {
                            i4 = i16;
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            charSequence2 = charSequence;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            m92Var.m0.s(sc6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i16;
                    charSequence2 = charSequence;
                    m92Var.m0.s(sc6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new cc6(gl.M(30.0f), m92Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    m92Var.m0.s(sc6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i16;
                    charSequence2 = charSequence;
                }
                m92Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                hnb hnbVar36 = new hnb(context2);
                m92Var.n0 = hnbVar36;
                nrb.Q(hnbVar36, pqb.L0(false), null, nrb.M(i4));
                final byte b29 = 1;
                m92Var.n0.setPrioritizeTitleOverValue(true);
                m92Var.T.addView(m92Var.n0, que.o(-1, -2));
                m92Var.n0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: b92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = m92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        kt0 kt0Var = g;
                        m92 m92Var4 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = m92Var4.C0;
                                if (kt0Var.h(j5, false) != null) {
                                    m92Var4.presentFragment(new at0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = m92Var4.C0;
                                if (kt0Var.h(j6, false) != null) {
                                    m92Var4.presentFragment(new at0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    hnb hnbVar37 = m92Var.n0;
                    String L05 = sc6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        a1 = charSequence2;
                        z = false;
                    } else {
                        z = false;
                        a1 = b2b.a1(false, TextUtils.concat("XTR", b2b.H0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    hnbVar37.s(L05, a1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new cc6(gl.M(30.0f), m92Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    m92Var.n0.s(sc6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                m92Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                xnb xnbVar4 = new xnb(12, m92Var.getResourceProvider(), context2);
                xnbVar4.setFixedSize(12);
                xnbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(xnbVar4, que.o(-1, 12));
                m92Var.T.setVisibility((m92Var.n0.getVisibility() == 0 || m92Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = m92Var.x0;
        if ((chat5 == null || !chat5.creator) && !((user = m92Var.D0) != null && user.bot && user.bot_can_edit)) {
            m92Var2 = m92Var;
            f = -2.0f;
            i5 = -2;
        } else {
            if (chat5 != null) {
                j = chat5.linked_community_id;
                j2 = -chat5.id;
            } else {
                TLRPC.User user3 = m92Var.D0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j2;
            final long j6 = j;
            final boolean z8 = m92Var.D0 != null;
            if (j6 != 0) {
                io2 io2Var = new io2(context2, m92Var.resourceProvider);
                m92Var.h0 = io2Var;
                io2Var.a(m92Var.currentAccount, m92Var.getMessagesController().M0(Long.valueOf(j6)));
                io2 io2Var2 = m92Var.h0;
                final byte b30 = 0;
                hf0 L06 = pqb.L0(false);
                int i19 = pqb.i6;
                nrb.Q(io2Var2, L06, null, nrb.M(i19));
                m92Var.h0.setOnClickListener(new View.OnClickListener(m92Var) { // from class: c92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = m92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b30) {
                            case 0:
                                m92 m92Var4 = this.b;
                                ce7 messagesController = m92Var4.getMessagesController();
                                long j7 = j6;
                                if (!fd2.N(messagesController.M0(Long.valueOf(j7)))) {
                                    m92Var4.showDialog(new gp2(m92Var4, j7, null, null));
                                    break;
                                } else {
                                    m92Var4.presentFragment(new go2(uv6.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new zn2(uv6.k(j6, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(m92Var.h0, que.o(-1, -2));
                hnb hnbVar38 = new hnb(context2);
                m92Var.j0 = hnbVar38;
                hnbVar38.o(R.drawable.outline_community_remove_24, sc6.L0(z8 ? 2131751841 : m92Var.J0 ? 2131751840 : 2131751839), false);
                hnb hnbVar39 = m92Var.j0;
                int i20 = pqb.p7;
                hnbVar39.g(i20, i20);
                nrb.Q(m92Var.j0, pqb.L0(false), null, nrb.M(i19));
                m92Var2 = m92Var;
                i5 = -2;
                f = -2.0f;
                m92Var.j0.setOnClickListener(new View.OnClickListener() { // from class: d92
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M0 = sc6.M0(2131751872, null);
                        m92 m92Var4 = m92.this;
                        ij.s0(m92Var4, M0, sc6.M0(z8 ? 2131751874 : m92Var4.J0 ? 2131751873 : 2131751871, null), sc6.M0(2131746040, null), true, new w20(m92Var4, j5, j6, (byte) 2));
                    }
                });
                u1Var.addView(m92Var2.j0, que.o(-1, -2));
                xnb xnbVar5 = new xnb(12, m92Var2.getResourceProvider(), context2);
                m92Var2.k0 = xnbVar5;
                xnbVar5.setFixedSize(14);
                m92Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(m92Var2.k0, que.o(-1, 14));
            } else {
                m92Var2 = m92Var;
                f = -2.0f;
                i5 = -2;
                hnb hnbVar40 = new hnb(context2);
                m92Var2.g0 = hnbVar40;
                hnbVar40.g(pqb.v6, pqb.u6);
                nrb.V(m92Var2.g0.getTextView(), pqb.Zl);
                nrb.Q(m92Var2.g0, pqb.L0(false), null, nrb.M(pqb.i6));
                m92Var2.g0.o(R.drawable.msg_groups, sc6.L0(z8 ? 2131751938 : m92Var2.J0 ? 2131751936 : 2131751933), false);
                final byte b31 = 1;
                m92Var2.g0.setOnClickListener(new View.OnClickListener(m92Var2) { // from class: c92
                    public final /* synthetic */ m92 b;

                    {
                        this.b = m92Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b31) {
                            case 0:
                                m92 m92Var4 = this.b;
                                ce7 messagesController = m92Var4.getMessagesController();
                                long j7 = j5;
                                if (!fd2.N(messagesController.M0(Long.valueOf(j7)))) {
                                    m92Var4.showDialog(new gp2(m92Var4, j7, null, null));
                                    break;
                                } else {
                                    m92Var4.presentFragment(new go2(uv6.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new zn2(uv6.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                xnb xnbVar6 = new xnb(12, m92Var2.resourceProvider, context2);
                m92Var2.i0 = xnbVar6;
                xnbVar6.setText(sc6.L0(z8 ? 2131751937 : m92Var2.J0 ? 2131751935 : 2131751932));
                u1Var.addView(m92Var2.g0, que.o(-1, -2));
                u1Var.addView(m92Var2.i0, que.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = m92Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            m92Var2.d0 = frameLayout3;
            u1Var.addView(frameLayout3, que.o(-1, i5));
            gpb gpbVar = new gpb(context2);
            m92Var2.e0 = gpbVar;
            nrb.X(gpbVar.getTextView(), pqb.p7, null);
            nrb.Q(m92Var2.e0, pqb.L0(false), null, nrb.M(pqb.i6));
            if (m92Var2.D0 != null) {
                m92Var2.e0.b(sc6.L0(2131751523), false);
            } else {
                boolean z9 = m92Var2.J0;
                gpb gpbVar2 = m92Var2.e0;
                if (z9) {
                    gpbVar2.b(sc6.L0(2131752388), false);
                } else {
                    gpbVar2.b(sc6.L0(2131751529), false);
                }
            }
            m92Var2.d0.addView(m92Var2.e0, que.c(f, -1));
            final byte b32 = 14;
            m92Var2.e0.setOnClickListener(new View.OnClickListener(m92Var2) { // from class: a92
                public final /* synthetic */ m92 b;

                {
                    this.b = m92Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b322 = b32;
                    byte b42 = 4;
                    io5 io5Var = null;
                    m92 m92Var4 = this.b;
                    switch (b322) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", m92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            kg2 kg2Var = new kg2(bundle);
                            kg2Var.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var);
                            break;
                        case 1:
                            j92 j92Var = m92Var4.R0;
                            long j32 = m92Var4.C0;
                            if (!m92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : m92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = m92Var4.getMessagesController().M0(Long.valueOf(m92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = m92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                io5Var = io5.j(m92Var4.y0.chat_photo.video_sizes.get(0), m92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.q0().T1(null, m92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.q0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, j92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", m92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            kg2 kg2Var2 = new kg2(bundle2);
                            kg2Var2.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var2);
                            break;
                        case 3:
                            m92Var4.presentFragment(new qu0(m92Var4.w0));
                            break;
                        case 4:
                            m92Var4.presentFragment(new pg1(-m92Var4.w0));
                            break;
                        case 5:
                            m92Var4.presentFragment(new yf1(m92Var4.x0));
                            break;
                        case 6:
                            m92Var4.presentFragment(k4b.c0(m92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", m92Var4.C0);
                            m92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            m92Var4.presentFragment(new bc(m92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + m92.c0(m92Var4.D0));
                            break;
                        case 12:
                            m92Var4.l0();
                            break;
                        case 13:
                            m92Var4.g0();
                            break;
                        case 14:
                            m92 m92Var5 = this.b;
                            ij.r(m92Var5, false, m92Var5.x0, null, false, true, true, false, new g92(m92Var5, (byte) 7));
                            break;
                        case 15:
                            if (gl.I1(m92Var4)) {
                                yd6 yd6Var = new yd6(4);
                                yd6Var.m0 = -m92Var4.w0;
                                TLRPC.ChatFull chatFull5 = m92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        yd6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                yd6Var.M0 = new g92(m92Var4, (byte) 6);
                                m92Var4.presentFragment(yd6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = m92Var4.w0;
                            hnb hnbVar72 = m92Var4.I;
                            boolean z62 = hnbVar72 != null && hnbVar72.getVisibility() == 0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.N = new ArrayList();
                            ba2Var.O = new ArrayList();
                            ba2Var.Q = new ArrayList();
                            ba2Var.d0 = true;
                            ba2Var.g0 = new ArrayList();
                            ba2Var.p0 = new HashMap();
                            ba2Var.r0 = new o92(ba2Var, (byte) 5);
                            ba2Var.t0 = false;
                            ba2Var.a0 = j42;
                            ba2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = m92Var4.y0;
                            ba2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ba2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ba2Var.b0(false);
                                }
                            }
                            m92Var4.presentFragment(ba2Var);
                            break;
                        case 17:
                            long j52 = m92Var4.w0;
                            ua2 ua2Var = new ua2(null);
                            ua2Var.w = new ArrayList();
                            ua2Var.P = false;
                            ua2Var.Q = false;
                            ua2Var.F = j52;
                            TLRPC.Chat M02 = ua2Var.getMessagesController().M0(Long.valueOf(j52));
                            ua2Var.f = M02;
                            ua2Var.s = fd2.T(M02) && !ua2Var.f.megagroup;
                            ua2Var.h = m92Var4.y0;
                            m92Var4.presentFragment(ua2Var);
                            break;
                        case 18:
                            kl8 kl8Var = new kl8(m92Var4.w0);
                            kl8Var.s = new g92(m92Var4, b42);
                            m92Var4.presentFragment(kl8Var);
                            break;
                        case 19:
                            m92Var4.d0();
                            break;
                        case 20:
                            bd5 bd5Var = new bd5(-m92Var4.x0.id);
                            bd5Var.c = m92Var4.M0;
                            bd5Var.m0 = m92Var4;
                            m92Var4.presentFragment(bd5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", m92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(m92Var4.J0 || m92Var4.x0.gigagroup) || fd2.Y(m92Var4.x0)) ? 3 : 0);
                            kg2 kg2Var3 = new kg2(bundle4);
                            kg2Var3.A0(m92Var4.y0);
                            m92Var4.presentFragment(kg2Var3);
                            break;
                        case 22:
                            hl6 hl6Var = new hl6(m92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = m92Var4.y0;
                            hl6Var.k0(chatFull7, chatFull7.exported_invite);
                            m92Var4.presentFragment(hl6Var);
                            break;
                        case 23:
                            if (!fd2.V(m92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", m92Var4.w0);
                                md2 md2Var = new md2(bundle5);
                                TLRPC.ChatFull chatFull8 = m92Var4.y0;
                                md2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (md2Var.a == null) {
                                        md2Var.a = md2Var.getMessagesController().M0(Long.valueOf(md2Var.c));
                                    }
                                    md2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        md2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        md2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                md2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        md2Var.w = (byte) 1;
                                    }
                                }
                                m92Var4.presentFragment(md2Var);
                                break;
                            } else {
                                m92Var4.presentFragment(new z82(m92Var4.w0, m92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j62 = uv6.j(9, "chatMode");
                            j62.putLong("chat_id", m92Var4.w0);
                            j62.putLong("welcome_messages_chat_id", m92Var4.w0);
                            m92Var4.presentFragment(new cv1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new efa(context2), que.o(-1, i5));
        }
        UndoView undoView = new UndoView(context2);
        m92Var2.c = undoView;
        jy0Var.addView(undoView, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        su3 su3Var6 = m92Var2.w;
        TLRPC.User user4 = m92Var2.D0;
        su3Var6.setText(yv3.l(user4 != null ? uv2.p(user4) : m92Var2.x0.title, m92Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        su3 su3Var7 = m92Var2.w;
        su3Var7.setSelection(su3Var7.n());
        TLRPC.ChatFull chatFull4 = m92Var2.y0;
        if (chatFull4 != null) {
            m92Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = m92Var2.E0;
            if (userFull4 != null) {
                m92Var2.F.setText(userFull4.about);
            }
        }
        m92Var2.n0();
        m92Var2.s0(true, false);
        return m92Var2.fragmentView;
    }

    public final void d0() {
        yh1 yh1Var = new yh1(-this.x0.id);
        yh1Var.m0 = this;
        presentFragment(yh1Var);
        ce7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", ce7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().l4.w1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // ap7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        hnb hnbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = ep7.T;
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
                b0();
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
                        hnbVar = this.R;
                        if (hnbVar != null) {
                            hnbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    hnbVar = this.R;
                    if (hnbVar != null) {
                    }
                }
                if (fd2.T(this.x0) && !this.y0.hidden_prehistory) {
                    z2 = false;
                }
                this.K0 = z2;
                s0(false, false);
                if (z3) {
                    k0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                hnb hnbVar2 = this.R;
                if (hnbVar2 != null) {
                    hnbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = ce7.s5;
            if ((intValue & 2) != 0) {
                n0();
            }
            if ((intValue & 1) != 0) {
                u0();
                return;
            }
            return;
        }
        if (i == ep7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            vl5 vl5Var = this.parentLayout;
            if (vl5Var == null || vl5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == ep7.a5) {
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
        if (i != ep7.E3) {
            if (i == ep7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    p0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == ep7.O3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == ep7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    vl5 vl5Var2 = this.parentLayout;
                    if (vl5Var2 == null || vl5Var2.getLastFragment() != this) {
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
                kt0 g = kt0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(b2b.a1(false, TextUtils.concat("XTR", b2b.G0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                hnb hnbVar3 = this.l0;
                if (hnbVar3 != null) {
                    hnbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                kt0 g2 = kt0.g(this.currentAccount);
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
                hnb hnbVar4 = this.l0;
                if (hnbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    hnbVar4.setNeedDivider(z2);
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

    public final void e0(hd hdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yg1 yg1Var) {
        hdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        o56 o56Var = new o56(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        o56Var.s1(yg1Var);
        o56Var.r1(tL_premium_boostsStatus, true);
        o56Var.t1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            o56Var.L2 = new gy1(this, M0, (byte) 25);
        }
        showDialog(o56Var);
    }

    @Override // xo5
    public final boolean f() {
        return true;
    }

    public final void f0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            e31.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? gl.T2(sc6.G(getMessagesController().l4.w1.f(), "ChannelTopicsForbidden", new Object[0])) : gl.T2(sc6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        q34 q34Var = new q34(null);
        q34Var.a = j;
        q34Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        qo0 qo0Var = new qo0(this, view, (byte) 1);
        q34Var.c = z;
        q34Var.d = z2;
        q34Var.e = z3;
        q34Var.h = qo0Var;
        presentFragment(q34Var);
    }

    public final void g0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = me4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        dk3 dk3Var = new dk3(j);
        dk3Var.setCurrentAccount(i);
        dk3Var.E2 = new ef(dk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(dk3Var);
    }

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y0a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k92 k92Var = this.c0;
        int i = pqb.i6;
        arrayList.add(new prb(k92Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.c0, 4, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.u6));
        arrayList.add(new prb(this.c0, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.v6));
        arrayList.add(new prb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        hnb hnbVar = this.V;
        if (hnbVar != null) {
            arrayList.add(new prb(hnbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        arrayList.add(new prb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = pqb.d6;
        arrayList.add(new prb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.e0, 4, new Class[]{gpb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        hnb hnbVar2 = this.L;
        if (hnbVar2 != null) {
            arrayList.add(new prb(hnbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        hnb hnbVar3 = this.b0;
        if (hnbVar3 != null) {
            arrayList.add(new prb(hnbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        return arrayList;
    }

    public final void h0(long j, long j2) {
        ce7.s1(this.currentAccount).Z2(j, j2, true, false, new t82(this, (byte) 1));
    }

    public final /* synthetic */ void i0() {
        this.P0 = true;
        ep7 f = ep7.f(this.currentAccount);
        int i = ce7.s5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ce7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new f92(this, (byte) 2));
        }
        q0(false, true);
        mb0 mb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        mb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void k0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new f92(this, (byte) 0));
    }

    public final void l0() {
        this.s.n(this.v0 != null, new h92(this, (byte) 0), new o1(this, (byte) 17), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void m0() {
        su3 su3Var;
        String str;
        String str2;
        if (this.O0 || (su3Var = this.w) == null) {
            return;
        }
        if (su3Var.a.length() == 0) {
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
            this.b.setOnCancelListener(new gt0(this, getConnectionsManager().sendRequest(setbotinfo, new pl(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        byte b3 = 5;
        if (!fd2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new g92(this, b3), null);
            return;
        }
        if (this.y0 != null && fd2.T(this.x0)) {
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
            hdVar.setOnCancelListener(new cs0(this, b3));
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
            ce7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new j75(messagesController, chatFull3, obj, b), 64);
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
                    if ((fragmentStack.get(i) instanceof cv1) && ((cv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        vl5 parentLayout = getParentLayout();
                        HashSet hashSet = k2c.s1;
                        ((ActionBarLayout) parentLayout).b(i, k2c.E0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                t0(z5);
            }
        }
        finishFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        io5 m;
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
                m = io5.m(this.currentAccount, 1, X1);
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
                m = io5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, sc6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, sc6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new j49(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-gl.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().r();
        }
        if (this.a0 != null && getMessagesController().l4.K2.f && fd2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void o0(TLRPC.ChatFull chatFull) {
        vl m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !fd2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && fd2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(pdc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = vl.l(pdc.t0, vl.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? vl.m(pdc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, vl.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = ot6.d0(pdc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            vl l = vl.l(pdc.t0, vl.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.K2.f && fd2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.w;
        if (su3Var == null || !su3Var.e) {
            return a0(z);
        }
        if (!z) {
            return false;
        }
        su3Var.k(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().l4.w1.f()) goto L44;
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
                TLRPC.User j0 = rg7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().i4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList L0 = rg7.a0(this.currentAccount).L0(hashSet);
                        if (!L0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) L0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            rb0 rb0Var = this.r;
            if (chat == null) {
            }
            yo5 yo5Var = this.s;
            yo5Var.a = this;
            yo5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, ep7.y1);
            getNotificationCenter().b(this, ep7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = rg7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().a4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = rg7.a0(this.currentAccount).F0(this.w0, fd2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        rb0 rb0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            rb0Var2.j(5L, this.x0.title, null, null);
            this.J0 = fd2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, ep7.T);
                getNotificationCenter().b(this, ep7.u5);
                getNotificationCenter().b(this, ep7.a5);
                getNotificationCenter().b(this, ep7.O3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, ep7.T);
            getNotificationCenter().b(this, ep7.u5);
            getNotificationCenter().b(this, ep7.a5);
            getNotificationCenter().b(this, ep7.O3);
        } else {
            rb0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, ep7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, ep7.E3);
            }
        }
        yo5 yo5Var2 = this.s;
        yo5Var2.a = this;
        yo5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ep7.y1);
        getNotificationCenter().b(this, ep7.b1);
        if (this.y0 != null) {
            k0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yo5 yo5Var = this.s;
        if (yo5Var != null) {
            yo5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ep7.T);
            getNotificationCenter().n(this, ep7.u5);
            getNotificationCenter().n(this, ep7.a5);
            getNotificationCenter().n(this, ep7.O3);
        } else {
            getNotificationCenter().n(this, ep7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ep7.E3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.y1);
        getNotificationCenter().n(this, ep7.b1);
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.o();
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
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.r();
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
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.s();
            this.w.getEditText().requestFocus();
        }
        r0();
        gl.W2(getParentActivity(), this.classGuid);
        s0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                nrb.l(editTextBoldCursor, 30, pqb.G6, null);
            }
            mb0 mb0Var = this.e;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                this.D0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            hnb hnbVar = this.o0;
            if (hnbVar != null) {
                hnbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? sc6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            hnb hnbVar2 = this.u0;
            if (hnbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                hnbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            xnb xnbVar = this.t0;
            if (xnbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                xnbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    public final void q0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<b81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<b81, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((byte) 16, (Object) this, z));
        this.h.start();
    }

    public final void r0() {
        hnb hnbVar;
        hnb hnbVar2;
        a68 a68Var;
        int v0;
        ArrayList<Integer> arrayList;
        j58 j58Var = this.M;
        if (j58Var != null) {
            TLRPC.Chat chat = this.x0;
            hnb hnbVar3 = this.O;
            boolean z = (hnbVar3 != null && hnbVar3.getVisibility() == 0) || ((hnbVar = this.R) != null && hnbVar.getVisibility() == 0) || ((fd2.n0(this.x0) && fd2.N(this.x0)) || ((hnbVar2 = this.N) != null && hnbVar2.getVisibility() == 0));
            Paint paint = j58Var.n;
            int i = j58Var.a;
            kqb kqbVar = j58Var.d;
            if (chat != null) {
                j58Var.w = z;
                j58Var.r = new enb(yv3.m(chat.title, pqb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
                a68 a68Var2 = j58Var.x;
                if (a68Var2 != null) {
                    a68Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = a68.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    a68Var = new a68(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    j58Var.x = a68Var;
                } else {
                    if (fd2.I(chat) >= 0) {
                        a68 c = a68.c(i, fd2.I(chat));
                        c.a = gl.M(11.0f);
                        c.d();
                        a68Var = c;
                    } else {
                        a68Var = null;
                    }
                    j58Var.x = a68Var;
                }
                if (a68Var != null) {
                    a68Var.e(j58Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = kqbVar != null ? kqbVar.a() : pqb.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    j58Var.r.m(i4);
                    paint.setColor(pqb.p1(0.1f, i4));
                    a68 a68Var3 = new a68(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    a68Var3.a = gl.M(11.0f);
                    a68Var3.d();
                    j58Var.y = a68Var3;
                    a68Var3.e(j58Var);
                    return;
                }
                int F = fd2.F(chat);
                if (F < 7) {
                    int i5 = pqb.r8[F];
                    j58Var.s = i5;
                    v0 = pqb.v0(i5, kqbVar);
                } else {
                    td7 td7Var = ce7.s1(pdc.t0).F3;
                    sd7 d = td7Var != null ? td7Var.d(F) : null;
                    if (d != null) {
                        j58Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = pqb.r8[0];
                        j58Var.s = i6;
                        v0 = pqb.v0(i6, kqbVar);
                    }
                }
                j58Var.r.m(v0);
                paint.setColor(pqb.p1(0.1f, v0));
                a68 a2 = a68.a(i, F);
                a2.a = gl.M(11.0f);
                a2.d();
                j58Var.y = a2;
                a2.e(j58Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.s;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(boolean z, boolean z2) {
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
        hnb hnbVar;
        hnb hnbVar2;
        hnb hnbVar3;
        hnb hnbVar4;
        String str3;
        int i7;
        hnb hnbVar5;
        hnb hnbVar6;
        hnb hnbVar7;
        hnb hnbVar8;
        hnb hnbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = fd2.t0(this.x0);
        xnb xnbVar = this.Q;
        byte b = 8;
        if (xnbVar != null) {
            xnbVar.setVisibility((this.J != null || ((hnbVar7 = this.K) != null && hnbVar7.getVisibility() == 0) || (((hnbVar8 = this.O) != null && hnbVar8.getVisibility() == 0) || ((hnbVar9 = this.I) != null && hnbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        hnb hnbVar10 = this.Z;
        if (hnbVar10 != null) {
            hnbVar10.setVisibility(fd2.T(this.x0) ? 0 : 8);
        }
        hnb hnbVar11 = this.K;
        if (hnbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                hnbVar11.setVisibility(8);
            } else {
                hnbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(sc6.M0(2131751346, "Discussion"), sc6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = fd2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        hnb hnbVar12 = this.K;
                        if (isEmpty) {
                            hnbVar12.u(sc6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            hnbVar12.u(sc6.M0(2131751346, "Discussion"), b00.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = fd2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        hnb hnbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = sc6.M0(2131748629, "LinkedChannel");
                            String str4 = M03.title;
                            hnb hnbVar14 = this.R;
                            hnbVar13.u(M04, str4, false, R.drawable.msg_channel, hnbVar14 != null && hnbVar14.getVisibility() == 0);
                        } else {
                            String M05 = sc6.M0(2131748629, "LinkedChannel");
                            String i8 = b00.i("@", K2);
                            hnb hnbVar15 = this.R;
                            hnbVar13.u(M05, i8, false, R.drawable.msg_channel, hnbVar15 != null && hnbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        hnb hnbVar16 = this.I;
        if (hnbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                hnbVar16.setVisibility(8);
            } else {
                hnbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                hnb hnbVar17 = this.I;
                if (z4) {
                    hnbVar17.q(sc6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    hnbVar17.q(sc6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                    M0 = sc6.M0(i7, str3);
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
                    M0 = sc6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                hnb hnbVar18 = this.J;
                if (z6) {
                    String M06 = sc6.M0(2131752234, "ChannelType");
                    hnb hnbVar19 = this.O;
                    hnbVar18.u(M06, str5, false, R.drawable.msg_channel, (hnbVar19 != null && hnbVar19.getVisibility() == 0) || ((hnbVar3 = this.K) != null && hnbVar3.getVisibility() == 0) || ((hnbVar4 = this.R) != null && hnbVar4.getVisibility() == 0));
                } else {
                    String M07 = sc6.M0(2131749138, "GroupType");
                    hnb hnbVar20 = this.O;
                    hnbVar18.u(M07, str5, false, R.drawable.msg_groups, (hnbVar20 != null && hnbVar20.getVisibility() == 0) || ((hnbVar = this.K) != null && hnbVar.getVisibility() == 0) || ((hnbVar2 = this.R) != null && hnbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? sc6.M0(2131743576, "TypeLocationGroupEdit") : String.format(b00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), fd2.K(this.x0, false));
                hnb hnbVar21 = this.J;
                String M09 = sc6.M0(2131743577, "TypeLocationGroup");
                hnb hnbVar22 = this.O;
                hnbVar21.u(M09, M08, false, R.drawable.msg_channel, (hnbVar22 != null && hnbVar22.getVisibility() == 0) || ((hnbVar5 = this.K) != null && hnbVar5.getVisibility() == 0) || ((hnbVar6 = this.R) != null && hnbVar6.getVisibility() == 0));
            }
        }
        byte b2 = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752185;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752189;
            }
            this.O.u(sc6.M0(2131752186, "ChatHistoryShort"), sc6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
            this.O.setEnabled(!this.F0);
            boolean z7 = (this.F0 || t0 || ((chatFull = this.y0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.O.getAlpha() <= 0.0f && !z7) {
                this.O.setVisibility(8);
                r0();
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
                hnb hnbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hnbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new kk(this, arrayList, b));
                    this.T0.addListener(new qw(this, z7, arrayList, b2));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(t43.h);
                    this.T0.start();
                } else {
                    hnbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                hnb hnbVar24 = this.V;
                if (hnbVar24 != null) {
                    if (hnbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, que.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || fd2.Y(this.x0)) {
                    boolean T = fd2.T(this.x0);
                    hnb hnbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = sc6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        hnbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = sc6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        hnbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || fd2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = kg2.m0(tL_chatBannedRights) + i14;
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
                        hnb hnbVar26 = this.Y;
                        String M012 = sc6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        hnbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        hnb hnbVar27 = this.Y;
                        CharSequence M013 = sc6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        hnb hnbVar28 = this.Z;
                        hnbVar27.u(M013, format, false, R.drawable.msg_user_remove, (hnbVar28 == null || hnbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    hnb hnbVar29 = this.V;
                    if (hnbVar29 != null) {
                        CharSequence M014 = sc6.M0(2131748381, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        hnb hnbVar30 = this.Z;
                        hnbVar29.u(M014, format2, false, R.drawable.msg_requests, (hnbVar30 == null || hnbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    hnb hnbVar31 = this.U;
                    String M015 = sc6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    hnbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    hnb hnbVar32 = this.Y;
                    CharSequence M016 = sc6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    hnb hnbVar33 = this.Z;
                    hnbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (hnbVar33 == null || hnbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                hnb hnbVar34 = this.X;
                String M017 = sc6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = fd2.T(this.x0);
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
                hnbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || fd2.Y(this.x0)) {
                    hnb hnbVar35 = this.U;
                    String M018 = sc6.M0(2131752341, "ChannelMembers");
                    hnb hnbVar36 = this.Z;
                    hnbVar35.o(R.drawable.msg_groups, M018, hnbVar36 != null && hnbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    hnb hnbVar37 = this.Y;
                    if (z10) {
                        String M019 = sc6.M0(2131752419, null);
                        hnb hnbVar38 = this.Z;
                        hnbVar37.o(R.drawable.msg_chats_remove, M019, hnbVar38 != null && hnbVar38.getVisibility() == 0);
                    } else {
                        hnbVar37.o(R.drawable.msg_permissions, sc6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, sc6.M0(2131752247, "ChannelSubscribers"), true);
                    hnb hnbVar39 = this.Y;
                    String M020 = sc6.M0(2131752419, null);
                    hnb hnbVar40 = this.Z;
                    hnbVar39.o(R.drawable.msg_chats_remove, M020, hnbVar40 != null && hnbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, sc6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(fd2.w(1, this.x0) ? i : 8);
            w0(z3);
            if (this.y0 == null || !fd2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                hnb hnbVar41 = this.W;
                if (i17 > 0) {
                    hnbVar41.u(sc6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    hnbVar41.u(sc6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            x0(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.s;
        if (yo5Var != null && (str = yo5Var.f) != null) {
            bundle.putString("path", str);
        }
        su3 su3Var = this.w;
        if (su3Var != null) {
            String obj = su3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0(boolean z) {
        dk3 dk3Var;
        ui3 ui3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof cv1) {
                    cv1 cv1Var = (cv1) fragmentStack.get(i);
                    if (cv1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(cv1Var, false);
                        cv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, cv1Var)) {
                            ep7.e().j(cv1Var.ea);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new k2c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof k2c)) {
                    k2c k2cVar = (k2c) fragmentStack.get(i);
                    if (k2cVar.e() != null && k2cVar.e().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(k2cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof dk3) && (dk3Var = (dk3) fragmentStack.get(i)) != null && (ui3Var = dk3Var.H3) != null && ui3Var.c()) {
                    dk3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void u0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(sc6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(sc6.M0(2131752977, null), sc6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = fd2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = sc6.M0(2131746098, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(sc6.M0(2131746106, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? sc6.M0(2131746098, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? sc6.M0(2131746098, null) : sc6.a0(null, null, 2131746103, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = sc6.M0(2131746105, null);
        }
        str = str2;
        this.P.u(sc6.M0(2131746106, null), str, z, R.drawable.msg_reactions2, true);
    }

    @Override // xo5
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
            this.L.u(sc6.M0(2131746815, null), sc6.M0(2131746805, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(sc6.M0(2131746815, null), b2b.a1(false, sc6.a0(null, null, 2131746789, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // xo5
    public final void S() {
    }
}
