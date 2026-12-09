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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class eb2 extends e implements lt5, zu7 {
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
    public ska H;
    public boolean H0;
    public gtb I;
    public boolean I0;
    public gtb J;
    public boolean J0;
    public gtb K;
    public boolean K0;
    public gtb L;
    public TLRPC.ChatReactions L0;
    public eb8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public gtb N;
    public boolean N0;
    public gtb O;
    public boolean O0;
    public gtb P;
    public boolean P0;
    public wtb Q;
    public final ArrayList Q0;
    public gtb R;
    public final bb2 R0;
    public LinearLayout S;
    public ia9 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public gtb U;
    public gtb V;
    public gtb W;
    public gtb X;
    public gtb Y;
    public gtb Z;
    public aua a;
    public gtb a0;
    public de b;
    public gtb b0;
    public UndoView c;
    public cb2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public uc0 e;
    public evb e0;
    public k91 f;
    public gtb f0;
    public gtb g0;
    public AnimatorSet h;
    public zp2 h0;
    public wtb i0;
    public gtb j0;
    public wtb k0;
    public gtb l0;
    public gtb m0;
    public RadialProgressView n;
    public gtb n0;
    public gtb o0;
    public gtb p0;
    public gtb q0;
    public final zc0 r;
    public gtb r0;
    public final mt5 s;
    public wtb s0;
    public wtb t0;
    public gtb u0;
    public TLRPC.FileLocation v0;
    public xw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public k6a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public eb2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new bb2(this);
        this.r = new zc0((iwb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new mt5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new mt5((M0 == null || !we2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xi4 xi4Var = new xi4(10);
        xi4Var.a.setTypeface(bm.q1("fonts/num.otf"));
        xi4Var.f = nwb.x0(null, nwb.Ak, false);
        xi4Var.n = false;
        spannableStringBuilder.setSpan(xi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // lt5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // lt5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // lt5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
    }

    public final boolean c0(boolean z) {
        xw3 xw3Var;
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
            xw3 xw3Var2 = this.w;
            if ((xw3Var2 != null && !this.D0.first_name.equals(xw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = kh6.M0(2131743314, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131752957, null);
                    alertDialog$Builder.j(kh6.M0(2131754201, null), new xa2(this, b2));
                    alertDialog$Builder.g(kh6.M0(2131747246, null), new xa2(this, b));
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
        if ((chatFull != null && we2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((xw3Var = this.w) != null && !this.x0.title.equals(xw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = kh6.M0(2131743314, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.J0) {
                    deVar2.U = kh6.M0(2131752264, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = kh6.M0(2131749139, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(kh6.M0(2131754201, "ApplyTheme"), new xa2(this, (byte) 2));
                alertDialog$Builder2.g(kh6.M0(2131747246, "PassportDiscard"), new xa2(this, (byte) 3));
                showDialog(deVar2);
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
        final eb2 eb2Var;
        int i;
        CharSequence charSequence;
        rz0 rz0Var;
        int i2;
        Context context2;
        hxb hxbVar;
        int i3;
        int i4;
        int i5;
        boolean z;
        CharSequence b1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final eb2 eb2Var2;
        long j;
        final long j2;
        boolean z2;
        String format;
        int i6;
        gtb gtbVar;
        gtb gtbVar2;
        int i7;
        int i8;
        gtb gtbVar3;
        gtb gtbVar4;
        gtb gtbVar5;
        gtb gtbVar6;
        TLRPC.ChatFull chatFull;
        int i9;
        byte b;
        Context context3;
        final eb2 eb2Var3;
        byte b2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b3 = 1;
        setHasOwnBackground(true);
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 24));
        rz0 rz0Var2 = new rz0(this, context, (byte) 2);
        rz0Var2.setOnTouchListener(new m12((byte) 3));
        this.fragmentView = rz0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        k6a k6aVar = new k6a(context, this.x, this.resourceProvider, false);
        this.y = k6aVar;
        k6aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        rz0Var2.addView(this.y, k1f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(kh6.L0(2131752380));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i10 = nwb.d6;
        lxb.h(i10, null, linearLayout2);
        u1Var.addView(this.d, k1f.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, k1f.o(-1, -2));
        uc0 uc0Var = new uc0((byte) 3, context, this);
        this.e = uc0Var;
        uc0Var.setRoundRadius(this.F0 ? bm.M(16.0f) : bm.M(32.0f));
        byte b4 = 4;
        if (this.D0 != null || we2.d(this.x0)) {
            uc0 uc0Var2 = this.e;
            boolean z3 = kh6.a0;
            frameLayout.addView(uc0Var2, k1f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(this, context, paint, b4);
            this.f = k91Var;
            boolean z4 = kh6.a0;
            frameLayout.addView(k91Var, k1f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(bm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = kh6.a0;
            frameLayout.addView(radialProgressView2, k1f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b3;
                    byte b6 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b5) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j3 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = eb2Var4.w0;
                            gtb gtbVar7 = eb2Var4.I;
                            boolean z6 = gtbVar7 != null && gtbVar7.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j4;
                            tb2Var.o0 = z6;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M02;
                            mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b6);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
        } else {
            uc0 uc0Var3 = this.e;
            boolean z6 = kh6.a0;
            frameLayout.addView(uc0Var3, k1f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        xw3 xw3Var2 = new xw3(context, rz0Var2, this);
        this.w = xw3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r23 = 0;
            xw3Var2.setHint(kh6.L0(2131752998));
        } else if (this.J0) {
            xw3Var2.setHint(kh6.M0(2131751082, "EnterChannelName"));
            r23 = false;
        } else {
            xw3Var2.setHint(kh6.M0(2131749160, "GroupName"));
            r23 = false;
        }
        xw3 xw3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        xw3Var3.setEnabled((chat != null || we2.d(chat)) ? true : r23);
        xw3 xw3Var4 = this.w;
        xw3Var4.setFocusable(xw3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r23] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        xw3 xw3Var5 = this.w;
        boolean z7 = kh6.a0;
        frameLayout.addView(xw3Var5, k1f.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, k1f.o(-1, -2));
        final byte b5 = 12;
        if (this.D0 != null || we2.d(this.x0)) {
            cb2 cb2Var = new cb2(context);
            this.c0 = cb2Var;
            lxb.Q(cb2Var, nwb.M0(r23), null, lxb.M(nwb.i6));
            this.c0.g(nwb.v6, nwb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b5;
                    byte b6 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = eb2Var4.w0;
                            gtb gtbVar7 = eb2Var4.I;
                            boolean z62 = gtbVar7 != null && gtbVar7.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j4;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M02;
                            mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b6);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, k1f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        lxb.E(this.F, nwb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i11 = nwb.G6;
        lxb.X(editTextBoldCursor2, i11, null);
        int i12 = r23;
        this.F.setPadding(i12, i12, i12, bm.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(kh6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        byte b6 = 6;
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || we2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(dv7.d4)});
        this.F.setHint(kh6.M0(2131751418, "DescriptionOptionalPlaceholder"));
        lxb.u(this.F, i11);
        this.F.setCursorSize(bm.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, k1f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, k1f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new t6(this, b6));
        this.F.addTextChangedListener(new qj1((byte) 1));
        ska skaVar = new ska(context);
        this.H = skaVar;
        u1Var.addView(skaVar, k1f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, k1f.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                gtb gtbVar7 = new gtb(context);
                this.I = gtbVar7;
                lxb.Q(gtbVar7, nwb.M0(true), lxb.M(i10), lxb.M(nwb.i6));
                this.G.addView(this.I, k1f.o(-1, -2));
                final byte b7 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b7;
                        byte b62 = 4;
                        ws5 ws5Var = null;
                        eb2 eb2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ai2 ai2Var = new ai2(bundle);
                                ai2Var.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var);
                                break;
                            case 1:
                                bb2 bb2Var = eb2Var4.R0;
                                long j32 = eb2Var4.C0;
                                if (!eb2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ai2 ai2Var2 = new ai2(bundle2);
                                ai2Var2.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var2);
                                break;
                            case 3:
                                eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                break;
                            case 4:
                                eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                break;
                            case 5:
                                eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                break;
                            case 6:
                                eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var4.C0);
                                eb2Var4.presentFragment(new gg1(bundle3));
                                break;
                            case 8:
                                eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                break;
                            case 9:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                break;
                            case 12:
                                eb2Var4.n0();
                                break;
                            case 13:
                                eb2Var4.i0();
                                break;
                            case 14:
                                eb2 eb2Var5 = this.b;
                                dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(eb2Var4)) {
                                    qi6 qi6Var = new qi6(4);
                                    qi6Var.m0 = -eb2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                    eb2Var4.presentFragment(qi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = eb2Var4.w0;
                                gtb gtbVar72 = eb2Var4.I;
                                boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                tb2 tb2Var = new tb2(null);
                                tb2Var.N = new ArrayList();
                                tb2Var.O = new ArrayList();
                                tb2Var.Q = new ArrayList();
                                tb2Var.d0 = true;
                                tb2Var.g0 = new ArrayList();
                                tb2Var.p0 = new HashMap();
                                tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                tb2Var.t0 = false;
                                tb2Var.a0 = j4;
                                tb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                tb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var4.presentFragment(tb2Var);
                                break;
                            case 17:
                                long j5 = eb2Var4.w0;
                                mc2 mc2Var = new mc2(null);
                                mc2Var.w = new ArrayList();
                                mc2Var.P = false;
                                mc2Var.Q = false;
                                mc2Var.F = j5;
                                TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                mc2Var.f = M02;
                                mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                                mc2Var.h = eb2Var4.y0;
                                eb2Var4.presentFragment(mc2Var);
                                break;
                            case 18:
                                jr8 jr8Var = new jr8(eb2Var4.w0);
                                jr8Var.s = new xa2(eb2Var4, b62);
                                eb2Var4.presentFragment(jr8Var);
                                break;
                            case 19:
                                eb2Var4.f0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                qh5Var.c = eb2Var4.M0;
                                qh5Var.m0 = eb2Var4;
                                eb2Var4.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                ai2 ai2Var3 = new ai2(bundle4);
                                ai2Var3.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var3);
                                break;
                            case 22:
                                aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                eb2Var4.presentFragment(aq6Var);
                                break;
                            case 23:
                                if (!we2.V(eb2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var4.w0);
                                    df2 df2Var = new df2(bundle5);
                                    TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                    df2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (df2Var.a == null) {
                                            df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                        }
                                        df2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            df2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            df2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            df2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var4.presentFragment(df2Var);
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = j07.j(9, "chatMode");
                                j6.putLong("chat_id", eb2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                eb2Var4.presentFragment(new kw1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                gtb gtbVar8 = new gtb(context);
                this.J = gtbVar8;
                lxb.Q(gtbVar8, nwb.M0(true), lxb.M(i10), lxb.M(nwb.i6));
                this.G.addView(this.J, k1f.o(-1, -2));
                final byte b8 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 4;
                        ws5 ws5Var = null;
                        eb2 eb2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ai2 ai2Var = new ai2(bundle);
                                ai2Var.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var);
                                break;
                            case 1:
                                bb2 bb2Var = eb2Var4.R0;
                                long j32 = eb2Var4.C0;
                                if (!eb2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ai2 ai2Var2 = new ai2(bundle2);
                                ai2Var2.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var2);
                                break;
                            case 3:
                                eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                break;
                            case 4:
                                eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                break;
                            case 5:
                                eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                break;
                            case 6:
                                eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var4.C0);
                                eb2Var4.presentFragment(new gg1(bundle3));
                                break;
                            case 8:
                                eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                break;
                            case 9:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                break;
                            case 12:
                                eb2Var4.n0();
                                break;
                            case 13:
                                eb2Var4.i0();
                                break;
                            case 14:
                                eb2 eb2Var5 = this.b;
                                dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(eb2Var4)) {
                                    qi6 qi6Var = new qi6(4);
                                    qi6Var.m0 = -eb2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                    eb2Var4.presentFragment(qi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = eb2Var4.w0;
                                gtb gtbVar72 = eb2Var4.I;
                                boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                tb2 tb2Var = new tb2(null);
                                tb2Var.N = new ArrayList();
                                tb2Var.O = new ArrayList();
                                tb2Var.Q = new ArrayList();
                                tb2Var.d0 = true;
                                tb2Var.g0 = new ArrayList();
                                tb2Var.p0 = new HashMap();
                                tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                tb2Var.t0 = false;
                                tb2Var.a0 = j4;
                                tb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                tb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var4.presentFragment(tb2Var);
                                break;
                            case 17:
                                long j5 = eb2Var4.w0;
                                mc2 mc2Var = new mc2(null);
                                mc2Var.w = new ArrayList();
                                mc2Var.P = false;
                                mc2Var.Q = false;
                                mc2Var.F = j5;
                                TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                mc2Var.f = M02;
                                mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                                mc2Var.h = eb2Var4.y0;
                                eb2Var4.presentFragment(mc2Var);
                                break;
                            case 18:
                                jr8 jr8Var = new jr8(eb2Var4.w0);
                                jr8Var.s = new xa2(eb2Var4, b62);
                                eb2Var4.presentFragment(jr8Var);
                                break;
                            case 19:
                                eb2Var4.f0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                qh5Var.c = eb2Var4.M0;
                                qh5Var.m0 = eb2Var4;
                                eb2Var4.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                ai2 ai2Var3 = new ai2(bundle4);
                                ai2Var3.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var3);
                                break;
                            case 22:
                                aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                eb2Var4.presentFragment(aq6Var);
                                break;
                            case 23:
                                if (!we2.V(eb2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var4.w0);
                                    df2 df2Var = new df2(bundle5);
                                    TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                    df2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (df2Var.a == null) {
                                            df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                        }
                                        df2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            df2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            df2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            df2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var4.presentFragment(df2Var);
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = j07.j(9, "chatMode");
                                j6.putLong("chat_id", eb2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                eb2Var4.presentFragment(new kw1(j6));
                                break;
                        }
                    }
                });
            }
            if (we2.T(this.x0) && ((this.J0 && we2.y(1, this.x0)) || (!this.J0 && we2.y(0, this.x0)))) {
                gtb gtbVar9 = new gtb(context);
                this.K = gtbVar9;
                lxb.Q(gtbVar9, nwb.M0(true), lxb.M(i10), lxb.M(nwb.i6));
                this.G.addView(this.K, k1f.o(-1, -2));
                final byte b9 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 4;
                        ws5 ws5Var = null;
                        eb2 eb2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ai2 ai2Var = new ai2(bundle);
                                ai2Var.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var);
                                break;
                            case 1:
                                bb2 bb2Var = eb2Var4.R0;
                                long j32 = eb2Var4.C0;
                                if (!eb2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ai2 ai2Var2 = new ai2(bundle2);
                                ai2Var2.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var2);
                                break;
                            case 3:
                                eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                break;
                            case 4:
                                eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                break;
                            case 5:
                                eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                break;
                            case 6:
                                eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var4.C0);
                                eb2Var4.presentFragment(new gg1(bundle3));
                                break;
                            case 8:
                                eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                break;
                            case 9:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                break;
                            case 12:
                                eb2Var4.n0();
                                break;
                            case 13:
                                eb2Var4.i0();
                                break;
                            case 14:
                                eb2 eb2Var5 = this.b;
                                dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(eb2Var4)) {
                                    qi6 qi6Var = new qi6(4);
                                    qi6Var.m0 = -eb2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                    eb2Var4.presentFragment(qi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = eb2Var4.w0;
                                gtb gtbVar72 = eb2Var4.I;
                                boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                tb2 tb2Var = new tb2(null);
                                tb2Var.N = new ArrayList();
                                tb2Var.O = new ArrayList();
                                tb2Var.Q = new ArrayList();
                                tb2Var.d0 = true;
                                tb2Var.g0 = new ArrayList();
                                tb2Var.p0 = new HashMap();
                                tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                tb2Var.t0 = false;
                                tb2Var.a0 = j4;
                                tb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                tb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var4.presentFragment(tb2Var);
                                break;
                            case 17:
                                long j5 = eb2Var4.w0;
                                mc2 mc2Var = new mc2(null);
                                mc2Var.w = new ArrayList();
                                mc2Var.P = false;
                                mc2Var.Q = false;
                                mc2Var.F = j5;
                                TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                mc2Var.f = M02;
                                mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                                mc2Var.h = eb2Var4.y0;
                                eb2Var4.presentFragment(mc2Var);
                                break;
                            case 18:
                                jr8 jr8Var = new jr8(eb2Var4.w0);
                                jr8Var.s = new xa2(eb2Var4, b62);
                                eb2Var4.presentFragment(jr8Var);
                                break;
                            case 19:
                                eb2Var4.f0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                qh5Var.c = eb2Var4.M0;
                                qh5Var.m0 = eb2Var4;
                                eb2Var4.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                ai2 ai2Var3 = new ai2(bundle4);
                                ai2Var3.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var3);
                                break;
                            case 22:
                                aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                eb2Var4.presentFragment(aq6Var);
                                break;
                            case 23:
                                if (!we2.V(eb2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var4.w0);
                                    df2 df2Var = new df2(bundle5);
                                    TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                    df2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (df2Var.a == null) {
                                            df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                        }
                                        df2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            df2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            df2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            df2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var4.presentFragment(df2Var);
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = j07.j(9, "chatMode");
                                j6.putLong("chat_id", eb2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                eb2Var4.presentFragment(new kw1(j6));
                                break;
                        }
                    }
                });
            }
            if (we2.V(this.x0) && this.J0 && we2.y(1, this.x0)) {
                gtb gtbVar10 = new gtb(context);
                this.L = gtbVar10;
                lxb.Q(gtbVar10, nwb.M0(true), lxb.M(i10), lxb.M(nwb.i6));
                this.L.s(kh6.L0(2131746762), "", R.drawable.msg_markunread, true);
                this.G.addView(this.L, k1f.o(-1, -2));
                final byte b10 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b10;
                        byte b62 = 4;
                        ws5 ws5Var = null;
                        eb2 eb2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ai2 ai2Var = new ai2(bundle);
                                ai2Var.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var);
                                break;
                            case 1:
                                bb2 bb2Var = eb2Var4.R0;
                                long j32 = eb2Var4.C0;
                                if (!eb2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ai2 ai2Var2 = new ai2(bundle2);
                                ai2Var2.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var2);
                                break;
                            case 3:
                                eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                break;
                            case 4:
                                eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                break;
                            case 5:
                                eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                break;
                            case 6:
                                eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var4.C0);
                                eb2Var4.presentFragment(new gg1(bundle3));
                                break;
                            case 8:
                                eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                break;
                            case 9:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                break;
                            case 12:
                                eb2Var4.n0();
                                break;
                            case 13:
                                eb2Var4.i0();
                                break;
                            case 14:
                                eb2 eb2Var5 = this.b;
                                dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(eb2Var4)) {
                                    qi6 qi6Var = new qi6(4);
                                    qi6Var.m0 = -eb2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                    eb2Var4.presentFragment(qi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = eb2Var4.w0;
                                gtb gtbVar72 = eb2Var4.I;
                                boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                tb2 tb2Var = new tb2(null);
                                tb2Var.N = new ArrayList();
                                tb2Var.O = new ArrayList();
                                tb2Var.Q = new ArrayList();
                                tb2Var.d0 = true;
                                tb2Var.g0 = new ArrayList();
                                tb2Var.p0 = new HashMap();
                                tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                tb2Var.t0 = false;
                                tb2Var.a0 = j4;
                                tb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                tb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var4.presentFragment(tb2Var);
                                break;
                            case 17:
                                long j5 = eb2Var4.w0;
                                mc2 mc2Var = new mc2(null);
                                mc2Var.w = new ArrayList();
                                mc2Var.P = false;
                                mc2Var.Q = false;
                                mc2Var.F = j5;
                                TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                mc2Var.f = M02;
                                mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                                mc2Var.h = eb2Var4.y0;
                                eb2Var4.presentFragment(mc2Var);
                                break;
                            case 18:
                                jr8 jr8Var = new jr8(eb2Var4.w0);
                                jr8Var.s = new xa2(eb2Var4, b62);
                                eb2Var4.presentFragment(jr8Var);
                                break;
                            case 19:
                                eb2Var4.f0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                qh5Var.c = eb2Var4.M0;
                                qh5Var.m0 = eb2Var4;
                                eb2Var4.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                ai2 ai2Var3 = new ai2(bundle4);
                                ai2Var3.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var3);
                                break;
                            case 22:
                                aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                eb2Var4.presentFragment(aq6Var);
                                break;
                            case 23:
                                if (!we2.V(eb2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var4.w0);
                                    df2 df2Var = new df2(bundle5);
                                    TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                    df2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (df2Var.a == null) {
                                            df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                        }
                                        df2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            df2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            df2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            df2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var4.presentFragment(df2Var);
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = j07.j(9, "chatMode");
                                j6.putLong("chat_id", eb2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                eb2Var4.presentFragment(new kw1(j6));
                                break;
                        }
                    }
                });
            }
            if (we2.V(this.x0) && we2.d(this.x0)) {
                i = i10;
                charSequence = "";
                rz0Var = rz0Var2;
                i9 = 12;
                b = 15;
                eb8 eb8Var = new eb8(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = eb8Var;
                lxb.Q(eb8Var, nwb.M0(true), lxb.M(i), lxb.M(nwb.i6));
                this.G.addView(this.M, k1f.o(-1, -2));
                final byte b11 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b11;
                        byte b62 = 4;
                        ws5 ws5Var = null;
                        eb2 eb2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ai2 ai2Var = new ai2(bundle);
                                ai2Var.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var);
                                break;
                            case 1:
                                bb2 bb2Var = eb2Var4.R0;
                                long j32 = eb2Var4.C0;
                                if (!eb2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ai2 ai2Var2 = new ai2(bundle2);
                                ai2Var2.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var2);
                                break;
                            case 3:
                                eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                break;
                            case 4:
                                eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                break;
                            case 5:
                                eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                break;
                            case 6:
                                eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var4.C0);
                                eb2Var4.presentFragment(new gg1(bundle3));
                                break;
                            case 8:
                                eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                break;
                            case 9:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                break;
                            case 12:
                                eb2Var4.n0();
                                break;
                            case 13:
                                eb2Var4.i0();
                                break;
                            case 14:
                                eb2 eb2Var5 = this.b;
                                dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(eb2Var4)) {
                                    qi6 qi6Var = new qi6(4);
                                    qi6Var.m0 = -eb2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                    eb2Var4.presentFragment(qi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = eb2Var4.w0;
                                gtb gtbVar72 = eb2Var4.I;
                                boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                tb2 tb2Var = new tb2(null);
                                tb2Var.N = new ArrayList();
                                tb2Var.O = new ArrayList();
                                tb2Var.Q = new ArrayList();
                                tb2Var.d0 = true;
                                tb2Var.g0 = new ArrayList();
                                tb2Var.p0 = new HashMap();
                                tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                tb2Var.t0 = false;
                                tb2Var.a0 = j4;
                                tb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                tb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var4.presentFragment(tb2Var);
                                break;
                            case 17:
                                long j5 = eb2Var4.w0;
                                mc2 mc2Var = new mc2(null);
                                mc2Var.w = new ArrayList();
                                mc2Var.P = false;
                                mc2Var.Q = false;
                                mc2Var.F = j5;
                                TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                mc2Var.f = M02;
                                mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                                mc2Var.h = eb2Var4.y0;
                                eb2Var4.presentFragment(mc2Var);
                                break;
                            case 18:
                                jr8 jr8Var = new jr8(eb2Var4.w0);
                                jr8Var.s = new xa2(eb2Var4, b62);
                                eb2Var4.presentFragment(jr8Var);
                                break;
                            case 19:
                                eb2Var4.f0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                qh5Var.c = eb2Var4.M0;
                                qh5Var.m0 = eb2Var4;
                                eb2Var4.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                ai2 ai2Var3 = new ai2(bundle4);
                                ai2Var3.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var3);
                                break;
                            case 22:
                                aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                eb2Var4.presentFragment(aq6Var);
                                break;
                            case 23:
                                if (!we2.V(eb2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var4.w0);
                                    df2 df2Var = new df2(bundle5);
                                    TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                    df2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (df2Var.a == null) {
                                            df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                        }
                                        df2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            df2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            df2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            df2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var4.presentFragment(df2Var);
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = j07.j(9, "chatMode");
                                j6.putLong("chat_id", eb2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                eb2Var4.presentFragment(new kw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i = i10;
                charSequence = "";
                rz0Var = rz0Var2;
                i9 = 12;
                b = 15;
            }
            if (!we2.V(this.x0) || we2.Y(this.x0)) {
                context3 = context;
                i2 = i9;
                eb2Var3 = this;
                b2 = b;
            } else {
                long j4 = -this.x0.id;
                gtb gtbVar11 = new gtb(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.N = gtbVar11;
                lxb.Q(gtbVar11, nwb.M0(true), lxb.M(i), lxb.M(nwb.i6));
                this.N.n(R.drawable.msg_translate, kh6.L0(2131752425), this.x0.autotranslation);
                final byte b12 = 0;
                getMessagesController().G0().a(j4, new glc(this) { // from class: va2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // glc
                    public final void a(Object obj) {
                        byte b13 = b12;
                        eb2 eb2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b13) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    eb2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < eb2Var4.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                eb2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, k1f.o(-1, -2));
                b2 = b;
                i2 = 12;
                eb2Var3 = this;
                this.N.setOnClickListener(new xg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!eb2Var3.J0 && we2.w(2, eb2Var3.x0) && (we2.T(eb2Var3.x0) || eb2Var3.x0.creator)) {
                gtb gtbVar12 = new gtb(context3);
                eb2Var3.O = gtbVar12;
                lxb.Q(gtbVar12, nwb.M0(true), lxb.M(i), lxb.M(nwb.i6));
                eb2Var3.G.addView(eb2Var3.O, k1f.o(-1, -2));
                eb2Var3.O.setOnClickListener(new cd1(eb2Var3, context3, b2));
            }
            if (we2.n0(eb2Var3.x0) && we2.N(eb2Var3.x0) && !we2.Y(eb2Var3.x0)) {
                final byte b13 = 1;
                xi7.s1(eb2Var3.currentAccount).G0().a(-eb2Var3.x0.id, new glc(eb2Var3) { // from class: va2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var3;
                    }

                    @Override // glc
                    public final void a(Object obj) {
                        byte b132 = b13;
                        eb2 eb2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b132) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    eb2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < eb2Var4.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                eb2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                Context context4 = context3;
                eb2Var = this;
                eb8 eb8Var2 = new eb8(eb2Var3.currentAccount, -eb2Var3.x0.id, getResourceProvider(), context4);
                eb2Var.M = eb8Var2;
                lxb.Q(eb8Var2, nwb.M0(true), lxb.M(i), lxb.M(nwb.i6));
                eb2Var.G.addView(eb2Var.M, k1f.o(-1, -2));
                final byte b14 = 20;
                eb2Var.M.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b14;
                        byte b62 = 4;
                        ws5 ws5Var = null;
                        eb2 eb2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ai2 ai2Var = new ai2(bundle);
                                ai2Var.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var);
                                break;
                            case 1:
                                bb2 bb2Var = eb2Var4.R0;
                                long j32 = eb2Var4.C0;
                                if (!eb2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, eb2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ai2 ai2Var2 = new ai2(bundle2);
                                ai2Var2.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var2);
                                break;
                            case 3:
                                eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                break;
                            case 4:
                                eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                break;
                            case 5:
                                eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                break;
                            case 6:
                                eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var4.C0);
                                eb2Var4.presentFragment(new gg1(bundle3));
                                break;
                            case 8:
                                eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                break;
                            case 9:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                break;
                            case 10:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                break;
                            case 11:
                                v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                break;
                            case 12:
                                eb2Var4.n0();
                                break;
                            case 13:
                                eb2Var4.i0();
                                break;
                            case 14:
                                eb2 eb2Var5 = this.b;
                                dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                break;
                            case 15:
                                if (bm.K1(eb2Var4)) {
                                    qi6 qi6Var = new qi6(4);
                                    qi6Var.m0 = -eb2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                    eb2Var4.presentFragment(qi6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = eb2Var4.w0;
                                gtb gtbVar72 = eb2Var4.I;
                                boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                tb2 tb2Var = new tb2(null);
                                tb2Var.N = new ArrayList();
                                tb2Var.O = new ArrayList();
                                tb2Var.Q = new ArrayList();
                                tb2Var.d0 = true;
                                tb2Var.g0 = new ArrayList();
                                tb2Var.p0 = new HashMap();
                                tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                tb2Var.t0 = false;
                                tb2Var.a0 = j42;
                                tb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                tb2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var4.presentFragment(tb2Var);
                                break;
                            case 17:
                                long j5 = eb2Var4.w0;
                                mc2 mc2Var = new mc2(null);
                                mc2Var.w = new ArrayList();
                                mc2Var.P = false;
                                mc2Var.Q = false;
                                mc2Var.F = j5;
                                TLRPC.Chat M02 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                mc2Var.f = M02;
                                mc2Var.s = we2.T(M02) && !mc2Var.f.megagroup;
                                mc2Var.h = eb2Var4.y0;
                                eb2Var4.presentFragment(mc2Var);
                                break;
                            case 18:
                                jr8 jr8Var = new jr8(eb2Var4.w0);
                                jr8Var.s = new xa2(eb2Var4, b62);
                                eb2Var4.presentFragment(jr8Var);
                                break;
                            case 19:
                                eb2Var4.f0();
                                break;
                            case 20:
                                qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                qh5Var.c = eb2Var4.M0;
                                qh5Var.m0 = eb2Var4;
                                eb2Var4.presentFragment(qh5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                ai2 ai2Var3 = new ai2(bundle4);
                                ai2Var3.B0(eb2Var4.y0);
                                eb2Var4.presentFragment(ai2Var3);
                                break;
                            case 22:
                                aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                eb2Var4.presentFragment(aq6Var);
                                break;
                            case 23:
                                if (!we2.V(eb2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var4.w0);
                                    df2 df2Var = new df2(bundle5);
                                    TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                    df2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (df2Var.a == null) {
                                            df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                        }
                                        df2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            df2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            df2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            df2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var4.presentFragment(df2Var);
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = j07.j(9, "chatMode");
                                j6.putLong("chat_id", eb2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                eb2Var4.presentFragment(new kw1(j6));
                                break;
                        }
                    }
                });
            } else {
                eb2Var = eb2Var3;
            }
            if (eb2Var.J0 || !eb2Var.x0.creator) {
                context2 = context;
            } else {
                gtb gtbVar13 = new gtb(23, null, context, false, true);
                context2 = context;
                eb2Var.R = gtbVar13;
                lxb.Q(gtbVar13, nwb.M0(true), lxb.M(i), lxb.M(nwb.i6));
                eb2Var.R.n(R.drawable.msg_topics, kh6.L0(2131752240), eb2Var.F0);
                eb2Var.R.getCheckBox().setIcon(eb2Var.G0 ? 0 : R.drawable.permission_locked);
                eb2Var.G.addView(eb2Var.R, k1f.c(-2.0f, -1));
                eb2Var.R.setOnClickListener(new cd1((Object) eb2Var, (Object) frameLayout, (byte) 16));
            }
            eb2Var.t0();
        } else {
            eb2Var = this;
            i = i10;
            charSequence = "";
            rz0Var = rz0Var2;
            i2 = 12;
            context2 = context;
        }
        eb2Var.simpleActionBar.E();
        if (eb2Var.D0 == null && !we2.d(eb2Var.x0) && eb2Var.O == null) {
            hxbVar = null;
        } else {
            hxbVar = null;
            eb2Var.a = eb2Var.simpleActionBar.C(1, kh6.L0(2131745610), null, null);
        }
        if (eb2Var.I == null && eb2Var.O == null && eb2Var.J == null && eb2Var.K == null && eb2Var.R == null) {
            i3 = -2;
            i4 = -1;
        } else {
            wtb wtbVar = new wtb(i2, eb2Var.resourceProvider, context2);
            eb2Var.Q = wtbVar;
            if (eb2Var.R != null) {
                wtbVar.setText(kh6.L0(2131750541));
            } else {
                wtbVar.setFixedSize(i2);
            }
            i3 = -2;
            i4 = -1;
            u1Var.addView(eb2Var.Q, k1f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        eb2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(eb2Var.S, k1f.o(i4, i3));
        final byte b15 = 8;
        if (eb2Var.x0 != null) {
            gtb gtbVar14 = new gtb(context2);
            eb2Var.Y = gtbVar14;
            pg0 M0 = nwb.M0(false);
            int i13 = nwb.i6;
            lxb.Q(gtbVar14, M0, hxbVar, lxb.M(i13));
            gtb gtbVar15 = eb2Var.Y;
            if (!we2.T(eb2Var.x0)) {
                TLRPC.Chat chat3 = eb2Var.x0;
                if (!chat3.creator && (!we2.N(chat3) || !we2.d(eb2Var.x0))) {
                    i6 = 8;
                    gtbVar15.setVisibility(i6);
                    final byte b16 = 21;
                    eb2Var.Y.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b16;
                            byte b62 = 4;
                            ws5 ws5Var = null;
                            eb2 eb2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ai2 ai2Var = new ai2(bundle);
                                    ai2Var.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = eb2Var4.R0;
                                    long j32 = eb2Var4.C0;
                                    if (!eb2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ai2 ai2Var2 = new ai2(bundle2);
                                    ai2Var2.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var2);
                                    break;
                                case 3:
                                    eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                    break;
                                case 4:
                                    eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                    break;
                                case 5:
                                    eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                    break;
                                case 6:
                                    eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var4.C0);
                                    eb2Var4.presentFragment(new gg1(bundle3));
                                    break;
                                case 8:
                                    eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                    break;
                                case 9:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                    break;
                                case 12:
                                    eb2Var4.n0();
                                    break;
                                case 13:
                                    eb2Var4.i0();
                                    break;
                                case 14:
                                    eb2 eb2Var5 = this.b;
                                    dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(eb2Var4)) {
                                        qi6 qi6Var = new qi6(4);
                                        qi6Var.m0 = -eb2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                        eb2Var4.presentFragment(qi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = eb2Var4.w0;
                                    gtb gtbVar72 = eb2Var4.I;
                                    boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                    tb2 tb2Var = new tb2(null);
                                    tb2Var.N = new ArrayList();
                                    tb2Var.O = new ArrayList();
                                    tb2Var.Q = new ArrayList();
                                    tb2Var.d0 = true;
                                    tb2Var.g0 = new ArrayList();
                                    tb2Var.p0 = new HashMap();
                                    tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                    tb2Var.t0 = false;
                                    tb2Var.a0 = j42;
                                    tb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                    tb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var4.presentFragment(tb2Var);
                                    break;
                                case 17:
                                    long j5 = eb2Var4.w0;
                                    mc2 mc2Var = new mc2(null);
                                    mc2Var.w = new ArrayList();
                                    mc2Var.P = false;
                                    mc2Var.Q = false;
                                    mc2Var.F = j5;
                                    TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    mc2Var.f = M022;
                                    mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                    mc2Var.h = eb2Var4.y0;
                                    eb2Var4.presentFragment(mc2Var);
                                    break;
                                case 18:
                                    jr8 jr8Var = new jr8(eb2Var4.w0);
                                    jr8Var.s = new xa2(eb2Var4, b62);
                                    eb2Var4.presentFragment(jr8Var);
                                    break;
                                case 19:
                                    eb2Var4.f0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                    qh5Var.c = eb2Var4.M0;
                                    qh5Var.m0 = eb2Var4;
                                    eb2Var4.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                    ai2 ai2Var3 = new ai2(bundle4);
                                    ai2Var3.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var3);
                                    break;
                                case 22:
                                    aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                    aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                    eb2Var4.presentFragment(aq6Var);
                                    break;
                                case 23:
                                    if (!we2.V(eb2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var4.w0);
                                        df2 df2Var = new df2(bundle5);
                                        TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                        df2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (df2Var.a == null) {
                                                df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                            }
                                            df2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                df2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                df2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                df2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var4.presentFragment(df2Var);
                                        break;
                                    } else {
                                        eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = j07.j(9, "chatMode");
                                    j6.putLong("chat_id", eb2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                    eb2Var4.presentFragment(new kw1(j6));
                                    break;
                            }
                        }
                    });
                    gtb gtbVar16 = new gtb(context2);
                    eb2Var.W = gtbVar16;
                    lxb.Q(gtbVar16, nwb.M0(false), hxbVar, lxb.M(i13));
                    final byte b17 = 22;
                    eb2Var.W.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b17;
                            byte b62 = 4;
                            ws5 ws5Var = null;
                            eb2 eb2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ai2 ai2Var = new ai2(bundle);
                                    ai2Var.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = eb2Var4.R0;
                                    long j32 = eb2Var4.C0;
                                    if (!eb2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ai2 ai2Var2 = new ai2(bundle2);
                                    ai2Var2.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var2);
                                    break;
                                case 3:
                                    eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                    break;
                                case 4:
                                    eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                    break;
                                case 5:
                                    eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                    break;
                                case 6:
                                    eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var4.C0);
                                    eb2Var4.presentFragment(new gg1(bundle3));
                                    break;
                                case 8:
                                    eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                    break;
                                case 9:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                    break;
                                case 12:
                                    eb2Var4.n0();
                                    break;
                                case 13:
                                    eb2Var4.i0();
                                    break;
                                case 14:
                                    eb2 eb2Var5 = this.b;
                                    dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(eb2Var4)) {
                                        qi6 qi6Var = new qi6(4);
                                        qi6Var.m0 = -eb2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                        eb2Var4.presentFragment(qi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = eb2Var4.w0;
                                    gtb gtbVar72 = eb2Var4.I;
                                    boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                    tb2 tb2Var = new tb2(null);
                                    tb2Var.N = new ArrayList();
                                    tb2Var.O = new ArrayList();
                                    tb2Var.Q = new ArrayList();
                                    tb2Var.d0 = true;
                                    tb2Var.g0 = new ArrayList();
                                    tb2Var.p0 = new HashMap();
                                    tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                    tb2Var.t0 = false;
                                    tb2Var.a0 = j42;
                                    tb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                    tb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var4.presentFragment(tb2Var);
                                    break;
                                case 17:
                                    long j5 = eb2Var4.w0;
                                    mc2 mc2Var = new mc2(null);
                                    mc2Var.w = new ArrayList();
                                    mc2Var.P = false;
                                    mc2Var.Q = false;
                                    mc2Var.F = j5;
                                    TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    mc2Var.f = M022;
                                    mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                    mc2Var.h = eb2Var4.y0;
                                    eb2Var4.presentFragment(mc2Var);
                                    break;
                                case 18:
                                    jr8 jr8Var = new jr8(eb2Var4.w0);
                                    jr8Var.s = new xa2(eb2Var4, b62);
                                    eb2Var4.presentFragment(jr8Var);
                                    break;
                                case 19:
                                    eb2Var4.f0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                    qh5Var.c = eb2Var4.M0;
                                    qh5Var.m0 = eb2Var4;
                                    eb2Var4.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                    ai2 ai2Var3 = new ai2(bundle4);
                                    ai2Var3.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var3);
                                    break;
                                case 22:
                                    aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                    aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                    eb2Var4.presentFragment(aq6Var);
                                    break;
                                case 23:
                                    if (!we2.V(eb2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var4.w0);
                                        df2 df2Var = new df2(bundle5);
                                        TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                        df2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (df2Var.a == null) {
                                                df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                            }
                                            df2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                df2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                df2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                df2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var4.presentFragment(df2Var);
                                        break;
                                    } else {
                                        eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = j07.j(9, "chatMode");
                                    j6.putLong("chat_id", eb2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                    eb2Var4.presentFragment(new kw1(j6));
                                    break;
                            }
                        }
                    });
                    gtb gtbVar17 = new gtb(context2);
                    eb2Var.P = gtbVar17;
                    lxb.Q(gtbVar17, nwb.M0(false), hxbVar, lxb.M(i13));
                    final byte b18 = 23;
                    eb2Var.P.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b18;
                            byte b62 = 4;
                            ws5 ws5Var = null;
                            eb2 eb2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ai2 ai2Var = new ai2(bundle);
                                    ai2Var.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = eb2Var4.R0;
                                    long j32 = eb2Var4.C0;
                                    if (!eb2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ai2 ai2Var2 = new ai2(bundle2);
                                    ai2Var2.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var2);
                                    break;
                                case 3:
                                    eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                    break;
                                case 4:
                                    eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                    break;
                                case 5:
                                    eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                    break;
                                case 6:
                                    eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var4.C0);
                                    eb2Var4.presentFragment(new gg1(bundle3));
                                    break;
                                case 8:
                                    eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                    break;
                                case 9:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                    break;
                                case 12:
                                    eb2Var4.n0();
                                    break;
                                case 13:
                                    eb2Var4.i0();
                                    break;
                                case 14:
                                    eb2 eb2Var5 = this.b;
                                    dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(eb2Var4)) {
                                        qi6 qi6Var = new qi6(4);
                                        qi6Var.m0 = -eb2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                        eb2Var4.presentFragment(qi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = eb2Var4.w0;
                                    gtb gtbVar72 = eb2Var4.I;
                                    boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                    tb2 tb2Var = new tb2(null);
                                    tb2Var.N = new ArrayList();
                                    tb2Var.O = new ArrayList();
                                    tb2Var.Q = new ArrayList();
                                    tb2Var.d0 = true;
                                    tb2Var.g0 = new ArrayList();
                                    tb2Var.p0 = new HashMap();
                                    tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                    tb2Var.t0 = false;
                                    tb2Var.a0 = j42;
                                    tb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                    tb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var4.presentFragment(tb2Var);
                                    break;
                                case 17:
                                    long j5 = eb2Var4.w0;
                                    mc2 mc2Var = new mc2(null);
                                    mc2Var.w = new ArrayList();
                                    mc2Var.P = false;
                                    mc2Var.Q = false;
                                    mc2Var.F = j5;
                                    TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    mc2Var.f = M022;
                                    mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                    mc2Var.h = eb2Var4.y0;
                                    eb2Var4.presentFragment(mc2Var);
                                    break;
                                case 18:
                                    jr8 jr8Var = new jr8(eb2Var4.w0);
                                    jr8Var.s = new xa2(eb2Var4, b62);
                                    eb2Var4.presentFragment(jr8Var);
                                    break;
                                case 19:
                                    eb2Var4.f0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                    qh5Var.c = eb2Var4.M0;
                                    qh5Var.m0 = eb2Var4;
                                    eb2Var4.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                    ai2 ai2Var3 = new ai2(bundle4);
                                    ai2Var3.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var3);
                                    break;
                                case 22:
                                    aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                    aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                    eb2Var4.presentFragment(aq6Var);
                                    break;
                                case 23:
                                    if (!we2.V(eb2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var4.w0);
                                        df2 df2Var = new df2(bundle5);
                                        TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                        df2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (df2Var.a == null) {
                                                df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                            }
                                            df2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                df2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                df2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                df2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var4.presentFragment(df2Var);
                                        break;
                                    } else {
                                        eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = j07.j(9, "chatMode");
                                    j6.putLong("chat_id", eb2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                    eb2Var4.presentFragment(new kw1(j6));
                                    break;
                            }
                        }
                    });
                    if (we2.y(28, eb2Var.x0)) {
                        gtb gtbVar18 = new gtb(context2);
                        eb2Var.f0 = gtbVar18;
                        lxb.Q(gtbVar18, nwb.M0(false), hxbVar, lxb.M(i13));
                        final byte b19 = 24;
                        eb2Var.f0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b19;
                                byte b62 = 4;
                                ws5 ws5Var = null;
                                eb2 eb2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ai2 ai2Var = new ai2(bundle);
                                        ai2Var.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = eb2Var4.R0;
                                        long j32 = eb2Var4.C0;
                                        if (!eb2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ai2 ai2Var2 = new ai2(bundle2);
                                        ai2Var2.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var2);
                                        break;
                                    case 3:
                                        eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                        break;
                                    case 4:
                                        eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                        break;
                                    case 5:
                                        eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                        break;
                                    case 6:
                                        eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var4.C0);
                                        eb2Var4.presentFragment(new gg1(bundle3));
                                        break;
                                    case 8:
                                        eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                        break;
                                    case 9:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                        break;
                                    case 12:
                                        eb2Var4.n0();
                                        break;
                                    case 13:
                                        eb2Var4.i0();
                                        break;
                                    case 14:
                                        eb2 eb2Var5 = this.b;
                                        dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(eb2Var4)) {
                                            qi6 qi6Var = new qi6(4);
                                            qi6Var.m0 = -eb2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                            eb2Var4.presentFragment(qi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = eb2Var4.w0;
                                        gtb gtbVar72 = eb2Var4.I;
                                        boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                        tb2 tb2Var = new tb2(null);
                                        tb2Var.N = new ArrayList();
                                        tb2Var.O = new ArrayList();
                                        tb2Var.Q = new ArrayList();
                                        tb2Var.d0 = true;
                                        tb2Var.g0 = new ArrayList();
                                        tb2Var.p0 = new HashMap();
                                        tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                        tb2Var.t0 = false;
                                        tb2Var.a0 = j42;
                                        tb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                        tb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var4.presentFragment(tb2Var);
                                        break;
                                    case 17:
                                        long j5 = eb2Var4.w0;
                                        mc2 mc2Var = new mc2(null);
                                        mc2Var.w = new ArrayList();
                                        mc2Var.P = false;
                                        mc2Var.Q = false;
                                        mc2Var.F = j5;
                                        TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        mc2Var.f = M022;
                                        mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                        mc2Var.h = eb2Var4.y0;
                                        eb2Var4.presentFragment(mc2Var);
                                        break;
                                    case 18:
                                        jr8 jr8Var = new jr8(eb2Var4.w0);
                                        jr8Var.s = new xa2(eb2Var4, b62);
                                        eb2Var4.presentFragment(jr8Var);
                                        break;
                                    case 19:
                                        eb2Var4.f0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                        qh5Var.c = eb2Var4.M0;
                                        qh5Var.m0 = eb2Var4;
                                        eb2Var4.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                        ai2 ai2Var3 = new ai2(bundle4);
                                        ai2Var3.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var3);
                                        break;
                                    case 22:
                                        aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                        aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                        eb2Var4.presentFragment(aq6Var);
                                        break;
                                    case 23:
                                        if (!we2.V(eb2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var4.w0);
                                            df2 df2Var = new df2(bundle5);
                                            TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                            df2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (df2Var.a == null) {
                                                    df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                                }
                                                df2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    df2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    df2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    df2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var4.presentFragment(df2Var);
                                            break;
                                        } else {
                                            eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = j07.j(9, "chatMode");
                                        j6.putLong("chat_id", eb2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                        eb2Var4.presentFragment(new kw1(j6));
                                        break;
                                }
                            }
                        });
                        eb2Var.d0();
                    }
                    gtb gtbVar19 = new gtb(context2);
                    eb2Var.X = gtbVar19;
                    final byte b20 = 0;
                    lxb.Q(gtbVar19, nwb.M0(false), hxbVar, lxb.M(i13));
                    eb2Var.X.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b20;
                            byte b62 = 4;
                            ws5 ws5Var = null;
                            eb2 eb2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ai2 ai2Var = new ai2(bundle);
                                    ai2Var.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = eb2Var4.R0;
                                    long j32 = eb2Var4.C0;
                                    if (!eb2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ai2 ai2Var2 = new ai2(bundle2);
                                    ai2Var2.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var2);
                                    break;
                                case 3:
                                    eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                    break;
                                case 4:
                                    eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                    break;
                                case 5:
                                    eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                    break;
                                case 6:
                                    eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var4.C0);
                                    eb2Var4.presentFragment(new gg1(bundle3));
                                    break;
                                case 8:
                                    eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                    break;
                                case 9:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                    break;
                                case 12:
                                    eb2Var4.n0();
                                    break;
                                case 13:
                                    eb2Var4.i0();
                                    break;
                                case 14:
                                    eb2 eb2Var5 = this.b;
                                    dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(eb2Var4)) {
                                        qi6 qi6Var = new qi6(4);
                                        qi6Var.m0 = -eb2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                        eb2Var4.presentFragment(qi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = eb2Var4.w0;
                                    gtb gtbVar72 = eb2Var4.I;
                                    boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                    tb2 tb2Var = new tb2(null);
                                    tb2Var.N = new ArrayList();
                                    tb2Var.O = new ArrayList();
                                    tb2Var.Q = new ArrayList();
                                    tb2Var.d0 = true;
                                    tb2Var.g0 = new ArrayList();
                                    tb2Var.p0 = new HashMap();
                                    tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                    tb2Var.t0 = false;
                                    tb2Var.a0 = j42;
                                    tb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                    tb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var4.presentFragment(tb2Var);
                                    break;
                                case 17:
                                    long j5 = eb2Var4.w0;
                                    mc2 mc2Var = new mc2(null);
                                    mc2Var.w = new ArrayList();
                                    mc2Var.P = false;
                                    mc2Var.Q = false;
                                    mc2Var.F = j5;
                                    TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    mc2Var.f = M022;
                                    mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                    mc2Var.h = eb2Var4.y0;
                                    eb2Var4.presentFragment(mc2Var);
                                    break;
                                case 18:
                                    jr8 jr8Var = new jr8(eb2Var4.w0);
                                    jr8Var.s = new xa2(eb2Var4, b62);
                                    eb2Var4.presentFragment(jr8Var);
                                    break;
                                case 19:
                                    eb2Var4.f0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                    qh5Var.c = eb2Var4.M0;
                                    qh5Var.m0 = eb2Var4;
                                    eb2Var4.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                    ai2 ai2Var3 = new ai2(bundle4);
                                    ai2Var3.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var3);
                                    break;
                                case 22:
                                    aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                    aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                    eb2Var4.presentFragment(aq6Var);
                                    break;
                                case 23:
                                    if (!we2.V(eb2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var4.w0);
                                        df2 df2Var = new df2(bundle5);
                                        TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                        df2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (df2Var.a == null) {
                                                df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                            }
                                            df2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                df2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                df2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                df2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var4.presentFragment(df2Var);
                                        break;
                                    } else {
                                        eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = j07.j(9, "chatMode");
                                    j6.putLong("chat_id", eb2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                    eb2Var4.presentFragment(new kw1(j6));
                                    break;
                            }
                        }
                    });
                    gtb gtbVar20 = new gtb(context2);
                    eb2Var.U = gtbVar20;
                    lxb.Q(gtbVar20, nwb.M0(false), hxbVar, lxb.M(i13));
                    final byte b21 = 2;
                    eb2Var.U.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b21;
                            byte b62 = 4;
                            ws5 ws5Var = null;
                            eb2 eb2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ai2 ai2Var = new ai2(bundle);
                                    ai2Var.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = eb2Var4.R0;
                                    long j32 = eb2Var4.C0;
                                    if (!eb2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ai2 ai2Var2 = new ai2(bundle2);
                                    ai2Var2.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var2);
                                    break;
                                case 3:
                                    eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                    break;
                                case 4:
                                    eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                    break;
                                case 5:
                                    eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                    break;
                                case 6:
                                    eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var4.C0);
                                    eb2Var4.presentFragment(new gg1(bundle3));
                                    break;
                                case 8:
                                    eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                    break;
                                case 9:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                    break;
                                case 12:
                                    eb2Var4.n0();
                                    break;
                                case 13:
                                    eb2Var4.i0();
                                    break;
                                case 14:
                                    eb2 eb2Var5 = this.b;
                                    dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(eb2Var4)) {
                                        qi6 qi6Var = new qi6(4);
                                        qi6Var.m0 = -eb2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                        eb2Var4.presentFragment(qi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = eb2Var4.w0;
                                    gtb gtbVar72 = eb2Var4.I;
                                    boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                    tb2 tb2Var = new tb2(null);
                                    tb2Var.N = new ArrayList();
                                    tb2Var.O = new ArrayList();
                                    tb2Var.Q = new ArrayList();
                                    tb2Var.d0 = true;
                                    tb2Var.g0 = new ArrayList();
                                    tb2Var.p0 = new HashMap();
                                    tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                    tb2Var.t0 = false;
                                    tb2Var.a0 = j42;
                                    tb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                    tb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var4.presentFragment(tb2Var);
                                    break;
                                case 17:
                                    long j5 = eb2Var4.w0;
                                    mc2 mc2Var = new mc2(null);
                                    mc2Var.w = new ArrayList();
                                    mc2Var.P = false;
                                    mc2Var.Q = false;
                                    mc2Var.F = j5;
                                    TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    mc2Var.f = M022;
                                    mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                    mc2Var.h = eb2Var4.y0;
                                    eb2Var4.presentFragment(mc2Var);
                                    break;
                                case 18:
                                    jr8 jr8Var = new jr8(eb2Var4.w0);
                                    jr8Var.s = new xa2(eb2Var4, b62);
                                    eb2Var4.presentFragment(jr8Var);
                                    break;
                                case 19:
                                    eb2Var4.f0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                    qh5Var.c = eb2Var4.M0;
                                    qh5Var.m0 = eb2Var4;
                                    eb2Var4.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                    ai2 ai2Var3 = new ai2(bundle4);
                                    ai2Var3.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var3);
                                    break;
                                case 22:
                                    aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                    aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                    eb2Var4.presentFragment(aq6Var);
                                    break;
                                case 23:
                                    if (!we2.V(eb2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var4.w0);
                                        df2 df2Var = new df2(bundle5);
                                        TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                        df2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (df2Var.a == null) {
                                                df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                            }
                                            df2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                df2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                df2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                df2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var4.presentFragment(df2Var);
                                        break;
                                    } else {
                                        eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = j07.j(9, "chatMode");
                                    j6.putLong("chat_id", eb2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                    eb2Var4.presentFragment(new kw1(j6));
                                    break;
                            }
                        }
                    });
                    if (!we2.V(eb2Var.x0)) {
                        gtb gtbVar21 = new gtb(context2);
                        eb2Var.V = gtbVar21;
                        lxb.Q(gtbVar21, nwb.M0(false), hxbVar, lxb.M(i13));
                        final byte b22 = 3;
                        eb2Var.V.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b22;
                                byte b62 = 4;
                                ws5 ws5Var = null;
                                eb2 eb2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ai2 ai2Var = new ai2(bundle);
                                        ai2Var.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = eb2Var4.R0;
                                        long j32 = eb2Var4.C0;
                                        if (!eb2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ai2 ai2Var2 = new ai2(bundle2);
                                        ai2Var2.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var2);
                                        break;
                                    case 3:
                                        eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                        break;
                                    case 4:
                                        eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                        break;
                                    case 5:
                                        eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                        break;
                                    case 6:
                                        eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var4.C0);
                                        eb2Var4.presentFragment(new gg1(bundle3));
                                        break;
                                    case 8:
                                        eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                        break;
                                    case 9:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                        break;
                                    case 12:
                                        eb2Var4.n0();
                                        break;
                                    case 13:
                                        eb2Var4.i0();
                                        break;
                                    case 14:
                                        eb2 eb2Var5 = this.b;
                                        dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(eb2Var4)) {
                                            qi6 qi6Var = new qi6(4);
                                            qi6Var.m0 = -eb2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                            eb2Var4.presentFragment(qi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = eb2Var4.w0;
                                        gtb gtbVar72 = eb2Var4.I;
                                        boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                        tb2 tb2Var = new tb2(null);
                                        tb2Var.N = new ArrayList();
                                        tb2Var.O = new ArrayList();
                                        tb2Var.Q = new ArrayList();
                                        tb2Var.d0 = true;
                                        tb2Var.g0 = new ArrayList();
                                        tb2Var.p0 = new HashMap();
                                        tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                        tb2Var.t0 = false;
                                        tb2Var.a0 = j42;
                                        tb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                        tb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var4.presentFragment(tb2Var);
                                        break;
                                    case 17:
                                        long j5 = eb2Var4.w0;
                                        mc2 mc2Var = new mc2(null);
                                        mc2Var.w = new ArrayList();
                                        mc2Var.P = false;
                                        mc2Var.Q = false;
                                        mc2Var.F = j5;
                                        TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        mc2Var.f = M022;
                                        mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                        mc2Var.h = eb2Var4.y0;
                                        eb2Var4.presentFragment(mc2Var);
                                        break;
                                    case 18:
                                        jr8 jr8Var = new jr8(eb2Var4.w0);
                                        jr8Var.s = new xa2(eb2Var4, b62);
                                        eb2Var4.presentFragment(jr8Var);
                                        break;
                                    case 19:
                                        eb2Var4.f0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                        qh5Var.c = eb2Var4.M0;
                                        qh5Var.m0 = eb2Var4;
                                        eb2Var4.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                        ai2 ai2Var3 = new ai2(bundle4);
                                        ai2Var3.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var3);
                                        break;
                                    case 22:
                                        aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                        aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                        eb2Var4.presentFragment(aq6Var);
                                        break;
                                    case 23:
                                        if (!we2.V(eb2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var4.w0);
                                            df2 df2Var = new df2(bundle5);
                                            TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                            df2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (df2Var.a == null) {
                                                    df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                                }
                                                df2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    df2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    df2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    df2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var4.presentFragment(df2Var);
                                            break;
                                        } else {
                                            eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = j07.j(9, "chatMode");
                                        j6.putLong("chat_id", eb2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                        eb2Var4.presentFragment(new kw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    gtb gtbVar22 = new gtb(context2);
                    eb2Var.a0 = gtbVar22;
                    gtbVar22.o(R.drawable.menu_feature_premium, b0(kh6.L0(2131752439)), false);
                    lxb.Q(eb2Var.a0, nwb.M0(false), hxbVar, lxb.M(i13));
                    final byte b23 = 4;
                    eb2Var.a0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b23;
                            byte b62 = 4;
                            ws5 ws5Var = null;
                            eb2 eb2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ai2 ai2Var = new ai2(bundle);
                                    ai2Var.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var);
                                    break;
                                case 1:
                                    bb2 bb2Var = eb2Var4.R0;
                                    long j32 = eb2Var4.C0;
                                    if (!eb2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, eb2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ai2 ai2Var2 = new ai2(bundle2);
                                    ai2Var2.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var2);
                                    break;
                                case 3:
                                    eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                    break;
                                case 4:
                                    eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                    break;
                                case 5:
                                    eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                    break;
                                case 6:
                                    eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var4.C0);
                                    eb2Var4.presentFragment(new gg1(bundle3));
                                    break;
                                case 8:
                                    eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                    break;
                                case 9:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                    break;
                                case 12:
                                    eb2Var4.n0();
                                    break;
                                case 13:
                                    eb2Var4.i0();
                                    break;
                                case 14:
                                    eb2 eb2Var5 = this.b;
                                    dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (bm.K1(eb2Var4)) {
                                        qi6 qi6Var = new qi6(4);
                                        qi6Var.m0 = -eb2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                        eb2Var4.presentFragment(qi6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = eb2Var4.w0;
                                    gtb gtbVar72 = eb2Var4.I;
                                    boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                    tb2 tb2Var = new tb2(null);
                                    tb2Var.N = new ArrayList();
                                    tb2Var.O = new ArrayList();
                                    tb2Var.Q = new ArrayList();
                                    tb2Var.d0 = true;
                                    tb2Var.g0 = new ArrayList();
                                    tb2Var.p0 = new HashMap();
                                    tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                    tb2Var.t0 = false;
                                    tb2Var.a0 = j42;
                                    tb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                    tb2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var4.presentFragment(tb2Var);
                                    break;
                                case 17:
                                    long j5 = eb2Var4.w0;
                                    mc2 mc2Var = new mc2(null);
                                    mc2Var.w = new ArrayList();
                                    mc2Var.P = false;
                                    mc2Var.Q = false;
                                    mc2Var.F = j5;
                                    TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    mc2Var.f = M022;
                                    mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                    mc2Var.h = eb2Var4.y0;
                                    eb2Var4.presentFragment(mc2Var);
                                    break;
                                case 18:
                                    jr8 jr8Var = new jr8(eb2Var4.w0);
                                    jr8Var.s = new xa2(eb2Var4, b62);
                                    eb2Var4.presentFragment(jr8Var);
                                    break;
                                case 19:
                                    eb2Var4.f0();
                                    break;
                                case 20:
                                    qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                    qh5Var.c = eb2Var4.M0;
                                    qh5Var.m0 = eb2Var4;
                                    eb2Var4.presentFragment(qh5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                    ai2 ai2Var3 = new ai2(bundle4);
                                    ai2Var3.B0(eb2Var4.y0);
                                    eb2Var4.presentFragment(ai2Var3);
                                    break;
                                case 22:
                                    aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                    aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                    eb2Var4.presentFragment(aq6Var);
                                    break;
                                case 23:
                                    if (!we2.V(eb2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var4.w0);
                                        df2 df2Var = new df2(bundle5);
                                        TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                        df2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (df2Var.a == null) {
                                                df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                            }
                                            df2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                df2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                df2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                df2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var4.presentFragment(df2Var);
                                        break;
                                    } else {
                                        eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = j07.j(9, "chatMode");
                                    j6.putLong("chat_id", eb2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                    eb2Var4.presentFragment(new kw1(j6));
                                    break;
                            }
                        }
                    });
                    eb2Var.a0.setVisibility(8);
                    if (!we2.T(eb2Var.x0) || eb2Var.x0.gigagroup) {
                        gtb gtbVar23 = new gtb(context2);
                        eb2Var.Z = gtbVar23;
                        gtbVar23.o(R.drawable.msg_log, kh6.L0(2131751037), false);
                        lxb.Q(eb2Var.Z, nwb.M0(false), hxbVar, lxb.M(i13));
                        final byte b24 = 5;
                        eb2Var.Z.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b24;
                                byte b62 = 4;
                                ws5 ws5Var = null;
                                eb2 eb2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ai2 ai2Var = new ai2(bundle);
                                        ai2Var.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = eb2Var4.R0;
                                        long j32 = eb2Var4.C0;
                                        if (!eb2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ai2 ai2Var2 = new ai2(bundle2);
                                        ai2Var2.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var2);
                                        break;
                                    case 3:
                                        eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                        break;
                                    case 4:
                                        eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                        break;
                                    case 5:
                                        eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                        break;
                                    case 6:
                                        eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var4.C0);
                                        eb2Var4.presentFragment(new gg1(bundle3));
                                        break;
                                    case 8:
                                        eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                        break;
                                    case 9:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                        break;
                                    case 12:
                                        eb2Var4.n0();
                                        break;
                                    case 13:
                                        eb2Var4.i0();
                                        break;
                                    case 14:
                                        eb2 eb2Var5 = this.b;
                                        dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(eb2Var4)) {
                                            qi6 qi6Var = new qi6(4);
                                            qi6Var.m0 = -eb2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                            eb2Var4.presentFragment(qi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = eb2Var4.w0;
                                        gtb gtbVar72 = eb2Var4.I;
                                        boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                        tb2 tb2Var = new tb2(null);
                                        tb2Var.N = new ArrayList();
                                        tb2Var.O = new ArrayList();
                                        tb2Var.Q = new ArrayList();
                                        tb2Var.d0 = true;
                                        tb2Var.g0 = new ArrayList();
                                        tb2Var.p0 = new HashMap();
                                        tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                        tb2Var.t0 = false;
                                        tb2Var.a0 = j42;
                                        tb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                        tb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var4.presentFragment(tb2Var);
                                        break;
                                    case 17:
                                        long j5 = eb2Var4.w0;
                                        mc2 mc2Var = new mc2(null);
                                        mc2Var.w = new ArrayList();
                                        mc2Var.P = false;
                                        mc2Var.Q = false;
                                        mc2Var.F = j5;
                                        TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        mc2Var.f = M022;
                                        mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                        mc2Var.h = eb2Var4.y0;
                                        eb2Var4.presentFragment(mc2Var);
                                        break;
                                    case 18:
                                        jr8 jr8Var = new jr8(eb2Var4.w0);
                                        jr8Var.s = new xa2(eb2Var4, b62);
                                        eb2Var4.presentFragment(jr8Var);
                                        break;
                                    case 19:
                                        eb2Var4.f0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                        qh5Var.c = eb2Var4.M0;
                                        qh5Var.m0 = eb2Var4;
                                        eb2Var4.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                        ai2 ai2Var3 = new ai2(bundle4);
                                        ai2Var3.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var3);
                                        break;
                                    case 22:
                                        aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                        aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                        eb2Var4.presentFragment(aq6Var);
                                        break;
                                    case 23:
                                        if (!we2.V(eb2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var4.w0);
                                            df2 df2Var = new df2(bundle5);
                                            TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                            df2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (df2Var.a == null) {
                                                    df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                                }
                                                df2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    df2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    df2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    df2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var4.presentFragment(df2Var);
                                            break;
                                        } else {
                                            eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = j07.j(9, "chatMode");
                                        j6.putLong("chat_id", eb2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                        eb2Var4.presentFragment(new kw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (we2.R(eb2Var.x0)) {
                        gtb gtbVar24 = new gtb(context2);
                        eb2Var.b0 = gtbVar24;
                        gtbVar24.o(R.drawable.msg_stats, kh6.L0(2131744481), true);
                        lxb.Q(eb2Var.b0, nwb.M0(false), hxbVar, lxb.M(i13));
                        final byte b25 = 6;
                        eb2Var.b0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b25;
                                byte b62 = 4;
                                ws5 ws5Var = null;
                                eb2 eb2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ai2 ai2Var = new ai2(bundle);
                                        ai2Var.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var);
                                        break;
                                    case 1:
                                        bb2 bb2Var = eb2Var4.R0;
                                        long j32 = eb2Var4.C0;
                                        if (!eb2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, eb2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ai2 ai2Var2 = new ai2(bundle2);
                                        ai2Var2.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var2);
                                        break;
                                    case 3:
                                        eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                                        break;
                                    case 4:
                                        eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                                        break;
                                    case 5:
                                        eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                                        break;
                                    case 6:
                                        eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var4.C0);
                                        eb2Var4.presentFragment(new gg1(bundle3));
                                        break;
                                    case 8:
                                        eb2Var4.presentFragment(new fc(eb2Var4.C0));
                                        break;
                                    case 9:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                                        break;
                                    case 12:
                                        eb2Var4.n0();
                                        break;
                                    case 13:
                                        eb2Var4.i0();
                                        break;
                                    case 14:
                                        eb2 eb2Var5 = this.b;
                                        dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (bm.K1(eb2Var4)) {
                                            qi6 qi6Var = new qi6(4);
                                            qi6Var.m0 = -eb2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                            eb2Var4.presentFragment(qi6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = eb2Var4.w0;
                                        gtb gtbVar72 = eb2Var4.I;
                                        boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                                        tb2 tb2Var = new tb2(null);
                                        tb2Var.N = new ArrayList();
                                        tb2Var.O = new ArrayList();
                                        tb2Var.Q = new ArrayList();
                                        tb2Var.d0 = true;
                                        tb2Var.g0 = new ArrayList();
                                        tb2Var.p0 = new HashMap();
                                        tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                                        tb2Var.t0 = false;
                                        tb2Var.a0 = j42;
                                        tb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                                        tb2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var4.presentFragment(tb2Var);
                                        break;
                                    case 17:
                                        long j5 = eb2Var4.w0;
                                        mc2 mc2Var = new mc2(null);
                                        mc2Var.w = new ArrayList();
                                        mc2Var.P = false;
                                        mc2Var.Q = false;
                                        mc2Var.F = j5;
                                        TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        mc2Var.f = M022;
                                        mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                                        mc2Var.h = eb2Var4.y0;
                                        eb2Var4.presentFragment(mc2Var);
                                        break;
                                    case 18:
                                        jr8 jr8Var = new jr8(eb2Var4.w0);
                                        jr8Var.s = new xa2(eb2Var4, b62);
                                        eb2Var4.presentFragment(jr8Var);
                                        break;
                                    case 19:
                                        eb2Var4.f0();
                                        break;
                                    case 20:
                                        qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                                        qh5Var.c = eb2Var4.M0;
                                        qh5Var.m0 = eb2Var4;
                                        eb2Var4.presentFragment(qh5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                                        ai2 ai2Var3 = new ai2(bundle4);
                                        ai2Var3.B0(eb2Var4.y0);
                                        eb2Var4.presentFragment(ai2Var3);
                                        break;
                                    case 22:
                                        aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                                        aq6Var.m0(chatFull7, chatFull7.exported_invite);
                                        eb2Var4.presentFragment(aq6Var);
                                        break;
                                    case 23:
                                        if (!we2.V(eb2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var4.w0);
                                            df2 df2Var = new df2(bundle5);
                                            TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                            df2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (df2Var.a == null) {
                                                    df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                                }
                                                df2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    df2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    df2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    df2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var4.presentFragment(df2Var);
                                            break;
                                        } else {
                                            eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = j07.j(9, "chatMode");
                                        j6.putLong("chat_id", eb2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                                        eb2Var4.presentFragment(new kw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    eb2Var.S.addView(eb2Var.P, k1f.o(-1, -2));
                    gtbVar = eb2Var.f0;
                    if (gtbVar != null) {
                        eb2Var.S.addView(gtbVar, k1f.o(-1, -2));
                    }
                    if (!eb2Var.J0 && !eb2Var.x0.gigagroup) {
                        eb2Var.S.addView(eb2Var.Y, k1f.o(-1, -2));
                    }
                    if (!eb2Var.J0) {
                        eb2Var.S.addView(eb2Var.W, k1f.o(-1, -2));
                    }
                    eb2Var.S.addView(eb2Var.X, k1f.o(-1, -2));
                    eb2Var.S.addView(eb2Var.U, k1f.o(-1, -2));
                    gtbVar2 = eb2Var.V;
                    if (gtbVar2 != null && (chatFull = eb2Var.y0) != null && chatFull.requests_pending > 0) {
                        eb2Var.S.addView(gtbVar2, k1f.o(-1, -2));
                    }
                    if (eb2Var.J0) {
                        eb2Var.S.addView(eb2Var.W, k1f.o(-1, -2));
                    }
                    if (!eb2Var.J0 || eb2Var.x0.gigagroup) {
                        i7 = -2;
                        i8 = -1;
                        eb2Var.S.addView(eb2Var.Y, k1f.o(-1, -2));
                    } else {
                        i7 = -2;
                        i8 = -1;
                    }
                    gtbVar3 = eb2Var.b0;
                    if (gtbVar3 != null) {
                        eb2Var.S.addView(gtbVar3, k1f.o(i8, i7));
                    }
                    gtbVar4 = eb2Var.Z;
                    if (gtbVar4 != null) {
                        eb2Var.S.addView(gtbVar4, k1f.o(i8, i7));
                    }
                    gtbVar5 = eb2Var.a0;
                    if (gtbVar5 != null) {
                        eb2Var.S.addView(gtbVar5, k1f.o(i8, i7));
                    }
                    if (eb2Var.a0 != null && eb2Var.getMessagesController().n4.N2.f() && we2.V(eb2Var.x0)) {
                        eb2Var.a0.setVisibility(0);
                    }
                    gtbVar6 = eb2Var.Z;
                    if (gtbVar6 != null) {
                        gtb gtbVar25 = eb2Var.a0;
                        gtbVar6.setNeedDivider(gtbVar25 != null && gtbVar25.getVisibility() == 0);
                    }
                }
            }
            i6 = 0;
            gtbVar15.setVisibility(i6);
            final byte b162 = 21;
            eb2Var.Y.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b162;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            gtb gtbVar162 = new gtb(context2);
            eb2Var.W = gtbVar162;
            lxb.Q(gtbVar162, nwb.M0(false), hxbVar, lxb.M(i13));
            final byte b172 = 22;
            eb2Var.W.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b172;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            gtb gtbVar172 = new gtb(context2);
            eb2Var.P = gtbVar172;
            lxb.Q(gtbVar172, nwb.M0(false), hxbVar, lxb.M(i13));
            final byte b182 = 23;
            eb2Var.P.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b182;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            if (we2.y(28, eb2Var.x0)) {
            }
            gtb gtbVar192 = new gtb(context2);
            eb2Var.X = gtbVar192;
            final byte b202 = 0;
            lxb.Q(gtbVar192, nwb.M0(false), hxbVar, lxb.M(i13));
            eb2Var.X.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b202;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            gtb gtbVar202 = new gtb(context2);
            eb2Var.U = gtbVar202;
            lxb.Q(gtbVar202, nwb.M0(false), hxbVar, lxb.M(i13));
            final byte b212 = 2;
            eb2Var.U.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b212;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            if (!we2.V(eb2Var.x0)) {
            }
            gtb gtbVar222 = new gtb(context2);
            eb2Var.a0 = gtbVar222;
            gtbVar222.o(R.drawable.menu_feature_premium, b0(kh6.L0(2131752439)), false);
            lxb.Q(eb2Var.a0, nwb.M0(false), hxbVar, lxb.M(i13));
            final byte b232 = 4;
            eb2Var.a0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b232;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            eb2Var.a0.setVisibility(8);
            if (!we2.T(eb2Var.x0)) {
            }
            gtb gtbVar232 = new gtb(context2);
            eb2Var.Z = gtbVar232;
            gtbVar232.o(R.drawable.msg_log, kh6.L0(2131751037), false);
            lxb.Q(eb2Var.Z, nwb.M0(false), hxbVar, lxb.M(i13));
            final byte b242 = 5;
            eb2Var.Z.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b242;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M022 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M022;
                            mc2Var.s = we2.T(M022) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            if (we2.R(eb2Var.x0)) {
            }
            eb2Var.S.addView(eb2Var.P, k1f.o(-1, -2));
            gtbVar = eb2Var.f0;
            if (gtbVar != null) {
            }
            if (!eb2Var.J0) {
                eb2Var.S.addView(eb2Var.Y, k1f.o(-1, -2));
            }
            if (!eb2Var.J0) {
            }
            eb2Var.S.addView(eb2Var.X, k1f.o(-1, -2));
            eb2Var.S.addView(eb2Var.U, k1f.o(-1, -2));
            gtbVar2 = eb2Var.V;
            if (gtbVar2 != null) {
                eb2Var.S.addView(gtbVar2, k1f.o(-1, -2));
            }
            if (eb2Var.J0) {
            }
            if (eb2Var.J0) {
            }
            i7 = -2;
            i8 = -1;
            eb2Var.S.addView(eb2Var.Y, k1f.o(-1, -2));
            gtbVar3 = eb2Var.b0;
            if (gtbVar3 != null) {
            }
            gtbVar4 = eb2Var.Z;
            if (gtbVar4 != null) {
            }
            gtbVar5 = eb2Var.a0;
            if (gtbVar5 != null) {
            }
            if (eb2Var.a0 != null) {
                eb2Var.a0.setVisibility(0);
            }
            gtbVar6 = eb2Var.Z;
            if (gtbVar6 != null) {
            }
        }
        if (eb2Var.D0 != null) {
            gtb gtbVar26 = new gtb(context2);
            eb2Var.l0 = gtbVar26;
            pg0 M02 = nwb.M0(false);
            int i14 = nwb.i6;
            lxb.Q(gtbVar26, M02, hxbVar, lxb.M(i14));
            eb2Var.l0.setPrioritizeTitleOverValue(true);
            eb2Var.S.addView(eb2Var.l0, k1f.o(-1, -2));
            final byte b26 = 7;
            eb2Var.l0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b26;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            eb2Var.w0();
            gtb gtbVar27 = new gtb(context2);
            eb2Var.o0 = gtbVar27;
            lxb.Q(gtbVar27, nwb.M0(false), hxbVar, lxb.M(i14));
            eb2Var.o0.s(b0(kh6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            eb2Var.S.addView(eb2Var.o0, k1f.o(-1, -2));
            eb2Var.o0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b15;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            eb2Var.o0.h(45, eb2Var.E0 == null, false);
            TLRPC.UserFull userFull = eb2Var.E0;
            if (userFull != null) {
                gtb gtbVar28 = eb2Var.o0;
                if (userFull.starref_program == null) {
                    format = kh6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                gtbVar28.w(format, z2);
            }
            if (!eb2Var.getMessagesController().n4.M2.f()) {
                eb2Var.o0.setVisibility(8);
            }
            gtb gtbVar29 = new gtb(context2);
            eb2Var.p0 = gtbVar29;
            lxb.Q(gtbVar29, nwb.M0(false), hxbVar, lxb.M(i14));
            eb2Var.p0.o(R.drawable.msg_log, kh6.L0(2131753078), true);
            eb2Var.S.addView(eb2Var.p0, k1f.o(-1, -2));
            final byte b27 = 9;
            eb2Var.p0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b27;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            gtb gtbVar30 = new gtb(context2);
            eb2Var.q0 = gtbVar30;
            lxb.Q(gtbVar30, nwb.M0(false), hxbVar, lxb.M(i14));
            eb2Var.q0.o(R.drawable.msg_media, kh6.L0(2131753079), true);
            eb2Var.S.addView(eb2Var.q0, k1f.o(-1, -2));
            final byte b28 = 10;
            eb2Var.q0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b28;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            gtb gtbVar31 = new gtb(context2);
            eb2Var.r0 = gtbVar31;
            lxb.Q(gtbVar31, nwb.M0(false), hxbVar, lxb.M(i14));
            eb2Var.r0.o(R.drawable.msg_bot, kh6.L0(2131753087), true);
            eb2Var.S.addView(eb2Var.r0, k1f.o(-1, -2));
            final byte b29 = 11;
            eb2Var.r0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b29;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = eb2Var.x0;
        if (chat4 != null) {
            if (!we2.N(chat4)) {
                eb2Var.S.setVisibility(8);
                eb2Var.H.setVisibility(8);
            }
            u1Var.addView(new ska(context2), k1f.o(-1, -2));
        } else if (eb2Var.D0 != null) {
            eb2Var.s0 = new wtb(12, eb2Var.resourceProvider, context2);
            String L0 = kh6.L0(2131753029);
            SpannableString valueOf = SpannableString.valueOf(L0);
            int indexOf = L0.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new db2((byte) 0), indexOf, indexOf + 10, 33);
            }
            eb2Var.s0.setText(valueOf);
            u1Var.addView(eb2Var.s0, k1f.o(-1, -2));
            gtb gtbVar32 = new gtb(context2);
            eb2Var.u0 = gtbVar32;
            pg0 M03 = nwb.M0(true);
            hxb M = lxb.M(i);
            int i15 = nwb.i6;
            lxb.Q(gtbVar32, M03, M, lxb.M(i15));
            eb2Var.u0.o(R.drawable.menu_factcheck, kh6.L0(2131752903), false);
            gtb gtbVar33 = eb2Var.u0;
            int i16 = nwb.q6;
            gtbVar33.g(i16, i16);
            u1Var.addView(eb2Var.u0, k1f.o(-1, -2));
            final byte b30 = 13;
            eb2Var.u0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b30;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j5 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j5;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j5));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            wtb wtbVar2 = new wtb(12, eb2Var.resourceProvider, context2);
            eb2Var.t0 = wtbVar2;
            wtbVar2.setFixedSize(12);
            u1Var.addView(eb2Var.t0, k1f.o(-1, -2));
            gtb gtbVar34 = eb2Var.u0;
            TLRPC.UserFull userFull2 = eb2Var.E0;
            gtbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            wtb wtbVar3 = eb2Var.t0;
            TLRPC.UserFull userFull3 = eb2Var.E0;
            wtbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = eb2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                eb2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(eb2Var.T, k1f.o(-1, -2));
                zk5 zk5Var = new zk5(context2);
                zk5Var.setText(kh6.L0(2131753098));
                eb2Var.T.addView(zk5Var, k1f.o(-1, -2));
                gtb gtbVar35 = new gtb(context2);
                eb2Var.m0 = gtbVar35;
                lxb.Q(gtbVar35, nwb.M0(false), hxbVar, lxb.M(i15));
                eb2Var.m0.setPrioritizeTitleOverValue(true);
                eb2Var.T.addView(eb2Var.m0, k1f.o(-1, -2));
                final tu0 g = tu0.g(eb2Var.currentAccount);
                final byte b31 = 0;
                eb2Var.m0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: sa2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b31;
                        tu0 tu0Var = g;
                        eb2 eb2Var4 = this.b;
                        switch (b32) {
                            case 0:
                                long j5 = eb2Var4.C0;
                                if (tu0Var.h(j5, false) != null) {
                                    eb2Var4.presentFragment(new ju0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = eb2Var4.C0;
                                if (tu0Var.h(j6, false) != null) {
                                    eb2Var4.presentFragment(new ju0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i5 = i15;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            eb2Var.m0.s(kh6.L0(2131753096), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i5 = i15;
                    eb2Var.m0.s(kh6.L0(2131753096), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new tg6(bm.M(30.0f), eb2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    eb2Var.m0.s(kh6.L0(2131753096), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i5 = i15;
                }
                eb2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                gtb gtbVar36 = new gtb(context2);
                eb2Var.n0 = gtbVar36;
                lxb.Q(gtbVar36, nwb.M0(false), null, lxb.M(i5));
                final byte b32 = 1;
                eb2Var.n0.setPrioritizeTitleOverValue(true);
                eb2Var.T.addView(eb2Var.n0, k1f.o(-1, -2));
                eb2Var.n0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: sa2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        tu0 tu0Var = g;
                        eb2 eb2Var4 = this.b;
                        switch (b322) {
                            case 0:
                                long j5 = eb2Var4.C0;
                                if (tu0Var.h(j5, false) != null) {
                                    eb2Var4.presentFragment(new ju0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = eb2Var4.C0;
                                if (tu0Var.h(j6, false) != null) {
                                    eb2Var4.presentFragment(new ju0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    gtb gtbVar37 = eb2Var.n0;
                    String L02 = kh6.L0(2131753097);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = y7b.b1(false, TextUtils.concat("XTR", y7b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    gtbVar37.s(L02, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new tg6(bm.M(30.0f), eb2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    eb2Var.n0.s(kh6.L0(2131753097), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                eb2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                wtb wtbVar4 = new wtb(12, eb2Var.getResourceProvider(), context2);
                wtbVar4.setFixedSize(12);
                wtbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(wtbVar4, k1f.o(-1, 12));
                eb2Var.T.setVisibility((eb2Var.n0.getVisibility() == 0 || eb2Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = eb2Var.x0;
        final byte b33 = 14;
        if ((chat5 == null || !chat5.creator) && !((user = eb2Var.D0) != null && user.bot && user.bot_can_edit)) {
            eb2Var2 = eb2Var;
        } else {
            if (chat5 != null) {
                j = chat5.linked_community_id;
                j2 = -chat5.id;
            } else {
                TLRPC.User user3 = eb2Var.D0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j;
            final boolean z8 = eb2Var.D0 != null;
            if (j5 != 0) {
                zp2 zp2Var = new zp2(context2, eb2Var.resourceProvider);
                eb2Var.h0 = zp2Var;
                zp2Var.a(eb2Var.currentAccount, eb2Var.getMessagesController().M0(Long.valueOf(j5)));
                zp2 zp2Var2 = eb2Var.h0;
                final byte b34 = 0;
                pg0 M04 = nwb.M0(false);
                int i18 = nwb.i6;
                lxb.Q(zp2Var2, M04, null, lxb.M(i18));
                eb2Var.h0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ta2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b34) {
                            case 0:
                                eb2 eb2Var4 = this.b;
                                xi7 messagesController = eb2Var4.getMessagesController();
                                long j6 = j5;
                                if (!we2.N(messagesController.M0(Long.valueOf(j6)))) {
                                    eb2Var4.showDialog(new xq2(eb2Var4, j6, null, null));
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new xp2(j07.k(j6, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new qp2(j07.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(eb2Var.h0, k1f.o(-1, -2));
                gtb gtbVar38 = new gtb(context2);
                eb2Var.j0 = gtbVar38;
                gtbVar38.o(R.drawable.outline_community_remove_24, kh6.L0(z8 ? 2131751842 : eb2Var.J0 ? 2131751841 : 2131751840), false);
                gtb gtbVar39 = eb2Var.j0;
                int i19 = nwb.p7;
                gtbVar39.g(i19, i19);
                lxb.Q(eb2Var.j0, nwb.M0(false), null, lxb.M(i18));
                eb2Var2 = eb2Var;
                eb2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: ua2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M05 = kh6.M0(2131751873, null);
                        eb2 eb2Var4 = eb2.this;
                        dk.s0(eb2Var4, M05, kh6.M0(z8 ? 2131751875 : eb2Var4.J0 ? 2131751874 : 2131751872, null), kh6.M0(2131745987, null), true, new e40(eb2Var4, j2, j5, (byte) 2));
                    }
                });
                u1Var.addView(eb2Var2.j0, k1f.o(-1, -2));
                wtb wtbVar5 = new wtb(12, eb2Var2.getResourceProvider(), context2);
                eb2Var2.k0 = wtbVar5;
                wtbVar5.setFixedSize(14);
                eb2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(eb2Var2.k0, k1f.o(-1, 14));
            } else {
                eb2Var2 = eb2Var;
                gtb gtbVar40 = new gtb(context2);
                eb2Var2.g0 = gtbVar40;
                gtbVar40.g(nwb.v6, nwb.u6);
                lxb.V(eb2Var2.g0.getTextView(), nwb.Xl);
                lxb.Q(eb2Var2.g0, nwb.M0(false), null, lxb.M(nwb.i6));
                eb2Var2.g0.o(R.drawable.msg_groups, kh6.L0(z8 ? 2131751939 : eb2Var2.J0 ? 2131751937 : 2131751934), false);
                final byte b35 = 1;
                eb2Var2.g0.setOnClickListener(new View.OnClickListener(eb2Var2) { // from class: ta2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b35) {
                            case 0:
                                eb2 eb2Var4 = this.b;
                                xi7 messagesController = eb2Var4.getMessagesController();
                                long j6 = j2;
                                if (!we2.N(messagesController.M0(Long.valueOf(j6)))) {
                                    eb2Var4.showDialog(new xq2(eb2Var4, j6, null, null));
                                    break;
                                } else {
                                    eb2Var4.presentFragment(new xp2(j07.k(j6, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new qp2(j07.k(j2, "dialog_id")));
                                break;
                        }
                    }
                });
                wtb wtbVar6 = new wtb(12, eb2Var2.resourceProvider, context2);
                eb2Var2.i0 = wtbVar6;
                wtbVar6.setText(kh6.L0(z8 ? 2131751938 : eb2Var2.J0 ? 2131751936 : 2131751933));
                u1Var.addView(eb2Var2.g0, k1f.o(-1, -2));
                u1Var.addView(eb2Var2.i0, k1f.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = eb2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout2 = new FrameLayout(context2);
            eb2Var2.d0 = frameLayout2;
            u1Var.addView(frameLayout2, k1f.o(-1, -2));
            evb evbVar = new evb(context2);
            eb2Var2.e0 = evbVar;
            lxb.X(evbVar.getTextView(), nwb.p7, null);
            lxb.Q(eb2Var2.e0, nwb.M0(false), null, lxb.M(nwb.i6));
            if (eb2Var2.D0 != null) {
                eb2Var2.e0.b(kh6.L0(2131751524), false);
            } else {
                boolean z9 = eb2Var2.J0;
                evb evbVar2 = eb2Var2.e0;
                if (z9) {
                    evbVar2.b(kh6.L0(2131752389), false);
                } else {
                    evbVar2.b(kh6.L0(2131751530), false);
                }
            }
            eb2Var2.d0.addView(eb2Var2.e0, k1f.c(-2.0f, -1));
            eb2Var2.e0.setOnClickListener(new View.OnClickListener(eb2Var2) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b33;
                    byte b62 = 4;
                    ws5 ws5Var = null;
                    eb2 eb2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ai2 ai2Var = new ai2(bundle);
                            ai2Var.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var);
                            break;
                        case 1:
                            bb2 bb2Var = eb2Var4.R0;
                            long j32 = eb2Var4.C0;
                            if (!eb2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : eb2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = eb2Var4.getMessagesController().M0(Long.valueOf(eb2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = eb2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                ws5Var = ws5.j(eb2Var4.y0.chat_photo.video_sizes.get(0), eb2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, ws5Var, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, eb2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, bb2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ai2 ai2Var2 = new ai2(bundle2);
                            ai2Var2.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var2);
                            break;
                        case 3:
                            eb2Var4.presentFragment(new zv0(eb2Var4.w0));
                            break;
                        case 4:
                            eb2Var4.presentFragment(new yh1(-eb2Var4.w0));
                            break;
                        case 5:
                            eb2Var4.presentFragment(new hh1(eb2Var4.x0));
                            break;
                        case 6:
                            eb2Var4.presentFragment(hab.e0(eb2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var4.C0);
                            eb2Var4.presentFragment(new gg1(bundle3));
                            break;
                        case 8:
                            eb2Var4.presentFragment(new fc(eb2Var4.C0));
                            break;
                        case 9:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-intro");
                            break;
                        case 10:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0) + "-commands");
                            break;
                        case 11:
                            v11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var4.D0));
                            break;
                        case 12:
                            eb2Var4.n0();
                            break;
                        case 13:
                            eb2Var4.i0();
                            break;
                        case 14:
                            eb2 eb2Var5 = this.b;
                            dk.r(eb2Var5, false, eb2Var5.x0, null, false, true, true, false, new xa2(eb2Var5, (byte) 7));
                            break;
                        case 15:
                            if (bm.K1(eb2Var4)) {
                                qi6 qi6Var = new qi6(4);
                                qi6Var.m0 = -eb2Var4.w0;
                                TLRPC.ChatFull chatFull5 = eb2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        qi6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                qi6Var.M0 = new xa2(eb2Var4, (byte) 6);
                                eb2Var4.presentFragment(qi6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = eb2Var4.w0;
                            gtb gtbVar72 = eb2Var4.I;
                            boolean z62 = gtbVar72 != null && gtbVar72.getVisibility() == 0;
                            tb2 tb2Var = new tb2(null);
                            tb2Var.N = new ArrayList();
                            tb2Var.O = new ArrayList();
                            tb2Var.Q = new ArrayList();
                            tb2Var.d0 = true;
                            tb2Var.g0 = new ArrayList();
                            tb2Var.p0 = new HashMap();
                            tb2Var.r0 = new gb2(tb2Var, (byte) 5);
                            tb2Var.t0 = false;
                            tb2Var.a0 = j42;
                            tb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = eb2Var4.y0;
                            tb2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var4.presentFragment(tb2Var);
                            break;
                        case 17:
                            long j52 = eb2Var4.w0;
                            mc2 mc2Var = new mc2(null);
                            mc2Var.w = new ArrayList();
                            mc2Var.P = false;
                            mc2Var.Q = false;
                            mc2Var.F = j52;
                            TLRPC.Chat M0222 = mc2Var.getMessagesController().M0(Long.valueOf(j52));
                            mc2Var.f = M0222;
                            mc2Var.s = we2.T(M0222) && !mc2Var.f.megagroup;
                            mc2Var.h = eb2Var4.y0;
                            eb2Var4.presentFragment(mc2Var);
                            break;
                        case 18:
                            jr8 jr8Var = new jr8(eb2Var4.w0);
                            jr8Var.s = new xa2(eb2Var4, b62);
                            eb2Var4.presentFragment(jr8Var);
                            break;
                        case 19:
                            eb2Var4.f0();
                            break;
                        case 20:
                            qh5 qh5Var = new qh5(-eb2Var4.x0.id);
                            qh5Var.c = eb2Var4.M0;
                            qh5Var.m0 = eb2Var4;
                            eb2Var4.presentFragment(qh5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var4.J0 || eb2Var4.x0.gigagroup) || we2.Y(eb2Var4.x0)) ? 3 : 0);
                            ai2 ai2Var3 = new ai2(bundle4);
                            ai2Var3.B0(eb2Var4.y0);
                            eb2Var4.presentFragment(ai2Var3);
                            break;
                        case 22:
                            aq6 aq6Var = new aq6(eb2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = eb2Var4.y0;
                            aq6Var.m0(chatFull7, chatFull7.exported_invite);
                            eb2Var4.presentFragment(aq6Var);
                            break;
                        case 23:
                            if (!we2.V(eb2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var4.w0);
                                df2 df2Var = new df2(bundle5);
                                TLRPC.ChatFull chatFull8 = eb2Var4.y0;
                                df2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (df2Var.a == null) {
                                        df2Var.a = df2Var.getMessagesController().M0(Long.valueOf(df2Var.c));
                                    }
                                    df2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        df2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        df2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                df2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        df2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var4.presentFragment(df2Var);
                                break;
                            } else {
                                eb2Var4.presentFragment(new qa2(eb2Var4.w0, eb2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = j07.j(9, "chatMode");
                            j6.putLong("chat_id", eb2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", eb2Var4.w0);
                            eb2Var4.presentFragment(new kw1(j6));
                            break;
                    }
                }
            });
            u1Var.addView(new ska(context2), k1f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        eb2Var2.c = undoView;
        rz0Var.addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        xw3 xw3Var6 = eb2Var2.w;
        TLRPC.User user4 = eb2Var2.D0;
        xw3Var6.setText(dy3.l(user4 != null ? sx2.p(user4) : eb2Var2.x0.title, eb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        xw3 xw3Var7 = eb2Var2.w;
        xw3Var7.setSelection(xw3Var7.p());
        TLRPC.ChatFull chatFull4 = eb2Var2.y0;
        if (chatFull4 != null) {
            eb2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = eb2Var2.E0;
            if (userFull4 != null) {
                eb2Var2.F.setText(userFull4.about);
            }
        }
        eb2Var2.p0();
        eb2Var2.u0(true, false);
        return eb2Var2.fragmentView;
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
            pa7 pa7Var = (pa7) k10.g(1, arrayList);
            str = !TextUtils.isEmpty(pa7Var.z) ? pa7Var.z.toString() : !TextUtils.isEmpty(pa7Var.v) ? pa7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = kh6.M0(2131742383, null);
        }
        this.f0.u(kh6.M0(2131742389, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().n4.z1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        gtb gtbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = dv7.V;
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
                        gtbVar = this.R;
                        if (gtbVar != null) {
                            gtbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    gtbVar = this.R;
                    if (gtbVar != null) {
                    }
                }
                if (we2.T(this.x0) && !this.y0.hidden_prehistory) {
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
        if (i == dv7.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                gtb gtbVar2 = this.R;
                if (gtbVar2 != null) {
                    gtbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = xi7.w5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == dv7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            jq5 jq5Var = this.parentLayout;
            if (jq5Var == null || jq5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == dv7.c5) {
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
        if (i != dv7.F3) {
            if (i == dv7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == dv7.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == dv7.A1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    jq5 jq5Var2 = this.parentLayout;
                    if (jq5Var2 == null || jq5Var2.getLastFragment() != this) {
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
                this.n0.w(y7b.b1(false, TextUtils.concat("XTR", y7b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                gtb gtbVar3 = this.l0;
                if (gtbVar3 != null) {
                    gtbVar3.setNeedDivider(g.a(j) || g.b(j));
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
                gtb gtbVar4 = this.l0;
                if (gtbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    gtbVar4.setNeedDivider(z2);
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

    @Override // lt5
    public final boolean e() {
        return true;
    }

    public final void f0() {
        hj1 hj1Var = new hj1(-this.x0.id);
        hj1Var.m0 = this;
        presentFragment(hj1Var);
        xi7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", xi7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, hi1 hi1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        fa6 fa6Var = new fa6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        fa6Var.m1(hi1Var);
        fa6Var.l1(tL_premium_boostsStatus, true);
        fa6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            fa6Var.H2 = new kz1(this, M0, (byte) 25);
        }
        showDialog(fa6Var);
    }

    @Override // lt5
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override // lt5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k6a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cb2 cb2Var = this.c0;
        int i = nwb.i6;
        arrayList.add(new nxb(cb2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.c0, 4, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.u6));
        arrayList.add(new nxb(this.c0, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.v6));
        arrayList.add(new nxb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        gtb gtbVar = this.V;
        if (gtbVar != null) {
            arrayList.add(new nxb(gtbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        arrayList.add(new nxb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = nwb.d6;
        arrayList.add(new nxb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.e0, 4, new Class[]{evb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        gtb gtbVar2 = this.L;
        if (gtbVar2 != null) {
            arrayList.add(new nxb(gtbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        gtb gtbVar3 = this.b0;
        if (gtbVar3 != null) {
            arrayList.add(new nxb(gtbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            m41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? bm.V2(kh6.G(getMessagesController().n4.z1.f(), "ChannelTopicsForbidden", new Object[0])) : bm.V2(kh6.M0(2131752239, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        t54 t54Var = new t54(null);
        t54Var.a = j;
        t54Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        yp0 yp0Var = new yp0(this, view, (byte) 1);
        t54Var.c = z;
        t54Var.d = z2;
        t54Var.e = z3;
        t54Var.h = yp0Var;
        presentFragment(t54Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = bh4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        bm3 bm3Var = new bm3(j);
        bm3Var.setCurrentAccount(i);
        bm3Var.E2 = new ag(bm3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(bm3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        xi7.s1(this.currentAccount).Z2(j, j2, true, false, new ka2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        dv7 f = dv7.f(this.currentAccount);
        int i = xi7.w5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            xi7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new wa2(this, (byte) 2));
        }
        s0(false, true);
        uc0 uc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        uc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new wa2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.v0 != null, new ya2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        xw3 xw3Var;
        String str;
        String str2;
        if (this.O0 || (xw3Var = this.w) == null) {
            return;
        }
        if (xw3Var.a.length() == 0) {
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
        if (!we2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new xa2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && we2.T(this.x0)) {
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
            xi7 messagesController = getMessagesController();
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
                    if ((fragmentStack.get(i) instanceof kw1) && ((kw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        jq5 parentLayout = getParentLayout();
                        HashSet hashSet = f8c.s1;
                        ((ActionBarLayout) parentLayout).b(i, f8c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        xw3 xw3Var = this.w;
        if (xw3Var == null || !xw3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        xw3Var.m(true);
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
                TLRPC.User j0 = ml7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList M0 = ml7.a0(this.currentAccount).M0(hashSet);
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
            mt5 mt5Var = this.s;
            mt5Var.a = this;
            mt5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, dv7.A1);
            getNotificationCenter().b(this, dv7.d1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M02;
        if (M02 == null) {
            TLRPC.Chat Q = ml7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = ml7.a0(this.currentAccount).F0(this.w0, we2.T(this.x0), new CountDownLatch(1), false, false, 0);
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
            this.J0 = we2.T(this.x0) && !this.x0.megagroup;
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
                getNotificationCenter().b(this, dv7.V);
                getNotificationCenter().b(this, dv7.w5);
                getNotificationCenter().b(this, dv7.c5);
                getNotificationCenter().b(this, dv7.P3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, dv7.V);
            getNotificationCenter().b(this, dv7.w5);
            getNotificationCenter().b(this, dv7.c5);
            getNotificationCenter().b(this, dv7.P3);
        } else {
            zc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, dv7.G0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, dv7.F3);
            }
        }
        mt5 mt5Var2 = this.s;
        mt5Var2.a = this;
        mt5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.A1);
        getNotificationCenter().b(this, dv7.d1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mt5 mt5Var = this.s;
        if (mt5Var != null) {
            mt5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, dv7.V);
            getNotificationCenter().n(this, dv7.w5);
            getNotificationCenter().n(this, dv7.c5);
            getNotificationCenter().n(this, dv7.P3);
        } else {
            getNotificationCenter().n(this, dv7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, dv7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.A1);
        getNotificationCenter().n(this, dv7.d1);
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.q();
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
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.u();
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
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        bm.Y2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                lxb.l(editTextBoldCursor, 30, nwb.G6, null);
            }
            uc0 uc0Var = this.e;
            if (uc0Var != null) {
                uc0Var.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        ws5 m;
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
                m = ws5.m(this.currentAccount, 1, X1);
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
                m = ws5.m(this.currentAccount, 1, X1);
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
                this.c0.o(R.drawable.msg_addphoto, kh6.M0(2131752171, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, kh6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new ia9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-bm.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().s();
        }
        if (this.a0 != null && getMessagesController().n4.N2.f && we2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        qm m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !we2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && we2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(njc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = qm.l(njc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? qm.m(njc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = dy6.d0(njc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(njc.t0, qm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.N2.f && we2.V(this.x0)) {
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
            gtb gtbVar = this.o0;
            if (gtbVar != null) {
                gtbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? kh6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            gtb gtbVar2 = this.u0;
            if (gtbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                gtbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            wtb wtbVar = this.t0;
            if (wtbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                wtbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.s;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<k91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<k91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        mt5 mt5Var = this.s;
        if (mt5Var != null && (str = mt5Var.f) != null) {
            bundle.putString("path", str);
        }
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            String obj = xw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        gtb gtbVar;
        gtb gtbVar2;
        vb8 vb8Var;
        int w0;
        ArrayList<Integer> arrayList;
        eb8 eb8Var = this.M;
        if (eb8Var != null) {
            TLRPC.Chat chat = this.x0;
            gtb gtbVar3 = this.O;
            boolean z = (gtbVar3 != null && gtbVar3.getVisibility() == 0) || ((gtbVar = this.R) != null && gtbVar.getVisibility() == 0) || ((we2.n0(this.x0) && we2.N(this.x0)) || ((gtbVar2 = this.N) != null && gtbVar2.getVisibility() == 0));
            Paint paint = eb8Var.n;
            int i = eb8Var.a;
            iwb iwbVar = eb8Var.d;
            if (chat != null) {
                eb8Var.w = z;
                eb8Var.r = new dtb(dy3.m(chat.title, nwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                vb8 vb8Var2 = eb8Var.x;
                if (vb8Var2 != null) {
                    vb8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = vb8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    vb8Var = new vb8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    eb8Var.x = vb8Var;
                } else {
                    if (we2.I(chat) >= 0) {
                        vb8 c = vb8.c(i, we2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        vb8Var = c;
                    } else {
                        vb8Var = null;
                    }
                    eb8Var.x = vb8Var;
                }
                if (vb8Var != null) {
                    vb8Var.e(eb8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    eb8Var.r.m(i4);
                    paint.setColor(nwb.r1(0.1f, i4));
                    vb8 vb8Var3 = new vb8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    vb8Var3.a = bm.M(11.0f);
                    vb8Var3.d();
                    eb8Var.y = vb8Var3;
                    vb8Var3.e(eb8Var);
                    return;
                }
                int F = we2.F(chat);
                if (F < 7) {
                    int i5 = nwb.r8[F];
                    eb8Var.s = i5;
                    w0 = nwb.w0(i5, iwbVar);
                } else {
                    oi7 oi7Var = xi7.s1(njc.t0).H3;
                    ni7 d = oi7Var != null ? oi7Var.d(F) : null;
                    if (d != null) {
                        eb8Var.s = -1;
                        w0 = d.f();
                    } else {
                        int i6 = nwb.r8[0];
                        eb8Var.s = i6;
                        w0 = nwb.w0(i6, iwbVar);
                    }
                }
                eb8Var.r.m(w0);
                paint.setColor(nwb.r1(0.1f, w0));
                vb8 a = vb8.a(i, F);
                a.a = bm.M(11.0f);
                a.d();
                eb8Var.y = a;
                a.e(eb8Var);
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
        gtb gtbVar;
        gtb gtbVar2;
        gtb gtbVar3;
        gtb gtbVar4;
        String str3;
        int i7;
        gtb gtbVar5;
        gtb gtbVar6;
        gtb gtbVar7;
        gtb gtbVar8;
        gtb gtbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = we2.t0(this.x0);
        wtb wtbVar = this.Q;
        if (wtbVar != null) {
            wtbVar.setVisibility((this.J != null || ((gtbVar7 = this.K) != null && gtbVar7.getVisibility() == 0) || (((gtbVar8 = this.O) != null && gtbVar8.getVisibility() == 0) || ((gtbVar9 = this.I) != null && gtbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        gtb gtbVar10 = this.Z;
        if (gtbVar10 != null) {
            gtbVar10.setVisibility(we2.T(this.x0) ? 0 : 8);
        }
        gtb gtbVar11 = this.K;
        if (gtbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                gtbVar11.setVisibility(8);
            } else {
                gtbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(kh6.M0(2131751347, "Discussion"), kh6.M0(2131751339, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = we2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        gtb gtbVar12 = this.K;
                        if (isEmpty) {
                            gtbVar12.u(kh6.M0(2131751347, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            gtbVar12.u(kh6.M0(2131751347, "Discussion"), k10.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = we2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        gtb gtbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = kh6.M0(2131748618, "LinkedChannel");
                            String str4 = M03.title;
                            gtb gtbVar14 = this.R;
                            gtbVar13.u(M04, str4, false, R.drawable.msg_channel, gtbVar14 != null && gtbVar14.getVisibility() == 0);
                        } else {
                            String M05 = kh6.M0(2131748618, "LinkedChannel");
                            String i8 = k10.i("@", K2);
                            gtb gtbVar15 = this.R;
                            gtbVar13.u(M05, i8, false, R.drawable.msg_channel, gtbVar15 != null && gtbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        gtb gtbVar16 = this.I;
        if (gtbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                gtbVar16.setVisibility(8);
            } else {
                gtbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                gtb gtbVar17 = this.I;
                if (z4) {
                    gtbVar17.q(kh6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    gtbVar17.q(kh6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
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
                        i7 = 2131743508;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743509;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743512;
                    }
                    M0 = kh6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743507;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743510;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743511;
                    }
                    M0 = kh6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                gtb gtbVar18 = this.J;
                if (z6) {
                    String M06 = kh6.M0(2131752235, "ChannelType");
                    gtb gtbVar19 = this.O;
                    gtbVar18.u(M06, str5, false, R.drawable.msg_channel, (gtbVar19 != null && gtbVar19.getVisibility() == 0) || ((gtbVar3 = this.K) != null && gtbVar3.getVisibility() == 0) || ((gtbVar4 = this.R) != null && gtbVar4.getVisibility() == 0));
                } else {
                    String M07 = kh6.M0(2131749130, "GroupType");
                    gtb gtbVar20 = this.O;
                    gtbVar18.u(M07, str5, false, R.drawable.msg_groups, (gtbVar20 != null && gtbVar20.getVisibility() == 0) || ((gtbVar = this.K) != null && gtbVar.getVisibility() == 0) || ((gtbVar2 = this.R) != null && gtbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? kh6.M0(2131743517, "TypeLocationGroupEdit") : String.format(k10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), we2.K(this.x0, false));
                gtb gtbVar21 = this.J;
                String M09 = kh6.M0(2131743518, "TypeLocationGroup");
                gtb gtbVar22 = this.O;
                gtbVar21.u(M09, M08, false, R.drawable.msg_channel, (gtbVar22 != null && gtbVar22.getVisibility() == 0) || ((gtbVar5 = this.K) != null && gtbVar5.getVisibility() == 0) || ((gtbVar6 = this.R) != null && gtbVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752186;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752190;
            }
            this.O.u(kh6.M0(2131752187, "ChatHistoryShort"), kh6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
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
                gtb gtbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(gtbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                    this.T0.addListener(new nx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(t63.h);
                    this.T0.start();
                } else {
                    gtbVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                gtb gtbVar24 = this.V;
                if (gtbVar24 != null) {
                    if (gtbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, k1f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || we2.Y(this.x0)) {
                    boolean T = we2.T(this.x0);
                    gtb gtbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = kh6.M0(2131752342, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        gtbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = kh6.M0(2131752342, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        gtbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || we2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = ai2.o0(tL_chatBannedRights) + i14;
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
                        gtb gtbVar26 = this.Y;
                        String M012 = kh6.M0(2131752296, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        gtbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        gtb gtbVar27 = this.Y;
                        CharSequence M013 = kh6.M0(2131752420, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        gtb gtbVar28 = this.Z;
                        gtbVar27.u(M013, format, false, R.drawable.msg_user_remove, (gtbVar28 == null || gtbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    gtb gtbVar29 = this.V;
                    if (gtbVar29 != null) {
                        CharSequence M014 = kh6.M0(2131748370, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        gtb gtbVar30 = this.Z;
                        gtbVar29.u(M014, format2, false, R.drawable.msg_requests, (gtbVar30 == null || gtbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    gtb gtbVar31 = this.U;
                    String M015 = kh6.M0(2131752248, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    gtbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    gtb gtbVar32 = this.Y;
                    CharSequence M016 = kh6.M0(2131752420, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    gtb gtbVar33 = this.Z;
                    gtbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (gtbVar33 == null || gtbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                gtb gtbVar34 = this.X;
                String M017 = kh6.M0(2131752485, "ChannelAdministrators");
                boolean T2 = we2.T(this.x0);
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
                gtbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || we2.Y(this.x0)) {
                    gtb gtbVar35 = this.U;
                    String M018 = kh6.M0(2131752342, "ChannelMembers");
                    gtb gtbVar36 = this.Z;
                    gtbVar35.o(R.drawable.msg_groups, M018, gtbVar36 != null && gtbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    gtb gtbVar37 = this.Y;
                    if (z10) {
                        String M019 = kh6.M0(2131752420, null);
                        gtb gtbVar38 = this.Z;
                        gtbVar37.o(R.drawable.msg_chats_remove, M019, gtbVar38 != null && gtbVar38.getVisibility() == 0);
                    } else {
                        gtbVar37.o(R.drawable.msg_permissions, kh6.M0(2131752296, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, kh6.M0(2131752248, "ChannelSubscribers"), true);
                    gtb gtbVar39 = this.Y;
                    String M020 = kh6.M0(2131752420, null);
                    gtb gtbVar40 = this.Z;
                    gtbVar39.o(R.drawable.msg_chats_remove, M020, gtbVar40 != null && gtbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, kh6.M0(2131752485, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(we2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !we2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                gtb gtbVar41 = this.W;
                if (i17 > 0) {
                    gtbVar41.u(kh6.M0(2131748878, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    gtbVar41.u(kh6.M0(2131748878, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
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
        bm3 bm3Var;
        tk3 tk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof kw1) {
                    kw1 kw1Var = (kw1) fragmentStack.get(i);
                    if (kw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(kw1Var, false);
                        kw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, kw1Var)) {
                            dv7.e().j(kw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new f8c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof f8c)) {
                    f8c f8cVar = (f8c) fragmentStack.get(i);
                    if (f8cVar.f() != null && f8cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(f8cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof bm3) && (bm3Var = (bm3) fragmentStack.get(i)) != null && (tk3Var = bm3Var.H3) != null && tk3Var.c()) {
                    bm3Var.H3.a();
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
            this.l0.u(kh6.M0(2131752979, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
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
        this.l0.u(kh6.M0(2131752978, null), kh6.a0(null, null, 2131752977, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = we2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = kh6.M0(2131746045, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(kh6.M0(2131746053, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? kh6.M0(2131746045, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? kh6.M0(2131746045, null) : kh6.a0(null, null, 2131746050, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = kh6.M0(2131746052, null);
        }
        str = str2;
        this.P.u(kh6.M0(2131746053, null), str, z, R.drawable.msg_reactions2, true);
    }

    @Override // lt5
    public final boolean y() {
        return false;
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(kh6.M0(2131746762, null), kh6.M0(2131746752, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(kh6.M0(2131746762, null), y7b.b1(false, kh6.a0(null, null, 2131746736, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // lt5
    public final void U() {
    }
}
