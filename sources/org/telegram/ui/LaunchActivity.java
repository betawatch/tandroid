package org.telegram.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.app.PictureInPictureUiState;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.StrictMode;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_getTheme;
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.tlgen.TLMethod_account_resolveBusinessChatLink;
import org.telegram.tlgen.TLMethod_channels_getChannels;
import org.telegram.tlgen.TLMethod_channels_getFullChannel;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_chatlists_checkChatlistInvite;
import org.telegram.tlgen.TLMethod_contacts_importContactToken;
import org.telegram.tlgen.TLMethod_contacts_importNoPaidMessagesToken;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_help_getDeepLinkInfo;
import org.telegram.tlgen.TLMethod_langpack_getLanguage;
import org.telegram.tlgen.TLMethod_langpack_getStrings;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImport;
import org.telegram.tlgen.TLMethod_messages_getAttachMenuBot;
import org.telegram.tlgen.TLMethod_messages_getBotApp;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;
import org.telegram.tlgen.TLMethod_messages_getForumTopicsByID;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getStarGiftAuctionState;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
import org.telegram.tlgen.TLMethod_stories_getAlbums;
import org.telegram.tlgen.TLMethod_stories_getPeerStories;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class LaunchActivity extends pj0 implements zw5, r28, yp3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static zu P1;
    public static LaunchActivity Q1;
    public c11 A0;
    public ef A1;
    public zx3 B0;
    public ef B1;
    public cf8 C0;
    public boolean C1;
    public long D1;
    public q3c E0;
    public int[] E1;
    public sn0 F0;
    public ValueAnimator F1;
    public myb G1;
    public ef H0;
    public int H1;
    public View I0;
    public ef J0;
    public boolean K0;
    public HashMap L0;
    public HashMap M0;
    public Intent N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public String S0;
    public String T0;
    public boolean U;
    public TLRPC.TL_wallPaper U0;
    public String V;
    public c7c V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public ef Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public ema b1;
    public String c0;
    public x04 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public ba4 h1;
    public vl i1;
    public fod j1;
    public mg5 k0;
    public boolean k1;
    public ArrayList l0;
    public r05 l1;
    public ArrayList m0;
    public cf6 m1;
    public String n0;
    public df6 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public eac q0;
    public b71 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public qqa s1;
    public ActionBarLayout t0;
    public qqa t1;
    public ActionBarLayout u0;
    public ef6 v0;
    public le6 v1;
    public FrameLayout w0;
    public fj2 w1;
    public yb1 x0;
    public boolean x1;
    public ff6 y0;
    public ViewGroup y1;
    public af6 z0;
    public final y98 z1;
    public final ArrayList T = new ArrayList();
    public final ArrayList h0 = new ArrayList();
    public final ArrayList i0 = new ArrayList();
    public final ArrayList j0 = new ArrayList();
    public final ArrayList D0 = new ArrayList();
    public final ArrayList G0 = new ArrayList();
    public boolean Z0 = false;
    public final ArrayList d1 = new ArrayList();
    public final SparseIntArray e1 = new SparseIntArray();
    public int f1 = 5934;
    public final ye6 g1 = new ye6();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new y98(this);
        this.H1 = 0;
    }

    public static void D0(k5 k5Var, eq3 eq3Var, CharSequence charSequence, long j, qh7 qh7Var, long j2, boolean z, int i, int i2) {
        swa swaVar;
        swa swaVar2;
        int i3 = k5Var.a;
        boolean z2 = eq3Var == null || (swaVar2 = eq3Var.L2) == null || swaVar2.n;
        TLRPC.WebPage webPage = null;
        if (z2 && eq3Var != null && (swaVar = eq3Var.L2) != null) {
            webPage = swaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (webPage2 == null && z2) {
            epa.Z(k5Var, charSequence, j, j2, z, i, i2);
            return;
        }
        CharSequence G = epa.G(charSequence);
        if (G == null || G.length() == 0) {
            return;
        }
        CharSequence[] charSequenceArr = {G};
        epa.B(i3).q0(cpa.b(charSequenceArr[0].toString(), j, qh7Var, qh7Var, webPage2, z2, i57.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, TLRPC.TL_attachMenuBot tL_attachMenuBot, String str, boolean z) {
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = tL_attachMenuBot.bot_id;
            amd b = amd.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
                TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(tL_attachMenuBot.bot_id));
                String I12 = b2 == null ? null : cq7.w1(i).I1(b2.restriction_reason);
                if (!TextUtils.isEmpty(I12)) {
                    cq7.w1(i);
                    cq7.l5(I12, R);
                    return;
                }
                rz0 rz0Var = new rz0(launchActivity, R.getResourceProvider());
                rz0Var.F0 = false;
                rz0Var.B(z);
                rz0Var.p0 = launchActivity;
                rz0Var.x(R, b);
                rz0Var.show();
            }
        }
    }

    public static void L() {
        ArrayList<vi0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            r94 v = T.getParentLayout() instanceof ActionBarLayout ? ((ActionBarLayout) T.getParentLayout()).v() : null;
            if (v != null && (arrayList = v.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    v.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<vi0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = rz0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((rz0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((rz0) obj).m(true);
            }
        }
    }

    public static org.telegram.ui.ActionBar.e N() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.r();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((ActionBarLayout) ((dx5) y50.g(1, N1.T))).r();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return ((ActionBarLayout) N1.O()).r();
    }

    public static org.telegram.ui.ActionBar.e R() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getLastFragment();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((dx5) y50.g(1, N1.T)).getLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getLastFragment();
    }

    public static org.telegram.ui.ActionBar.e T() {
        ActionBarLayout actionBarLayout;
        BubbleActivity bubbleActivity = BubbleActivity.e0;
        if (bubbleActivity != null && (actionBarLayout = bubbleActivity.W) != null) {
            return actionBarLayout.getSafeLastFragment();
        }
        LaunchActivity launchActivity = N1;
        if (launchActivity != null && !launchActivity.T.isEmpty()) {
            return ((dx5) y50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getSafeLastFragment();
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        return str2 == null ? uo6.M0(i, str) : str2;
    }

    public static int V(Uri uri) {
        String query = uri.getPathSegments().contains(MediaStreamTrack.VIDEO_TRACK_KIND) ? uri.getQuery() : uri.getQueryParameter("t") != null ? uri.getQueryParameter("t") : null;
        if (TextUtils.isEmpty(query)) {
            return -1;
        }
        Pattern pattern = O1;
        if (pattern == null) {
            pattern = Pattern.compile("^\\??(?:(\\d+)[dD])?(?:(\\d+)h)?(?:(\\d+)[mM])?(?:(\\d+)[sS])?$");
            O1 = pattern;
        }
        try {
            Matcher matcher = pattern.matcher(query);
            if (matcher.matches()) {
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                String group3 = matcher.group(3);
                String group4 = matcher.group(4);
                return ((TextUtils.isEmpty(group) ? 0 : Integer.parseInt(group)) * 86400) + ((TextUtils.isEmpty(group2) ? 0 : Integer.parseInt(group2)) * 3600) + ((TextUtils.isEmpty(group3) ? 0 : Integer.parseInt(group3)) * 60) + (TextUtils.isEmpty(group4) ? 0 : Integer.parseInt(group4));
            }
        } catch (Throwable unused) {
        }
        try {
            return Integer.parseInt(query);
        } catch (Throwable unused2) {
            if (!query.contains(":")) {
                return -1;
            }
            String[] split = query.split(":");
            String str = split.length - 1 < 0 ? "0" : split[split.length - 1];
            String str2 = split.length - 2 < 0 ? "0" : split[split.length - 2];
            try {
                return (Integer.parseInt(split.length - 4 >= 0 ? split[split.length - 4] : "0") * 86400) + (Integer.parseInt(split.length - 3 < 0 ? "0" : split[split.length - 3]) * 3600) + (Integer.parseInt(str2) * 60) + Integer.parseInt(str);
            } catch (Exception e) {
                rk4.g(e, true);
                return -1;
            }
        }
    }

    public static void Z(View view) {
        if (view.getLayerType() != 0) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Z(viewGroup.getChildAt(i));
            }
        }
    }

    public static void b0(float f, float f2, float f3) {
        View decorView;
        myb mybVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity == null || (decorView = launchActivity.getWindow().getDecorView()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ((mybVar = launchActivity.G1) == null || ((View) mybVar.a) != decorView)) {
            launchActivity.G1 = new myb(decorView);
        }
        myb mybVar2 = launchActivity.G1;
        if (mybVar2 != null) {
            View view = (View) mybVar2.a;
            ArrayList arrayList = mybVar2.b;
            if (arrayList.size() < 7) {
                float max = (Math.max(Math.max(hgf.a(0.0f, 0.0f, f, f2), hgf.a(view.getWidth(), 0.0f, f, f2)), Math.max(hgf.a(0.0f, view.getHeight(), f, f2), hgf.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (cn.p * 1200.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                lyb lybVar = new lyb(f, f2, f3);
                ofFloat.addUpdateListener(new snb(mybVar2, lybVar, (byte) 1));
                ofFloat.addListener(new fg8((Object) mybVar2, (Object) lybVar, (byte) 21));
                ofFloat.setInterpolator(k93.g);
                ofFloat.setDuration((long) (max * 1000.0f));
                arrayList.add(lybVar);
                mybVar2.i();
                ofFloat.start();
            }
        }
    }

    public static gf6 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new gf6(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = e41.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        kk0 e = kk0.e();
        String str = e.a;
        hk0 hk0Var = (str == null || (i = e.b) == 0) ? null : new hk0(str, i, e.c);
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        jn7 jn7Var = new jn7((Object) this, z3, (Object) hk0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        kk0.e().a(jn7Var, z);
    }

    public final int A0(final int i, final mc6 mc6Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        if (chat == null) {
            return 0;
        }
        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage = new TLMethod_messages_getDiscussionMessage();
        tLMethod_messages_getDiscussionMessage.peer = cq7.p1(chat);
        tLMethod_messages_getDiscussionMessage.msg_id = num2 != null ? num.intValue() : (int) l.longValue();
        return ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getDiscussionMessage, new RequestDelegate() { // from class: bd6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final TLRPC.Chat chat2 = chat;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage2 = tLMethod_messages_getDiscussionMessage;
                final mc6 mc6Var2 = mc6Var;
                cn.g3(new Runnable() { // from class: kd6
                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(5:3|(1:5)|6|7|(5:14|(3:16|(1:18)|19)(3:33|(1:(1:36)(1:(1:39)(1:40)))(1:(1:(1:43)(1:(1:45)(1:46))))|37)|20|(2:31|32)|(2:23|29)(1:30)))|47|48|(1:50)|20|(0)|(0)(0)|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
                    
                        rk4.g(r0, true);
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #0 {Exception -> 0x0152, blocks: (B:32:0x0149, B:23:0x014e), top: B:31:0x0149 }] */
                    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        mc6 mc6Var3;
                        String str4 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.TL_messages_discussionMessage;
                        Runnable runnable3 = runnable2;
                        if (z) {
                            TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            int i7 = i4;
                            cq7.w1(i7).p4(tL_messages_discussionMessage.users, false);
                            cq7.w1(i7).i4(tL_messages_discussionMessage.chats, false);
                            ArrayList arrayList2 = new ArrayList();
                            int size = tL_messages_discussionMessage.messages.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                arrayList2.add(new qh7(yuc.w0, tL_messages_discussionMessage.messages.get(i8), true, true));
                            }
                            boolean isEmpty = arrayList2.isEmpty();
                            TLRPC.Chat chat3 = chat2;
                            Long l3 = l2;
                            if (!isEmpty || (chat3.forum && l3 != null && l3.longValue() == 1)) {
                                boolean z2 = chat3.forum;
                                Integer num7 = num4;
                                Integer num8 = num5;
                                String str5 = str3;
                                Integer num9 = num6;
                                byte[] bArr3 = bArr2;
                                int i9 = i6;
                                if (z2) {
                                    int longValue = (int) l3.longValue();
                                    if (num7 == null) {
                                        num7 = num8;
                                    }
                                    launchActivity2.t0(i7, longValue, chat3, num7.intValue(), null, runnable3, str5, num9, bArr3, i5, arrayList2, i9);
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -qh7.E0(((qh7) arrayList2.get(0)).k));
                                    bundle.putInt("message_id", Math.max(1, num8.intValue()));
                                    wx1 wx1Var = new wx1(bundle);
                                    wx1Var.Zb(arrayList2, chat3, tLMethod_messages_getDiscussionMessage2.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
                                    if (num7 != null) {
                                        if (bArr3 != null) {
                                            wx1Var.p8 = bArr3;
                                            wx1Var.j8 = num7.intValue();
                                        } else if (str5 != null) {
                                            wx1Var.Vb(num7.intValue(), i9, str5);
                                        } else {
                                            wx1Var.o8 = num9;
                                            wx1Var.j8 = num7.intValue();
                                        }
                                    } else if (l3 != null) {
                                        if (bArr3 != null) {
                                            wx1Var.p8 = bArr3;
                                            wx1Var.j8 = num8.intValue();
                                        } else if (str5 != null) {
                                            wx1Var.Vb(num8.intValue(), i9, str5);
                                        } else {
                                            wx1Var.o8 = num9;
                                            wx1Var.j8 = num8.intValue();
                                        }
                                    }
                                    launchActivity2.u0(wx1Var);
                                }
                                mc6Var3 = mc6Var2;
                                if (mc6Var3 != null) {
                                    try {
                                        mc6Var3.run();
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                if (runnable3 == null) {
                                    runnable3.run();
                                    return;
                                }
                                return;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            b61.b0((e) arrayList.get(arrayList.size() - 1)).t(uo6.M0(2131752259, null), null).j();
                        }
                        mc6Var3 = mc6Var2;
                        if (mc6Var3 != null) {
                        }
                        if (runnable3 == null) {
                        }
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S != yuc.w0 || this.s1 == null) {
            qqa qqaVar = this.s1;
            if (qqaVar != null) {
                qqaVar.a();
                this.s1 = null;
            }
            int i = yuc.w0;
            this.S = i;
            qqa qqaVar2 = new qqa(v28.f(i), this);
            qqaVar2.b(v28.t3);
            qqaVar2.b(v28.J2);
            qqaVar2.b(v28.l0);
            qqaVar2.b(v28.f5);
            qqaVar2.b(v28.V1);
            qqaVar2.b(v28.O0);
            qqaVar2.b(v28.h3);
            qqaVar2.b(v28.i3);
            qqaVar2.b(v28.j3);
            qqaVar2.b(v28.T0);
            qqaVar2.b(v28.e1);
            qqaVar2.b(v28.P);
            qqaVar2.b(v28.P0);
            qqaVar2.b(v28.a2);
            qqaVar2.b(v28.b2);
            qqaVar2.b(v28.x1);
            qqaVar2.b(v28.x2);
            qqaVar2.b(v28.z1);
            qqaVar2.b(v28.r5);
            qqaVar2.b(v28.o5);
            qqaVar2.b(v28.A5);
            qqaVar2.b(v28.Z5);
            this.s1 = qqaVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r9 = new java.io.BufferedReader(new java.io.InputStreamReader(r6));
        r10 = new java.lang.StringBuilder();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        r12 = r9.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r12 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r11 >= 100) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        r10.append(r12);
        r10.append('\n');
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        r3 = r10.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r6.closeEntry();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d1, code lost:
    
        if (r6 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00df, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e3, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00e4, code lost:
    
        rk4.g(r6, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00dd, code lost:
    
        if (r6 == null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(Uri uri) {
        InputStream inputStream;
        int i = yuc.w0;
        InputStream inputStream2 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        String str = null;
        ef efVar = new ef(3, null, this);
        byte b = 1;
        int[] iArr = {0};
        String s = mk4.s(MediaController.w(uri));
        if (s == null || !s.endsWith(".zip")) {
            try {
                inputStream = getContentResolver().openInputStream(uri);
                try {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null || i2 >= 100) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append('\n');
                            i2++;
                        }
                        str = sb.toString();
                    } catch (Exception e) {
                        e = e;
                        rk4.g(e, true);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        } else {
            try {
                ZipInputStream zipInputStream = new ZipInputStream(getContentResolver().openInputStream(uri));
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    while (true) {
                        if (nextEntry == null) {
                            break;
                        }
                        String name = nextEntry.getName();
                        if (name == null) {
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            int lastIndexOf = name.lastIndexOf("/");
                            if (lastIndexOf >= 0) {
                                name = name.substring(lastIndexOf + 1);
                            }
                            if (name.endsWith(".txt")) {
                                try {
                                    break;
                                } catch (Exception e4) {
                                    rk4.g(e4, true);
                                }
                            } else {
                                nextEntry = zipInputStream.getNextEntry();
                            }
                        }
                    }
                    zipInputStream.close();
                } finally {
                }
            } catch (Exception e5) {
                try {
                    rk4.g(e5, true);
                } catch (Exception e6) {
                    rk4.g(e6, true);
                }
            }
        }
        if (str != null) {
            TLMethod_messages_checkHistoryImport tLMethod_messages_checkHistoryImport = new TLMethod_messages_checkHistoryImport();
            tLMethod_messages_checkHistoryImport.import_head = str;
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_checkHistoryImport, new gj(this, uri, i, efVar));
            efVar.setOnCancelListener(new kf4(b, i, iArr));
            try {
                efVar.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            r05 r05Var = this.l1;
            if (r05Var == null && xwa.n) {
                r05Var = r05.a(this, this.y0);
                this.l1 = r05Var;
            }
            if (r05Var == null || xwa.n) {
                return;
            }
            r05Var.b();
            this.l1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, final String str26, final String str27, final j31 j31Var, final boolean z3, final int i4, final boolean z4, final int i5, final int i6, final String str28, final String str29, final boolean z5, final String str30, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str31, final Integer num3, final boolean z11, final byte[] bArr) {
        mc6 mc6Var;
        final byte b;
        ef efVar;
        int[] iArr;
        final int i7;
        m54 m54Var;
        jnb jnbVar;
        TLRPC.Chat chat;
        if (i2 == 0 && yuc.c() >= 2 && hashMap != null) {
            el.i(this, new al() { // from class: ne6
                @Override // al
                public final void a(int i8) {
                    String str32 = LaunchActivity.I1;
                    LaunchActivity launchActivity = LaunchActivity.this;
                    if (i8 != i) {
                        launchActivity.P0(i8);
                    }
                    launchActivity.C0(i8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, num, l, l2, num2, str13, hashMap, str14, str15, str16, str17, tL_wallPaper, str18, str19, str20, str21, z2, str22, 1, i3, str23, str24, str25, str26, str27, j31Var, z3, i4, z4, i5, i6, str28, str29, z5, str30, z6, z7, z8, z9, z10, str31, num3, z11, bArr);
                }
            }).show();
            return;
        }
        final j31 j31Var2 = j31Var;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        final byte b2 = 0;
        if (str16 != null) {
            SparseArray sparseArray = v28.e().a;
            int i8 = v28.p4;
            if (sparseArray.indexOfKey(i8) >= 0) {
                v28.e().k(i8, str16);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = uo6.M0(R.string.AppName, null);
            ef efVar2 = alertDialog$Builder.a;
            efVar2.V = M0;
            efVar2.X = cn.W2(uo6.a0(null, null, 2131747332, str16));
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            G0(alertDialog$Builder);
            return;
        }
        if (str17 != null) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            String M02 = uo6.M0(2131753848, null);
            ef efVar3 = alertDialog$Builder2.a;
            efVar3.V = M02;
            efVar3.X = uo6.M0(2131753838, null);
            alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
            G0(alertDialog$Builder2);
            return;
        }
        ef efVar4 = new ef(3, null, this);
        final mc6 mc6Var2 = new mc6(j31Var2, efVar4, (byte) 9);
        final int[] iArr2 = {0};
        if (str10 != null) {
            TLMethod_contacts_importContactToken tLMethod_contacts_importContactToken = new TLMethod_contacts_importContactToken();
            tLMethod_contacts_importContactToken.token = str10;
            final byte b3 = 0;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_importContactToken, new RequestDelegate(this) { // from class: pe6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            cn.g3(new dd6(this.b, tLObject, i, str10, tL_error, mc6Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            cn.g3(new pk7((Object) this.b, (Object) tLObject, i, (Object) str10, (Object) mc6Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            cn.g3(new dd6(this.b, tL_error, tLObject, i, str10, mc6Var2));
                            break;
                    }
                }
            });
        } else if (str11 != null) {
            TLMethod_chatlists_checkChatlistInvite tLMethod_chatlists_checkChatlistInvite = new TLMethod_chatlists_checkChatlistInvite();
            tLMethod_chatlists_checkChatlistInvite.slug = str11;
            final byte b4 = 1;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_chatlists_checkChatlistInvite, new RequestDelegate(this) { // from class: pe6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b4) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            cn.g3(new dd6(this.b, tLObject, i, str11, tL_error, mc6Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            cn.g3(new pk7((Object) this.b, (Object) tLObject, i, (Object) str11, (Object) mc6Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            cn.g3(new dd6(this.b, tL_error, tLObject, i, str11, mc6Var2));
                            break;
                    }
                }
            });
        } else {
            byte b5 = 15;
            if (str29 != null) {
                k55 c5 = k55.c(this.S);
                vwc vwcVar = new vwc(this) { // from class: qe6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // vwc
                    public final void a(Object obj, Object obj2) {
                        g55 b6;
                        byte b7 = b2;
                        mc6 mc6Var3 = mc6Var2;
                        switch (b7) {
                            case 0:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    yw2.v(null, 2131749682, b61.b0((e) y50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState != null && (b6 = k55.c(launchActivity.S).b(tL_StarGiftAuctionState.gift.id)) != null) {
                                    new q9b(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    mc6Var3.run();
                                    break;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState2 = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    yw2.v(null, 2131749682, b61.b0((e) y50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState2 != null) {
                                    v10.V0(launchActivity2, null, launchActivity2.S, 0L, tL_StarGiftAuctionState2.gift.id, null);
                                }
                                try {
                                    mc6Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                        }
                    }
                };
                TL_stars.TL_inputStarGiftAuctionSlug tL_inputStarGiftAuctionSlug = new TL_stars.TL_inputStarGiftAuctionSlug();
                tL_inputStarGiftAuctionSlug.slug = str29;
                TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
                tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuctionSlug;
                tLMethod_payments_getStarGiftAuctionState.version = 0;
                iArr2[0] = c5.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc(b2), new cj2(c5, vwcVar, b5));
            } else if (str28 != null) {
                k55 c6 = k55.c(this.S);
                final char c7 = c4 == true ? 1 : 0;
                vwc vwcVar2 = new vwc(this) { // from class: qe6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // vwc
                    public final void a(Object obj, Object obj2) {
                        g55 b6;
                        byte b7 = c7;
                        mc6 mc6Var3 = mc6Var2;
                        switch (b7) {
                            case 0:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    yw2.v(null, 2131749682, b61.b0((e) y50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState != null && (b6 = k55.c(launchActivity.S).b(tL_StarGiftAuctionState.gift.id)) != null) {
                                    new q9b(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    mc6Var3.run();
                                    break;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState2 = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    yw2.v(null, 2131749682, b61.b0((e) y50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState2 != null) {
                                    v10.V0(launchActivity2, null, launchActivity2.S, 0L, tL_StarGiftAuctionState2.gift.id, null);
                                }
                                try {
                                    mc6Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                        }
                    }
                };
                TL_stars.TL_inputStarGiftAuctionSlug tL_inputStarGiftAuctionSlug2 = new TL_stars.TL_inputStarGiftAuctionSlug();
                tL_inputStarGiftAuctionSlug2.slug = str28;
                TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState2 = new TLMethod_payments_getStarGiftAuctionState();
                tLMethod_payments_getStarGiftAuctionState2.auction = tL_inputStarGiftAuctionSlug2;
                tLMethod_payments_getStarGiftAuctionState2.version = 0;
                iArr2[0] = c6.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState2, new oc(b2), new cj2(c6, vwcVar2, b5));
            } else if (str19 != null) {
                TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
                tLMethod_payments_getUniqueStarGift.slug = str19;
                final byte b6 = 2;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getUniqueStarGift, new RequestDelegate(this) { // from class: pe6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (b6) {
                            case 0:
                                String str32 = LaunchActivity.I1;
                                cn.g3(new dd6(this.b, tLObject, i, str19, tL_error, mc6Var2));
                                break;
                            case 1:
                                String str33 = LaunchActivity.I1;
                                cn.g3(new pk7((Object) this.b, (Object) tLObject, i, (Object) str19, (Object) mc6Var2, (byte) 19));
                                break;
                            default:
                                String str34 = LaunchActivity.I1;
                                cn.g3(new dd6(this.b, tL_error, tLObject, i, str19, mc6Var2));
                                break;
                        }
                    }
                });
            } else if (str18 != null) {
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = str18;
                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceSlug;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getPaymentForm, new zw0(this, (Object) tL_inputInvoiceSlug, (Object) mc6Var2, i, str18, (byte) 6));
            } else {
                if (str == null) {
                    String str32 = str3;
                    if (str2 == null) {
                        mc6Var = null;
                        ArrayList arrayList = this.h0;
                        if (str32 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                            tL_inputStickerSetShortName.short_name = str32;
                            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList);
                            if (eVar instanceof wx1) {
                                wx1 wx1Var = (wx1) eVar;
                                jnbVar = new jnb(this, eVar, tL_inputStickerSetShortName, null, (wx1Var.h1.getVisibility() == 0 || !((chat = wx1Var.e) == null || fh2.t(chat))) ? null : wx1Var.e0, wx1Var.getResourceProvider());
                                boolean d8 = wx1Var.d8();
                                jnbVar.j0 = d8;
                                jnbVar.h = d8;
                            } else {
                                jnbVar = new jnb(this, eVar, tL_inputStickerSetShortName, null, null, null);
                            }
                            jnbVar.J1 = str4 != null;
                            eVar.showDialog(jnbVar);
                            return;
                        }
                        if (str4 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName2 = new TLRPC.TL_inputStickerSetShortName();
                            if (str32 == null) {
                                str32 = str4;
                            }
                            tL_inputStickerSetShortName2.short_name = str32;
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(tL_inputStickerSetShortName2);
                            org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList);
                            if (eVar2 instanceof wx1) {
                                wx1 wx1Var2 = (wx1) eVar2;
                                m54Var = new m54(eVar2, this, wx1Var2.getResourceProvider(), arrayList2);
                                boolean d82 = wx1Var2.d8();
                                m54Var.j0 = d82;
                                m54Var.h = d82;
                            } else {
                                m54Var = new m54(eVar2, this, null, arrayList2);
                            }
                            eVar2.showDialog(m54Var);
                            return;
                        }
                        if (str9 != null) {
                            eq3 eq3Var = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                            eq3Var.H2 = new yp1(this, z, i, str9);
                            b = 0;
                            v0(eq3Var, false, true);
                            i7 = i;
                        } else {
                            b = 0;
                            if (hashMap != null) {
                                long longValue = Utilities.A((String) hashMap.get("bot_id")).longValue();
                                if (longValue == 0) {
                                    return;
                                }
                                String str33 = (String) hashMap.get("payload");
                                String str34 = (String) hashMap.get("nonce");
                                String str35 = (String) hashMap.get("callback_url");
                                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = new TLMethod_account_getAuthorizationForm();
                                tLMethod_account_getAuthorizationForm.bot_id = longValue;
                                tLMethod_account_getAuthorizationForm.scope = (String) hashMap.get("scope");
                                tLMethod_account_getAuthorizationForm.public_key = (String) hashMap.get("public_key");
                                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getAuthorizationForm, new cd6(this, iArr2, i, mc6Var2, tLMethod_account_getAuthorizationForm, str33, str34, str35, (byte) 1));
                            } else if (str15 != null) {
                                TLMethod_help_getDeepLinkInfo tLMethod_help_getDeepLinkInfo = new TLMethod_help_getDeepLinkInfo();
                                tLMethod_help_getDeepLinkInfo.path = str15;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_help_getDeepLinkInfo, new RequestDelegate(this) { // from class: oe6
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (b) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                cn.g3(new h56((Object) this.b, (Object) mc6Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                cn.g3(new ti5((Object) this.b, (Object) mc6Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (str14 != null) {
                                TLMethod_langpack_getLanguage tLMethod_langpack_getLanguage = new TLMethod_langpack_getLanguage();
                                tLMethod_langpack_getLanguage.lang_code = str14;
                                tLMethod_langpack_getLanguage.lang_pack = "android";
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.S);
                                final char c8 = c2 == true ? 1 : 0;
                                iArr2[0] = connectionsManager.sendRequest(tLMethod_langpack_getLanguage, new RequestDelegate(this) { // from class: oe6
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (c8) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                cn.g3(new h56((Object) this.b, (Object) mc6Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                cn.g3(new ti5((Object) this.b, (Object) mc6Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (tL_wallPaper != null) {
                                if (TextUtils.isEmpty(tL_wallPaper.slug)) {
                                    try {
                                        TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                                        int i9 = wallPaperSettings.third_background_color;
                                        cn.g3(new mc6(this, new y9c(i9 != 0 ? new qid(wallPaperSettings.background_color, wallPaperSettings.second_background_color, i9, wallPaperSettings.fourth_background_color, "c") : new qid(wallPaperSettings.background_color, wallPaperSettings.second_background_color, cn.u1(wallPaperSettings.rotation, false), "c"), null, true), (byte) 7));
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                }
                                TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = tL_wallPaper.slug;
                                tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_account_getWallPaper, new vi5(this, mc6Var2, tL_wallPaper, (byte) 3));
                            } else {
                                if (str20 != null) {
                                    mc6 mc6Var3 = new mc6(this, j31Var2, (byte) 8);
                                    TLMethod_account_getTheme tLMethod_account_getTheme = new TLMethod_account_getTheme();
                                    tLMethod_account_getTheme.format = "android";
                                    TLRPC.TL_inputThemeSlug tL_inputThemeSlug = new TLRPC.TL_inputThemeSlug();
                                    tL_inputThemeSlug.slug = str20;
                                    tLMethod_account_getTheme.theme = tL_inputThemeSlug;
                                    efVar = efVar4;
                                    iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_account_getTheme, new vi5(this, efVar, mc6Var2, (byte) 4));
                                    i7 = i;
                                    mc6Var = mc6Var3;
                                } else {
                                    efVar = efVar4;
                                    if (l == null || (num == null && !z5)) {
                                        iArr = iArr2;
                                        i7 = i;
                                        if (str30 != null) {
                                            TLMethod_account_resolveBusinessChatLink tLMethod_account_resolveBusinessChatLink = new TLMethod_account_resolveBusinessChatLink();
                                            tLMethod_account_resolveBusinessChatLink.slug = str30;
                                            ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_account_resolveBusinessChatLink, new de6(this, c == true ? 1 : 0));
                                        }
                                    } else {
                                        if (l2 != null) {
                                            TLRPC.Chat O0 = cq7.w1(i).O0(l);
                                            if (O0 != null) {
                                                iArr2[0] = A0(i, mc6Var2, num, num2, l2, num3, null, O0, null, null, 0, -1);
                                            } else {
                                                TLMethod_channels_getChannels tLMethod_channels_getChannels = new TLMethod_channels_getChannels();
                                                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                                                tL_inputChannel.channel_id = l.longValue();
                                                tLMethod_channels_getChannels.id.add(tL_inputChannel);
                                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_channels_getChannels, new cd6(this, iArr2, i, mc6Var2, num, num2, l2, num3, (byte) 2));
                                            }
                                        } else {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", l.longValue());
                                            if (num != null) {
                                                bundle.putInt("message_id", num.intValue());
                                            }
                                            if (num3 != null) {
                                                bundle.putInt("task_id", num3.intValue());
                                            }
                                            if (bArr != null) {
                                                bundle.putByteArray("poll_option_id", bArr);
                                            }
                                            TLRPC.Chat O02 = cq7.w1(this.S).O0(l);
                                            if (O02 != null && fh2.R(O02) && z5) {
                                                x0(Long.valueOf(-l.longValue()), mc6Var2, j31Var2, null);
                                            } else if (O02 == null || !O02.forum) {
                                                org.telegram.ui.ActionBar.e eVar3 = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) y50.g(1, arrayList) : null;
                                                if (eVar3 == null || cq7.w1(i).C(bundle, eVar3, null, null)) {
                                                    iArr = iArr2;
                                                    i7 = i;
                                                    cn.g3(new ld6(this, bundle, l, iArr2, mc6Var2, z5, j31Var2, l2, num, num3, bArr, eVar3, i));
                                                }
                                            } else {
                                                m0(-l.longValue(), num, null, num3, bArr, new yc6(mc6Var2, (byte) 2), 0, -1);
                                            }
                                        }
                                        i7 = i;
                                    }
                                }
                                iArr = iArr2;
                            }
                            i7 = i;
                        }
                        iArr = iArr2;
                        efVar = efVar4;
                    } else if (i2 == 0) {
                        TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = new TLMethod_messages_checkChatInvite();
                        tLMethod_messages_checkChatInvite.hash = str2;
                        iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_checkChatInvite, new zw0(this, i, efVar4, mc6Var2, str2), 2);
                        i7 = i;
                        iArr = iArr2;
                        efVar = efVar4;
                        b = 0;
                    } else {
                        if (i2 == 1) {
                            TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                            tLMethod_messages_importChatInvite.hash = str2;
                            mc6Var = null;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_importChatInvite, null, new lq1((Object) this, (Object) mc6Var2, i, (byte) (c3 == true ? 1 : 0)), 2);
                        } else {
                            mc6Var = null;
                        }
                        i7 = i;
                        iArr = iArr2;
                        efVar = efVar4;
                        b = 0;
                    }
                    if (iArr[b] != 0) {
                        efVar.setOnCancelListener(new ah(i7, iArr, mc6Var));
                        try {
                            if (j31Var2 != null) {
                                j31Var2.b = new tf5(i7, iArr, mc6Var);
                                j31Var2.d();
                            } else {
                                efVar.r(300L);
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                if (j31Var2 != null) {
                    j31Var2.d();
                }
                kvc e2 = cq7.w1(i).e2();
                i7 = i;
                cxc cxcVar = new cxc() { // from class: re6
                    /* JADX WARN: Can't wrap try/catch for region: R(10:59|(12:63|(3:(1:368)|(1:371)|(1:374))|66|(2:68|(2:70|(5:72|(2:74|(2:76|77)(1:78))(1:82)|79|80|81)(8:83|84|(2:86|(2:88|89))(1:363)|(3:91|(1:95)|96)(4:(5:118|(1:(2:356|(2:358|(1:360)(1:361)))(3:122|123|(11:125|(3:127|(1:158)(1:131)|132)(2:159|(1:164)(1:163))|133|(2:148|(2:153|(1:157))(1:152))(1:137)|138|(1:140)|141|(1:143)|144|(1:146)|147)(1:(2:325|(3:346|347|(2:349|350)(1:352))(7:331|(1:333)(1:345)|334|(1:336)|337|(2:339|(1:341)(1:343))(1:344)|342))(17:167|(3:169|(1:317)(2:173|(2:175|176)(1:177))|178)(3:318|(3:320|(1:322)|323)|324)|(1:316)(1:183)|184|(1:186)|(3:188|(1:190)|(1:192))|193|(1:195)|196|(1:198)|(1:200)|(1:202)|(1:204)(1:315)|(1:206)(1:314)|207|(1:313)(1:210)|(3:214|(1:312)(1:218)|(1:(2:253|(4:288|289|290|(8:292|(1:294)(1:307)|(2:296|(1:298))|(1:300)(1:306)|301|(1:303)|304|305)(1:308))(1:(4:282|(1:284)(1:287)|285|286)(2:(1:281)(1:261)|(8:267|(1:269)|270|(1:272)|273|274|275|277)(2:265|266))))(1:252))(12:221|(1:223)|224|(1:231)|232|(1:234)|235|236|(3:238|(3:240|241|242)(1:244)|243)|245|246|(1:248)(1:249)))))))|362|123|(0)(0))(4:107|(1:117)(2:111|(2:113|114)(1:115))|116|114)|98|99|101)|97|98|99|101))(1:364))(1:366)|365|84|(0)(0)|(0)(0)|97|98|99|101)|378|379|380|(7:382|(1:384)|385|386|387|388|(1:390)(1:391))|97|98|99|101) */
                    /* JADX WARN: Code restructure failed: missing block: B:369:0x0184, code lost:
                    
                        if (r3.longValue() > 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:372:0x018e, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:375:0x0198, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:394:0x0a84, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:395:0x0a82, code lost:
                    
                        r13 = true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:396:0x0a86, code lost:
                    
                        rk4.g(r0, true);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:105:0x043e  */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x050e  */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x061e  */
                    /* JADX WARN: Removed duplicated region for block: B:363:0x0414  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x03f4  */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x041a  */
                    /* JADX WARN: Type inference failed for: r13v40 */
                    /* JADX WARN: Type inference failed for: r13v41, types: [java.lang.String, z6c] */
                    /* JADX WARN: Type inference failed for: r13v43 */
                    @Override // cxc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj) {
                        mc6 mc6Var4;
                        boolean z12;
                        boolean z13;
                        String str36;
                        String str37;
                        final String str38;
                        String str39;
                        String str40;
                        String str41;
                        final String str42;
                        LaunchActivity launchActivity;
                        j31 j31Var3;
                        final boolean z14;
                        final String str43;
                        String str44;
                        int i10;
                        mc6 mc6Var5;
                        final int i11;
                        int i12;
                        String str45;
                        mc6 mc6Var6;
                        LaunchActivity launchActivity2;
                        ArrayList arrayList3;
                        Integer num4;
                        final Long l3;
                        int i13;
                        final int i14;
                        Integer num5;
                        String str46;
                        String str47;
                        int i15;
                        int i16;
                        String str48;
                        Long l4;
                        byte[] bArr2;
                        long j;
                        boolean z15;
                        String str49;
                        boolean z16;
                        r94 v;
                        ArrayList<vi0> arrayList4;
                        mc6 mc6Var7;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        ?? r13;
                        b61 b0;
                        int i17;
                        final String str50;
                        final Long l5 = (Long) obj;
                        String str51 = LaunchActivity.I1;
                        final LaunchActivity launchActivity3 = LaunchActivity.this;
                        ArrayList arrayList5 = launchActivity3.h0;
                        final mc6 mc6Var8 = mc6Var2;
                        Object[] objArr = 0;
                        byte b7 = 1;
                        if (l5 != null && l5.longValue() == Long.MAX_VALUE) {
                            try {
                                mc6Var8.run();
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                            }
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, null, launchActivity3);
                            String M03 = uo6.M0(2131754333, null);
                            ef efVar5 = alertDialog$Builder3.a;
                            efVar5.V = M03;
                            efVar5.X = uo6.M0(2131754334, null);
                            k09.z(null, 2131747396, alertDialog$Builder3, null);
                            return;
                        }
                        if (launchActivity3.isFinishing()) {
                            return;
                        }
                        final boolean z20 = z4;
                        if (z20 && l5 != null) {
                            uob S1 = cq7.w1(launchActivity3.S).S1();
                            long longValue2 = l5.longValue();
                            tc6 tc6Var = new tc6(launchActivity3, mc6Var8, l5, objArr == true ? 1 : 0);
                            int i18 = S1.a;
                            TL_stories.PeerStories x = S1.x(longValue2);
                            if (x != null) {
                                for (int i19 = 0; i19 < x.stories.size(); i19++) {
                                    if ((x.stories.get(i19).media instanceof TLRPC.TL_messageMediaVideoStream) && !(x.stories.get(i19) instanceof TL_stories.TL_storyItemSkipped)) {
                                        tc6Var.a(x.stories.get(i19));
                                        return;
                                    }
                                }
                            }
                            long j2 = ((-93321425) + longValue2) << 12;
                            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) S1.E.f(j2);
                            if (storyItem != null) {
                                tc6Var.a(storyItem);
                                return;
                            }
                            TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
                            tLMethod_stories_getPeerStories.peer = cq7.w1(i18).n1(longValue2);
                            ConnectionsManager.getInstance(i18).sendRequest(tLMethod_stories_getPeerStories, new dob(S1, j2, tc6Var));
                            return;
                        }
                        final int i20 = i4;
                        if (i20 != 0 && l5 != null) {
                            cq7.w1(launchActivity3.S).S1().f0(i20, l5.longValue(), new tc6(launchActivity3, mc6Var8, l5, b7));
                            return;
                        }
                        final int i21 = i5;
                        if (i21 != 0 && l5 != null) {
                            uob S12 = cq7.w1(launchActivity3.S).S1();
                            long longValue3 = l5.longValue();
                            qt2 qt2Var = new qt2((Object) launchActivity3, (Object) mc6Var8, (Object) l5, i21, (byte) 3);
                            int i22 = S12.a;
                            job A = S12.A(longValue3, false);
                            if (A != null) {
                                oob b8 = A.b(i21);
                                if (b8 != null) {
                                    TL_stories.TL_storyAlbum tL_storyAlbum = new TL_stories.TL_storyAlbum();
                                    tL_storyAlbum.album_id = b8.a;
                                    tL_storyAlbum.title = b8.b;
                                    tL_storyAlbum.icon_photo = b8.c;
                                    tL_storyAlbum.icon_video = b8.d;
                                    qt2Var.a(tL_storyAlbum);
                                    return;
                                }
                                if (A.f) {
                                    qt2Var.a(null);
                                    return;
                                }
                            }
                            TLMethod_stories_getAlbums tLMethod_stories_getAlbums = new TLMethod_stories_getAlbums();
                            tLMethod_stories_getAlbums.peer = cq7.w1(i22).n1(longValue3);
                            ConnectionsManager.getInstance(i22).sendRequest(tLMethod_stories_getAlbums, new l52(i21, qt2Var));
                            return;
                        }
                        final String str52 = str;
                        try {
                            if (l5 != null && launchActivity3.s0 != null) {
                                final String str53 = str13;
                                final String str54 = str21;
                                final boolean z21 = z2;
                                final String str55 = str22;
                                if (str53 != null ? l5.longValue() <= 0 : str54 != null) {
                                    if (str54 != null) {
                                    }
                                    if (z21) {
                                    }
                                    if (str55 != null) {
                                    }
                                }
                                final String str56 = str26;
                                boolean isEmpty = TextUtils.isEmpty(str56);
                                final int i23 = i7;
                                final String str57 = str2;
                                String str58 = str3;
                                final String str59 = str4;
                                final String str60 = str5;
                                final String str61 = str6;
                                final String str62 = str7;
                                final String str63 = str8;
                                final String str64 = str9;
                                final String str65 = str10;
                                final String str66 = str11;
                                final String str67 = str12;
                                final boolean z22 = z;
                                final Integer num6 = num;
                                final Long l6 = l;
                                final Long l7 = l2;
                                final Integer num7 = num2;
                                final HashMap hashMap2 = hashMap;
                                final String str68 = str14;
                                final String str69 = str15;
                                final String str70 = str16;
                                final String str71 = str17;
                                final TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
                                final String str72 = str18;
                                final String str73 = str19;
                                final String str74 = str20;
                                boolean z23 = i2;
                                final int i24 = i3;
                                final String str75 = str23;
                                final String str76 = str24;
                                final String str77 = str25;
                                final j31 j31Var4 = j31Var2;
                                final boolean z24 = z3;
                                final int i25 = i6;
                                final String str78 = str28;
                                final String str79 = str29;
                                final boolean z25 = z5;
                                final String str80 = str30;
                                final boolean z26 = z6;
                                final boolean z27 = z7;
                                final boolean z28 = z8;
                                final boolean z29 = z9;
                                final boolean z30 = z10;
                                final String str81 = str31;
                                final Integer num8 = num3;
                                final boolean z31 = z11;
                                final byte[] bArr3 = bArr;
                                final String str82 = str27;
                                if (isEmpty) {
                                    str36 = str82;
                                    str37 = str53;
                                    str38 = str61;
                                    str39 = str63;
                                    str40 = str67;
                                    str41 = str58;
                                    str42 = str64;
                                    launchActivity = launchActivity3;
                                    j31Var3 = j31Var4;
                                    z14 = z22;
                                    str43 = str62;
                                } else {
                                    final TLRPC.User b22 = cq7.w1(i23).b2(l5);
                                    if (b22 != null) {
                                        if (b22.bot) {
                                            if (b22.bot_attach_menu) {
                                                str50 = str58;
                                                if (!i57.e0(i23).m(b22.id)) {
                                                    TLMethod_messages_getAttachMenuBot tLMethod_messages_getAttachMenuBot = new TLMethod_messages_getAttachMenuBot();
                                                    cq7 w1 = cq7.w1(i23);
                                                    tLMethod_messages_getAttachMenuBot.bot = w1.u1(w1.b2(l5));
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i23);
                                                    final int i26 = z23 ? 1 : 0;
                                                    connectionsManager2.sendRequest(tLMethod_messages_getAttachMenuBot, new RequestDelegate() { // from class: uc6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                            String str83 = LaunchActivity.I1;
                                                            final LaunchActivity launchActivity4 = LaunchActivity.this;
                                                            final int i27 = i23;
                                                            final String str84 = str52;
                                                            final String str85 = str57;
                                                            final String str86 = str50;
                                                            final String str87 = str59;
                                                            final String str88 = str60;
                                                            final String str89 = str61;
                                                            final String str90 = str62;
                                                            final String str91 = str63;
                                                            final String str92 = str64;
                                                            final String str93 = str65;
                                                            final String str94 = str66;
                                                            final String str95 = str67;
                                                            final boolean z32 = z22;
                                                            final Integer num9 = num6;
                                                            final Long l8 = l6;
                                                            final Long l9 = l7;
                                                            final Integer num10 = num7;
                                                            final String str96 = str53;
                                                            final HashMap hashMap3 = hashMap2;
                                                            final String str97 = str68;
                                                            final String str98 = str69;
                                                            final String str99 = str70;
                                                            final String str100 = str71;
                                                            final TLRPC.TL_wallPaper tL_wallPaper3 = tL_wallPaper2;
                                                            final String str101 = str72;
                                                            final String str102 = str73;
                                                            final String str103 = str74;
                                                            final String str104 = str54;
                                                            final boolean z33 = z21;
                                                            final String str105 = str55;
                                                            boolean z34 = i26;
                                                            final int i28 = i24;
                                                            final String str106 = str75;
                                                            final String str107 = str76;
                                                            final String str108 = str77;
                                                            final j31 j31Var5 = j31Var4;
                                                            final boolean z35 = z24;
                                                            final int i29 = i20;
                                                            final boolean z36 = z20;
                                                            final int i30 = i21;
                                                            final int i31 = i25;
                                                            final String str109 = str78;
                                                            final String str110 = str79;
                                                            final boolean z37 = z25;
                                                            final String str111 = str80;
                                                            final boolean z38 = z26;
                                                            final boolean z39 = z27;
                                                            final boolean z40 = z28;
                                                            final boolean z41 = z29;
                                                            final boolean z42 = z30;
                                                            final String str112 = str81;
                                                            final Integer num11 = num8;
                                                            final boolean z43 = z31;
                                                            final byte[] bArr4 = bArr3;
                                                            final Long l10 = l5;
                                                            final String str113 = str56;
                                                            final String str114 = str82;
                                                            final TLRPC.User user = b22;
                                                            final mc6 mc6Var9 = mc6Var8;
                                                            final int i32 = z34 ? 1 : 0;
                                                            cn.g3(new Runnable() { // from class: jd6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    j31 j31Var6;
                                                                    TLRPC.User user2;
                                                                    final String str115;
                                                                    final boolean z44;
                                                                    final int i33;
                                                                    final int i34;
                                                                    String str116 = LaunchActivity.I1;
                                                                    final LaunchActivity launchActivity5 = LaunchActivity.this;
                                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                                    final int i35 = i27;
                                                                    final String str117 = str84;
                                                                    final String str118 = str85;
                                                                    final String str119 = str86;
                                                                    final String str120 = str87;
                                                                    final String str121 = str88;
                                                                    final String str122 = str89;
                                                                    final String str123 = str90;
                                                                    final String str124 = str91;
                                                                    final String str125 = str92;
                                                                    final String str126 = str93;
                                                                    final String str127 = str94;
                                                                    final String str128 = str95;
                                                                    final boolean z45 = z32;
                                                                    final Integer num12 = num9;
                                                                    final Long l11 = l8;
                                                                    final Long l12 = l9;
                                                                    final Integer num13 = num10;
                                                                    final String str129 = str96;
                                                                    final HashMap hashMap4 = hashMap3;
                                                                    final String str130 = str97;
                                                                    final String str131 = str98;
                                                                    final String str132 = str99;
                                                                    final String str133 = str100;
                                                                    final TLRPC.TL_wallPaper tL_wallPaper4 = tL_wallPaper3;
                                                                    final String str134 = str101;
                                                                    final String str135 = str102;
                                                                    final String str136 = str103;
                                                                    final String str137 = str104;
                                                                    final boolean z46 = z33;
                                                                    final String str138 = str105;
                                                                    boolean z47 = i32;
                                                                    final int i36 = i28;
                                                                    final String str139 = str106;
                                                                    final String str140 = str107;
                                                                    final String str141 = str108;
                                                                    final j31 j31Var7 = j31Var5;
                                                                    final boolean z48 = z35;
                                                                    final int i37 = i29;
                                                                    final int i38 = i30;
                                                                    final int i39 = i31;
                                                                    final boolean z49 = z37;
                                                                    final String str142 = str111;
                                                                    final boolean z50 = z38;
                                                                    final boolean z51 = z39;
                                                                    final boolean z52 = z40;
                                                                    final boolean z53 = z41;
                                                                    final boolean z54 = z42;
                                                                    final String str143 = str112;
                                                                    final boolean z55 = z43;
                                                                    if (tL_error2 != null) {
                                                                        final boolean z56 = z36;
                                                                        final String str144 = str109;
                                                                        final String str145 = str110;
                                                                        final Integer num14 = num11;
                                                                        final byte[] bArr5 = bArr4;
                                                                        final int i40 = z47 ? 1 : 0;
                                                                        cn.g3(new Runnable() { // from class: ud6
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str146 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                int i41 = i35;
                                                                                String str147 = str117;
                                                                                String str148 = str118;
                                                                                String str149 = str119;
                                                                                String str150 = str120;
                                                                                String str151 = str121;
                                                                                String str152 = str122;
                                                                                String str153 = str123;
                                                                                String str154 = str124;
                                                                                String str155 = str125;
                                                                                String str156 = str126;
                                                                                String str157 = str127;
                                                                                String str158 = str128;
                                                                                boolean z57 = z45;
                                                                                Integer num15 = num12;
                                                                                Long l13 = l11;
                                                                                Long l14 = l12;
                                                                                Integer num16 = num13;
                                                                                String str159 = str129;
                                                                                HashMap hashMap5 = hashMap4;
                                                                                String str160 = str130;
                                                                                String str161 = str131;
                                                                                String str162 = str132;
                                                                                String str163 = str133;
                                                                                TLRPC.TL_wallPaper tL_wallPaper5 = tL_wallPaper4;
                                                                                String str164 = str134;
                                                                                String str165 = str135;
                                                                                String str166 = str136;
                                                                                String str167 = str137;
                                                                                boolean z58 = z46;
                                                                                String str168 = str138;
                                                                                boolean z59 = i40;
                                                                                launchActivity6.C0(i41, str147, str148, str149, str150, str151, str152, str153, str154, str155, str156, str157, str158, z57, num15, l13, l14, num16, str159, hashMap5, str160, str161, str162, str163, tL_wallPaper5, str164, str165, str166, str167, z58, str168, z59 ? 1 : 0, i36, str139, str140, str141, null, null, j31Var7, z48, i37, z56, i38, i39, str144, str145, z49, str142, z50, z51, z52, z53, z54, str143, num14, z55, bArr5);
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    TLObject tLObject2 = tLObject;
                                                                    if (tLObject2 instanceof TLRPC.TL_attachMenuBotsBot) {
                                                                        final TLRPC.TL_attachMenuBot tL_attachMenuBot = ((TLRPC.TL_attachMenuBotsBot) tLObject2).bot;
                                                                        boolean z57 = tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu);
                                                                        boolean z58 = tL_attachMenuBot.inactive;
                                                                        final boolean z59 = z57;
                                                                        final Long l13 = l10;
                                                                        final String str146 = str113;
                                                                        final String str147 = str114;
                                                                        final TLRPC.User user3 = user;
                                                                        final mc6 mc6Var10 = mc6Var9;
                                                                        if ((z58 || tL_attachMenuBot.side_menu_disclaimer_needed) && z59) {
                                                                            final int i41 = z47 ? 1 : 0;
                                                                            vjd.a(launchActivity5, new cxc() { // from class: vd6
                                                                                @Override // cxc
                                                                                public final void a(Object obj2) {
                                                                                    String str148 = LaunchActivity.I1;
                                                                                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                                                                    tL_attachMenuBot2.inactive = false;
                                                                                    tL_attachMenuBot2.request_write_access = false;
                                                                                    TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                                                                                    int i42 = i35;
                                                                                    cq7 w12 = cq7.w1(i42);
                                                                                    tLMethod_messages_toggleBotInAttachMenu.bot = w12.u1(w12.b2(l13));
                                                                                    tLMethod_messages_toggleBotInAttachMenu.enabled = true;
                                                                                    tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
                                                                                    ConnectionsManager.getInstance(i42).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new zy0(i42, (byte) 2), 66);
                                                                                    LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                    String str149 = str117;
                                                                                    String str150 = str118;
                                                                                    String str151 = str119;
                                                                                    String str152 = str120;
                                                                                    String str153 = str121;
                                                                                    String str154 = str122;
                                                                                    String str155 = str123;
                                                                                    String str156 = str124;
                                                                                    String str157 = str125;
                                                                                    String str158 = str126;
                                                                                    String str159 = str127;
                                                                                    String str160 = str128;
                                                                                    boolean z60 = z45;
                                                                                    Integer num15 = num12;
                                                                                    Long l14 = l11;
                                                                                    Long l15 = l12;
                                                                                    Integer num16 = num13;
                                                                                    String str161 = str129;
                                                                                    HashMap hashMap5 = hashMap4;
                                                                                    String str162 = str130;
                                                                                    String str163 = str131;
                                                                                    String str164 = str132;
                                                                                    String str165 = str133;
                                                                                    TLRPC.TL_wallPaper tL_wallPaper5 = tL_wallPaper4;
                                                                                    String str166 = str134;
                                                                                    String str167 = str135;
                                                                                    String str168 = str136;
                                                                                    String str169 = str137;
                                                                                    boolean z61 = z46;
                                                                                    String str170 = str138;
                                                                                    boolean z62 = i41;
                                                                                    launchActivity6.y0(i42, str149, str150, str151, str152, str153, str154, str155, str156, str157, str158, str159, str160, z60, num15, l14, l15, num16, str161, hashMap5, str162, str163, str164, str165, tL_wallPaper5, str166, str167, str168, str169, z61, str170, z62 ? 1 : 0, i36, str139, str140, str141, str146, str147, j31Var7, z48, i37, i38, i39, z49, str142, user3, mc6Var10, z59, true, z50, z51, z52, z53, z54, str143, z55);
                                                                                }
                                                                            }, j31Var7 != null ? new q46(j31Var7, (byte) 7) : null);
                                                                            return;
                                                                        }
                                                                        if (tL_attachMenuBot.request_write_access) {
                                                                            j31Var6 = j31Var7;
                                                                            user2 = user3;
                                                                            str115 = str142;
                                                                            z44 = z49;
                                                                            i33 = i39;
                                                                            i34 = i38;
                                                                        } else {
                                                                            if (!z48) {
                                                                                launchActivity5.y0(i35, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, z45, num12, l11, l12, num13, str129, hashMap4, str130, str131, str132, str133, tL_wallPaper4, str134, str135, str136, str137, z46, str138, z47 ? 1 : 0, i36, str139, str140, str141, str146, str147, j31Var7, z48, i37, i38, i39, z49, str142, user3, mc6Var10, false, false, z50, z51, z52, z53, z54, str143, z55);
                                                                                return;
                                                                            }
                                                                            j31Var6 = j31Var7;
                                                                            user2 = user3;
                                                                            str115 = str142;
                                                                            z44 = z49;
                                                                            i33 = i39;
                                                                            i34 = i38;
                                                                        }
                                                                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                                                        e R = LaunchActivity.R();
                                                                        final TLRPC.User user4 = user2;
                                                                        final j31 j31Var8 = j31Var6;
                                                                        final int i42 = z47 ? 1 : 0;
                                                                        el.m(R, atomicBoolean, user4, new Runnable() { // from class: wd6
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str148 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                int i43 = launchActivity6.S;
                                                                                Long l14 = l13;
                                                                                fmf.c(i43, l14.longValue());
                                                                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                                                                tL_attachMenuBot2.inactive = false;
                                                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                                tL_attachMenuBot2.request_write_access = !atomicBoolean2.get();
                                                                                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                                                                                int i44 = i35;
                                                                                cq7 w12 = cq7.w1(i44);
                                                                                tLMethod_messages_toggleBotInAttachMenu.bot = w12.u1(w12.b2(l14));
                                                                                tLMethod_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean2.get();
                                                                                ConnectionsManager.getInstance(i44).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new zy0(i44, (byte) 1), 66);
                                                                                launchActivity6.y0(i44, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, z45, num12, l11, l12, num13, str129, hashMap4, str130, str131, str132, str133, tL_wallPaper4, str134, str135, str136, str137, z46, str138, i42 ? 1 : 0, i36, str139, str140, str141, str146, str147, j31Var8, z48, i37, i34, i33, z44, str115, user4, mc6Var10, false, false, z50, z51, z52, z53, z54, str143, z55);
                                                                            }
                                                                        });
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    });
                                                    return;
                                                }
                                                str57 = str57;
                                            } else {
                                                str50 = str58;
                                            }
                                            launchActivity3.y0(i23, str52, str57, str50, str59, str60, str61, str62, str63, str64, str65, str66, str67, z22, num6, l6, l7, num7, str53, hashMap2, str68, str69, str70, str71, tL_wallPaper2, str72, str73, str74, str54, z21, str55, z23 ? 1 : 0, i24, str75, str76, str77, str56, str82, j31Var4, z24, i20, i21, i25, z25, str80, b22, mc6Var8, false, false, z26, z27, z28, z29, z30, str81, z31);
                                            return;
                                        }
                                        str38 = str61;
                                        str39 = str63;
                                        str40 = str67;
                                        str41 = str58;
                                        launchActivity = launchActivity3;
                                        str37 = str53;
                                        mc6Var5 = mc6Var8;
                                        z14 = z22;
                                        str36 = str82;
                                        i11 = i25;
                                        str43 = str62;
                                        str42 = str64;
                                        j31Var3 = j31Var4;
                                        str44 = str59;
                                        i10 = i23;
                                        if (z25) {
                                            i12 = i10;
                                            str45 = str60;
                                        } else {
                                            i12 = i10;
                                            str45 = str60;
                                            if (fh2.R(cq7.w1(i10).O0(Long.valueOf(-l5.longValue())))) {
                                                launchActivity.x0(l5, mc6Var5, j31Var3, null);
                                                return;
                                            }
                                        }
                                        if (str36 != null) {
                                            if (str75 == null || str76 != null) {
                                                LaunchActivity launchActivity4 = launchActivity;
                                                if (num6 != null) {
                                                    if (num7 == null && l7 == null) {
                                                        launchActivity2 = launchActivity4;
                                                        arrayList3 = arrayList5;
                                                        num4 = num6;
                                                        l3 = l7;
                                                        i13 = i12;
                                                        mc6Var6 = mc6Var5;
                                                        final mc6 mc6Var9 = mc6Var6;
                                                        if (str37 == null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putBoolean("onlySelect", true);
                                                            bundle2.putBoolean("cantSendToChannels", true);
                                                            bundle2.putInt("dialogsType", 1);
                                                            bundle2.putString("selectAlertString", uo6.M0(2131745180, null));
                                                            bundle2.putString("selectAlertStringGroup", uo6.M0(2131745181, null));
                                                            eq3 eq3Var2 = new eq3(bundle2);
                                                            eq3Var2.H2 = new vc6(launchActivity2, str37, i13, cq7.w1(i13).b2(l5));
                                                            if (cn.S1()) {
                                                                z18 = !launchActivity2.t0.getFragmentStack().isEmpty() && (launchActivity2.t0.getFragmentStack().get(launchActivity2.t0.getFragmentStack().size() + (-1)) instanceof pw6);
                                                                z17 = true;
                                                            } else {
                                                                z17 = true;
                                                                z18 = launchActivity2.s0.getFragmentStack().size() > 1 && (launchActivity2.s0.getFragmentStack().get(launchActivity2.s0.getFragmentStack().size() - 1) instanceof pw6);
                                                            }
                                                            ((ActionBarLayout) launchActivity2.O()).U(eq3Var2, z18, z17);
                                                            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                                                                SecretMediaViewer.d().c(false, false);
                                                            } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                                                                PhotoViewer.r0().C(false, true);
                                                            } else if (o.F() && o.u().Z) {
                                                                o.u().l(false, true);
                                                            }
                                                            uub.w();
                                                            ul5 ul5Var = ul5.r5;
                                                            if (ul5Var != null) {
                                                                ul5Var.dismiss();
                                                            }
                                                            f8a f8aVar = f8a.T0;
                                                            if (f8aVar != null) {
                                                                f8aVar.dismiss();
                                                            }
                                                            if (cn.S1()) {
                                                                launchActivity2.s0.W(true, true);
                                                                launchActivity2.u0.W(true, true);
                                                            }
                                                            mc6Var4 = mc6Var9;
                                                        } else if (str38 == null && str43 == null) {
                                                            Bundle bundle3 = new Bundle();
                                                            TLRPC.User b23 = cq7.w1(i13).b2(l5);
                                                            final String str83 = str37;
                                                            if (l5.longValue() < 0) {
                                                                final LaunchActivity launchActivity5 = launchActivity2;
                                                                i14 = i13;
                                                                final Integer num9 = num4;
                                                                final TLRPC.Chat O03 = cq7.w1(i13).O0(Long.valueOf(-l5.longValue()));
                                                                if (!z31 || O03.linked_monoforum_id == 0) {
                                                                    num5 = num9;
                                                                    mc6Var7 = mc6Var9;
                                                                    str46 = str54;
                                                                    str47 = str55;
                                                                    i15 = i24;
                                                                    i16 = i11;
                                                                    str48 = str45;
                                                                    launchActivity2 = launchActivity5;
                                                                    l4 = l5;
                                                                    bArr2 = bArr3;
                                                                    bundle3.putLong("chat_id", -l4.longValue());
                                                                    j = l4.longValue();
                                                                } else {
                                                                    final String str84 = str39;
                                                                    final String str85 = str44;
                                                                    if (cq7.w1(i14).O0(Long.valueOf(O03.linked_monoforum_id)) == null) {
                                                                        TLMethod_channels_getFullChannel tLMethod_channels_getFullChannel = new TLMethod_channels_getFullChannel();
                                                                        tLMethod_channels_getFullChannel.channel = cq7.k1(O03);
                                                                        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i14);
                                                                        final String str86 = str36;
                                                                        final String str87 = str40;
                                                                        final String str88 = str45;
                                                                        final j31 j31Var5 = j31Var3;
                                                                        final String str89 = str41;
                                                                        final int i27 = z23 ? 1 : 0;
                                                                        connectionsManager3.sendRequest(tLMethod_channels_getFullChannel, new RequestDelegate() { // from class: xc6
                                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                                String str90 = LaunchActivity.I1;
                                                                                final LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                final int i28 = i14;
                                                                                final TLRPC.Chat chat2 = O03;
                                                                                final mc6 mc6Var10 = mc6Var9;
                                                                                final String str91 = str52;
                                                                                final String str92 = str57;
                                                                                final String str93 = str89;
                                                                                final String str94 = str85;
                                                                                final String str95 = str88;
                                                                                final String str96 = str38;
                                                                                final String str97 = str43;
                                                                                final String str98 = str84;
                                                                                final String str99 = str42;
                                                                                final String str100 = str65;
                                                                                final String str101 = str66;
                                                                                final String str102 = str87;
                                                                                final boolean z32 = z14;
                                                                                final Integer num10 = num9;
                                                                                final Long l8 = l6;
                                                                                final Long l9 = l3;
                                                                                final Integer num11 = num7;
                                                                                final String str103 = str83;
                                                                                final HashMap hashMap3 = hashMap2;
                                                                                final String str104 = str68;
                                                                                final String str105 = str69;
                                                                                final String str106 = str70;
                                                                                final String str107 = str71;
                                                                                final TLRPC.TL_wallPaper tL_wallPaper3 = tL_wallPaper2;
                                                                                final String str108 = str72;
                                                                                final String str109 = str73;
                                                                                final String str110 = str74;
                                                                                final String str111 = str54;
                                                                                final boolean z33 = z21;
                                                                                final String str112 = str55;
                                                                                boolean z34 = i27;
                                                                                final int i29 = i24;
                                                                                final String str113 = str75;
                                                                                final String str114 = str76;
                                                                                final String str115 = str77;
                                                                                final String str116 = str56;
                                                                                final String str117 = str86;
                                                                                final j31 j31Var6 = j31Var5;
                                                                                final boolean z35 = z24;
                                                                                final int i30 = i20;
                                                                                final boolean z36 = z20;
                                                                                final int i31 = i21;
                                                                                final int i32 = i11;
                                                                                final String str118 = str78;
                                                                                final String str119 = str79;
                                                                                final boolean z37 = z25;
                                                                                final String str120 = str80;
                                                                                final boolean z38 = z26;
                                                                                final boolean z39 = z27;
                                                                                final boolean z40 = z28;
                                                                                final boolean z41 = z29;
                                                                                final boolean z42 = z30;
                                                                                final String str121 = str81;
                                                                                final Integer num12 = num8;
                                                                                final boolean z43 = z31;
                                                                                final byte[] bArr4 = bArr3;
                                                                                final int i33 = z34 ? 1 : 0;
                                                                                cn.g3(new Runnable() { // from class: hd6
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        String str122 = LaunchActivity.I1;
                                                                                        TLObject tLObject2 = tLObject;
                                                                                        boolean z44 = tLObject2 instanceof TLRPC.TL_messages_chatFull;
                                                                                        mc6 mc6Var11 = mc6Var10;
                                                                                        if (!z44) {
                                                                                            try {
                                                                                                mc6Var11.run();
                                                                                                return;
                                                                                            } catch (Exception e4) {
                                                                                                rk4.g(e4, true);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject2;
                                                                                        int i34 = i28;
                                                                                        cq7.w1(i34).p4(tL_messages_chatFull.users, false);
                                                                                        cq7.w1(i34).i4(tL_messages_chatFull.chats, false);
                                                                                        qs7.a0(i34).q1(tL_messages_chatFull.users, tL_messages_chatFull.chats, false, true);
                                                                                        if (cq7.w1(i34).O0(Long.valueOf(chat2.linked_monoforum_id)) == null) {
                                                                                            try {
                                                                                                mc6Var11.run();
                                                                                                return;
                                                                                            } catch (Exception e5) {
                                                                                                rk4.g(e5, true);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                        String str123 = str91;
                                                                                        String str124 = str92;
                                                                                        String str125 = str93;
                                                                                        String str126 = str94;
                                                                                        String str127 = str95;
                                                                                        String str128 = str96;
                                                                                        String str129 = str97;
                                                                                        String str130 = str98;
                                                                                        String str131 = str99;
                                                                                        String str132 = str100;
                                                                                        String str133 = str101;
                                                                                        String str134 = str102;
                                                                                        boolean z45 = z32;
                                                                                        Integer num13 = num10;
                                                                                        Long l10 = l8;
                                                                                        Long l11 = l9;
                                                                                        Integer num14 = num11;
                                                                                        String str135 = str103;
                                                                                        HashMap hashMap4 = hashMap3;
                                                                                        String str136 = str104;
                                                                                        String str137 = str105;
                                                                                        String str138 = str106;
                                                                                        String str139 = str107;
                                                                                        TLRPC.TL_wallPaper tL_wallPaper4 = tL_wallPaper3;
                                                                                        String str140 = str108;
                                                                                        String str141 = str109;
                                                                                        String str142 = str110;
                                                                                        String str143 = str111;
                                                                                        boolean z46 = z33;
                                                                                        String str144 = str112;
                                                                                        boolean z47 = i33;
                                                                                        launchActivity7.C0(i34, str123, str124, str125, str126, str127, str128, str129, str130, str131, str132, str133, str134, z45, num13, l10, l11, num14, str135, hashMap4, str136, str137, str138, str139, tL_wallPaper4, str140, str141, str142, str143, z46, str144, z47 ? 1 : 0, i29, str113, str114, str115, str116, str117, j31Var6, z35, i30, z36, i31, i32, str118, str119, z37, str120, z38, z39, z40, z41, z42, str121, num12, z43, bArr4);
                                                                                    }
                                                                                });
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    num5 = num9;
                                                                    mc6Var7 = mc6Var9;
                                                                    str46 = str54;
                                                                    str47 = str55;
                                                                    i15 = i24;
                                                                    i16 = i11;
                                                                    str48 = str45;
                                                                    launchActivity2 = launchActivity5;
                                                                    l4 = l5;
                                                                    bArr2 = bArr3;
                                                                    bundle3.putLong("chat_id", O03.linked_monoforum_id);
                                                                    j = -O03.linked_monoforum_id;
                                                                }
                                                                mc6Var4 = mc6Var7;
                                                            } else {
                                                                i14 = i13;
                                                                num5 = num4;
                                                                String str90 = str40;
                                                                str46 = str54;
                                                                str47 = str55;
                                                                i15 = i24;
                                                                i16 = i11;
                                                                str48 = str45;
                                                                l4 = l5;
                                                                mc6Var4 = mc6Var9;
                                                                bArr2 = bArr3;
                                                                bundle3.putLong("user_id", l4.longValue());
                                                                long longValue4 = l4.longValue();
                                                                if (str90 != null) {
                                                                    if (str90.startsWith("@")) {
                                                                        str90 = " ".concat(str90);
                                                                    }
                                                                    bundle3.putString("start_text", str90);
                                                                }
                                                                j = longValue4;
                                                            }
                                                            if (str48 == null || b23 == null || !b23.bot) {
                                                                z15 = false;
                                                            } else {
                                                                bundle3.putString("botUser", str48);
                                                                z15 = true;
                                                            }
                                                            if (launchActivity2.a1) {
                                                                launchActivity2.a1 = false;
                                                                bundle3.putBoolean("premium_bot", true);
                                                            }
                                                            if (num5 != null) {
                                                                bundle3.putInt("message_id", num5.intValue());
                                                                if (num8 != null) {
                                                                    bundle3.putInt("task_id", num8.intValue());
                                                                }
                                                                if (bArr2 != null) {
                                                                    bundle3.putByteArray("poll_option_id", bArr2);
                                                                }
                                                            }
                                                            if (str46 != null) {
                                                                bundle3.putString("voicechat", str46);
                                                            }
                                                            byte[] bArr4 = bArr2;
                                                            if (z21) {
                                                                bundle3.putBoolean("videochat", true);
                                                            }
                                                            if (str47 != null) {
                                                                bundle3.putString("livestream", str47);
                                                            }
                                                            if (i15 >= 0) {
                                                                bundle3.putInt("video_timestamp", i15);
                                                            }
                                                            if (str76 != null) {
                                                                str49 = str76;
                                                                bundle3.putString("attach_bot", str49);
                                                            } else {
                                                                str49 = str76;
                                                            }
                                                            if (str75 != null) {
                                                                z16 = z15;
                                                                bundle3.putString("attach_bot_start_command", str75);
                                                            } else {
                                                                z16 = z15;
                                                            }
                                                            e eVar4 = (arrayList3.isEmpty() || str46 != null) ? null : (e) y50.g(1, arrayList3);
                                                            if (eVar4 == null || cq7.w1(i14).C(bundle3, eVar4, null, null)) {
                                                                boolean z32 = (eVar4 instanceof wx1) && ((wx1) eVar4).a() == j;
                                                                if (z16 && z32) {
                                                                    ArrayList arrayList6 = new ArrayList();
                                                                    ArrayList<vi0> arrayList7 = eVar4.sheetsStack;
                                                                    if (arrayList7 != null) {
                                                                        arrayList6.addAll(arrayList7);
                                                                    }
                                                                    if ((eVar4.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar4.getParentLayout()).v()) != null && v != eVar4 && (arrayList4 = v.sheetsStack) != null) {
                                                                        arrayList6.addAll(arrayList4);
                                                                    }
                                                                    int size = arrayList6.size();
                                                                    int i28 = 0;
                                                                    while (i28 < size) {
                                                                        Object obj2 = arrayList6.get(i28);
                                                                        i28++;
                                                                    }
                                                                    ArrayList arrayList8 = new ArrayList(rz0.e1);
                                                                    int size2 = arrayList8.size();
                                                                    int i29 = 0;
                                                                    while (i29 < size2) {
                                                                        Object obj3 = arrayList8.get(i29);
                                                                        i29++;
                                                                        rz0 rz0Var = (rz0) obj3;
                                                                        if (rz0Var.M == j) {
                                                                            rz0Var.m(true);
                                                                        }
                                                                    }
                                                                    wx1 wx1Var3 = (wx1) eVar4;
                                                                    if (wx1Var3.D8 != 0) {
                                                                        wx1Var3.getMessagesController().S4(str48, wx1Var3.f);
                                                                    } else {
                                                                        wx1Var3.i7 = true;
                                                                        cq7 messagesController = wx1Var3.getMessagesController();
                                                                        TLRPC.User user = wx1Var3.f;
                                                                        wx1Var3.C8 = str48;
                                                                        messagesController.S4(str48, user);
                                                                        wx1Var3.cd(false);
                                                                    }
                                                                } else {
                                                                    if (str49 == null || !z32) {
                                                                        long j3 = -j;
                                                                        TLRPC.Chat O04 = cq7.w1(launchActivity2.S).O0(Long.valueOf(j3));
                                                                        if (z29 || i16 > 0) {
                                                                            try {
                                                                                mc6Var4.run();
                                                                            } catch (Exception e4) {
                                                                                rk4.g(e4, true);
                                                                            }
                                                                            if (launchActivity2.isFinishing()) {
                                                                                return;
                                                                            }
                                                                            Bundle bundle4 = new Bundle();
                                                                            if (l4.longValue() < 0) {
                                                                                bundle4.putLong("chat_id", -l4.longValue());
                                                                            } else {
                                                                                bundle4.putLong("user_id", l4.longValue());
                                                                            }
                                                                            if (i16 > 0) {
                                                                                bundle4.putBoolean("open_gifts", true);
                                                                                bundle4.putInt("open_gifts_collection", i16);
                                                                                if (l4.longValue() == yuc.h(launchActivity2.S).e()) {
                                                                                    bundle4.putBoolean("my_profile", true);
                                                                                }
                                                                            }
                                                                            e m0 = i16 > 0 ? null : mu0.m0(launchActivity2.S, l4.longValue());
                                                                            dx5 O = launchActivity2.O();
                                                                            if (m0 == null) {
                                                                                m0 = new ProfileActivity(bundle4, null);
                                                                            }
                                                                            ((ActionBarLayout) O).S(m0);
                                                                            return;
                                                                        }
                                                                        if (O04 == null || !O04.forum) {
                                                                            String str91 = str47;
                                                                            long j4 = j;
                                                                            Integer num10 = num5;
                                                                            cq7.w1(i14).s0(j4, num10 == null ? 0 : num10.intValue(), new we6(launchActivity2, mc6Var4, str91, eVar4, j4, num10, bundle3));
                                                                            return;
                                                                        }
                                                                        Long valueOf = (l3 != null || num5 == null) ? l3 : Long.valueOf(num5.intValue());
                                                                        if (valueOf != null && valueOf.longValue() != 0) {
                                                                            launchActivity2.m0(j, num5, null, num8, bArr4, new yc6(mc6Var4, (byte) 0), 0, -1);
                                                                            return;
                                                                        }
                                                                        mc6 mc6Var10 = mc6Var4;
                                                                        Bundle j5 = jz6.j(j3, "chat_id");
                                                                        if (str46 != null) {
                                                                            j5.putString("voicechat", str46);
                                                                        }
                                                                        if (z21) {
                                                                            j5.putBoolean("videochat", true);
                                                                        }
                                                                        launchActivity2.u0(gjc.O0(launchActivity2, j5));
                                                                        try {
                                                                            mc6Var10.run();
                                                                            return;
                                                                        } catch (Exception e5) {
                                                                            rk4.g(e5, true);
                                                                            return;
                                                                        }
                                                                    }
                                                                    wx1 wx1Var4 = (wx1) eVar4;
                                                                    wx1Var4.getClass();
                                                                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                                                                    tLMethod_contacts_resolveUsername.username = str49;
                                                                    wx1Var4.getConnectionsManager().sendRequest(tLMethod_contacts_resolveUsername, new wp1(wx1Var4, (byte) 5));
                                                                }
                                                            }
                                                        } else {
                                                            int i30 = i13;
                                                            mc6Var4 = mc6Var9;
                                                            TLRPC.User b24 = cq7.w1(i30).b2(l5);
                                                            if (b24 == null || (b24.bot && b24.bot_nochats)) {
                                                                try {
                                                                    if (arrayList3.isEmpty()) {
                                                                        return;
                                                                    }
                                                                    b61.b0((e) arrayList3.get(arrayList3.size() - 1)).t(uo6.M0(2131753063, null), null).j();
                                                                    return;
                                                                } catch (Exception e6) {
                                                                    rk4.g(e6, true);
                                                                    return;
                                                                }
                                                            }
                                                            Bundle k = pl4.k(2, "onlySelect", "dialogsType", true);
                                                            k.putBoolean("resetDelegate", false);
                                                            k.putBoolean("closeFragment", false);
                                                            k.putBoolean("allowGroups", str38 != null);
                                                            k.putBoolean("allowChannels", str43 != null);
                                                            String str92 = TextUtils.isEmpty(str38) ? TextUtils.isEmpty(str43) ? null : str43 : str38;
                                                            eq3 eq3Var3 = new eq3(k);
                                                            eq3Var3.H2 = new wc6(launchActivity2, i30, b24, str39, str92, eq3Var3);
                                                            launchActivity2.u0(eq3Var3);
                                                        }
                                                    } else if (l5.longValue() < 0) {
                                                        mc6 mc6Var11 = mc6Var5;
                                                        int A0 = launchActivity4.A0(i12, mc6Var11, num6, num7, l7, null, null, cq7.w1(i12).O0(Long.valueOf(-l5.longValue())), null, null, 0, -1);
                                                        iArr2[0] = A0;
                                                        if (A0 != 0) {
                                                            return;
                                                        }
                                                        z12 = true;
                                                        mc6Var4 = mc6Var11;
                                                    }
                                                }
                                                mc6Var6 = mc6Var5;
                                                launchActivity2 = launchActivity4;
                                                arrayList3 = arrayList5;
                                                num4 = num6;
                                                l3 = l7;
                                                i13 = i12;
                                                final mc6 mc6Var92 = mc6Var6;
                                                if (str37 == null) {
                                                }
                                            } else {
                                                TLRPC.User b25 = cq7.w1(i12).b2(l5);
                                                if (b25 == null || !b25.bot) {
                                                    z19 = true;
                                                    r13 = 0;
                                                    b0 = b61.b0((e) y50.g(1, arrayList5));
                                                    i17 = 2131752929;
                                                } else if (b25.bot_attach_menu) {
                                                    long longValue5 = l5.longValue();
                                                    TLMethod_messages_getAttachMenuBot tLMethod_messages_getAttachMenuBot2 = new TLMethod_messages_getAttachMenuBot();
                                                    cq7 w12 = cq7.w1(i12);
                                                    tLMethod_messages_getAttachMenuBot2.bot = w12.u1(w12.b2(l5));
                                                    ConnectionsManager.getInstance(i12).sendRequest(tLMethod_messages_getAttachMenuBot2, new tu0(launchActivity, i12, str36, str77, b25, str75, longValue5));
                                                    z19 = true;
                                                    mc6Var4 = mc6Var5;
                                                    z12 = z19;
                                                } else {
                                                    z19 = true;
                                                    b0 = b61.b0((e) y50.g(1, arrayList5));
                                                    i17 = 2131753064;
                                                    r13 = 0;
                                                }
                                                bxb.v(r13, i17, b0, r13);
                                                mc6Var4 = mc6Var5;
                                                z12 = z19;
                                            }
                                            mc6Var4.run();
                                            return;
                                        }
                                        TLRPC.User b26 = cq7.w1(i12).b2(l5);
                                        if (b26 != null && b26.bot) {
                                            cq7.w1(i12).M3(null, b26, str36, 0, j31Var3, z26, z27);
                                        }
                                        mc6Var4 = mc6Var5;
                                        z12 = true;
                                        mc6Var4.run();
                                        return;
                                    }
                                    str38 = str61;
                                    str39 = str63;
                                    str40 = str67;
                                    str41 = str58;
                                    launchActivity = launchActivity3;
                                    str37 = str53;
                                    z14 = z22;
                                    str36 = str82;
                                    str43 = str62;
                                    str42 = str64;
                                    j31Var3 = j31Var4;
                                }
                                str44 = str59;
                                i10 = i23;
                                mc6Var5 = mc6Var8;
                                i11 = i25;
                                if (z25) {
                                }
                                if (str36 != null) {
                                }
                                z12 = true;
                                mc6Var4.run();
                                return;
                            }
                            mc6Var4.run();
                            return;
                        } catch (Exception e7) {
                            rk4.g(e7, z12);
                            return;
                        }
                        mc6Var4 = mc6Var8;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof wx1) {
                                ((wx1) R).bc();
                            }
                            Typeface typeface = cn.a;
                            try {
                                Double.parseDouble(str52);
                                z13 = true;
                            } catch (NumberFormatException unused2) {
                                z13 = false;
                            }
                            if (z13) {
                                b61.b0(R).t(uo6.M0(2131747750, null), null).j();
                            } else {
                                b61.b0(R).t(uo6.M0(2131747703, null), null).j();
                            }
                        }
                        z12 = true;
                    }
                };
                j31Var2 = j31Var2;
                e2.a(str, str31, cxcVar);
                iArr = iArr2;
                efVar = efVar4;
                b = 0;
                mc6Var = null;
                if (iArr[b] != 0) {
                }
            }
        }
        i7 = i;
        b = 0;
        iArr = iArr2;
        mc6Var = null;
        efVar = efVar4;
        if (iArr[b] != 0) {
        }
    }

    public final void D(int i) {
        Q1 = this;
        Set set = n90.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - xwa.F) >= 86400) {
            xwa.F = currentTimeMillis;
            Utilities.f.b(new cf(currentTimeMillis, (Object) mk4.k(4), (byte) 6));
        }
        if (e41.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - xwa.G) >= 3600) {
                xwa.G = currentTimeMillis2;
                Utilities.f.b(new az0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT < 26 || i != 0) && !this.C1) {
            Utilities.e.c(new iz1(this, i, (byte) 2), 2000L);
        }
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        u01 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        if (!cn.S1() || this.u0 == null) {
            return;
        }
        Boolean bool = cn.L;
        if (bool != null) {
            if (bool.booleanValue() != (org.telegram.messenger.a.b != null && org.telegram.messenger.a.b.getResources().getBoolean(R.bool.isTablet))) {
                return;
            }
        }
        if (cn.E || (cn.R1() && getResources().getConfiguration().orientation != 2)) {
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.u0.getFragmentStack();
            if (!fragmentStack.isEmpty()) {
                while (fragmentStack.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar = fragmentStack.get(0);
                    if (eVar instanceof wx1) {
                        wx1 wx1Var = (wx1) eVar;
                        wx1Var.q5 = true;
                        wx1Var.r5 = true;
                    }
                    eVar.onPause();
                    eVar.onFragmentDestroy();
                    eVar.setParentLayout(null);
                    fragmentStack.remove(eVar);
                    this.s0.b(-1, eVar);
                }
                cf8 cf8Var = this.C0;
                if (cf8Var == null || cf8Var.b.getVisibility() != 0) {
                    this.s0.W(true, true);
                }
            }
            this.u0.getView().setVisibility(8);
            this.x0.setVisibility(this.s0.getFragmentStack().isEmpty() ? 0 : 8);
            return;
        }
        this.Q0 = false;
        List<org.telegram.ui.ActionBar.e> fragmentStack2 = this.s0.getFragmentStack();
        if (fragmentStack2.size() >= 2) {
            while (1 < fragmentStack2.size()) {
                org.telegram.ui.ActionBar.e eVar2 = fragmentStack2.get(1);
                if (eVar2 instanceof wx1) {
                    wx1 wx1Var2 = (wx1) eVar2;
                    wx1Var2.q5 = true;
                    wx1Var2.r5 = true;
                }
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                eVar2.setParentLayout(null);
                fragmentStack2.remove(eVar2);
                this.u0.b(-1, eVar2);
            }
            cf8 cf8Var2 = this.C0;
            if (cf8Var2 == null || cf8Var2.b.getVisibility() != 0) {
                this.s0.W(true, true);
                this.u0.W(true, true);
            }
        }
        this.u0.getView().setVisibility(this.u0.getFragmentStack().isEmpty() ? 8 : 0);
        this.x0.setVisibility(this.u0.getFragmentStack().isEmpty() ? 0 : 8);
    }

    public final void F0() {
        int indexOfChild = this.B0.indexOfChild(this.B0.indexOfChild(this.v0) != -1 ? this.v0 : this.s0.getView());
        if (indexOfChild != -1) {
            this.B0.removeViewAt(indexOfChild);
        }
        if (cn.S1()) {
            getWindow().setSoftInputMode(16);
            ef6 ef6Var = new ef6(this, this);
            this.v0 = ef6Var;
            zx3 zx3Var = this.B0;
            if (indexOfChild != -1) {
                zx3Var.addView(ef6Var, indexOfChild, eff.c(-1.0f, -1));
            } else {
                zx3Var.addView(ef6Var, eff.c(-1.0f, -1));
            }
            yb1 yb1Var = new yb1(this, null);
            this.x0 = yb1Var;
            yb1Var.setOccupyStatusBar(false);
            this.x0.O(d7c.q0());
            this.v0.addView(this.x0, eff.w(-1, -1));
            ViewGroup viewGroup = (ViewGroup) this.s0.getView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.s0.getView());
            }
            this.v0.addView(this.s0.getView());
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.u0 = actionBarLayout;
            actionBarLayout.X0 = true;
            actionBarLayout.setFragmentStack(this.j0);
            this.u0.setDelegate(this);
            this.v0.addView(this.u0.getView());
            FrameLayout frameLayout = new FrameLayout(this);
            this.w0 = frameLayout;
            ArrayList arrayList = this.i0;
            frameLayout.setVisibility(arrayList.isEmpty() ? 8 : 0);
            this.w0.setBackgroundColor(1056964608);
            this.v0.addView(this.w0);
            this.w0.setOnTouchListener(new c7(this, r5));
            this.w0.setOnClickListener(new q30((byte) 9));
            ActionBarLayout actionBarLayout2 = new ActionBarLayout(this, false);
            this.t0 = actionBarLayout2;
            actionBarLayout2.W0 = true;
            actionBarLayout2.setRemoveActionBarExtraHeight(true);
            this.t0.setBackgroundView(this.w0);
            this.t0.setUseAlphaAnimations(true);
            this.t0.setFragmentStack(arrayList);
            this.t0.setDelegate(this);
            this.t0.setDrawerLayoutContainer(this.B0);
            ViewGroup view = this.t0.getView();
            view.setVisibility(arrayList.isEmpty() ? (byte) 8 : (byte) 0);
            this.v0.addView(view);
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.s0.getView().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.s0.getView());
            }
            this.s0.setFragmentStack(this.h0);
            zx3 zx3Var2 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild != -1) {
                zx3Var2.addView(actionBarLayout3.getView(), indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                zx3Var2.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        y9f.a(this, xwa.t1, false);
    }

    public final void G() {
        ActionBarLayout actionBarLayout;
        if (this.s0 == null || this.o1 || !yuc.h(this.S).o()) {
            return;
        }
        boolean z = k3b.n(this.S).a;
        List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
        boolean z2 = !fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof e3b);
        if (!z2 && cn.S1() && (actionBarLayout = this.t0) != null) {
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
            z2 = fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof e3b);
        }
        if (z != z2) {
            if (cn.S1()) {
                this.t0.Z();
                this.u0.Z();
                if (!this.Q0) {
                    if (this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    this.u0.getView().setVisibility(8);
                }
                this.t0.getView().setVisibility(8);
            }
            this.s0.Z();
            this.s0.b(-3, z ? new e3b(null) : new pw6());
            this.s0.W(true, true);
            if (cn.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
        }
    }

    public final ef G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            ef o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new ch(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        ux1 ux1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        org.telegram.ui.ActionBar.e eVar = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) y50.g(1, arrayList) : null;
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            eVar = arrayList.size() > 1 ? (org.telegram.ui.ActionBar.e) y50.g(2, arrayList) : null;
        }
        if (eVar != null) {
            eVar.hasForceLightStatusBar();
        }
        if (z2) {
            if (eVar != null) {
                z4 = eVar.isLightStatusBar();
                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                    ActionBarLayout actionBarLayout = (ActionBarLayout) eVar.getParentLayout();
                    if (actionBarLayout.v() == null || actionBarLayout.v().getLastSheet() == null) {
                        ArrayList<vi0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            vi0 vi0Var = (vi0) y50.g(1, eVar.sheetsStack);
                            if (vi0Var.s()) {
                                z4 = vi0Var.f();
                            }
                        }
                    } else {
                        vi0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    }
                }
            } else {
                z4 = mr2.h(d7c.v0(null, d7c.m8, true)) > 0.699999988079071d;
            }
            cn.o3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            int v0 = (eVar == null || !z) ? d7c.v0(null, d7c.U6, true) : eVar.getNavigationBarColor();
            if (eVar instanceof wx1) {
                wx1 wx1Var = (wx1) eVar;
                if (!wx1Var.Nc || (wx1Var.w.s != 1 && ((ux1Var = wx1Var.Ma) == null || !ux1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                r94 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        vi0 vi0Var2 = v.sheetsStack.get(i);
                        if (vi0Var2.x()) {
                            v0 = vi0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = rz0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((rz0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || cn.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            cn.l3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I(boolean z) {
        dh2 dh2Var;
        long j;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = false;
        if (sharedInstance == null || (dh2Var = sharedInstance.groupCall) == null) {
            this.p0 = false;
            return;
        }
        boolean z3 = this.p0;
        TLRPC.InputPeer groupCallPeer = sharedInstance.getGroupCallPeer();
        if (groupCallPeer != null) {
            j = groupCallPeer.user_id;
            if (j == 0) {
                long j2 = groupCallPeer.chat_id;
                if (j2 == 0) {
                    j2 = groupCallPeer.channel_id;
                }
                j = -j2;
            }
        } else {
            j = yuc.h(this.S).n;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(j);
        boolean z4 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted) ? false : true;
        if (z4 && groupCallParticipant.raise_hand_rating != 0) {
            z2 = true;
        }
        this.p0 = z2;
        if (z || !z3 || z2 || z4 || ul5.r5 != null) {
            return;
        }
        O0(38);
    }

    public final void I0(x15 x15Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = this.j0;
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = this.h0;
                eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) y50.g(1, arrayList3) : null;
            } else {
                eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList2);
            }
        } else {
            eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList);
        }
        if (b61.a(eVar)) {
            x15Var.a(b61.b0(eVar)).j();
        }
    }

    @Override // yp3
    public final boolean J() {
        ArrayList arrayList = this.Y;
        return (arrayList != null && arrayList.size() == 1) || this.V != null;
    }

    public final void J0() {
        boolean z;
        byte b;
        boolean z2;
        ro6 ro6Var;
        if (!yuc.h(this.S).o()) {
            return;
        }
        try {
            if (this.K0 || org.telegram.messenger.a.x) {
                return;
            }
            String string = cq7.g1().getString("language_showed2", "");
            final String str = cq7.w1(this.S).y3;
            if (string.equals(str)) {
                if (e41.a) {
                    rk4.b("alert already showed for ".concat(string));
                    return;
                }
                return;
            }
            final ro6[] ro6VarArr = new ro6[2];
            byte b2 = 0;
            String str2 = str.contains("-") ? str.split("-")[0] : str;
            String str3 = "in".equals(str2) ? "id" : "iw".equals(str2) ? "he" : "jw".equals(str2) ? "jv" : null;
            int i = 0;
            while (true) {
                if (i >= uo6.D0().J.size()) {
                    b = b2;
                    z2 = true;
                    break;
                }
                try {
                    ro6 ro6Var2 = (ro6) uo6.D0().J.get(i);
                    b = b2;
                    z2 = true;
                    z2 = true;
                    try {
                        if (ro6Var2.c.equals("en")) {
                            ro6VarArr[b] = ro6Var2;
                        }
                        if (ro6Var2.c.replace("_", "-").equals(str) || ro6Var2.c.equals(str2) || ro6Var2.c.equals(str3)) {
                            ro6VarArr[1] = ro6Var2;
                        }
                        if (ro6VarArr[b] != null && ro6VarArr[1] != null) {
                            break;
                        }
                        i++;
                        b2 = b;
                    } catch (Exception e) {
                        e = e;
                        z = z2;
                        rk4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    z = z2;
                    rk4.g(e, z);
                    return;
                }
            }
            ro6 ro6Var3 = ro6VarArr[b];
            if (ro6Var3 == null || (ro6Var = ro6VarArr[z2 ? 1 : 0]) == null || ro6Var3 == ro6Var) {
                return;
            }
            if (e41.a) {
                rk4.b("show lang alert for " + ro6VarArr[b].b() + " and " + ro6VarArr[z2 ? 1 : 0].b());
            }
            this.L0 = null;
            this.M0 = null;
            boolean z3 = z2 ? 1 : 0;
            this.K0 = z3;
            TLMethod_langpack_getStrings tLMethod_langpack_getStrings = new TLMethod_langpack_getStrings();
            tLMethod_langpack_getStrings.lang_pack = "android";
            tLMethod_langpack_getStrings.lang_code = ro6VarArr[z3 ? 1 : 0].c();
            tLMethod_langpack_getStrings.keys.add("English");
            tLMethod_langpack_getStrings.keys.add("ChooseYourLanguage");
            tLMethod_langpack_getStrings.keys.add("ChooseYourLanguageOther");
            tLMethod_langpack_getStrings.keys.add("ChangeLanguageLater");
            final byte b3 = b;
            ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_langpack_getStrings, new RequestDelegate(this) { // from class: ee6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    int i2 = 0;
                    switch (b3) {
                        case 0:
                            String str4 = LaunchActivity.I1;
                            final HashMap hashMap = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector = (Vector) tLObject;
                                while (i2 < vector.objects.size()) {
                                    TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(i2);
                                    hashMap.put(langPackString.key, langPackString.value);
                                    i2++;
                                }
                            }
                            final byte b4 = 1;
                            final LaunchActivity launchActivity = this.b;
                            final ro6[] ro6VarArr2 = ro6VarArr;
                            final String str5 = str;
                            cn.g3(new Runnable() { // from class: se6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    String str6 = str5;
                                    ro6[] ro6VarArr3 = ro6VarArr2;
                                    HashMap hashMap2 = hashMap;
                                    LaunchActivity launchActivity2 = launchActivity;
                                    switch (b5) {
                                        case 0:
                                            String str7 = LaunchActivity.I1;
                                            launchActivity2.M0 = hashMap2;
                                            if (launchActivity2.L0 != null) {
                                                launchActivity2.K0(ro6VarArr3[1], ro6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity2.L0 = hashMap2;
                                            if (launchActivity2.M0 != null) {
                                                launchActivity2.K0(ro6VarArr3[1], ro6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            String str6 = LaunchActivity.I1;
                            final HashMap hashMap2 = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector2 = (Vector) tLObject;
                                while (i2 < vector2.objects.size()) {
                                    TLRPC.LangPackString langPackString2 = (TLRPC.LangPackString) vector2.objects.get(i2);
                                    hashMap2.put(langPackString2.key, langPackString2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 0;
                            final LaunchActivity launchActivity2 = this.b;
                            final ro6[] ro6VarArr3 = ro6VarArr;
                            final String str7 = str;
                            cn.g3(new Runnable() { // from class: se6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    ro6[] ro6VarArr32 = ro6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            }, 8);
            TLMethod_langpack_getStrings tLMethod_langpack_getStrings2 = new TLMethod_langpack_getStrings();
            tLMethod_langpack_getStrings2.lang_pack = "android";
            tLMethod_langpack_getStrings2.lang_code = ro6VarArr[b3].c();
            tLMethod_langpack_getStrings2.keys.add("English");
            tLMethod_langpack_getStrings2.keys.add("ChooseYourLanguage");
            tLMethod_langpack_getStrings2.keys.add("ChooseYourLanguageOther");
            tLMethod_langpack_getStrings2.keys.add("ChangeLanguageLater");
            final byte b4 = 1;
            ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_langpack_getStrings2, new RequestDelegate(this) { // from class: ee6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    int i2 = 0;
                    switch (b4) {
                        case 0:
                            String str4 = LaunchActivity.I1;
                            final HashMap hashMap = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector = (Vector) tLObject;
                                while (i2 < vector.objects.size()) {
                                    TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(i2);
                                    hashMap.put(langPackString.key, langPackString.value);
                                    i2++;
                                }
                            }
                            final byte b42 = 1;
                            final LaunchActivity launchActivity = this.b;
                            final ro6[] ro6VarArr2 = ro6VarArr;
                            final String str5 = str;
                            cn.g3(new Runnable() { // from class: se6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b42;
                                    String str62 = str5;
                                    ro6[] ro6VarArr32 = ro6VarArr2;
                                    HashMap hashMap22 = hashMap;
                                    LaunchActivity launchActivity22 = launchActivity;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            String str6 = LaunchActivity.I1;
                            final HashMap hashMap2 = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector2 = (Vector) tLObject;
                                while (i2 < vector2.objects.size()) {
                                    TLRPC.LangPackString langPackString2 = (TLRPC.LangPackString) vector2.objects.get(i2);
                                    hashMap2.put(langPackString2.key, langPackString2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 0;
                            final LaunchActivity launchActivity2 = this.b;
                            final ro6[] ro6VarArr3 = ro6VarArr;
                            final String str7 = str;
                            cn.g3(new Runnable() { // from class: se6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    ro6[] ro6VarArr32 = ro6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(ro6VarArr32[1], ro6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            }, 8);
        } catch (Exception e3) {
            e = e3;
            z = true;
        }
    }

    public final void K() {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((org.telegram.ui.ActionBar.e) obj).onFragmentDestroy();
        }
        arrayList.clear();
        if (cn.S1()) {
            ArrayList arrayList2 = this.i0;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ((org.telegram.ui.ActionBar.e) obj2).onFragmentDestroy();
            }
            arrayList2.clear();
            ArrayList arrayList3 = this.j0;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((org.telegram.ui.ActionBar.e) obj3).onFragmentDestroy();
            }
            arrayList3.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0008, B:6:0x0024, B:9:0x005d, B:12:0x0067, B:15:0x006f, B:18:0x0081, B:21:0x008a, B:25:0x00be, B:28:0x0088, B:31:0x00e0), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(ro6 ro6Var, ro6 ro6Var2, String str) {
        boolean z;
        boolean z2;
        int i;
        ro6 ro6Var3;
        ro6 ro6Var4;
        int i2;
        boolean z3 = true;
        try {
            this.K0 = false;
            ro6 ro6Var5 = ro6Var;
            if (!ro6Var5.j) {
                try {
                    if (!uo6.D0().B.h()) {
                        z2 = false;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = U(2131752031, "ChooseYourLanguage", this.L0);
                        efVar.W = U(2131752031, "ChooseYourLanguage", this.M0);
                        LinearLayout linearLayout = new LinearLayout(this);
                        linearLayout.setOrientation(1);
                        cc6[] cc6VarArr = new cc6[2];
                        String U = U(2131751050, "English", this.L0);
                        if (z2) {
                            ro6Var3 = ro6Var2;
                            ro6Var4 = ro6Var5;
                        } else {
                            ro6Var4 = ro6Var2;
                            ro6Var3 = ro6Var5;
                        }
                        ro6[] ro6VarArr = {ro6Var3, ro6Var4};
                        if (!z2) {
                            ro6Var5 = ro6Var2;
                        }
                        ro6[] ro6VarArr2 = {ro6Var5};
                        i2 = 0;
                        for (i = 2; i2 < i; i = 2) {
                            cc6 cc6Var = new cc6(this);
                            cc6VarArr[i2] = cc6Var;
                            ro6 ro6Var6 = ro6VarArr[i2];
                            String str2 = ro6Var6 == ro6Var2 ? U : null;
                            cc6Var.b.setText(str2 != null ? str2 : ro6Var6.a);
                            cc6Var.c.setText(ro6Var6.b);
                            cc6Var.e = ro6Var6;
                            cc6Var.d = z3;
                            cc6VarArr[i2].setTag(Integer.valueOf(i2));
                            cc6 cc6Var2 = cc6VarArr[i2];
                            int i3 = d7c.C5;
                            f8c.R(cc6Var2, d7c.d0(d7c.v0(null, i3, false), 2, -1), null, f8c.M(i3), null);
                            cc6VarArr[i2].a.a(i2 == 0, false);
                            linearLayout.addView(cc6VarArr[i2], eff.o(-1, 50));
                            cc6VarArr[i2].setOnClickListener(new o46(ro6VarArr2, cc6VarArr, (byte) 5));
                            i2++;
                            z3 = true;
                        }
                        cc6 cc6Var3 = new cc6(this);
                        String U2 = U(2131752030, "ChooseYourLanguageOther", this.L0);
                        String U3 = U(2131752030, "ChooseYourLanguageOther", this.M0);
                        cc6Var3.b.setText(U2);
                        cc6Var3.c.setText(U3);
                        cc6Var3.a.a(false, false);
                        cc6Var3.e = null;
                        cc6Var3.d = false;
                        int i4 = d7c.C5;
                        k3a d0 = d7c.d0(d7c.v0(null, i4, false), 2, -1);
                        b8c M = f8c.M(i4);
                        cc6Var3.setBackground(d0);
                        f8c.j(cc6Var3, d0, null, M, null);
                        cc6Var3.setOnClickListener(new w75(this, (byte) 22));
                        linearLayout.addView(cc6Var3, eff.o(-1, 50));
                        alertDialog$Builder.n(linearLayout);
                        alertDialog$Builder.g(uo6.M0(2131747396, null), new v44(this, ro6VarArr2, (byte) 16));
                        this.J0 = G0(alertDialog$Builder);
                        cq7.g1().edit().putString("language_showed2", str).commit();
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    rk4.g(e, z);
                    return;
                }
            }
            z2 = true;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.V = U(2131752031, "ChooseYourLanguage", this.L0);
            efVar2.W = U(2131752031, "ChooseYourLanguage", this.M0);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            cc6[] cc6VarArr2 = new cc6[2];
            String U4 = U(2131751050, "English", this.L0);
            if (z2) {
            }
            ro6[] ro6VarArr3 = {ro6Var3, ro6Var4};
            if (!z2) {
            }
            ro6[] ro6VarArr22 = {ro6Var5};
            i2 = 0;
            while (i2 < i) {
            }
            cc6 cc6Var32 = new cc6(this);
            String U22 = U(2131752030, "ChooseYourLanguageOther", this.L0);
            String U32 = U(2131752030, "ChooseYourLanguageOther", this.M0);
            cc6Var32.b.setText(U22);
            cc6Var32.c.setText(U32);
            cc6Var32.a.a(false, false);
            cc6Var32.e = null;
            cc6Var32.d = false;
            int i42 = d7c.C5;
            k3a d02 = d7c.d0(d7c.v0(null, i42, false), 2, -1);
            b8c M2 = f8c.M(i42);
            cc6Var32.setBackground(d02);
            f8c.j(cc6Var32, d02, null, M2, null);
            cc6Var32.setOnClickListener(new w75(this, (byte) 22));
            linearLayout2.addView(cc6Var32, eff.o(-1, 50));
            alertDialog$Builder2.n(linearLayout2);
            alertDialog$Builder2.g(uo6.M0(2131747396, null), new v44(this, ro6VarArr22, (byte) 16));
            this.J0 = G0(alertDialog$Builder2);
            cq7.g1().edit().putString("language_showed2", str).commit();
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    public final void L0(boolean z, boolean z2, int i, int i2, hg3 hg3Var) {
        if (this.B0 == null || isFinishing()) {
            return;
        }
        if (this.C0 == null) {
            this.C0 = new cf8(this);
        }
        xwa.v = true;
        int i3 = 0;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        uub.w();
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.s4()) {
            MediaController.x().l(true, true, false, false);
        }
        this.C0.show();
        bf8 bf8Var = this.C0.b;
        ArrayList arrayList = this.D0;
        arrayList.isEmpty();
        bf8Var.m(z2, i, i2, new mc6(this, hg3Var, (byte) 5));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            af8 af8Var = (af8) arrayList.get(i4);
            if (z) {
                arrayList.size();
            }
            af8Var.m(z2, i, i2, null);
        }
        xwa.A = true;
        mf mfVar = new mf(this, (byte) 4);
        this.C0.b.setDelegate(mfVar);
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((af8) obj).setDelegate(mfVar);
        }
        try {
            t48.n(yuc.w0).Y();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Type inference failed for: r13v3, types: [uo6] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList M(String str, String str2) {
        String str3;
        String lowerCase;
        TLRPC.User b2;
        cq7 w1 = cq7.w1(this.S);
        h03 r = h03.r(this.S);
        ArrayList arrayList = new ArrayList(r.i0);
        ArrayList arrayList2 = new ArrayList();
        String str4 = null;
        boolean z = false;
        if (str2 != null) {
            String i = an8.i(str2, false);
            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(i);
            if (tL_contact == null) {
                tL_contact = (TLRPC.TL_contact) r.p0.get(i.substring(Math.max(0, i.length() - 7)));
            }
            if (tL_contact != null) {
                TLRPC.User b22 = w1.b2(Long.valueOf(tL_contact.user_id));
                if (b22 == null || b22.self) {
                    str3 = null;
                    if (arrayList2.isEmpty() && str3 != null) {
                        lowerCase = str3.trim().toLowerCase();
                        if (!TextUtils.isEmpty(lowerCase)) {
                            ?? r7 = 1;
                            String S0 = uo6.D0().S0(lowerCase, true, false);
                            if (lowerCase.equals(S0) || S0.length() == 0) {
                                S0 = null;
                            }
                            String[] strArr = {lowerCase, S0};
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) arrayList.get(i2);
                                if (tL_contact2 != null && (b2 = w1.b2(Long.valueOf(tL_contact2.user_id))) != null && !b2.self) {
                                    char c = 3;
                                    String[] strArr2 = new String[3];
                                    strArr2[z ? 1 : 0] = h03.m(z ? 1 : 0, b2.first_name, b2.last_name).toLowerCase();
                                    String S02 = uo6.D0().S0(strArr2[z ? 1 : 0], r7, z);
                                    strArr2[r7] = S02;
                                    if (strArr2[z ? 1 : 0].equals(S02)) {
                                        strArr2[r7] = str4;
                                    }
                                    if (lvc.B(b2)) {
                                        strArr2[2] = uo6.M0(2131745828, str4).toLowerCase();
                                    } else if (b2.self) {
                                        strArr2[2] = uo6.M0(2131745463, str4).toLowerCase();
                                    }
                                    int i3 = z ? 1 : 0;
                                    int i4 = i3;
                                    boolean z2 = z;
                                    while (true) {
                                        if (i3 < 2) {
                                            String str5 = strArr[i3];
                                            if (str5 != null) {
                                                for (?? r6 = z2; r6 < c; r6++) {
                                                    String str6 = strArr2[r6];
                                                    if (str6 != null && (str6.startsWith(str5) || str6.contains(" ".concat(str5)))) {
                                                        i4 = 1;
                                                        break;
                                                    }
                                                    c = 3;
                                                }
                                                String p = lvc.p(b2);
                                                if (i4 == 0 && p != null && p.startsWith(str5)) {
                                                    i4 = 1;
                                                }
                                                if (i4 != 0) {
                                                    arrayList2.add(tL_contact2);
                                                    break;
                                                }
                                            }
                                            i3++;
                                            z2 = false;
                                            c = 3;
                                        }
                                    }
                                }
                                i2++;
                                str4 = null;
                                z = false;
                                r7 = 1;
                            }
                        }
                    }
                    return arrayList2;
                }
                arrayList2.add(tL_contact);
            }
        }
        str3 = str;
        if (arrayList2.isEmpty()) {
            lowerCase = str3.trim().toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
            }
        }
        return arrayList2;
    }

    public final void M0() {
        Dialog showDialog;
        Dialog dialog = this.p1;
        if ((dialog == null || !dialog.isShowing()) && !xwa.A) {
            int i = this.S;
            k3b n = k3b.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T == null || T.getParentActivity() == null || (T instanceof e3b)) {
                return;
            }
            TLRPC.User f = yuc.h(i).f();
            String k = (f == null || TextUtils.isEmpty(f.phone)) ? "" : bxb.k(new StringBuilder("+"), f.phone, an8.g());
            byte b = 1;
            if (n.p() && !this.r1) {
                this.r1 = true;
                this.p1 = e3b.j0(T);
                return;
            }
            int B = n.B();
            if (B == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131744865, null);
                alertDialog$Builder.a.X = cn.W2(uo6.a0(null, null, 2131744866, k));
                alertDialog$Builder.j(uo6.M0(2131744867, null), new he6(this, i, b));
                alertDialog$Builder.g(uo6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder.a);
                this.p1 = showDialog;
            } else {
                if (B != 1) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder2.a.V = uo6.M0(2131744856, null);
                alertDialog$Builder2.a.X = uo6.M0(2131744857, null);
                alertDialog$Builder2.j(uo6.M0(2131744852, null), new i6(T, (byte) 4));
                alertDialog$Builder2.g(uo6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder2.a);
                this.p1 = showDialog;
            }
            if (showDialog != null) {
                n.M = false;
                n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                Utilities.d.b(new f3b(n, (byte) 12));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        Object[] objArr = 0;
        if (this.E0 == null) {
            final q3c q3cVar = new q3c(this);
            f8c.h(d7c.X5, null, q3cVar);
            LinearLayout linearLayout = new LinearLayout(this);
            final byte b = 1;
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.logo_middle);
            linearLayout.addView(imageView, eff.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = d7c.A6;
            pl4.w(textView, i2, null, 1, 17.0f);
            textView.setText(uo6.M0(2131746348, null));
            linearLayout.addView(textView, eff.t(-2, -2, 3, 0, 20, 0, 0));
            tj6 tj6Var = new tj6(this, null);
            q3cVar.a = tj6Var;
            f8c.X(tj6Var, i2, null);
            f8c.G(tj6Var, d7c.D6, null);
            tj6Var.setTextSize(1, 15.0f);
            tj6Var.setOnLinkPressListener(new h19(q3cVar, b));
            tj6Var.setGravity(51);
            tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
            linearLayout.addView(tj6Var, eff.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            q3cVar.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            q3cVar.addView(scrollView, eff.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            q3cVar.addView(linearLayout2, eff.e(-1, -2, 80));
            d81 d81Var = new d81(null, this, true);
            d81Var.e();
            d81Var.setRoundRadius(24);
            d81Var.i(uo6.M0(2131751527, null), false, true);
            linearLayout2.addView(d81Var, eff.m(1.0f, 0, 48, 0, 8, 0));
            final Object[] objArr2 = objArr == true ? 1 : 0;
            d81Var.setOnClickListener(new View.OnClickListener() { // from class: n3c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr2;
                    q3c q3cVar2 = q3cVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = uo6.M0(2131743647, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            alertDialog$Builder.j(uo6.M0(2131751525, null), new o3c(q3cVar2, b3));
                            alertDialog$Builder.g(uo6.M0(2131753710, null), null);
                            efVar.X = uo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (q3cVar2.c.min_age_confirm == 0) {
                                q3cVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = uo6.M0(2131743427, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                alertDialog$Builder2.j(uo6.M0(2131754259, null), new o3c(q3cVar2, (byte) 1));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                efVar2.X = uo6.a0("TosAgeText", null, 2131743428, uo6.G(q3cVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            d81 d81Var2 = new d81(null, this, true);
            d81Var2.setRoundRadius(24);
            d81Var2.i(uo6.M0(2131754712, null), false, true);
            linearLayout2.addView(d81Var2, eff.m(1.0f, 0, 48, 8, 0, 0));
            d81Var2.setOnClickListener(new View.OnClickListener() { // from class: n3c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    q3c q3cVar2 = q3cVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = uo6.M0(2131743647, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            alertDialog$Builder.j(uo6.M0(2131751525, null), new o3c(q3cVar2, b3));
                            alertDialog$Builder.g(uo6.M0(2131753710, null), null);
                            efVar.X = uo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (q3cVar2.c.min_age_confirm == 0) {
                                q3cVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = uo6.M0(2131743427, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                alertDialog$Builder2.j(uo6.M0(2131754259, null), new o3c(q3cVar2, (byte) 1));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                efVar2.X = uo6.a0("TosAgeText", null, 2131743428, uo6.G(q3cVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            View view = new View(this);
            f8c.h(d7c.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            q3cVar.addView(view, layoutParams);
            ov ovVar = new ov((Object) q3cVar, (Object) linearLayout2, (Object) layoutParams, (Object) view, (byte) 26);
            WeakHashMap weakHashMap = b3d.a;
            t2d.i(q3cVar, ovVar);
            this.E0 = q3cVar;
            q3cVar.setAlpha(0.0f);
            this.B0.addView(this.E0, eff.c(-1.0f, -1));
            this.E0.setDelegate(new te6(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = yuc.h(i).d0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            yuc.h(i).d0 = tL_help_termsOfService;
            yuc.h(i).u(false);
        }
        q3c q3cVar2 = this.E0;
        if (q3cVar2.getVisibility() != 0) {
            q3cVar2.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        qh7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = cn.M(10.0f);
        int M2 = cn.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        g41 g41Var = new g41(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(g41Var, i4, i5, 33);
                    }
                }
            }
        }
        q3cVar2.a.setText(spannableStringBuilder);
        q3cVar2.c = tL_help_termsOfService;
        q3cVar2.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(cn.F).setListener(null).start();
    }

    public final dx5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        return !arrayList.isEmpty() ? (dx5) y50.g(1, arrayList) : actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || this.h0.isEmpty() || sharedInstance.groupCall == null) {
            return;
        }
        TLRPC.Chat chat = sharedInstance.getChat();
        org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
        if (eVar instanceof pw6) {
            eVar = ((pw6) eVar).j0();
        }
        UndoView undoView = null;
        if (eVar instanceof wx1) {
            wx1 wx1Var = (wx1) eVar;
            if (chat != null && wx1Var.a() == (-chat.id)) {
                chat = null;
            }
            wx1Var.o6();
            undoView = wx1Var.R3;
        } else if (eVar instanceof eq3) {
            undoView = ((eq3) eVar).D3();
        } else if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).P;
        }
        if (undoView != null) {
            undoView.m(0L, chat, i);
        }
        if (i != 38 || VoIPService.getSharedInstance() == null) {
            return;
        }
        VoIPService.getSharedInstance().playAllowTalkSound();
    }

    public final u01 P() {
        ActionBarLayout actionBarLayout = this.u0;
        if (actionBarLayout != null && actionBarLayout.getBottomSheetTabs() != null) {
            return this.u0.getBottomSheetTabs();
        }
        ActionBarLayout actionBarLayout2 = this.s0;
        if (actionBarLayout2 == null || actionBarLayout2.getBottomSheetTabs() == null) {
            return null;
        }
        return this.s0.getBottomSheetTabs();
    }

    public final void P0(int i) {
        Q0(i, new bf5((byte) 22));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        return bv6.N1(this.S, false).getInt("currentViewNum", 0) != 0 ? new bv6() : new t46();
    }

    public final void Q0(int i, j45 j45Var) {
        if (i == yuc.w0 || !yuc.q(i)) {
            return;
        }
        this.o1 = true;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        yuc.w0 = i;
        yuc.h(0).u(false);
        B();
        v28.e().k(v28.l4, Integer.valueOf(i));
        if (cn.S1()) {
            this.t0.Z();
            this.u0.Z();
            if (!this.Q0) {
                if (this.u0.getFragmentStack().isEmpty()) {
                    this.x0.setVisibility(0);
                }
                this.u0.getView().setVisibility(8);
            }
            this.t0.getView().setVisibility(8);
        }
        this.s0.Z();
        this.s0.b(-3, (pw6) j45Var.l(null));
        this.s0.W(true, true);
        if (cn.S1()) {
            this.t0.W(true, true);
            this.u0.W(true, true);
        }
        if (!org.telegram.messenger.a.x) {
            ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        }
        if (yuc.h(i).d0 != null) {
            N0(i, yuc.h(i).d0);
        }
        R0();
        this.o1 = false;
        G();
        M0();
    }

    public final void R0() {
        int i;
        String str;
        if (this.s0 != null) {
            int connectionState = ConnectionsManager.getInstance(this.S).getConnectionState();
            this.g0 = connectionState;
            if (connectionState == 2) {
                str = "WaitingForNetwork";
                i = 2131742657;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743259;
            } else if (connectionState == 4) {
                str = "ConnectingToProxyWithDots";
                i = 2131751728;
            } else if (connectionState == 1) {
                str = "Connecting";
                i = 2131751732;
            } else {
                i = 0;
                str = null;
            }
            ad6 ad6Var = (connectionState == 1 || connectionState == 4) ? new ad6(this, (byte) 8) : null;
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = ad6Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, ad6Var);
            }
        }
    }

    public final int S() {
        return this.h0.size();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final boolean W(android.content.Intent r129, boolean r130, boolean r131, boolean r132, j31 r133, boolean r134, boolean r135) {
        /*
            Method dump skipped, instructions count: 16920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, j31, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, TLRPC.User user, String str, j31 j31Var) {
        cq7 w1 = cq7.w1(i);
        TLMethod_contacts_importNoPaidMessagesToken tLMethod_contacts_importNoPaidMessagesToken = new TLMethod_contacts_importNoPaidMessagesToken();
        tLMethod_contacts_importNoPaidMessagesToken.user_id = w1.u1(user);
        tLMethod_contacts_importNoPaidMessagesToken.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_contacts_importNoPaidMessagesToken, new oc((byte) 0), new hg5(this, j31Var, w1, i, user));
    }

    @Override // zw5
    public final void a(float f) {
        if (o.F() && o.u().Z) {
            o u = o.u();
            u.Q();
            o.e0(u);
            if (u.j0 != null) {
                u.y0[0].b.n1();
                u.y0[1].b.n1();
                u.j0.invalidate();
                u.u0.invalidate();
                if (f == 1.0f) {
                    u.y0[0].c.f();
                    u.y0[1].c.f();
                }
            }
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.r0().H2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0090 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        long j;
        long j2;
        long j3;
        Boolean bool = cn.L;
        if (bool != null) {
            cn.L = null;
            if (bool.booleanValue() != cn.S1()) {
                boolean booleanValue = bool.booleanValue();
                ArrayList arrayList = this.i0;
                ArrayList arrayList2 = this.j0;
                ArrayList arrayList3 = this.h0;
                if (booleanValue) {
                    arrayList3.addAll(arrayList2);
                    arrayList3.addAll(arrayList);
                    arrayList2.clear();
                    arrayList.clear();
                    j2 = 0;
                    j = 0;
                } else {
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    arrayList2.clear();
                    arrayList.clear();
                    int size = arrayList4.size();
                    long j4 = 0;
                    j = 0;
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj;
                        if (!(eVar instanceof pw6)) {
                            if (eVar instanceof eq3) {
                                eq3 eq3Var = (eq3) eVar;
                                if (eq3Var.R3() && !eq3Var.N3()) {
                                    j3 = 0;
                                    if (eq3Var.d3 != 0) {
                                        if (!(eVar instanceof wx1)) {
                                            wx1 wx1Var = (wx1) eVar;
                                            if (!wx1Var.c8()) {
                                                arrayList2.add(eVar);
                                                if (j4 == j3) {
                                                    j4 = wx1Var.a();
                                                    j = wx1Var.c();
                                                }
                                            }
                                        }
                                        arrayList.add(eVar);
                                    }
                                }
                            }
                            j3 = 0;
                            if (!(eVar instanceof wx1)) {
                            }
                            arrayList.add(eVar);
                        }
                        arrayList3.add(eVar);
                    }
                    j2 = j4;
                }
                F0();
                this.s0.W(true, true);
                if (cn.S1()) {
                    this.u0.W(true, true);
                    this.t0.W(true, true);
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        Object obj3 = (org.telegram.ui.ActionBar.e) obj2;
                        if (obj3 instanceof pw6) {
                            obj3 = ((pw6) obj3).Q;
                        }
                        if (obj3 instanceof eq3) {
                            eq3 eq3Var2 = (eq3) obj3;
                            if (eq3Var2.R3()) {
                                ps7 ps7Var = eq3Var2.u2;
                                ps7Var.a = j2;
                                ps7Var.b = j;
                                dq3[] dq3VarArr = eq3Var2.i0;
                                if (dq3VarArr != null) {
                                    for (dq3 dq3Var : dq3VarArr) {
                                        if (dq3Var.a() && cn.S1()) {
                                            dq3Var.d.s = ps7Var.a;
                                        }
                                    }
                                    int i3 = cq7.A5;
                                    eq3Var2.O5(512, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // zw5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (cn.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        dx5[] dx5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            dx5 dx5Var = dx5VarArr[i];
            if (dx5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) dx5Var).C();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0646  */
    /* JADX WARN: Type inference failed for: r7v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String[] strArr;
        char c;
        org.telegram.ui.ActionBar.e eVar;
        f8a f8aVar;
        ul5 ul5Var;
        char c2;
        char c3;
        ?? r7;
        ActionBarLayout actionBarLayout;
        Runnable runnable;
        char c4;
        boolean z;
        boolean z2;
        char c5;
        boolean z3;
        Bitmap bitmap;
        byte b = 4;
        byte b2 = 0;
        r8 = false;
        r8 = false;
        boolean z4 = false;
        if (i == v28.J2) {
            while (true) {
                if (b2 >= 4) {
                    b2 = -1;
                    break;
                } else if (yuc.h(b2 == true ? 1 : 0).o()) {
                    break;
                } else {
                    b2 = (b2 == true ? 1 : 0) + 1;
                }
            }
            q3c q3cVar = this.E0;
            if (q3cVar != null) {
                q3cVar.setVisibility(8);
            }
            if (b2 != -1) {
                P0(b2);
                return;
            }
            ru9.g0(true);
            K();
            this.s0.Y();
            if (cn.S1()) {
                this.t0.Y();
                this.u0.Y();
            }
            t46 t46Var = new t46();
            t46Var.R = true;
            u0(t46Var);
            return;
        }
        if (i == v28.h3 || i == v28.i3) {
            G();
            return;
        }
        if (i == v28.j3) {
            M0();
            return;
        }
        if (i == v28.t3) {
            Long l = (Long) objArr[0];
            l.getClass();
            x0(l, null, null, objArr.length > 1 ? (dg2) objArr[1] : null);
            return;
        }
        if (i == v28.t4) {
            if (objArr[0] != this) {
                f0();
                finish();
                return;
            }
            return;
        }
        if (i == v28.V1) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.g0 != connectionState) {
                if (e41.a) {
                    rk4.b("switch to state " + connectionState);
                }
                this.g0 = connectionState;
                R0();
                return;
            }
            return;
        }
        if (i == v28.l0 || i == v28.f5) {
            return;
        }
        byte b3 = 3;
        if (i == v28.O0) {
            Integer num = (Integer) objArr[0];
            if (num.intValue() != 6) {
                if (num.intValue() != 3 || this.H0 == null) {
                    if (num.intValue() == 4) {
                        N0(i2, (TLRPC.TL_help_termsOfService) objArr[1]);
                        return;
                    }
                    org.telegram.ui.ActionBar.e eVar2 = !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) y50.g(1, this.h0) : null;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    alertDialog$Builder.a.V = uo6.M0(R.string.AppName, null);
                    if (eVar2 != null) {
                        HashMap hashMap = new HashMap();
                        int i4 = d7c.F5;
                        hashMap.put("info1", Integer.valueOf(eVar2.getThemedColor(i4)));
                        hashMap.put("info2", Integer.valueOf(eVar2.getThemedColor(i4)));
                        alertDialog$Builder.l(R.raw.not_available, 52, eVar2.getThemedColor(i4), hashMap);
                        alertDialog$Builder.m(i4, eVar2.getResourceProvider());
                        alertDialog$Builder.a.a0 = true;
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        alertDialog$Builder.g(uo6.M0(2131747965, null), new he6(this, i2, b2));
                    }
                    if (num.intValue() == 5) {
                        alertDialog$Builder.a.X = uo6.M0(2131747694, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    } else if (num.intValue() == 0) {
                        alertDialog$Builder.a.X = uo6.M0(2131747696, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    } else if (num.intValue() == 1) {
                        alertDialog$Builder.f(uo6.M0(2131747695, null));
                        alertDialog$Builder.j(uo6.L0(2131747396), null);
                    } else if (num.intValue() == 2) {
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf((String) objArr[1]);
                        String str = (String) objArr[2];
                        if (str.startsWith("PREMIUM_GIFT_SELF_REQUIRED_")) {
                            String str2 = (String) objArr[1];
                            int indexOf = str2.indexOf(42);
                            int i5 = indexOf + 1;
                            int indexOf2 = str2.indexOf(42, i5);
                            if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
                                valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) str2.substring(i5, indexOf2));
                                valueOf.setSpan(new y51(this, (byte) 7), indexOf, indexOf2 - 1, 33);
                            }
                        }
                        alertDialog$Builder.f(valueOf);
                        if (str.startsWith("AUTH_KEY_DROP_")) {
                            alertDialog$Builder.j(uo6.L0(2131752532), null);
                            alertDialog$Builder.g(uo6.L0(2131748382), new mf(this, b3));
                        } else if (str.startsWith("PREMIUM_")) {
                            alertDialog$Builder.k(uo6.L0(2131743680));
                            alertDialog$Builder.j(uo6.L0(2131747396), null);
                        } else {
                            alertDialog$Builder.j(uo6.L0(2131747396), null);
                        }
                    } else if (num.intValue() == 3) {
                        alertDialog$Builder.k(uo6.L0(2131746175));
                        alertDialog$Builder.f(uo6.L0(2131743227));
                        alertDialog$Builder.j(uo6.L0(2131747396), null);
                        this.H0 = G0(alertDialog$Builder);
                        return;
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.T0) {
            HashMap hashMap2 = (HashMap) objArr[0];
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            alertDialog$Builder2.k(uo6.L0(R.string.AppName));
            alertDialog$Builder2.j(uo6.L0(2131747396), null);
            alertDialog$Builder2.g(uo6.L0(2131744977), new xg((Object) this, (Object) hashMap2, i2, (byte) 7));
            alertDialog$Builder2.f(uo6.L0(2131744978));
            if (this.h0.isEmpty()) {
                return;
            }
            ((org.telegram.ui.ActionBar.e) y50.g(1, this.h0)).showDialog(alertDialog$Builder2.a);
            return;
        }
        if (i == v28.I4) {
            yb1 yb1Var = this.x0;
            if (yb1Var != null) {
                yb1Var.O(d7c.q0());
                return;
            }
            return;
        }
        if (i == v28.p0) {
            this.h1.j();
            return;
        }
        if (i == v28.G4) {
            boolean z5 = this.h0.size() > 1 && (y50.g(1, this.h0) instanceof ProfileActivity);
            z0((!z5 || ((ProfileActivity) y50.g(1, this.h0)).N2()) ? z5 : false);
            return;
        }
        if (i == v28.H4) {
            J0();
            return;
        }
        if (i == v28.e1) {
            if (this.h0.isEmpty()) {
                return;
            }
            LaunchActivity launchActivity = N1;
            if (launchActivity == null || launchActivity.P() == null || N1.P().m((TLRPC.TL_webPage) objArr[0]) == null) {
                ((org.telegram.ui.ActionBar.e) y50.g(1, this.h0)).createArticleViewer(false).L(null, (TLRPC.TL_webPage) objArr[0], (String) objArr[1], null);
                return;
            }
            return;
        }
        if (i == v28.P) {
            ActionBarLayout actionBarLayout2 = this.s0;
            if (actionBarLayout2 == null || actionBarLayout2.getFragmentStack().isEmpty()) {
                return;
            }
            ((Integer) objArr[0]).getClass();
            HashMap hashMap3 = (HashMap) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[3]).booleanValue();
            org.telegram.ui.ActionBar.e eVar3 = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(this);
            int i6 = d7c.F5;
            alertDialog$Builder3.l(R.raw.permission_request_contacts, 72, d7c.t0(i6), null);
            alertDialog$Builder3.m(i6, null);
            alertDialog$Builder3.k(uo6.L0(2131743267));
            alertDialog$Builder3.f(uo6.L0(2131743268));
            alertDialog$Builder3.j(uo6.L0(2131747396), new ie6(i2, hashMap3, booleanValue, booleanValue2, (byte) 0));
            alertDialog$Builder3.g(uo6.L0(2131752532), new ie6(i2, hashMap3, booleanValue, booleanValue2, (byte) 1));
            alertDialog$Builder3.a.A0 = new ie6(i2, hashMap3, booleanValue, booleanValue2, (byte) 2);
            ef efVar = alertDialog$Builder3.a;
            eVar3.showDialog(efVar);
            efVar.setCanceledOnTouchOutside(false);
            return;
        }
        if (i == v28.w4) {
            f8c.b0(null, true);
            c0();
            if (!((Boolean) objArr[0]).booleanValue()) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, d7c.t0(d7c.m8) | (-16777216)));
                } catch (Exception unused) {
                }
            }
            boolean booleanValue3 = objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : true;
            boolean z6 = objArr.length > 2 && ((Boolean) objArr[2]).booleanValue();
            if (booleanValue3 && !this.Z0 && !this.s0.z()) {
                z4 = true;
            }
            H(z6, true, z4);
            return;
        }
        if (i != v28.C4) {
            if (i == v28.P0) {
                try {
                    ((Status) objArr[0]).d(this, v28.V1);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            if (i == v28.a2) {
                String str3 = (String) objArr[0];
                String str4 = this.S0;
                if (str4 == null) {
                    String str5 = this.T0;
                    if (str5 == null || !str5.equals(str3)) {
                        return;
                    }
                    this.T0 = null;
                    File file = (File) objArr[1];
                    if (!this.X0) {
                        Utilities.e.b(new h56((Object) this, (Object) this.V0, (Object) file, (byte) 11));
                        return;
                    } else {
                        s0(this.W0, this.U0, this.V0);
                        j0();
                        return;
                    }
                }
                if (str4.equals(str3)) {
                    this.S0 = null;
                    File file2 = new File(org.telegram.messenger.a.h(), jz6.q(new StringBuilder("remote"), this.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = this.W0;
                    c7c j0 = d7c.j0(file2, tL_theme.title, tL_theme);
                    if (j0 != null) {
                        if (j0.c != null && !new File(j0.c).exists()) {
                            TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = j0.e;
                            tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod_account_getWallPaper, new o34(this, j0, (byte) 15));
                            return;
                        }
                        TLRPC.TL_theme tL_theme2 = this.W0;
                        c7c r = d7c.r(file2, tL_theme2.title, tL_theme2, true);
                        if (r != null) {
                            u0(new y9c(r, true, 0, false, false));
                        }
                    }
                    j0();
                    return;
                }
                return;
            }
            if (i == v28.b2) {
                String str6 = (String) objArr[0];
                if (str6.equals(this.S0) || str6.equals(this.T0)) {
                    j0();
                    return;
                }
                return;
            }
            if (i == v28.T4) {
                if (org.telegram.messenger.a.x) {
                    return;
                }
                if (org.telegram.messenger.a.w) {
                    i0();
                    return;
                } else {
                    h0();
                    return;
                }
            }
            if (i == v28.A4) {
                H(objArr.length > 0 && ((Boolean) objArr[0]).booleanValue(), true, !this.Z0);
                return;
            }
            if (i == v28.x1) {
                if (objArr.length <= 1 || this.h0.isEmpty()) {
                    return;
                }
                el.c0(this.S, (TLRPC.TL_error) objArr[2], (org.telegram.ui.ActionBar.e) y50.g(1, this.h0), (TLObject) objArr[1], new Object[0]);
                return;
            }
            if (i == v28.t5) {
                el.c0(this.S, (TLRPC.TL_error) objArr[1], (org.telegram.ui.ActionBar.e) y50.g(1, this.h0), (TLObject) objArr[0], new Object[0]);
                return;
            }
            if (i == v28.z1) {
                i57.e0(i2).j2(this, (TLObject) objArr[0], 2, !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) y50.g(1, this.h0) : null, false, true);
                return;
            }
            if (i == v28.Y4) {
                if (this.h0.isEmpty()) {
                    return;
                }
                int intValue = ((Integer) objArr[0]).intValue();
                FrameLayout frameLayout = (!ul5.s5 || (ul5Var = ul5.r5) == null) ? null : ul5Var.c;
                if (ul5.s5 && (f8aVar = f8a.T0) != null) {
                    frameLayout = f8aVar.f;
                }
                FrameLayout frameLayout2 = frameLayout;
                if (frameLayout2 == null) {
                    c = 1;
                    eVar = (org.telegram.ui.ActionBar.e) y50.g(1, this.h0);
                } else {
                    c = 1;
                    eVar = null;
                }
                switch (intValue) {
                    case 0:
                        TLRPC.Document document = (TLRPC.Document) objArr[c];
                        int intValue2 = ((Integer) objArr[2]).intValue();
                        dmb dmbVar = new dmb(this, null, 1, intValue2, document, null);
                        int i7 = (intValue2 == 6 || intValue2 == 7) ? 3500 : 1500;
                        if (eVar == null) {
                            u51.f(frameLayout2, dmbVar, i7).j();
                            break;
                        } else {
                            u51.g(eVar, dmbVar, i7).j();
                            break;
                        }
                        break;
                    case 1:
                        if (eVar == null) {
                            b61.a0(frameLayout2, null).t((String) objArr[1], null).j();
                            break;
                        } else {
                            b61.b0(eVar).t((String) objArr[1], null).j();
                            break;
                        }
                    case 2:
                        (frameLayout2 != null ? b61.a0(frameLayout2, null) : b61.b0(eVar)).t(uo6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742174 : 2131752349), null).j();
                        break;
                    case 3:
                        (frameLayout2 != null ? b61.a0(frameLayout2, null) : b61.b0(eVar)).t(uo6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742155 : 2131752210), null).j();
                        break;
                    case 4:
                        if (eVar == null) {
                            b61.a0(frameLayout2, null).u((String) objArr[1], (String) objArr[2], null).j();
                            break;
                        } else {
                            b61.b0(eVar).u((String) objArr[1], (String) objArr[2], eVar.getResourceProvider()).j();
                            break;
                        }
                    case 5:
                        jt jtVar = new jt(this, (if6) objArr[c]);
                        if (eVar == null) {
                            u51.f(frameLayout2, jtVar, 1500).j();
                            break;
                        } else {
                            u51.g(eVar, jtVar, 1500).j();
                            break;
                        }
                    case 6:
                        if (eVar == null) {
                            b61.a0(frameLayout2, null).T((String) objArr[c]).j();
                            break;
                        } else {
                            b61.b0(eVar).T((String) objArr[c]).j();
                            break;
                        }
                }
                return;
            }
            if (i == v28.x2) {
                I(false);
                return;
            }
            if (i == v28.r5) {
                if (this.h0.isEmpty()) {
                    return;
                }
                org.telegram.ui.ActionBar.e eVar4 = (org.telegram.ui.ActionBar.e) y50.g(1, this.h0);
                if (eVar4.getParentActivity() != null) {
                    eVar4.showDialog(new ph6(((Integer) objArr[0]).intValue(), this.S, null, eVar4.getParentActivity(), eVar4));
                    return;
                }
                return;
            }
            if (i == v28.o5) {
                cq7.w1(this.S).d4.edit().remove("transcribeButtonPressed").apply();
                return;
            }
            if (i == v28.w5) {
                int intValue3 = ((Integer) objArr[0]).intValue();
                if (intValue3 != 0 || Build.VERSION.SDK_INT < 31) {
                    i3 = 1;
                    strArr = null;
                } else {
                    i3 = 1;
                    strArr = new String[]{"android.permission.BLUETOOTH_CONNECT"};
                }
                if (strArr != null) {
                    int i8 = this.f1 + i3;
                    this.f1 = i8;
                    this.e1.put(i8, intValue3);
                    q9.F(this, strArr, this.f1);
                    return;
                }
                return;
            }
            if (i == v28.A5) {
                long longValue = ((Long) objArr[0]).longValue();
                if (((Boolean) objArr[1]).booleanValue()) {
                    nx4.q(longValue, this.s0);
                    return;
                }
                return;
            }
            if (i == v28.V5) {
                if (this.A1 == null) {
                    TLParseException tLParseException = (TLParseException) objArr[0];
                    StringBuilder sb = new StringBuilder();
                    sb.append(tLParseException.getMessage());
                    sb.append("\n\n");
                    sb.append(cn.E0());
                    StringBuilder sb2 = new StringBuilder();
                    StringWriter stringWriter = new StringWriter();
                    tLParseException.printStackTrace(new PrintWriter(stringWriter));
                    sb2.append(cn.E0());
                    sb2.append("\n\n");
                    sb2.append(stringWriter);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(this, null);
                    alertDialog$Builder4.k("TL Error");
                    alertDialog$Builder4.f(sb);
                    alertDialog$Builder4.g(uo6.L0(2131751690), new w55((Object) sb2, (byte) 27));
                    alertDialog$Builder4.j(uo6.L0(2131747396), null);
                    alertDialog$Builder4.i(new ed6(this, (byte) 1));
                    ef o = alertDialog$Builder4.o();
                    this.A1 = o;
                    o.setCanceledOnTouchOutside(true);
                    return;
                }
                return;
            }
            if (i != v28.W5) {
                if (i == v28.Z5) {
                    ys0 ys0Var = (ys0) objArr[0];
                    org.telegram.ui.ActionBar.e R = R();
                    b61 b0 = R instanceof wx1 ? b61.b0(R) : b61.Y();
                    String r2 = im3.r(this.S, ys0Var.a);
                    TLRPC.JoinChatBotResult joinChatBotResult = ys0Var.b;
                    cn.h3(new mc6(this, joinChatBotResult instanceof TLRPC.TL_joinChatBotResultApproved ? b0.H(R.raw.contact_check, cn.W2(uo6.Z(2131749016, r2))) : joinChatBotResult instanceof TLRPC.TL_joinChatBotResultDeclined ? b0.H(R.raw.e_hand_2, cn.W2(uo6.Z(2131749015, r2))) : joinChatBotResult instanceof TLRPC.TL_joinChatBotResultQueued ? b0.Q(R.raw.timer_toast, 24, cn.W2(uo6.Z(2131749014, r2))) : null, b), 400L);
                    return;
                }
                return;
            }
            if (this.B1 == null) {
                Class cls = (Class) objArr[0];
                int intValue4 = ((Integer) objArr[1]).intValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(cls.toString());
                sb3.append('\n');
                sb3.append(intValue4);
                sb3.append('\n');
                sb3.append(cn.E0());
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(this, null);
                alertDialog$Builder5.k("Memory Leak Found");
                alertDialog$Builder5.f(sb3);
                alertDialog$Builder5.j(uo6.L0(2131747396), null);
                alertDialog$Builder5.i(new ed6(this, (byte) 2));
                ef o2 = alertDialog$Builder5.o();
                this.B1 = o2;
                o2.setCanceledOnTouchOutside(true);
                return;
            }
            return;
        }
        if (objArr[2] == null || this.q0.getVisibility() == 0) {
            boolean z7 = true;
            char c6 = 3;
            z = z7;
            c4 = c6;
            if (objArr[2] == null) {
                c2 = 0;
                eq3.I4 = false;
                r7 = z7;
                c3 = c6;
                c7c c7cVar = (c7c) objArr[c2];
                boolean booleanValue4 = ((Boolean) objArr[r7]).booleanValue();
                int intValue5 = ((Integer) objArr[c3]).intValue();
                Runnable runnable2 = objArr.length > 7 ? (Runnable) objArr[7] : null;
                actionBarLayout = this.s0;
                if (actionBarLayout != null) {
                    actionBarLayout.e(new cx5(c7cVar, intValue5, booleanValue4, r7), runnable2);
                    if (cn.S1()) {
                        ActionBarLayout actionBarLayout3 = this.t0;
                        if (actionBarLayout3 != null) {
                            runnable = null;
                            actionBarLayout3.e(new cx5(c7cVar, intValue5, booleanValue4, r7), null);
                        } else {
                            runnable = null;
                        }
                        ActionBarLayout actionBarLayout4 = this.u0;
                        if (actionBarLayout4 != null) {
                            actionBarLayout4.e(new cx5(c7cVar, intValue5, booleanValue4, r7), runnable);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            try {
                int[] iArr = (int[]) objArr[2];
                boolean booleanValue5 = ((Boolean) objArr[4]).booleanValue();
                yi9 yi9Var = (yi9) objArr[5];
                if (objArr.length > 8) {
                    ((Boolean) objArr[8]).getClass();
                }
                int measuredWidth = this.B0.getMeasuredWidth();
                int measuredHeight = this.B0.getMeasuredHeight();
                this.I0 = null;
                if (objArr.length > 6) {
                    this.I0 = (View) objArr[6];
                }
                this.Z0 = true;
                Z(this.B0);
                View view = this.I0;
                if (view != null && view.getBackground() != null) {
                    this.I0.getBackground().setAlpha(0);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    bitmap = cn.C0(getWindow());
                    z3 = bitmap != null;
                } else {
                    z3 = false;
                    bitmap = null;
                }
                if (bitmap == null) {
                    bitmap = cn.L3(this.B0);
                }
                if (bitmap != null && yi9Var != null) {
                    eac.a(bitmap, z3 ? null : this.B0, yi9Var);
                }
                View view2 = this.I0;
                if (view2 != null && view2.getBackground() != null) {
                    this.I0.getBackground().setAlpha(v28.d4);
                }
                this.y0.removeView(this.q0);
                this.q0 = new eac(this);
                vi9 animatedDrawable = yi9Var != null ? yi9Var.getAnimatedDrawable() : null;
                c5 = 3;
                try {
                    this.y0.addView(this.q0, 1, eff.c(-1.0f, -1));
                    this.r0.setVisibility(8);
                    if (yi9Var != null) {
                        eac eacVar = this.q0;
                        ColorFilter colorFilter = animatedDrawable != null ? animatedDrawable.getColorFilter() : null;
                        eacVar.n = yi9Var;
                        eacVar.r = colorFilter;
                    }
                    this.q0.setImageBitmap(bitmap);
                    this.q0.setVisibility(0);
                    int i9 = measuredWidth - iArr[0];
                    int i10 = measuredHeight - iArr[1];
                    double sqrt = Math.sqrt((i10 * i10) + (i9 * i9));
                    int i11 = iArr[0];
                    int i12 = i11 * i11;
                    int i13 = measuredHeight - iArr[1];
                    int i14 = (i13 * i13) + i12;
                    z2 = true;
                    try {
                        float max = (float) Math.max(sqrt, Math.sqrt(i14));
                        int i15 = measuredWidth - iArr[0];
                        int i16 = iArr[1];
                        double sqrt2 = Math.sqrt((i16 * i16) + (i15 * i15));
                        int i17 = iArr[0];
                        int i18 = iArr[1];
                        float max2 = Math.max(max, (float) Math.max(sqrt2, Math.sqrt((i18 * i18) + (i17 * i17))));
                        this.q0.b(iArr[0], iArr[1], booleanValue5);
                        float f = max2 / 0.6f;
                        eac eacVar2 = this.q0;
                        q02 q02Var = eac.x;
                        float f2 = 0.0f;
                        if (!booleanValue5) {
                            f2 = f;
                            f = 0.0f;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(eacVar2, q02Var, f2, f);
                        ofFloat.setDuration(450L);
                        ofFloat.setInterpolator(xz3.e);
                        ofFloat.addListener(new k8(this, yi9Var, animatedDrawable, (byte) 9));
                        if (this.I0 != null) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new je6(this, b2));
                            ofFloat2.setDuration(ofFloat.getDuration());
                            ofFloat2.start();
                        }
                        cn.h3(new ad6(this, (byte) 7), booleanValue5 ? (measuredHeight - iArr[1]) / cn.M(2.25f) : 50L);
                        ofFloat.start();
                        z = z2;
                        c4 = c5;
                    } catch (Throwable th) {
                        th = th;
                        rk4.f(th);
                        try {
                            this.q0.setImageDrawable(null);
                            this.y0.removeView(this.q0);
                            eq3.I4 = false;
                            z = z2;
                            c4 = c5;
                        } catch (Exception e) {
                            rk4.f(e);
                            z = z2;
                            c4 = c5;
                        }
                        c2 = 0;
                        r7 = z;
                        c3 = c4;
                        c7c c7cVar2 = (c7c) objArr[c2];
                        boolean booleanValue42 = ((Boolean) objArr[r7]).booleanValue();
                        int intValue52 = ((Integer) objArr[c3]).intValue();
                        if (objArr.length > 7) {
                        }
                        actionBarLayout = this.s0;
                        if (actionBarLayout != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = true;
                }
            } catch (Throwable th3) {
                th = th3;
                z2 = true;
                c5 = 3;
            }
        }
        c2 = 0;
        r7 = z;
        c3 = c4;
        c7c c7cVar22 = (c7c) objArr[c2];
        boolean booleanValue422 = ((Boolean) objArr[r7]).booleanValue();
        int intValue522 = ((Integer) objArr[c3]).intValue();
        if (objArr.length > 7) {
        }
        actionBarLayout = this.s0;
        if (actionBarLayout != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (((wx1) r0).ja() != false) goto L62;
     */
    @Override // fv2, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        org.telegram.ui.ActionBar.e R;
        keyEvent.getKeyCode();
        if ((keyEvent.getKeyCode() != 24 && keyEvent.getKeyCode() != 25) || (R = R()) == null || R.getLastStoryViewer() == null) {
            if (keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25)) {
                if (VoIPService.getSharedInstance() == null) {
                    ArrayList arrayList = this.h0;
                    if (!arrayList.isEmpty() && ((!PhotoViewer.D0() || !PhotoViewer.r0().W0()) && keyEvent.getRepeatCount() == 0)) {
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList);
                        if (!(eVar instanceof wx1) || org.telegram.ui.ActionBar.e.hasSheets(eVar) || !((wx1) eVar).ja()) {
                            if (cn.S1()) {
                                ArrayList arrayList2 = this.j0;
                                if (!arrayList2.isEmpty()) {
                                    org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) y50.g(1, arrayList2);
                                    if (eVar2 instanceof wx1) {
                                        if (!org.telegram.ui.ActionBar.e.hasSheets(eVar2)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 32) {
                    boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
                    AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    boolean z = audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25;
                    CallAudioDevice.setSpeakerMute(z);
                    if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                        O0(z ? 42 : 43);
                    }
                }
            }
            try {
                return super.dispatchKeyEvent(keyEvent);
            } catch (Exception e) {
                rk4.g(e, true);
                return false;
            }
        }
        nvb lastStoryViewer = R.getLastStoryViewer();
        lastStoryViewer.getClass();
        if (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) {
            lastStoryViewer.r(keyEvent);
            return true;
        }
        return true;
    }

    public final boolean e0(boolean z) {
        boolean z2;
        fu4 fu4Var = y9f.a;
        if (fu4Var != null) {
            if (fu4Var.s) {
                if (z) {
                    fu4Var.c(false);
                }
            }
            return false;
        }
        cf8 cf8Var = this.C0;
        if (cf8Var == null || cf8Var.b.getVisibility() != 0) {
            c11 c11Var = this.A0;
            if (c11Var == null || !(z2 = c11Var.b0)) {
                ef efVar = uda.L;
                if (efVar != null) {
                    if (z) {
                        efVar.dismiss();
                        uda.L = null;
                        return false;
                    }
                } else if (n13.g0 == null || !n13.e().E) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        if (z) {
                            SecretMediaViewer.d().c(true, false);
                            return false;
                        }
                    } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                        if (z) {
                            PhotoViewer.r0().C(true, false);
                            return false;
                        }
                    } else {
                        if (!o.F() || !o.u().Z) {
                            return true;
                        }
                        if (z) {
                            o.u().l(true, false);
                        }
                    }
                } else if (z) {
                    n13.e().c();
                    return false;
                }
            } else if (z && z2) {
                c11Var.a(false);
                return false;
            }
        } else if (z) {
            finish();
            return false;
        }
        return false;
    }

    public final void f0() {
        HashSet hashSet;
        x04 x04Var = this.c1;
        if (x04Var != null) {
            cn.r(x04Var);
            this.c1 = null;
        }
        if (this.U) {
            return;
        }
        this.U = true;
        qqa qqaVar = this.s1;
        if (qqaVar != null) {
            qqaVar.a();
            this.s1 = null;
        }
        qqa qqaVar2 = this.t1;
        if (qqaVar2 != null) {
            qqaVar2.a();
            this.t1 = null;
        }
        le6 le6Var = this.v1;
        if (le6Var == null || (hashSet = ml6.n) == null) {
            return;
        }
        hashSet.remove(le6Var);
    }

    public final void g0(Intent intent, j31 j31Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, j31Var, true, false);
    }

    @Override // zw5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        if (cn.S1()) {
            boolean z = eVar instanceof eq3;
            if (z || (eVar instanceof pw6)) {
                boolean z2 = actionBarLayout != this.s0;
                if (z2 && z && !((eq3) eVar).R3()) {
                    z2 = false;
                }
                if (z2) {
                    this.s0.Z();
                    this.s0.b(-1, eVar);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                    }
                    return false;
                }
            } else if (!(eVar instanceof wx1) || ((wx1) eVar).c8()) {
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout != actionBarLayout2) {
                    actionBarLayout2.getView().setVisibility(0);
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                            break;
                        }
                        if (yuc.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof bv6) && i == -1) {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    } else {
                        this.w0.setBackgroundColor(2130706432);
                    }
                    this.t0.b(-1, eVar);
                    return false;
                }
            } else if (this.Q0) {
                ActionBarLayout actionBarLayout3 = this.s0;
                if (actionBarLayout != actionBarLayout3) {
                    actionBarLayout3.b(-1, eVar);
                    if (!this.t0.getFragmentStack().isEmpty()) {
                        while (true) {
                            int size = this.t0.getFragmentStack().size() - 1;
                            ActionBarLayout actionBarLayout4 = this.t0;
                            if (size <= 0) {
                                actionBarLayout4.k(true, false);
                                return false;
                            }
                            actionBarLayout4.c0(actionBarLayout4.getFragmentStack().get(0), false);
                        }
                    }
                    return false;
                }
            } else {
                ActionBarLayout actionBarLayout5 = this.u0;
                if (actionBarLayout != actionBarLayout5) {
                    actionBarLayout5.getView().setVisibility(0);
                    this.x0.setVisibility(8);
                    this.u0.Z();
                    this.u0.b(-1, eVar);
                    if (!this.t0.getFragmentStack().isEmpty()) {
                        while (true) {
                            int size2 = this.t0.getFragmentStack().size() - 1;
                            ActionBarLayout actionBarLayout6 = this.t0;
                            if (size2 <= 0) {
                                actionBarLayout6.k(true, false);
                                return false;
                            }
                            actionBarLayout6.c0(actionBarLayout6.getFragmentStack().get(0), false);
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void h0() {
        if (this.c1 != null) {
            if (e41.a) {
                rk4.b("cancel lockRunnable onPasscodePause");
            }
            cn.r(this.c1);
            this.c1 = null;
        }
        if (xwa.q.length() != 0) {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            x04 x04Var = new x04(this, (byte) 21);
            this.c1 = x04Var;
            if (xwa.v) {
                cn.h3(x04Var, 1000L);
                if (e41.a) {
                    rk4.b("schedule app lock in 1000");
                }
            } else if (xwa.w != 0) {
                if (e41.a) {
                    rk4.b("schedule app lock in " + ((xwa.w * 1000) + 1000));
                }
                cn.h3(this.c1, (xwa.w * 1000) + 1000);
            }
        } else {
            xwa.z = 0;
        }
        xwa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (e41.a) {
                rk4.b("cancel lockRunnable onPasscodeResume");
            }
            cn.r(this.c1);
            this.c1 = null;
        }
        if (cn.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (xwa.z != 0) {
            xwa.z = 0;
            xwa.z();
            if (e41.a) {
                rk4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override // zw5
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(true, false);
            return true;
        }
        if (!o.F() || !o.u().Z) {
            return false;
        }
        o.u().l(true, false);
        return true;
    }

    public final void j0() {
        ef efVar = this.Y0;
        if (efVar != null) {
            try {
                efVar.dismiss();
            } finally {
                this.Y0 = null;
            }
        }
        this.T0 = null;
        this.U0 = null;
        this.V0 = null;
        this.S0 = null;
        this.W0 = null;
    }

    @Override // zw5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (cn.S1()) {
            if (actionBarLayout == this.s0 && actionBarLayout.getFragmentStack().size() <= 1 && !this.o1) {
                f0();
                finish();
                return false;
            }
            if (actionBarLayout == this.u0) {
                if (!this.Q0) {
                    this.x0.setVisibility(0);
                    return true;
                }
            } else if (actionBarLayout == this.t0 && this.s0.getFragmentStack().isEmpty() && this.t0.getFragmentStack().size() == 1) {
                f0();
                finish();
                return false;
            }
        } else if (actionBarLayout.getFragmentStack().size() <= 1) {
            f0();
            finish();
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(boolean z) {
        ActionBarLayout actionBarLayout;
        ArrayList arrayList;
        String str;
        Matcher matcher;
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("canSelectTopics", true);
        bundle.putInt("dialogsType", 3);
        bundle.putBoolean("allowSwitchAccount", true);
        ArrayList arrayList2 = this.e0;
        if (arrayList2 == null) {
            bundle.putString("selectAlertString", uo6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", uo6.M0(2131745150, null));
        } else if (arrayList2.size() != 1) {
            bundle.putString("selectAlertString", uo6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", uo6.M0(2131745187, null));
        }
        eq3 eq3Var = new eq3(bundle);
        eq3Var.H2 = this;
        if (this.V != null || ((arrayList = this.Y) != null && !arrayList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Y;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList3.addAll(wx1.b6(this.Y, false, null));
            }
            String str2 = this.V;
            if (str2 != null) {
                arrayList3.add(new l17(0, str2, 0, true, 0, 0));
            }
            if (!arrayList3.isEmpty()) {
                if (!TextUtils.isEmpty(this.X)) {
                    ((l17) arrayList3.get(0)).a = this.X;
                }
                CharSequence charSequence = this.X;
                if (arrayList3.isEmpty()) {
                    eq3Var.I2 = null;
                } else {
                    eq3Var.I2 = arrayList3;
                    eq3Var.J2 = null;
                    eq3Var.R2 = false;
                    if (eq3Var.G1 != null) {
                        eq3Var.K2(charSequence);
                    } else {
                        eq3Var.e4 = charSequence;
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.X)) {
            CharSequence charSequence2 = this.X;
            int i = swa.M;
            if (charSequence2 != null && charSequence2.length() != 0) {
                try {
                    matcher = cn.S.matcher(charSequence2);
                } catch (Exception unused) {
                }
                if (matcher.find()) {
                    str = charSequence2.subSequence(matcher.start(), matcher.end()).toString();
                    CharSequence charSequence3 = this.X;
                    if (str == null) {
                        eq3Var.g5(charSequence3, str);
                    } else if (charSequence3 == null || charSequence3.length() == 0) {
                        eq3Var.K2 = null;
                    } else {
                        eq3Var.K2 = charSequence3;
                        eq3Var.J2 = null;
                        eq3Var.I2 = null;
                        if (eq3Var.G1 != null) {
                            eq3Var.K2(charSequence3);
                        } else {
                            eq3Var.e4 = charSequence3;
                        }
                    }
                }
            }
            str = null;
            CharSequence charSequence32 = this.X;
            if (str == null) {
            }
        }
        ((ActionBarLayout) O()).U(eq3Var, !cn.S1() || (actionBarLayout = this.t0) == null ? !(this.s0.getFragmentStack().size() <= 1 || !(this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1) instanceof pw6)) : !(actionBarLayout.getFragmentStack().isEmpty() || !(this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1) instanceof pw6)), !z);
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        uub.w();
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null) {
            ul5Var.dismiss();
        }
        f8a f8aVar = f8a.T0;
        if (f8aVar != null) {
            f8aVar.dismiss();
        }
        if (z || !cn.S1()) {
            return;
        }
        this.s0.W(true, true);
        this.u0.W(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x00ce, code lost:
    
        if (r3.getArguments().getLong("community_id", 0) != 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019d, code lost:
    
        if (r13 == r12.s0) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0118 A[SYNTHETIC] */
    @Override // zw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(ActionBarLayout actionBarLayout, ax5 ax5Var) {
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        ActionBarLayout actionBarLayout4;
        int i;
        ActionBarLayout actionBarLayout5;
        ActionBarLayout actionBarLayout6;
        ActionBarLayout actionBarLayout7;
        ActionBarLayout actionBarLayout8;
        org.telegram.ui.ActionBar.e eVar = ax5Var.a;
        boolean z = ax5Var.b;
        boolean z2 = ax5Var.c;
        if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        if (cn.S1()) {
            if (eVar instanceof pw6) {
                ActionBarLayout actionBarLayout9 = this.s0;
                if (actionBarLayout != actionBarLayout9) {
                    actionBarLayout9.Z();
                    dx5 O = O();
                    ax5Var.b = z;
                    ax5Var.c = z2;
                    ax5Var.d = false;
                    ((ActionBarLayout) O).R(ax5Var);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                        return false;
                    }
                    return false;
                }
                if ((!(eVar instanceof wx1) && !((wx1) eVar).c8()) || ax5Var.g || (actionBarLayout == (actionBarLayout3 = this.u0) && (actionBarLayout3.getFragmentStack().size() > 1 || !(this.u0.getLastFragment() instanceof wx1)))) {
                    boolean z3 = this.Q0;
                    if (!z3) {
                        ActionBarLayout actionBarLayout10 = this.u0;
                        if (actionBarLayout != actionBarLayout10) {
                            if (actionBarLayout != actionBarLayout10 && actionBarLayout10 != null) {
                                if (actionBarLayout10.getView() != null) {
                                    this.u0.getView().setVisibility(0);
                                }
                                this.x0.setVisibility(8);
                                this.u0.Z();
                                ActionBarLayout actionBarLayout11 = this.u0;
                                ax5Var.c = true;
                                ax5Var.b = z;
                                ax5Var.d = false;
                                actionBarLayout11.R(ax5Var);
                                if (!this.t0.getFragmentStack().isEmpty()) {
                                    while (true) {
                                        int size = this.t0.getFragmentStack().size() - 1;
                                        ActionBarLayout actionBarLayout12 = this.t0;
                                        if (size <= 0) {
                                            actionBarLayout12.k(!z2, false);
                                            return false;
                                        }
                                        actionBarLayout12.c0(actionBarLayout12.getFragmentStack().get(0), false);
                                    }
                                }
                            }
                            if (!z3 || actionBarLayout == this.s0) {
                                ActionBarLayout actionBarLayout13 = this.t0;
                                if (actionBarLayout13 != null && actionBarLayout13.getFragmentStack() != null && !this.t0.getFragmentStack().isEmpty()) {
                                    while (true) {
                                        int size2 = this.t0.getFragmentStack().size() - 1;
                                        actionBarLayout7 = this.t0;
                                        if (size2 <= 0) {
                                            break;
                                        }
                                        actionBarLayout7.c0(actionBarLayout7.getFragmentStack().get(0), false);
                                    }
                                    actionBarLayout7.k(!z2, false);
                                }
                                dx5 O2 = O();
                                ax5Var.b = this.s0.getFragmentStack().size() > 1;
                                ax5Var.c = z2;
                                ax5Var.d = false;
                                ((ActionBarLayout) O2).R(ax5Var);
                                return false;
                            }
                            dx5 O3 = O();
                            ax5Var.b = this.s0.getFragmentStack().size() > 1;
                            ax5Var.c = z2;
                            ax5Var.d = false;
                            ((ActionBarLayout) O3).R(ax5Var);
                            if (!this.t0.getFragmentStack().isEmpty()) {
                                while (true) {
                                    int size3 = this.t0.getFragmentStack().size() - 1;
                                    actionBarLayout8 = this.t0;
                                    if (size3 <= 0) {
                                        break;
                                    }
                                    actionBarLayout8.c0(actionBarLayout8.getFragmentStack().get(0), false);
                                }
                                actionBarLayout8.k(!z2, false);
                            }
                        }
                        ActionBarLayout actionBarLayout14 = this.u0;
                        if (actionBarLayout == actionBarLayout14) {
                            if (actionBarLayout14.getView() != null) {
                                this.u0.getView().setVisibility(0);
                            }
                            this.x0.setVisibility(8);
                        }
                        boolean z4 = (this.Q0 && actionBarLayout == (actionBarLayout6 = this.s0) && actionBarLayout6.getFragmentStack().size() == 1) ? false : true;
                        if (!this.t0.getFragmentStack().isEmpty()) {
                            while (true) {
                                int size4 = this.t0.getFragmentStack().size() - 1;
                                actionBarLayout5 = this.t0;
                                if (size4 <= 0) {
                                    break;
                                }
                                actionBarLayout5.c0(actionBarLayout5.getFragmentStack().get(0), false);
                            }
                            actionBarLayout5.k(!z2, false);
                        }
                        if (!z4) {
                            dx5 O4 = O();
                            ax5Var.c = z2;
                            ax5Var.d = false;
                            ((ActionBarLayout) O4).R(ax5Var);
                        }
                        return z4;
                    }
                    return false;
                }
                actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null && actionBarLayout != actionBarLayout4) {
                    actionBarLayout4.getView().setVisibility(0);
                    i = 0;
                    while (true) {
                        if (i < 4) {
                            i = -1;
                            break;
                        }
                        if (yuc.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof bv6) || i != -1) {
                        this.w0.setBackgroundColor(2130706432);
                    } else {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    }
                    ActionBarLayout actionBarLayout15 = this.t0;
                    ax5Var.b = z;
                    ax5Var.c = z2;
                    ax5Var.d = false;
                    actionBarLayout15.R(ax5Var);
                    return false;
                }
            } else {
                if (eVar instanceof eq3) {
                    eq3 eq3Var = (eq3) eVar;
                    if (eq3Var.R3() && actionBarLayout != (actionBarLayout2 = this.s0)) {
                        actionBarLayout2.Z();
                        dx5 O5 = O();
                        ax5Var.b = z;
                        ax5Var.c = z2;
                        ax5Var.d = false;
                        ((ActionBarLayout) O5).R(ax5Var);
                        this.t0.Z();
                        this.t0.getView().setVisibility(8);
                        if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                            return false;
                        }
                        return false;
                    }
                    if (actionBarLayout == this.s0) {
                        if (eq3Var.getArguments() != null) {
                            if (eq3Var.getArguments().getInt("folderId", 0) != 1) {
                            }
                        }
                    }
                }
                if (!(eVar instanceof wx1)) {
                }
                actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.getView().setVisibility(0);
                    i = 0;
                    while (true) {
                        if (i < 4) {
                        }
                        i++;
                    }
                    if (eVar instanceof bv6) {
                    }
                    this.w0.setBackgroundColor(2130706432);
                    ActionBarLayout actionBarLayout152 = this.t0;
                    ax5Var.b = z;
                    ax5Var.c = z2;
                    ax5Var.d = false;
                    actionBarLayout152.R(ax5Var);
                    return false;
                }
            }
        }
        return true;
    }

    public final void l0(TL_account.Password password) {
        String str;
        bv6 bv6Var = new bv6();
        ad6 ad6Var = new ad6(this, (byte) 3);
        bv6Var.J = (byte) 3;
        bv6Var.a = 12;
        bv6Var.j0 = ad6Var;
        if (password == null || (str = password.login_email_pattern) == null) {
            u0(bv6Var);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = password.login_email_pattern.indexOf(42);
        int lastIndexOf = password.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            v5c v5cVar = new v5c();
            v5cVar.a |= 256;
            v5cVar.b = indexOf;
            int i = lastIndexOf + 1;
            v5cVar.c = i;
            valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i, 0);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        ef efVar = alertDialog$Builder.a;
        efVar.V = valueOf;
        efVar.X = uo6.M0(2131751124, null);
        alertDialog$Builder.j(uo6.M0(2131752491, null), new v44(this, bv6Var, (byte) 15));
        k09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num != null) {
            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
            tLMethod_channels_getMessages.channel = cq7.w1(this.S).j1(-j);
            tLMethod_channels_getMessages.id.add(cq7.l1(num.intValue()));
            ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() { // from class: zc6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    cn.g3(new od6(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
                }
            });
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        u0(gjc.O0(this, bundle));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        wx1 wx1Var = new wx1(jz6.j(j, "user_id"));
        u0(wx1Var);
        cn.h3(new h56((Object) tL_error, (Object) wx1Var, cq7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, j31 j31Var) {
        if (j31Var != null) {
            j31Var.d();
        }
        cq7 w1 = cq7.w1(i);
        TLMethod_contacts_importContactToken tLMethod_contacts_importContactToken = new TLMethod_contacts_importContactToken();
        tLMethod_contacts_importContactToken.token = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_importContactToken, new zw0(this, (Object) j31Var, (Object) w1, i, str2, (byte) 5));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
        if (this.o0 == actionMode) {
            this.o0 = null;
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(0);
            }
            actionBarLayout.G0 = false;
            if (cn.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.H;
                if (aVar2 != null) {
                    aVar2.setVisibility(0);
                }
                actionBarLayout2.G0 = false;
                ActionBarLayout actionBarLayout3 = this.t0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.H;
                if (aVar3 != null) {
                    aVar3.setVisibility(0);
                }
                actionBarLayout3.G0 = false;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
        this.o0 = actionMode;
        try {
            Menu menu = actionMode.getMenu();
            if (menu != null && !this.s0.q(menu) && cn.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (cn.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                org.telegram.ui.ActionBar.a aVar2 = actionBarLayout2.H;
                if (aVar2 != null) {
                    aVar2.setVisibility(8);
                }
                actionBarLayout2.G0 = true;
                ActionBarLayout actionBarLayout3 = this.t0;
                org.telegram.ui.ActionBar.a aVar3 = actionBarLayout3.H;
                if (aVar3 != null) {
                    aVar3.setVisibility(8);
                }
                actionBarLayout3.G0 = true;
            }
        }
    }

    @Override // fy4, gv2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        jm8 currentPeerView;
        pq2 pq2Var;
        VoIPService sharedInstance;
        if (xwa.q.length() != 0 && xwa.z != 0) {
            xwa.z = 0;
            if (e41.a) {
                rk4.b("reset lastPauseTime onActivityResult");
            }
            yuc.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                ul5 ul5Var = ul5.r5;
                if (ul5Var != null) {
                    ul5Var.D();
                }
                f8a f8aVar = f8a.T0;
                if (f8aVar != null) {
                    f8aVar.e();
                }
                cn.h3(new ad6(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i >= 22336 && i <= 22399) {
            qf5 qf5Var = kbf.b;
            if (qf5Var != null && qf5Var.e == this && qf5Var.f && qf5Var.g == i) {
                qf5Var.c(i2 != -1 ? "AUTH_CANCELED" : null);
                return;
            }
            return;
        }
        if (i == 520) {
            if (i2 != -1 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
                return;
            }
            VideoCapturerDevice.mediaProjectionPermissionResultData = intent;
            sharedInstance.createCaptureDevice(true);
            return;
        }
        if (i == 140) {
            Utilities.d.b(new xuc((byte) 25, pq6.f(this.S), i2 == -1));
            return;
        }
        if (i == 521) {
            fj2 fj2Var = this.w1;
            if (fj2Var != null) {
                fj2Var.a(Boolean.valueOf(i2 == -1));
                this.w1 = null;
                return;
            }
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (pq2Var = themeEditorView.m) != null) {
            pq2Var.v(i, i2, intent);
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            eVar.onActivityResultFragment(i, i2, intent);
            if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
                if (i == 0 || i == 2) {
                    currentPeerView.d0();
                    d71 d71Var = currentPeerView.m2;
                    if (d71Var != null) {
                        d71Var.s1.F0(i, intent, null);
                    }
                } else if (i == 21) {
                    if (intent == null) {
                        currentPeerView.O0();
                    } else {
                        if (intent.getData() != null) {
                            currentPeerView.H0(intent.getData());
                        } else if (intent.getClipData() != null) {
                            ClipData clipData = intent.getClipData();
                            for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                                currentPeerView.H0(clipData.getItemAt(i3).getUri());
                            }
                        } else {
                            currentPeerView.O0();
                        }
                        d71 d71Var2 = currentPeerView.m2;
                        if (d71Var2 != null) {
                            d71Var2.dismiss();
                        }
                        currentPeerView.U(true);
                    }
                }
            }
        }
        if (cn.S1()) {
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
            ActionBarLayout actionBarLayout3 = this.t0;
            if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
        }
        v28.e().k(v28.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // gv2, android.app.Activity
    public final void onBackPressed() {
        if (e0(true)) {
            if (!cn.S1()) {
                this.s0.F();
                return;
            }
            ActionBarLayout actionBarLayout = this.t0;
            if (actionBarLayout != null && actionBarLayout.getView().getVisibility() == 0) {
                this.t0.F();
                return;
            }
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 == null || actionBarLayout2.getView().getVisibility() != 0 || this.u0.getFragmentStack().isEmpty()) {
                this.s0.F();
                return;
            }
            org.telegram.ui.ActionBar.e eVar = this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1);
            if (eVar.onBackPressed(true)) {
                eVar.finishFragment();
            }
        }
    }

    @Override // gv2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        int j;
        cn.v(this, configuration);
        this.z1.a();
        cn.v3(getWindow());
        super.onConfigurationChanged(configuration);
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !cn.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                qu4 qu4Var = ((lu8) arrayList.get(i2)).e;
                if (qu4Var != null) {
                    boolean z = qu4Var.d;
                    if (qu4Var.k != null && !qu4Var.O) {
                        Activity activity = qu4Var.c;
                        cn.v(activity, activity.getResources().getConfiguration());
                        sp4.c = null;
                        sp4.d = null;
                        if (z) {
                            qu4Var.E = 1.0f;
                            i = qu4Var.B;
                            j = qu4Var.C;
                        } else {
                            Point point = cn.q;
                            qu4Var.E = (Math.min(point.x, point.y) - (qu4.n() * 2.0f)) / qu4Var.i();
                            i = (int) (qu4Var.i() * qu4Var.D);
                            iu8 iu8Var = qu4Var.b;
                            int Y = iu8Var.Y();
                            int q0 = iu8Var.q0();
                            float f = (Y <= 0 || q0 <= 0) ? 0.5625f : q0 / Y;
                            j = (int) (((int) (qu4.j(f) * f)) * qu4Var.D);
                        }
                        if (qu4Var.B != i || qu4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = qu4Var.g;
                            qu4Var.B = i;
                            layoutParams.width = i;
                            qu4Var.C = j;
                            layoutParams.height = j;
                            qu4Var.v();
                        }
                        h8b h8bVar = qu4Var.H;
                        h8bVar.b = qu4Var.F;
                        h8bVar.c = true;
                        h8bVar.m.i = qu4.p(r6, qu4Var.B);
                        qu4Var.H.h();
                        h8b h8bVar2 = qu4Var.I;
                        h8bVar2.b = qu4Var.G;
                        h8bVar2.c = true;
                        h8bVar2.m.i = qu4.e(r6, qu4Var.C);
                        qu4Var.I.h();
                    }
                }
            }
        }
        cn.c3();
        a0();
        F();
        cn.g3(new ad6(this, (byte) 6));
        l24 l24Var = l24.Q1;
        if (l24Var != null) {
            l24Var.W(configuration);
        }
        bq0 bq0Var = bq0.n1;
        if (bq0Var != null) {
            bq0Var.W(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null) {
            int i3 = themeEditorView.l.getInt("sidex", 1);
            int i4 = themeEditorView.l.getInt("sidey", 0);
            float f2 = themeEditorView.l.getFloat("px", 0.0f);
            float f3 = themeEditorView.l.getFloat("py", 0.0f);
            themeEditorView.i.x = ThemeEditorView.b(f2, i3, themeEditorView.g, true);
            themeEditorView.i.y = ThemeEditorView.b(f3, i4, themeEditorView.h, false);
            try {
                if (themeEditorView.c.getParent() != null) {
                    themeEditorView.j.updateViewLayout(themeEditorView.c, themeEditorView.i);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (d7c.o == 3) {
            d7c.B(false);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:0|1|(1:3)(1:219)|4|(2:10|(2:29|30)(2:14|(2:18|(1:28))))|32|(2:33|34)|35|(1:37)|38|(1:42)|43|(1:46)|47|(4:49|50|51|(1:53))|57|(1:59)|60|(3:66|(1:68)(1:215)|(3:70|71|(23:73|74|75|85|(1:87)|88|89|90|91|(1:93)(1:167)|(1:95)|96|(1:98)|99|(1:165)|103|104|105|(2:107|(1:109))|110|(1:112)|113|(14:115|(1:117)|118|119|(4:127|(1:(1:130)(1:133))(1:134)|131|132)|(1:136)|137|138|139|(1:141)|143|(3:145|(1:147)|148)(2:151|(3:153|(1:155)|156))|149|150)(2:159|160))))|216|85|(0)|88|89|90|91|(0)(0)|(0)|96|(0)|99|(1:101)|163|165|103|104|105|(0)|110|(0)|113|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(43:0|1|(1:3)(1:219)|4|(2:10|(2:29|30)(2:14|(2:18|(1:28))))|32|33|34|35|(1:37)|38|(1:42)|43|(1:46)|47|(4:49|50|51|(1:53))|57|(1:59)|60|(3:66|(1:68)(1:215)|(3:70|71|(23:73|74|75|85|(1:87)|88|89|90|91|(1:93)(1:167)|(1:95)|96|(1:98)|99|(1:165)|103|104|105|(2:107|(1:109))|110|(1:112)|113|(14:115|(1:117)|118|119|(4:127|(1:(1:130)(1:133))(1:134)|131|132)|(1:136)|137|138|139|(1:141)|143|(3:145|(1:147)|148)(2:151|(3:153|(1:155)|156))|149|150)(2:159|160))))|216|85|(0)|88|89|90|91|(0)(0)|(0)|96|(0)|99|(1:101)|163|165|103|104|105|(0)|110|(0)|113|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x05dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x05dd, code lost:
    
        rk4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0507, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0508, code lost:
    
        rk4.g(r0, true);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x04df A[Catch: Exception -> 0x0507, TryCatch #2 {Exception -> 0x0507, blocks: (B:90:0x04aa, B:93:0x04b2, B:95:0x04ba, B:96:0x04be, B:98:0x04c2, B:99:0x04d9, B:101:0x04df, B:163:0x04e5, B:165:0x04e9), top: B:89:0x04aa }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0538 A[Catch: all -> 0x05dc, TryCatch #4 {all -> 0x05dc, blocks: (B:105:0x051e, B:107:0x0538, B:109:0x054c, B:110:0x0558, B:112:0x0564, B:113:0x0568, B:115:0x0576, B:117:0x05a2, B:118:0x05b4, B:159:0x05d4, B:160:0x05db), top: B:104:0x051e }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0564 A[Catch: all -> 0x05dc, TryCatch #4 {all -> 0x05dc, blocks: (B:105:0x051e, B:107:0x0538, B:109:0x054c, B:110:0x0558, B:112:0x0564, B:113:0x0568, B:115:0x0576, B:117:0x05a2, B:118:0x05b4, B:159:0x05d4, B:160:0x05db), top: B:104:0x051e }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0576 A[Catch: all -> 0x05dc, TryCatch #4 {all -> 0x05dc, blocks: (B:105:0x051e, B:107:0x0538, B:109:0x054c, B:110:0x0558, B:112:0x0564, B:113:0x0568, B:115:0x0576, B:117:0x05a2, B:118:0x05b4, B:159:0x05d4, B:160:0x05db), top: B:104:0x051e }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05d4 A[Catch: all -> 0x05dc, TryCatch #4 {all -> 0x05dc, blocks: (B:105:0x051e, B:107:0x0538, B:109:0x054c, B:110:0x0558, B:112:0x0564, B:113:0x0568, B:115:0x0576, B:117:0x05a2, B:118:0x05b4, B:159:0x05d4, B:160:0x05db), top: B:104:0x051e }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04b2 A[Catch: Exception -> 0x0507, TRY_ENTER, TryCatch #2 {Exception -> 0x0507, blocks: (B:90:0x04aa, B:93:0x04b2, B:95:0x04ba, B:96:0x04be, B:98:0x04c2, B:99:0x04d9, B:101:0x04df, B:163:0x04e5, B:165:0x04e9), top: B:89:0x04aa }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04ba A[Catch: Exception -> 0x0507, TryCatch #2 {Exception -> 0x0507, blocks: (B:90:0x04aa, B:93:0x04b2, B:95:0x04ba, B:96:0x04be, B:98:0x04c2, B:99:0x04d9, B:101:0x04df, B:163:0x04e5, B:165:0x04e9), top: B:89:0x04aa }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c2 A[Catch: Exception -> 0x0507, TryCatch #2 {Exception -> 0x0507, blocks: (B:90:0x04aa, B:93:0x04b2, B:95:0x04ba, B:96:0x04be, B:98:0x04c2, B:99:0x04d9, B:101:0x04df, B:163:0x04e5, B:165:0x04e9), top: B:89:0x04aa }] */
    /* JADX WARN: Type inference failed for: r14v6, types: [android.app.AppOpsManager$OnOpChangedListener, ku8] */
    @Override // fy4, gv2, fv2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        long j;
        ir4 ir4Var;
        String str;
        String str2;
        String lowerCase;
        ActionBarLayout actionBarLayout;
        String string;
        Intent intent;
        Uri data;
        byte b = 1;
        K1 = true;
        L1++;
        boolean z = e41.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        cn.v(this, getResources().getConfiguration());
        this.S = yuc.w0;
        this.i1 = new vl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i = Build.VERSION.SDK_INT;
        vl vlVar = this.i1;
        if (i >= 33) {
            registerReceiver(vlVar, intentFilter, 2);
        } else {
            registerReceiver(vlVar, intentFilter);
        }
        if (!yuc.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
            if ("android.intent.action.SEND".equals(intent.getAction()) || "android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
                super.onCreate(bundle);
                finish();
                return;
            } else if ("android.intent.action.VIEW".equals(intent.getAction()) && (data = intent.getData()) != null) {
                String lowerCase2 = data.toString().toLowerCase();
                if (!lowerCase2.startsWith("tg:proxy") && !lowerCase2.startsWith("tg://proxy") && !lowerCase2.startsWith("tg:webproxy") && !lowerCase2.startsWith("tg://webproxy") && !lowerCase2.startsWith("tg:socks")) {
                    lowerCase2.startsWith("tg://socks");
                }
            }
        }
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, d7c.v0(null, d7c.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        getWindow().setFormat(-1);
        ba4 ba4Var = new ba4(getWindow(), new bf5((byte) 23));
        this.h1 = ba4Var;
        ba4Var.a();
        super.onCreate(bundle);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            cn.E = isInMultiWindowMode();
        }
        d7c.M();
        d7c.Q(this);
        if (xwa.q.length() != 0 && xwa.v) {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = cn.a;
        this.s0 = new ActionBarLayout(this, true);
        ff6 ff6Var = new ff6(objArr2 == true ? 1 : 0, this, this);
        this.y0 = ff6Var;
        ff6Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new fod(this.y0);
        xh3 c = xh3.c();
        gf6 gf6Var = new gf6(this, false);
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity != null && launchActivity != this) {
            ((c0c) c.e).c();
        }
        c.f = this;
        c.a = false;
        c.b = false;
        c0c c0cVar = (c0c) c.e;
        c0cVar.b = this;
        c0cVar.d = gf6Var;
        c0cVar.n = null;
        c0cVar.c = new f0c(this);
        ((ViewGroup) getWindow().getDecorView()).addView(c0cVar.c);
        Context context = org.telegram.messenger.a.b;
        final uo8 uo8Var = new uo8(c, (byte) 17);
        if (mjf.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() { // from class: ku8
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final void onOpChanged(String str3, String str4) {
                    if (packageName.equals(str4)) {
                        cn.g3(uo8Var);
                    }
                }
            };
            mjf.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i2 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, mjf.a);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        eac eacVar = new eac(this);
        this.q0 = eacVar;
        eacVar.setVisibility(8);
        zx3 zx3Var = new zx3(this);
        this.B0 = zx3Var;
        zx3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new ze6());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, eff.c(-1.0f, -1));
        b71 b71Var = new b71((Context) this, (byte) 4);
        this.r0 = b71Var;
        b71Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, eff.c(48.0f, 48));
        this.r0.setVisibility(8);
        ff6 ff6Var2 = this.y0;
        c11 c11Var = new c11(this);
        this.A0 = c11Var;
        ff6Var2.addView(c11Var);
        ff6 ff6Var3 = this.y0;
        af6 af6Var = new af6(this);
        af6Var.setVisibility(8);
        this.z0 = af6Var;
        ff6Var3.addView(af6Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new ad6(this, (byte) 9));
        this.s0.setDelegate(this);
        d7c.n1(true);
        B();
        R0();
        v28 e2 = v28.e();
        int i3 = v28.t4;
        e2.k(i3, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        qqa qqaVar = this.t1;
        if (qqaVar != null) {
            qqaVar.a();
            this.t1 = null;
        }
        qqa qqaVar2 = new qqa(v28.e(), this);
        qqaVar2.b(v28.O0);
        qqaVar2.b(v28.G4);
        qqaVar2.b(v28.H4);
        qqaVar2.b(v28.w4);
        qqaVar2.b(v28.C4);
        qqaVar2.b(v28.A4);
        qqaVar2.b(i3);
        qqaVar2.b(v28.p0);
        qqaVar2.b(v28.I4);
        qqaVar2.b(v28.T4);
        qqaVar2.b(v28.Y4);
        qqaVar2.b(v28.w5);
        qqaVar2.b(v28.t5);
        qqaVar2.b(v28.V5);
        qqaVar2.b(v28.W5);
        this.t1 = qqaVar2;
        le6 le6Var = new le6(this, b);
        this.v1 = le6Var;
        ml6.a(le6Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (yuc.h(this.S).o()) {
                this.s0.b(-1, new pw6());
            } else {
                this.s0.b(-1, Q());
            }
            if (bundle != null) {
                try {
                    string = bundle.getString("fragment");
                } catch (Exception e3) {
                    e = e3;
                    j = 0;
                }
                if (string != null) {
                    Bundle bundle2 = bundle.getBundle("args");
                    j = string.hashCode();
                    try {
                        switch (j) {
                            case -1529105743:
                                j = 0;
                                if (string.equals("wallpapers")) {
                                    WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(0);
                                    this.s0.b(-1, wallpapersListActivity);
                                    wallpapersListActivity.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case -1349522494:
                                j = 0;
                                if (string.equals("chat_profile") && bundle2 != null) {
                                    ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                    if (this.s0.b(-1, profileActivity)) {
                                        profileActivity.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 3052376:
                                j = 0;
                                if (string.equals("chat") && bundle2 != null) {
                                    wx1 wx1Var = new wx1(bundle2);
                                    long j2 = bundle.getLong("topic_id");
                                    long j3 = bundle2.getLong("chat_id");
                                    if (j2 != 0 && j3 != 0) {
                                        TLRPC.Chat O0 = cq7.w1(this.S).O0(Long.valueOf(j3));
                                        if (fh2.c0(O0) && !fh2.a(O0) && !fh2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j3);
                                            org.telegram.ui.ActionBar.e O02 = gjc.O0(this, bundle3);
                                            if (O02 instanceof gjc) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        nx4.a(wx1Var, ps7.a(-j3, j2));
                                    }
                                    if (this.s0.b(-1, wx1Var)) {
                                        wx1Var.t8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                j = 0;
                                if (string.equals("group") && bundle2 != null) {
                                    fp5 fp5Var = new fp5(bundle2);
                                    if (this.s0.b(-1, fp5Var)) {
                                        fp5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                j = 0;
                                if (string.equals("channel") && bundle2 != null) {
                                    jl1 jl1Var = new jl1(bundle2);
                                    if (this.s0.b(-1, jl1Var)) {
                                        jl1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    j = 0;
                                    bundle2.putLong("user_id", yuc.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new rta(null));
                                    break;
                                }
                                break;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        rk4.g(e, true);
                        F();
                        H(false, true, !this.Z0);
                        long j4 = j;
                        W(getIntent(), false, bundle != null, false, null, true, true);
                        String str3 = Build.DISPLAY;
                        String str4 = Build.USER;
                        if (str3 != null) {
                        }
                        if (str4 != null) {
                        }
                        if (e41.a) {
                        }
                        if (!lowerCase.contains("flyme")) {
                        }
                        cn.y = true;
                        View rootView = getWindow().getDecorView().getRootView();
                        ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                        mg5 mg5Var = new mg5(rootView, (byte) 2);
                        this.k0 = mg5Var;
                        viewTreeObserver.addOnGlobalLayoutListener(mg5Var);
                        MediaController.x().N0 = this;
                        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
                        boolean z2 = e41.a;
                        String valueOf = String.valueOf(yuc.h(yuc.w0).n);
                        if (yuc.h(yuc.w0).f() != null) {
                        }
                        if (ConnectionsManager.getInstance(yuc.w0).isTestBackend()) {
                        }
                        ir4Var = (ir4) fr4.c().b(ir4.class);
                        if (ir4Var == null) {
                        }
                    }
                    F();
                    H(false, true, !this.Z0);
                    long j42 = j;
                    W(getIntent(), false, bundle != null, false, null, true, true);
                    String str32 = Build.DISPLAY;
                    String str42 = Build.USER;
                    lowerCase = str32 != null ? str32.toLowerCase() : "";
                    String lowerCase3 = str42 != null ? lowerCase.toLowerCase() : "";
                    if (e41.a) {
                        rk4.b("OS name " + lowerCase + " " + lowerCase3);
                    }
                    if ((!lowerCase.contains("flyme") || lowerCase3.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                        cn.y = true;
                        View rootView2 = getWindow().getDecorView().getRootView();
                        ViewTreeObserver viewTreeObserver2 = rootView2.getViewTreeObserver();
                        mg5 mg5Var2 = new mg5(rootView2, (byte) 2);
                        this.k0 = mg5Var2;
                        viewTreeObserver2.addOnGlobalLayoutListener(mg5Var2);
                    }
                    MediaController.x().N0 = this;
                    ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
                    boolean z22 = e41.a;
                    String valueOf2 = String.valueOf(yuc.h(yuc.w0).n);
                    if (yuc.h(yuc.w0).f() != null) {
                        String p = lvc.p(yuc.h(yuc.w0).f());
                        if (!TextUtils.isEmpty(p)) {
                            valueOf2 = "@" + p;
                        }
                    }
                    if (ConnectionsManager.getInstance(yuc.w0).isTestBackend()) {
                        valueOf2 = valueOf2.concat(" [TEST SERVER]");
                    }
                    ir4Var = (ir4) fr4.c().b(ir4.class);
                    if (ir4Var == null) {
                        throw new NullPointerException("FirebaseCrashlytics component is not present.");
                    }
                    cg1 cg1Var = ir4Var.a;
                    ((e53) ((ma7) cg1Var.n).b).a(new yz2((Object) cg1Var, (Object) valueOf2, (byte) 6));
                    ir4Var.b("version", "public");
                    ir4Var.b("model", Build.MODEL);
                    ir4Var.b("manufacturer", Build.MANUFACTURER);
                    if (Build.VERSION.SDK_INT >= 31) {
                        str = Build.SOC_MODEL;
                        ir4Var.b("soc_model", str);
                        str2 = Build.SOC_MANUFACTURER;
                        ir4Var.b("soc_manufacturer", str2);
                    }
                    ir4Var.b("device", Build.DEVICE);
                    ir4Var.b("product", Build.PRODUCT);
                    ir4Var.b("hardware", Build.HARDWARE);
                    ir4Var.b("user", Build.USER);
                    ir4Var.a();
                    o9f.b(true);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - emf.a.getLong("last_checked", j42) >= 86400000 && emf.a.getInt("dismissed_count", 0) < 3) {
                        Pattern pattern = el.a;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        alertDialog$Builder.a.V = uo6.M0(2131754236, null);
                        alertDialog$Builder.a.X = cn.W2(uo6.M0(pif.a() ? i4 >= 31 ? 2131754234 : 2131754233 : 2131754235, null));
                        int i5 = d7c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_apk, 72, d7c.v0(null, i5, false), null);
                        alertDialog$Builder.m(i5, null);
                        alertDialog$Builder.j(uo6.M0(2131746865, null), new mf(this, objArr == true ? 1 : 0));
                        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
                        alertDialog$Builder.a.show();
                        emf.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
                    }
                    if (i4 >= 31) {
                        getWindow().getDecorView().addOnAttachStateChangeListener(new bf6(this));
                    }
                    u51.a(this.y0, new f10((byte) 8));
                    getWindow().getDecorView().setSystemUiVisibility(1792);
                    Window window = getWindow();
                    try {
                        cn.T(window);
                        if (i4 >= 28) {
                            window.setNavigationBarDividerColor(0);
                        }
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                    BackupAgent.a();
                    ru9.g0(false);
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 34) {
                        if (this.m1 == null) {
                            this.m1 = new cf6(this);
                        }
                        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
                    } else if (i6 >= 33) {
                        if (this.n1 == null) {
                            this.n1 = new df6(this);
                        }
                        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n1);
                    }
                    C();
                    return;
                }
            }
        }
        j = 0;
        F();
        H(false, true, !this.Z0);
        long j422 = j;
        W(getIntent(), false, bundle != null, false, null, true, true);
        String str322 = Build.DISPLAY;
        String str422 = Build.USER;
        if (str322 != null) {
        }
        if (str422 != null) {
        }
        if (e41.a) {
        }
        if (!lowerCase.contains("flyme")) {
        }
        cn.y = true;
        View rootView22 = getWindow().getDecorView().getRootView();
        ViewTreeObserver viewTreeObserver22 = rootView22.getViewTreeObserver();
        mg5 mg5Var22 = new mg5(rootView22, (byte) 2);
        this.k0 = mg5Var22;
        viewTreeObserver22.addOnGlobalLayoutListener(mg5Var22);
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        boolean z222 = e41.a;
        String valueOf22 = String.valueOf(yuc.h(yuc.w0).n);
        if (yuc.h(yuc.w0).f() != null) {
        }
        if (ConnectionsManager.getInstance(yuc.w0).isTestBackend()) {
        }
        ir4Var = (ir4) fr4.c().b(ir4.class);
        if (ir4Var == null) {
        }
    }

    @Override // fy4, android.app.Activity
    public final void onDestroy() {
        r05 r05Var;
        ArrayList arrayList;
        ff6 ff6Var;
        qf5 qf5Var = kbf.b;
        if (qf5Var != null && qf5Var.e == this) {
            qf5Var.c("AUTH_CANCELED");
            kbf.b.e();
        }
        xh3 c = xh3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((lu8) arrayList2.get(size)).b();
            }
            ((c0c) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        vl vlVar = this.i1;
        if (vlVar != null) {
            unregisterReceiver(vlVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.p9 != null) {
                PhotoViewer.p9.M();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.r0().M();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                gf6 gf6Var = d.n1;
                if (gf6Var != null) {
                    gf6Var.a();
                    d.n1 = null;
                }
                v28.f(d.a).n(d, v28.v);
                v28.f(d.a).n(d, v28.n0);
                v28.f(d.a).n(d, v28.k0);
                d.s = false;
                d.P = null;
                vz5 vz5Var = d.k0;
                if (vz5Var != null) {
                    vz5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (ff6Var = d.d) != null) {
                    try {
                        if (ff6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (n13.g0 != null) {
                n13 e2 = n13.e();
                e2.E = false;
                e2.l = null;
                e2.W = null;
                e2.Y = null;
                e2.a0 = null;
                if (e2.w != null && e2.y != null) {
                    Bitmap bitmap = e2.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        e2.v = null;
                    }
                    e2.M = 0.0f;
                    e2.K = false;
                    try {
                        if (e2.y.getParent() != null) {
                            ((WindowManager) e2.w.getSystemService("window")).removeViewImmediate(e2.y);
                        }
                        e2.y = null;
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                    }
                    n13.g0 = null;
                    v28.e().k(v28.m1, 8);
                }
            }
            ul5 ul5Var = ul5.r5;
            if (ul5Var != null) {
                ul5Var.D();
            }
            f8a f8aVar = f8a.T0;
            if (f8aVar != null) {
                f8aVar.e();
            }
            int i2 = d7c.a;
            l24 l24Var = l24.Q1;
            if (l24Var != null) {
                l24Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            fu4 fu4Var = y9f.a;
            if (fu4Var != null) {
                fu4Var.e.edit().putFloat("x", (float) fu4Var.c.m.i).putFloat("y", (float) fu4Var.d.m.i).commit();
            }
            y9f.a = null;
            SparseArray sparseArray = rn.r;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        }
        MediaController x = MediaController.x();
        if (x.N0 == this) {
            x.N0 = null;
        }
        MediaController x2 = MediaController.x();
        if (x2.O0 == this.y1) {
            x2.O0 = null;
        }
        while (true) {
            try {
                int size2 = this.G0.size();
                arrayList = this.G0;
                if (i >= size2) {
                    break;
                }
                if (((Dialog) arrayList.get(i)).isShowing()) {
                    ((Dialog) this.G0.get(i)).dismiss();
                }
                i++;
            } catch (Exception e4) {
                rk4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            rk4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        u51.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        ba4 ba4Var = this.h1;
        if (ba4Var != null) {
            ba4Var.h();
        }
        if (i3 < 24 || (r05Var = this.l1) == null) {
            return;
        }
        r05Var.b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !xwa.A) {
            if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (!cn.S1()) {
                this.s0.getView().onKeyUp(i, keyEvent);
            } else if (this.t0.getView().getVisibility() == 0 && !this.t0.getFragmentStack().isEmpty()) {
                this.t0.getView().onKeyUp(i, keyEvent);
            } else if (this.u0.getView().getVisibility() != 0 || this.u0.getFragmentStack().isEmpty()) {
                this.s0.getView().onKeyUp(i, keyEvent);
            } else {
                this.u0.getView().onKeyUp(i, keyEvent);
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null) {
            actionBarLayout.K();
            if (cn.S1()) {
                ActionBarLayout actionBarLayout2 = this.u0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.K();
                }
                ActionBarLayout actionBarLayout3 = this.t0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.K();
                }
            }
        }
    }

    @Override // gv2, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        cn.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override // gv2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override // fy4, android.app.Activity
    public final void onPause() {
        VoIPService sharedInstance;
        qu4 qu4Var;
        mu8 mu8Var;
        super.onPause();
        M1 = false;
        gnd.q(true);
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            c0c c0cVar = (c0c) c.e;
            LaunchActivity launchActivity = c0cVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && c0cVar.f == null && c0cVar.e != null && cn.J1(launchActivity)) {
                c0cVar.i(c0cVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                lu8 lu8Var = (lu8) arrayList.get(i);
                if (lu8Var.c == 1 && (qu4Var = lu8Var.e) != null && !qu4Var.h && (mu8Var = qu4Var.m) != null && qu4Var.o != null && mu8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = qu4Var.m.getBitmap();
                        if (bitmap != null) {
                            qu4Var.o.setImageBitmap(bitmap);
                            qu4Var.o.setVisibility(0);
                            qu4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                }
            }
        }
        v28.e().k(v28.l1, Integer.valueOf(TLObject.FLAG_12));
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new az0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (cn.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        cf8 cf8Var = this.C0;
        if (cf8Var != null) {
            cf8Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((af8) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            if (r0.n2 != null) {
                r0.C(false, false);
            } else {
                a1d a1dVar = r0.J2;
                if (a1dVar != null && r0.c3) {
                    a1dVar.r0(cn.J1(r0.H));
                }
            }
        }
        uub uubVar = uub.K2;
        if (uubVar != null) {
            uubVar.u(false);
            kub kubVar = uubVar.g1;
            if (kubVar != null) {
                kubVar.f.u();
            }
            jub jubVar = uubVar.b1;
            if (jubVar != null) {
                jubVar.x(0, true);
            }
        }
        z6d.a(this);
        h6d h6dVar = h6d.p1;
        if (h6dVar != null) {
            boolean isInteractive = ((PowerManager) h6dVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(h6dVar.b);
            boolean z = canDrawOverlays || mjf.a(h6dVar.b);
            if (h6dVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = h6d.p1.x0.getMeasuredHeight();
                h6d h6dVar2 = h6d.p1;
                z6d.f(h6dVar2.b, h6dVar2.a, h6dVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = h6d.p1.u0;
                if (windowInsets != null) {
                    z6d.Z = windowInsets.getSystemWindowInsetTop();
                    h6d.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (h6dVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (z6d.d() != null) {
                z6d.d().e();
            }
        } else if (z6d.d() != null) {
            z6d.d().e();
        }
        HashMap hashMap = y7b.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                x7b x7bVar = ((y7b) it.next()).f;
                if (x7bVar != null) {
                    x7bVar.b = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r7.f != null) goto L10;
     */
    @Override // gv2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        lu8 lu8Var;
        View view;
        lu8 lu8Var2;
        super.onPictureInPictureModeChanged(z, configuration);
        c0c c0cVar = (c0c) xh3.c().e;
        if (c0cVar.f == null) {
            if (z && (lu8Var2 = c0cVar.e) != null) {
                c0cVar.i(lu8Var2);
            }
        }
        if (z) {
            xh3.e("system: complete enter");
            c0cVar.i = true;
            if (c0cVar.o && (lu8Var = c0cVar.f) != null && (view = c0cVar.h) != null) {
                lu8Var.a.O(view);
            }
            if (c0cVar.o) {
                c0cVar.o = false;
                lu8 lu8Var3 = c0cVar.f;
                if (lu8Var3 != null && Build.VERSION.SDK_INT >= 26) {
                    c0cVar.a(lu8Var3);
                }
            }
            gf6 gf6Var = c0cVar.d;
            if (gf6Var != null) {
                gf6Var.b(true);
            }
            View view2 = c0cVar.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            f0c f0cVar = c0cVar.c;
            if (f0cVar != null) {
                f0cVar.requestLayout();
            }
        } else if (c0cVar.a.a) {
            c0cVar.d();
        } else {
            xh3.e("system: closed by the user");
            c0cVar.i = false;
            c0cVar.o = false;
            gf6 gf6Var2 = c0cVar.d;
            if (gf6Var2 != null) {
                gf6Var2.b(false);
            }
            lu8 lu8Var4 = c0cVar.f;
            if (lu8Var4 != null) {
                lu8Var4.b();
            }
        }
        if (z || this.x1) {
            return;
        }
        if (PhotoViewer.p9 != null) {
            PhotoViewer.p9.M();
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.r0().C(false, false);
        }
    }

    @Override // android.app.Activity
    public final boolean onPictureInPictureRequested() {
        ((c0c) xh3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((c0c) xh3.c().e).f(pictureInPictureUiState);
    }

    @Override // fy4, gv2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        z = false;
        byte b = 1;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                k3b n = k3b.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z = true;
                }
                Utilities.d.b(new mj8((byte) 10, (Object) n, z));
                this.q1 = -1;
                return;
            }
            return;
        }
        if (w(i, strArr, iArr)) {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (cn.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            h6d.h(iArr, i);
            uub uubVar = uub.K2;
            if (uubVar != null) {
                ab3 ab3Var = uubVar.a;
                Activity activity = uubVar.b;
                boolean z2 = iArr != null && iArr.length == 1 && iArr[0] == 0;
                if (i == 111) {
                    uubVar.w2 = !z2;
                    if (z2 && uubVar.j0 == 0) {
                        uubVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            uubVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new dtb(uubVar, z ? (byte) 1 : (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z2) {
                        MediaController.M();
                        uubVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ab3Var, activity);
                        int i3 = d7c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_folder, 72, d7c.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746864, null));
                        alertDialog$Builder.j(uo6.M0(2131746865, null), new ktb(uubVar, b));
                        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ab3Var, activity);
                        int i4 = d7c.F5;
                        alertDialog$Builder2.l(R.raw.permission_request_camera, 72, d7c.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = cn.W2(uo6.M0(2131746874, null));
                        alertDialog$Builder2.j(uo6.M0(2131746865, null), new ktb(uubVar, (byte) 3));
                        alertDialog$Builder2.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (z2) {
                        l53 l53Var = uubVar.C2;
                        if (l53Var != null) {
                            l53Var.run();
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ab3Var, activity);
                        int i5 = d7c.F5;
                        alertDialog$Builder3.l(R.raw.permission_request_folder, 72, d7c.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = cn.W2(uo6.M0(2131746878, null));
                        alertDialog$Builder3.j(uo6.M0(2131746865, null), new ktb(uubVar, (byte) 6));
                        alertDialog$Builder3.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    }
                    uubVar.C2 = null;
                }
            }
            v28.e().k(v28.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                v28.e().k(v28.x5, Integer.valueOf(i6));
            }
            v28.e().k(v28.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override // fy4, android.app.Activity
    public final void onResume() {
        dr9 dr9Var;
        LaunchActivity launchActivity;
        super.onResume();
        byte b = 0;
        gnd.q(false);
        M1 = true;
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            c0c c0cVar = (c0c) c.e;
            if (c0cVar.f != null && (launchActivity = c0cVar.b) != null && !cn.J1(launchActivity)) {
                c0cVar.d();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                lu8 lu8Var = (lu8) arrayList.get(i);
                qu4 qu4Var = lu8Var.e;
                if (qu4Var != null && lu8Var.c == 1 && qu4Var.i && !qu4Var.O) {
                    if ((!qu4Var.d && qu4Var.b.y() && Settings.canDrawOverlays(qu4Var.c)) != qu4Var.h) {
                        qu4Var.m();
                        qu4Var.a();
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
            }
            c.d();
        }
        byte b2 = 3;
        if (d7c.o == 3) {
            d7c.B(false);
        }
        pq6[] pq6VarArr = pq6.S;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (yuc.h(i3).o() && !pq6.f(i3).M.isEmpty()) {
                pq6.q();
                break;
            }
            i3++;
        }
        I(true);
        v28.e().k(v28.m1, Integer.valueOf(TLObject.FLAG_12));
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        cq7.w1(this.S).n5(null);
        J0();
        Utilities.d.b(new vs3((byte) 20));
        D(0);
        v35 v35Var = v35.n;
        if (v35Var != null) {
            n11 n11Var = v35Var.l;
            if (v35Var.e) {
                cn.r(v35Var.k);
                int i4 = (v35Var.i || n11Var.a >= 0) ? 1 : 0;
                n11Var.a = -1L;
                v35Var.i = false;
                v35Var.d(i4, 0);
            }
        }
        i0();
        cf8 cf8Var = this.C0;
        if (cf8Var == null || cf8Var.b.getVisibility() != 0) {
            this.s0.N();
            if (cn.S1()) {
                ActionBarLayout actionBarLayout = this.u0;
                if (actionBarLayout != null) {
                    actionBarLayout.N();
                }
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout2 != null) {
                    actionBarLayout2.N();
                }
            }
        } else {
            this.s0.m();
            if (cn.S1()) {
                ActionBarLayout actionBarLayout3 = this.u0;
                if (actionBarLayout3 != null) {
                    actionBarLayout3.m();
                }
                ActionBarLayout actionBarLayout4 = this.t0;
                if (actionBarLayout4 != null) {
                    actionBarLayout4.m();
                }
            }
            this.C0.b.l();
            ArrayList arrayList4 = this.D0;
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                ((af8) obj2).l();
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer r0 = PhotoViewer.r0();
            ys8 ys8Var = r0.i0;
            if (ys8Var != null) {
                ys8Var.invalidate();
                cn.h3(new pr7((Object) r0, (int) b, (byte) 9), 100L);
            }
            a1d a1dVar = r0.J2;
            if (a1dVar != null) {
                a1dVar.o0(a1dVar.S() + 1);
                if (r0.c3) {
                    r0.J2.r0(true);
                }
            }
            fs8 fs8Var = r0.P1;
            if (fs8Var != null && (dr9Var = fs8Var.A0.d) != null) {
                dr9Var.postRunnable(dr9Var.x);
            }
        }
        uub uubVar = uub.K2;
        if (uubVar != null) {
            uubVar.P();
        }
        G();
        if (yuc.h(yuc.w0).d0 != null) {
            int i6 = yuc.w0;
            N0(i6, yuc.h(i6).d0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = xwa.f1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = yuc.w0;
                if (this.F0 == null) {
                    sn0 sn0Var = new sn0(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = d7c.X5;
                    sn0Var.x = new GradientDrawable(orientation, new int[]{d7c.v0(null, i8, false), 0});
                    sn0Var.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{d7c.v0(null, i8, false), 0});
                    f8c.h(i8, null, sn0Var);
                    int i9 = (int) (cn.m / cn.p);
                    FrameLayout frameLayout = new FrameLayout(this);
                    sn0Var.addView(frameLayout, new FrameLayout.LayoutParams(-1, cn.M(176.0f) + cn.m));
                    yi9 yi9Var = new yi9(this);
                    yi9Var.f(R.raw.qr_code_logo, v28.s1, v28.s1, null);
                    yi9Var.d();
                    yi9Var.getAnimatedDrawable().G(1);
                    yi9Var.setScaleType(ImageView.ScaleType.CENTER);
                    yi9Var.setPadding(0, 0, 0, cn.M(14.0f));
                    frameLayout.addView(yi9Var, eff.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    yi9Var.setOnClickListener(new rn0(sn0Var));
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    sn0Var.f = scrollView;
                    cn.y3(scrollView, d7c.v0(null, d7c.m8, false));
                    scrollView.setPadding(0, cn.M(16.0f), 0, cn.M(16.0f));
                    scrollView.setClipToPadding(false);
                    sn0Var.addView(scrollView, eff.d(-1, -1.0f, 51, 27.0f, i9 + v28.H2, 27.0f, 130.0f));
                    scrollView.addView(frameLayout2);
                    TextView textView = new TextView(this);
                    int i10 = d7c.A6;
                    f8c.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(cn.o());
                    textView.setText(uo6.M0(2131743265, null));
                    frameLayout2.addView(textView, eff.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    sn0Var.a = textView2;
                    f8c.X(textView2, i10, null);
                    f8c.G(textView2, d7c.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new ym(b));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                    frameLayout2.addView(textView2, eff.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    me meVar = new me(this, b2);
                    sn0Var.d = meVar;
                    meVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    meVar.setBackgroundDrawable(v6c.f(d7c.xi, 4.0f));
                    meVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    sn0Var.addView(meVar, eff.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    meVar.setOnClickListener(new rn0(sn0Var, this));
                    TextView textView3 = new TextView(this);
                    sn0Var.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(cn.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    meVar.addView(textView3, eff.e(-2, -2, 17));
                    me meVar2 = new me((byte) 4, (Context) this, (Object) sn0Var);
                    sn0Var.c = meVar2;
                    meVar2.setWillNotDraw(false);
                    meVar2.setAlpha(0.0f);
                    meVar2.setScaleX(0.1f);
                    meVar2.setScaleY(0.1f);
                    meVar2.setVisibility(4);
                    aj9 aj9Var = new aj9(meVar2);
                    sn0Var.e = aj9Var;
                    aj9Var.d(null, true, false);
                    aj9Var.o = -1;
                    meVar.addView(meVar2, eff.e(36, 36, 17));
                    this.F0 = sn0Var;
                    this.B0.addView(sn0Var, eff.c(-1.0f, -1));
                }
                sn0 sn0Var2 = this.F0;
                sn0Var2.w = 0;
                sn0Var2.n = tL_help_appUpdate;
                sn0Var2.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    sn0Var2.r = mk4.t(null, document);
                }
                if (sn0Var2.getVisibility() != 0) {
                    sn0Var2.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                qh7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                sn0Var2.a.setText(spannableStringBuilder);
                boolean z = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = sn0Var2.b;
                if (z) {
                    textView4.setText(uo6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", cn.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(uo6.M0(2131743271, null));
                }
                v28.f(sn0Var2.s).b(sn0Var2, v28.a2);
                v28.f(sn0Var2.s).b(sn0Var2, v28.b2);
                v28.f(sn0Var2.s).b(sn0Var2, v28.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        z6d.a(this);
        h6d h6dVar = h6d.p1;
        if (h6dVar != null) {
            if (z6d.d() != null) {
                z6d.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                h6dVar.y();
            } else if (VoIPService.getSharedState() == null) {
                h6dVar.x0.b();
            }
            h6dVar.M0 = ((KeyguardManager) h6dVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (z6d.d() != null) {
                z6d.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (z6d.d() != null) {
            z6d.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = y7b.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                x7b x7bVar = ((y7b) it.next()).f;
                if (x7bVar != null) {
                    x7bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        zu zuVar = P1;
        if (zuVar != null) {
            zuVar.run();
            P1 = null;
        }
        cq7 w1 = cq7.w1(this.S);
        if (w1.A3.contains("SETUP_LOGIN_EMAIL") || w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            Utilities.d.b(new on7(cq7.w1(this.S), (byte) 10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #0 {Exception -> 0x012f, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:9:0x0018, B:11:0x00a1, B:15:0x00af, B:17:0x00be, B:19:0x00c2, B:20:0x012b, B:24:0x00cc, B:27:0x00d2, B:28:0x00db, B:30:0x00df, B:31:0x00e5, B:33:0x00e9, B:35:0x00f2, B:36:0x00f8, B:39:0x0102, B:40:0x010b, B:43:0x0111, B:45:0x0119, B:46:0x0122, B:48:0x0126, B:50:0x0030, B:52:0x0034, B:54:0x003e, B:55:0x0056, B:57:0x0062, B:59:0x007a, B:61:0x0086), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // gv2, fv2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSaveInstanceState(Bundle bundle) {
        org.telegram.ui.ActionBar.e eVar;
        try {
            super.onSaveInstanceState(bundle);
            if (cn.S1()) {
                ActionBarLayout actionBarLayout = this.t0;
                if (actionBarLayout == null || actionBarLayout.getFragmentStack().isEmpty()) {
                    ActionBarLayout actionBarLayout2 = this.u0;
                    if (actionBarLayout2 == null || actionBarLayout2.getFragmentStack().isEmpty()) {
                        if (!this.s0.getFragmentStack().isEmpty()) {
                            eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
                        }
                        eVar = null;
                    } else {
                        eVar = this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1);
                    }
                } else {
                    eVar = this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1);
                }
                if (eVar != null) {
                    Bundle arguments = eVar.getArguments();
                    if ((eVar instanceof wx1) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "chat");
                        wx1 wx1Var = (wx1) eVar;
                        if (wx1Var.B4 && wx1Var.k4 == 0) {
                            bundle.putLong("topic_id", wx1Var.c());
                        }
                    } else if ((eVar instanceof fp5) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "group");
                    } else if (eVar instanceof WallpapersListActivity) {
                        bundle.putString("fragment", "wallpapers");
                    } else if (eVar instanceof ProfileActivity) {
                        ProfileActivity profileActivity = (ProfileActivity) eVar;
                        if (profileActivity.N2()) {
                            bundle.putString("fragment", "settings");
                        } else if (profileActivity.i1 != 0 && arguments != null) {
                            bundle.putBundle("args", arguments);
                            bundle.putString("fragment", "chat_profile");
                        }
                    } else if ((eVar instanceof jl1) && arguments != null && arguments.getInt("step") == 0) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "channel");
                    } else if (eVar instanceof rta) {
                        bundle.putString("fragment", "settings2");
                    }
                    eVar.saveSelfArgs(bundle);
                    return;
                }
                return;
            }
            if (!this.s0.getFragmentStack().isEmpty()) {
                eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
                if (eVar != null) {
                }
            }
            eVar = null;
            if (eVar != null) {
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r1 != null) goto L31;
     */
    @Override // fy4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        qu4 qu4Var;
        mu8 mu8Var;
        super.onStart();
        this.x1 = true;
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = true;
            for (int i = 0; i < arrayList.size(); i++) {
                lu8 lu8Var = (lu8) arrayList.get(i);
                if (lu8Var.c == 1 && (qu4Var = lu8Var.e) != null && !qu4Var.h && (mu8Var = qu4Var.m) != null) {
                    mu8Var.post(new jn4(qu4Var, mu8Var, (byte) 15));
                }
            }
        }
        WeakReference weakReference = k31.e;
        Activity activity = weakReference == null ? null : (Activity) weakReference.get();
        if (activity != null && activity != this) {
            k31.z(activity);
        }
        if (k31.b == null) {
            k31.e = new WeakReference(this);
            try {
                if (TextUtils.isEmpty(k31.d)) {
                    String a = o4f.a(this);
                    k31.d = a;
                }
                i31 i31Var = new i31();
                nqa nqaVar = new nqa();
                nqaVar.b = new WeakReference(i31Var);
                k31.c = nqaVar;
                String str = k31.d;
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(str)) {
                    intent.setPackage(str);
                }
                if (!bindService(intent, nqaVar, 33)) {
                    k31.c = null;
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        org.telegram.messenger.a.y = false;
        bn5.k(this);
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null) {
            ul5Var.j1();
        }
        f8a f8aVar = f8a.T0;
        if (f8aVar != null) {
            f8aVar.L0 = false;
            f8aVar.v();
        }
    }

    @Override // fy4, android.app.Activity
    public final void onStop() {
        qu4 qu4Var;
        super.onStop();
        qf5 qf5Var = kbf.b;
        if (qf5Var != null && qf5Var.e == this && Build.VERSION.SDK_INT < 30) {
            qf5 qf5Var2 = kbf.b;
            if (!qf5Var2.f) {
                qf5Var2.c("AUTH_CANCELED");
                kbf.b.e();
            }
        }
        this.x1 = false;
        xh3 c = xh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((c0c) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                lu8 lu8Var = (lu8) arrayList.get(i);
                byte b = lu8Var.c;
                iu8 iu8Var = lu8Var.a;
                if (b == 1 && (qu4Var = lu8Var.e) != null && !qu4Var.h && iu8Var.D0()) {
                    iu8Var.a();
                    lu8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().h1();
        }
        k31.z(this);
        org.telegram.messenger.a.y = true;
        bn5.k(this);
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null) {
            ul5Var.i1();
        }
        f8a f8aVar = f8a.T0;
        if (f8aVar != null) {
            f8aVar.L0 = true;
            f8aVar.v();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        ((c0c) xh3.c().e).g();
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null) {
            if (!actionBarLayout.Y0.isEmpty()) {
                ((org.telegram.ui.ActionBar.e) bs1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, j31 j31Var) {
        if (j31Var != null) {
            j31Var.d();
        }
        cq7 w1 = cq7.w1(i);
        w1.e2().a(str, null, new me6((byte) 0, i, this, w1, j31Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        cpb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i >= jArr2.length) {
                z2 = true;
                break;
            }
            TLRPC.User b2 = cq7.w1(this.S).b2(Long.valueOf(jArr2[i]));
            if (b2 != null && !b2.stories_hidden) {
                z2 = false;
                break;
            }
            i++;
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            uob S1 = cq7.w1(this.S).S1();
            ArrayList arrayList = new ArrayList(z2 ? S1.h : S1.g);
            boolean z3 = z2;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    TLRPC.User b22 = cq7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
                    if (b22 == null || !b22.stories_hidden) {
                        arrayList4.add(Long.valueOf(jArr2[i2]));
                    }
                }
                Object[] array = arrayList4.toArray();
                int length = array.length;
                long[] jArr3 = new long[length];
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = array[i3];
                    obj.getClass();
                    jArr3[i3] = ((Number) obj).longValue();
                }
                jArr2 = jArr3;
            }
            int i4 = 0;
            if (z) {
                while (i4 < jArr2.length) {
                    i4 = u9e.f(i4, 1, jArr2[i4], arrayList3);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = u9e.f(i4, 1, jArr2[i4], arrayList2);
                }
            }
            if (!arrayList3.isEmpty() && z) {
                cq7 w1 = cq7.w1(this.S);
                int[] iArr = {arrayList3.size()};
                h56 h56Var = new h56((Object) this, (Object) iArr, (Object) jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    long longValue = ((Long) arrayList3.get(i5)).longValue();
                    TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
                    TLRPC.InputPeer n1 = w1.n1(longValue);
                    tLMethod_stories_getPeerStories.peer = n1;
                    if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_stories_getPeerStories, new rl7((Object) w1, longValue, (Object) h56Var, (byte) 3));
                    }
                }
                return;
            }
            long e = yuc.h(this.S).e();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                long n = im3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer);
                if (n != e && !arrayList2.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (R instanceof eq3) {
                try {
                    a = cpb.a(((eq3) R).I0.h);
                } catch (Exception unused) {
                }
                cpb cpbVar = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, cpbVar, false);
            }
            a = null;
            cpb cpbVar2 = a;
            R.getOrCreateStoryViewer().z();
            R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, cpbVar2, false);
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        nob nobVar;
        nob z2;
        qh7 f;
        qh7 f2;
        TL_stories.StoryItem storyItem2;
        uob S1 = cq7.w1(this.S).S1();
        TL_stories.PeerStories x = S1.x(j);
        cpb cpbVar = null;
        if (x != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= x.stories.size()) {
                    storyItem2 = null;
                    break;
                } else {
                    if (x.stories.get(i2).id == i) {
                        storyItem2 = x.stories.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (storyItem2 != null) {
                storyItem2.dialogId = j;
                org.telegram.ui.ActionBar.e R = R();
                if (R != null) {
                    if (R instanceof eq3) {
                        try {
                            cpbVar = cpb.a(((eq3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    cpb cpbVar2 = cpbVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, cpbVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            nob z3 = S1.z(0, -1, j, true);
            if (z3 == null || (f2 = z3.f(i)) == null) {
                z3 = null;
            } else {
                storyItem = f2.l;
            }
            if (storyItem != null || (z2 = S1.z(1, -1, j, true)) == null || (f = z2.f(i)) == null) {
                nobVar = z3;
            } else {
                storyItem = f.l;
                nobVar = z2;
            }
            if (storyItem != null && nobVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof eq3) {
                    try {
                        cpbVar = cpb.a(((eq3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                cpb cpbVar3 = cpbVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, nobVar, null, cpbVar3, false);
                return;
            }
        }
        TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
        tLMethod_stories_getStoriesByID.peer = cq7.w1(this.S).n1(j);
        tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_stories_getStoriesByID, new ke6(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, c7c c7cVar) {
        int i = c7cVar.j0;
        b7c d = c7cVar.d(tL_theme, this.S, 0);
        c7cVar.d0 = c7cVar.c0;
        c7cVar.u(d.a);
        d.s = tL_wallPaper;
        u0(new y9c(c7cVar, i != c7cVar.j0, 0, false, false));
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        cn.g = -10;
        cn.h = -10;
        cn.i = null;
        super.setRequestedOrientation(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06c0 A[LOOP:4: B:211:0x06b8->B:213:0x06c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04bd  */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v23, types: [android.net.Uri, java.lang.CharSequence, java.lang.String, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v24 */
    @Override // yp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(eq3 eq3Var, ArrayList arrayList, final CharSequence charSequence, boolean z, boolean z2, int i, final int i2, gjc gjcVar) {
        wx1 wx1Var;
        final wx1 wx1Var2;
        CharSequence charSequence2;
        boolean z3;
        qh7 qh7Var;
        wx1 wx1Var3;
        long j;
        long j2;
        k5 k5Var;
        int i3;
        boolean z4;
        boolean z5;
        boolean z6;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        int size;
        ArrayList arrayList2;
        int i4;
        CharSequence charSequence6;
        LaunchActivity launchActivity;
        int i5;
        ArrayList arrayList3;
        LaunchActivity launchActivity2;
        CharSequence charSequence7;
        int i6;
        boolean z7;
        boolean z8;
        CharSequence charSequence8;
        CharSequence charSequence9;
        CharSequence charSequence10;
        boolean z9;
        ArrayList arrayList4;
        TLRPC.Message message;
        String str;
        LaunchActivity launchActivity3;
        ?? r10;
        final LaunchActivity launchActivity4 = this;
        final ArrayList arrayList5 = arrayList;
        final int currentAccount = eq3Var != null ? eq3Var.getCurrentAccount() : launchActivity4.S;
        Uri uri = launchActivity4.b0;
        boolean z10 = true;
        boolean z11 = false;
        if (uri != null) {
            ArrayList arrayList6 = launchActivity4.a0 != null ? new ArrayList(launchActivity4.a0) : null;
            ef efVar = new ef(3, null, launchActivity4);
            epa.B(currentAccount).P(((ps7) arrayList5.get(0)).a, launchActivity4.b0, launchActivity4.a0, new fe6(launchActivity4, currentAccount, eq3Var, z, arrayList6, uri, efVar));
            try {
                efVar.r(300L);
            } catch (Exception unused) {
            }
            launchActivity3 = launchActivity4;
            r10 = 0;
        } else {
            eq3 eq3Var2 = eq3Var;
            final boolean z12 = eq3Var2 == null || eq3Var2.O2 || z2;
            int i7 = i != 0 ? i : eq3Var2 == null ? 0 : eq3Var2.P2;
            boolean z13 = eq3Var2 != null && eq3Var2.R2;
            if (arrayList5.size() <= 1) {
                long j3 = ((ps7) arrayList5.get(0)).a;
                Bundle m = yw2.m("scrollToTopOnResume", true);
                if (!cn.S1()) {
                    v28.f(currentAccount).k(v28.s, new Object[0]);
                }
                if (im3.B(j3)) {
                    m.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (im3.D(j3)) {
                    m.putLong("user_id", j3);
                } else {
                    m.putLong("chat_id", -j3);
                }
                if (cq7.w1(currentAccount).C(m, eq3Var2, null, null)) {
                    wx1 wx1Var4 = new wx1(m);
                    nx4.a(wx1Var4, (ps7) arrayList5.get(0));
                    wx1Var = wx1Var4;
                }
                return false;
            }
            wx1Var = null;
            ArrayList arrayList7 = launchActivity4.e0;
            int size2 = arrayList7 != null ? arrayList7.size() : 0;
            if (launchActivity4.V != null) {
                size2++;
            }
            if (launchActivity4.W != null) {
                size2++;
            }
            ArrayList arrayList8 = launchActivity4.Y;
            if (arrayList8 != null) {
                size2 += arrayList8.size();
            }
            ArrayList arrayList9 = launchActivity4.Z;
            if (arrayList9 != null) {
                size2 += arrayList9.size();
            }
            ArrayList arrayList10 = launchActivity4.a0;
            if (arrayList10 != null) {
                size2 += arrayList10.size();
            }
            if (launchActivity4.V == null && launchActivity4.W == null && launchActivity4.Y == null && launchActivity4.Z == null && launchActivity4.a0 == null && launchActivity4.X != null) {
                size2++;
            }
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                if (el.h(launchActivity4, launchActivity4.S, ((ps7) arrayList5.get(i8)).a, size2 > 1)) {
                    return false;
                }
            }
            if (gjcVar != null) {
                gjcVar.removeSelfFromStack();
            }
            ArrayList arrayList11 = launchActivity4.e0;
            if (arrayList11 != null && arrayList11.size() == 1) {
                ArrayList arrayList12 = launchActivity4.h0;
                if (!arrayList12.isEmpty()) {
                    mn8 mn8Var = new mn8((org.telegram.ui.ActionBar.e) y50.g(1, arrayList12), null, null, launchActivity4.f0, null, null, null, null, null);
                    wx1Var2 = wx1Var;
                    final int i9 = i7;
                    mn8Var.D1 = new c62() { // from class: ge6
                        @Override // c62
                        public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z14, int i10, long j4) {
                            qh7 qh7Var2;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message2;
                            String str2 = LaunchActivity.I1;
                            wx1 wx1Var5 = wx1Var2;
                            if (wx1Var5 != null) {
                                ((ActionBarLayout) LaunchActivity.this.O()).U(wx1Var5, true, false);
                            }
                            k5 a = k5.a(yuc.w0);
                            int i11 = a.a;
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList13 = arrayList5;
                                if (i12 >= arrayList13.size()) {
                                    return;
                                }
                                long j5 = ((ps7) arrayList13.get(i12)).a;
                                long j6 = ((ps7) arrayList13.get(i12)).b;
                                if (j6 == 0 || (g = cq7.w1(i11).m4.g(-j5, j6)) == null || (message2 = g.topicStartMessage) == null) {
                                    qh7Var2 = null;
                                } else {
                                    qh7Var2 = new qh7(i11, message2, false, false);
                                    qh7Var2.p = true;
                                }
                                qh7 qh7Var3 = qh7Var2;
                                int i13 = i9;
                                int i14 = i10 != 0 ? i10 : i13;
                                int i15 = i2;
                                cpa g2 = cpa.g(tL_userContact_old2, j5, qh7Var3, qh7Var3, null, null, z14, i14, i15);
                                CharSequence charSequence11 = charSequence;
                                if (TextUtils.isEmpty(charSequence11)) {
                                    g2.Q = 0L;
                                }
                                g2.L = false;
                                epa.B(currentAccount).q0(g2);
                                if (!TextUtils.isEmpty(charSequence11)) {
                                    epa.Z(a, charSequence11, j5, 0L, z12, i10 != 0 ? i10 : i13, i15);
                                }
                                i12++;
                            }
                        }

                        @Override // c62
                        public final void a(ArrayList arrayList13, String str2, boolean z14, int i10, long j4, boolean z15) {
                        }
                    };
                    ((org.telegram.ui.ActionBar.e) y50.g(1, arrayList12)).showDialog(mn8Var);
                    launchActivity3 = launchActivity4;
                    wx1 wx1Var5 = wx1Var2;
                    if (eq3Var != null && wx1Var5 == null && !z10) {
                        eq3Var.finishFragment();
                    }
                    r10 = 0;
                }
            }
            wx1Var2 = wx1Var;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence2 = charSequence;
            } else {
                launchActivity4.X = charSequence;
                charSequence2 = null;
            }
            Object[] objArr = eq3Var2 != null && eq3Var2.G3();
            if (objArr != false) {
                ArrayList arrayList13 = eq3Var2.I2;
                ArrayList arrayList14 = new ArrayList();
                if (arrayList13 != null) {
                    int size3 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList13.get(i10);
                        i10++;
                        l17 l17Var = (l17) obj;
                        dpa dpaVar = new dpa();
                        boolean z14 = l17Var.b;
                        if (z14 || (str = l17Var.h) == null) {
                            String str2 = l17Var.I;
                            if (str2 != null) {
                                dpaVar.c = str2;
                            }
                        } else {
                            dpaVar.c = str;
                        }
                        dpaVar.e = l17Var.c;
                        dpaVar.f = l17Var.g;
                        dpaVar.o = z14;
                        dpaVar.p = l17Var.d();
                        dpaVar.q = l17Var.i();
                        boolean z15 = z11;
                        dpaVar.z = l17Var.m;
                        dpaVar.A = l17Var.P;
                        CharSequence charSequence11 = l17Var.a;
                        dpaVar.d = charSequence11 != null ? charSequence11.toString() : null;
                        dpaVar.i = l17Var.n;
                        dpaVar.j = l17Var.r;
                        dpaVar.h = l17Var.x;
                        dpaVar.k = l17Var.s;
                        dpaVar.r = l17Var.L;
                        dpaVar.x = l17Var.c();
                        arrayList14.add(dpaVar);
                        z11 = z15;
                    }
                }
                boolean z16 = z11;
                launchActivity4.Y = arrayList14;
                if (!arrayList14.isEmpty()) {
                    CharSequence charSequence12 = launchActivity4.X;
                    if (charSequence12 == null) {
                        charSequence12 = "";
                    }
                    CharSequence[] charSequenceArr = new CharSequence[1];
                    charSequenceArr[z16 ? 1 : 0] = charSequence12;
                    ArrayList Z = i57.e0(launchActivity4.S).Z(charSequenceArr, z16, true);
                    CharSequence charSequence13 = charSequenceArr[z16 ? 1 : 0];
                    String charSequence14 = charSequence13 == null ? null : charSequence13.toString();
                    for (int i11 = 0; i11 < launchActivity4.Y.size(); i11++) {
                        dpa dpaVar2 = (dpa) launchActivity4.Y.get(i11);
                        if (i11 == 0) {
                            dpaVar2.d = charSequence14;
                            dpaVar2.i = Z;
                        } else {
                            dpaVar2.d = null;
                            dpaVar2.i = null;
                        }
                    }
                }
                launchActivity4.V = null;
                launchActivity4.X = null;
            }
            boolean z17 = false;
            CharSequence charSequence15 = null;
            int i12 = 0;
            while (i12 < arrayList5.size()) {
                long j4 = ((ps7) arrayList5.get(i12)).a;
                long j5 = ((ps7) arrayList5.get(i12)).b;
                k5 a = k5.a(yuc.w0);
                int i13 = a.a;
                if (j5 != 0) {
                    z3 = z17;
                    TLRPC.TL_forumTopic g = cq7.w1(i13).m4.g(-j4, j5);
                    if (g != null && (message = g.topicStartMessage) != null) {
                        qh7 qh7Var2 = new qh7(i13, message, false, false);
                        qh7Var2.p = true;
                        qh7Var = qh7Var2;
                        if (wx1Var2 == null) {
                            ((ActionBarLayout) launchActivity4.O()).U(wx1Var2, eq3Var2 != null, eq3Var2 == null || launchActivity4.V != null || ((arrayList4 = launchActivity4.Y) != null && arrayList4.size() > 0));
                            boolean z18 = eq3Var2 != null;
                            String str3 = launchActivity4.V;
                            if (str3 == null || j5 != 0 || objArr == true) {
                                ArrayList arrayList15 = launchActivity4.Y;
                                if (arrayList15 == null || arrayList15.size() <= 0 || j5 != 0 || objArr == true) {
                                    boolean z19 = z13;
                                    z3 = z18;
                                    CharSequence charSequence16 = charSequence15;
                                    i3 = i13;
                                    wx1Var3 = wx1Var2;
                                    j = j5;
                                    if (launchActivity4.V != null) {
                                        CharSequence charSequence17 = launchActivity4.X;
                                        if (charSequence17 == null || charSequence17.length() > 1024) {
                                            charSequence8 = charSequence16;
                                        } else {
                                            CharSequence charSequence18 = launchActivity4.X;
                                            launchActivity4.X = null;
                                            charSequence8 = charSequence18;
                                        }
                                        ArrayList arrayList16 = new ArrayList();
                                        arrayList16.add(launchActivity4.V);
                                        j2 = j4;
                                        k5Var = a;
                                        epa.V(k5Var, arrayList16, arrayList16, null, charSequence8, null, j2, qh7Var, qh7Var, z12, i7);
                                        z13 = z19;
                                        charSequence15 = charSequence8;
                                    } else {
                                        j2 = j4;
                                        k5Var = a;
                                        ArrayList arrayList17 = launchActivity4.Y;
                                        if (arrayList17 == null || arrayList17.size() <= 0) {
                                            z13 = z19;
                                        } else {
                                            CharSequence charSequence19 = launchActivity4.X;
                                            if (charSequence19 != null && charSequence19.length() <= 1024) {
                                                CharSequence[] charSequenceArr2 = {launchActivity4.X};
                                                ((dpa) launchActivity4.Y.get(0)).i = i57.e0(launchActivity4.S).Z(charSequenceArr2, false, true);
                                                ((dpa) launchActivity4.Y.get(0)).d = charSequenceArr2[0].toString();
                                                launchActivity4.X = null;
                                            }
                                            ArrayList arrayList18 = launchActivity4.Y;
                                            int i14 = i7;
                                            qh7 qh7Var3 = qh7Var;
                                            epa.W(k5Var, arrayList18, j2, qh7Var3, qh7Var, null, null, z19, arrayList18.size() > 1, null, null, z12, i14, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                            j2 = j2;
                                            z13 = z19;
                                            i7 = i14;
                                            qh7Var = qh7Var3;
                                        }
                                        charSequence15 = charSequence16;
                                    }
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    ArrayList arrayList19 = launchActivity4.Y;
                                    CharSequence charSequence20 = (charSequence2 == null || charSequence2.length() == 0) ? launchActivity4.X : charSequence2;
                                    boolean z20 = z13;
                                    ArrayList b6 = wx1.b6(arrayList19, wx1Var2.B(), charSequence20);
                                    if (b6.isEmpty()) {
                                        z3 = z18;
                                        charSequence9 = charSequence15;
                                        i3 = i13;
                                        z9 = false;
                                        wx1Var3 = wx1Var2;
                                        j = j5;
                                        charSequence10 = null;
                                    } else {
                                        if (wx1Var2.getParentActivity() != null) {
                                            boolean[] zArr = new boolean[b6.size()];
                                            Arrays.fill(zArr, true);
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            PhotoViewer.r0().U1(null, wx1Var2, wx1Var2.Ma);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            ArrayList arrayList20 = new ArrayList(b6);
                                            int size4 = b6.size() - 1;
                                            qv1 qv1Var = new qv1(wx1Var2, b6, zArr);
                                            i3 = i13;
                                            wx1 wx1Var6 = wx1Var2;
                                            j = j5;
                                            r0.p1(arrayList20, size4, 0, false, qv1Var, wx1Var6);
                                            wx1Var3 = wx1Var6;
                                            charSequence10 = null;
                                        } else {
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            i3 = i13;
                                            wx1Var3 = wx1Var2;
                                            j = j5;
                                            charSequence10 = null;
                                            wx1Var3.M6(charSequence20, null);
                                            wx1Var3.Kb(0, b6, false, false);
                                            wx1Var3.K4();
                                        }
                                        z9 = true;
                                    }
                                    if (z9) {
                                        launchActivity4.X = charSequence10;
                                    }
                                    charSequence15 = charSequence9;
                                    j2 = j4;
                                    k5Var = a;
                                    z7 = false;
                                    z8 = z9;
                                    z13 = z20;
                                }
                            } else {
                                wx1Var2.Na(launchActivity4.X, str3);
                                launchActivity4.X = null;
                                z3 = z18;
                                j2 = j4;
                                i3 = i13;
                                z7 = true;
                                z8 = false;
                                wx1Var3 = wx1Var2;
                                k5Var = a;
                                j = j5;
                            }
                            z4 = z13;
                            z6 = z7;
                            z5 = z8;
                        } else {
                            wx1Var3 = wx1Var2;
                            j = j5;
                            CharSequence charSequence21 = charSequence15;
                            j2 = j4;
                            k5Var = a;
                            i3 = i13;
                            if (launchActivity4.V != null) {
                                CharSequence charSequence22 = launchActivity4.X;
                                if (charSequence22 == null || charSequence22.length() > 1024) {
                                    charSequence3 = charSequence21;
                                } else {
                                    CharSequence charSequence23 = launchActivity4.X;
                                    launchActivity4.X = null;
                                    charSequence3 = charSequence23;
                                }
                                ArrayList arrayList21 = new ArrayList();
                                arrayList21.add(launchActivity4.V);
                                epa.V(k5Var, arrayList21, arrayList21, null, charSequence3, null, j2, qh7Var, qh7Var, z12, i7);
                                charSequence15 = charSequence3;
                            } else {
                                charSequence15 = charSequence21;
                            }
                            if (launchActivity4.Y != null) {
                                CharSequence charSequence24 = launchActivity4.X;
                                if (charSequence24 != null && charSequence24.length() <= 1024) {
                                    CharSequence[] charSequenceArr3 = {launchActivity4.X};
                                    ((dpa) launchActivity4.Y.get(0)).i = i57.e0(launchActivity4.S).Z(charSequenceArr3, false, true);
                                    ((dpa) launchActivity4.Y.get(0)).d = charSequenceArr3[0].toString();
                                    launchActivity4.X = null;
                                }
                                ArrayList arrayList22 = launchActivity4.Y;
                                int i15 = i7;
                                qh7 qh7Var4 = qh7Var;
                                boolean z21 = z13;
                                epa.W(k5Var, arrayList22, j2, qh7Var4, qh7Var, null, null, z21, arrayList22.size() > 1, null, null, z12, i15, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                j2 = j2;
                                z4 = z21;
                                i7 = i15;
                                qh7Var = qh7Var4;
                            } else {
                                z4 = z13;
                            }
                            z5 = false;
                            z6 = false;
                        }
                        boolean z22 = z3;
                        if (launchActivity4.Z == null || launchActivity4.a0 != null) {
                            charSequence4 = launchActivity4.X;
                            if (charSequence4 != null && charSequence4.length() <= 1024) {
                                ArrayList arrayList23 = launchActivity4.Z;
                                size = arrayList23 == null ? arrayList23.size() : 0;
                                arrayList2 = launchActivity4.a0;
                                if (size + (arrayList2 == null ? arrayList2.size() : 0) == 1) {
                                    charSequence15 = launchActivity4.X;
                                    launchActivity4.X = null;
                                }
                            }
                            CharSequence charSequence25 = charSequence15;
                            epa.V(k5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence25, launchActivity4.c0, j2, qh7Var, qh7Var, z12, i7);
                            charSequence5 = charSequence25;
                        } else {
                            charSequence5 = charSequence15;
                        }
                        k5 k5Var2 = k5Var;
                        if (launchActivity4.W != null) {
                            File file = new File(launchActivity4.W);
                            if (file.exists()) {
                                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                                tL_document.file_reference = new byte[0];
                                tL_document.dc_id = TLObject.FLAG_31;
                                tL_document.id = xwa.p();
                                tL_document.user_id = yuc.h(i3).e();
                                tL_document.mime_type = "audio/ogg";
                                tL_document.date = ConnectionsManager.getInstance(i3).getCurrentTime();
                                tL_document.size = (int) file.length();
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.voice = true;
                                byte[] waveform = MediaController.getWaveform(file.getAbsolutePath());
                                tL_documentAttributeAudio.waveform = waveform;
                                if (waveform != null) {
                                    tL_documentAttributeAudio.flags |= 4;
                                }
                                tL_document.attributes.add(tL_documentAttributeAudio);
                                i4 = 0;
                                CharSequence[] charSequenceArr4 = {launchActivity4.X};
                                ArrayList Z2 = i57.e0(launchActivity4.S).Z(charSequenceArr4, false, true);
                                epa B = epa.B(i3);
                                String absolutePath = file.getAbsolutePath();
                                CharSequence charSequence26 = charSequenceArr4[0];
                                long j6 = j2;
                                qh7 qh7Var5 = qh7Var;
                                int i16 = i7;
                                cpa f = cpa.f(tL_document, null, absolutePath, j6, qh7Var5, qh7Var, charSequence26 == null ? null : charSequence26.toString(), Z2, null, null, z12, i16, i2, 0, null, null, false);
                                j2 = j6;
                                qh7Var = qh7Var5;
                                i7 = i16;
                                B.q0(f);
                                if (launchActivity4.X != null) {
                                    launchActivity4.X = null;
                                }
                                long j7 = j;
                                charSequence6 = launchActivity4.X;
                                launchActivity = launchActivity4;
                                if (charSequence6 != null) {
                                    i5 = i4;
                                    D0(k5Var2, eq3Var2, charSequence6, j2, qh7Var, j7, z12, i7, i2);
                                } else {
                                    i5 = i4;
                                }
                                arrayList3 = launchActivity.e0;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    i6 = i5;
                                    while (i6 < launchActivity.e0.size()) {
                                        TLRPC.User user = (TLRPC.User) launchActivity.e0.get(i6);
                                        epa B2 = epa.B(currentAccount);
                                        long j8 = j2;
                                        qh7 qh7Var6 = qh7Var;
                                        cpa g2 = cpa.g(user, j8, qh7Var6, qh7Var, null, null, z12, i7, i2);
                                        j2 = j8;
                                        qh7Var = qh7Var6;
                                        B2.q0(g2);
                                        i6++;
                                        launchActivity = this;
                                    }
                                }
                                if (!TextUtils.isEmpty(charSequence2) || z6 || z5) {
                                    launchActivity2 = this;
                                    charSequence7 = charSequence2;
                                } else {
                                    launchActivity2 = this;
                                    charSequence7 = charSequence2;
                                    D0(k5Var2, eq3Var, charSequence7, j2, qh7Var, j7, z12, i7, i2);
                                }
                                i12++;
                                eq3Var2 = eq3Var;
                                arrayList5 = arrayList;
                                charSequence2 = charSequence7;
                                wx1Var2 = wx1Var3;
                                launchActivity4 = launchActivity2;
                                z13 = z4;
                                z17 = z22;
                                charSequence15 = charSequence5;
                            }
                        }
                        i4 = 0;
                        long j72 = j;
                        charSequence6 = launchActivity4.X;
                        launchActivity = launchActivity4;
                        if (charSequence6 != null) {
                        }
                        arrayList3 = launchActivity.e0;
                        if (arrayList3 != null) {
                            i6 = i5;
                            while (i6 < launchActivity.e0.size()) {
                            }
                        }
                        if (TextUtils.isEmpty(charSequence2)) {
                        }
                        launchActivity2 = this;
                        charSequence7 = charSequence2;
                        i12++;
                        eq3Var2 = eq3Var;
                        arrayList5 = arrayList;
                        charSequence2 = charSequence7;
                        wx1Var2 = wx1Var3;
                        launchActivity4 = launchActivity2;
                        z13 = z4;
                        z17 = z22;
                        charSequence15 = charSequence5;
                    }
                } else {
                    z3 = z17;
                }
                qh7Var = null;
                if (wx1Var2 == null) {
                }
                boolean z222 = z3;
                if (launchActivity4.Z == null) {
                }
                charSequence4 = launchActivity4.X;
                if (charSequence4 != null) {
                    ArrayList arrayList232 = launchActivity4.Z;
                    if (arrayList232 == null) {
                    }
                    arrayList2 = launchActivity4.a0;
                    if (size + (arrayList2 == null ? arrayList2.size() : 0) == 1) {
                    }
                }
                CharSequence charSequence252 = charSequence15;
                epa.V(k5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence252, launchActivity4.c0, j2, qh7Var, qh7Var, z12, i7);
                charSequence5 = charSequence252;
                k5 k5Var22 = k5Var;
                if (launchActivity4.W != null) {
                }
                i4 = 0;
                long j722 = j;
                charSequence6 = launchActivity4.X;
                launchActivity = launchActivity4;
                if (charSequence6 != null) {
                }
                arrayList3 = launchActivity.e0;
                if (arrayList3 != null) {
                }
                if (TextUtils.isEmpty(charSequence2)) {
                }
                launchActivity2 = this;
                charSequence7 = charSequence2;
                i12++;
                eq3Var2 = eq3Var;
                arrayList5 = arrayList;
                charSequence2 = charSequence7;
                wx1Var2 = wx1Var3;
                launchActivity4 = launchActivity2;
                z13 = z4;
                z17 = z222;
                charSequence15 = charSequence5;
            }
            z10 = z17;
            launchActivity3 = launchActivity4;
            wx1 wx1Var52 = wx1Var2;
            if (eq3Var != null) {
                eq3Var.finishFragment();
            }
            r10 = 0;
        }
        launchActivity3.Y = r10;
        launchActivity3.V = r10;
        launchActivity3.W = r10;
        launchActivity3.X = r10;
        launchActivity3.Z = r10;
        launchActivity3.d0 = r10;
        launchActivity3.e0 = r10;
        launchActivity3.f0 = r10;
        launchActivity3.b0 = r10;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(final int i, int i2, final TLRPC.Chat chat, final int i3, TLRPC.TL_forumTopic tL_forumTopic, final Runnable runnable, final String str, final Integer num, final byte[] bArr, final int i4, final ArrayList arrayList, final int i5) {
        final int i6;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ArrayList arrayList2;
        if (tL_forumTopic == null) {
            i6 = i2;
            tL_forumTopic2 = cq7.w1(i).m4.g(chat.id, i6);
        } else {
            i6 = i2;
            tL_forumTopic2 = tL_forumTopic;
        }
        if (tL_forumTopic2 == null) {
            TLMethod_messages_getForumTopicsByID tLMethod_messages_getForumTopicsByID = new TLMethod_messages_getForumTopicsByID();
            tLMethod_messages_getForumTopicsByID.peer = cq7.w1(this.S).n1(-chat.id);
            tLMethod_messages_getForumTopicsByID.topics.add(Integer.valueOf(i6));
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getForumTopicsByID, new RequestDelegate() { // from class: td6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    final LaunchActivity launchActivity = LaunchActivity.this;
                    final int i7 = i;
                    final TLRPC.Chat chat2 = chat;
                    final int i8 = i6;
                    final int i9 = i3;
                    final Runnable runnable2 = runnable;
                    final String str3 = str;
                    final Integer num2 = num;
                    final byte[] bArr2 = bArr;
                    final int i10 = i4;
                    final ArrayList arrayList3 = arrayList;
                    final int i11 = i5;
                    cn.g3(new Runnable() { // from class: xd6
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = LaunchActivity.I1;
                            if (tL_error == null) {
                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                jv6 jv6Var = new jv6();
                                for (int i12 = 0; i12 < tL_messages_forumTopics.messages.size(); i12++) {
                                    jv6Var.k(tL_messages_forumTopics.messages.get(i12).id, tL_messages_forumTopics.messages.get(i12));
                                }
                                int i13 = i7;
                                cq7.w1(i13).p4(tL_messages_forumTopics.users, false);
                                cq7.w1(i13).i4(tL_messages_forumTopics.chats, false);
                                gic gicVar = cq7.w1(i13).m4;
                                TLRPC.Chat chat3 = chat2;
                                gicVar.v(chat3.id, tL_messages_forumTopics.topics, jv6Var, false, 2, -1);
                                gic gicVar2 = cq7.w1(i13).m4;
                                long j = chat3.id;
                                int i14 = i8;
                                LaunchActivity.this.t0(i13, i14, chat3, i9, gicVar2.g(j, i14), runnable2, str3, num2, bArr2, i10, arrayList3, i11);
                            }
                        }
                    });
                }
            });
            return;
        }
        ArrayList arrayList3 = this.h0;
        org.telegram.ui.ActionBar.e eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) y50.g(1, arrayList3) : null;
        if (eVar instanceof wx1) {
            wx1 wx1Var = (wx1) eVar;
            if (wx1Var.a() == (-chat.id) && wx1Var.B4 && wx1Var.c() == tL_forumTopic2.id) {
                if (str != null) {
                    wx1Var.Vb(i3, i5, str);
                }
                wx1Var.o8 = num;
                wx1Var.Bb(i3, i4, true, 0, true, 0, null, null, null);
                if (runnable == null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i3 != tL_forumTopic2.id) {
            bundle.putInt("message_id", Math.max(1, i3));
        }
        if (num != null) {
            bundle.putInt("task_id", num.intValue());
        }
        wx1 wx1Var2 = new wx1(bundle);
        if (arrayList.isEmpty()) {
            TLRPC.Message message = new TLRPC.Message();
            message.id = 1;
            message.action = new TLRPC.TL_messageActionChannelMigrateFrom();
            arrayList2 = arrayList;
            arrayList2.add(new qh7(i, message, false, false));
        } else {
            arrayList2 = arrayList;
        }
        wx1Var2.Zb(arrayList2, chat, i3, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i3 != tL_forumTopic2.id) {
            if (str != null) {
                wx1Var2.Vb(i3, i5, str);
            } else {
                wx1Var2.o8 = num;
                wx1Var2.j8 = i3;
            }
            wx1Var2.Bb(i3, i4, true, 0, true, 0, null, null, null);
        }
        u0(wx1Var2);
        if (runnable == null) {
        }
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (r7 == null) goto L28;
     */
    @Override // yp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(eq3 eq3Var) {
        crb l;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = this.Y;
        if (arrayList == null || arrayList.isEmpty()) {
            String str = this.V;
            if (str != null) {
                l17 l17Var = new l17(0, str, 0, true, 0, 0);
                try {
                    Bitmap q = epa.q(1, str);
                    File file = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            q.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            l17Var.c = file.getAbsolutePath();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                rk4.g(th, true);
                            } catch (Throwable th2) {
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                l = crb.l(l17Var);
            }
            l = null;
        } else {
            ArrayList b6 = wx1.b6(this.Y, false, null);
            if (!b6.isEmpty()) {
                l = crb.l((l17) b6.get(0));
            }
            l = null;
        }
        if (l == null) {
            return false;
        }
        zz n = cq7.w1(this.S).S1().n();
        if (n != null && n.a(this.S, 1)) {
            eq3Var.showDialog(new ph6(n.b(), this.S, null, this, eq3Var));
            return false;
        }
        l.o = true;
        l.M = false;
        uub.D(this, this.S).S(null, l, 0L);
        eq3Var.finishFragment();
        this.Y = null;
        this.V = null;
        this.W = null;
        this.X = null;
        this.Z = null;
        this.d0 = null;
        this.e0 = null;
        this.f0 = null;
        this.b0 = null;
        return true;
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    public final void w0(long j) {
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i >= arrayList.size()) {
                org.telegram.ui.ActionBar.e T = T();
                if (T != null && T.sheetsStack != null) {
                    for (int i2 = 0; i2 < T.sheetsStack.size(); i2++) {
                        if (T.sheetsStack.get(i2).s()) {
                            T.sheetsStack.get(i2);
                        }
                    }
                }
                r94 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                le6 le6Var = new le6(this, b);
                TLRPC.User b2 = cq7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    le6Var.a(b2);
                    return;
                } else {
                    qs7.a0(this.S).a.b(new gj2((Object) this, j, (Object) le6Var, (byte) 29));
                    return;
                }
            }
            if (arrayList.get(i) instanceof rz0) {
                rz0 rz0Var = (rz0) arrayList.get(i);
                if (rz0Var.isShowing() && rz0Var.M == j) {
                    return;
                }
            }
            i++;
        }
    }

    public final void x0(Long l, mc6 mc6Var, j31 j31Var, dg2 dg2Var) {
        zj1 I0 = cq7.w1(this.S).I0();
        if (j31Var != null) {
            j31Var.d();
        }
        I0.a(l.longValue(), new pg5(this, j31Var, mc6Var, I0, l, dg2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final j31 j31Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final mc6 mc6Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        TLMethod_messages_getBotApp tLMethod_messages_getBotApp = new TLMethod_messages_getBotApp();
        TLRPC.TL_inputBotAppShortName tL_inputBotAppShortName = new TLRPC.TL_inputBotAppShortName();
        tL_inputBotAppShortName.bot_id = cq7.w1(i).u1(user);
        tL_inputBotAppShortName.short_name = str26;
        tLMethod_messages_getBotApp.app = tL_inputBotAppShortName;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getBotApp, new RequestDelegate() { // from class: id6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final j31 j31Var2 = j31Var;
                if (j31Var2 != null) {
                    j31Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (tL_error == null) {
                    final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                    final mc6 mc6Var2 = mc6Var;
                    final TLRPC.User user2 = user;
                    final String str31 = str27;
                    final boolean z17 = z6;
                    final boolean z18 = z5;
                    cn.g3(new Runnable() { // from class: qd6
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str32 = LaunchActivity.I1;
                            mc6Var2.run();
                            AtomicBoolean atomicBoolean = new AtomicBoolean();
                            LaunchActivity launchActivity2 = LaunchActivity.this;
                            ArrayList arrayList = launchActivity2.h0;
                            e eVar = (arrayList == null || arrayList.isEmpty()) ? null : (e) y50.g(1, arrayList);
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            TLRPC.TL_messages_botApp tL_messages_botApp2 = tL_messages_botApp;
                            String str33 = str31;
                            boolean z19 = z14;
                            boolean z20 = z15;
                            boolean z21 = z16;
                            boolean z22 = z13;
                            yd6 yd6Var = new yd6(launchActivity2, eVar, i8, user3, tL_messages_botApp2, atomicBoolean, str33, z19, z20, z21, z22);
                            if (z17) {
                                yd6Var.run();
                                return;
                            }
                            if (tL_messages_botApp2.inactive && z18) {
                                jq3 jq3Var = new jq3(yd6Var, (byte) 22);
                                j31 j31Var3 = j31Var2;
                                vjd.a(launchActivity2, jq3Var, j31Var3 != null ? new q46(j31Var3, (byte) 7) : null);
                            } else if (tL_messages_botApp2.request_write_access || z22) {
                                el.m(eVar, atomicBoolean, user3, yd6Var);
                            } else {
                                yd6Var.run();
                            }
                        }
                    });
                    return;
                }
                final String str32 = str;
                final String str33 = str2;
                final String str34 = str3;
                final String str35 = str4;
                final String str36 = str5;
                final String str37 = str6;
                final String str38 = str7;
                final String str39 = str8;
                final String str40 = str9;
                final String str41 = str10;
                final String str42 = str11;
                final String str43 = str12;
                final boolean z19 = z;
                final Integer num3 = num;
                final Long l3 = l;
                final Long l4 = l2;
                final Integer num4 = num2;
                final String str44 = str13;
                final HashMap hashMap2 = hashMap;
                final String str45 = str14;
                final String str46 = str15;
                final String str47 = str16;
                final String str48 = str17;
                final TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
                final String str49 = str18;
                final String str50 = str19;
                final String str51 = str20;
                final String str52 = str21;
                final boolean z20 = z2;
                final String str53 = str22;
                boolean z21 = i2;
                final int i8 = i3;
                final String str54 = str23;
                final String str55 = str24;
                final String str56 = str25;
                final int i9 = i4;
                final int i10 = i5;
                final int i11 = i6;
                final boolean z22 = z4;
                final String str57 = str28;
                final boolean z23 = z10;
                final boolean z24 = z11;
                final String str58 = str29;
                final boolean z25 = z12;
                final int i12 = z21 ? 1 : 0;
                cn.g3(new Runnable() { // from class: pd6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str59 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        int i13 = i7;
                        String str60 = str32;
                        String str61 = str33;
                        String str62 = str34;
                        String str63 = str35;
                        String str64 = str36;
                        String str65 = str37;
                        String str66 = str38;
                        String str67 = str39;
                        String str68 = str40;
                        String str69 = str41;
                        String str70 = str42;
                        String str71 = str43;
                        boolean z26 = z19;
                        Integer num5 = num3;
                        Long l5 = l3;
                        Long l6 = l4;
                        Integer num6 = num4;
                        String str72 = str44;
                        HashMap hashMap3 = hashMap2;
                        String str73 = str45;
                        String str74 = str46;
                        String str75 = str47;
                        String str76 = str48;
                        TLRPC.TL_wallPaper tL_wallPaper3 = tL_wallPaper2;
                        String str77 = str49;
                        String str78 = str50;
                        String str79 = str51;
                        String str80 = str52;
                        boolean z27 = z20;
                        String str81 = str53;
                        boolean z28 = i12;
                        launchActivity2.C0(i13, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, z26, num5, l5, l6, num6, str72, hashMap3, str73, str74, str75, str76, tL_wallPaper3, str77, str78, str79, str80, z27, str81, z28 ? 1 : 0, i8, str54, str55, str56, null, null, j31Var2, z13, i9, false, i10, i11, null, null, z22, str57, z14, z15, z16, z23, z24, str58, null, z25, null);
                    }
                });
            }
        });
    }

    public final void z(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            return;
        }
        ValueAnimator valueAnimator = this.F1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F1 = null;
        }
        ValueAnimator ofArgb = ValueAnimator.ofArgb(i2 >= 26 ? getWindow().getNavigationBarColor() : 0, i);
        this.F1 = ofArgb;
        ofArgb.addUpdateListener(new je6(this, (byte) 1));
        this.F1.addListener(new fp(this, i, (byte) 5));
        this.F1.setInterpolator(k93.h);
        this.F1.setDuration(320L);
        this.F1.start();
    }

    public final void z0(boolean z) {
        ActionBarLayout actionBarLayout = this.t0;
        if (actionBarLayout != null) {
            actionBarLayout.W(z, z);
        } else {
            this.s0.W(z, z);
        }
    }

    @Override // zw5
    public final void e(int[] iArr) {
    }
}
