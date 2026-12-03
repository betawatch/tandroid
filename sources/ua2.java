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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ua2 extends e implements rr5, zr7 {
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
    public eia H;
    public boolean H0;
    public pqb I;
    public boolean I0;
    public pqb J;
    public boolean J0;
    public pqb K;
    public boolean K0;
    public pqb L;
    public TLRPC.ChatReactions L0;
    public j88 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public pqb N;
    public boolean N0;
    public pqb O;
    public boolean O0;
    public pqb P;
    public boolean P0;
    public frb Q;
    public final ArrayList Q0;
    public pqb R;
    public final ra2 R0;
    public LinearLayout S;
    public k79 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public pqb U;
    public pqb V;
    public pqb W;
    public pqb X;
    public pqb Y;
    public pqb Z;
    public dra a;
    public pqb a0;
    public pd b;
    public pqb b0;
    public UndoView c;
    public sa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public jc0 e;
    public nsb e0;
    public y81 f;
    public pqb f0;
    public pqb g0;
    public AnimatorSet h;
    public pp2 h0;
    public frb i0;
    public pqb j0;
    public frb k0;
    public pqb l0;
    public pqb m0;
    public RadialProgressView n;
    public pqb n0;
    public pqb o0;
    public pqb p0;
    public pqb q0;
    public final oc0 r;
    public pqb r0;
    public final sr5 s;
    public frb s0;
    public frb t0;
    public pqb u0;
    public TLRPC.FileLocation v0;
    public nw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public x3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ua2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new ra2(this);
        this.r = new oc0((rtb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new sr5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new sr5((M0 == null || !ne2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ei4 ei4Var = new ei4(10);
        ei4Var.a.setTypeface(ol.o1("fonts/num.otf"));
        ei4Var.f = wtb.w0(null, wtb.Ck, false);
        ei4Var.n = false;
        spannableStringBuilder.setSpan(ei4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // rr5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // rr5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // rr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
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
                    String M0 = of6.M0(2131743367, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131752956, null);
                    alertDialog$Builder.j(of6.M0(2131754201, null), new oa2(this, b2));
                    alertDialog$Builder.g(of6.M0(2131747294, null), new oa2(this, b));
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
                String M02 = of6.M0(2131743367, "UserRestrictionsApplyChanges");
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                if (this.J0) {
                    pdVar2.U = of6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    pdVar2.U = of6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(of6.M0(2131754201, "ApplyTheme"), new oa2(this, (byte) 2));
                alertDialog$Builder2.g(of6.M0(2131747294, "PassportDiscard"), new oa2(this, (byte) 3));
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
        qub qubVar;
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
        pqb pqbVar;
        pqb pqbVar2;
        int i6;
        pqb pqbVar3;
        pqb pqbVar4;
        pqb pqbVar5;
        pqb pqbVar6;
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
        x3a x3aVar = new x3a(context, this.x, this.resourceProvider, false);
        this.y = x3aVar;
        x3aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        gz0Var2.addView(this.y, sye.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(of6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i9 = wtb.d6;
        uub.h(i9, null, linearLayout2);
        u1Var.addView(this.d, sye.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, sye.o(-1, -2));
        jc0 jc0Var = new jc0((byte) 3, context, this);
        this.e = jc0Var;
        jc0Var.setRoundRadius(this.F0 ? ol.M(16.0f) : ol.M(32.0f));
        byte b3 = 4;
        if (this.D0 != null || ne2.d(this.x0)) {
            jc0 jc0Var2 = this.e;
            boolean z3 = of6.a0;
            frameLayout.addView(jc0Var2, sye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            y81 y81Var = new y81(this, context, paint, b3);
            this.f = y81Var;
            boolean z4 = of6.a0;
            frameLayout.addView(y81Var, sye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(ol.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = of6.a0;
            frameLayout.addView(radialProgressView2, sye.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ua2Var4.w0;
                            pqb pqbVar7 = ua2Var4.I;
                            boolean z6 = pqbVar7 != null && pqbVar7.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b5);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
        } else {
            jc0 jc0Var3 = this.e;
            boolean z6 = of6.a0;
            frameLayout.addView(jc0Var3, sye.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        nw3 nw3Var2 = new nw3(context, gz0Var2, this);
        this.w = nw3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            nw3Var2.setHint(of6.L0(2131752997));
        } else if (this.J0) {
            nw3Var2.setHint(of6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            nw3Var2.setHint(of6.M0(2131749168, "GroupName"));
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
        boolean z7 = of6.a0;
        frameLayout.addView(nw3Var5, sye.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, sye.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || ne2.d(this.x0)) {
            sa2 sa2Var = new sa2(context);
            this.c0 = sa2Var;
            uub.Q(sa2Var, wtb.L0(r22), null, uub.M(wtb.i6));
            this.c0.g(wtb.v6, wtb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    byte b5 = 4;
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = ua2Var4.w0;
                            pqb pqbVar7 = ua2Var4.I;
                            boolean z62 = pqbVar7 != null && pqbVar7.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b5);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, sye.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        uub.E(this.F, wtb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i10 = wtb.G6;
        uub.X(editTextBoldCursor2, i10, null);
        int i11 = r22;
        this.F.setPadding(i11, i11, i11, ol.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(of6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || ne2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ds7.d4)});
        this.F.setHint(of6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        uub.u(this.F, i10);
        this.F.setCursorSize(ol.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, sye.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, sye.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new gj1((byte) 1));
        eia eiaVar = new eia(context);
        this.H = eiaVar;
        u1Var.addView(eiaVar, sye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, sye.o(-1, -2));
        TLRPC.Chat chat4 = this.x0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull4 = this.y0) == null || chatFull4.can_set_location)) {
                pqb pqbVar7 = new pqb(context);
                this.I = pqbVar7;
                uub.Q(pqbVar7, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.G.addView(this.I, sye.o(-1, -2));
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
                        cr5 cr5Var = null;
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
                                                    cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                    ug6 ug6Var = new ug6(4);
                                    ug6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(ug6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                pqb pqbVar72 = ua2Var4.I;
                                boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                no8 no8Var = new no8(ua2Var4.w0);
                                no8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(no8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                xf5Var.c = ua2Var4.M0;
                                xf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(xf5Var);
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
                                bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(bo6Var);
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
                                Bundle j6 = my6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull3 = this.y0) == null || chatFull3.can_set_username)) {
                pqb pqbVar8 = new pqb(context);
                this.J = pqbVar8;
                uub.Q(pqbVar8, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.G.addView(this.J, sye.o(-1, -2));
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
                        cr5 cr5Var = null;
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
                                                    cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                    ug6 ug6Var = new ug6(4);
                                    ug6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(ug6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                pqb pqbVar72 = ua2Var4.I;
                                boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                no8 no8Var = new no8(ua2Var4.w0);
                                no8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(no8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                xf5Var.c = ua2Var4.M0;
                                xf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(xf5Var);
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
                                bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(bo6Var);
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
                                Bundle j6 = my6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.T(this.x0) && ((this.J0 && ne2.y(1, this.x0)) || (!this.J0 && ne2.y(0, this.x0)))) {
                pqb pqbVar9 = new pqb(context);
                this.K = pqbVar9;
                uub.Q(pqbVar9, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.G.addView(this.K, sye.o(-1, -2));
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
                        cr5 cr5Var = null;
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
                                                    cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                    ug6 ug6Var = new ug6(4);
                                    ug6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(ug6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                pqb pqbVar72 = ua2Var4.I;
                                boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                no8 no8Var = new no8(ua2Var4.w0);
                                no8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(no8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                xf5Var.c = ua2Var4.M0;
                                xf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(xf5Var);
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
                                bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(bo6Var);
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
                                Bundle j6 = my6.j(9, "chatMode");
                                j6.putLong("chat_id", ua2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                ua2Var4.presentFragment(new bw1(j6));
                                break;
                        }
                    }
                });
            }
            if (ne2.V(this.x0) && this.J0 && ne2.y(1, this.x0)) {
                pqb pqbVar10 = new pqb(context);
                this.L = pqbVar10;
                uub.Q(pqbVar10, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.L.s(of6.L0(2131746810), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.G.addView(this.L, sye.o(-1, -2));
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
                        cr5 cr5Var = null;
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
                                                    cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                    ug6 ug6Var = new ug6(4);
                                    ug6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(ug6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                pqb pqbVar72 = ua2Var4.I;
                                boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                no8 no8Var = new no8(ua2Var4.w0);
                                no8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(no8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                xf5Var.c = ua2Var4.M0;
                                xf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(xf5Var);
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
                                bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(bo6Var);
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
                                Bundle j6 = my6.j(9, "chatMode");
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
                j88 j88Var = new j88(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = j88Var;
                uub.Q(j88Var, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                this.G.addView(this.M, sye.o(-1, -2));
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
                        cr5 cr5Var = null;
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
                                                    cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                    ug6 ug6Var = new ug6(4);
                                    ug6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(ug6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = ua2Var4.w0;
                                pqb pqbVar72 = ua2Var4.I;
                                boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                no8 no8Var = new no8(ua2Var4.w0);
                                no8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(no8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                xf5Var.c = ua2Var4.M0;
                                xf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(xf5Var);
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
                                bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(bo6Var);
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
                                Bundle j6 = my6.j(9, "chatMode");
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
                pqb pqbVar11 = new pqb(23, this.resourceProvider, context, false, true);
                context4 = context;
                this.N = pqbVar11;
                uub.Q(pqbVar11, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                this.N.n(R.drawable.msg_translate, of6.L0(2131752424), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j4, new pic(this) { // from class: ma2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = this;
                    }

                    @Override // pic
                    public final void a(Object obj) {
                        byte b11 = b10;
                        ua2 ua2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ua2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ua2Var4.getMessagesController().l4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ua2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, sye.o(i3, -2));
                i2 = i8;
                f2 = f;
                ua2Var3 = this;
                this.N.setOnClickListener(new kg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!ua2Var3.J0 && ne2.w(2, ua2Var3.x0) && (ne2.T(ua2Var3.x0) || ua2Var3.x0.creator)) {
                pqb pqbVar12 = new pqb(context4);
                ua2Var3.O = pqbVar12;
                uub.Q(pqbVar12, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                ua2Var3.G.addView(ua2Var3.O, sye.o(i3, -2));
                ua2Var3.O.setOnClickListener(new rc1((Object) ua2Var3, (Object) context4, (byte) 15));
            }
            if (ne2.n0(ua2Var3.x0) && ne2.N(ua2Var3.x0) && !ne2.Y(ua2Var3.x0)) {
                final byte b11 = 1;
                yg7.s1(ua2Var3.currentAccount).G0().a(-ua2Var3.x0.id, new pic(ua2Var3) { // from class: ma2
                    public final /* synthetic */ ua2 b;

                    {
                        this.b = ua2Var3;
                    }

                    @Override // pic
                    public final void a(Object obj) {
                        byte b112 = b11;
                        ua2 ua2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    ua2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < ua2Var4.getMessagesController().l4.e2.f() ? R.drawable.permission_locked : 0);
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
                j88 j88Var2 = new j88(ua2Var3.currentAccount, -ua2Var3.x0.id, getResourceProvider(), context5);
                ua2Var.M = j88Var2;
                uub.Q(j88Var2, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                ua2Var.G.addView(ua2Var.M, sye.o(i3, -2));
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
                        cr5 cr5Var = null;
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
                                                    cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                    ug6 ug6Var = new ug6(4);
                                    ug6Var.m0 = -ua2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                    ua2Var4.presentFragment(ug6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = ua2Var4.w0;
                                pqb pqbVar72 = ua2Var4.I;
                                boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                no8 no8Var = new no8(ua2Var4.w0);
                                no8Var.s = new oa2(ua2Var4, b52);
                                ua2Var4.presentFragment(no8Var);
                                break;
                            case 19:
                                ua2Var4.f0();
                                break;
                            case 20:
                                xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                xf5Var.c = ua2Var4.M0;
                                xf5Var.m0 = ua2Var4;
                                ua2Var4.presentFragment(xf5Var);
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
                                bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                ua2Var4.presentFragment(bo6Var);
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
                                Bundle j6 = my6.j(9, "chatMode");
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
                pqb pqbVar13 = new pqb(23, null, context, false, true);
                context2 = context;
                ua2Var.R = pqbVar13;
                uub.Q(pqbVar13, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                ua2Var.R.n(R.drawable.msg_topics, of6.L0(2131752239), ua2Var.F0);
                ua2Var.R.getCheckBox().setIcon(ua2Var.G0 ? 0 : R.drawable.permission_locked);
                ua2Var.G.addView(ua2Var.R, sye.c(f2, i3));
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
            ua2Var.a = ua2Var.simpleActionBar.C(of6.L0(2131745661));
        }
        if (ua2Var.I == null && ua2Var.O == null && ua2Var.J == null && ua2Var.K == null && ua2Var.R == null) {
            i4 = -2;
        } else {
            frb frbVar = new frb(i2, ua2Var.resourceProvider, context2);
            ua2Var.Q = frbVar;
            if (ua2Var.R != null) {
                frbVar.setText(of6.L0(2131750540));
            } else {
                frbVar.setFixedSize(i2);
            }
            i4 = -2;
            u1Var.addView(ua2Var.Q, sye.o(i3, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ua2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(ua2Var.S, sye.o(i3, i4));
        final byte b13 = 8;
        if (ua2Var.x0 != null) {
            pqb pqbVar14 = new pqb(context2);
            ua2Var.Y = pqbVar14;
            eg0 L0 = wtb.L0(false);
            int i12 = wtb.i6;
            qubVar = null;
            uub.Q(pqbVar14, L0, null, uub.M(i12));
            pqb pqbVar15 = ua2Var.Y;
            if (!ne2.T(ua2Var.x0)) {
                TLRPC.Chat chat5 = ua2Var.x0;
                if (!chat5.creator && (!ne2.N(chat5) || !ne2.d(ua2Var.x0))) {
                    i5 = 8;
                    pqbVar15.setVisibility(i5);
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
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j6 = my6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    pqb pqbVar16 = new pqb(context2);
                    ua2Var.W = pqbVar16;
                    uub.Q(pqbVar16, wtb.L0(false), null, uub.M(i12));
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
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j6 = my6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    pqb pqbVar17 = new pqb(context2);
                    ua2Var.P = pqbVar17;
                    uub.Q(pqbVar17, wtb.L0(false), null, uub.M(i12));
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
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j6 = my6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    if (ne2.y(28, ua2Var.x0)) {
                        pqb pqbVar18 = new pqb(context2);
                        ua2Var.f0 = pqbVar18;
                        uub.Q(pqbVar18, wtb.L0(false), null, uub.M(i12));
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
                                cr5 cr5Var = null;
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
                                                            cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                            ug6 ug6Var = new ug6(4);
                                            ug6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(ug6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        pqb pqbVar72 = ua2Var4.I;
                                        boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                        no8 no8Var = new no8(ua2Var4.w0);
                                        no8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(no8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                        xf5Var.c = ua2Var4.M0;
                                        xf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(xf5Var);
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
                                        bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(bo6Var);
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
                                        Bundle j6 = my6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                        ua2Var.d0();
                    }
                    pqb pqbVar19 = new pqb(context2);
                    ua2Var.X = pqbVar19;
                    final byte b18 = 0;
                    uub.Q(pqbVar19, wtb.L0(false), null, uub.M(i12));
                    ua2Var.X.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b18;
                            byte b52 = 4;
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j6 = my6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    pqb pqbVar20 = new pqb(context2);
                    ua2Var.U = pqbVar20;
                    uub.Q(pqbVar20, wtb.L0(false), null, uub.M(i12));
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
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j6 = my6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    if (!ne2.V(ua2Var.x0)) {
                        pqb pqbVar21 = new pqb(context2);
                        ua2Var.V = pqbVar21;
                        uub.Q(pqbVar21, wtb.L0(false), null, uub.M(i12));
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
                                cr5 cr5Var = null;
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
                                                            cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                            ug6 ug6Var = new ug6(4);
                                            ug6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(ug6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        pqb pqbVar72 = ua2Var4.I;
                                        boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                        no8 no8Var = new no8(ua2Var4.w0);
                                        no8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(no8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                        xf5Var.c = ua2Var4.M0;
                                        xf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(xf5Var);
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
                                        bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(bo6Var);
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
                                        Bundle j6 = my6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    pqb pqbVar22 = new pqb(context2);
                    ua2Var.a0 = pqbVar22;
                    pqbVar22.o(R.drawable.menu_feature_premium, b0(of6.L0(2131752438)), false);
                    uub.Q(ua2Var.a0, wtb.L0(false), null, uub.M(i12));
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
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j6 = my6.j(9, "chatMode");
                                    j6.putLong("chat_id", ua2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j6));
                                    break;
                            }
                        }
                    });
                    ua2Var.a0.setVisibility(8);
                    if (!ne2.T(ua2Var.x0) || ua2Var.x0.gigagroup) {
                        pqb pqbVar23 = new pqb(context2);
                        ua2Var.Z = pqbVar23;
                        pqbVar23.o(R.drawable.msg_log, of6.L0(2131751036), false);
                        uub.Q(ua2Var.Z, wtb.L0(false), null, uub.M(i12));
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
                                cr5 cr5Var = null;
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
                                                            cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                            ug6 ug6Var = new ug6(4);
                                            ug6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(ug6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        pqb pqbVar72 = ua2Var4.I;
                                        boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                        no8 no8Var = new no8(ua2Var4.w0);
                                        no8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(no8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                        xf5Var.c = ua2Var4.M0;
                                        xf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(xf5Var);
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
                                        bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(bo6Var);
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
                                        Bundle j6 = my6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (ne2.R(ua2Var.x0)) {
                        pqb pqbVar24 = new pqb(context2);
                        ua2Var.b0 = pqbVar24;
                        pqbVar24.o(R.drawable.msg_stats, of6.L0(2131744534), true);
                        uub.Q(ua2Var.b0, wtb.L0(false), null, uub.M(i12));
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
                                cr5 cr5Var = null;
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
                                                            cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                        ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                            ug6 ug6Var = new ug6(4);
                                            ug6Var.m0 = -ua2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                            ua2Var4.presentFragment(ug6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = ua2Var4.w0;
                                        pqb pqbVar72 = ua2Var4.I;
                                        boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                        no8 no8Var = new no8(ua2Var4.w0);
                                        no8Var.s = new oa2(ua2Var4, b52);
                                        ua2Var4.presentFragment(no8Var);
                                        break;
                                    case 19:
                                        ua2Var4.f0();
                                        break;
                                    case 20:
                                        xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                        xf5Var.c = ua2Var4.M0;
                                        xf5Var.m0 = ua2Var4;
                                        ua2Var4.presentFragment(xf5Var);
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
                                        bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                        bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                        ua2Var4.presentFragment(bo6Var);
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
                                        Bundle j6 = my6.j(9, "chatMode");
                                        j6.putLong("chat_id", ua2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                        ua2Var4.presentFragment(new bw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ua2Var.S.addView(ua2Var.P, sye.o(i3, -2));
                    pqbVar = ua2Var.f0;
                    if (pqbVar != null) {
                        ua2Var.S.addView(pqbVar, sye.o(i3, -2));
                    }
                    if (!ua2Var.J0 && !ua2Var.x0.gigagroup) {
                        ua2Var.S.addView(ua2Var.Y, sye.o(i3, -2));
                    }
                    if (!ua2Var.J0) {
                        ua2Var.S.addView(ua2Var.W, sye.o(i3, -2));
                    }
                    ua2Var.S.addView(ua2Var.X, sye.o(i3, -2));
                    ua2Var.S.addView(ua2Var.U, sye.o(i3, -2));
                    pqbVar2 = ua2Var.V;
                    if (pqbVar2 != null && (chatFull2 = ua2Var.y0) != null && chatFull2.requests_pending > 0) {
                        ua2Var.S.addView(pqbVar2, sye.o(i3, -2));
                    }
                    if (ua2Var.J0) {
                        ua2Var.S.addView(ua2Var.W, sye.o(i3, -2));
                    }
                    if (!ua2Var.J0 || ua2Var.x0.gigagroup) {
                        i6 = -2;
                        ua2Var.S.addView(ua2Var.Y, sye.o(i3, -2));
                    } else {
                        i6 = -2;
                    }
                    pqbVar3 = ua2Var.b0;
                    if (pqbVar3 != null) {
                        ua2Var.S.addView(pqbVar3, sye.o(i3, i6));
                    }
                    pqbVar4 = ua2Var.Z;
                    if (pqbVar4 != null) {
                        ua2Var.S.addView(pqbVar4, sye.o(i3, i6));
                    }
                    pqbVar5 = ua2Var.a0;
                    if (pqbVar5 != null) {
                        ua2Var.S.addView(pqbVar5, sye.o(i3, i6));
                    }
                    if (ua2Var.a0 != null && ua2Var.getMessagesController().l4.M2.f() && ne2.V(ua2Var.x0)) {
                        ua2Var.a0.setVisibility(0);
                    }
                    pqbVar6 = ua2Var.Z;
                    if (pqbVar6 != null) {
                        pqb pqbVar25 = ua2Var.a0;
                        pqbVar6.setNeedDivider(pqbVar25 != null && pqbVar25.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            pqbVar15.setVisibility(i5);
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            pqb pqbVar162 = new pqb(context2);
            ua2Var.W = pqbVar162;
            uub.Q(pqbVar162, wtb.L0(false), null, uub.M(i12));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            pqb pqbVar172 = new pqb(context2);
            ua2Var.P = pqbVar172;
            uub.Q(pqbVar172, wtb.L0(false), null, uub.M(i12));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (ne2.y(28, ua2Var.x0)) {
            }
            pqb pqbVar192 = new pqb(context2);
            ua2Var.X = pqbVar192;
            final byte b182 = 0;
            uub.Q(pqbVar192, wtb.L0(false), null, uub.M(i12));
            ua2Var.X.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b182;
                    byte b52 = 4;
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            pqb pqbVar202 = new pqb(context2);
            ua2Var.U = pqbVar202;
            uub.Q(pqbVar202, wtb.L0(false), null, uub.M(i12));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (!ne2.V(ua2Var.x0)) {
            }
            pqb pqbVar222 = new pqb(context2);
            ua2Var.a0 = pqbVar222;
            pqbVar222.o(R.drawable.menu_feature_premium, b0(of6.L0(2131752438)), false);
            uub.Q(ua2Var.a0, wtb.L0(false), null, uub.M(i12));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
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
            pqb pqbVar232 = new pqb(context2);
            ua2Var.Z = pqbVar232;
            pqbVar232.o(R.drawable.msg_log, of6.L0(2131751036), false);
            uub.Q(ua2Var.Z, wtb.L0(false), null, uub.M(i12));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            if (ne2.R(ua2Var.x0)) {
            }
            ua2Var.S.addView(ua2Var.P, sye.o(i3, -2));
            pqbVar = ua2Var.f0;
            if (pqbVar != null) {
            }
            if (!ua2Var.J0) {
                ua2Var.S.addView(ua2Var.Y, sye.o(i3, -2));
            }
            if (!ua2Var.J0) {
            }
            ua2Var.S.addView(ua2Var.X, sye.o(i3, -2));
            ua2Var.S.addView(ua2Var.U, sye.o(i3, -2));
            pqbVar2 = ua2Var.V;
            if (pqbVar2 != null) {
                ua2Var.S.addView(pqbVar2, sye.o(i3, -2));
            }
            if (ua2Var.J0) {
            }
            if (ua2Var.J0) {
            }
            i6 = -2;
            ua2Var.S.addView(ua2Var.Y, sye.o(i3, -2));
            pqbVar3 = ua2Var.b0;
            if (pqbVar3 != null) {
            }
            pqbVar4 = ua2Var.Z;
            if (pqbVar4 != null) {
            }
            pqbVar5 = ua2Var.a0;
            if (pqbVar5 != null) {
            }
            if (ua2Var.a0 != null) {
                ua2Var.a0.setVisibility(0);
            }
            pqbVar6 = ua2Var.Z;
            if (pqbVar6 != null) {
            }
        } else {
            qubVar = null;
        }
        if (ua2Var.D0 != null) {
            pqb pqbVar26 = new pqb(context2);
            ua2Var.l0 = pqbVar26;
            eg0 L02 = wtb.L0(false);
            int i13 = wtb.i6;
            uub.Q(pqbVar26, L02, qubVar, uub.M(i13));
            ua2Var.l0.setPrioritizeTitleOverValue(true);
            ua2Var.S.addView(ua2Var.l0, sye.o(i3, -2));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            ua2Var.w0();
            pqb pqbVar27 = new pqb(context2);
            ua2Var.o0 = pqbVar27;
            uub.Q(pqbVar27, wtb.L0(false), qubVar, uub.M(i13));
            ua2Var.o0.s(b0(of6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            ua2Var.S.addView(ua2Var.o0, sye.o(i3, -2));
            ua2Var.o0.setOnClickListener(new View.OnClickListener(ua2Var) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b13;
                    byte b52 = 4;
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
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
                pqb pqbVar28 = ua2Var.o0;
                if (userFull.starref_program == null) {
                    format = of6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r1.commission_permille / 10.0f));
                }
                pqbVar28.w(format, z2);
            }
            if (!ua2Var.getMessagesController().l4.L2.f()) {
                ua2Var.o0.setVisibility(8);
            }
            pqb pqbVar29 = new pqb(context2);
            ua2Var.p0 = pqbVar29;
            uub.Q(pqbVar29, wtb.L0(false), qubVar, uub.M(i13));
            ua2Var.p0.o(R.drawable.msg_log, of6.L0(2131753077), true);
            ua2Var.S.addView(ua2Var.p0, sye.o(i3, -2));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            pqb pqbVar30 = new pqb(context2);
            ua2Var.q0 = pqbVar30;
            uub.Q(pqbVar30, wtb.L0(false), qubVar, uub.M(i13));
            ua2Var.q0.o(R.drawable.msg_media, of6.L0(2131753078), true);
            ua2Var.S.addView(ua2Var.q0, sye.o(i3, -2));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            pqb pqbVar31 = new pqb(context2);
            ua2Var.r0 = pqbVar31;
            uub.Q(pqbVar31, wtb.L0(false), qubVar, uub.M(i13));
            ua2Var.r0.o(R.drawable.msg_bot, of6.L0(2131753086), true);
            ua2Var.S.addView(ua2Var.r0, sye.o(i3, -2));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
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
            u1Var.addView(new eia(context2), sye.o(i3, -2));
        } else if (ua2Var.D0 != null) {
            ua2Var.s0 = new frb(12, ua2Var.resourceProvider, context2);
            String L03 = of6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != i3) {
                valueOf.setSpan(new ta2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ua2Var.s0.setText(valueOf);
            u1Var.addView(ua2Var.s0, sye.o(i3, -2));
            pqb pqbVar32 = new pqb(context2);
            ua2Var.u0 = pqbVar32;
            eg0 L04 = wtb.L0(true);
            qub M = uub.M(i);
            int i14 = wtb.i6;
            uub.Q(pqbVar32, L04, M, uub.M(i14));
            ua2Var.u0.o(R.drawable.menu_factcheck, of6.L0(2131752902), false);
            pqb pqbVar33 = ua2Var.u0;
            int i15 = wtb.q6;
            pqbVar33.g(i15, i15);
            u1Var.addView(ua2Var.u0, sye.o(i3, -2));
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
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j6 = my6.j(9, "chatMode");
                            j6.putLong("chat_id", ua2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j6));
                            break;
                    }
                }
            });
            frb frbVar2 = new frb(12, ua2Var.resourceProvider, context2);
            ua2Var.t0 = frbVar2;
            frbVar2.setFixedSize(12);
            u1Var.addView(ua2Var.t0, sye.o(i3, -2));
            pqb pqbVar34 = ua2Var.u0;
            TLRPC.UserFull userFull2 = ua2Var.E0;
            pqbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            frb frbVar3 = ua2Var.t0;
            TLRPC.UserFull userFull3 = ua2Var.E0;
            frbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = ua2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ua2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(ua2Var.T, sye.o(i3, -2));
                fj5 fj5Var = new fj5(context2);
                fj5Var.setText(of6.L0(2131753097));
                ua2Var.T.addView(fj5Var, sye.o(i3, -2));
                pqb pqbVar35 = new pqb(context2);
                ua2Var.m0 = pqbVar35;
                uub.Q(pqbVar35, wtb.L0(false), qubVar, uub.M(i14));
                ua2Var.m0.setPrioritizeTitleOverValue(true);
                ua2Var.T.addView(ua2Var.m0, sye.o(i3, -2));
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
                    ua2Var.m0.s(of6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new xe6(ol.M(30.0f), ua2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    ua2Var.m0.s(of6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                }
                ua2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                pqb pqbVar36 = new pqb(context2);
                ua2Var.n0 = pqbVar36;
                uub.Q(pqbVar36, wtb.L0(false), null, uub.M(i14));
                final byte b30 = 1;
                ua2Var.n0.setPrioritizeTitleOverValue(true);
                ua2Var.T.addView(ua2Var.n0, sye.o(-1, -2));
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
                    pqb pqbVar37 = ua2Var.n0;
                    String L05 = of6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = e5b.b1(false, TextUtils.concat("XTR", e5b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    pqbVar37.s(L05, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new xe6(ol.M(30.0f), ua2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    ua2Var.n0.s(of6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ua2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                frb frbVar4 = new frb(12, ua2Var.getResourceProvider(), context2);
                frbVar4.setFixedSize(12);
                num2 = num;
                frbVar4.setTag(R.id.fit_width_tag, num2);
                u1Var.addView(frbVar4, sye.o(-1, 12));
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
                        eg0 L06 = wtb.L0(false);
                        int i17 = wtb.i6;
                        uub.Q(pp2Var2, L06, null, uub.M(i17));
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
                                        yg7 messagesController = ua2Var4.getMessagesController();
                                        long j7 = j6;
                                        if (!ne2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            ua2Var4.showDialog(new nq2(ua2Var4, j7, null, null));
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new np2(my6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new gp2(my6.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        u1Var.addView(ua2Var.h0, sye.o(-1, -2));
                        pqb pqbVar38 = new pqb(context2);
                        ua2Var.j0 = pqbVar38;
                        pqbVar38.o(R.drawable.outline_community_remove_24, of6.L0(z8 ? 2131751841 : ua2Var.J0 ? 2131751840 : 2131751839), false);
                        pqb pqbVar39 = ua2Var.j0;
                        int i18 = wtb.p7;
                        pqbVar39.g(i18, i18);
                        uub.Q(ua2Var.j0, wtb.L0(false), null, uub.M(i17));
                        pqb pqbVar40 = ua2Var.j0;
                        ua2Var2 = ua2Var;
                        context3 = context;
                        pqbVar40.setOnClickListener(new View.OnClickListener() { // from class: la2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = of6.M0(2131751872, null);
                                ua2 ua2Var4 = ua2.this;
                                qj.s0(ua2Var4, M0, of6.M0(z8 ? 2131751874 : ua2Var4.J0 ? 2131751873 : 2131751871, null), of6.M0(2131746035, null), true, new t30(ua2Var4, j5, j6, (byte) 2));
                            }
                        });
                        u1Var.addView(ua2Var2.j0, sye.o(-1, -2));
                        frb frbVar5 = new frb(12, ua2Var2.getResourceProvider(), context3);
                        ua2Var2.k0 = frbVar5;
                        frbVar5.setFixedSize(14);
                        ua2Var2.k0.setTag(R.id.fit_width_tag, num2);
                        u1Var.addView(ua2Var2.k0, sye.o(-1, 14));
                    } else {
                        ua2Var2 = ua2Var;
                        context3 = context2;
                        pqb pqbVar41 = new pqb(context3);
                        ua2Var2.g0 = pqbVar41;
                        pqbVar41.g(wtb.v6, wtb.u6);
                        uub.V(ua2Var2.g0.getTextView(), wtb.Zl);
                        uub.Q(ua2Var2.g0, wtb.L0(false), null, uub.M(wtb.i6));
                        ua2Var2.g0.o(R.drawable.msg_groups, of6.L0(z8 ? 2131751938 : ua2Var2.J0 ? 2131751936 : 2131751933), false);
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
                                        yg7 messagesController = ua2Var4.getMessagesController();
                                        long j7 = j5;
                                        if (!ne2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            ua2Var4.showDialog(new nq2(ua2Var4, j7, null, null));
                                            break;
                                        } else {
                                            ua2Var4.presentFragment(new np2(my6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new gp2(my6.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        frb frbVar6 = new frb(12, ua2Var2.resourceProvider, context3);
                        ua2Var2.i0 = frbVar6;
                        frbVar6.setText(of6.L0(z8 ? 2131751937 : ua2Var2.J0 ? 2131751935 : 2131751932));
                        u1Var.addView(ua2Var2.g0, sye.o(-1, -2));
                        u1Var.addView(ua2Var2.i0, sye.o(-1, -2));
                    }
                } else {
                    ua2Var2 = ua2Var;
                    context3 = context2;
                }
                chat2 = ua2Var2.x0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    ua2Var2.d0 = frameLayout2;
                    u1Var.addView(frameLayout2, sye.o(-1, -2));
                    nsb nsbVar = new nsb(context3);
                    ua2Var2.e0 = nsbVar;
                    uub.X(nsbVar.getTextView(), wtb.p7, null);
                    uub.Q(ua2Var2.e0, wtb.L0(false), null, uub.M(wtb.i6));
                    if (ua2Var2.D0 == null) {
                        ua2Var2.e0.b(of6.L0(2131751523), false);
                    } else {
                        boolean z9 = ua2Var2.J0;
                        nsb nsbVar2 = ua2Var2.e0;
                        if (z9) {
                            nsbVar2.b(of6.L0(2131752388), false);
                        } else {
                            nsbVar2.b(of6.L0(2131751529), false);
                        }
                    }
                    ua2Var2.d0.addView(ua2Var2.e0, sye.c(-2.0f, -1));
                    ua2Var2.e0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ia2
                        public final /* synthetic */ ua2 b;

                        {
                            this.b = ua2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b;
                            byte b52 = 4;
                            cr5 cr5Var = null;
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
                                                        cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                                    ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                        ug6 ug6Var = new ug6(4);
                                        ug6Var.m0 = -ua2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                        ua2Var4.presentFragment(ug6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = ua2Var4.w0;
                                    pqb pqbVar72 = ua2Var4.I;
                                    boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                                    no8 no8Var = new no8(ua2Var4.w0);
                                    no8Var.s = new oa2(ua2Var4, b52);
                                    ua2Var4.presentFragment(no8Var);
                                    break;
                                case 19:
                                    ua2Var4.f0();
                                    break;
                                case 20:
                                    xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                                    xf5Var.c = ua2Var4.M0;
                                    xf5Var.m0 = ua2Var4;
                                    ua2Var4.presentFragment(xf5Var);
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
                                    bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                                    bo6Var.m0(chatFull8, chatFull8.exported_invite);
                                    ua2Var4.presentFragment(bo6Var);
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
                                    Bundle j62 = my6.j(9, "chatMode");
                                    j62.putLong("chat_id", ua2Var4.w0);
                                    j62.putLong("welcome_messages_chat_id", ua2Var4.w0);
                                    ua2Var4.presentFragment(new bw1(j62));
                                    break;
                            }
                        }
                    });
                    u1Var.addView(new eia(context3), sye.o(-1, -2));
                }
                UndoView undoView = new UndoView(context3);
                ua2Var2.c = undoView;
                gz0Var.addView(undoView, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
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
            u1Var.addView(frameLayout22, sye.o(-1, -2));
            nsb nsbVar3 = new nsb(context3);
            ua2Var2.e0 = nsbVar3;
            uub.X(nsbVar3.getTextView(), wtb.p7, null);
            uub.Q(ua2Var2.e0, wtb.L0(false), null, uub.M(wtb.i6));
            if (ua2Var2.D0 == null) {
            }
            ua2Var2.d0.addView(ua2Var2.e0, sye.c(-2.0f, -1));
            ua2Var2.e0.setOnClickListener(new View.OnClickListener(ua2Var2) { // from class: ia2
                public final /* synthetic */ ua2 b;

                {
                    this.b = ua2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    byte b52 = 4;
                    cr5 cr5Var = null;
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
                                                cr5Var = cr5.j(ua2Var4.y0.chat_photo.video_sizes.get(0), ua2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, ra2Var, null, 0L, 0L, 0L, true, null, null);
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
                            ua2Var4.presentFragment(o7b.e0(ua2Var4.x0, false));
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
                                ug6 ug6Var = new ug6(4);
                                ug6Var.m0 = -ua2Var4.w0;
                                TLRPC.ChatFull chatFull6 = ua2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ug6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ug6Var.M0 = new oa2(ua2Var4, (byte) 6);
                                ua2Var4.presentFragment(ug6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = ua2Var4.w0;
                            pqb pqbVar72 = ua2Var4.I;
                            boolean z62 = pqbVar72 != null && pqbVar72.getVisibility() == 0;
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
                            no8 no8Var = new no8(ua2Var4.w0);
                            no8Var.s = new oa2(ua2Var4, b52);
                            ua2Var4.presentFragment(no8Var);
                            break;
                        case 19:
                            ua2Var4.f0();
                            break;
                        case 20:
                            xf5 xf5Var = new xf5(-ua2Var4.x0.id);
                            xf5Var.c = ua2Var4.M0;
                            xf5Var.m0 = ua2Var4;
                            ua2Var4.presentFragment(xf5Var);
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
                            bo6 bo6Var = new bo6(ua2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = ua2Var4.y0;
                            bo6Var.m0(chatFull8, chatFull8.exported_invite);
                            ua2Var4.presentFragment(bo6Var);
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
                            Bundle j62 = my6.j(9, "chatMode");
                            j62.putLong("chat_id", ua2Var4.w0);
                            j62.putLong("welcome_messages_chat_id", ua2Var4.w0);
                            ua2Var4.presentFragment(new bw1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new eia(context3), sye.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context3);
        ua2Var2.c = undoView2;
        gz0Var.addView(undoView2, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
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

    @Override // rr5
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
            s87 s87Var = (s87) z00.g(1, arrayList);
            str = !TextUtils.isEmpty(s87Var.z) ? s87Var.z.toString() : !TextUtils.isEmpty(s87Var.v) ? s87Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = of6.M0(2131742436, null);
        }
        this.f0.u(of6.M0(2131742442, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().l4.y1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // zr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        pqb pqbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = ds7.T;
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
                        pqbVar = this.R;
                        if (pqbVar != null) {
                            pqbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    pqbVar = this.R;
                    if (pqbVar != null) {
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
        if (i == ds7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                pqb pqbVar2 = this.R;
                if (pqbVar2 != null) {
                    pqbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = yg7.s5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == ds7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            qo5 qo5Var = this.parentLayout;
            if (qo5Var == null || qo5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == ds7.a5) {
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
        if (i != ds7.D3) {
            if (i == ds7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == ds7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == ds7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    qo5 qo5Var2 = this.parentLayout;
                    if (qo5Var2 == null || qo5Var2.getLastFragment() != this) {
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
                this.n0.w(e5b.b1(false, TextUtils.concat("XTR", e5b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                pqb pqbVar3 = this.l0;
                if (pqbVar3 != null) {
                    pqbVar3.setNeedDivider(g.a(j) || g.b(j));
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
                pqb pqbVar4 = this.l0;
                if (pqbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    pqbVar4.setNeedDivider(z2);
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
        yg7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", yg7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(pd pdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, xh1 xh1Var) {
        pdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        i86 i86Var = new i86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        i86Var.m1(xh1Var);
        i86Var.l1(tL_premium_boostsStatus, true);
        i86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            i86Var.H2 = new fz1(this, M0, (byte) 24);
        }
        showDialog(i86Var);
    }

    @Override // rr5
    public final hi8 getCloseIntoObject() {
        return null;
    }

    @Override // rr5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final x3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sa2 sa2Var = this.c0;
        int i = wtb.i6;
        arrayList.add(new wub(sa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.c0, 4, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.u6));
        arrayList.add(new wub(this.c0, 0, new Class[]{pqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.v6));
        arrayList.add(new wub(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        pqb pqbVar = this.V;
        if (pqbVar != null) {
            arrayList.add(new wub(pqbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        arrayList.add(new wub(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = wtb.d6;
        arrayList.add(new wub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.e0, 4, new Class[]{nsb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        pqb pqbVar2 = this.L;
        if (pqbVar2 != null) {
            arrayList.add(new wub(pqbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        pqb pqbVar3 = this.b0;
        if (pqbVar3 != null) {
            arrayList.add(new wub(pqbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            b41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? ol.T2(of6.G(getMessagesController().l4.y1.f(), "ChannelTopicsForbidden", new Object[0])) : ol.T2(of6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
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
        Bundle j = ig4.j(16, "onlySelect", "dialogsType", true);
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
        yg7.s1(this.currentAccount).Y2(j, j2, true, false, new ba2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        ds7 f = ds7.f(this.currentAccount);
        int i = yg7.s5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            yg7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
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
            yg7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ea5(messagesController, chatFull3, obj, b), 64);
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
                        qo5 parentLayout = getParentLayout();
                        HashSet hashSet = q5c.s1;
                        ((ActionBarLayout) parentLayout).b(i, q5c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().l4.y1.f()) goto L44;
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
                TLRPC.User j0 = oj7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().h4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList L0 = oj7.a0(this.currentAccount).L0(hashSet);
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
            sr5 sr5Var = this.s;
            sr5Var.a = this;
            sr5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, ds7.y1);
            getNotificationCenter().b(this, ds7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = oj7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().Z3(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = oj7.a0(this.currentAccount).F0(this.w0, ne2.T(this.x0), new CountDownLatch(1), false, false, 0);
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
                getNotificationCenter().b(this, ds7.T);
                getNotificationCenter().b(this, ds7.u5);
                getNotificationCenter().b(this, ds7.a5);
                getNotificationCenter().b(this, ds7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, ds7.T);
            getNotificationCenter().b(this, ds7.u5);
            getNotificationCenter().b(this, ds7.a5);
            getNotificationCenter().b(this, ds7.N3);
        } else {
            oc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, ds7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, ds7.D3);
            }
        }
        sr5 sr5Var2 = this.s;
        sr5Var2.a = this;
        sr5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ds7.y1);
        getNotificationCenter().b(this, ds7.b1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sr5 sr5Var = this.s;
        if (sr5Var != null) {
            sr5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ds7.T);
            getNotificationCenter().n(this, ds7.u5);
            getNotificationCenter().n(this, ds7.a5);
            getNotificationCenter().n(this, ds7.N3);
        } else {
            getNotificationCenter().n(this, ds7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ds7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ds7.y1);
        getNotificationCenter().n(this, ds7.b1);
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
                uub.l(editTextBoldCursor, 30, wtb.G6, null);
            }
            jc0 jc0Var = this.e;
            if (jc0Var != null) {
                jc0Var.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        cr5 m;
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
                m = cr5.m(this.currentAccount, 1, X1);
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
                m = cr5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, of6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, of6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new k79(R.raw.camera_outline, ol.M(50.0f), ol.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-ol.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().l4.M2.f && ne2.V(this.x0)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(xgc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = dm.l(xgc.t0, dm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? dm.m(xgc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, dm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = gw6.d0(xgc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            dm l = dm.l(xgc.t0, dm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.M2.f && ne2.V(this.x0)) {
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
            pqb pqbVar = this.o0;
            if (pqbVar != null) {
                pqbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? of6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            pqb pqbVar2 = this.u0;
            if (pqbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                pqbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            frb frbVar = this.t0;
            if (frbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                frbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        sr5 sr5Var = this.s;
        if (sr5Var != null) {
            sr5Var.f = bundle.getString("path");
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
        sr5 sr5Var = this.s;
        if (sr5Var != null && (str = sr5Var.f) != null) {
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
        pqb pqbVar;
        pqb pqbVar2;
        a98 a98Var;
        int v0;
        ArrayList<Integer> arrayList;
        j88 j88Var = this.M;
        if (j88Var != null) {
            TLRPC.Chat chat = this.x0;
            pqb pqbVar3 = this.O;
            boolean z = (pqbVar3 != null && pqbVar3.getVisibility() == 0) || ((pqbVar = this.R) != null && pqbVar.getVisibility() == 0) || ((ne2.n0(this.x0) && ne2.N(this.x0)) || ((pqbVar2 = this.N) != null && pqbVar2.getVisibility() == 0));
            Paint paint = j88Var.n;
            int i = j88Var.a;
            rtb rtbVar = j88Var.d;
            if (chat != null) {
                j88Var.w = z;
                j88Var.r = new mqb(sx3.m(chat.title, wtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ol.o());
                a98 a98Var2 = j88Var.x;
                if (a98Var2 != null) {
                    a98Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = a98.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    a98Var = new a98(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    j88Var.x = a98Var;
                } else {
                    if (ne2.I(chat) >= 0) {
                        a98 c = a98.c(i, ne2.I(chat));
                        c.a = ol.M(11.0f);
                        c.d();
                        a98Var = c;
                    } else {
                        a98Var = null;
                    }
                    j88Var.x = a98Var;
                }
                if (a98Var != null) {
                    a98Var.e(j88Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    j88Var.r.m(i4);
                    paint.setColor(wtb.p1(0.1f, i4));
                    a98 a98Var3 = new a98(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    a98Var3.a = ol.M(11.0f);
                    a98Var3.d();
                    j88Var.y = a98Var3;
                    a98Var3.e(j88Var);
                    return;
                }
                int F = ne2.F(chat);
                if (F < 7) {
                    int i5 = wtb.r8[F];
                    j88Var.s = i5;
                    v0 = wtb.v0(i5, rtbVar);
                } else {
                    pg7 pg7Var = yg7.s1(xgc.t0).F3;
                    og7 d = pg7Var != null ? pg7Var.d(F) : null;
                    if (d != null) {
                        j88Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = wtb.r8[0];
                        j88Var.s = i6;
                        v0 = wtb.v0(i6, rtbVar);
                    }
                }
                j88Var.r.m(v0);
                paint.setColor(wtb.p1(0.1f, v0));
                a98 a = a98.a(i, F);
                a.a = ol.M(11.0f);
                a.d();
                j88Var.y = a;
                a.e(j88Var);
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
        pqb pqbVar;
        pqb pqbVar2;
        pqb pqbVar3;
        pqb pqbVar4;
        String str3;
        int i7;
        pqb pqbVar5;
        pqb pqbVar6;
        pqb pqbVar7;
        pqb pqbVar8;
        pqb pqbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ne2.t0(this.x0);
        frb frbVar = this.Q;
        if (frbVar != null) {
            frbVar.setVisibility((this.J != null || ((pqbVar7 = this.K) != null && pqbVar7.getVisibility() == 0) || (((pqbVar8 = this.O) != null && pqbVar8.getVisibility() == 0) || ((pqbVar9 = this.I) != null && pqbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        pqb pqbVar10 = this.Z;
        if (pqbVar10 != null) {
            pqbVar10.setVisibility(ne2.T(this.x0) ? 0 : 8);
        }
        pqb pqbVar11 = this.K;
        if (pqbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                pqbVar11.setVisibility(8);
            } else {
                pqbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(of6.M0(2131751346, "Discussion"), of6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ne2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pqb pqbVar12 = this.K;
                        if (isEmpty) {
                            pqbVar12.u(of6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            pqbVar12.u(of6.M0(2131751346, "Discussion"), z00.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = ne2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pqb pqbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = of6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            pqb pqbVar14 = this.R;
                            pqbVar13.u(M04, str4, false, R.drawable.msg_channel, pqbVar14 != null && pqbVar14.getVisibility() == 0);
                        } else {
                            String M05 = of6.M0(2131748626, "LinkedChannel");
                            String i8 = z00.i("@", K2);
                            pqb pqbVar15 = this.R;
                            pqbVar13.u(M05, i8, false, R.drawable.msg_channel, pqbVar15 != null && pqbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        pqb pqbVar16 = this.I;
        if (pqbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                pqbVar16.setVisibility(8);
            } else {
                pqbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                pqb pqbVar17 = this.I;
                if (z4) {
                    pqbVar17.q(of6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    pqbVar17.q(of6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                    M0 = of6.M0(i7, str3);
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
                    M0 = of6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                pqb pqbVar18 = this.J;
                if (z6) {
                    String M06 = of6.M0(2131752234, "ChannelType");
                    pqb pqbVar19 = this.O;
                    pqbVar18.u(M06, str5, false, R.drawable.msg_channel, (pqbVar19 != null && pqbVar19.getVisibility() == 0) || ((pqbVar3 = this.K) != null && pqbVar3.getVisibility() == 0) || ((pqbVar4 = this.R) != null && pqbVar4.getVisibility() == 0));
                } else {
                    String M07 = of6.M0(2131749138, "GroupType");
                    pqb pqbVar20 = this.O;
                    pqbVar18.u(M07, str5, false, R.drawable.msg_groups, (pqbVar20 != null && pqbVar20.getVisibility() == 0) || ((pqbVar = this.K) != null && pqbVar.getVisibility() == 0) || ((pqbVar2 = this.R) != null && pqbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? of6.M0(2131743570, "TypeLocationGroupEdit") : String.format(z00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), ne2.K(this.x0, false));
                pqb pqbVar21 = this.J;
                String M09 = of6.M0(2131743571, "TypeLocationGroup");
                pqb pqbVar22 = this.O;
                pqbVar21.u(M09, M08, false, R.drawable.msg_channel, (pqbVar22 != null && pqbVar22.getVisibility() == 0) || ((pqbVar5 = this.K) != null && pqbVar5.getVisibility() == 0) || ((pqbVar6 = this.R) != null && pqbVar6.getVisibility() == 0));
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
            this.O.u(of6.M0(2131752186, "ChatHistoryShort"), of6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                pqb pqbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pqbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new sk(this, arrayList, (byte) 9));
                    this.T0.addListener(new cx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(j63.h);
                    this.T0.start();
                } else {
                    pqbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                pqb pqbVar24 = this.V;
                if (pqbVar24 != null) {
                    if (pqbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, sye.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || ne2.Y(this.x0)) {
                    boolean T = ne2.T(this.x0);
                    pqb pqbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = of6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        pqbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = of6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        pqbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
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
                        pqb pqbVar26 = this.Y;
                        String M012 = of6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        pqbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        pqb pqbVar27 = this.Y;
                        CharSequence M013 = of6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        pqb pqbVar28 = this.Z;
                        pqbVar27.u(M013, format, false, R.drawable.msg_user_remove, (pqbVar28 == null || pqbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    pqb pqbVar29 = this.V;
                    if (pqbVar29 != null) {
                        CharSequence M014 = of6.M0(2131748378, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        pqb pqbVar30 = this.Z;
                        pqbVar29.u(M014, format2, false, R.drawable.msg_requests, (pqbVar30 == null || pqbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    pqb pqbVar31 = this.U;
                    String M015 = of6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    pqbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    pqb pqbVar32 = this.Y;
                    CharSequence M016 = of6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    pqb pqbVar33 = this.Z;
                    pqbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (pqbVar33 == null || pqbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                pqb pqbVar34 = this.X;
                String M017 = of6.M0(2131752484, "ChannelAdministrators");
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
                pqbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || ne2.Y(this.x0)) {
                    pqb pqbVar35 = this.U;
                    String M018 = of6.M0(2131752341, "ChannelMembers");
                    pqb pqbVar36 = this.Z;
                    pqbVar35.o(R.drawable.msg_groups, M018, pqbVar36 != null && pqbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    pqb pqbVar37 = this.Y;
                    if (z10) {
                        String M019 = of6.M0(2131752419, null);
                        pqb pqbVar38 = this.Z;
                        pqbVar37.o(R.drawable.msg_chats_remove, M019, pqbVar38 != null && pqbVar38.getVisibility() == 0);
                    } else {
                        pqbVar37.o(R.drawable.msg_permissions, of6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, of6.M0(2131752247, "ChannelSubscribers"), true);
                    pqb pqbVar39 = this.Y;
                    String M020 = of6.M0(2131752419, null);
                    pqb pqbVar40 = this.Z;
                    pqbVar39.o(R.drawable.msg_chats_remove, M020, pqbVar40 != null && pqbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, of6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(ne2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !ne2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                pqb pqbVar41 = this.W;
                if (i17 > 0) {
                    pqbVar41.u(of6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    pqbVar41.u(of6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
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
                            ds7.e().j(bw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new q5c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof q5c)) {
                    q5c q5cVar = (q5c) fragmentStack.get(i);
                    if (q5cVar.f() != null && q5cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(q5cVar, false);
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
            this.l0.u(of6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(of6.M0(2131752977, null), of6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // rr5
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
            String M0 = of6.M0(2131746093, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(of6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? of6.M0(2131746093, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? of6.M0(2131746093, null) : of6.a0(null, null, 2131746098, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = of6.M0(2131746100, null);
        }
        str = str2;
        this.P.u(of6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(of6.M0(2131746810, null), of6.M0(2131746800, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(of6.M0(2131746810, null), e5b.b1(false, of6.a0(null, null, 2131746784, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // rr5
    public final void U() {
    }
}
