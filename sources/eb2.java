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
import org.telegram.tlgen.TLMethod_bots_setBotInfo;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class eb2 extends e implements uu5, tw7 {
    public TLRPC.TL_chatAdminRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public TLRPC.TL_chatBannedRights C0;
    public final long D0;
    public LinearLayout E;
    public TLRPC.User E0;
    public EditTextBoldCursor F;
    public TLRPC.UserFull F0;
    public LinearLayout G;
    public boolean G0;
    public aoa H;
    public boolean H0;
    public gxb I;
    public boolean I0;
    public gxb J;
    public boolean J0;
    public gxb K;
    public boolean K0;
    public gxb L;
    public boolean L0;
    public gxb M;
    public TLRPC.ChatReactions M0;
    public sd8 N;
    public TL_stories.TL_premium_boostsStatus N0;
    public gxb O;
    public boolean O0;
    public gxb P;
    public boolean P0;
    public gxb Q;
    public boolean Q0;
    public wxb R;
    public final ArrayList R0;
    public gxb S;
    public final ab2 S0;
    public LinearLayout T;
    public cd9 T0;
    public LinearLayout U;
    public ValueAnimator U0;
    public gxb V;
    public gxb W;
    public gxb X;
    public gxb Y;
    public gxb Z;
    public gxa a;
    public gxb a0;
    public de b;
    public gxb b0;
    public UndoView c;
    public gxb c0;
    public LinearLayout d;
    public bb2 d0;
    public vc0 e;
    public FrameLayout e0;
    public k91 f;
    public fzb f0;
    public gxb g0;
    public AnimatorSet h;
    public gxb h0;
    public iq2 i0;
    public wxb j0;
    public gxb k0;
    public wxb l0;
    public gxb m0;
    public RadialProgressView n;
    public gxb n0;
    public gxb o0;
    public gxb p0;
    public gxb q0;
    public final ad0 r;
    public gxb r0;
    public final vu5 s;
    public gxb s0;
    public wxb t0;
    public wxb u0;
    public gxb v0;
    public nx3 w;
    public TLRPC.FileLocation w0;
    public u1 x;
    public long x0;
    public h9a y;
    public TLRPC.Chat y0;
    public TLRPC.ChatFull z0;

    public eb2(Bundle bundle) {
        super(bundle);
        this.R0 = new ArrayList();
        this.S0 = new ab2(this);
        this.r = new ad0((k0c) null);
        this.x0 = bundle.getLong("chat_id", 0L);
        this.D0 = bundle.getLong("user_id", 0L);
        if (this.x0 == 0) {
            this.s = new vu5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0));
            this.s = new vu5((M0 == null || !bf2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4(10);
        ij4Var.a.setTypeface(bm.r1("fonts/num.otf"));
        ij4Var.f = p0c.v0(null, p0c.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override // uu5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // uu5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
    }

    public final boolean c0(boolean z) {
        nx3 nx3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.D0 != 0) {
            TLRPC.UserFull userFull = this.F0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            nx3 nx3Var2 = this.w;
            if ((nx3Var2 != null && !this.E0.first_name.equals(nx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = wi6.M0(2131743203, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131752958, null);
                    alertDialog$Builder.j(wi6.M0(2131754201, null), new xa2(this, b2));
                    alertDialog$Builder.g(wi6.M0(2131747173, null), new xa2(this, b));
                    showDialog(deVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.z0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && bf2.T(this.y0) && this.z0.hidden_prehistory != this.L0) || (((nx3Var = this.w) != null && !this.y0.title.equals(nx3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.G0 != this.y0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = wi6.M0(2131743203, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.K0) {
                    deVar2.U = wi6.M0(2131752262, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = wi6.M0(2131749073, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(wi6.M0(2131754201, "ApplyTheme"), new xa2(this, (byte) 2));
                alertDialog$Builder2.g(wi6.M0(2131747173, "PassportDiscard"), new xa2(this, (byte) 3));
                showDialog(deVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0875  */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22 */
    /* JADX WARN: Type inference failed for: r22v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r22;
        final eb2 eb2Var;
        int i;
        Context context2;
        int i2;
        int i3;
        int i4;
        CharSequence charSequence;
        boolean z;
        CharSequence c1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final eb2 eb2Var2;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        gxb gxbVar;
        gxb gxbVar2;
        int i6;
        int i7;
        gxb gxbVar3;
        gxb gxbVar4;
        gxb gxbVar5;
        gxb gxbVar6;
        TLRPC.ChatFull chatFull;
        int i8;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull2;
        final byte b = 1;
        setHasOwnBackground(true);
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        nz0 nz0Var = new nz0(this, context, (byte) 2);
        nz0Var.setOnTouchListener(new s52((byte) 1));
        this.fragmentView = nz0Var;
        byte b2 = 9;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        h9a h9aVar = new h9a(context, this.x, this.resourceProvider, false);
        this.y = h9aVar;
        h9aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        nz0Var.addView(this.y, n6f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(wi6.L0(2131752378));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i9 = p0c.X5;
        r1c.h(i9, null, linearLayout2);
        u1Var.addView(this.d, n6f.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, n6f.o(-1, -2));
        byte b3 = 3;
        vc0 vc0Var = new vc0(b3, context, this);
        this.e = vc0Var;
        vc0Var.setRoundRadius(this.G0 ? bm.M(16.0f) : bm.M(32.0f));
        if (this.E0 != null || bf2.d(this.y0)) {
            vc0 vc0Var2 = this.e;
            boolean z4 = wi6.a0;
            frameLayout2.addView(vc0Var2, n6f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(this, context, paint, b3);
            this.f = k91Var;
            boolean z5 = wi6.a0;
            frameLayout2.addView(k91Var, n6f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(bm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = wi6.a0;
            frameLayout2.addView(radialProgressView2, n6f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            t0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    gu5 gu5Var = null;
                    byte b5 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle j3 = j47.j(9, "chatMode");
                            j3.putLong("chat_id", eb2Var3.x0);
                            j3.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j3));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j4 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull3 = eb2Var3.z0;
                                        if (chatFull3 != null) {
                                            TLRPC.Photo photo = chatFull3.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar7 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar7 != null && gxbVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b5);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
        } else {
            vc0 vc0Var3 = this.e;
            boolean z7 = wi6.a0;
            frameLayout2.addView(vc0Var3, n6f.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        nx3 nx3Var2 = new nx3(context, nz0Var, this);
        this.w = nx3Var2;
        long j3 = this.D0;
        if (j3 != 0) {
            r22 = 0;
            nx3Var2.setHint(wi6.L0(2131752999));
        } else if (this.K0) {
            nx3Var2.setHint(wi6.M0(2131751080, "EnterChannelName"));
            r22 = false;
        } else {
            nx3Var2.setHint(wi6.M0(2131749094, "GroupName"));
            r22 = false;
        }
        nx3 nx3Var3 = this.w;
        TLRPC.Chat chat = this.y0;
        nx3Var3.setEnabled((chat != null || bf2.d(chat)) ? true : r22);
        nx3 nx3Var4 = this.w;
        nx3Var4.setFocusable(nx3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, b2));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        nx3 nx3Var5 = this.w;
        boolean z8 = wi6.a0;
        frameLayout2.addView(nx3Var5, n6f.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, n6f.o(-1, -2));
        final byte b4 = 12;
        if (this.E0 != null || bf2.d(this.y0)) {
            bb2 bb2Var = new bb2(context);
            this.d0 = bb2Var;
            r1c.Q(bb2Var, p0c.L0(r22), null, r1c.M(p0c.c6));
            this.d0.g(p0c.p6, p0c.o6);
            this.d0.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    gu5 gu5Var = null;
                    byte b5 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j4 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull3 = eb2Var3.z0;
                                        if (chatFull3 != null) {
                                            TLRPC.Photo photo = chatFull3.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar7 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar7 != null && gxbVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b5);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            this.E.addView(this.d0, n6f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        r1c.E(this.F, p0c.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i10 = p0c.A6;
        r1c.X(editTextBoldCursor2, i10, null);
        int i11 = r22;
        this.F.setPadding(i11, i11, i11, bm.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(wi6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.E0 != null || bf2.d(this.y0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(xw7.d4)});
        this.F.setHint(wi6.M0(2131751416, "DescriptionOptionalPlaceholder"));
        r1c.u(this.F, i10);
        this.F.setCursorSize(bm.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, n6f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, n6f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new t6(this, (byte) 7));
        this.F.addTextChangedListener(new cb2());
        aoa aoaVar = new aoa(context);
        this.H = aoaVar;
        u1Var.addView(aoaVar, n6f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, n6f.o(-1, -2));
        TLRPC.Chat chat2 = this.y0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull2 = this.z0) == null || chatFull2.can_set_location)) {
                gxb gxbVar7 = new gxb(context);
                this.I = gxbVar7;
                r1c.Q(gxbVar7, p0c.L0(true), r1c.M(i9), r1c.M(p0c.c6));
                this.G.addView(this.I, n6f.o(-1, -2));
                final byte b5 = 16;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b5;
                        gu5 gu5Var = null;
                        byte b52 = 4;
                        eb2 eb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle j32 = j47.j(9, "chatMode");
                                j32.putLong("chat_id", eb2Var3.x0);
                                j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                eb2Var3.presentFragment(new zv1(j32));
                                break;
                            case 1:
                                ab2 ab2Var = eb2Var3.S0;
                                long j4 = eb2Var3.D0;
                                if (!eb2Var3.s.g()) {
                                    TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                    if (Z1 == null) {
                                        TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull3 = eb2Var3.z0;
                                            if (chatFull3 != null) {
                                                TLRPC.Photo photo = chatFull3.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var3.x0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var3.x0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var2);
                                break;
                            case 4:
                                eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                break;
                            case 5:
                                eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                break;
                            case 6:
                                eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                break;
                            case 7:
                                eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var3.D0);
                                eb2Var3.presentFragment(new fg1(bundle3));
                                break;
                            case 9:
                                eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                break;
                            case 10:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                break;
                            case 11:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                break;
                            case 12:
                                eb2Var3.n0();
                                break;
                            case 13:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                break;
                            case 14:
                                eb2Var3.i0();
                                break;
                            case 15:
                                eb2 eb2Var4 = this.b;
                                dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (bm.L1(eb2Var3)) {
                                    ck6 ck6Var = new ck6(4);
                                    ck6Var.m0 = -eb2Var3.x0;
                                    TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                    if (chatFull4 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                    eb2Var3.presentFragment(ck6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j5 = eb2Var3.x0;
                                gxb gxbVar72 = eb2Var3.I;
                                tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                tb2Var.Z = chatFull5;
                                if (chatFull5 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var3.presentFragment(tb2Var);
                                break;
                            case 18:
                                tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                tb2Var2.r0 = true;
                                eb2Var3.presentFragment(tb2Var2);
                                break;
                            case 19:
                                long j6 = eb2Var3.x0;
                                oc2 oc2Var = new oc2(null);
                                oc2Var.w = new ArrayList();
                                oc2Var.P = false;
                                oc2Var.Q = false;
                                oc2Var.F = j6;
                                TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                oc2Var.f = M02;
                                oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                oc2Var.h = eb2Var3.z0;
                                eb2Var3.presentFragment(oc2Var);
                                break;
                            case 20:
                                vt8 vt8Var = new vt8(eb2Var3.x0);
                                vt8Var.s = new xa2(eb2Var3, b52);
                                eb2Var3.presentFragment(vt8Var);
                                break;
                            case 21:
                                eb2Var3.f0();
                                break;
                            case 22:
                                bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                bj5Var.c = eb2Var3.N0;
                                bj5Var.m0 = eb2Var3;
                                eb2Var3.presentFragment(bj5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var3.x0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var3);
                                break;
                            case 24:
                                or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                or6Var.m0(chatFull6, chatFull6.exported_invite);
                                eb2Var3.presentFragment(or6Var);
                                break;
                            default:
                                if (!bf2.V(eb2Var3.y0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var3.x0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                    lf2Var.b = chatFull7;
                                    if (chatFull7 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                    break;
                                }
                        }
                    }
                });
            }
            TLRPC.Chat chat3 = this.y0;
            if (chat3.creator) {
                TLRPC.ChatFull chatFull3 = this.z0;
                if (chatFull3 == null || chatFull3.can_set_username) {
                    gxb gxbVar8 = new gxb(context);
                    this.J = gxbVar8;
                    r1c.Q(gxbVar8, p0c.L0(true), r1c.M(i9), r1c.M(p0c.c6));
                    this.G.addView(this.J, n6f.o(-1, -2));
                    final byte b6 = 17;
                    this.J.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b6;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j4 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (bf2.T(chat3) && bf2.N(this.y0) && tb2.e0(this.y0)) {
                gxb gxbVar9 = new gxb(context);
                this.K = gxbVar9;
                r1c.Q(gxbVar9, p0c.L0(true), r1c.M(i9), r1c.M(p0c.c6));
                this.K.o(R.drawable.msg_link2, wi6.L0(2131752404), true);
                this.G.addView(this.K, n6f.o(-1, -2));
                final byte b7 = 18;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b7;
                        gu5 gu5Var = null;
                        byte b52 = 4;
                        eb2 eb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle j32 = j47.j(9, "chatMode");
                                j32.putLong("chat_id", eb2Var3.x0);
                                j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                eb2Var3.presentFragment(new zv1(j32));
                                break;
                            case 1:
                                ab2 ab2Var = eb2Var3.S0;
                                long j4 = eb2Var3.D0;
                                if (!eb2Var3.s.g()) {
                                    TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                    if (Z1 == null) {
                                        TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                            if (chatFull32 != null) {
                                                TLRPC.Photo photo = chatFull32.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var3.x0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var3.x0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var2);
                                break;
                            case 4:
                                eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                break;
                            case 5:
                                eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                break;
                            case 6:
                                eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                break;
                            case 7:
                                eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var3.D0);
                                eb2Var3.presentFragment(new fg1(bundle3));
                                break;
                            case 9:
                                eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                break;
                            case 10:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                break;
                            case 11:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                break;
                            case 12:
                                eb2Var3.n0();
                                break;
                            case 13:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                break;
                            case 14:
                                eb2Var3.i0();
                                break;
                            case 15:
                                eb2 eb2Var4 = this.b;
                                dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (bm.L1(eb2Var3)) {
                                    ck6 ck6Var = new ck6(4);
                                    ck6Var.m0 = -eb2Var3.x0;
                                    TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                    if (chatFull4 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                    eb2Var3.presentFragment(ck6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j5 = eb2Var3.x0;
                                gxb gxbVar72 = eb2Var3.I;
                                tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                tb2Var.Z = chatFull5;
                                if (chatFull5 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var3.presentFragment(tb2Var);
                                break;
                            case 18:
                                tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                tb2Var2.r0 = true;
                                eb2Var3.presentFragment(tb2Var2);
                                break;
                            case 19:
                                long j6 = eb2Var3.x0;
                                oc2 oc2Var = new oc2(null);
                                oc2Var.w = new ArrayList();
                                oc2Var.P = false;
                                oc2Var.Q = false;
                                oc2Var.F = j6;
                                TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                oc2Var.f = M02;
                                oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                oc2Var.h = eb2Var3.z0;
                                eb2Var3.presentFragment(oc2Var);
                                break;
                            case 20:
                                vt8 vt8Var = new vt8(eb2Var3.x0);
                                vt8Var.s = new xa2(eb2Var3, b52);
                                eb2Var3.presentFragment(vt8Var);
                                break;
                            case 21:
                                eb2Var3.f0();
                                break;
                            case 22:
                                bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                bj5Var.c = eb2Var3.N0;
                                bj5Var.m0 = eb2Var3;
                                eb2Var3.presentFragment(bj5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var3.x0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var3);
                                break;
                            case 24:
                                or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                or6Var.m0(chatFull6, chatFull6.exported_invite);
                                eb2Var3.presentFragment(or6Var);
                                break;
                            default:
                                if (!bf2.V(eb2Var3.y0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var3.x0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                    lf2Var.b = chatFull7;
                                    if (chatFull7 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (bf2.T(this.y0) && ((this.K0 && bf2.y(1, this.y0)) || (!this.K0 && bf2.y(0, this.y0)))) {
                gxb gxbVar10 = new gxb(context);
                this.L = gxbVar10;
                r1c.Q(gxbVar10, p0c.L0(true), r1c.M(i9), r1c.M(p0c.c6));
                this.G.addView(this.L, n6f.o(-1, -2));
                final byte b8 = 19;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b8;
                        gu5 gu5Var = null;
                        byte b52 = 4;
                        eb2 eb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle j32 = j47.j(9, "chatMode");
                                j32.putLong("chat_id", eb2Var3.x0);
                                j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                eb2Var3.presentFragment(new zv1(j32));
                                break;
                            case 1:
                                ab2 ab2Var = eb2Var3.S0;
                                long j4 = eb2Var3.D0;
                                if (!eb2Var3.s.g()) {
                                    TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                    if (Z1 == null) {
                                        TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                            if (chatFull32 != null) {
                                                TLRPC.Photo photo = chatFull32.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var3.x0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var3.x0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var2);
                                break;
                            case 4:
                                eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                break;
                            case 5:
                                eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                break;
                            case 6:
                                eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                break;
                            case 7:
                                eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var3.D0);
                                eb2Var3.presentFragment(new fg1(bundle3));
                                break;
                            case 9:
                                eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                break;
                            case 10:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                break;
                            case 11:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                break;
                            case 12:
                                eb2Var3.n0();
                                break;
                            case 13:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                break;
                            case 14:
                                eb2Var3.i0();
                                break;
                            case 15:
                                eb2 eb2Var4 = this.b;
                                dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (bm.L1(eb2Var3)) {
                                    ck6 ck6Var = new ck6(4);
                                    ck6Var.m0 = -eb2Var3.x0;
                                    TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                    if (chatFull4 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                    eb2Var3.presentFragment(ck6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j5 = eb2Var3.x0;
                                gxb gxbVar72 = eb2Var3.I;
                                tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                tb2Var.Z = chatFull5;
                                if (chatFull5 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var3.presentFragment(tb2Var);
                                break;
                            case 18:
                                tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                tb2Var2.r0 = true;
                                eb2Var3.presentFragment(tb2Var2);
                                break;
                            case 19:
                                long j6 = eb2Var3.x0;
                                oc2 oc2Var = new oc2(null);
                                oc2Var.w = new ArrayList();
                                oc2Var.P = false;
                                oc2Var.Q = false;
                                oc2Var.F = j6;
                                TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                oc2Var.f = M02;
                                oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                oc2Var.h = eb2Var3.z0;
                                eb2Var3.presentFragment(oc2Var);
                                break;
                            case 20:
                                vt8 vt8Var = new vt8(eb2Var3.x0);
                                vt8Var.s = new xa2(eb2Var3, b52);
                                eb2Var3.presentFragment(vt8Var);
                                break;
                            case 21:
                                eb2Var3.f0();
                                break;
                            case 22:
                                bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                bj5Var.c = eb2Var3.N0;
                                bj5Var.m0 = eb2Var3;
                                eb2Var3.presentFragment(bj5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var3.x0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var3);
                                break;
                            case 24:
                                or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                or6Var.m0(chatFull6, chatFull6.exported_invite);
                                eb2Var3.presentFragment(or6Var);
                                break;
                            default:
                                if (!bf2.V(eb2Var3.y0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var3.x0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                    lf2Var.b = chatFull7;
                                    if (chatFull7 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (bf2.V(this.y0) && this.K0 && bf2.y(1, this.y0)) {
                gxb gxbVar11 = new gxb(context);
                this.M = gxbVar11;
                r1c.Q(gxbVar11, p0c.L0(true), r1c.M(i9), r1c.M(p0c.c6));
                this.M.s(wi6.L0(2131746688), "", R.drawable.msg_markunread, true);
                i8 = -1;
                this.G.addView(this.M, n6f.o(-1, -2));
                final byte b9 = 20;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b9;
                        gu5 gu5Var = null;
                        byte b52 = 4;
                        eb2 eb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle j32 = j47.j(9, "chatMode");
                                j32.putLong("chat_id", eb2Var3.x0);
                                j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                eb2Var3.presentFragment(new zv1(j32));
                                break;
                            case 1:
                                ab2 ab2Var = eb2Var3.S0;
                                long j4 = eb2Var3.D0;
                                if (!eb2Var3.s.g()) {
                                    TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                    if (Z1 == null) {
                                        TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                            if (chatFull32 != null) {
                                                TLRPC.Photo photo = chatFull32.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var3.x0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var3.x0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var2);
                                break;
                            case 4:
                                eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                break;
                            case 5:
                                eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                break;
                            case 6:
                                eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                break;
                            case 7:
                                eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var3.D0);
                                eb2Var3.presentFragment(new fg1(bundle3));
                                break;
                            case 9:
                                eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                break;
                            case 10:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                break;
                            case 11:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                break;
                            case 12:
                                eb2Var3.n0();
                                break;
                            case 13:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                break;
                            case 14:
                                eb2Var3.i0();
                                break;
                            case 15:
                                eb2 eb2Var4 = this.b;
                                dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (bm.L1(eb2Var3)) {
                                    ck6 ck6Var = new ck6(4);
                                    ck6Var.m0 = -eb2Var3.x0;
                                    TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                    if (chatFull4 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                    eb2Var3.presentFragment(ck6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j5 = eb2Var3.x0;
                                gxb gxbVar72 = eb2Var3.I;
                                tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                tb2Var.Z = chatFull5;
                                if (chatFull5 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var3.presentFragment(tb2Var);
                                break;
                            case 18:
                                tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                tb2Var2.r0 = true;
                                eb2Var3.presentFragment(tb2Var2);
                                break;
                            case 19:
                                long j6 = eb2Var3.x0;
                                oc2 oc2Var = new oc2(null);
                                oc2Var.w = new ArrayList();
                                oc2Var.P = false;
                                oc2Var.Q = false;
                                oc2Var.F = j6;
                                TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                oc2Var.f = M02;
                                oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                oc2Var.h = eb2Var3.z0;
                                eb2Var3.presentFragment(oc2Var);
                                break;
                            case 20:
                                vt8 vt8Var = new vt8(eb2Var3.x0);
                                vt8Var.s = new xa2(eb2Var3, b52);
                                eb2Var3.presentFragment(vt8Var);
                                break;
                            case 21:
                                eb2Var3.f0();
                                break;
                            case 22:
                                bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                bj5Var.c = eb2Var3.N0;
                                bj5Var.m0 = eb2Var3;
                                eb2Var3.presentFragment(bj5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var3.x0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var3);
                                break;
                            case 24:
                                or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                or6Var.m0(chatFull6, chatFull6.exported_invite);
                                eb2Var3.presentFragment(or6Var);
                                break;
                            default:
                                if (!bf2.V(eb2Var3.y0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var3.x0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                    lf2Var.b = chatFull7;
                                    if (chatFull7 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i8 = -1;
            }
            if (bf2.V(this.y0) && bf2.d(this.y0)) {
                i = i9;
                sd8 sd8Var = new sd8(this.currentAccount, -this.y0.id, getResourceProvider(), context);
                this.N = sd8Var;
                r1c.Q(sd8Var, p0c.L0(true), r1c.M(i), r1c.M(p0c.c6));
                this.G.addView(this.N, n6f.o(i8, -2));
                final byte b10 = 21;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b10;
                        gu5 gu5Var = null;
                        byte b52 = 4;
                        eb2 eb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle j32 = j47.j(9, "chatMode");
                                j32.putLong("chat_id", eb2Var3.x0);
                                j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                eb2Var3.presentFragment(new zv1(j32));
                                break;
                            case 1:
                                ab2 ab2Var = eb2Var3.S0;
                                long j4 = eb2Var3.D0;
                                if (!eb2Var3.s.g()) {
                                    TLRPC.User Z1 = j4 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j4));
                                    if (Z1 == null) {
                                        TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                            if (chatFull32 != null) {
                                                TLRPC.Photo photo = chatFull32.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var3.x0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var3.x0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var2);
                                break;
                            case 4:
                                eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                break;
                            case 5:
                                eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                break;
                            case 6:
                                eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                break;
                            case 7:
                                eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var3.D0);
                                eb2Var3.presentFragment(new fg1(bundle3));
                                break;
                            case 9:
                                eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                break;
                            case 10:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                break;
                            case 11:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                break;
                            case 12:
                                eb2Var3.n0();
                                break;
                            case 13:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                break;
                            case 14:
                                eb2Var3.i0();
                                break;
                            case 15:
                                eb2 eb2Var4 = this.b;
                                dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (bm.L1(eb2Var3)) {
                                    ck6 ck6Var = new ck6(4);
                                    ck6Var.m0 = -eb2Var3.x0;
                                    TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                    if (chatFull4 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                    eb2Var3.presentFragment(ck6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j5 = eb2Var3.x0;
                                gxb gxbVar72 = eb2Var3.I;
                                tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                tb2Var.Z = chatFull5;
                                if (chatFull5 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var3.presentFragment(tb2Var);
                                break;
                            case 18:
                                tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                tb2Var2.r0 = true;
                                eb2Var3.presentFragment(tb2Var2);
                                break;
                            case 19:
                                long j6 = eb2Var3.x0;
                                oc2 oc2Var = new oc2(null);
                                oc2Var.w = new ArrayList();
                                oc2Var.P = false;
                                oc2Var.Q = false;
                                oc2Var.F = j6;
                                TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                oc2Var.f = M02;
                                oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                oc2Var.h = eb2Var3.z0;
                                eb2Var3.presentFragment(oc2Var);
                                break;
                            case 20:
                                vt8 vt8Var = new vt8(eb2Var3.x0);
                                vt8Var.s = new xa2(eb2Var3, b52);
                                eb2Var3.presentFragment(vt8Var);
                                break;
                            case 21:
                                eb2Var3.f0();
                                break;
                            case 22:
                                bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                bj5Var.c = eb2Var3.N0;
                                bj5Var.m0 = eb2Var3;
                                eb2Var3.presentFragment(bj5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var3.x0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var3);
                                break;
                            case 24:
                                or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                or6Var.m0(chatFull6, chatFull6.exported_invite);
                                eb2Var3.presentFragment(or6Var);
                                break;
                            default:
                                if (!bf2.V(eb2Var3.y0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var3.x0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                    lf2Var.b = chatFull7;
                                    if (chatFull7 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i9;
            }
            if (!bf2.V(this.y0) || bf2.Y(this.y0)) {
                context3 = context;
                frameLayout = frameLayout2;
                eb2Var = this;
            } else {
                long j4 = -this.y0.id;
                gxb gxbVar12 = new gxb(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.O = gxbVar12;
                r1c.Q(gxbVar12, p0c.L0(true), r1c.M(i), r1c.M(p0c.c6));
                this.O.n(R.drawable.msg_translate, wi6.L0(2131752426), this.y0.autotranslation);
                final byte b11 = 0;
                getMessagesController().G0().a(j4, new cqc(this) { // from class: sa2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = this;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b12 = b11;
                        eb2 eb2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b12) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    eb2Var3.O.getCheckBox().setIcon(tL_premium_boostsStatus.level < eb2Var3.getMessagesController().n4.j2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                eb2Var3.N0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.O, n6f.o(-1, -2));
                frameLayout = frameLayout2;
                eb2Var = this;
                this.O.setOnClickListener(new xg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!eb2Var.K0 && bf2.w(2, eb2Var.y0) && (bf2.T(eb2Var.y0) || eb2Var.y0.creator)) {
                gxb gxbVar13 = new gxb(context3);
                eb2Var.P = gxbVar13;
                r1c.Q(gxbVar13, p0c.L0(true), r1c.M(i), r1c.M(p0c.c6));
                eb2Var.G.addView(eb2Var.P, n6f.o(-1, -2));
                eb2Var.P.setOnClickListener(new cd1((Object) eb2Var, (Object) context3, (byte) 15));
            }
            if (bf2.n0(eb2Var.y0) && bf2.N(eb2Var.y0) && !bf2.Y(eb2Var.y0)) {
                final byte b12 = 1;
                pk7.u1(eb2Var.currentAccount).G0().a(-eb2Var.y0.id, new cqc(eb2Var) { // from class: sa2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b122 = b12;
                        eb2 eb2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b122) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    eb2Var3.O.getCheckBox().setIcon(tL_premium_boostsStatus.level < eb2Var3.getMessagesController().n4.j2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                eb2Var3.N0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                sd8 sd8Var2 = new sd8(eb2Var.currentAccount, -eb2Var.y0.id, eb2Var.getResourceProvider(), context3);
                eb2Var.N = sd8Var2;
                r1c.Q(sd8Var2, p0c.L0(true), r1c.M(i), r1c.M(p0c.c6));
                eb2Var.G.addView(eb2Var.N, n6f.o(-1, -2));
                final byte b13 = 22;
                eb2Var.N.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b13;
                        gu5 gu5Var = null;
                        byte b52 = 4;
                        eb2 eb2Var3 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle j32 = j47.j(9, "chatMode");
                                j32.putLong("chat_id", eb2Var3.x0);
                                j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                eb2Var3.presentFragment(new zv1(j32));
                                break;
                            case 1:
                                ab2 ab2Var = eb2Var3.S0;
                                long j42 = eb2Var3.D0;
                                if (!eb2Var3.s.g()) {
                                    TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                    if (Z1 == null) {
                                        TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                            if (chatFull32 != null) {
                                                TLRPC.Photo photo = chatFull32.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, eb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", eb2Var3.x0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ji2 ji2Var = new ji2(bundle);
                                ji2Var.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", eb2Var3.x0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ji2 ji2Var2 = new ji2(bundle2);
                                ji2Var2.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var2);
                                break;
                            case 4:
                                eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                break;
                            case 5:
                                eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                break;
                            case 6:
                                eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                break;
                            case 7:
                                eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", eb2Var3.D0);
                                eb2Var3.presentFragment(new fg1(bundle3));
                                break;
                            case 9:
                                eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                break;
                            case 10:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                break;
                            case 11:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                break;
                            case 12:
                                eb2Var3.n0();
                                break;
                            case 13:
                                s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                break;
                            case 14:
                                eb2Var3.i0();
                                break;
                            case 15:
                                eb2 eb2Var4 = this.b;
                                dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (bm.L1(eb2Var3)) {
                                    ck6 ck6Var = new ck6(4);
                                    ck6Var.m0 = -eb2Var3.x0;
                                    TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                    if (chatFull4 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                    eb2Var3.presentFragment(ck6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j5 = eb2Var3.x0;
                                gxb gxbVar72 = eb2Var3.I;
                                tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                tb2Var.Z = chatFull5;
                                if (chatFull5 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        tb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        tb2Var.d0(false);
                                    }
                                }
                                eb2Var3.presentFragment(tb2Var);
                                break;
                            case 18:
                                tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                tb2Var2.r0 = true;
                                eb2Var3.presentFragment(tb2Var2);
                                break;
                            case 19:
                                long j6 = eb2Var3.x0;
                                oc2 oc2Var = new oc2(null);
                                oc2Var.w = new ArrayList();
                                oc2Var.P = false;
                                oc2Var.Q = false;
                                oc2Var.F = j6;
                                TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                oc2Var.f = M02;
                                oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                oc2Var.h = eb2Var3.z0;
                                eb2Var3.presentFragment(oc2Var);
                                break;
                            case 20:
                                vt8 vt8Var = new vt8(eb2Var3.x0);
                                vt8Var.s = new xa2(eb2Var3, b52);
                                eb2Var3.presentFragment(vt8Var);
                                break;
                            case 21:
                                eb2Var3.f0();
                                break;
                            case 22:
                                bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                bj5Var.c = eb2Var3.N0;
                                bj5Var.m0 = eb2Var3;
                                eb2Var3.presentFragment(bj5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", eb2Var3.x0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                ji2 ji2Var3 = new ji2(bundle4);
                                ji2Var3.C0(eb2Var3.z0);
                                eb2Var3.presentFragment(ji2Var3);
                                break;
                            case 24:
                                or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                or6Var.m0(chatFull6, chatFull6.exported_invite);
                                eb2Var3.presentFragment(or6Var);
                                break;
                            default:
                                if (!bf2.V(eb2Var3.y0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", eb2Var3.x0);
                                    lf2 lf2Var = new lf2(bundle5);
                                    TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                    lf2Var.b = chatFull7;
                                    if (chatFull7 != null) {
                                        if (lf2Var.a == null) {
                                            lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                        }
                                        lf2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            lf2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            lf2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            lf2Var.w = (byte) 1;
                                        }
                                    }
                                    eb2Var3.presentFragment(lf2Var);
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (eb2Var.K0 || !eb2Var.y0.creator) {
                context2 = context;
            } else {
                gxb gxbVar14 = new gxb(23, null, context, false, true);
                context2 = context;
                eb2Var.S = gxbVar14;
                r1c.Q(gxbVar14, p0c.L0(true), r1c.M(i), r1c.M(p0c.c6));
                eb2Var.S.n(R.drawable.msg_topics, wi6.L0(2131752238), eb2Var.G0);
                eb2Var.S.getCheckBox().setIcon(eb2Var.H0 ? 0 : R.drawable.permission_locked);
                eb2Var.G.addView(eb2Var.S, n6f.c(-2.0f, -1));
                eb2Var.S.setOnClickListener(new cd1((Object) eb2Var, (Object) frameLayout, (byte) 16));
            }
            eb2Var.u0();
        } else {
            eb2Var = this;
            i = i9;
            context2 = context;
        }
        eb2Var.simpleActionBar.D();
        if (eb2Var.E0 != null || bf2.d(eb2Var.y0) || eb2Var.P != null) {
            eb2Var.a = eb2Var.simpleActionBar.C(1, wi6.L0(2131745536), null, null);
        }
        if (eb2Var.I == null && eb2Var.P == null && eb2Var.J == null && eb2Var.K == null && eb2Var.L == null && eb2Var.S == null) {
            i2 = -2;
            i3 = -1;
        } else {
            wxb wxbVar = new wxb(12, eb2Var.resourceProvider, context2);
            eb2Var.R = wxbVar;
            if (eb2Var.S != null) {
                wxbVar.setText(wi6.L0(2131750539));
            } else {
                wxbVar.setFixedSize(12);
            }
            i2 = -2;
            i3 = -1;
            u1Var.addView(eb2Var.R, n6f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        eb2Var.T = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(eb2Var.T, n6f.o(i3, i2));
        final byte b14 = 8;
        if (eb2Var.y0 != null) {
            gxb gxbVar15 = new gxb(context2);
            eb2Var.Z = gxbVar15;
            tx9 L0 = p0c.L0(false);
            int i12 = p0c.c6;
            r1c.Q(gxbVar15, L0, null, r1c.M(i12));
            gxb gxbVar16 = eb2Var.Z;
            if (!bf2.T(eb2Var.y0)) {
                TLRPC.Chat chat4 = eb2Var.y0;
                if (!chat4.creator && (!bf2.N(chat4) || !bf2.d(eb2Var.y0))) {
                    i5 = 8;
                    gxbVar16.setVisibility(i5);
                    final byte b15 = 23;
                    eb2Var.Z.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b15;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j42 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                    gxb gxbVar17 = new gxb(context2);
                    eb2Var.X = gxbVar17;
                    r1c.Q(gxbVar17, p0c.L0(false), null, r1c.M(i12));
                    final byte b16 = 24;
                    eb2Var.X.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b16;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j42 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                    gxb gxbVar18 = new gxb(context2);
                    eb2Var.Q = gxbVar18;
                    r1c.Q(gxbVar18, p0c.L0(false), null, r1c.M(i12));
                    final byte b17 = 25;
                    eb2Var.Q.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b17;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j42 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (bf2.y(28, eb2Var.y0)) {
                        z3 = false;
                    } else {
                        gxb gxbVar19 = new gxb(context2);
                        eb2Var.g0 = gxbVar19;
                        z3 = false;
                        r1c.Q(gxbVar19, p0c.L0(false), null, r1c.M(i12));
                        gxb gxbVar20 = eb2Var.g0;
                        final boolean z9 = false ? 1 : 0;
                        gxbVar20.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = z9;
                                gu5 gu5Var = null;
                                byte b52 = 4;
                                eb2 eb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle j32 = j47.j(9, "chatMode");
                                        j32.putLong("chat_id", eb2Var3.x0);
                                        j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                        eb2Var3.presentFragment(new zv1(j32));
                                        break;
                                    case 1:
                                        ab2 ab2Var = eb2Var3.S0;
                                        long j42 = eb2Var3.D0;
                                        if (!eb2Var3.s.g()) {
                                            TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                            if (Z1 == null) {
                                                TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                    if (chatFull32 != null) {
                                                        TLRPC.Photo photo = chatFull32.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var3.x0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var3.x0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 4:
                                        eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                        break;
                                    case 5:
                                        eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                        break;
                                    case 6:
                                        eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                        break;
                                    case 7:
                                        eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var3.D0);
                                        eb2Var3.presentFragment(new fg1(bundle3));
                                        break;
                                    case 9:
                                        eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                        break;
                                    case 10:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                        break;
                                    case 11:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                        break;
                                    case 12:
                                        eb2Var3.n0();
                                        break;
                                    case 13:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                        break;
                                    case 14:
                                        eb2Var3.i0();
                                        break;
                                    case 15:
                                        eb2 eb2Var4 = this.b;
                                        dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (bm.L1(eb2Var3)) {
                                            ck6 ck6Var = new ck6(4);
                                            ck6Var.m0 = -eb2Var3.x0;
                                            TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                            if (chatFull4 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                            eb2Var3.presentFragment(ck6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j5 = eb2Var3.x0;
                                        gxb gxbVar72 = eb2Var3.I;
                                        tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                        tb2Var.Z = chatFull5;
                                        if (chatFull5 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var3.presentFragment(tb2Var);
                                        break;
                                    case 18:
                                        tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                        tb2Var2.r0 = true;
                                        eb2Var3.presentFragment(tb2Var2);
                                        break;
                                    case 19:
                                        long j6 = eb2Var3.x0;
                                        oc2 oc2Var = new oc2(null);
                                        oc2Var.w = new ArrayList();
                                        oc2Var.P = false;
                                        oc2Var.Q = false;
                                        oc2Var.F = j6;
                                        TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        oc2Var.f = M02;
                                        oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                        oc2Var.h = eb2Var3.z0;
                                        eb2Var3.presentFragment(oc2Var);
                                        break;
                                    case 20:
                                        vt8 vt8Var = new vt8(eb2Var3.x0);
                                        vt8Var.s = new xa2(eb2Var3, b52);
                                        eb2Var3.presentFragment(vt8Var);
                                        break;
                                    case 21:
                                        eb2Var3.f0();
                                        break;
                                    case 22:
                                        bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                        bj5Var.c = eb2Var3.N0;
                                        bj5Var.m0 = eb2Var3;
                                        eb2Var3.presentFragment(bj5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var3.x0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 24:
                                        or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                        TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                        or6Var.m0(chatFull6, chatFull6.exported_invite);
                                        eb2Var3.presentFragment(or6Var);
                                        break;
                                    default:
                                        if (!bf2.V(eb2Var3.y0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var3.x0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                            lf2Var.b = chatFull7;
                                            if (chatFull7 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                            break;
                                        }
                                }
                            }
                        });
                        eb2Var.d0();
                    }
                    gxb gxbVar21 = new gxb(context2);
                    eb2Var.Y = gxbVar21;
                    r1c.Q(gxbVar21, p0c.L0(z3), null, r1c.M(i12));
                    final byte b18 = 2;
                    eb2Var.Y.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b18;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j42 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                    gxb gxbVar22 = new gxb(context2);
                    eb2Var.V = gxbVar22;
                    r1c.Q(gxbVar22, p0c.L0(z3), null, r1c.M(i12));
                    final byte b19 = 3;
                    eb2Var.V.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b19;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j42 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!bf2.V(eb2Var.y0)) {
                        gxb gxbVar23 = new gxb(context2);
                        eb2Var.W = gxbVar23;
                        r1c.Q(gxbVar23, p0c.L0(false), null, r1c.M(i12));
                        final byte b20 = 4;
                        eb2Var.W.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b20;
                                gu5 gu5Var = null;
                                byte b52 = 4;
                                eb2 eb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle j32 = j47.j(9, "chatMode");
                                        j32.putLong("chat_id", eb2Var3.x0);
                                        j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                        eb2Var3.presentFragment(new zv1(j32));
                                        break;
                                    case 1:
                                        ab2 ab2Var = eb2Var3.S0;
                                        long j42 = eb2Var3.D0;
                                        if (!eb2Var3.s.g()) {
                                            TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                            if (Z1 == null) {
                                                TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                    if (chatFull32 != null) {
                                                        TLRPC.Photo photo = chatFull32.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var3.x0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var3.x0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 4:
                                        eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                        break;
                                    case 5:
                                        eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                        break;
                                    case 6:
                                        eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                        break;
                                    case 7:
                                        eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var3.D0);
                                        eb2Var3.presentFragment(new fg1(bundle3));
                                        break;
                                    case 9:
                                        eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                        break;
                                    case 10:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                        break;
                                    case 11:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                        break;
                                    case 12:
                                        eb2Var3.n0();
                                        break;
                                    case 13:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                        break;
                                    case 14:
                                        eb2Var3.i0();
                                        break;
                                    case 15:
                                        eb2 eb2Var4 = this.b;
                                        dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (bm.L1(eb2Var3)) {
                                            ck6 ck6Var = new ck6(4);
                                            ck6Var.m0 = -eb2Var3.x0;
                                            TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                            if (chatFull4 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                            eb2Var3.presentFragment(ck6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j5 = eb2Var3.x0;
                                        gxb gxbVar72 = eb2Var3.I;
                                        tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                        tb2Var.Z = chatFull5;
                                        if (chatFull5 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var3.presentFragment(tb2Var);
                                        break;
                                    case 18:
                                        tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                        tb2Var2.r0 = true;
                                        eb2Var3.presentFragment(tb2Var2);
                                        break;
                                    case 19:
                                        long j6 = eb2Var3.x0;
                                        oc2 oc2Var = new oc2(null);
                                        oc2Var.w = new ArrayList();
                                        oc2Var.P = false;
                                        oc2Var.Q = false;
                                        oc2Var.F = j6;
                                        TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        oc2Var.f = M02;
                                        oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                        oc2Var.h = eb2Var3.z0;
                                        eb2Var3.presentFragment(oc2Var);
                                        break;
                                    case 20:
                                        vt8 vt8Var = new vt8(eb2Var3.x0);
                                        vt8Var.s = new xa2(eb2Var3, b52);
                                        eb2Var3.presentFragment(vt8Var);
                                        break;
                                    case 21:
                                        eb2Var3.f0();
                                        break;
                                    case 22:
                                        bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                        bj5Var.c = eb2Var3.N0;
                                        bj5Var.m0 = eb2Var3;
                                        eb2Var3.presentFragment(bj5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var3.x0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 24:
                                        or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                        TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                        or6Var.m0(chatFull6, chatFull6.exported_invite);
                                        eb2Var3.presentFragment(or6Var);
                                        break;
                                    default:
                                        if (!bf2.V(eb2Var3.y0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var3.x0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                            lf2Var.b = chatFull7;
                                            if (chatFull7 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    gxb gxbVar24 = new gxb(context2);
                    eb2Var.b0 = gxbVar24;
                    gxbVar24.o(R.drawable.menu_feature_premium, b0(wi6.L0(2131752440)), false);
                    r1c.Q(eb2Var.b0, p0c.L0(false), null, r1c.M(i12));
                    final byte b21 = 5;
                    eb2Var.b0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                        public final /* synthetic */ eb2 b;

                        {
                            this.b = eb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b21;
                            gu5 gu5Var = null;
                            byte b52 = 4;
                            eb2 eb2Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle j32 = j47.j(9, "chatMode");
                                    j32.putLong("chat_id", eb2Var3.x0);
                                    j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                    eb2Var3.presentFragment(new zv1(j32));
                                    break;
                                case 1:
                                    ab2 ab2Var = eb2Var3.S0;
                                    long j42 = eb2Var3.D0;
                                    if (!eb2Var3.s.g()) {
                                        TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                        if (Z1 == null) {
                                            TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                if (chatFull32 != null) {
                                                    TLRPC.Photo photo = chatFull32.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, eb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", eb2Var3.x0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ji2 ji2Var = new ji2(bundle);
                                    ji2Var.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", eb2Var3.x0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ji2 ji2Var2 = new ji2(bundle2);
                                    ji2Var2.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var2);
                                    break;
                                case 4:
                                    eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                    break;
                                case 5:
                                    eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                    break;
                                case 6:
                                    eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                    break;
                                case 7:
                                    eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", eb2Var3.D0);
                                    eb2Var3.presentFragment(new fg1(bundle3));
                                    break;
                                case 9:
                                    eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                    break;
                                case 10:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                    break;
                                case 11:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                    break;
                                case 12:
                                    eb2Var3.n0();
                                    break;
                                case 13:
                                    s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                    break;
                                case 14:
                                    eb2Var3.i0();
                                    break;
                                case 15:
                                    eb2 eb2Var4 = this.b;
                                    dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (bm.L1(eb2Var3)) {
                                        ck6 ck6Var = new ck6(4);
                                        ck6Var.m0 = -eb2Var3.x0;
                                        TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                        if (chatFull4 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                        eb2Var3.presentFragment(ck6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j5 = eb2Var3.x0;
                                    gxb gxbVar72 = eb2Var3.I;
                                    tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                    tb2Var.Z = chatFull5;
                                    if (chatFull5 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            tb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            tb2Var.d0(false);
                                        }
                                    }
                                    eb2Var3.presentFragment(tb2Var);
                                    break;
                                case 18:
                                    tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                    tb2Var2.r0 = true;
                                    eb2Var3.presentFragment(tb2Var2);
                                    break;
                                case 19:
                                    long j6 = eb2Var3.x0;
                                    oc2 oc2Var = new oc2(null);
                                    oc2Var.w = new ArrayList();
                                    oc2Var.P = false;
                                    oc2Var.Q = false;
                                    oc2Var.F = j6;
                                    TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                    oc2Var.f = M02;
                                    oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                    oc2Var.h = eb2Var3.z0;
                                    eb2Var3.presentFragment(oc2Var);
                                    break;
                                case 20:
                                    vt8 vt8Var = new vt8(eb2Var3.x0);
                                    vt8Var.s = new xa2(eb2Var3, b52);
                                    eb2Var3.presentFragment(vt8Var);
                                    break;
                                case 21:
                                    eb2Var3.f0();
                                    break;
                                case 22:
                                    bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                    bj5Var.c = eb2Var3.N0;
                                    bj5Var.m0 = eb2Var3;
                                    eb2Var3.presentFragment(bj5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", eb2Var3.x0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                    ji2 ji2Var3 = new ji2(bundle4);
                                    ji2Var3.C0(eb2Var3.z0);
                                    eb2Var3.presentFragment(ji2Var3);
                                    break;
                                case 24:
                                    or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                    TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                    or6Var.m0(chatFull6, chatFull6.exported_invite);
                                    eb2Var3.presentFragment(or6Var);
                                    break;
                                default:
                                    if (!bf2.V(eb2Var3.y0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", eb2Var3.x0);
                                        lf2 lf2Var = new lf2(bundle5);
                                        TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                        lf2Var.b = chatFull7;
                                        if (chatFull7 != null) {
                                            if (lf2Var.a == null) {
                                                lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                            }
                                            lf2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                lf2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                lf2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                lf2Var.w = (byte) 1;
                                            }
                                        }
                                        eb2Var3.presentFragment(lf2Var);
                                        break;
                                    } else {
                                        eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                        break;
                                    }
                            }
                        }
                    });
                    eb2Var.b0.setVisibility(8);
                    if (!bf2.T(eb2Var.y0) || eb2Var.y0.gigagroup) {
                        gxb gxbVar25 = new gxb(context2);
                        eb2Var.a0 = gxbVar25;
                        gxbVar25.o(R.drawable.msg_log, wi6.L0(2131751035), false);
                        r1c.Q(eb2Var.a0, p0c.L0(false), null, r1c.M(i12));
                        final byte b22 = 6;
                        eb2Var.a0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b22;
                                gu5 gu5Var = null;
                                byte b52 = 4;
                                eb2 eb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle j32 = j47.j(9, "chatMode");
                                        j32.putLong("chat_id", eb2Var3.x0);
                                        j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                        eb2Var3.presentFragment(new zv1(j32));
                                        break;
                                    case 1:
                                        ab2 ab2Var = eb2Var3.S0;
                                        long j42 = eb2Var3.D0;
                                        if (!eb2Var3.s.g()) {
                                            TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                            if (Z1 == null) {
                                                TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                    if (chatFull32 != null) {
                                                        TLRPC.Photo photo = chatFull32.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var3.x0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var3.x0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 4:
                                        eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                        break;
                                    case 5:
                                        eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                        break;
                                    case 6:
                                        eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                        break;
                                    case 7:
                                        eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var3.D0);
                                        eb2Var3.presentFragment(new fg1(bundle3));
                                        break;
                                    case 9:
                                        eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                        break;
                                    case 10:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                        break;
                                    case 11:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                        break;
                                    case 12:
                                        eb2Var3.n0();
                                        break;
                                    case 13:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                        break;
                                    case 14:
                                        eb2Var3.i0();
                                        break;
                                    case 15:
                                        eb2 eb2Var4 = this.b;
                                        dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (bm.L1(eb2Var3)) {
                                            ck6 ck6Var = new ck6(4);
                                            ck6Var.m0 = -eb2Var3.x0;
                                            TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                            if (chatFull4 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                            eb2Var3.presentFragment(ck6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j5 = eb2Var3.x0;
                                        gxb gxbVar72 = eb2Var3.I;
                                        tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                        tb2Var.Z = chatFull5;
                                        if (chatFull5 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var3.presentFragment(tb2Var);
                                        break;
                                    case 18:
                                        tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                        tb2Var2.r0 = true;
                                        eb2Var3.presentFragment(tb2Var2);
                                        break;
                                    case 19:
                                        long j6 = eb2Var3.x0;
                                        oc2 oc2Var = new oc2(null);
                                        oc2Var.w = new ArrayList();
                                        oc2Var.P = false;
                                        oc2Var.Q = false;
                                        oc2Var.F = j6;
                                        TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        oc2Var.f = M02;
                                        oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                        oc2Var.h = eb2Var3.z0;
                                        eb2Var3.presentFragment(oc2Var);
                                        break;
                                    case 20:
                                        vt8 vt8Var = new vt8(eb2Var3.x0);
                                        vt8Var.s = new xa2(eb2Var3, b52);
                                        eb2Var3.presentFragment(vt8Var);
                                        break;
                                    case 21:
                                        eb2Var3.f0();
                                        break;
                                    case 22:
                                        bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                        bj5Var.c = eb2Var3.N0;
                                        bj5Var.m0 = eb2Var3;
                                        eb2Var3.presentFragment(bj5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var3.x0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 24:
                                        or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                        TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                        or6Var.m0(chatFull6, chatFull6.exported_invite);
                                        eb2Var3.presentFragment(or6Var);
                                        break;
                                    default:
                                        if (!bf2.V(eb2Var3.y0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var3.x0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                            lf2Var.b = chatFull7;
                                            if (chatFull7 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (bf2.R(eb2Var.y0)) {
                        gxb gxbVar26 = new gxb(context2);
                        eb2Var.c0 = gxbVar26;
                        gxbVar26.o(R.drawable.msg_stats, wi6.L0(2131744372), true);
                        r1c.Q(eb2Var.c0, p0c.L0(false), null, r1c.M(i12));
                        final byte b23 = 7;
                        eb2Var.c0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                            public final /* synthetic */ eb2 b;

                            {
                                this.b = eb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b23;
                                gu5 gu5Var = null;
                                byte b52 = 4;
                                eb2 eb2Var3 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle j32 = j47.j(9, "chatMode");
                                        j32.putLong("chat_id", eb2Var3.x0);
                                        j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                                        eb2Var3.presentFragment(new zv1(j32));
                                        break;
                                    case 1:
                                        ab2 ab2Var = eb2Var3.S0;
                                        long j42 = eb2Var3.D0;
                                        if (!eb2Var3.s.g()) {
                                            TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                            if (Z1 == null) {
                                                TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                                    if (chatFull32 != null) {
                                                        TLRPC.Photo photo = chatFull32.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, eb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", eb2Var3.x0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ji2 ji2Var = new ji2(bundle);
                                        ji2Var.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", eb2Var3.x0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ji2 ji2Var2 = new ji2(bundle2);
                                        ji2Var2.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var2);
                                        break;
                                    case 4:
                                        eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                                        break;
                                    case 5:
                                        eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                                        break;
                                    case 6:
                                        eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                                        break;
                                    case 7:
                                        eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", eb2Var3.D0);
                                        eb2Var3.presentFragment(new fg1(bundle3));
                                        break;
                                    case 9:
                                        eb2Var3.presentFragment(new fc(eb2Var3.D0));
                                        break;
                                    case 10:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                                        break;
                                    case 11:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                                        break;
                                    case 12:
                                        eb2Var3.n0();
                                        break;
                                    case 13:
                                        s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                                        break;
                                    case 14:
                                        eb2Var3.i0();
                                        break;
                                    case 15:
                                        eb2 eb2Var4 = this.b;
                                        dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (bm.L1(eb2Var3)) {
                                            ck6 ck6Var = new ck6(4);
                                            ck6Var.m0 = -eb2Var3.x0;
                                            TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                            if (chatFull4 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                            eb2Var3.presentFragment(ck6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j5 = eb2Var3.x0;
                                        gxb gxbVar72 = eb2Var3.I;
                                        tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                                        tb2Var.Z = chatFull5;
                                        if (chatFull5 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                tb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                tb2Var.d0(false);
                                            }
                                        }
                                        eb2Var3.presentFragment(tb2Var);
                                        break;
                                    case 18:
                                        tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                                        tb2Var2.r0 = true;
                                        eb2Var3.presentFragment(tb2Var2);
                                        break;
                                    case 19:
                                        long j6 = eb2Var3.x0;
                                        oc2 oc2Var = new oc2(null);
                                        oc2Var.w = new ArrayList();
                                        oc2Var.P = false;
                                        oc2Var.Q = false;
                                        oc2Var.F = j6;
                                        TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                                        oc2Var.f = M02;
                                        oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                                        oc2Var.h = eb2Var3.z0;
                                        eb2Var3.presentFragment(oc2Var);
                                        break;
                                    case 20:
                                        vt8 vt8Var = new vt8(eb2Var3.x0);
                                        vt8Var.s = new xa2(eb2Var3, b52);
                                        eb2Var3.presentFragment(vt8Var);
                                        break;
                                    case 21:
                                        eb2Var3.f0();
                                        break;
                                    case 22:
                                        bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                                        bj5Var.c = eb2Var3.N0;
                                        bj5Var.m0 = eb2Var3;
                                        eb2Var3.presentFragment(bj5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", eb2Var3.x0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                                        ji2 ji2Var3 = new ji2(bundle4);
                                        ji2Var3.C0(eb2Var3.z0);
                                        eb2Var3.presentFragment(ji2Var3);
                                        break;
                                    case 24:
                                        or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                                        TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                                        or6Var.m0(chatFull6, chatFull6.exported_invite);
                                        eb2Var3.presentFragment(or6Var);
                                        break;
                                    default:
                                        if (!bf2.V(eb2Var3.y0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", eb2Var3.x0);
                                            lf2 lf2Var = new lf2(bundle5);
                                            TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                            lf2Var.b = chatFull7;
                                            if (chatFull7 != null) {
                                                if (lf2Var.a == null) {
                                                    lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                                }
                                                lf2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    lf2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    lf2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    lf2Var.w = (byte) 1;
                                                }
                                            }
                                            eb2Var3.presentFragment(lf2Var);
                                            break;
                                        } else {
                                            eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    eb2Var.T.addView(eb2Var.Q, n6f.o(-1, -2));
                    gxbVar = eb2Var.g0;
                    if (gxbVar != null) {
                        eb2Var.T.addView(gxbVar, n6f.o(-1, -2));
                    }
                    if (!eb2Var.K0 && !eb2Var.y0.gigagroup) {
                        eb2Var.T.addView(eb2Var.Z, n6f.o(-1, -2));
                    }
                    if (!eb2Var.K0) {
                        eb2Var.T.addView(eb2Var.X, n6f.o(-1, -2));
                    }
                    eb2Var.T.addView(eb2Var.Y, n6f.o(-1, -2));
                    eb2Var.T.addView(eb2Var.V, n6f.o(-1, -2));
                    gxbVar2 = eb2Var.W;
                    if (gxbVar2 != null && (chatFull = eb2Var.z0) != null && chatFull.requests_pending > 0) {
                        eb2Var.T.addView(gxbVar2, n6f.o(-1, -2));
                    }
                    if (eb2Var.K0) {
                        eb2Var.T.addView(eb2Var.X, n6f.o(-1, -2));
                    }
                    if (!eb2Var.K0 || eb2Var.y0.gigagroup) {
                        i6 = -2;
                        i7 = -1;
                        eb2Var.T.addView(eb2Var.Z, n6f.o(-1, -2));
                    } else {
                        i6 = -2;
                        i7 = -1;
                    }
                    gxbVar3 = eb2Var.c0;
                    if (gxbVar3 != null) {
                        eb2Var.T.addView(gxbVar3, n6f.o(i7, i6));
                    }
                    gxbVar4 = eb2Var.a0;
                    if (gxbVar4 != null) {
                        eb2Var.T.addView(gxbVar4, n6f.o(i7, i6));
                    }
                    gxbVar5 = eb2Var.b0;
                    if (gxbVar5 != null) {
                        eb2Var.T.addView(gxbVar5, n6f.o(i7, i6));
                    }
                    if (eb2Var.b0 != null && eb2Var.getMessagesController().n4.R2.f() && bf2.V(eb2Var.y0)) {
                        eb2Var.b0.setVisibility(0);
                    }
                    gxbVar6 = eb2Var.a0;
                    if (gxbVar6 != null) {
                        gxb gxbVar27 = eb2Var.b0;
                        gxbVar6.setNeedDivider(gxbVar27 != null && gxbVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            gxbVar16.setVisibility(i5);
            final byte b152 = 23;
            eb2Var.Z.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b152;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            gxb gxbVar172 = new gxb(context2);
            eb2Var.X = gxbVar172;
            r1c.Q(gxbVar172, p0c.L0(false), null, r1c.M(i12));
            final byte b162 = 24;
            eb2Var.X.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b162;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            gxb gxbVar182 = new gxb(context2);
            eb2Var.Q = gxbVar182;
            r1c.Q(gxbVar182, p0c.L0(false), null, r1c.M(i12));
            final byte b172 = 25;
            eb2Var.Q.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b172;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            if (bf2.y(28, eb2Var.y0)) {
            }
            gxb gxbVar212 = new gxb(context2);
            eb2Var.Y = gxbVar212;
            r1c.Q(gxbVar212, p0c.L0(z3), null, r1c.M(i12));
            final byte b182 = 2;
            eb2Var.Y.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b182;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            gxb gxbVar222 = new gxb(context2);
            eb2Var.V = gxbVar222;
            r1c.Q(gxbVar222, p0c.L0(z3), null, r1c.M(i12));
            final byte b192 = 3;
            eb2Var.V.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b192;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            if (!bf2.V(eb2Var.y0)) {
            }
            gxb gxbVar242 = new gxb(context2);
            eb2Var.b0 = gxbVar242;
            gxbVar242.o(R.drawable.menu_feature_premium, b0(wi6.L0(2131752440)), false);
            r1c.Q(eb2Var.b0, p0c.L0(false), null, r1c.M(i12));
            final byte b212 = 5;
            eb2Var.b0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b212;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            eb2Var.b0.setVisibility(8);
            if (!bf2.T(eb2Var.y0)) {
            }
            gxb gxbVar252 = new gxb(context2);
            eb2Var.a0 = gxbVar252;
            gxbVar252.o(R.drawable.msg_log, wi6.L0(2131751035), false);
            r1c.Q(eb2Var.a0, p0c.L0(false), null, r1c.M(i12));
            final byte b222 = 6;
            eb2Var.a0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b222;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            if (bf2.R(eb2Var.y0)) {
            }
            eb2Var.T.addView(eb2Var.Q, n6f.o(-1, -2));
            gxbVar = eb2Var.g0;
            if (gxbVar != null) {
            }
            if (!eb2Var.K0) {
                eb2Var.T.addView(eb2Var.Z, n6f.o(-1, -2));
            }
            if (!eb2Var.K0) {
            }
            eb2Var.T.addView(eb2Var.Y, n6f.o(-1, -2));
            eb2Var.T.addView(eb2Var.V, n6f.o(-1, -2));
            gxbVar2 = eb2Var.W;
            if (gxbVar2 != null) {
                eb2Var.T.addView(gxbVar2, n6f.o(-1, -2));
            }
            if (eb2Var.K0) {
            }
            if (eb2Var.K0) {
            }
            i6 = -2;
            i7 = -1;
            eb2Var.T.addView(eb2Var.Z, n6f.o(-1, -2));
            gxbVar3 = eb2Var.c0;
            if (gxbVar3 != null) {
            }
            gxbVar4 = eb2Var.a0;
            if (gxbVar4 != null) {
            }
            gxbVar5 = eb2Var.b0;
            if (gxbVar5 != null) {
            }
            if (eb2Var.b0 != null) {
                eb2Var.b0.setVisibility(0);
            }
            gxbVar6 = eb2Var.a0;
            if (gxbVar6 != null) {
            }
        }
        if (eb2Var.E0 != null) {
            gxb gxbVar28 = new gxb(context2);
            eb2Var.m0 = gxbVar28;
            tx9 L02 = p0c.L0(false);
            int i13 = p0c.c6;
            r1c.Q(gxbVar28, L02, null, r1c.M(i13));
            eb2Var.m0.setPrioritizeTitleOverValue(true);
            eb2Var.T.addView(eb2Var.m0, n6f.o(-1, -2));
            eb2Var.m0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b14;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            eb2Var.x0();
            gxb gxbVar29 = new gxb(context2);
            eb2Var.p0 = gxbVar29;
            r1c.Q(gxbVar29, p0c.L0(false), null, r1c.M(i13));
            eb2Var.p0.s(b0(wi6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            eb2Var.T.addView(eb2Var.p0, n6f.o(-1, -2));
            final byte b24 = 9;
            eb2Var.p0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b24;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            eb2Var.p0.h(45, eb2Var.F0 == null, false);
            TLRPC.UserFull userFull = eb2Var.F0;
            if (userFull != null) {
                gxb gxbVar30 = eb2Var.p0;
                if (userFull.starref_program == null) {
                    format = wi6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                gxbVar30.w(format, z2);
            }
            if (!eb2Var.getMessagesController().n4.Q2.f()) {
                eb2Var.p0.setVisibility(8);
            }
            gxb gxbVar31 = new gxb(context2);
            eb2Var.q0 = gxbVar31;
            r1c.Q(gxbVar31, p0c.L0(false), null, r1c.M(i13));
            eb2Var.q0.o(R.drawable.msg_log, wi6.L0(2131753079), true);
            eb2Var.T.addView(eb2Var.q0, n6f.o(-1, -2));
            final byte b25 = 10;
            eb2Var.q0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b25;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            gxb gxbVar32 = new gxb(context2);
            eb2Var.r0 = gxbVar32;
            r1c.Q(gxbVar32, p0c.L0(false), null, r1c.M(i13));
            eb2Var.r0.o(R.drawable.msg_media, wi6.L0(2131753080), true);
            eb2Var.T.addView(eb2Var.r0, n6f.o(-1, -2));
            final byte b26 = 11;
            eb2Var.r0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b26;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            gxb gxbVar33 = new gxb(context2);
            eb2Var.s0 = gxbVar33;
            r1c.Q(gxbVar33, p0c.L0(false), null, r1c.M(i13));
            eb2Var.s0.o(R.drawable.msg_bot, wi6.L0(2131753088), true);
            eb2Var.T.addView(eb2Var.s0, n6f.o(-1, -2));
            final byte b27 = 13;
            eb2Var.s0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b27;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
        }
        TLRPC.Chat chat5 = eb2Var.y0;
        final byte b28 = 14;
        if (chat5 != null) {
            if (!bf2.N(chat5)) {
                eb2Var.T.setVisibility(8);
                eb2Var.H.setVisibility(8);
            }
            u1Var.addView(new aoa(context2), n6f.o(-1, -2));
        } else if (eb2Var.E0 != null) {
            eb2Var.t0 = new wxb(12, eb2Var.resourceProvider, context2);
            String L03 = wi6.L0(2131753030);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new db2((byte) 0), indexOf, indexOf + 10, 33);
            }
            eb2Var.t0.setText(valueOf);
            u1Var.addView(eb2Var.t0, n6f.o(-1, -2));
            gxb gxbVar34 = new gxb(context2);
            eb2Var.v0 = gxbVar34;
            tx9 L04 = p0c.L0(true);
            n1c M = r1c.M(i);
            int i14 = p0c.c6;
            r1c.Q(gxbVar34, L04, M, r1c.M(i14));
            eb2Var.v0.o(R.drawable.menu_factcheck, wi6.L0(2131752904), false);
            gxb gxbVar35 = eb2Var.v0;
            int i15 = p0c.k6;
            gxbVar35.g(i15, i15);
            u1Var.addView(eb2Var.v0, n6f.o(-1, -2));
            eb2Var.v0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b28;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j5 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j5, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j6 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j6;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j6));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            wxb wxbVar2 = new wxb(12, eb2Var.resourceProvider, context2);
            eb2Var.u0 = wxbVar2;
            wxbVar2.setFixedSize(12);
            u1Var.addView(eb2Var.u0, n6f.o(-1, -2));
            gxb gxbVar36 = eb2Var.v0;
            TLRPC.UserFull userFull2 = eb2Var.F0;
            gxbVar36.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            wxb wxbVar3 = eb2Var.u0;
            TLRPC.UserFull userFull3 = eb2Var.F0;
            wxbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = eb2Var.E0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                eb2Var.U = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(eb2Var.U, n6f.o(-1, -2));
                jm5 jm5Var = new jm5(context2);
                jm5Var.setText(wi6.L0(2131753099));
                eb2Var.U.addView(jm5Var, n6f.o(-1, -2));
                gxb gxbVar37 = new gxb(context2);
                eb2Var.n0 = gxbVar37;
                r1c.Q(gxbVar37, p0c.L0(false), null, r1c.M(i14));
                eb2Var.n0.setPrioritizeTitleOverValue(true);
                eb2Var.U.addView(eb2Var.n0, n6f.o(-1, -2));
                final pu0 g = pu0.g(eb2Var.currentAccount);
                final byte b29 = 0;
                eb2Var.n0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ta2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b30 = b29;
                        pu0 pu0Var = g;
                        eb2 eb2Var3 = this.b;
                        switch (b30) {
                            case 0:
                                long j5 = eb2Var3.D0;
                                if (pu0Var.h(j5, false) != null) {
                                    eb2Var3.presentFragment(new fu0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = eb2Var3.D0;
                                if (pu0Var.h(j6, false) != null) {
                                    eb2Var3.presentFragment(new fu0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d, 0));
                        } else {
                            i4 = i14;
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            charSequence = "";
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            eb2Var.n0.s(wi6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i14;
                    charSequence = "";
                    eb2Var.n0.s(wi6.L0(2131753097), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new fi6(bm.M(30.0f), eb2Var.n0.c), 0, spannableStringBuilder2.length(), 33);
                    eb2Var.n0.s(wi6.L0(2131753097), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i14;
                    charSequence = "";
                }
                eb2Var.n0.setVisibility(g.b(j3) ? 0 : 8);
                gxb gxbVar38 = new gxb(context2);
                eb2Var.o0 = gxbVar38;
                r1c.Q(gxbVar38, p0c.L0(false), null, r1c.M(i4));
                final byte b30 = 1;
                eb2Var.o0.setPrioritizeTitleOverValue(true);
                eb2Var.U.addView(eb2Var.o0, n6f.o(-1, -2));
                eb2Var.o0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ta2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b302 = b30;
                        pu0 pu0Var = g;
                        eb2 eb2Var3 = this.b;
                        switch (b302) {
                            case 0:
                                long j5 = eb2Var3.D0;
                                if (pu0Var.h(j5, false) != null) {
                                    eb2Var3.presentFragment(new fu0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = eb2Var3.D0;
                                if (pu0Var.h(j6, false) != null) {
                                    eb2Var3.presentFragment(new fu0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    gxb gxbVar39 = eb2Var.o0;
                    String L05 = wi6.L0(2131753098);
                    if (g.c(j3).amount <= 0) {
                        c1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        c1 = fbb.c1(false, TextUtils.concat("XTR", fbb.J0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    gxbVar39.s(L05, c1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new fi6(bm.M(30.0f), eb2Var.o0.c), 0, spannableStringBuilder3.length(), 33);
                    eb2Var.o0.s(wi6.L0(2131753098), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                eb2Var.o0.setVisibility(g.a(j3) ? 0 : 8);
                wxb wxbVar4 = new wxb(12, eb2Var.getResourceProvider(), context2);
                wxbVar4.setFixedSize(12);
                wxbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(wxbVar4, n6f.o(-1, 12));
                eb2Var.U.setVisibility((eb2Var.o0.getVisibility() == 0 || eb2Var.n0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat6 = eb2Var.y0;
        if ((chat6 == null || !chat6.creator) && !((user = eb2Var.E0) != null && user.bot && user.bot_can_edit)) {
            eb2Var2 = eb2Var;
        } else {
            if (chat6 != null) {
                j = chat6.linked_community_id;
                j2 = -chat6.id;
            } else {
                TLRPC.User user3 = eb2Var.E0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j2;
            final long j6 = j;
            final boolean z10 = eb2Var.E0 != null;
            if (j6 != 0) {
                iq2 iq2Var = new iq2(context2, eb2Var.resourceProvider);
                eb2Var.i0 = iq2Var;
                iq2Var.a(eb2Var.currentAccount, eb2Var.getMessagesController().M0(Long.valueOf(j6)));
                iq2 iq2Var2 = eb2Var.i0;
                final byte b31 = 0;
                tx9 L06 = p0c.L0(false);
                int i17 = p0c.c6;
                r1c.Q(iq2Var2, L06, null, r1c.M(i17));
                eb2Var.i0.setOnClickListener(new View.OnClickListener(eb2Var) { // from class: ua2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b31) {
                            case 0:
                                eb2 eb2Var3 = this.b;
                                pk7 messagesController = eb2Var3.getMessagesController();
                                long j7 = j6;
                                if (!bf2.N(messagesController.M0(Long.valueOf(j7)))) {
                                    eb2Var3.showDialog(new gr2(eb2Var3, j7, null, null));
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new gq2(j47.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new zp2(j47.k(j6, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(eb2Var.i0, n6f.o(-1, -2));
                gxb gxbVar40 = new gxb(context2);
                eb2Var.k0 = gxbVar40;
                gxbVar40.o(R.drawable.outline_community_remove_24, wi6.L0(z10 ? 2131751840 : eb2Var.K0 ? 2131751839 : 2131751838), false);
                gxb gxbVar41 = eb2Var.k0;
                int i18 = p0c.j7;
                gxbVar41.g(i18, i18);
                r1c.Q(eb2Var.k0, p0c.L0(false), null, r1c.M(i17));
                eb2Var2 = eb2Var;
                eb2Var.k0.setOnClickListener(new View.OnClickListener() { // from class: va2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M0 = wi6.M0(2131751871, null);
                        eb2 eb2Var3 = eb2.this;
                        dk.s0(eb2Var3, M0, wi6.M0(z10 ? 2131751873 : eb2Var3.K0 ? 2131751872 : 2131751870, null), wi6.M0(2131745913, null), true, new e40(eb2Var3, j5, j6, (byte) 2));
                    }
                });
                u1Var.addView(eb2Var2.k0, n6f.o(-1, -2));
                wxb wxbVar5 = new wxb(12, eb2Var2.getResourceProvider(), context2);
                eb2Var2.l0 = wxbVar5;
                wxbVar5.setFixedSize(14);
                eb2Var2.l0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(eb2Var2.l0, n6f.o(-1, 14));
            } else {
                eb2Var2 = eb2Var;
                gxb gxbVar42 = new gxb(context2);
                eb2Var2.h0 = gxbVar42;
                gxbVar42.g(p0c.p6, p0c.o6);
                r1c.V(eb2Var2.h0.getTextView(), p0c.Rl);
                r1c.Q(eb2Var2.h0, p0c.L0(false), null, r1c.M(p0c.c6));
                eb2Var2.h0.o(R.drawable.msg_groups, wi6.L0(z10 ? 2131751937 : eb2Var2.K0 ? 2131751935 : 2131751932), false);
                final byte b32 = 1;
                eb2Var2.h0.setOnClickListener(new View.OnClickListener(eb2Var2) { // from class: ua2
                    public final /* synthetic */ eb2 b;

                    {
                        this.b = eb2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b32) {
                            case 0:
                                eb2 eb2Var3 = this.b;
                                pk7 messagesController = eb2Var3.getMessagesController();
                                long j7 = j5;
                                if (!bf2.N(messagesController.M0(Long.valueOf(j7)))) {
                                    eb2Var3.showDialog(new gr2(eb2Var3, j7, null, null));
                                    break;
                                } else {
                                    eb2Var3.presentFragment(new gq2(j47.k(j7, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new zp2(j47.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                wxb wxbVar6 = new wxb(12, eb2Var2.resourceProvider, context2);
                eb2Var2.j0 = wxbVar6;
                wxbVar6.setText(wi6.L0(z10 ? 2131751936 : eb2Var2.K0 ? 2131751934 : 2131751931));
                u1Var.addView(eb2Var2.h0, n6f.o(-1, -2));
                u1Var.addView(eb2Var2.j0, n6f.o(-1, -2));
            }
        }
        TLRPC.Chat chat7 = eb2Var2.y0;
        if (chat7 != null && chat7.creator) {
            FrameLayout frameLayout3 = new FrameLayout(context2);
            eb2Var2.e0 = frameLayout3;
            u1Var.addView(frameLayout3, n6f.o(-1, -2));
            fzb fzbVar = new fzb(context2);
            eb2Var2.f0 = fzbVar;
            r1c.X(fzbVar.getTextView(), p0c.j7, null);
            r1c.Q(eb2Var2.f0, p0c.L0(false), null, r1c.M(p0c.c6));
            if (eb2Var2.E0 != null) {
                eb2Var2.f0.b(wi6.L0(2131751522), false);
            } else {
                boolean z11 = eb2Var2.K0;
                fzb fzbVar2 = eb2Var2.f0;
                if (z11) {
                    fzbVar2.b(wi6.L0(2131752387), false);
                } else {
                    fzbVar2.b(wi6.L0(2131751528), false);
                }
            }
            eb2Var2.e0.addView(eb2Var2.f0, n6f.c(-2.0f, -1));
            final byte b33 = 15;
            eb2Var2.f0.setOnClickListener(new View.OnClickListener(eb2Var2) { // from class: ra2
                public final /* synthetic */ eb2 b;

                {
                    this.b = eb2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b33;
                    gu5 gu5Var = null;
                    byte b52 = 4;
                    eb2 eb2Var3 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle j32 = j47.j(9, "chatMode");
                            j32.putLong("chat_id", eb2Var3.x0);
                            j32.putLong("welcome_messages_chat_id", eb2Var3.x0);
                            eb2Var3.presentFragment(new zv1(j32));
                            break;
                        case 1:
                            ab2 ab2Var = eb2Var3.S0;
                            long j42 = eb2Var3.D0;
                            if (!eb2Var3.s.g()) {
                                TLRPC.User Z1 = j42 == 0 ? null : eb2Var3.getMessagesController().Z1(Long.valueOf(j42));
                                if (Z1 == null) {
                                    TLRPC.Chat M0 = eb2Var3.getMessagesController().M0(Long.valueOf(eb2Var3.x0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull32 = eb2Var3.z0;
                                        if (chatFull32 != null) {
                                            TLRPC.Photo photo = chatFull32.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                gu5Var = gu5.j(eb2Var3.z0.chat_photo.video_sizes.get(0), eb2Var3.z0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, eb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = Z1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, Z1.photo.photo_big, null, null, null, null, null, 0, ab2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", eb2Var3.x0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ji2 ji2Var = new ji2(bundle);
                            ji2Var.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", eb2Var3.x0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ji2 ji2Var2 = new ji2(bundle2);
                            ji2Var2.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var2);
                            break;
                        case 4:
                            eb2Var3.presentFragment(new vv0(eb2Var3.x0));
                            break;
                        case 5:
                            eb2Var3.presentFragment(new wh1(-eb2Var3.x0));
                            break;
                        case 6:
                            eb2Var3.presentFragment(new fh1(eb2Var3.y0));
                            break;
                        case 7:
                            eb2Var3.presentFragment(pdb.e0(eb2Var3.y0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", eb2Var3.D0);
                            eb2Var3.presentFragment(new fg1(bundle3));
                            break;
                        case 9:
                            eb2Var3.presentFragment(new fc(eb2Var3.D0));
                            break;
                        case 10:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-intro");
                            break;
                        case 11:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0) + "-commands");
                            break;
                        case 12:
                            eb2Var3.n0();
                            break;
                        case 13:
                            s11.u(view.getContext(), "https://t.me/BotFather?start=" + eb2.e0(eb2Var3.E0));
                            break;
                        case 14:
                            eb2Var3.i0();
                            break;
                        case 15:
                            eb2 eb2Var4 = this.b;
                            dk.r(eb2Var4, false, eb2Var4.y0, null, false, true, true, false, new xa2(eb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (bm.L1(eb2Var3)) {
                                ck6 ck6Var = new ck6(4);
                                ck6Var.m0 = -eb2Var3.x0;
                                TLRPC.ChatFull chatFull4 = eb2Var3.z0;
                                if (chatFull4 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull4.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        ck6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                ck6Var.M0 = new xa2(eb2Var3, (byte) 7);
                                eb2Var3.presentFragment(ck6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j52 = eb2Var3.x0;
                            gxb gxbVar72 = eb2Var3.I;
                            tb2 tb2Var = new tb2(j52, gxbVar72 != null && gxbVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull5 = eb2Var3.z0;
                            tb2Var.Z = chatFull5;
                            if (chatFull5 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull5.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    tb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    tb2Var.d0(false);
                                }
                            }
                            eb2Var3.presentFragment(tb2Var);
                            break;
                        case 18:
                            tb2 tb2Var2 = new tb2(eb2Var3.x0, false);
                            tb2Var2.r0 = true;
                            eb2Var3.presentFragment(tb2Var2);
                            break;
                        case 19:
                            long j62 = eb2Var3.x0;
                            oc2 oc2Var = new oc2(null);
                            oc2Var.w = new ArrayList();
                            oc2Var.P = false;
                            oc2Var.Q = false;
                            oc2Var.F = j62;
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(j62));
                            oc2Var.f = M02;
                            oc2Var.s = bf2.T(M02) && !oc2Var.f.megagroup;
                            oc2Var.h = eb2Var3.z0;
                            eb2Var3.presentFragment(oc2Var);
                            break;
                        case 20:
                            vt8 vt8Var = new vt8(eb2Var3.x0);
                            vt8Var.s = new xa2(eb2Var3, b52);
                            eb2Var3.presentFragment(vt8Var);
                            break;
                        case 21:
                            eb2Var3.f0();
                            break;
                        case 22:
                            bj5 bj5Var = new bj5(-eb2Var3.y0.id);
                            bj5Var.c = eb2Var3.N0;
                            bj5Var.m0 = eb2Var3;
                            eb2Var3.presentFragment(bj5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", eb2Var3.x0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(eb2Var3.K0 || eb2Var3.y0.gigagroup) || bf2.Y(eb2Var3.y0)) ? 3 : 0);
                            ji2 ji2Var3 = new ji2(bundle4);
                            ji2Var3.C0(eb2Var3.z0);
                            eb2Var3.presentFragment(ji2Var3);
                            break;
                        case 24:
                            or6 or6Var = new or6(eb2Var3.x0, 0, 0L);
                            TLRPC.ChatFull chatFull6 = eb2Var3.z0;
                            or6Var.m0(chatFull6, chatFull6.exported_invite);
                            eb2Var3.presentFragment(or6Var);
                            break;
                        default:
                            if (!bf2.V(eb2Var3.y0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", eb2Var3.x0);
                                lf2 lf2Var = new lf2(bundle5);
                                TLRPC.ChatFull chatFull7 = eb2Var3.z0;
                                lf2Var.b = chatFull7;
                                if (chatFull7 != null) {
                                    if (lf2Var.a == null) {
                                        lf2Var.a = lf2Var.getMessagesController().M0(Long.valueOf(lf2Var.c));
                                    }
                                    lf2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull7.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        lf2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        lf2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                lf2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        lf2Var.w = (byte) 1;
                                    }
                                }
                                eb2Var3.presentFragment(lf2Var);
                                break;
                            } else {
                                eb2Var3.presentFragment(new qa2(eb2Var3.x0, eb2Var3.z0));
                                break;
                            }
                    }
                }
            });
            u1Var.addView(new aoa(context2), n6f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        eb2Var2.c = undoView;
        nz0Var.addView(undoView, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        nx3 nx3Var6 = eb2Var2.w;
        TLRPC.User user4 = eb2Var2.E0;
        nx3Var6.setText(sy3.l(user4 != null ? yx2.p(user4) : eb2Var2.y0.title, eb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        nx3 nx3Var7 = eb2Var2.w;
        nx3Var7.setSelection(nx3Var7.p());
        TLRPC.ChatFull chatFull4 = eb2Var2.z0;
        if (chatFull4 != null) {
            eb2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = eb2Var2.F0;
            if (userFull4 != null) {
                eb2Var2.F.setText(userFull4.about);
            }
        }
        eb2Var2.q0();
        eb2Var2.v0(true, false);
        return eb2Var2.fragmentView;
    }

    @Override // uu5
    public final boolean d() {
        return true;
    }

    public final void d0() {
        String str;
        if (this.g0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.x0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            fc7 fc7Var = (fc7) o40.h(1, arrayList);
            str = !TextUtils.isEmpty(fc7Var.z) ? fc7Var.z.toString() : !TextUtils.isEmpty(fc7Var.v) ? fc7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.z0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = wi6.M0(2131742266, null);
        }
        this.g0.u(wi6.M0(2131742272, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.y0.participants_count) >= getMessagesController().n4.D1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // tw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        gxb gxbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = xw7.V;
        boolean z2 = true;
        long j = this.D0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.x0) {
                if (this.z0 == null && (editTextBoldCursor = this.F) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.z0 == null;
                this.z0 = chatFull;
                d0();
                if (j != 0) {
                    this.H0 = false;
                } else {
                    if (!this.G0) {
                        TLRPC.ChatFull chatFull2 = this.z0;
                    }
                    TLRPC.ChatFull chatFull3 = this.z0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.H0 = z;
                        gxbVar = this.S;
                        if (gxbVar != null) {
                            gxbVar.getCheckBox().setIcon(this.H0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.H0 = z;
                    gxbVar = this.S;
                    if (gxbVar != null) {
                    }
                }
                if (bf2.T(this.y0) && !this.z0.hidden_prehistory) {
                    z2 = false;
                }
                this.L0 = z2;
                v0(false, false);
                if (z3) {
                    m0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.z5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.x0 == longValue) {
                this.G0 = booleanValue;
                this.I0 = booleanValue2;
                if (objArr.length > 3) {
                    this.J0 = ((Boolean) objArr[3]).booleanValue();
                }
                gxb gxbVar2 = this.S;
                if (gxbVar2 != null) {
                    gxbVar2.setChecked(this.G0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = pk7.w5;
            if ((intValue & 2) != 0) {
                q0();
            }
            if ((intValue & 1) != 0) {
                x0();
                return;
            }
            return;
        }
        if (i == xw7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.x0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.A0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.B0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.C0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            tr5 tr5Var = this.parentLayout;
            if (tr5Var == null || tr5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == xw7.f5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.x0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.z0 = N0;
                if (N0 != null) {
                    this.M0 = N0.available_reactions;
                }
                y0(true);
                return;
            }
            return;
        }
        if (i != xw7.I3) {
            if (i == xw7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    s0(getMessagesController().a2(j));
                    return;
                }
                return;
            } else {
                if (i == xw7.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == xw7.A1 && (-this.x0) == ((Long) objArr[0]).longValue()) {
                    tr5 tr5Var2 = this.parentLayout;
                    if (tr5Var2 == null || tr5Var2.getLastFragment() != this) {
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
            if (this.o0 != null) {
                pu0 g = pu0.g(this.currentAccount);
                this.o0.setVisibility(g.a(j) ? 0 : 8);
                this.o0.w(fbb.c1(false, TextUtils.concat("XTR", fbb.I0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                gxb gxbVar3 = this.m0;
                if (gxbVar3 != null) {
                    gxbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.U.setVisibility((this.o0.getVisibility() == 0 || this.n0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.n0 != null) {
                pu0 g2 = pu0.g(this.currentAccount);
                this.n0.setVisibility(g2.b(j) ? 0 : 8);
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
                this.n0.w(spannableStringBuilder, true);
                gxb gxbVar4 = this.m0;
                if (gxbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    gxbVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.U;
                if (this.o0.getVisibility() != 0 && this.n0.getVisibility() != 0) {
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
        fj1 fj1Var = new fj1(-this.y0.id);
        fj1Var.m0 = this;
        presentFragment(fj1Var);
        pk7.u1(this.currentAccount).a4.edit().putInt("boostingappearance", pk7.u1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, fi1 fi1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        qb6 qb6Var = new qb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        qb6Var.n1(fi1Var);
        qb6Var.m1(tL_premium_boostsStatus, true);
        qb6Var.o1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            qb6Var.H2 = new dz1(this, M0, (byte) 23);
        }
        showDialog(qb6Var);
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h9a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        bb2 bb2Var = this.d0;
        int i = p0c.c6;
        arrayList.add(new t1c(bb2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.d0, 4, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.o6));
        arrayList.add(new t1c(this.d0, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.p6));
        arrayList.add(new t1c(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        gxb gxbVar = this.W;
        if (gxbVar != null) {
            arrayList.add(new t1c(gxbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        arrayList.add(new t1c(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        LinearLayout linearLayout = this.E;
        int i2 = p0c.X5;
        arrayList.add(new t1c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.T, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.f0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.f0, 4, new Class[]{fzb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.Q, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        gxb gxbVar2 = this.M;
        if (gxbVar2 != null) {
            arrayList.add(new t1c(gxbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        gxb gxbVar3 = this.c0;
        if (gxbVar3 != null) {
            arrayList.add(new t1c(gxbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.H0) {
            TLRPC.ChatFull chatFull = this.z0;
            j41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? bm.W2(wi6.G(getMessagesController().n4.D1.f(), "ChannelTopicsForbidden", new Object[0])) : bm.W2(wi6.M0(2131752237, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.x0;
        g64 g64Var = new g64(null);
        g64Var.a = j;
        g64Var.setResourceProvider(this.resourceProvider);
        boolean z = this.G0;
        boolean z2 = this.I0;
        boolean z3 = this.J0;
        xp0 xp0Var = new xp0(this, view, (byte) 1);
        g64Var.c = z;
        g64Var.d = z2;
        g64Var.e = z3;
        g64Var.h = xp0Var;
        presentFragment(g64Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.F0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle j = ho4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        om3 om3Var = new om3(j);
        om3Var.setCurrentAccount(i);
        om3Var.E2 = new ag(om3Var, i, this.D0, botVerifierSettings);
        T.presentFragment(om3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        pk7.u1(this.currentAccount).a3(j, j2, true, false, new ka2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.Q0 = true;
        xw7 f = xw7.f(this.currentAccount);
        int i = pk7.w5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.w0 = null;
        long j = this.D0;
        if (j == 0) {
            pk7.u1(this.currentAccount).z(this.x0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.bot = getMessagesController().q1(j);
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new wa2(this, (byte) 2));
        }
        t0(false, true);
        vc0 vc0Var = this.e;
        Object obj = this.E0;
        if (obj == null) {
            obj = this.y0;
        }
        vc0Var.n(null, null, this.r, obj);
        this.T0.I(0);
        this.d0.e.d();
    }

    public final void m0() {
        TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
        tLMethod_messages_getExportedChatInvites.peer = getMessagesController().l1(-this.x0);
        tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().s1(getUserConfig().f());
        tLMethod_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new wa2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.w0 != null, new ya2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.T0.I(0);
        this.T0.L(43);
        this.d0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nx3 nx3Var = this.w;
        if (nx3Var == null || !nx3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        nx3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().n4.D1.f()) goto L44;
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
        long j = this.x0;
        long j2 = this.D0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User Z1 = j2 == 0 ? null : getMessagesController().Z1(Long.valueOf(j2));
            this.E0 = Z1;
            if (Z1 == null) {
                TLRPC.User j0 = en7.a0(this.currentAccount).j0(j2);
                this.E0 = j0;
                if (j0 != null) {
                    getMessagesController().l4(this.E0, true, false);
                    if (this.F0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList O0 = en7.a0(this.currentAccount).O0(hashSet);
                        if (!O0.isEmpty()) {
                            this.F0 = (TLRPC.UserFull) O0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.y0;
            ad0 ad0Var = this.r;
            if (chat == null) {
            }
            vu5 vu5Var = this.s;
            vu5Var.a = this;
            vu5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, xw7.A1);
            getNotificationCenter().b(this, xw7.d1);
            if (this.z0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0));
        this.y0 = M0;
        if (M0 == null) {
            TLRPC.Chat Q = en7.a0(this.currentAccount).Q(this.x0);
            this.y0 = Q;
            if (Q != null) {
                getMessagesController().d4(this.y0, true);
                if (this.z0 == null) {
                    TLRPC.ChatFull H0 = en7.a0(this.currentAccount).H0(this.x0, bf2.T(this.y0), new CountDownLatch(1), false, false, 0);
                    this.z0 = H0;
                }
            }
            return false;
        }
        chat = this.y0;
        ad0 ad0Var2 = this.r;
        if (chat == null) {
            this.A0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.y0.banned_rights);
            this.C0 = TLRPC.TL_chatBannedRights.clone(this.y0.default_banned_rights);
            ad0Var2.j(5L, this.y0.title, null, null);
            this.K0 = bf2.T(this.y0) && !this.y0.megagroup;
            TLRPC.Chat chat2 = this.y0;
            boolean z2 = chat2.forum;
            this.G0 = z2;
            this.I0 = chat2.forum_tabs;
            this.J0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.z0;
                }
                TLRPC.ChatFull chatFull2 = this.z0;
                if (chatFull2 != null) {
                }
                this.H0 = z;
                getNotificationCenter().b(this, xw7.V);
                getNotificationCenter().b(this, xw7.z5);
                getNotificationCenter().b(this, xw7.f5);
                getNotificationCenter().b(this, xw7.S3);
            }
            z = false;
            this.H0 = z;
            getNotificationCenter().b(this, xw7.V);
            getNotificationCenter().b(this, xw7.z5);
            getNotificationCenter().b(this, xw7.f5);
            getNotificationCenter().b(this, xw7.S3);
        } else {
            ad0Var2.j(5L, this.E0.first_name, null, null);
            this.K0 = false;
            this.G0 = false;
            this.I0 = false;
            this.J0 = false;
            this.H0 = false;
            getNotificationCenter().b(this, xw7.G0);
            if (this.E0.bot) {
                getNotificationCenter().b(this, xw7.I3);
            }
        }
        vu5 vu5Var2 = this.s;
        vu5Var2.a = this;
        vu5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.A1);
        getNotificationCenter().b(this, xw7.d1);
        if (this.z0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vu5 vu5Var = this.s;
        if (vu5Var != null) {
            vu5Var.c();
        }
        if (this.y0 != null) {
            getNotificationCenter().n(this, xw7.V);
            getNotificationCenter().n(this, xw7.z5);
            getNotificationCenter().n(this, xw7.f5);
            getNotificationCenter().n(this, xw7.S3);
        } else {
            getNotificationCenter().n(this, xw7.G0);
            if (this.E0.bot) {
                getNotificationCenter().n(this, xw7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.A1);
        getNotificationCenter().n(this, xw7.d1);
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.q();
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
        ArrayList arrayList = this.R0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qm) obj).n(null);
        }
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.u();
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
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.v();
            this.w.getEditText().requestFocus();
        }
        u0();
        bm.Z2(getParentActivity(), this.classGuid);
        v0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                r1c.l(editTextBoldCursor, 30, p0c.A6, null);
            }
            vc0 vc0Var = this.e;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0() {
        nx3 nx3Var;
        String str;
        String str2;
        if (this.P0 || (nx3Var = this.w) == null) {
            return;
        }
        if (nx3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            bm.D3(this.w);
            return;
        }
        this.P0 = true;
        String str3 = "";
        if (this.E0 != null) {
            TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = new TLMethod_bots_setBotInfo();
            tLMethod_bots_setBotInfo.bot = getMessagesController().s1(this.E0);
            tLMethod_bots_setBotInfo.lang_code = "";
            if (!this.E0.first_name.equals(this.w.getText().toString())) {
                tLMethod_bots_setBotInfo.name = this.w.getText().toString();
            }
            TLRPC.UserFull userFull = this.F0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                tLMethod_bots_setBotInfo.about = this.F.getText().toString();
            }
            this.b = new de(3, null, getParentActivity());
            this.b.setOnCancelListener(new lu0(this, getConnectionsManager().sendRequest(tLMethod_bots_setBotInfo, new km(this, tLMethod_bots_setBotInfo, (byte) 20)), (byte) 4));
            this.b.show();
            return;
        }
        byte b = 6;
        if (!bf2.T(this.y0) && (!this.L0 || this.G0)) {
            getMessagesController().R(getParentActivity(), this.x0, this, new xa2(this, b), null);
            return;
        }
        if (this.z0 != null && bf2.T(this.y0)) {
            TLRPC.ChatFull chatFull = this.z0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.L0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().s5(this.x0, this.L0);
            }
        }
        if (this.s.g()) {
            this.O0 = true;
            de deVar = new de(3, null, getParentActivity());
            this.b = deVar;
            deVar.setOnCancelListener(new ht0(this, b));
            this.b.show();
            return;
        }
        if (!this.y0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.x0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.z0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            pk7 messagesController = getMessagesController();
            long j = this.x0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.z0;
            messagesController.getClass();
            TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
            tLMethod_messages_editChatAbout.peer = messagesController.l1(-j);
            tLMethod_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new jd5(messagesController, chatFull3, obj, (byte) 23), 64);
        }
        boolean z3 = this.G0;
        TLRPC.Chat chat = this.y0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.I0 != chat.forum_tabs || this.J0 != chat.forum_sidebar) {
            boolean z5 = this.I0 != chat.forum_tabs;
            boolean z6 = this.J0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().r5(this.x0, this.G0, this.I0, this.J0);
            if (this.G0 && !this.I0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof zv1) && ((zv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.x0) {
                        ((ActionBarLayout) getParentLayout()).Z(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.x0);
                        tr5 parentLayout = getParentLayout();
                        HashSet hashSet = scc.s1;
                        ((ActionBarLayout) parentLayout).b(i, scc.G0(getMessagesController(), getMessagesStorage(), bundle));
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
        gu5 m;
        if (this.e == null || this.Q0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0));
        TLRPC.User Z1 = this.D0 == 0 ? null : getMessagesController().Z1(Long.valueOf(this.D0));
        if (M0 == null && Z1 == null) {
            return;
        }
        this.E0 = Z1;
        this.y0 = M0;
        if (Z1 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.w0 = fileLocation;
                m = gu5.m(this.currentAccount, 1, Z1);
                this.e.g(Z1, this.r);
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
                Z1 = M0;
                fileLocation = fileLocation2;
                this.w0 = fileLocation;
                m = gu5.m(this.currentAccount, 1, Z1);
                this.e.g(Z1, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.d0 != null) {
            if (z || this.s.g()) {
                this.d0.o(R.drawable.msg_addphoto, wi6.M0(2131752169, "ChatSetNewPhoto"), true);
            } else {
                this.d0.o(R.drawable.msg_addphoto, wi6.M0(2131752168, "ChatSetPhotoOrVideo"), true);
            }
            if (this.T0 == null) {
                this.T0 = new cd9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
            }
            this.d0.e.setTranslationX(-bm.M(8.0f));
            this.d0.e.setAnimation(this.T0);
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().s();
        }
        if (this.b0 != null && getMessagesController().n4.R2.f && bf2.V(this.y0)) {
            this.b0.setVisibility(0);
        }
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        qm m;
        this.z0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.y0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.x0));
                this.y0 = chat;
            }
            this.L0 = !bf2.T(chat) || this.z0.hidden_prehistory;
            this.M0 = this.z0.available_reactions;
            this.R0.clear();
            ArrayList arrayList = this.R0;
            TLRPC.Chat chat2 = this.y0;
            TLRPC.ChatFull chatFull2 = this.z0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && bf2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(znc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = qm.l(znc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? qm.m(znc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = uz6.e0(znc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(znc.t0, qm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.b0 != null && getMessagesController().n4.R2.f && bf2.V(this.y0)) {
                this.b0.setVisibility(0);
            }
        }
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        vu5 vu5Var = this.s;
        if (vu5Var != null) {
            vu5Var.f = bundle.getString("path");
        }
    }

    public final void s0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.F0 = userFull;
        if (userFull != null) {
            if (this.E0 == null) {
                long j = this.D0;
                this.E0 = j == 0 ? null : getMessagesController().Z1(Long.valueOf(j));
            }
            gxb gxbVar = this.p0;
            if (gxbVar != null) {
                gxbVar.h(45, this.F0 == null, true);
                TLRPC.UserFull userFull2 = this.F0;
                if (userFull2 != null) {
                    this.p0.w(userFull2.starref_program == null ? wi6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            gxb gxbVar2 = this.v0;
            if (gxbVar2 != null) {
                TLRPC.UserFull userFull3 = this.F0;
                gxbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            wxb wxbVar = this.u0;
            if (wxbVar != null) {
                TLRPC.UserFull userFull4 = this.F0;
                wxbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        vu5 vu5Var = this.s;
        if (vu5Var != null && (str = vu5Var.f) != null) {
            bundle.putString("path", str);
        }
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            String obj = nx3Var.getText().toString();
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
        this.h.addListener(new a8((byte) 15, (Object) this, z));
        this.h.start();
    }

    public final void u0() {
        gxb gxbVar;
        gxb gxbVar2;
        ie8 ie8Var;
        int u0;
        ArrayList<Integer> arrayList;
        sd8 sd8Var = this.N;
        if (sd8Var != null) {
            TLRPC.Chat chat = this.y0;
            gxb gxbVar3 = this.P;
            boolean z = (gxbVar3 != null && gxbVar3.getVisibility() == 0) || ((gxbVar = this.S) != null && gxbVar.getVisibility() == 0) || ((bf2.n0(this.y0) && bf2.N(this.y0)) || ((gxbVar2 = this.O) != null && gxbVar2.getVisibility() == 0));
            Paint paint = sd8Var.n;
            int i = sd8Var.a;
            k0c k0cVar = sd8Var.d;
            if (chat != null) {
                sd8Var.w = z;
                sd8Var.r = new dxb(sy3.m(chat.title, p0c.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                ie8 ie8Var2 = sd8Var.x;
                if (ie8Var2 != null) {
                    ie8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = ie8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    ie8Var = new ie8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    sd8Var.x = ie8Var;
                } else {
                    if (bf2.I(chat) >= 0) {
                        ie8 c = ie8.c(i, bf2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        ie8Var = c;
                    } else {
                        ie8Var = null;
                    }
                    sd8Var.x = ie8Var;
                }
                if (ie8Var != null) {
                    ie8Var.e(sd8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    sd8Var.r.m(i4);
                    paint.setColor(p0c.p1(0.1f, i4));
                    ie8 ie8Var3 = new ie8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    ie8Var3.a = bm.M(11.0f);
                    ie8Var3.d();
                    sd8Var.y = ie8Var3;
                    ie8Var3.e(sd8Var);
                    return;
                }
                int F = bf2.F(chat);
                if (F < 7) {
                    int i5 = p0c.l8[F];
                    sd8Var.s = i5;
                    u0 = p0c.u0(i5, k0cVar);
                } else {
                    gk7 gk7Var = pk7.u1(znc.t0).H3;
                    fk7 d = gk7Var != null ? gk7Var.d(F) : null;
                    if (d != null) {
                        sd8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = p0c.l8[0];
                        sd8Var.s = i6;
                        u0 = p0c.u0(i6, k0cVar);
                    }
                }
                sd8Var.r.m(u0);
                paint.setColor(p0c.p1(0.1f, u0));
                ie8 a2 = ie8.a(i, F);
                a2.a = bm.M(11.0f);
                a2.d();
                sd8Var.y = a2;
                a2.e(sd8Var);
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
        gxb gxbVar;
        gxb gxbVar2;
        gxb gxbVar3;
        gxb gxbVar4;
        String str3;
        int i7;
        gxb gxbVar5;
        gxb gxbVar6;
        gxb gxbVar7;
        gxb gxbVar8;
        gxb gxbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.x0))) != null) {
            this.y0 = M02;
        }
        boolean t0 = bf2.t0(this.y0);
        wxb wxbVar = this.R;
        if (wxbVar != null) {
            wxbVar.setVisibility((this.J == null && this.K == null && ((gxbVar7 = this.L) == null || gxbVar7.getVisibility() != 0) && (((gxbVar8 = this.P) == null || gxbVar8.getVisibility() != 0) && ((gxbVar9 = this.I) == null || gxbVar9.getVisibility() != 0))) ? 8 : 0);
        }
        gxb gxbVar10 = this.a0;
        if (gxbVar10 != null) {
            gxbVar10.setVisibility(bf2.T(this.y0) ? 0 : 8);
        }
        gxb gxbVar11 = this.L;
        if (gxbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.z0;
            if (chatFull2 == null || (!this.K0 && chatFull2.linked_chat_id == 0)) {
                gxbVar11.setVisibility(8);
            } else {
                gxbVar11.setVisibility(0);
                if (this.z0.linked_chat_id == 0) {
                    this.L.u(wi6.M0(2131751345, "Discussion"), wi6.M0(2131751337, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.z0.linked_chat_id));
                    if (M03 == null) {
                        this.L.setVisibility(8);
                    } else if (this.K0) {
                        String K = bf2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        gxb gxbVar12 = this.L;
                        if (isEmpty) {
                            gxbVar12.u(wi6.M0(2131751345, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            gxbVar12.u(wi6.M0(2131751345, "Discussion"), o40.j("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = bf2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        gxb gxbVar13 = this.L;
                        if (isEmpty2) {
                            String M04 = wi6.M0(2131748552, "LinkedChannel");
                            String str4 = M03.title;
                            gxb gxbVar14 = this.S;
                            gxbVar13.u(M04, str4, false, R.drawable.msg_channel, gxbVar14 != null && gxbVar14.getVisibility() == 0);
                        } else {
                            String M05 = wi6.M0(2131748552, "LinkedChannel");
                            String j = o40.j("@", K2);
                            gxb gxbVar15 = this.S;
                            gxbVar13.u(M05, j, false, R.drawable.msg_channel, gxbVar15 != null && gxbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        gxb gxbVar16 = this.I;
        if (gxbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.z0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                gxbVar16.setVisibility(8);
            } else {
                gxbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.z0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                gxb gxbVar17 = this.I;
                if (z4) {
                    gxbVar17.q(wi6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    gxbVar17.q(wi6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.z0;
            if (chatFull4 == null || !(chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                boolean z5 = this.y0.noforwards;
                if (this.K0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743397;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743398;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743401;
                    }
                    M0 = wi6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743396;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743399;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743400;
                    }
                    M0 = wi6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.K0;
                gxb gxbVar18 = this.J;
                if (z6) {
                    String M06 = wi6.M0(2131752233, "ChannelType");
                    gxb gxbVar19 = this.P;
                    gxbVar18.u(M06, str5, false, R.drawable.msg_channel, (gxbVar19 != null && gxbVar19.getVisibility() == 0) || ((gxbVar3 = this.L) != null && gxbVar3.getVisibility() == 0) || ((gxbVar4 = this.S) != null && gxbVar4.getVisibility() == 0));
                } else {
                    String M07 = wi6.M0(2131749064, "GroupType");
                    gxb gxbVar20 = this.P;
                    gxbVar18.u(M07, str5, false, R.drawable.msg_groups, (gxbVar20 != null && gxbVar20.getVisibility() == 0) || ((gxbVar = this.L) != null && gxbVar.getVisibility() == 0) || ((gxbVar2 = this.S) != null && gxbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? wi6.M0(2131743406, "TypeLocationGroupEdit") : String.format(o40.l(new StringBuilder("https://"), getMessagesController().P2, "/%s"), bf2.K(this.y0, false));
                gxb gxbVar21 = this.J;
                String M09 = wi6.M0(2131743407, "TypeLocationGroup");
                gxb gxbVar22 = this.P;
                gxbVar21.u(M09, M08, false, R.drawable.msg_channel, (gxbVar22 != null && gxbVar22.getVisibility() == 0) || ((gxbVar5 = this.L) != null && gxbVar5.getVisibility() == 0) || ((gxbVar6 = this.S) != null && gxbVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.P != null) {
            if (!this.L0 || this.G0) {
                str = "ChatHistoryVisible";
                i5 = 2131752184;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752188;
            }
            this.P.u(wi6.M0(2131752185, "ChatHistoryShort"), wi6.M0(i5, str), z2, R.drawable.msg_discuss, this.S != null);
            this.P.setEnabled(!this.G0);
            boolean z7 = (this.G0 || t0 || ((chatFull = this.z0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.U0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.P.getAlpha() <= 0.0f && !z7) {
                this.P.setVisibility(8);
                u0();
            } else if (this.P.getVisibility() != 0 || this.P.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i8 = 0;
                boolean z8 = false;
                while (i8 < this.G.getChildCount()) {
                    LinearLayout linearLayout = this.G;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i8));
                    } else if (linearLayout.getChildAt(i8) == this.P) {
                        z8 = true;
                    }
                    i8++;
                    z8 = z8;
                }
                int i9 = 0;
                boolean z9 = false;
                while (i9 < this.x.getChildCount()) {
                    u1 u1Var = this.x;
                    if (z9) {
                        arrayList.add(u1Var.getChildAt(i9));
                    } else if (u1Var.getChildAt(i9) == this.G) {
                        z9 = true;
                    }
                    i9++;
                    z9 = z9;
                }
                if (this.P.getVisibility() != 0) {
                    this.P.setAlpha(0.0f);
                    this.P.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.P.setVisibility(0);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((View) arrayList.get(i10)).setTranslationY((1.0f - this.P.getAlpha()) * (-this.P.getHeight()));
                }
                gxb gxbVar23 = this.P;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(gxbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.U0 = ofFloat;
                    ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                    this.U0.addListener(new nx(this, z7, arrayList, b));
                    this.U0.setDuration(320L);
                    this.U0.setInterpolator(a73.h);
                    this.U0.start();
                } else {
                    gxbVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.P.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.P.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.P.setVisibility(z7 ? 0 : 8);
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ((View) arrayList.get(i11)).setTranslationY(0.0f);
                    }
                    this.U0 = null;
                }
            }
        }
        if (this.V != null) {
            if (this.z0 != null) {
                gxb gxbVar24 = this.W;
                if (gxbVar24 != null) {
                    if (gxbVar24.getParent() == null) {
                        i = 0;
                        this.T.addView(this.W, this.T.indexOfChild(this.V) + 1, n6f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.W.setVisibility(this.z0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.K0 || bf2.Y(this.y0)) {
                    boolean T = bf2.T(this.y0);
                    gxb gxbVar25 = this.V;
                    if (T) {
                        CharSequence M010 = wi6.M0(2131752340, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.z0.participants_count);
                        gxbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = wi6.M0(2131752340, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.z0.participants.participants.size());
                        gxbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.W.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.y0;
                    if (!chat.gigagroup || bf2.Y(chat)) {
                        int i12 = this.G0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.y0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i13 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i13++;
                            }
                            i2 = ji2.p0(tL_chatBannedRights) + i13;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.y0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.G0 && !tL_chatBannedRights2.manage_topics) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i2++;
                            }
                            i3 = i12;
                        } else {
                            i2 = i12;
                            i3 = i2;
                        }
                        gxb gxbVar26 = this.Z;
                        String M012 = wi6.M0(2131752294, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        gxbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        gxb gxbVar27 = this.Z;
                        CharSequence M013 = wi6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull5 = this.z0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        gxb gxbVar28 = this.a0;
                        gxbVar27.u(M013, format, false, R.drawable.msg_user_remove, (gxbVar28 == null || gxbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    gxb gxbVar29 = this.W;
                    if (gxbVar29 != null) {
                        CharSequence M014 = wi6.M0(2131748304, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.z0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        gxb gxbVar30 = this.a0;
                        gxbVar29.u(M014, format2, false, R.drawable.msg_requests, (gxbVar30 == null || gxbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    gxb gxbVar31 = this.V;
                    String M015 = wi6.M0(2131752246, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.z0.participants_count);
                    gxbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    gxb gxbVar32 = this.Z;
                    CharSequence M016 = wi6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull6 = this.z0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    gxb gxbVar33 = this.a0;
                    gxbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (gxbVar33 == null || gxbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                gxb gxbVar34 = this.Y;
                String M017 = wi6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = bf2.T(this.y0);
                TLRPC.ChatFull chatFull7 = this.z0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i14 = i;
                    int i15 = i14;
                    while (i14 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.z0.participants.participants.get(i14);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i15++;
                        }
                        i14++;
                    }
                    i4 = i15;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                gxbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.K0 || bf2.Y(this.y0)) {
                    gxb gxbVar35 = this.V;
                    String M018 = wi6.M0(2131752340, "ChannelMembers");
                    gxb gxbVar36 = this.a0;
                    gxbVar35.o(R.drawable.msg_groups, M018, gxbVar36 != null && gxbVar36.getVisibility() == 0);
                    boolean z10 = this.y0.gigagroup;
                    gxb gxbVar37 = this.Z;
                    if (z10) {
                        String M019 = wi6.M0(2131752421, null);
                        gxb gxbVar38 = this.a0;
                        gxbVar37.o(R.drawable.msg_chats_remove, M019, gxbVar38 != null && gxbVar38.getVisibility() == 0);
                    } else {
                        gxbVar37.o(R.drawable.msg_permissions, wi6.M0(2131752294, null), true);
                    }
                } else {
                    this.V.o(R.drawable.msg_groups, wi6.M0(2131752246, "ChannelSubscribers"), true);
                    gxb gxbVar39 = this.Z;
                    String M020 = wi6.M0(2131752421, null);
                    gxb gxbVar40 = this.a0;
                    gxbVar39.o(R.drawable.msg_chats_remove, M020, gxbVar40 != null && gxbVar40.getVisibility() == 0);
                }
                this.Y.o(R.drawable.msg_admins, wi6.M0(2131752486, "ChannelAdministrators"), true);
            }
            this.Q.setVisibility(bf2.w(1, this.y0) ? i : 8);
            y0(z3);
            if (this.z0 == null || !bf2.y(3, this.y0) || (t0 && this.y0.creator)) {
                this.X.setVisibility(8);
            } else {
                int i16 = this.z0.invitesCount;
                gxb gxbVar41 = this.X;
                if (i16 > 0) {
                    gxbVar41.u(wi6.M0(2131748812, "InviteLinks"), Integer.toString(this.z0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    gxbVar41.u(wi6.M0(2131748812, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.M != null) {
            z0(null);
        }
    }

    public final void w0(boolean z) {
        om3 om3Var;
        fl3 fl3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof zv1) {
                    zv1 zv1Var = (zv1) fragmentStack.get(i);
                    if (zv1Var.getArguments().getLong("chat_id") == this.x0) {
                        ((ActionBarLayout) getParentLayout()).b0(zv1Var, false);
                        zv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, zv1Var)) {
                            xw7.e().j(zv1Var.ka);
                        }
                        if (z && !this.I0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.x0);
                            ((ActionBarLayout) getParentLayout()).b(i, new scc(bundle));
                            i++;
                        }
                    }
                } else if (z && this.I0 && (fragmentStack.get(i) instanceof scc)) {
                    scc sccVar = (scc) fragmentStack.get(i);
                    if (sccVar.f() != null && sccVar.f().id == this.x0) {
                        ((ActionBarLayout) getParentLayout()).b0(sccVar, false);
                        i--;
                    }
                } else if (z && this.I0 && (fragmentStack.get(i) instanceof om3) && (om3Var = (om3) fragmentStack.get(i)) != null && (fl3Var = om3Var.H3) != null && fl3Var.c()) {
                    om3Var.H3.a();
                }
                i++;
            }
        }
    }

    @Override // uu5
    public final boolean x() {
        return false;
    }

    public final void x0() {
        if (this.m0 == null) {
            return;
        }
        if (this.E0.usernames.size() <= 1) {
            this.m0.u(wi6.M0(2131752980, null), "t.me/" + this.E0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<TLRPC.TL_username> arrayList = this.E0.usernames;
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
        this.m0.u(wi6.M0(2131752979, null), wi6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.E0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void y0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.x0);
        boolean V = bf2.V(this.y0);
        TLRPC.ChatReactions chatReactions = this.M0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = wi6.M0(2131745971, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.Q.u(wi6.M0(2131745979, null), str, z, R.drawable.msg_reactions2, true);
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
                str2 = i2 == 0 ? wi6.M0(2131745971, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? wi6.M0(2131745971, null) : wi6.a0(null, null, 2131745976, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = wi6.M0(2131745978, null);
        }
        str = str2;
        this.Q.u(wi6.M0(2131745979, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void z0(Long l) {
        TLRPC.Chat chat = this.y0;
        if (chat == null || this.M == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.M.u(wi6.M0(2131746688, null), wi6.M0(2131746678, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.y0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.M.u(wi6.M0(2131746688, null), fbb.c1(false, wi6.a0(null, null, 2131746662, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // uu5
    public final void T() {
    }
}
