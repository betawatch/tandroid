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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class n92 extends e implements bq5, hq7 {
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
    public kga H;
    public boolean H0;
    public pob I;
    public boolean I0;
    public pob J;
    public boolean J0;
    public pob K;
    public boolean K0;
    public pob L;
    public TLRPC.ChatReactions L0;
    public q68 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public pob N;
    public boolean N0;
    public pob O;
    public boolean O0;
    public pob P;
    public boolean P0;
    public fpb Q;
    public final ArrayList Q0;
    public pob R;
    public final k92 R0;
    public LinearLayout S;
    public p59 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public pob U;
    public pob V;
    public pob W;
    public pob X;
    public pob Y;
    public pob Z;
    public fpa a;
    public pob a0;
    public id b;
    public pob b0;
    public UndoView c;
    public l92 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public mb0 e;
    public oqb e0;
    public b81 f;
    public pob f0;
    public pob g0;
    public AnimatorSet h;
    public jo2 h0;
    public fpb i0;
    public pob j0;
    public fpb k0;
    public pob l0;
    public pob m0;
    public RadialProgressView n;
    public pob n0;
    public pob o0;
    public pob p0;
    public pob q0;
    public final rb0 r;
    public pob r0;
    public final cq5 s;
    public fpb s0;
    public fpb t0;
    public pob u0;
    public TLRPC.FileLocation v0;
    public vu3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public f2a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public n92(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new k92(this);
        this.r = new rb0((trb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new cq5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new cq5((M0 == null || !gd2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder a0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        og4 og4Var = new og4(10);
        og4Var.a.setTypeface(hl.o1("fonts/num.otf"));
        og4Var.f = xrb.w0(null, xrb.Ck, false);
        og4Var.n = false;
        spannableStringBuilder.setSpan(og4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // bq5
    public final void G(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // bq5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
    }

    public final boolean b0(boolean z) {
        vu3 vu3Var;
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
            vu3 vu3Var2 = this.w;
            if ((vu3Var2 != null && !this.D0.first_name.equals(vu3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xd6.M0(2131743373, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131752956, null);
                    alertDialog$Builder.j(xd6.M0(2131754201, null), new h92(this, b2));
                    alertDialog$Builder.g(xd6.M0(2131747299, null), new h92(this, b));
                    showDialog(idVar);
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
        if ((chatFull != null && gd2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((vu3Var = this.w) != null && !this.x0.title.equals(vu3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = xd6.M0(2131743373, "UserRestrictionsApplyChanges");
                id idVar2 = alertDialog$Builder2.a;
                idVar2.S = M02;
                if (this.J0) {
                    idVar2.U = xd6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    idVar2.U = xd6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(xd6.M0(2131754201, "ApplyTheme"), new h92(this, (byte) 2));
                alertDialog$Builder2.g(xd6.M0(2131747299, "PassportDiscard"), new h92(this, (byte) 3));
                showDialog(idVar2);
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
            a77 a77Var = (a77) b00.g(1, arrayList);
            str = !TextUtils.isEmpty(a77Var.z) ? a77Var.z.toString() : !TextUtils.isEmpty(a77Var.v) ? a77Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = xd6.M0(2131742442, null);
        }
        this.f0.u(xd6.M0(2131742448, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:376:0x0449, code lost:
    
        if (gd2.y(0, r37.x0) != false) goto L125;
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
        final n92 n92Var;
        int i;
        int i2;
        Context context2;
        CharSequence charSequence;
        int i3;
        rsb rsbVar;
        int i4;
        CharSequence charSequence2;
        boolean z;
        CharSequence a1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final n92 n92Var2;
        float f;
        int i5;
        long j;
        long j2;
        boolean z2;
        String format;
        int i6;
        pob pobVar;
        pob pobVar2;
        int i7;
        int i8;
        pob pobVar3;
        pob pobVar4;
        pob pobVar5;
        pob pobVar6;
        TLRPC.ChatFull chatFull;
        int i9;
        int i10;
        Context context3;
        FrameLayout frameLayout;
        final n92 n92Var3;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.o();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        jy0 jy0Var = new jy0(this, context, (byte) 2);
        jy0Var.setOnTouchListener(new e02((byte) 3));
        this.fragmentView = jy0Var;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        f2a f2aVar = new f2a(context, this.x, this.resourceProvider, false);
        this.y = f2aVar;
        f2aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        jy0Var.addView(this.y, rwe.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(xd6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i11 = xrb.d6;
        vsb.h(i11, null, linearLayout2);
        u1Var.addView(this.d, rwe.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, rwe.o(-1, -2));
        mb0 mb0Var = new mb0((byte) 3, context, this);
        this.e = mb0Var;
        mb0Var.setRoundRadius(this.F0 ? hl.M(16.0f) : hl.M(32.0f));
        byte b2 = 4;
        if (this.D0 != null || gd2.d(this.x0)) {
            mb0 mb0Var2 = this.e;
            boolean z3 = xd6.a0;
            frameLayout2.addView(mb0Var2, rwe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            b81 b81Var = new b81(this, context, paint, b2);
            this.f = b81Var;
            boolean z4 = xd6.a0;
            frameLayout2.addView(b81Var, rwe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(hl.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = xd6.a0;
            frameLayout2.addView(radialProgressView2, rwe.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            r0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    byte b4 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j3 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i12 = chatPhoto2.dc_id;
                                        if (i12 != 0) {
                                            chatPhoto2.photo_big.dc_id = i12;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i13 = userProfilePhoto2.dc_id;
                                        if (i13 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i13;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = n92Var4.w0;
                            pob pobVar7 = n92Var4.I;
                            boolean z6 = pobVar7 != null && pobVar7.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j4;
                            ca2Var.o0 = z6;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b4);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
        } else {
            mb0 mb0Var3 = this.e;
            boolean z6 = xd6.a0;
            frameLayout2.addView(mb0Var3, rwe.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        vu3 vu3Var2 = new vu3(context, jy0Var, this);
        this.w = vu3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            vu3Var2.setHint(xd6.L0(2131752997));
        } else if (this.J0) {
            vu3Var2.setHint(xd6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            vu3Var2.setHint(xd6.M0(2131749168, "GroupName"));
            r22 = false;
        }
        vu3 vu3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        vu3Var3.setEnabled((chat != null || gd2.d(chat)) ? true : r22);
        vu3 vu3Var4 = this.w;
        vu3Var4.setFocusable(vu3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        vu3 vu3Var5 = this.w;
        boolean z7 = xd6.a0;
        frameLayout2.addView(vu3Var5, rwe.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, rwe.o(-1, -2));
        final byte b3 = 12;
        if (this.D0 != null || gd2.d(this.x0)) {
            l92 l92Var = new l92(context);
            this.c0 = l92Var;
            vsb.Q(l92Var, xrb.L0(r22), null, vsb.M(xrb.i6));
            this.c0.g(xrb.v6, xrb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    byte b4 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i12 = chatPhoto2.dc_id;
                                        if (i12 != 0) {
                                            chatPhoto2.photo_big.dc_id = i12;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i13 = userProfilePhoto2.dc_id;
                                        if (i13 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i13;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = n92Var4.w0;
                            pob pobVar7 = n92Var4.I;
                            boolean z62 = pobVar7 != null && pobVar7.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j4;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b4);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, rwe.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        vsb.E(this.F, xrb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i12 = xrb.G6;
        vsb.X(editTextBoldCursor2, i12, null);
        int i13 = r22;
        this.F.setPadding(i13, i13, i13, hl.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(xd6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || gd2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lq7.d4)});
        this.F.setHint(xd6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        vsb.u(this.F, i12);
        this.F.setCursorSize(hl.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, rwe.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, rwe.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new hi1((byte) 1));
        kga kgaVar = new kga(context);
        this.H = kgaVar;
        u1Var.addView(kgaVar, rwe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, rwe.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                pob pobVar7 = new pob(context);
                this.I = pobVar7;
                vsb.Q(pobVar7, xrb.L0(true), vsb.M(i11), vsb.M(xrb.i6));
                this.G.addView(this.I, rwe.o(-1, -2));
                final byte b4 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        byte b42 = 4;
                        mp5 mp5Var = null;
                        n92 n92Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", n92Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                lg2 lg2Var = new lg2(bundle);
                                lg2Var.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var);
                                break;
                            case 1:
                                k92 k92Var = n92Var4.R0;
                                long j32 = n92Var4.C0;
                                if (!n92Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, n92Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i122 = chatPhoto2.dc_id;
                                            if (i122 != 0) {
                                                chatPhoto2.photo_big.dc_id = i122;
                                            }
                                            TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, n92Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i132 = userProfilePhoto2.dc_id;
                                            if (i132 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i132;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", n92Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                lg2 lg2Var2 = new lg2(bundle2);
                                lg2Var2.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var2);
                                break;
                            case 3:
                                n92Var4.presentFragment(new qu0(n92Var4.w0));
                                break;
                            case 4:
                                n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                break;
                            case 5:
                                n92Var4.presentFragment(new yf1(n92Var4.x0));
                                break;
                            case 6:
                                n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", n92Var4.C0);
                                n92Var4.presentFragment(new xe1(bundle3));
                                break;
                            case 8:
                                n92Var4.presentFragment(new cc(n92Var4.C0));
                                break;
                            case 9:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                break;
                            case 10:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                break;
                            case 11:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                break;
                            case 12:
                                n92Var4.m0();
                                break;
                            case 13:
                                n92Var4.h0();
                                break;
                            case 14:
                                n92 n92Var5 = this.b;
                                jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                break;
                            case 15:
                                if (hl.I1(n92Var4)) {
                                    df6 df6Var = new df6(4);
                                    df6Var.m0 = -n92Var4.w0;
                                    TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    df6Var.M0 = new h92(n92Var4, (byte) 6);
                                    n92Var4.presentFragment(df6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = n92Var4.w0;
                                pob pobVar72 = n92Var4.I;
                                boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                ca2 ca2Var = new ca2(null);
                                ca2Var.N = new ArrayList();
                                ca2Var.O = new ArrayList();
                                ca2Var.Q = new ArrayList();
                                ca2Var.d0 = true;
                                ca2Var.g0 = new ArrayList();
                                ca2Var.p0 = new HashMap();
                                ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                ca2Var.t0 = false;
                                ca2Var.a0 = j4;
                                ca2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                ca2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ca2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ca2Var.c0(false);
                                    }
                                }
                                n92Var4.presentFragment(ca2Var);
                                break;
                            case 17:
                                long j5 = n92Var4.w0;
                                va2 va2Var = new va2(null);
                                va2Var.w = new ArrayList();
                                va2Var.P = false;
                                va2Var.Q = false;
                                va2Var.F = j5;
                                TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                va2Var.f = M02;
                                va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                va2Var.h = n92Var4.y0;
                                n92Var4.presentFragment(va2Var);
                                break;
                            case 18:
                                tm8 tm8Var = new tm8(n92Var4.w0);
                                tm8Var.s = new h92(n92Var4, b42);
                                n92Var4.presentFragment(tm8Var);
                                break;
                            case 19:
                                n92Var4.e0();
                                break;
                            case 20:
                                fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                fe5Var.c = n92Var4.M0;
                                fe5Var.m0 = n92Var4;
                                n92Var4.presentFragment(fe5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", n92Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                lg2 lg2Var3 = new lg2(bundle4);
                                lg2Var3.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var3);
                                break;
                            case 22:
                                lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                n92Var4.presentFragment(lm6Var);
                                break;
                            case 23:
                                if (!gd2.V(n92Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", n92Var4.w0);
                                    nd2 nd2Var = new nd2(bundle5);
                                    TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                    nd2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (nd2Var.a == null) {
                                            nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                        }
                                        nd2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            nd2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            nd2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            nd2Var.w = (byte) 1;
                                        }
                                    }
                                    n92Var4.presentFragment(nd2Var);
                                    break;
                                } else {
                                    n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = uv6.j(9, "chatMode");
                                j6.putLong("chat_id", n92Var4.w0);
                                j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                n92Var4.presentFragment(new cv1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                pob pobVar8 = new pob(context);
                this.J = pobVar8;
                vsb.Q(pobVar8, xrb.L0(true), vsb.M(i11), vsb.M(xrb.i6));
                this.G.addView(this.J, rwe.o(-1, -2));
                final byte b5 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        byte b42 = 4;
                        mp5 mp5Var = null;
                        n92 n92Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", n92Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                lg2 lg2Var = new lg2(bundle);
                                lg2Var.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var);
                                break;
                            case 1:
                                k92 k92Var = n92Var4.R0;
                                long j32 = n92Var4.C0;
                                if (!n92Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, n92Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i122 = chatPhoto2.dc_id;
                                            if (i122 != 0) {
                                                chatPhoto2.photo_big.dc_id = i122;
                                            }
                                            TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, n92Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i132 = userProfilePhoto2.dc_id;
                                            if (i132 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i132;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", n92Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                lg2 lg2Var2 = new lg2(bundle2);
                                lg2Var2.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var2);
                                break;
                            case 3:
                                n92Var4.presentFragment(new qu0(n92Var4.w0));
                                break;
                            case 4:
                                n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                break;
                            case 5:
                                n92Var4.presentFragment(new yf1(n92Var4.x0));
                                break;
                            case 6:
                                n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", n92Var4.C0);
                                n92Var4.presentFragment(new xe1(bundle3));
                                break;
                            case 8:
                                n92Var4.presentFragment(new cc(n92Var4.C0));
                                break;
                            case 9:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                break;
                            case 10:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                break;
                            case 11:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                break;
                            case 12:
                                n92Var4.m0();
                                break;
                            case 13:
                                n92Var4.h0();
                                break;
                            case 14:
                                n92 n92Var5 = this.b;
                                jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                break;
                            case 15:
                                if (hl.I1(n92Var4)) {
                                    df6 df6Var = new df6(4);
                                    df6Var.m0 = -n92Var4.w0;
                                    TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    df6Var.M0 = new h92(n92Var4, (byte) 6);
                                    n92Var4.presentFragment(df6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = n92Var4.w0;
                                pob pobVar72 = n92Var4.I;
                                boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                ca2 ca2Var = new ca2(null);
                                ca2Var.N = new ArrayList();
                                ca2Var.O = new ArrayList();
                                ca2Var.Q = new ArrayList();
                                ca2Var.d0 = true;
                                ca2Var.g0 = new ArrayList();
                                ca2Var.p0 = new HashMap();
                                ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                ca2Var.t0 = false;
                                ca2Var.a0 = j4;
                                ca2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                ca2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ca2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ca2Var.c0(false);
                                    }
                                }
                                n92Var4.presentFragment(ca2Var);
                                break;
                            case 17:
                                long j5 = n92Var4.w0;
                                va2 va2Var = new va2(null);
                                va2Var.w = new ArrayList();
                                va2Var.P = false;
                                va2Var.Q = false;
                                va2Var.F = j5;
                                TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                va2Var.f = M02;
                                va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                va2Var.h = n92Var4.y0;
                                n92Var4.presentFragment(va2Var);
                                break;
                            case 18:
                                tm8 tm8Var = new tm8(n92Var4.w0);
                                tm8Var.s = new h92(n92Var4, b42);
                                n92Var4.presentFragment(tm8Var);
                                break;
                            case 19:
                                n92Var4.e0();
                                break;
                            case 20:
                                fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                fe5Var.c = n92Var4.M0;
                                fe5Var.m0 = n92Var4;
                                n92Var4.presentFragment(fe5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", n92Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                lg2 lg2Var3 = new lg2(bundle4);
                                lg2Var3.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var3);
                                break;
                            case 22:
                                lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                n92Var4.presentFragment(lm6Var);
                                break;
                            case 23:
                                if (!gd2.V(n92Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", n92Var4.w0);
                                    nd2 nd2Var = new nd2(bundle5);
                                    TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                    nd2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (nd2Var.a == null) {
                                            nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                        }
                                        nd2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            nd2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            nd2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            nd2Var.w = (byte) 1;
                                        }
                                    }
                                    n92Var4.presentFragment(nd2Var);
                                    break;
                                } else {
                                    n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = uv6.j(9, "chatMode");
                                j6.putLong("chat_id", n92Var4.w0);
                                j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                n92Var4.presentFragment(new cv1(j6));
                                break;
                        }
                    }
                });
            }
            if (gd2.T(this.x0)) {
                if (this.J0 && gd2.y(1, this.x0)) {
                    charSequence = "";
                } else if (!this.J0) {
                    charSequence = "";
                }
                pob pobVar9 = new pob(context);
                this.K = pobVar9;
                vsb.Q(pobVar9, xrb.L0(true), vsb.M(i11), vsb.M(xrb.i6));
                this.G.addView(this.K, rwe.o(-1, -2));
                final byte b6 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        byte b42 = 4;
                        mp5 mp5Var = null;
                        n92 n92Var4 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", n92Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                lg2 lg2Var = new lg2(bundle);
                                lg2Var.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var);
                                break;
                            case 1:
                                k92 k92Var = n92Var4.R0;
                                long j32 = n92Var4.C0;
                                if (!n92Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, n92Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i122 = chatPhoto2.dc_id;
                                            if (i122 != 0) {
                                                chatPhoto2.photo_big.dc_id = i122;
                                            }
                                            TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, n92Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i132 = userProfilePhoto2.dc_id;
                                            if (i132 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i132;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", n92Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                lg2 lg2Var2 = new lg2(bundle2);
                                lg2Var2.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var2);
                                break;
                            case 3:
                                n92Var4.presentFragment(new qu0(n92Var4.w0));
                                break;
                            case 4:
                                n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                break;
                            case 5:
                                n92Var4.presentFragment(new yf1(n92Var4.x0));
                                break;
                            case 6:
                                n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", n92Var4.C0);
                                n92Var4.presentFragment(new xe1(bundle3));
                                break;
                            case 8:
                                n92Var4.presentFragment(new cc(n92Var4.C0));
                                break;
                            case 9:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                break;
                            case 10:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                break;
                            case 11:
                                n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                break;
                            case 12:
                                n92Var4.m0();
                                break;
                            case 13:
                                n92Var4.h0();
                                break;
                            case 14:
                                n92 n92Var5 = this.b;
                                jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                break;
                            case 15:
                                if (hl.I1(n92Var4)) {
                                    df6 df6Var = new df6(4);
                                    df6Var.m0 = -n92Var4.w0;
                                    TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    df6Var.M0 = new h92(n92Var4, (byte) 6);
                                    n92Var4.presentFragment(df6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = n92Var4.w0;
                                pob pobVar72 = n92Var4.I;
                                boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                ca2 ca2Var = new ca2(null);
                                ca2Var.N = new ArrayList();
                                ca2Var.O = new ArrayList();
                                ca2Var.Q = new ArrayList();
                                ca2Var.d0 = true;
                                ca2Var.g0 = new ArrayList();
                                ca2Var.p0 = new HashMap();
                                ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                ca2Var.t0 = false;
                                ca2Var.a0 = j4;
                                ca2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                ca2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ca2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ca2Var.c0(false);
                                    }
                                }
                                n92Var4.presentFragment(ca2Var);
                                break;
                            case 17:
                                long j5 = n92Var4.w0;
                                va2 va2Var = new va2(null);
                                va2Var.w = new ArrayList();
                                va2Var.P = false;
                                va2Var.Q = false;
                                va2Var.F = j5;
                                TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                va2Var.f = M02;
                                va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                va2Var.h = n92Var4.y0;
                                n92Var4.presentFragment(va2Var);
                                break;
                            case 18:
                                tm8 tm8Var = new tm8(n92Var4.w0);
                                tm8Var.s = new h92(n92Var4, b42);
                                n92Var4.presentFragment(tm8Var);
                                break;
                            case 19:
                                n92Var4.e0();
                                break;
                            case 20:
                                fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                fe5Var.c = n92Var4.M0;
                                fe5Var.m0 = n92Var4;
                                n92Var4.presentFragment(fe5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", n92Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                lg2 lg2Var3 = new lg2(bundle4);
                                lg2Var3.A0(n92Var4.y0);
                                n92Var4.presentFragment(lg2Var3);
                                break;
                            case 22:
                                lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                n92Var4.presentFragment(lm6Var);
                                break;
                            case 23:
                                if (!gd2.V(n92Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", n92Var4.w0);
                                    nd2 nd2Var = new nd2(bundle5);
                                    TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                    nd2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (nd2Var.a == null) {
                                            nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                        }
                                        nd2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            nd2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            nd2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            nd2Var.w = (byte) 1;
                                        }
                                    }
                                    n92Var4.presentFragment(nd2Var);
                                    break;
                                } else {
                                    n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = uv6.j(9, "chatMode");
                                j6.putLong("chat_id", n92Var4.w0);
                                j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                n92Var4.presentFragment(new cv1(j6));
                                break;
                        }
                    }
                });
                if (!gd2.V(this.x0) && this.J0 && gd2.y(1, this.x0)) {
                    pob pobVar10 = new pob(context);
                    this.L = pobVar10;
                    vsb.Q(pobVar10, xrb.L0(true), vsb.M(i11), vsb.M(xrb.i6));
                    this.L.s(xd6.L0(2131746815), charSequence, R.drawable.msg_markunread, true);
                    i9 = -1;
                    this.G.addView(this.L, rwe.o(-1, -2));
                    final byte b7 = 18;
                    this.L.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b7;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j4 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j4;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                } else {
                    i9 = -1;
                }
                if (gd2.V(this.x0) || !gd2.d(this.x0)) {
                    i = i11;
                    i10 = -2;
                } else {
                    i = i11;
                    i10 = -2;
                    q68 q68Var = new q68(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                    this.M = q68Var;
                    vsb.Q(q68Var, xrb.L0(true), vsb.M(i), vsb.M(xrb.i6));
                    this.G.addView(this.M, rwe.o(i9, -2));
                    final byte b8 = 19;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b8;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j4 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j4;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                }
                if (gd2.V(this.x0) || gd2.Y(this.x0)) {
                    context3 = context;
                    i2 = i10;
                    frameLayout = frameLayout2;
                    n92Var3 = this;
                } else {
                    long j4 = -this.x0.id;
                    pob pobVar11 = new pob(23, this.resourceProvider, context, false, true);
                    context3 = context;
                    this.N = pobVar11;
                    vsb.Q(pobVar11, xrb.L0(true), vsb.M(i), vsb.M(xrb.i6));
                    this.N.n(R.drawable.msg_translate, xd6.L0(2131752424), this.x0.autotranslation);
                    final byte b9 = 0;
                    getMessagesController().G0().a(j4, new ngc(this) { // from class: f92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = this;
                        }

                        @Override // ngc
                        public final void a(Object obj) {
                            byte b10 = b9;
                            n92 n92Var4 = this.b;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                            switch (b10) {
                                case 0:
                                    if (tL_premium_boostsStatus != null) {
                                        n92Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < n92Var4.getMessagesController().l4.d2.f() ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                    break;
                                default:
                                    n92Var4.M0 = tL_premium_boostsStatus;
                                    break;
                            }
                        }
                    });
                    this.G.addView(this.N, rwe.o(-1, -2));
                    i2 = -2;
                    frameLayout = frameLayout2;
                    n92Var3 = this;
                    this.N.setOnClickListener(new dg(this, new boolean[]{false}, j4, (byte) 2));
                }
                if (!n92Var3.J0 && gd2.w(2, n92Var3.x0) && (gd2.T(n92Var3.x0) || n92Var3.x0.creator)) {
                    pob pobVar12 = new pob(context3);
                    n92Var3.O = pobVar12;
                    vsb.Q(pobVar12, xrb.L0(true), vsb.M(i), vsb.M(xrb.i6));
                    n92Var3.G.addView(n92Var3.O, rwe.o(-1, i2));
                    n92Var3.O.setOnClickListener(new ub1((Object) n92Var3, (Object) context3, (byte) 15));
                }
                if (gd2.n0(n92Var3.x0) || !gd2.N(n92Var3.x0) || gd2.Y(n92Var3.x0)) {
                    n92Var = n92Var3;
                } else {
                    final byte b10 = 1;
                    ef7.s1(n92Var3.currentAccount).G0().a(-n92Var3.x0.id, new ngc(n92Var3) { // from class: f92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var3;
                        }

                        @Override // ngc
                        public final void a(Object obj) {
                            byte b102 = b10;
                            n92 n92Var4 = this.b;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                            switch (b102) {
                                case 0:
                                    if (tL_premium_boostsStatus != null) {
                                        n92Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < n92Var4.getMessagesController().l4.d2.f() ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                    break;
                                default:
                                    n92Var4.M0 = tL_premium_boostsStatus;
                                    break;
                            }
                        }
                    });
                    Context context4 = context3;
                    n92Var = this;
                    q68 q68Var2 = new q68(n92Var3.currentAccount, -n92Var3.x0.id, getResourceProvider(), context4);
                    n92Var.M = q68Var2;
                    vsb.Q(q68Var2, xrb.L0(true), vsb.M(i), vsb.M(xrb.i6));
                    n92Var.G.addView(n92Var.M, rwe.o(-1, i2));
                    final byte b11 = 20;
                    n92Var.M.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b11;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                }
                if (n92Var.J0 && n92Var.x0.creator) {
                    pob pobVar13 = new pob(23, null, context, false, true);
                    context2 = context;
                    n92Var.R = pobVar13;
                    vsb.Q(pobVar13, xrb.L0(true), vsb.M(i), vsb.M(xrb.i6));
                    n92Var.R.n(R.drawable.msg_topics, xd6.L0(2131752239), n92Var.F0);
                    n92Var.R.getCheckBox().setIcon(n92Var.G0 ? 0 : R.drawable.permission_locked);
                    n92Var.G.addView(n92Var.R, rwe.c(-2.0f, -1));
                    n92Var.R.setOnClickListener(new ub1((Object) n92Var, (Object) frameLayout, (byte) 16));
                } else {
                    context2 = context;
                }
                n92Var.s0();
            }
            charSequence = "";
            if (!gd2.V(this.x0)) {
            }
            i9 = -1;
            if (gd2.V(this.x0)) {
            }
            i = i11;
            i10 = -2;
            if (gd2.V(this.x0)) {
            }
            context3 = context;
            i2 = i10;
            frameLayout = frameLayout2;
            n92Var3 = this;
            if (!n92Var3.J0) {
                pob pobVar122 = new pob(context3);
                n92Var3.O = pobVar122;
                vsb.Q(pobVar122, xrb.L0(true), vsb.M(i), vsb.M(xrb.i6));
                n92Var3.G.addView(n92Var3.O, rwe.o(-1, i2));
                n92Var3.O.setOnClickListener(new ub1((Object) n92Var3, (Object) context3, (byte) 15));
            }
            if (gd2.n0(n92Var3.x0)) {
            }
            n92Var = n92Var3;
            if (n92Var.J0) {
            }
            context2 = context;
            n92Var.s0();
        } else {
            n92Var = this;
            i = i11;
            i2 = -2;
            context2 = context;
            charSequence = "";
        }
        n92Var.simpleActionBar.u();
        if (n92Var.D0 != null || gd2.d(n92Var.x0) || n92Var.O != null) {
            n92Var.a = n92Var.simpleActionBar.t(xd6.L0(2131745666));
        }
        if (n92Var.I == null && n92Var.O == null && n92Var.J == null && n92Var.K == null && n92Var.R == null) {
            i3 = -1;
        } else {
            fpb fpbVar = new fpb(12, n92Var.resourceProvider, context2);
            n92Var.Q = fpbVar;
            if (n92Var.R != null) {
                fpbVar.setText(xd6.L0(2131750540));
            } else {
                fpbVar.setFixedSize(12);
            }
            i3 = -1;
            u1Var.addView(n92Var.Q, rwe.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        n92Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(n92Var.S, rwe.o(i3, i2));
        final byte b12 = 8;
        if (n92Var.x0 != null) {
            pob pobVar14 = new pob(context2);
            n92Var.Y = pobVar14;
            hf0 L0 = xrb.L0(false);
            int i14 = xrb.i6;
            rsbVar = null;
            vsb.Q(pobVar14, L0, null, vsb.M(i14));
            pob pobVar15 = n92Var.Y;
            if (!gd2.T(n92Var.x0)) {
                TLRPC.Chat chat3 = n92Var.x0;
                if (!chat3.creator && (!gd2.N(chat3) || !gd2.d(n92Var.x0))) {
                    i6 = 8;
                    pobVar15.setVisibility(i6);
                    final byte b13 = 21;
                    n92Var.Y.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    pob pobVar16 = new pob(context2);
                    n92Var.W = pobVar16;
                    vsb.Q(pobVar16, xrb.L0(false), null, vsb.M(i14));
                    final byte b14 = 22;
                    n92Var.W.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    pob pobVar17 = new pob(context2);
                    n92Var.P = pobVar17;
                    vsb.Q(pobVar17, xrb.L0(false), null, vsb.M(i14));
                    final byte b15 = 23;
                    n92Var.P.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    if (gd2.y(28, n92Var.x0)) {
                        pob pobVar18 = new pob(context2);
                        n92Var.f0 = pobVar18;
                        vsb.Q(pobVar18, xrb.L0(false), null, vsb.M(i14));
                        final byte b16 = 24;
                        n92Var.f0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                            public final /* synthetic */ n92 b;

                            {
                                this.b = n92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b16;
                                byte b42 = 4;
                                mp5 mp5Var = null;
                                n92 n92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", n92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        lg2 lg2Var = new lg2(bundle);
                                        lg2Var.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var);
                                        break;
                                    case 1:
                                        k92 k92Var = n92Var4.R0;
                                        long j32 = n92Var4.C0;
                                        if (!n92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", n92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        lg2 lg2Var2 = new lg2(bundle2);
                                        lg2Var2.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var2);
                                        break;
                                    case 3:
                                        n92Var4.presentFragment(new qu0(n92Var4.w0));
                                        break;
                                    case 4:
                                        n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                        break;
                                    case 5:
                                        n92Var4.presentFragment(new yf1(n92Var4.x0));
                                        break;
                                    case 6:
                                        n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", n92Var4.C0);
                                        n92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        n92Var4.presentFragment(new cc(n92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                        break;
                                    case 12:
                                        n92Var4.m0();
                                        break;
                                    case 13:
                                        n92Var4.h0();
                                        break;
                                    case 14:
                                        n92 n92Var5 = this.b;
                                        jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hl.I1(n92Var4)) {
                                            df6 df6Var = new df6(4);
                                            df6Var.m0 = -n92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            df6Var.M0 = new h92(n92Var4, (byte) 6);
                                            n92Var4.presentFragment(df6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = n92Var4.w0;
                                        pob pobVar72 = n92Var4.I;
                                        boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                        ca2 ca2Var = new ca2(null);
                                        ca2Var.N = new ArrayList();
                                        ca2Var.O = new ArrayList();
                                        ca2Var.Q = new ArrayList();
                                        ca2Var.d0 = true;
                                        ca2Var.g0 = new ArrayList();
                                        ca2Var.p0 = new HashMap();
                                        ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                        ca2Var.t0 = false;
                                        ca2Var.a0 = j42;
                                        ca2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                        ca2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ca2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ca2Var.c0(false);
                                            }
                                        }
                                        n92Var4.presentFragment(ca2Var);
                                        break;
                                    case 17:
                                        long j5 = n92Var4.w0;
                                        va2 va2Var = new va2(null);
                                        va2Var.w = new ArrayList();
                                        va2Var.P = false;
                                        va2Var.Q = false;
                                        va2Var.F = j5;
                                        TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                        va2Var.f = M02;
                                        va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                        va2Var.h = n92Var4.y0;
                                        n92Var4.presentFragment(va2Var);
                                        break;
                                    case 18:
                                        tm8 tm8Var = new tm8(n92Var4.w0);
                                        tm8Var.s = new h92(n92Var4, b42);
                                        n92Var4.presentFragment(tm8Var);
                                        break;
                                    case 19:
                                        n92Var4.e0();
                                        break;
                                    case 20:
                                        fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                        fe5Var.c = n92Var4.M0;
                                        fe5Var.m0 = n92Var4;
                                        n92Var4.presentFragment(fe5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", n92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                        lg2 lg2Var3 = new lg2(bundle4);
                                        lg2Var3.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var3);
                                        break;
                                    case 22:
                                        lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                        lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                        n92Var4.presentFragment(lm6Var);
                                        break;
                                    case 23:
                                        if (!gd2.V(n92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", n92Var4.w0);
                                            nd2 nd2Var = new nd2(bundle5);
                                            TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                            nd2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (nd2Var.a == null) {
                                                    nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                                }
                                                nd2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    nd2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    nd2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    nd2Var.w = (byte) 1;
                                                }
                                            }
                                            n92Var4.presentFragment(nd2Var);
                                            break;
                                        } else {
                                            n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", n92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                        n92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                        n92Var.c0();
                    }
                    pob pobVar19 = new pob(context2);
                    n92Var.X = pobVar19;
                    final byte b17 = 0;
                    vsb.Q(pobVar19, xrb.L0(false), null, vsb.M(i14));
                    n92Var.X.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    pob pobVar20 = new pob(context2);
                    n92Var.U = pobVar20;
                    vsb.Q(pobVar20, xrb.L0(false), null, vsb.M(i14));
                    final byte b18 = 2;
                    n92Var.U.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b18;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    if (!gd2.V(n92Var.x0)) {
                        pob pobVar21 = new pob(context2);
                        n92Var.V = pobVar21;
                        vsb.Q(pobVar21, xrb.L0(false), null, vsb.M(i14));
                        final byte b19 = 3;
                        n92Var.V.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                            public final /* synthetic */ n92 b;

                            {
                                this.b = n92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b19;
                                byte b42 = 4;
                                mp5 mp5Var = null;
                                n92 n92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", n92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        lg2 lg2Var = new lg2(bundle);
                                        lg2Var.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var);
                                        break;
                                    case 1:
                                        k92 k92Var = n92Var4.R0;
                                        long j32 = n92Var4.C0;
                                        if (!n92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", n92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        lg2 lg2Var2 = new lg2(bundle2);
                                        lg2Var2.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var2);
                                        break;
                                    case 3:
                                        n92Var4.presentFragment(new qu0(n92Var4.w0));
                                        break;
                                    case 4:
                                        n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                        break;
                                    case 5:
                                        n92Var4.presentFragment(new yf1(n92Var4.x0));
                                        break;
                                    case 6:
                                        n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", n92Var4.C0);
                                        n92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        n92Var4.presentFragment(new cc(n92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                        break;
                                    case 12:
                                        n92Var4.m0();
                                        break;
                                    case 13:
                                        n92Var4.h0();
                                        break;
                                    case 14:
                                        n92 n92Var5 = this.b;
                                        jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hl.I1(n92Var4)) {
                                            df6 df6Var = new df6(4);
                                            df6Var.m0 = -n92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            df6Var.M0 = new h92(n92Var4, (byte) 6);
                                            n92Var4.presentFragment(df6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = n92Var4.w0;
                                        pob pobVar72 = n92Var4.I;
                                        boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                        ca2 ca2Var = new ca2(null);
                                        ca2Var.N = new ArrayList();
                                        ca2Var.O = new ArrayList();
                                        ca2Var.Q = new ArrayList();
                                        ca2Var.d0 = true;
                                        ca2Var.g0 = new ArrayList();
                                        ca2Var.p0 = new HashMap();
                                        ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                        ca2Var.t0 = false;
                                        ca2Var.a0 = j42;
                                        ca2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                        ca2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ca2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ca2Var.c0(false);
                                            }
                                        }
                                        n92Var4.presentFragment(ca2Var);
                                        break;
                                    case 17:
                                        long j5 = n92Var4.w0;
                                        va2 va2Var = new va2(null);
                                        va2Var.w = new ArrayList();
                                        va2Var.P = false;
                                        va2Var.Q = false;
                                        va2Var.F = j5;
                                        TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                        va2Var.f = M02;
                                        va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                        va2Var.h = n92Var4.y0;
                                        n92Var4.presentFragment(va2Var);
                                        break;
                                    case 18:
                                        tm8 tm8Var = new tm8(n92Var4.w0);
                                        tm8Var.s = new h92(n92Var4, b42);
                                        n92Var4.presentFragment(tm8Var);
                                        break;
                                    case 19:
                                        n92Var4.e0();
                                        break;
                                    case 20:
                                        fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                        fe5Var.c = n92Var4.M0;
                                        fe5Var.m0 = n92Var4;
                                        n92Var4.presentFragment(fe5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", n92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                        lg2 lg2Var3 = new lg2(bundle4);
                                        lg2Var3.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var3);
                                        break;
                                    case 22:
                                        lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                        lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                        n92Var4.presentFragment(lm6Var);
                                        break;
                                    case 23:
                                        if (!gd2.V(n92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", n92Var4.w0);
                                            nd2 nd2Var = new nd2(bundle5);
                                            TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                            nd2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (nd2Var.a == null) {
                                                    nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                                }
                                                nd2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    nd2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    nd2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    nd2Var.w = (byte) 1;
                                                }
                                            }
                                            n92Var4.presentFragment(nd2Var);
                                            break;
                                        } else {
                                            n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", n92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                        n92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    pob pobVar22 = new pob(context2);
                    n92Var.a0 = pobVar22;
                    pobVar22.o(R.drawable.menu_feature_premium, a0(xd6.L0(2131752438)), false);
                    vsb.Q(n92Var.a0, xrb.L0(false), null, vsb.M(i14));
                    final byte b20 = 4;
                    n92Var.a0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                        public final /* synthetic */ n92 b;

                        {
                            this.b = n92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b20;
                            byte b42 = 4;
                            mp5 mp5Var = null;
                            n92 n92Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", n92Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    lg2 lg2Var = new lg2(bundle);
                                    lg2Var.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var);
                                    break;
                                case 1:
                                    k92 k92Var = n92Var4.R0;
                                    long j32 = n92Var4.C0;
                                    if (!n92Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i122 = chatPhoto2.dc_id;
                                                if (i122 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i122;
                                                }
                                                TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, n92Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i132 = userProfilePhoto2.dc_id;
                                                if (i132 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i132;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", n92Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    lg2 lg2Var2 = new lg2(bundle2);
                                    lg2Var2.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var2);
                                    break;
                                case 3:
                                    n92Var4.presentFragment(new qu0(n92Var4.w0));
                                    break;
                                case 4:
                                    n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                    break;
                                case 5:
                                    n92Var4.presentFragment(new yf1(n92Var4.x0));
                                    break;
                                case 6:
                                    n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", n92Var4.C0);
                                    n92Var4.presentFragment(new xe1(bundle3));
                                    break;
                                case 8:
                                    n92Var4.presentFragment(new cc(n92Var4.C0));
                                    break;
                                case 9:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                    break;
                                case 12:
                                    n92Var4.m0();
                                    break;
                                case 13:
                                    n92Var4.h0();
                                    break;
                                case 14:
                                    n92 n92Var5 = this.b;
                                    jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (hl.I1(n92Var4)) {
                                        df6 df6Var = new df6(4);
                                        df6Var.m0 = -n92Var4.w0;
                                        TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        df6Var.M0 = new h92(n92Var4, (byte) 6);
                                        n92Var4.presentFragment(df6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = n92Var4.w0;
                                    pob pobVar72 = n92Var4.I;
                                    boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                    ca2 ca2Var = new ca2(null);
                                    ca2Var.N = new ArrayList();
                                    ca2Var.O = new ArrayList();
                                    ca2Var.Q = new ArrayList();
                                    ca2Var.d0 = true;
                                    ca2Var.g0 = new ArrayList();
                                    ca2Var.p0 = new HashMap();
                                    ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                    ca2Var.t0 = false;
                                    ca2Var.a0 = j42;
                                    ca2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                    ca2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ca2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ca2Var.c0(false);
                                        }
                                    }
                                    n92Var4.presentFragment(ca2Var);
                                    break;
                                case 17:
                                    long j5 = n92Var4.w0;
                                    va2 va2Var = new va2(null);
                                    va2Var.w = new ArrayList();
                                    va2Var.P = false;
                                    va2Var.Q = false;
                                    va2Var.F = j5;
                                    TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                    va2Var.f = M02;
                                    va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                    va2Var.h = n92Var4.y0;
                                    n92Var4.presentFragment(va2Var);
                                    break;
                                case 18:
                                    tm8 tm8Var = new tm8(n92Var4.w0);
                                    tm8Var.s = new h92(n92Var4, b42);
                                    n92Var4.presentFragment(tm8Var);
                                    break;
                                case 19:
                                    n92Var4.e0();
                                    break;
                                case 20:
                                    fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                    fe5Var.c = n92Var4.M0;
                                    fe5Var.m0 = n92Var4;
                                    n92Var4.presentFragment(fe5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", n92Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                    lg2 lg2Var3 = new lg2(bundle4);
                                    lg2Var3.A0(n92Var4.y0);
                                    n92Var4.presentFragment(lg2Var3);
                                    break;
                                case 22:
                                    lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                    lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                    n92Var4.presentFragment(lm6Var);
                                    break;
                                case 23:
                                    if (!gd2.V(n92Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", n92Var4.w0);
                                        nd2 nd2Var = new nd2(bundle5);
                                        TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                        nd2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (nd2Var.a == null) {
                                                nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                            }
                                            nd2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                nd2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                nd2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                nd2Var.w = (byte) 1;
                                            }
                                        }
                                        n92Var4.presentFragment(nd2Var);
                                        break;
                                    } else {
                                        n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = uv6.j(9, "chatMode");
                                    j6.putLong("chat_id", n92Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                    n92Var4.presentFragment(new cv1(j6));
                                    break;
                            }
                        }
                    });
                    n92Var.a0.setVisibility(8);
                    if (!gd2.T(n92Var.x0) || n92Var.x0.gigagroup) {
                        pob pobVar23 = new pob(context2);
                        n92Var.Z = pobVar23;
                        pobVar23.o(R.drawable.msg_log, xd6.L0(2131751036), false);
                        vsb.Q(n92Var.Z, xrb.L0(false), null, vsb.M(i14));
                        final byte b21 = 5;
                        n92Var.Z.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                            public final /* synthetic */ n92 b;

                            {
                                this.b = n92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                byte b42 = 4;
                                mp5 mp5Var = null;
                                n92 n92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", n92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        lg2 lg2Var = new lg2(bundle);
                                        lg2Var.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var);
                                        break;
                                    case 1:
                                        k92 k92Var = n92Var4.R0;
                                        long j32 = n92Var4.C0;
                                        if (!n92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", n92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        lg2 lg2Var2 = new lg2(bundle2);
                                        lg2Var2.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var2);
                                        break;
                                    case 3:
                                        n92Var4.presentFragment(new qu0(n92Var4.w0));
                                        break;
                                    case 4:
                                        n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                        break;
                                    case 5:
                                        n92Var4.presentFragment(new yf1(n92Var4.x0));
                                        break;
                                    case 6:
                                        n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", n92Var4.C0);
                                        n92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        n92Var4.presentFragment(new cc(n92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                        break;
                                    case 12:
                                        n92Var4.m0();
                                        break;
                                    case 13:
                                        n92Var4.h0();
                                        break;
                                    case 14:
                                        n92 n92Var5 = this.b;
                                        jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hl.I1(n92Var4)) {
                                            df6 df6Var = new df6(4);
                                            df6Var.m0 = -n92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            df6Var.M0 = new h92(n92Var4, (byte) 6);
                                            n92Var4.presentFragment(df6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = n92Var4.w0;
                                        pob pobVar72 = n92Var4.I;
                                        boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                        ca2 ca2Var = new ca2(null);
                                        ca2Var.N = new ArrayList();
                                        ca2Var.O = new ArrayList();
                                        ca2Var.Q = new ArrayList();
                                        ca2Var.d0 = true;
                                        ca2Var.g0 = new ArrayList();
                                        ca2Var.p0 = new HashMap();
                                        ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                        ca2Var.t0 = false;
                                        ca2Var.a0 = j42;
                                        ca2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                        ca2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ca2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ca2Var.c0(false);
                                            }
                                        }
                                        n92Var4.presentFragment(ca2Var);
                                        break;
                                    case 17:
                                        long j5 = n92Var4.w0;
                                        va2 va2Var = new va2(null);
                                        va2Var.w = new ArrayList();
                                        va2Var.P = false;
                                        va2Var.Q = false;
                                        va2Var.F = j5;
                                        TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                        va2Var.f = M02;
                                        va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                        va2Var.h = n92Var4.y0;
                                        n92Var4.presentFragment(va2Var);
                                        break;
                                    case 18:
                                        tm8 tm8Var = new tm8(n92Var4.w0);
                                        tm8Var.s = new h92(n92Var4, b42);
                                        n92Var4.presentFragment(tm8Var);
                                        break;
                                    case 19:
                                        n92Var4.e0();
                                        break;
                                    case 20:
                                        fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                        fe5Var.c = n92Var4.M0;
                                        fe5Var.m0 = n92Var4;
                                        n92Var4.presentFragment(fe5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", n92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                        lg2 lg2Var3 = new lg2(bundle4);
                                        lg2Var3.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var3);
                                        break;
                                    case 22:
                                        lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                        lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                        n92Var4.presentFragment(lm6Var);
                                        break;
                                    case 23:
                                        if (!gd2.V(n92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", n92Var4.w0);
                                            nd2 nd2Var = new nd2(bundle5);
                                            TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                            nd2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (nd2Var.a == null) {
                                                    nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                                }
                                                nd2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    nd2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    nd2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    nd2Var.w = (byte) 1;
                                                }
                                            }
                                            n92Var4.presentFragment(nd2Var);
                                            break;
                                        } else {
                                            n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", n92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                        n92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (gd2.R(n92Var.x0)) {
                        pob pobVar24 = new pob(context2);
                        n92Var.b0 = pobVar24;
                        pobVar24.o(R.drawable.msg_stats, xd6.L0(2131744540), true);
                        vsb.Q(n92Var.b0, xrb.L0(false), null, vsb.M(i14));
                        final byte b22 = 6;
                        n92Var.b0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                            public final /* synthetic */ n92 b;

                            {
                                this.b = n92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b22;
                                byte b42 = 4;
                                mp5 mp5Var = null;
                                n92 n92Var4 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", n92Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        lg2 lg2Var = new lg2(bundle);
                                        lg2Var.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var);
                                        break;
                                    case 1:
                                        k92 k92Var = n92Var4.R0;
                                        long j32 = n92Var4.C0;
                                        if (!n92Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i122 = chatPhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i122;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, n92Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i132 = userProfilePhoto2.dc_id;
                                                    if (i132 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i132;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", n92Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        lg2 lg2Var2 = new lg2(bundle2);
                                        lg2Var2.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var2);
                                        break;
                                    case 3:
                                        n92Var4.presentFragment(new qu0(n92Var4.w0));
                                        break;
                                    case 4:
                                        n92Var4.presentFragment(new pg1(-n92Var4.w0));
                                        break;
                                    case 5:
                                        n92Var4.presentFragment(new yf1(n92Var4.x0));
                                        break;
                                    case 6:
                                        n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", n92Var4.C0);
                                        n92Var4.presentFragment(new xe1(bundle3));
                                        break;
                                    case 8:
                                        n92Var4.presentFragment(new cc(n92Var4.C0));
                                        break;
                                    case 9:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                                        break;
                                    case 12:
                                        n92Var4.m0();
                                        break;
                                    case 13:
                                        n92Var4.h0();
                                        break;
                                    case 14:
                                        n92 n92Var5 = this.b;
                                        jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (hl.I1(n92Var4)) {
                                            df6 df6Var = new df6(4);
                                            df6Var.m0 = -n92Var4.w0;
                                            TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            df6Var.M0 = new h92(n92Var4, (byte) 6);
                                            n92Var4.presentFragment(df6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = n92Var4.w0;
                                        pob pobVar72 = n92Var4.I;
                                        boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                                        ca2 ca2Var = new ca2(null);
                                        ca2Var.N = new ArrayList();
                                        ca2Var.O = new ArrayList();
                                        ca2Var.Q = new ArrayList();
                                        ca2Var.d0 = true;
                                        ca2Var.g0 = new ArrayList();
                                        ca2Var.p0 = new HashMap();
                                        ca2Var.r0 = new p92(ca2Var, (byte) 5);
                                        ca2Var.t0 = false;
                                        ca2Var.a0 = j42;
                                        ca2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = n92Var4.y0;
                                        ca2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ca2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ca2Var.c0(false);
                                            }
                                        }
                                        n92Var4.presentFragment(ca2Var);
                                        break;
                                    case 17:
                                        long j5 = n92Var4.w0;
                                        va2 va2Var = new va2(null);
                                        va2Var.w = new ArrayList();
                                        va2Var.P = false;
                                        va2Var.Q = false;
                                        va2Var.F = j5;
                                        TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                                        va2Var.f = M02;
                                        va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                                        va2Var.h = n92Var4.y0;
                                        n92Var4.presentFragment(va2Var);
                                        break;
                                    case 18:
                                        tm8 tm8Var = new tm8(n92Var4.w0);
                                        tm8Var.s = new h92(n92Var4, b42);
                                        n92Var4.presentFragment(tm8Var);
                                        break;
                                    case 19:
                                        n92Var4.e0();
                                        break;
                                    case 20:
                                        fe5 fe5Var = new fe5(-n92Var4.x0.id);
                                        fe5Var.c = n92Var4.M0;
                                        fe5Var.m0 = n92Var4;
                                        n92Var4.presentFragment(fe5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", n92Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                                        lg2 lg2Var3 = new lg2(bundle4);
                                        lg2Var3.A0(n92Var4.y0);
                                        n92Var4.presentFragment(lg2Var3);
                                        break;
                                    case 22:
                                        lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = n92Var4.y0;
                                        lm6Var.l0(chatFull7, chatFull7.exported_invite);
                                        n92Var4.presentFragment(lm6Var);
                                        break;
                                    case 23:
                                        if (!gd2.V(n92Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", n92Var4.w0);
                                            nd2 nd2Var = new nd2(bundle5);
                                            TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                            nd2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (nd2Var.a == null) {
                                                    nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                                }
                                                nd2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    nd2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    nd2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    nd2Var.w = (byte) 1;
                                                }
                                            }
                                            n92Var4.presentFragment(nd2Var);
                                            break;
                                        } else {
                                            n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = uv6.j(9, "chatMode");
                                        j6.putLong("chat_id", n92Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                                        n92Var4.presentFragment(new cv1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    n92Var.S.addView(n92Var.P, rwe.o(-1, -2));
                    pobVar = n92Var.f0;
                    if (pobVar != null) {
                        n92Var.S.addView(pobVar, rwe.o(-1, -2));
                    }
                    if (!n92Var.J0 && !n92Var.x0.gigagroup) {
                        n92Var.S.addView(n92Var.Y, rwe.o(-1, -2));
                    }
                    if (!n92Var.J0) {
                        n92Var.S.addView(n92Var.W, rwe.o(-1, -2));
                    }
                    n92Var.S.addView(n92Var.X, rwe.o(-1, -2));
                    n92Var.S.addView(n92Var.U, rwe.o(-1, -2));
                    pobVar2 = n92Var.V;
                    if (pobVar2 != null && (chatFull = n92Var.y0) != null && chatFull.requests_pending > 0) {
                        n92Var.S.addView(pobVar2, rwe.o(-1, -2));
                    }
                    if (n92Var.J0) {
                        n92Var.S.addView(n92Var.W, rwe.o(-1, -2));
                    }
                    if (!n92Var.J0 || n92Var.x0.gigagroup) {
                        i7 = -2;
                        i8 = -1;
                        n92Var.S.addView(n92Var.Y, rwe.o(-1, -2));
                    } else {
                        i7 = -2;
                        i8 = -1;
                    }
                    pobVar3 = n92Var.b0;
                    if (pobVar3 != null) {
                        n92Var.S.addView(pobVar3, rwe.o(i8, i7));
                    }
                    pobVar4 = n92Var.Z;
                    if (pobVar4 != null) {
                        n92Var.S.addView(pobVar4, rwe.o(i8, i7));
                    }
                    pobVar5 = n92Var.a0;
                    if (pobVar5 != null) {
                        n92Var.S.addView(pobVar5, rwe.o(i8, i7));
                    }
                    if (n92Var.a0 != null && n92Var.getMessagesController().l4.L2.f() && gd2.V(n92Var.x0)) {
                        n92Var.a0.setVisibility(0);
                    }
                    pobVar6 = n92Var.Z;
                    if (pobVar6 != null) {
                        pob pobVar25 = n92Var.a0;
                        pobVar6.setNeedDivider(pobVar25 != null && pobVar25.getVisibility() == 0);
                    }
                }
            }
            i6 = 0;
            pobVar15.setVisibility(i6);
            final byte b132 = 21;
            n92Var.Y.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            pob pobVar162 = new pob(context2);
            n92Var.W = pobVar162;
            vsb.Q(pobVar162, xrb.L0(false), null, vsb.M(i14));
            final byte b142 = 22;
            n92Var.W.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            pob pobVar172 = new pob(context2);
            n92Var.P = pobVar172;
            vsb.Q(pobVar172, xrb.L0(false), null, vsb.M(i14));
            final byte b152 = 23;
            n92Var.P.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            if (gd2.y(28, n92Var.x0)) {
            }
            pob pobVar192 = new pob(context2);
            n92Var.X = pobVar192;
            final byte b172 = 0;
            vsb.Q(pobVar192, xrb.L0(false), null, vsb.M(i14));
            n92Var.X.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            pob pobVar202 = new pob(context2);
            n92Var.U = pobVar202;
            vsb.Q(pobVar202, xrb.L0(false), null, vsb.M(i14));
            final byte b182 = 2;
            n92Var.U.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b182;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            if (!gd2.V(n92Var.x0)) {
            }
            pob pobVar222 = new pob(context2);
            n92Var.a0 = pobVar222;
            pobVar222.o(R.drawable.menu_feature_premium, a0(xd6.L0(2131752438)), false);
            vsb.Q(n92Var.a0, xrb.L0(false), null, vsb.M(i14));
            final byte b202 = 4;
            n92Var.a0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            n92Var.a0.setVisibility(8);
            if (!gd2.T(n92Var.x0)) {
            }
            pob pobVar232 = new pob(context2);
            n92Var.Z = pobVar232;
            pobVar232.o(R.drawable.msg_log, xd6.L0(2131751036), false);
            vsb.Q(n92Var.Z, xrb.L0(false), null, vsb.M(i14));
            final byte b212 = 5;
            n92Var.Z.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b212;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            if (gd2.R(n92Var.x0)) {
            }
            n92Var.S.addView(n92Var.P, rwe.o(-1, -2));
            pobVar = n92Var.f0;
            if (pobVar != null) {
            }
            if (!n92Var.J0) {
                n92Var.S.addView(n92Var.Y, rwe.o(-1, -2));
            }
            if (!n92Var.J0) {
            }
            n92Var.S.addView(n92Var.X, rwe.o(-1, -2));
            n92Var.S.addView(n92Var.U, rwe.o(-1, -2));
            pobVar2 = n92Var.V;
            if (pobVar2 != null) {
                n92Var.S.addView(pobVar2, rwe.o(-1, -2));
            }
            if (n92Var.J0) {
            }
            if (n92Var.J0) {
            }
            i7 = -2;
            i8 = -1;
            n92Var.S.addView(n92Var.Y, rwe.o(-1, -2));
            pobVar3 = n92Var.b0;
            if (pobVar3 != null) {
            }
            pobVar4 = n92Var.Z;
            if (pobVar4 != null) {
            }
            pobVar5 = n92Var.a0;
            if (pobVar5 != null) {
            }
            if (n92Var.a0 != null) {
                n92Var.a0.setVisibility(0);
            }
            pobVar6 = n92Var.Z;
            if (pobVar6 != null) {
            }
        } else {
            rsbVar = null;
        }
        if (n92Var.D0 != null) {
            pob pobVar26 = new pob(context2);
            n92Var.l0 = pobVar26;
            hf0 L02 = xrb.L0(false);
            int i15 = xrb.i6;
            vsb.Q(pobVar26, L02, rsbVar, vsb.M(i15));
            n92Var.l0.setPrioritizeTitleOverValue(true);
            n92Var.S.addView(n92Var.l0, rwe.o(-1, -2));
            final byte b23 = 7;
            n92Var.l0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            n92Var.v0();
            pob pobVar27 = new pob(context2);
            n92Var.o0 = pobVar27;
            vsb.Q(pobVar27, xrb.L0(false), rsbVar, vsb.M(i15));
            n92Var.o0.s(a0(xd6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            n92Var.S.addView(n92Var.o0, rwe.o(-1, -2));
            n92Var.o0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b12;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            n92Var.o0.h(45, n92Var.E0 == null, false);
            TLRPC.UserFull userFull = n92Var.E0;
            if (userFull != null) {
                pob pobVar28 = n92Var.o0;
                if (userFull.starref_program == null) {
                    format = xd6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                pobVar28.w(format, z2);
            }
            if (!n92Var.getMessagesController().l4.K2.f()) {
                n92Var.o0.setVisibility(8);
            }
            pob pobVar29 = new pob(context2);
            n92Var.p0 = pobVar29;
            vsb.Q(pobVar29, xrb.L0(false), rsbVar, vsb.M(i15));
            n92Var.p0.o(R.drawable.msg_log, xd6.L0(2131753077), true);
            n92Var.S.addView(n92Var.p0, rwe.o(-1, -2));
            final byte b24 = 9;
            n92Var.p0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            pob pobVar30 = new pob(context2);
            n92Var.q0 = pobVar30;
            vsb.Q(pobVar30, xrb.L0(false), rsbVar, vsb.M(i15));
            n92Var.q0.o(R.drawable.msg_media, xd6.L0(2131753078), true);
            n92Var.S.addView(n92Var.q0, rwe.o(-1, -2));
            final byte b25 = 10;
            n92Var.q0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            pob pobVar31 = new pob(context2);
            n92Var.r0 = pobVar31;
            vsb.Q(pobVar31, xrb.L0(false), rsbVar, vsb.M(i15));
            n92Var.r0.o(R.drawable.msg_bot, xd6.L0(2131753086), true);
            n92Var.S.addView(n92Var.r0, rwe.o(-1, -2));
            final byte b26 = 11;
            n92Var.r0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = n92Var.x0;
        if (chat4 != null) {
            if (!gd2.N(chat4)) {
                n92Var.S.setVisibility(8);
                n92Var.H.setVisibility(8);
            }
            u1Var.addView(new kga(context2), rwe.o(-1, -2));
        } else if (n92Var.D0 != null) {
            n92Var.s0 = new fpb(12, n92Var.resourceProvider, context2);
            String L03 = xd6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new m92((byte) 0), indexOf, indexOf + 10, 33);
            }
            n92Var.s0.setText(valueOf);
            u1Var.addView(n92Var.s0, rwe.o(-1, -2));
            pob pobVar32 = new pob(context2);
            n92Var.u0 = pobVar32;
            hf0 L04 = xrb.L0(true);
            rsb M = vsb.M(i);
            int i16 = xrb.i6;
            vsb.Q(pobVar32, L04, M, vsb.M(i16));
            n92Var.u0.o(R.drawable.menu_factcheck, xd6.L0(2131752902), false);
            pob pobVar33 = n92Var.u0;
            int i17 = xrb.q6;
            pobVar33.g(i17, i17);
            u1Var.addView(n92Var.u0, rwe.o(-1, -2));
            final byte b27 = 13;
            n92Var.u0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j5 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j5;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j5));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = uv6.j(9, "chatMode");
                            j6.putLong("chat_id", n92Var4.w0);
                            j6.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j6));
                            break;
                    }
                }
            });
            fpb fpbVar2 = new fpb(12, n92Var.resourceProvider, context2);
            n92Var.t0 = fpbVar2;
            fpbVar2.setFixedSize(12);
            u1Var.addView(n92Var.t0, rwe.o(-1, -2));
            pob pobVar34 = n92Var.u0;
            TLRPC.UserFull userFull2 = n92Var.E0;
            pobVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            fpb fpbVar3 = n92Var.t0;
            TLRPC.UserFull userFull3 = n92Var.E0;
            fpbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = n92Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                n92Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(n92Var.T, rwe.o(-1, -2));
                oh5 oh5Var = new oh5(context2);
                oh5Var.setText(xd6.L0(2131753097));
                n92Var.T.addView(oh5Var, rwe.o(-1, -2));
                pob pobVar35 = new pob(context2);
                n92Var.m0 = pobVar35;
                vsb.Q(pobVar35, xrb.L0(false), rsbVar, vsb.M(i16));
                n92Var.m0.setPrioritizeTitleOverValue(true);
                n92Var.T.addView(n92Var.m0, rwe.o(-1, -2));
                final kt0 g = kt0.g(n92Var.currentAccount);
                final byte b28 = 0;
                n92Var.m0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: c92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = n92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        kt0 kt0Var = g;
                        n92 n92Var4 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = n92Var4.C0;
                                if (kt0Var.h(j5, false) != null) {
                                    n92Var4.presentFragment(new at0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = n92Var4.C0;
                                if (kt0Var.h(j6, false) != null) {
                                    n92Var4.presentFragment(new at0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) hl.p0((int) d, 0));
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
                            n92Var.m0.s(xd6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i16;
                    charSequence2 = charSequence;
                    n92Var.m0.s(xd6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new gd6(hl.M(30.0f), n92Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    n92Var.m0.s(xd6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i16;
                    charSequence2 = charSequence;
                }
                n92Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                pob pobVar36 = new pob(context2);
                n92Var.n0 = pobVar36;
                vsb.Q(pobVar36, xrb.L0(false), null, vsb.M(i4));
                final byte b29 = 1;
                n92Var.n0.setPrioritizeTitleOverValue(true);
                n92Var.T.addView(n92Var.n0, rwe.o(-1, -2));
                n92Var.n0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: c92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = n92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        kt0 kt0Var = g;
                        n92 n92Var4 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = n92Var4.C0;
                                if (kt0Var.h(j5, false) != null) {
                                    n92Var4.presentFragment(new at0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = n92Var4.C0;
                                if (kt0Var.h(j6, false) != null) {
                                    n92Var4.presentFragment(new at0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    pob pobVar37 = n92Var.n0;
                    String L05 = xd6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        a1 = charSequence2;
                        z = false;
                    } else {
                        z = false;
                        a1 = h3b.a1(false, TextUtils.concat("XTR", h3b.H0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    pobVar37.s(L05, a1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new gd6(hl.M(30.0f), n92Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    n92Var.n0.s(xd6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                n92Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                fpb fpbVar4 = new fpb(12, n92Var.getResourceProvider(), context2);
                fpbVar4.setFixedSize(12);
                fpbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(fpbVar4, rwe.o(-1, 12));
                n92Var.T.setVisibility((n92Var.n0.getVisibility() == 0 || n92Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = n92Var.x0;
        if ((chat5 == null || !chat5.creator) && !((user = n92Var.D0) != null && user.bot && user.bot_can_edit)) {
            n92Var2 = n92Var;
            f = -2.0f;
            i5 = -2;
        } else {
            if (chat5 != null) {
                j = chat5.linked_community_id;
                j2 = -chat5.id;
            } else {
                TLRPC.User user3 = n92Var.D0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j2;
            final long j6 = j;
            final boolean z8 = n92Var.D0 != null;
            if (j6 != 0) {
                jo2 jo2Var = new jo2(context2, n92Var.resourceProvider);
                n92Var.h0 = jo2Var;
                jo2Var.a(n92Var.currentAccount, n92Var.getMessagesController().M0(Long.valueOf(j6)));
                jo2 jo2Var2 = n92Var.h0;
                final byte b30 = 0;
                hf0 L06 = xrb.L0(false);
                int i19 = xrb.i6;
                vsb.Q(jo2Var2, L06, null, vsb.M(i19));
                n92Var.h0.setOnClickListener(new View.OnClickListener(n92Var) { // from class: d92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = n92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b30) {
                            case 0:
                                n92 n92Var4 = this.b;
                                ef7 messagesController = n92Var4.getMessagesController();
                                long j7 = j6;
                                if (!gd2.N(messagesController.M0(Long.valueOf(j7)))) {
                                    n92Var4.showDialog(new hp2(n92Var4, j7, null, null));
                                    break;
                                } else {
                                    n92Var4.presentFragment(new ho2(uv6.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new ao2(uv6.k(j6, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(n92Var.h0, rwe.o(-1, -2));
                pob pobVar38 = new pob(context2);
                n92Var.j0 = pobVar38;
                pobVar38.o(R.drawable.outline_community_remove_24, xd6.L0(z8 ? 2131751841 : n92Var.J0 ? 2131751840 : 2131751839), false);
                pob pobVar39 = n92Var.j0;
                int i20 = xrb.p7;
                pobVar39.g(i20, i20);
                vsb.Q(n92Var.j0, xrb.L0(false), null, vsb.M(i19));
                n92Var2 = n92Var;
                i5 = -2;
                f = -2.0f;
                n92Var.j0.setOnClickListener(new View.OnClickListener() { // from class: e92
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M0 = xd6.M0(2131751872, null);
                        n92 n92Var4 = n92.this;
                        jj.s0(n92Var4, M0, xd6.M0(z8 ? 2131751874 : n92Var4.J0 ? 2131751873 : 2131751871, null), xd6.M0(2131746040, null), true, new w20(n92Var4, j5, j6, (byte) 2));
                    }
                });
                u1Var.addView(n92Var2.j0, rwe.o(-1, -2));
                fpb fpbVar5 = new fpb(12, n92Var2.getResourceProvider(), context2);
                n92Var2.k0 = fpbVar5;
                fpbVar5.setFixedSize(14);
                n92Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(n92Var2.k0, rwe.o(-1, 14));
            } else {
                n92Var2 = n92Var;
                f = -2.0f;
                i5 = -2;
                pob pobVar40 = new pob(context2);
                n92Var2.g0 = pobVar40;
                pobVar40.g(xrb.v6, xrb.u6);
                vsb.V(n92Var2.g0.getTextView(), xrb.Zl);
                vsb.Q(n92Var2.g0, xrb.L0(false), null, vsb.M(xrb.i6));
                n92Var2.g0.o(R.drawable.msg_groups, xd6.L0(z8 ? 2131751938 : n92Var2.J0 ? 2131751936 : 2131751933), false);
                final byte b31 = 1;
                n92Var2.g0.setOnClickListener(new View.OnClickListener(n92Var2) { // from class: d92
                    public final /* synthetic */ n92 b;

                    {
                        this.b = n92Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b31) {
                            case 0:
                                n92 n92Var4 = this.b;
                                ef7 messagesController = n92Var4.getMessagesController();
                                long j7 = j5;
                                if (!gd2.N(messagesController.M0(Long.valueOf(j7)))) {
                                    n92Var4.showDialog(new hp2(n92Var4, j7, null, null));
                                    break;
                                } else {
                                    n92Var4.presentFragment(new ho2(uv6.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new ao2(uv6.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                fpb fpbVar6 = new fpb(12, n92Var2.resourceProvider, context2);
                n92Var2.i0 = fpbVar6;
                fpbVar6.setText(xd6.L0(z8 ? 2131751937 : n92Var2.J0 ? 2131751935 : 2131751932));
                u1Var.addView(n92Var2.g0, rwe.o(-1, -2));
                u1Var.addView(n92Var2.i0, rwe.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = n92Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            n92Var2.d0 = frameLayout3;
            u1Var.addView(frameLayout3, rwe.o(-1, i5));
            oqb oqbVar = new oqb(context2);
            n92Var2.e0 = oqbVar;
            vsb.X(oqbVar.getTextView(), xrb.p7, null);
            vsb.Q(n92Var2.e0, xrb.L0(false), null, vsb.M(xrb.i6));
            if (n92Var2.D0 != null) {
                n92Var2.e0.b(xd6.L0(2131751523), false);
            } else {
                boolean z9 = n92Var2.J0;
                oqb oqbVar2 = n92Var2.e0;
                if (z9) {
                    oqbVar2.b(xd6.L0(2131752388), false);
                } else {
                    oqbVar2.b(xd6.L0(2131751529), false);
                }
            }
            n92Var2.d0.addView(n92Var2.e0, rwe.c(f, -1));
            final byte b32 = 14;
            n92Var2.e0.setOnClickListener(new View.OnClickListener(n92Var2) { // from class: b92
                public final /* synthetic */ n92 b;

                {
                    this.b = n92Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b322 = b32;
                    byte b42 = 4;
                    mp5 mp5Var = null;
                    n92 n92Var4 = this.b;
                    switch (b322) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", n92Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            lg2 lg2Var = new lg2(bundle);
                            lg2Var.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var);
                            break;
                        case 1:
                            k92 k92Var = n92Var4.R0;
                            long j32 = n92Var4.C0;
                            if (!n92Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : n92Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = n92Var4.getMessagesController().M0(Long.valueOf(n92Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i122 = chatPhoto2.dc_id;
                                        if (i122 != 0) {
                                            chatPhoto2.photo_big.dc_id = i122;
                                        }
                                        TLRPC.ChatFull chatFull4 = n92Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mp5Var = mp5.j(n92Var4.y0.chat_photo.video_sizes.get(0), n92Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, mp5Var, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, n92Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i132 = userProfilePhoto2.dc_id;
                                        if (i132 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i132;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, k92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", n92Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            lg2 lg2Var2 = new lg2(bundle2);
                            lg2Var2.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var2);
                            break;
                        case 3:
                            n92Var4.presentFragment(new qu0(n92Var4.w0));
                            break;
                        case 4:
                            n92Var4.presentFragment(new pg1(-n92Var4.w0));
                            break;
                        case 5:
                            n92Var4.presentFragment(new yf1(n92Var4.x0));
                            break;
                        case 6:
                            n92Var4.presentFragment(q5b.d0(n92Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", n92Var4.C0);
                            n92Var4.presentFragment(new xe1(bundle3));
                            break;
                        case 8:
                            n92Var4.presentFragment(new cc(n92Var4.C0));
                            break;
                        case 9:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-intro");
                            break;
                        case 10:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0) + "-commands");
                            break;
                        case 11:
                            n01.u(view.getContext(), "https://t.me/BotFather?start=" + n92.d0(n92Var4.D0));
                            break;
                        case 12:
                            n92Var4.m0();
                            break;
                        case 13:
                            n92Var4.h0();
                            break;
                        case 14:
                            n92 n92Var5 = this.b;
                            jj.r(n92Var5, false, n92Var5.x0, null, false, true, true, false, new h92(n92Var5, (byte) 7));
                            break;
                        case 15:
                            if (hl.I1(n92Var4)) {
                                df6 df6Var = new df6(4);
                                df6Var.m0 = -n92Var4.w0;
                                TLRPC.ChatFull chatFull5 = n92Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        df6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                df6Var.M0 = new h92(n92Var4, (byte) 6);
                                n92Var4.presentFragment(df6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = n92Var4.w0;
                            pob pobVar72 = n92Var4.I;
                            boolean z62 = pobVar72 != null && pobVar72.getVisibility() == 0;
                            ca2 ca2Var = new ca2(null);
                            ca2Var.N = new ArrayList();
                            ca2Var.O = new ArrayList();
                            ca2Var.Q = new ArrayList();
                            ca2Var.d0 = true;
                            ca2Var.g0 = new ArrayList();
                            ca2Var.p0 = new HashMap();
                            ca2Var.r0 = new p92(ca2Var, (byte) 5);
                            ca2Var.t0 = false;
                            ca2Var.a0 = j42;
                            ca2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = n92Var4.y0;
                            ca2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ca2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ca2Var.c0(false);
                                }
                            }
                            n92Var4.presentFragment(ca2Var);
                            break;
                        case 17:
                            long j52 = n92Var4.w0;
                            va2 va2Var = new va2(null);
                            va2Var.w = new ArrayList();
                            va2Var.P = false;
                            va2Var.Q = false;
                            va2Var.F = j52;
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(j52));
                            va2Var.f = M02;
                            va2Var.s = gd2.T(M02) && !va2Var.f.megagroup;
                            va2Var.h = n92Var4.y0;
                            n92Var4.presentFragment(va2Var);
                            break;
                        case 18:
                            tm8 tm8Var = new tm8(n92Var4.w0);
                            tm8Var.s = new h92(n92Var4, b42);
                            n92Var4.presentFragment(tm8Var);
                            break;
                        case 19:
                            n92Var4.e0();
                            break;
                        case 20:
                            fe5 fe5Var = new fe5(-n92Var4.x0.id);
                            fe5Var.c = n92Var4.M0;
                            fe5Var.m0 = n92Var4;
                            n92Var4.presentFragment(fe5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", n92Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(n92Var4.J0 || n92Var4.x0.gigagroup) || gd2.Y(n92Var4.x0)) ? 3 : 0);
                            lg2 lg2Var3 = new lg2(bundle4);
                            lg2Var3.A0(n92Var4.y0);
                            n92Var4.presentFragment(lg2Var3);
                            break;
                        case 22:
                            lm6 lm6Var = new lm6(n92Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = n92Var4.y0;
                            lm6Var.l0(chatFull7, chatFull7.exported_invite);
                            n92Var4.presentFragment(lm6Var);
                            break;
                        case 23:
                            if (!gd2.V(n92Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", n92Var4.w0);
                                nd2 nd2Var = new nd2(bundle5);
                                TLRPC.ChatFull chatFull8 = n92Var4.y0;
                                nd2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (nd2Var.a == null) {
                                        nd2Var.a = nd2Var.getMessagesController().M0(Long.valueOf(nd2Var.c));
                                    }
                                    nd2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        nd2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        nd2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                nd2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        nd2Var.w = (byte) 1;
                                    }
                                }
                                n92Var4.presentFragment(nd2Var);
                                break;
                            } else {
                                n92Var4.presentFragment(new a92(n92Var4.w0, n92Var4.y0));
                                break;
                            }
                        default:
                            Bundle j62 = uv6.j(9, "chatMode");
                            j62.putLong("chat_id", n92Var4.w0);
                            j62.putLong("welcome_messages_chat_id", n92Var4.w0);
                            n92Var4.presentFragment(new cv1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new kga(context2), rwe.o(-1, i5));
        }
        UndoView undoView = new UndoView(context2);
        n92Var2.c = undoView;
        jy0Var.addView(undoView, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        vu3 vu3Var6 = n92Var2.w;
        TLRPC.User user4 = n92Var2.D0;
        vu3Var6.setText(bw3.l(user4 != null ? wv2.p(user4) : n92Var2.x0.title, n92Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        vu3 vu3Var7 = n92Var2.w;
        vu3Var7.setSelection(vu3Var7.n());
        TLRPC.ChatFull chatFull4 = n92Var2.y0;
        if (chatFull4 != null) {
            n92Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = n92Var2.E0;
            if (userFull4 != null) {
                n92Var2.F.setText(userFull4.about);
            }
        }
        n92Var2.o0();
        n92Var2.t0(true, false);
        return n92Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().l4.x1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        pob pobVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = lq7.T;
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
                        pobVar = this.R;
                        if (pobVar != null) {
                            pobVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    pobVar = this.R;
                    if (pobVar != null) {
                    }
                }
                if (gd2.T(this.x0) && !this.y0.hidden_prehistory) {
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
        if (i == lq7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                pob pobVar2 = this.R;
                if (pobVar2 != null) {
                    pobVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = ef7.s5;
            if ((intValue & 2) != 0) {
                o0();
            }
            if ((intValue & 1) != 0) {
                v0();
                return;
            }
            return;
        }
        if (i == lq7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            zm5 zm5Var = this.parentLayout;
            if (zm5Var == null || zm5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == lq7.a5) {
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
        if (i != lq7.D3) {
            if (i == lq7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    q0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == lq7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == lq7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    zm5 zm5Var2 = this.parentLayout;
                    if (zm5Var2 == null || zm5Var2.getLastFragment() != this) {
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
                this.n0.w(h3b.a1(false, TextUtils.concat("XTR", h3b.G0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                pob pobVar3 = this.l0;
                if (pobVar3 != null) {
                    pobVar3.setNeedDivider(g.a(j) || g.b(j));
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
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) hl.p0((int) d, 0));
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
                pob pobVar4 = this.l0;
                if (pobVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    pobVar4.setNeedDivider(z2);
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
        yh1 yh1Var = new yh1(-this.x0.id);
        yh1Var.m0 = this;
        presentFragment(yh1Var);
        ef7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", ef7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override // bq5
    public final boolean f() {
        return true;
    }

    public final void f0(id idVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yg1 yg1Var) {
        idVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        s66 s66Var = new s66(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        s66Var.s1(yg1Var);
        s66Var.r1(tL_premium_boostsStatus, true);
        s66Var.t1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            s66Var.L2 = new gy1(this, M0, (byte) 25);
        }
        showDialog(s66Var);
    }

    public final void g0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            e31.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? hl.T2(xd6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0])) : hl.T2(xd6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        t34 t34Var = new t34(null);
        t34Var.a = j;
        t34Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        qo0 qo0Var = new qo0(this, view, (byte) 1);
        t34Var.c = z;
        t34Var.d = z2;
        t34Var.e = z3;
        t34Var.h = qo0Var;
        presentFragment(t34Var);
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f2a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        l92 l92Var = this.c0;
        int i = xrb.i6;
        arrayList.add(new xsb(l92Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.c0, 4, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.u6));
        arrayList.add(new xsb(this.c0, 0, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.v6));
        arrayList.add(new xsb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        pob pobVar = this.V;
        if (pobVar != null) {
            arrayList.add(new xsb(pobVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        arrayList.add(new xsb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = xrb.d6;
        arrayList.add(new xsb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.e0, 4, new Class[]{oqb.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        pob pobVar2 = this.L;
        if (pobVar2 != null) {
            arrayList.add(new xsb(pobVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        pob pobVar3 = this.b0;
        if (pobVar3 != null) {
            arrayList.add(new xsb(pobVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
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
        Bundle j = se4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        gk3 gk3Var = new gk3(j);
        gk3Var.setCurrentAccount(i);
        gk3Var.E2 = new ff(gk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(gk3Var);
    }

    public final void i0(long j, long j2) {
        ef7.s1(this.currentAccount).Z2(j, j2, true, false, new u82(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        this.P0 = true;
        lq7 f = lq7.f(this.currentAccount);
        int i = ef7.s5;
        f.k(2, 2);
    }

    public final /* synthetic */ void k0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ef7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new g92(this, (byte) 2));
        }
        r0(false, true);
        mb0 mb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        mb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void l0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new g92(this, (byte) 0));
    }

    public final void m0() {
        this.s.n(this.v0 != null, new i92(this, (byte) 0), new o1(this, (byte) 17), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void n0() {
        vu3 vu3Var;
        String str;
        String str2;
        if (this.O0 || (vu3Var = this.w) == null) {
            return;
        }
        if (vu3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            hl.A3(this.w);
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
            this.b = new id(3, null, getParentActivity());
            this.b.setOnCancelListener(new gt0(this, getConnectionsManager().sendRequest(setbotinfo, new ql(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        byte b3 = 5;
        if (!gd2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new h92(this, b3), null);
            return;
        }
        if (this.y0 != null && gd2.T(this.x0)) {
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
            id idVar = new id(3, null, getParentActivity());
            this.b = idVar;
            idVar.setOnCancelListener(new cs0(this, b3));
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
            ef7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new n85(messagesController, chatFull3, obj, b), 64);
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
                        zm5 parentLayout = getParentLayout();
                        HashSet hashSet = r3c.s1;
                        ((ActionBarLayout) parentLayout).b(i, r3c.E0(getMessagesController(), getMessagesStorage(), bundle));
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
        mp5 m;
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
                m = mp5.m(this.currentAccount, 1, X1);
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
                m = mp5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, xd6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, xd6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new p59(R.raw.camera_outline, hl.M(50.0f), hl.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-hl.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().l4.L2.f && gd2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vu3 vu3Var = this.w;
        if (vu3Var == null || !vu3Var.e) {
            return b0(z);
        }
        if (!z) {
            return false;
        }
        vu3Var.k(true);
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
                TLRPC.User j0 = uh7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().i4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList L0 = uh7.a0(this.currentAccount).L0(hashSet);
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
            cq5 cq5Var = this.s;
            cq5Var.a = this;
            cq5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, lq7.y1);
            getNotificationCenter().b(this, lq7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = uh7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().a4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = uh7.a0(this.currentAccount).F0(this.w0, gd2.T(this.x0), new CountDownLatch(1), false, false, 0);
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
            this.J0 = gd2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, lq7.T);
                getNotificationCenter().b(this, lq7.u5);
                getNotificationCenter().b(this, lq7.a5);
                getNotificationCenter().b(this, lq7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, lq7.T);
            getNotificationCenter().b(this, lq7.u5);
            getNotificationCenter().b(this, lq7.a5);
            getNotificationCenter().b(this, lq7.N3);
        } else {
            rb0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, lq7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, lq7.D3);
            }
        }
        cq5 cq5Var2 = this.s;
        cq5Var2.a = this;
        cq5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, lq7.y1);
        getNotificationCenter().b(this, lq7.b1);
        if (this.y0 != null) {
            l0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cq5 cq5Var = this.s;
        if (cq5Var != null) {
            cq5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, lq7.T);
            getNotificationCenter().n(this, lq7.u5);
            getNotificationCenter().n(this, lq7.a5);
            getNotificationCenter().n(this, lq7.N3);
        } else {
            getNotificationCenter().n(this, lq7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, lq7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.y1);
        getNotificationCenter().n(this, lq7.b1);
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.o();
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
            ((wl) obj).n(null);
        }
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.r();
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
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.s();
            this.w.getEditText().requestFocus();
        }
        s0();
        hl.W2(getParentActivity(), this.classGuid);
        t0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                vsb.l(editTextBoldCursor, 30, xrb.G6, null);
            }
            mb0 mb0Var = this.e;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(TLRPC.ChatFull chatFull) {
        wl m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !gd2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && gd2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(wec.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = wl.l(wec.t0, wl.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? wl.m(wec.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, wl.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = qu6.d0(wec.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            wl l = wl.l(wec.t0, wl.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.L2.f && gd2.V(this.x0)) {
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
            pob pobVar = this.o0;
            if (pobVar != null) {
                pobVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? xd6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            pob pobVar2 = this.u0;
            if (pobVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                pobVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            fpb fpbVar = this.t0;
            if (fpbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                fpbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<b81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<b81, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        cq5 cq5Var = this.s;
        if (cq5Var != null) {
            cq5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        pob pobVar;
        pob pobVar2;
        h78 h78Var;
        int v0;
        ArrayList<Integer> arrayList;
        q68 q68Var = this.M;
        if (q68Var != null) {
            TLRPC.Chat chat = this.x0;
            pob pobVar3 = this.O;
            boolean z = (pobVar3 != null && pobVar3.getVisibility() == 0) || ((pobVar = this.R) != null && pobVar.getVisibility() == 0) || ((gd2.n0(this.x0) && gd2.N(this.x0)) || ((pobVar2 = this.N) != null && pobVar2.getVisibility() == 0));
            Paint paint = q68Var.n;
            int i = q68Var.a;
            trb trbVar = q68Var.d;
            if (chat != null) {
                q68Var.w = z;
                q68Var.r = new mob(bw3.m(chat.title, xrb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hl.o());
                h78 h78Var2 = q68Var.x;
                if (h78Var2 != null) {
                    h78Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = h78.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    h78Var = new h78(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    q68Var.x = h78Var;
                } else {
                    if (gd2.I(chat) >= 0) {
                        h78 c = h78.c(i, gd2.I(chat));
                        c.a = hl.M(11.0f);
                        c.d();
                        h78Var = c;
                    } else {
                        h78Var = null;
                    }
                    q68Var.x = h78Var;
                }
                if (h78Var != null) {
                    h78Var.e(q68Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    q68Var.r.m(i4);
                    paint.setColor(xrb.p1(0.1f, i4));
                    h78 h78Var3 = new h78(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    h78Var3.a = hl.M(11.0f);
                    h78Var3.d();
                    q68Var.y = h78Var3;
                    h78Var3.e(q68Var);
                    return;
                }
                int F = gd2.F(chat);
                if (F < 7) {
                    int i5 = xrb.r8[F];
                    q68Var.s = i5;
                    v0 = xrb.v0(i5, trbVar);
                } else {
                    ve7 ve7Var = ef7.s1(wec.t0).F3;
                    ue7 d = ve7Var != null ? ve7Var.d(F) : null;
                    if (d != null) {
                        q68Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = xrb.r8[0];
                        q68Var.s = i6;
                        v0 = xrb.v0(i6, trbVar);
                    }
                }
                q68Var.r.m(v0);
                paint.setColor(xrb.p1(0.1f, v0));
                h78 a2 = h78.a(i, F);
                a2.a = hl.M(11.0f);
                a2.d();
                q68Var.y = a2;
                a2.e(q68Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        cq5 cq5Var = this.s;
        if (cq5Var != null && (str = cq5Var.f) != null) {
            bundle.putString("path", str);
        }
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            String obj = vu3Var.getText().toString();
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
        pob pobVar;
        pob pobVar2;
        pob pobVar3;
        pob pobVar4;
        String str3;
        int i7;
        pob pobVar5;
        pob pobVar6;
        pob pobVar7;
        pob pobVar8;
        pob pobVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = gd2.t0(this.x0);
        fpb fpbVar = this.Q;
        byte b = 8;
        if (fpbVar != null) {
            fpbVar.setVisibility((this.J != null || ((pobVar7 = this.K) != null && pobVar7.getVisibility() == 0) || (((pobVar8 = this.O) != null && pobVar8.getVisibility() == 0) || ((pobVar9 = this.I) != null && pobVar9.getVisibility() == 0))) ? 0 : 8);
        }
        pob pobVar10 = this.Z;
        if (pobVar10 != null) {
            pobVar10.setVisibility(gd2.T(this.x0) ? 0 : 8);
        }
        pob pobVar11 = this.K;
        if (pobVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                pobVar11.setVisibility(8);
            } else {
                pobVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(xd6.M0(2131751346, "Discussion"), xd6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = gd2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pob pobVar12 = this.K;
                        if (isEmpty) {
                            pobVar12.u(xd6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            pobVar12.u(xd6.M0(2131751346, "Discussion"), b00.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = gd2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pob pobVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = xd6.M0(2131748629, "LinkedChannel");
                            String str4 = M03.title;
                            pob pobVar14 = this.R;
                            pobVar13.u(M04, str4, false, R.drawable.msg_channel, pobVar14 != null && pobVar14.getVisibility() == 0);
                        } else {
                            String M05 = xd6.M0(2131748629, "LinkedChannel");
                            String i8 = b00.i("@", K2);
                            pob pobVar15 = this.R;
                            pobVar13.u(M05, i8, false, R.drawable.msg_channel, pobVar15 != null && pobVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        pob pobVar16 = this.I;
        if (pobVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                pobVar16.setVisibility(8);
            } else {
                pobVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                pob pobVar17 = this.I;
                if (z4) {
                    pobVar17.q(xd6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    pobVar17.q(xd6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                    M0 = xd6.M0(i7, str3);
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
                    M0 = xd6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                pob pobVar18 = this.J;
                if (z6) {
                    String M06 = xd6.M0(2131752234, "ChannelType");
                    pob pobVar19 = this.O;
                    pobVar18.u(M06, str5, false, R.drawable.msg_channel, (pobVar19 != null && pobVar19.getVisibility() == 0) || ((pobVar3 = this.K) != null && pobVar3.getVisibility() == 0) || ((pobVar4 = this.R) != null && pobVar4.getVisibility() == 0));
                } else {
                    String M07 = xd6.M0(2131749138, "GroupType");
                    pob pobVar20 = this.O;
                    pobVar18.u(M07, str5, false, R.drawable.msg_groups, (pobVar20 != null && pobVar20.getVisibility() == 0) || ((pobVar = this.K) != null && pobVar.getVisibility() == 0) || ((pobVar2 = this.R) != null && pobVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? xd6.M0(2131743576, "TypeLocationGroupEdit") : String.format(b00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), gd2.K(this.x0, false));
                pob pobVar21 = this.J;
                String M09 = xd6.M0(2131743577, "TypeLocationGroup");
                pob pobVar22 = this.O;
                pobVar21.u(M09, M08, false, R.drawable.msg_channel, (pobVar22 != null && pobVar22.getVisibility() == 0) || ((pobVar5 = this.K) != null && pobVar5.getVisibility() == 0) || ((pobVar6 = this.R) != null && pobVar6.getVisibility() == 0));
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
            this.O.u(xd6.M0(2131752186, "ChatHistoryShort"), xd6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                pob pobVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pobVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new lk(this, arrayList, b));
                    this.T0.addListener(new qw(this, z7, arrayList, b2));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(v43.h);
                    this.T0.start();
                } else {
                    pobVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                pob pobVar24 = this.V;
                if (pobVar24 != null) {
                    if (pobVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, rwe.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || gd2.Y(this.x0)) {
                    boolean T = gd2.T(this.x0);
                    pob pobVar25 = this.U;
                    if (T) {
                        CharSequence M010 = xd6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        pobVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = xd6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        pobVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || gd2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = lg2.n0(tL_chatBannedRights) + i14;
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
                        pob pobVar26 = this.Y;
                        String M012 = xd6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        pobVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        pob pobVar27 = this.Y;
                        CharSequence M013 = xd6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        pob pobVar28 = this.Z;
                        pobVar27.u(M013, format, false, R.drawable.msg_user_remove, (pobVar28 == null || pobVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    pob pobVar29 = this.V;
                    if (pobVar29 != null) {
                        CharSequence M014 = xd6.M0(2131748381, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        pob pobVar30 = this.Z;
                        pobVar29.u(M014, format2, false, R.drawable.msg_requests, (pobVar30 == null || pobVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    pob pobVar31 = this.U;
                    String M015 = xd6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    pobVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    pob pobVar32 = this.Y;
                    CharSequence M016 = xd6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    pob pobVar33 = this.Z;
                    pobVar32.u(M016, format3, false, R.drawable.msg_user_remove, (pobVar33 == null || pobVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                pob pobVar34 = this.X;
                String M017 = xd6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = gd2.T(this.x0);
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
                pobVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || gd2.Y(this.x0)) {
                    pob pobVar35 = this.U;
                    String M018 = xd6.M0(2131752341, "ChannelMembers");
                    pob pobVar36 = this.Z;
                    pobVar35.o(R.drawable.msg_groups, M018, pobVar36 != null && pobVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    pob pobVar37 = this.Y;
                    if (z10) {
                        String M019 = xd6.M0(2131752419, null);
                        pob pobVar38 = this.Z;
                        pobVar37.o(R.drawable.msg_chats_remove, M019, pobVar38 != null && pobVar38.getVisibility() == 0);
                    } else {
                        pobVar37.o(R.drawable.msg_permissions, xd6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, xd6.M0(2131752247, "ChannelSubscribers"), true);
                    pob pobVar39 = this.Y;
                    String M020 = xd6.M0(2131752419, null);
                    pob pobVar40 = this.Z;
                    pobVar39.o(R.drawable.msg_chats_remove, M020, pobVar40 != null && pobVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, xd6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(gd2.w(1, this.x0) ? i : 8);
            w0(z3);
            if (this.y0 == null || !gd2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                pob pobVar41 = this.W;
                if (i17 > 0) {
                    pobVar41.u(xd6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    pobVar41.u(xd6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            x0(null);
        }
    }

    public final void u0(boolean z) {
        gk3 gk3Var;
        xi3 xi3Var;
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
                            lq7.e().j(cv1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new r3c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof r3c)) {
                    r3c r3cVar = (r3c) fragmentStack.get(i);
                    if (r3cVar.e() != null && r3cVar.e().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(r3cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof gk3) && (gk3Var = (gk3) fragmentStack.get(i)) != null && (xi3Var = gk3Var.H3) != null && xi3Var.c()) {
                    gk3Var.H3.a();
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
            this.l0.u(xd6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(xd6.M0(2131752977, null), xd6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    public final void w0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = gd2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = xd6.M0(2131746098, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(xd6.M0(2131746106, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? xd6.M0(2131746098, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? xd6.M0(2131746098, null) : xd6.a0(null, null, 2131746103, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = xd6.M0(2131746105, null);
        }
        str = str2;
        this.P.u(xd6.M0(2131746106, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void x0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(xd6.M0(2131746815, null), xd6.M0(2131746805, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(xd6.M0(2131746815, null), h3b.a1(false, xd6.a0(null, null, 2131746789, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // bq5
    public final void S() {
    }
}
