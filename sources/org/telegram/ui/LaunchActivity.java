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
import org.telegram.tgnet.tl.TL_stories;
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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class LaunchActivity extends mj0 implements uw5, a38, tp3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static xu P1;
    public static LaunchActivity Q1;
    public x01 A0;
    public df A1;
    public vx3 B0;
    public df B1;
    public xf8 C0;
    public boolean C1;
    public long D1;
    public bod E0;
    public int[] E1;
    public pn0 F0;
    public ValueAnimator F1;
    public mzb G1;
    public df H0;
    public int H1;
    public View I0;
    public df J0;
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
    public nrd V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public df Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public wma b1;
    public String c0;
    public u04 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public x94 h1;
    public tl i1;
    public u8f j1;
    public ig5 k0;
    public boolean k1;
    public ArrayList l0;
    public n05 l1;
    public ArrayList m0;
    public xe6 m1;
    public String n0;
    public ye6 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public pud q0;
    public x61 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public t5f s1;
    public ActionBarLayout t0;
    public t5f t1;
    public ActionBarLayout u0;
    public ze6 v0;
    public ge6 v1;
    public FrameLayout w0;
    public yi2 w1;
    public ub1 x0;
    public boolean x1;
    public af6 y0;
    public ViewGroup y1;
    public ve6 z0;
    public final ra8 z1;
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
    public final te6 g1 = new te6();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new ra8(this);
        this.H1 = 0;
    }

    public static void D0(k5 k5Var, zp3 zp3Var, CharSequence charSequence, long j, vh7 vh7Var, long j2, boolean z, int i, int i2) {
        kxa kxaVar;
        kxa kxaVar2;
        int i3 = k5Var.a;
        boolean z2 = zp3Var == null || (kxaVar2 = zp3Var.L2) == null || kxaVar2.n;
        TLRPC.WebPage webPage = null;
        if (z2 && zp3Var != null && (kxaVar = zp3Var.L2) != null) {
            webPage = kxaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (webPage2 == null && z2) {
            wpa.Z(k5Var, charSequence, j, j2, z, i, i2);
            return;
        }
        CharSequence G = wpa.G(charSequence);
        if (G == null || G.length() == 0) {
            return;
        }
        CharSequence[] charSequenceArr = {G};
        wpa.B(i3).q0(upa.b(charSequenceArr[0].toString(), j, vh7Var, vh7Var, webPage2, z2, q57.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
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
            o6f b = o6f.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(tL_attachMenuBot.bot_id));
                String I12 = b2 == null ? null : kq7.w1(i).I1(b2.restriction_reason);
                if (!TextUtils.isEmpty(I12)) {
                    kq7.w1(i);
                    kq7.m5(I12, R);
                    return;
                }
                nz0 nz0Var = new nz0(launchActivity, R.getResourceProvider());
                nz0Var.F0 = false;
                nz0Var.B(z);
                nz0Var.p0 = launchActivity;
                nz0Var.x(R, b);
                nz0Var.show();
            }
        }
    }

    public static void L() {
        ArrayList<si0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            n94 v = T.getParentLayout() instanceof ActionBarLayout ? ((ActionBarLayout) T.getParentLayout()).v() : null;
            if (v != null && (arrayList = v.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    v.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<si0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = nz0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((nz0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((nz0) obj).m(true);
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
            return ((ActionBarLayout) ((yw5) w50.g(1, N1.T))).r();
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
            return ((yw5) w50.g(1, N1.T)).getLastFragment();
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
            return ((yw5) w50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getSafeLastFragment();
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        return str2 == null ? qo6.M0(i, str) : str2;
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
                mk4.g(e, true);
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
        mzb mzbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity == null || (decorView = launchActivity.getWindow().getDecorView()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ((mzbVar = launchActivity.G1) == null || ((View) mzbVar.a) != decorView)) {
            launchActivity.G1 = new mzb(decorView);
        }
        mzb mzbVar2 = launchActivity.G1;
        if (mzbVar2 != null) {
            View view = (View) mzbVar2.a;
            ArrayList arrayList = mzbVar2.b;
            if (arrayList.size() < 7) {
                float max = (Math.max(Math.max(w0h.a(0.0f, 0.0f, f, f2), w0h.a(view.getWidth(), 0.0f, f, f2)), Math.max(w0h.a(0.0f, view.getHeight(), f, f2), w0h.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (an.p * 1200.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                lzb lzbVar = new lzb(f, f2, f3);
                ofFloat.addUpdateListener(new kob(mzbVar2, lzbVar, (byte) 1));
                ofFloat.addListener(new ah8((Object) mzbVar2, (Object) lzbVar, (byte) 21));
                ofFloat.setInterpolator(d93.g);
                ofFloat.setDuration((long) (max * 1000.0f));
                arrayList.add(lzbVar);
                mzbVar2.i();
                ofFloat.start();
            }
        }
    }

    public static bf6 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new bf6(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = a41.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        hk0 e = hk0.e();
        String str = e.a;
        ek0 ek0Var = (str == null || (i = e.b) == 0) ? null : new ek0(str, i, e.c);
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        pn7 pn7Var = new pn7((Object) this, z3, (Object) ek0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        hk0.e().a(pn7Var, z);
    }

    public final int A0(final int i, final hc6 hc6Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        if (chat == null) {
            return 0;
        }
        final z5d z5dVar = new z5d();
        z5dVar.peer = kq7.p1(chat);
        z5dVar.msg_id = num2 != null ? num.intValue() : (int) l.longValue();
        return ConnectionsManager.getInstance(i).sendRequest(z5dVar, new RequestDelegate() { // from class: wc6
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
                final z5d z5dVar2 = z5dVar;
                final hc6 hc6Var2 = hc6Var;
                an.h3(new Runnable() { // from class: fd6
                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(5:3|(1:5)|6|7|(5:14|(3:16|(1:18)|19)(3:33|(1:(1:36)(1:(1:39)(1:40)))(1:(1:(1:43)(1:(1:45)(1:46))))|37)|20|(2:31|32)|(2:23|29)(1:30)))|47|48|(1:50)|20|(0)|(0)(0)|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
                    
                        mk4.g(r0, true);
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #0 {Exception -> 0x0152, blocks: (B:32:0x0149, B:23:0x014e), top: B:31:0x0149 }] */
                    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        hc6 hc6Var3;
                        String str4 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.TL_messages_discussionMessage;
                        Runnable runnable3 = runnable2;
                        if (z) {
                            TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            int i7 = i4;
                            kq7.w1(i7).q4(tL_messages_discussionMessage.users, false);
                            kq7.w1(i7).j4(tL_messages_discussionMessage.chats, false);
                            ArrayList arrayList2 = new ArrayList();
                            int size = tL_messages_discussionMessage.messages.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                arrayList2.add(new vh7(mfe.w0, tL_messages_discussionMessage.messages.get(i8), true, true));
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
                                    bundle.putLong("chat_id", -vh7.E0(((vh7) arrayList2.get(0)).k));
                                    bundle.putInt("message_id", Math.max(1, num8.intValue()));
                                    rx1 rx1Var = new rx1(bundle);
                                    rx1Var.cc(arrayList2, chat3, z5dVar2.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
                                    if (num7 != null) {
                                        if (bArr3 != null) {
                                            rx1Var.q8 = bArr3;
                                            rx1Var.k8 = num7.intValue();
                                        } else if (str5 != null) {
                                            rx1Var.Yb(num7.intValue(), i9, str5);
                                        } else {
                                            rx1Var.p8 = num9;
                                            rx1Var.k8 = num7.intValue();
                                        }
                                    } else if (l3 != null) {
                                        if (bArr3 != null) {
                                            rx1Var.q8 = bArr3;
                                            rx1Var.k8 = num8.intValue();
                                        } else if (str5 != null) {
                                            rx1Var.Yb(num8.intValue(), i9, str5);
                                        } else {
                                            rx1Var.p8 = num9;
                                            rx1Var.k8 = num8.intValue();
                                        }
                                    }
                                    launchActivity2.u0(rx1Var);
                                }
                                hc6Var3 = hc6Var2;
                                if (hc6Var3 != null) {
                                    try {
                                        hc6Var3.run();
                                    } catch (Exception e) {
                                        mk4.g(e, true);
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
                            x51.b0((e) arrayList.get(arrayList.size() - 1)).t(qo6.M0(2131752259, null), null).j();
                        }
                        hc6Var3 = hc6Var2;
                        if (hc6Var3 != null) {
                        }
                        if (runnable3 == null) {
                        }
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S != mfe.w0 || this.s1 == null) {
            t5f t5fVar = this.s1;
            if (t5fVar != null) {
                t5fVar.a();
                this.s1 = null;
            }
            int i = mfe.w0;
            this.S = i;
            t5f t5fVar2 = new t5f(e38.f(i), this);
            t5fVar2.b(e38.t3);
            t5fVar2.b(e38.J2);
            t5fVar2.b(e38.l0);
            t5fVar2.b(e38.f5);
            t5fVar2.b(e38.V1);
            t5fVar2.b(e38.O0);
            t5fVar2.b(e38.h3);
            t5fVar2.b(e38.i3);
            t5fVar2.b(e38.j3);
            t5fVar2.b(e38.T0);
            t5fVar2.b(e38.e1);
            t5fVar2.b(e38.P);
            t5fVar2.b(e38.P0);
            t5fVar2.b(e38.a2);
            t5fVar2.b(e38.b2);
            t5fVar2.b(e38.x1);
            t5fVar2.b(e38.x2);
            t5fVar2.b(e38.z1);
            t5fVar2.b(e38.r5);
            t5fVar2.b(e38.o5);
            t5fVar2.b(e38.A5);
            t5fVar2.b(e38.Z5);
            this.s1 = t5fVar2;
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
    
        mk4.g(r6, true);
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
        int i = mfe.w0;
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
        df dfVar = new df(3, null, this);
        byte b = 1;
        int[] iArr = {0};
        String s = hk4.s(MediaController.w(uri));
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
                        mk4.g(e, true);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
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
                                    mk4.g(e4, true);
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
                    mk4.g(e5, true);
                } catch (Exception e6) {
                    mk4.g(e6, true);
                }
            }
        }
        if (str != null) {
            p3d p3dVar = new p3d();
            p3dVar.import_head = str;
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(p3dVar, new fj(this, uri, i, dfVar));
            dfVar.setOnCancelListener(new ff4(b, i, iArr));
            try {
                dfVar.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            n05 n05Var = this.l1;
            if (n05Var == null && pxa.n) {
                n05Var = n05.a(this, this.y0);
                this.l1 = n05Var;
            }
            if (n05Var == null || pxa.n) {
                return;
            }
            n05Var.b();
            this.l1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, final String str26, final String str27, final f31 f31Var, final boolean z3, final int i4, final boolean z4, final int i5, final int i6, final String str28, final String str29, final boolean z5, final String str30, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str31, final Integer num3, final boolean z11, final byte[] bArr) {
        hc6 hc6Var;
        final byte b;
        df dfVar;
        int[] iArr;
        final int i7;
        i54 i54Var;
        bob bobVar;
        TLRPC.Chat chat;
        if (i2 == 0 && mfe.c() >= 2 && hashMap != null) {
            dl.i(this, new zk() { // from class: ie6
                @Override // zk
                public final void a(int i8) {
                    String str32 = LaunchActivity.I1;
                    LaunchActivity launchActivity = LaunchActivity.this;
                    if (i8 != i) {
                        launchActivity.P0(i8);
                    }
                    launchActivity.C0(i8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, num, l, l2, num2, str13, hashMap, str14, str15, str16, str17, tL_wallPaper, str18, str19, str20, str21, z2, str22, 1, i3, str23, str24, str25, str26, str27, f31Var, z3, i4, z4, i5, i6, str28, str29, z5, str30, z6, z7, z8, z9, z10, str31, num3, z11, bArr);
                }
            }).show();
            return;
        }
        final f31 f31Var2 = f31Var;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        final byte b2 = 0;
        if (str16 != null) {
            SparseArray sparseArray = e38.e().a;
            int i8 = e38.p4;
            if (sparseArray.indexOfKey(i8) >= 0) {
                e38.e().k(i8, str16);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = qo6.M0(R.string.AppName, null);
            df dfVar2 = alertDialog$Builder.a;
            dfVar2.V = M0;
            dfVar2.X = an.X2(qo6.a0(null, null, 2131747332, str16));
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            G0(alertDialog$Builder);
            return;
        }
        if (str17 != null) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            String M02 = qo6.M0(2131753848, null);
            df dfVar3 = alertDialog$Builder2.a;
            dfVar3.V = M02;
            dfVar3.X = qo6.M0(2131753838, null);
            alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
            G0(alertDialog$Builder2);
            return;
        }
        df dfVar4 = new df(3, null, this);
        final hc6 hc6Var2 = new hc6(f31Var2, dfVar4, (byte) 9);
        final int[] iArr2 = {0};
        if (str10 != null) {
            h1d h1dVar = new h1d();
            h1dVar.token = str10;
            final byte b3 = 0;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(h1dVar, new RequestDelegate(this) { // from class: ke6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            an.h3(new yc6(this.b, tLObject, i, str10, tL_error, hc6Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            an.h3(new tk7((Object) this.b, (Object) tLObject, i, (Object) str10, (Object) hc6Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            an.h3(new yc6(this.b, tL_error, tLObject, i, str10, hc6Var2));
                            break;
                    }
                }
            });
        } else if (str11 != null) {
            c0d c0dVar = new c0d();
            c0dVar.slug = str11;
            final byte b4 = 1;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(c0dVar, new RequestDelegate(this) { // from class: ke6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b4) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            an.h3(new yc6(this.b, tLObject, i, str11, tL_error, hc6Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            an.h3(new tk7((Object) this.b, (Object) tLObject, i, (Object) str11, (Object) hc6Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            an.h3(new yc6(this.b, tL_error, tLObject, i, str11, hc6Var2));
                            break;
                    }
                }
            });
        } else {
            byte b5 = 15;
            if (str29 != null) {
                h55 c5 = h55.c(this.S);
                jhe jheVar = new jhe(this) { // from class: le6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // jhe
                    public final void a(Object obj, Object obj2) {
                        d55 b6;
                        byte b7 = b2;
                        hc6 hc6Var3 = hc6Var2;
                        switch (b7) {
                            case 0:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    sw2.v(null, 2131749682, x51.b0((e) w50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState != null && (b6 = h55.c(launchActivity.S).b(tL_StarGiftAuctionState.gift.id)) != null) {
                                    new iab(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    hc6Var3.run();
                                    break;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState2 = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    sw2.v(null, 2131749682, x51.b0((e) w50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState2 != null) {
                                    t10.V0(launchActivity2, null, launchActivity2.S, 0L, tL_StarGiftAuctionState2.gift.id, null);
                                }
                                try {
                                    hc6Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    mk4.g(e2, true);
                                }
                        }
                    }
                };
                d5c d5cVar = new d5c();
                d5cVar.slug = str29;
                bed bedVar = new bed();
                bedVar.auction = d5cVar;
                bedVar.version = 0;
                iArr2[0] = c5.getConnectionsManager().sendRequestTyped(bedVar, new oc(b2), new vi2(c5, jheVar, b5));
            } else if (str28 != null) {
                h55 c6 = h55.c(this.S);
                final char c7 = c4 == true ? 1 : 0;
                jhe jheVar2 = new jhe(this) { // from class: le6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // jhe
                    public final void a(Object obj, Object obj2) {
                        d55 b6;
                        byte b7 = c7;
                        hc6 hc6Var3 = hc6Var2;
                        switch (b7) {
                            case 0:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    sw2.v(null, 2131749682, x51.b0((e) w50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState != null && (b6 = h55.c(launchActivity.S).b(tL_StarGiftAuctionState.gift.id)) != null) {
                                    new iab(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    hc6Var3.run();
                                    break;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState2 = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    sw2.v(null, 2131749682, x51.b0((e) w50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState2 != null) {
                                    t10.V0(launchActivity2, null, launchActivity2.S, 0L, tL_StarGiftAuctionState2.gift.id, null);
                                }
                                try {
                                    hc6Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    mk4.g(e2, true);
                                }
                        }
                    }
                };
                d5c d5cVar2 = new d5c();
                d5cVar2.slug = str28;
                bed bedVar2 = new bed();
                bedVar2.auction = d5cVar2;
                bedVar2.version = 0;
                iArr2[0] = c6.getConnectionsManager().sendRequestTyped(bedVar2, new oc(b2), new vi2(c6, jheVar2, b5));
            } else if (str19 != null) {
                red redVar = new red();
                redVar.slug = str19;
                final byte b6 = 2;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(redVar, new RequestDelegate(this) { // from class: ke6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (b6) {
                            case 0:
                                String str32 = LaunchActivity.I1;
                                an.h3(new yc6(this.b, tLObject, i, str19, tL_error, hc6Var2));
                                break;
                            case 1:
                                String str33 = LaunchActivity.I1;
                                an.h3(new tk7((Object) this.b, (Object) tLObject, i, (Object) str19, (Object) hc6Var2, (byte) 19));
                                break;
                            default:
                                String str34 = LaunchActivity.I1;
                                an.h3(new yc6(this.b, tL_error, tLObject, i, str19, hc6Var2));
                                break;
                        }
                    }
                });
            } else if (str18 != null) {
                sdd sddVar = new sdd();
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = str18;
                sddVar.invoice = tL_inputInvoiceSlug;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(sddVar, new vw0(this, (Object) tL_inputInvoiceSlug, (Object) hc6Var2, i, str18, (byte) 6));
            } else {
                if (str == null) {
                    String str32 = str3;
                    if (str2 == null) {
                        hc6Var = null;
                        ArrayList arrayList = this.h0;
                        if (str32 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                            tL_inputStickerSetShortName.short_name = str32;
                            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
                            if (eVar instanceof rx1) {
                                rx1 rx1Var = (rx1) eVar;
                                bobVar = new bob(this, eVar, tL_inputStickerSetShortName, null, (rx1Var.h1.getVisibility() == 0 || !((chat = rx1Var.e) == null || yg2.t(chat))) ? null : rx1Var.e0, rx1Var.getResourceProvider());
                                boolean g8 = rx1Var.g8();
                                bobVar.j0 = g8;
                                bobVar.h = g8;
                            } else {
                                bobVar = new bob(this, eVar, tL_inputStickerSetShortName, null, null, null);
                            }
                            bobVar.J1 = str4 != null;
                            eVar.showDialog(bobVar);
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
                            org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
                            if (eVar2 instanceof rx1) {
                                rx1 rx1Var2 = (rx1) eVar2;
                                i54Var = new i54(eVar2, this, rx1Var2.getResourceProvider(), arrayList2);
                                boolean g82 = rx1Var2.g8();
                                i54Var.j0 = g82;
                                i54Var.h = g82;
                            } else {
                                i54Var = new i54(eVar2, this, null, arrayList2);
                            }
                            eVar2.showDialog(i54Var);
                            return;
                        }
                        if (str9 != null) {
                            zp3 zp3Var = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
                            zp3Var.H2 = new up1(this, z, i, str9);
                            b = 0;
                            v0(zp3Var, false, true);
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
                                csc cscVar = new csc();
                                cscVar.bot_id = longValue;
                                cscVar.scope = (String) hashMap.get("scope");
                                cscVar.public_key = (String) hashMap.get("public_key");
                                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(cscVar, new xc6(this, iArr2, i, hc6Var2, cscVar, str33, str34, str35, (byte) 1));
                            } else if (str15 != null) {
                                u2d u2dVar = new u2d();
                                u2dVar.path = str15;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(u2dVar, new RequestDelegate(this) { // from class: je6
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (b) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                an.h3(new c56((Object) this.b, (Object) hc6Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                an.h3(new oi5((Object) this.b, (Object) hc6Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (str14 != null) {
                                g3d g3dVar = new g3d();
                                g3dVar.lang_code = str14;
                                g3dVar.lang_pack = "android";
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.S);
                                final char c8 = c2 == true ? 1 : 0;
                                iArr2[0] = connectionsManager.sendRequest(g3dVar, new RequestDelegate(this) { // from class: je6
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (c8) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                an.h3(new c56((Object) this.b, (Object) hc6Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                an.h3(new oi5((Object) this.b, (Object) hc6Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (tL_wallPaper != null) {
                                if (TextUtils.isEmpty(tL_wallPaper.slug)) {
                                    try {
                                        TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                                        int i9 = wallPaperSettings.third_background_color;
                                        an.h3(new hc6(this, new jud(i9 != 0 ? new g3f(wallPaperSettings.background_color, wallPaperSettings.second_background_color, i9, wallPaperSettings.fourth_background_color, "c") : new g3f(wallPaperSettings.background_color, wallPaperSettings.second_background_color, an.u1(wallPaperSettings.rotation, false), "c"), null, true), (byte) 7));
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                }
                                btc btcVar = new btc();
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = tL_wallPaper.slug;
                                btcVar.wallpaper = tL_inputWallPaperSlug;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(btcVar, new qi5(this, hc6Var2, tL_wallPaper, (byte) 3));
                            } else {
                                if (str20 != null) {
                                    hc6 hc6Var3 = new hc6(this, f31Var2, (byte) 8);
                                    xsc xscVar = new xsc();
                                    xscVar.format = "android";
                                    j5c j5cVar = new j5c();
                                    j5cVar.slug = str20;
                                    xscVar.theme = j5cVar;
                                    dfVar = dfVar4;
                                    iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(xscVar, new qi5(this, dfVar, hc6Var2, (byte) 4));
                                    i7 = i;
                                    hc6Var = hc6Var3;
                                } else {
                                    dfVar = dfVar4;
                                    if (l == null || (num == null && !z5)) {
                                        iArr = iArr2;
                                        i7 = i;
                                        if (str30 != null) {
                                            utc utcVar = new utc();
                                            utcVar.slug = str30;
                                            ConnectionsManager.getInstance(this.S).sendRequest(utcVar, new yd6(this, c == true ? 1 : 0));
                                        }
                                    } else {
                                        if (l2 != null) {
                                            TLRPC.Chat O0 = kq7.w1(i).O0(l);
                                            if (O0 != null) {
                                                iArr2[0] = A0(i, hc6Var2, num, num2, l2, num3, null, O0, null, null, 0, -1);
                                            } else {
                                                ryc rycVar = new ryc();
                                                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                                                tL_inputChannel.channel_id = l.longValue();
                                                rycVar.id.add(tL_inputChannel);
                                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(rycVar, new xc6(this, iArr2, i, hc6Var2, num, num2, l2, num3, (byte) 2));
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
                                            TLRPC.Chat O02 = kq7.w1(this.S).O0(l);
                                            if (O02 != null && yg2.R(O02) && z5) {
                                                x0(Long.valueOf(-l.longValue()), hc6Var2, f31Var2, null);
                                            } else if (O02 == null || !O02.forum) {
                                                org.telegram.ui.ActionBar.e eVar3 = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, arrayList) : null;
                                                if (eVar3 == null || kq7.w1(i).C(bundle, eVar3, null, null)) {
                                                    iArr = iArr2;
                                                    i7 = i;
                                                    an.h3(new gd6(this, bundle, l, iArr2, hc6Var2, z5, f31Var2, l2, num, num3, bArr, eVar3, i));
                                                }
                                            } else {
                                                m0(-l.longValue(), num, null, num3, bArr, new tc6(hc6Var2, (byte) 2), 0, -1);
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
                        dfVar = dfVar4;
                    } else if (i2 == 0) {
                        o3d o3dVar = new o3d();
                        o3dVar.hash = str2;
                        iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(o3dVar, new vw0(this, i, dfVar4, hc6Var2, str2), 2);
                        i7 = i;
                        iArr = iArr2;
                        dfVar = dfVar4;
                        b = 0;
                    } else {
                        if (i2 == 1) {
                            x8d x8dVar = new x8d();
                            x8dVar.hash = str2;
                            hc6Var = null;
                            ConnectionsManager.getInstance(i).sendRequestTyped(x8dVar, null, new hq1((Object) this, (Object) hc6Var2, i, (byte) (c3 == true ? 1 : 0)), 2);
                        } else {
                            hc6Var = null;
                        }
                        i7 = i;
                        iArr = iArr2;
                        dfVar = dfVar4;
                        b = 0;
                    }
                    if (iArr[b] != 0) {
                        dfVar.setOnCancelListener(new zg(i7, iArr, hc6Var));
                        try {
                            if (f31Var2 != null) {
                                f31Var2.b = new pf5(i7, iArr, hc6Var);
                                f31Var2.d();
                            } else {
                                dfVar.r(300L);
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                if (f31Var2 != null) {
                    f31Var2.d();
                }
                yfe e2 = kq7.w1(i).e2();
                i7 = i;
                qhe qheVar = new qhe() { // from class: me6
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
                    
                        mk4.g(r0, true);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:105:0x043e  */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x050e  */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x061e  */
                    /* JADX WARN: Removed duplicated region for block: B:363:0x0414  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x03f4  */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x041a  */
                    /* JADX WARN: Type inference failed for: r13v40 */
                    /* JADX WARN: Type inference failed for: r13v41, types: [java.lang.String, krd] */
                    /* JADX WARN: Type inference failed for: r13v43 */
                    @Override // qhe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj) {
                        hc6 hc6Var4;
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
                        f31 f31Var3;
                        final boolean z14;
                        final String str43;
                        String str44;
                        int i10;
                        hc6 hc6Var5;
                        final int i11;
                        int i12;
                        String str45;
                        hc6 hc6Var6;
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
                        n94 v;
                        ArrayList<si0> arrayList4;
                        hc6 hc6Var7;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        ?? r13;
                        x51 b0;
                        int i17;
                        final String str50;
                        final Long l5 = (Long) obj;
                        String str51 = LaunchActivity.I1;
                        final LaunchActivity launchActivity3 = LaunchActivity.this;
                        ArrayList arrayList5 = launchActivity3.h0;
                        final hc6 hc6Var8 = hc6Var2;
                        Object[] objArr = 0;
                        byte b7 = 1;
                        if (l5 != null && l5.longValue() == Long.MAX_VALUE) {
                            try {
                                hc6Var8.run();
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, null, launchActivity3);
                            String M03 = qo6.M0(2131754333, null);
                            df dfVar5 = alertDialog$Builder3.a;
                            dfVar5.V = M03;
                            dfVar5.X = qo6.M0(2131754334, null);
                            g19.z(null, 2131747396, alertDialog$Builder3, null);
                            return;
                        }
                        if (launchActivity3.isFinishing()) {
                            return;
                        }
                        final boolean z20 = z4;
                        if (z20 && l5 != null) {
                            npb S1 = kq7.w1(launchActivity3.S).S1();
                            long longValue2 = l5.longValue();
                            oc6 oc6Var = new oc6(launchActivity3, hc6Var8, l5, objArr == true ? 1 : 0);
                            int i18 = S1.a;
                            TL_stories.PeerStories x = S1.x(longValue2);
                            if (x != null) {
                                for (int i19 = 0; i19 < x.stories.size(); i19++) {
                                    if ((x.stories.get(i19).media instanceof TLRPC.TL_messageMediaVideoStream) && !(x.stories.get(i19) instanceof TL_stories.TL_storyItemSkipped)) {
                                        oc6Var.a(x.stories.get(i19));
                                        return;
                                    }
                                }
                            }
                            long j2 = ((-93321425) + longValue2) << 12;
                            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) S1.E.f(j2);
                            if (storyItem != null) {
                                oc6Var.a(storyItem);
                                return;
                            }
                            nid nidVar = new nid();
                            nidVar.peer = kq7.w1(i18).n1(longValue2);
                            ConnectionsManager.getInstance(i18).sendRequest(nidVar, new vob(S1, j2, oc6Var));
                            return;
                        }
                        final int i20 = i4;
                        if (i20 != 0 && l5 != null) {
                            kq7.w1(launchActivity3.S).S1().f0(i20, l5.longValue(), new oc6(launchActivity3, hc6Var8, l5, b7));
                            return;
                        }
                        final int i21 = i5;
                        if (i21 != 0 && l5 != null) {
                            npb S12 = kq7.w1(launchActivity3.S).S1();
                            long longValue3 = l5.longValue();
                            kt2 kt2Var = new kt2((Object) launchActivity3, (Object) hc6Var8, (Object) l5, i21, (byte) 3);
                            int i22 = S12.a;
                            bpb A = S12.A(longValue3, false);
                            if (A != null) {
                                gpb b8 = A.b(i21);
                                if (b8 != null) {
                                    TL_stories.TL_storyAlbum tL_storyAlbum = new TL_stories.TL_storyAlbum();
                                    tL_storyAlbum.album_id = b8.a;
                                    tL_storyAlbum.title = b8.b;
                                    tL_storyAlbum.icon_photo = b8.c;
                                    tL_storyAlbum.icon_video = b8.d;
                                    kt2Var.a(tL_storyAlbum);
                                    return;
                                }
                                if (A.f) {
                                    kt2Var.a(null);
                                    return;
                                }
                            }
                            jid jidVar = new jid();
                            jidVar.peer = kq7.w1(i22).n1(longValue3);
                            ConnectionsManager.getInstance(i22).sendRequest(jidVar, new g52(i21, kt2Var));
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
                                final f31 f31Var4 = f31Var2;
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
                                    f31Var3 = f31Var4;
                                    z14 = z22;
                                    str43 = str62;
                                } else {
                                    final TLRPC.User b22 = kq7.w1(i23).b2(l5);
                                    if (b22 != null) {
                                        if (b22.bot) {
                                            if (b22.bot_attach_menu) {
                                                str50 = str58;
                                                if (!q57.e0(i23).m(b22.id)) {
                                                    j5d j5dVar = new j5d();
                                                    kq7 w1 = kq7.w1(i23);
                                                    j5dVar.bot = w1.u1(w1.b2(l5));
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i23);
                                                    final int i26 = z23 ? 1 : 0;
                                                    connectionsManager2.sendRequest(j5dVar, new RequestDelegate() { // from class: pc6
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
                                                            final f31 f31Var5 = f31Var4;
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
                                                            final hc6 hc6Var9 = hc6Var8;
                                                            final int i32 = z34 ? 1 : 0;
                                                            an.h3(new Runnable() { // from class: ed6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    f31 f31Var6;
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
                                                                    final f31 f31Var7 = f31Var5;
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
                                                                        an.h3(new Runnable() { // from class: pd6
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
                                                                                launchActivity6.C0(i41, str147, str148, str149, str150, str151, str152, str153, str154, str155, str156, str157, str158, z57, num15, l13, l14, num16, str159, hashMap5, str160, str161, str162, str163, tL_wallPaper5, str164, str165, str166, str167, z58, str168, z59 ? 1 : 0, i36, str139, str140, str141, null, null, f31Var7, z48, i37, z56, i38, i39, str144, str145, z49, str142, z50, z51, z52, z53, z54, str143, num14, z55, bArr5);
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    TLObject tLObject2 = tLObject;
                                                                    if (tLObject2 instanceof l1c) {
                                                                        final TLRPC.TL_attachMenuBot tL_attachMenuBot = ((l1c) tLObject2).bot;
                                                                        boolean z57 = tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu);
                                                                        boolean z58 = tL_attachMenuBot.inactive;
                                                                        final boolean z59 = z57;
                                                                        final Long l13 = l10;
                                                                        final String str146 = str113;
                                                                        final String str147 = str114;
                                                                        final TLRPC.User user3 = user;
                                                                        final hc6 hc6Var10 = hc6Var9;
                                                                        if ((z58 || tL_attachMenuBot.side_menu_disclaimer_needed) && z59) {
                                                                            final int i41 = z47 ? 1 : 0;
                                                                            m4f.a(launchActivity5, new qhe() { // from class: qd6
                                                                                @Override // qhe
                                                                                public final void a(Object obj2) {
                                                                                    String str148 = LaunchActivity.I1;
                                                                                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                                                                    tL_attachMenuBot2.inactive = false;
                                                                                    tL_attachMenuBot2.request_write_access = false;
                                                                                    tbd tbdVar = new tbd();
                                                                                    int i42 = i35;
                                                                                    kq7 w12 = kq7.w1(i42);
                                                                                    tbdVar.bot = w12.u1(w12.b2(l13));
                                                                                    tbdVar.enabled = true;
                                                                                    tbdVar.write_allowed = true;
                                                                                    ConnectionsManager.getInstance(i42).sendRequest(tbdVar, new vy0(i42, (byte) 2), 66);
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
                                                                                    launchActivity6.y0(i42, str149, str150, str151, str152, str153, str154, str155, str156, str157, str158, str159, str160, z60, num15, l14, l15, num16, str161, hashMap5, str162, str163, str164, str165, tL_wallPaper5, str166, str167, str168, str169, z61, str170, z62 ? 1 : 0, i36, str139, str140, str141, str146, str147, f31Var7, z48, i37, i38, i39, z49, str142, user3, hc6Var10, z59, true, z50, z51, z52, z53, z54, str143, z55);
                                                                                }
                                                                            }, f31Var7 != null ? new m46(f31Var7, (byte) 5) : null);
                                                                            return;
                                                                        }
                                                                        if (tL_attachMenuBot.request_write_access) {
                                                                            f31Var6 = f31Var7;
                                                                            user2 = user3;
                                                                            str115 = str142;
                                                                            z44 = z49;
                                                                            i33 = i39;
                                                                            i34 = i38;
                                                                        } else {
                                                                            if (!z48) {
                                                                                launchActivity5.y0(i35, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, z45, num12, l11, l12, num13, str129, hashMap4, str130, str131, str132, str133, tL_wallPaper4, str134, str135, str136, str137, z46, str138, z47 ? 1 : 0, i36, str139, str140, str141, str146, str147, f31Var7, z48, i37, i38, i39, z49, str142, user3, hc6Var10, false, false, z50, z51, z52, z53, z54, str143, z55);
                                                                                return;
                                                                            }
                                                                            f31Var6 = f31Var7;
                                                                            user2 = user3;
                                                                            str115 = str142;
                                                                            z44 = z49;
                                                                            i33 = i39;
                                                                            i34 = i38;
                                                                        }
                                                                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                                                        e R = LaunchActivity.R();
                                                                        final TLRPC.User user4 = user2;
                                                                        final f31 f31Var8 = f31Var6;
                                                                        final int i42 = z47 ? 1 : 0;
                                                                        dl.m(R, atomicBoolean, user4, new Runnable() { // from class: rd6
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str148 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                int i43 = launchActivity6.S;
                                                                                Long l14 = l13;
                                                                                y6h.c(i43, l14.longValue());
                                                                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                                                                tL_attachMenuBot2.inactive = false;
                                                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                                tL_attachMenuBot2.request_write_access = !atomicBoolean2.get();
                                                                                tbd tbdVar = new tbd();
                                                                                int i44 = i35;
                                                                                kq7 w12 = kq7.w1(i44);
                                                                                tbdVar.bot = w12.u1(w12.b2(l14));
                                                                                tbdVar.write_allowed = atomicBoolean2.get();
                                                                                ConnectionsManager.getInstance(i44).sendRequest(tbdVar, new vy0(i44, (byte) 1), 66);
                                                                                launchActivity6.y0(i44, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, z45, num12, l11, l12, num13, str129, hashMap4, str130, str131, str132, str133, tL_wallPaper4, str134, str135, str136, str137, z46, str138, i42 ? 1 : 0, i36, str139, str140, str141, str146, str147, f31Var8, z48, i37, i34, i33, z44, str115, user4, hc6Var10, false, false, z50, z51, z52, z53, z54, str143, z55);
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
                                            launchActivity3.y0(i23, str52, str57, str50, str59, str60, str61, str62, str63, str64, str65, str66, str67, z22, num6, l6, l7, num7, str53, hashMap2, str68, str69, str70, str71, tL_wallPaper2, str72, str73, str74, str54, z21, str55, z23 ? 1 : 0, i24, str75, str76, str77, str56, str82, f31Var4, z24, i20, i21, i25, z25, str80, b22, hc6Var8, false, false, z26, z27, z28, z29, z30, str81, z31);
                                            return;
                                        }
                                        str38 = str61;
                                        str39 = str63;
                                        str40 = str67;
                                        str41 = str58;
                                        launchActivity = launchActivity3;
                                        str37 = str53;
                                        hc6Var5 = hc6Var8;
                                        z14 = z22;
                                        str36 = str82;
                                        i11 = i25;
                                        str43 = str62;
                                        str42 = str64;
                                        f31Var3 = f31Var4;
                                        str44 = str59;
                                        i10 = i23;
                                        if (z25) {
                                            i12 = i10;
                                            str45 = str60;
                                        } else {
                                            i12 = i10;
                                            str45 = str60;
                                            if (yg2.R(kq7.w1(i10).O0(Long.valueOf(-l5.longValue())))) {
                                                launchActivity.x0(l5, hc6Var5, f31Var3, null);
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
                                                        hc6Var6 = hc6Var5;
                                                        final hc6 hc6Var9 = hc6Var6;
                                                        if (str37 == null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putBoolean("onlySelect", true);
                                                            bundle2.putBoolean("cantSendToChannels", true);
                                                            bundle2.putInt("dialogsType", 1);
                                                            bundle2.putString("selectAlertString", qo6.M0(2131745180, null));
                                                            bundle2.putString("selectAlertStringGroup", qo6.M0(2131745181, null));
                                                            zp3 zp3Var2 = new zp3(bundle2);
                                                            zp3Var2.H2 = new qc6(launchActivity2, str37, i13, kq7.w1(i13).b2(l5));
                                                            if (an.S1()) {
                                                                z18 = !launchActivity2.t0.getFragmentStack().isEmpty() && (launchActivity2.t0.getFragmentStack().get(launchActivity2.t0.getFragmentStack().size() + (-1)) instanceof lw6);
                                                                z17 = true;
                                                            } else {
                                                                z17 = true;
                                                                z18 = launchActivity2.s0.getFragmentStack().size() > 1 && (launchActivity2.s0.getFragmentStack().get(launchActivity2.s0.getFragmentStack().size() - 1) instanceof lw6);
                                                            }
                                                            ((ActionBarLayout) launchActivity2.O()).U(zp3Var2, z18, z17);
                                                            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                                                                SecretMediaViewer.d().c(false, false);
                                                            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                                                                PhotoViewer.s0().B(false, true);
                                                            } else if (o.F() && o.u().Z) {
                                                                o.u().l(false, true);
                                                            }
                                                            lvb.w();
                                                            pl5 pl5Var = pl5.r5;
                                                            if (pl5Var != null) {
                                                                pl5Var.dismiss();
                                                            }
                                                            y8a y8aVar = y8a.T0;
                                                            if (y8aVar != null) {
                                                                y8aVar.dismiss();
                                                            }
                                                            if (an.S1()) {
                                                                launchActivity2.s0.W(true, true);
                                                                launchActivity2.u0.W(true, true);
                                                            }
                                                            hc6Var4 = hc6Var9;
                                                        } else if (str38 == null && str43 == null) {
                                                            Bundle bundle3 = new Bundle();
                                                            TLRPC.User b23 = kq7.w1(i13).b2(l5);
                                                            final String str83 = str37;
                                                            if (l5.longValue() < 0) {
                                                                final LaunchActivity launchActivity5 = launchActivity2;
                                                                i14 = i13;
                                                                final Integer num9 = num4;
                                                                final TLRPC.Chat O03 = kq7.w1(i13).O0(Long.valueOf(-l5.longValue()));
                                                                if (!z31 || O03.linked_monoforum_id == 0) {
                                                                    num5 = num9;
                                                                    hc6Var7 = hc6Var9;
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
                                                                    if (kq7.w1(i14).O0(Long.valueOf(O03.linked_monoforum_id)) == null) {
                                                                        syc sycVar = new syc();
                                                                        sycVar.channel = kq7.k1(O03);
                                                                        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i14);
                                                                        final String str86 = str36;
                                                                        final String str87 = str40;
                                                                        final String str88 = str45;
                                                                        final f31 f31Var5 = f31Var3;
                                                                        final String str89 = str41;
                                                                        final int i27 = z23 ? 1 : 0;
                                                                        connectionsManager3.sendRequest(sycVar, new RequestDelegate() { // from class: sc6
                                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                                String str90 = LaunchActivity.I1;
                                                                                final LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                final int i28 = i14;
                                                                                final TLRPC.Chat chat2 = O03;
                                                                                final hc6 hc6Var10 = hc6Var9;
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
                                                                                final f31 f31Var6 = f31Var5;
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
                                                                                an.h3(new Runnable() { // from class: cd6
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        String str122 = LaunchActivity.I1;
                                                                                        TLObject tLObject2 = tLObject;
                                                                                        boolean z44 = tLObject2 instanceof blc;
                                                                                        hc6 hc6Var11 = hc6Var10;
                                                                                        if (!z44) {
                                                                                            try {
                                                                                                hc6Var11.run();
                                                                                                return;
                                                                                            } catch (Exception e4) {
                                                                                                mk4.g(e4, true);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        blc blcVar = (blc) tLObject2;
                                                                                        int i34 = i28;
                                                                                        kq7.w1(i34).q4(blcVar.users, false);
                                                                                        kq7.w1(i34).j4(blcVar.chats, false);
                                                                                        at7.b0(i34).r1(blcVar.users, blcVar.chats, false, true);
                                                                                        if (kq7.w1(i34).O0(Long.valueOf(chat2.linked_monoforum_id)) == null) {
                                                                                            try {
                                                                                                hc6Var11.run();
                                                                                                return;
                                                                                            } catch (Exception e5) {
                                                                                                mk4.g(e5, true);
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
                                                                                        launchActivity7.C0(i34, str123, str124, str125, str126, str127, str128, str129, str130, str131, str132, str133, str134, z45, num13, l10, l11, num14, str135, hashMap4, str136, str137, str138, str139, tL_wallPaper4, str140, str141, str142, str143, z46, str144, z47 ? 1 : 0, i29, str113, str114, str115, str116, str117, f31Var6, z35, i30, z36, i31, i32, str118, str119, z37, str120, z38, z39, z40, z41, z42, str121, num12, z43, bArr4);
                                                                                    }
                                                                                });
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    num5 = num9;
                                                                    hc6Var7 = hc6Var9;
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
                                                                hc6Var4 = hc6Var7;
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
                                                                hc6Var4 = hc6Var9;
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
                                                            e eVar4 = (arrayList3.isEmpty() || str46 != null) ? null : (e) w50.g(1, arrayList3);
                                                            if (eVar4 == null || kq7.w1(i14).C(bundle3, eVar4, null, null)) {
                                                                boolean z32 = (eVar4 instanceof rx1) && ((rx1) eVar4).a() == j;
                                                                if (z16 && z32) {
                                                                    ArrayList arrayList6 = new ArrayList();
                                                                    ArrayList<si0> arrayList7 = eVar4.sheetsStack;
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
                                                                    ArrayList arrayList8 = new ArrayList(nz0.e1);
                                                                    int size2 = arrayList8.size();
                                                                    int i29 = 0;
                                                                    while (i29 < size2) {
                                                                        Object obj3 = arrayList8.get(i29);
                                                                        i29++;
                                                                        nz0 nz0Var = (nz0) obj3;
                                                                        if (nz0Var.M == j) {
                                                                            nz0Var.m(true);
                                                                        }
                                                                    }
                                                                    rx1 rx1Var3 = (rx1) eVar4;
                                                                    if (rx1Var3.E8 != 0) {
                                                                        rx1Var3.getMessagesController().T4(str48, rx1Var3.f);
                                                                    } else {
                                                                        rx1Var3.j7 = true;
                                                                        kq7 messagesController = rx1Var3.getMessagesController();
                                                                        TLRPC.User user = rx1Var3.f;
                                                                        rx1Var3.D8 = str48;
                                                                        messagesController.T4(str48, user);
                                                                        rx1Var3.fd(false);
                                                                    }
                                                                } else {
                                                                    if (str49 == null || !z32) {
                                                                        long j3 = -j;
                                                                        TLRPC.Chat O04 = kq7.w1(launchActivity2.S).O0(Long.valueOf(j3));
                                                                        if (z29 || i16 > 0) {
                                                                            try {
                                                                                hc6Var4.run();
                                                                            } catch (Exception e4) {
                                                                                mk4.g(e4, true);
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
                                                                                if (l4.longValue() == mfe.h(launchActivity2.S).e()) {
                                                                                    bundle4.putBoolean("my_profile", true);
                                                                                }
                                                                            }
                                                                            e n0 = i16 > 0 ? null : iu0.n0(launchActivity2.S, l4.longValue());
                                                                            yw5 O = launchActivity2.O();
                                                                            if (n0 == null) {
                                                                                n0 = new ProfileActivity(bundle4, null);
                                                                            }
                                                                            ((ActionBarLayout) O).S(n0);
                                                                            return;
                                                                        }
                                                                        if (O04 == null || !O04.forum) {
                                                                            String str91 = str47;
                                                                            long j4 = j;
                                                                            Integer num10 = num5;
                                                                            kq7.w1(i14).s0(j4, num10 == null ? 0 : num10.intValue(), new re6(launchActivity2, hc6Var4, str91, eVar4, j4, num10, bundle3));
                                                                            return;
                                                                        }
                                                                        Long valueOf = (l3 != null || num5 == null) ? l3 : Long.valueOf(num5.intValue());
                                                                        if (valueOf != null && valueOf.longValue() != 0) {
                                                                            launchActivity2.m0(j, num5, null, num8, bArr4, new tc6(hc6Var4, (byte) 0), 0, -1);
                                                                            return;
                                                                        }
                                                                        hc6 hc6Var10 = hc6Var4;
                                                                        Bundle j5 = qz6.j(j3, "chat_id");
                                                                        if (str46 != null) {
                                                                            j5.putString("voicechat", str46);
                                                                        }
                                                                        if (z21) {
                                                                            j5.putBoolean("videochat", true);
                                                                        }
                                                                        launchActivity2.u0(u3e.O0(launchActivity2, j5));
                                                                        try {
                                                                            hc6Var10.run();
                                                                            return;
                                                                        } catch (Exception e5) {
                                                                            mk4.g(e5, true);
                                                                            return;
                                                                        }
                                                                    }
                                                                    rx1 rx1Var4 = (rx1) eVar4;
                                                                    rx1Var4.getClass();
                                                                    n1d n1dVar = new n1d();
                                                                    n1dVar.username = str49;
                                                                    rx1Var4.getConnectionsManager().sendRequest(n1dVar, new sp1(rx1Var4, (byte) 5));
                                                                }
                                                            }
                                                        } else {
                                                            int i30 = i13;
                                                            hc6Var4 = hc6Var9;
                                                            TLRPC.User b24 = kq7.w1(i30).b2(l5);
                                                            if (b24 == null || (b24.bot && b24.bot_nochats)) {
                                                                try {
                                                                    if (arrayList3.isEmpty()) {
                                                                        return;
                                                                    }
                                                                    x51.b0((e) arrayList3.get(arrayList3.size() - 1)).t(qo6.M0(2131753063, null), null).j();
                                                                    return;
                                                                } catch (Exception e6) {
                                                                    mk4.g(e6, true);
                                                                    return;
                                                                }
                                                            }
                                                            Bundle k = kl4.k(2, "onlySelect", "dialogsType", true);
                                                            k.putBoolean("resetDelegate", false);
                                                            k.putBoolean("closeFragment", false);
                                                            k.putBoolean("allowGroups", str38 != null);
                                                            k.putBoolean("allowChannels", str43 != null);
                                                            String str92 = TextUtils.isEmpty(str38) ? TextUtils.isEmpty(str43) ? null : str43 : str38;
                                                            zp3 zp3Var3 = new zp3(k);
                                                            zp3Var3.H2 = new rc6(launchActivity2, i30, b24, str39, str92, zp3Var3);
                                                            launchActivity2.u0(zp3Var3);
                                                        }
                                                    } else if (l5.longValue() < 0) {
                                                        hc6 hc6Var11 = hc6Var5;
                                                        int A0 = launchActivity4.A0(i12, hc6Var11, num6, num7, l7, null, null, kq7.w1(i12).O0(Long.valueOf(-l5.longValue())), null, null, 0, -1);
                                                        iArr2[0] = A0;
                                                        if (A0 != 0) {
                                                            return;
                                                        }
                                                        z12 = true;
                                                        hc6Var4 = hc6Var11;
                                                    }
                                                }
                                                hc6Var6 = hc6Var5;
                                                launchActivity2 = launchActivity4;
                                                arrayList3 = arrayList5;
                                                num4 = num6;
                                                l3 = l7;
                                                i13 = i12;
                                                final hc6 hc6Var92 = hc6Var6;
                                                if (str37 == null) {
                                                }
                                            } else {
                                                TLRPC.User b25 = kq7.w1(i12).b2(l5);
                                                if (b25 == null || !b25.bot) {
                                                    z19 = true;
                                                    r13 = 0;
                                                    b0 = x51.b0((e) w50.g(1, arrayList5));
                                                    i17 = 2131752929;
                                                } else if (b25.bot_attach_menu) {
                                                    long longValue5 = l5.longValue();
                                                    j5d j5dVar2 = new j5d();
                                                    kq7 w12 = kq7.w1(i12);
                                                    j5dVar2.bot = w12.u1(w12.b2(l5));
                                                    ConnectionsManager.getInstance(i12).sendRequest(j5dVar2, new pu0(launchActivity, i12, str36, str77, b25, str75, longValue5));
                                                    z19 = true;
                                                    hc6Var4 = hc6Var5;
                                                    z12 = z19;
                                                } else {
                                                    z19 = true;
                                                    b0 = x51.b0((e) w50.g(1, arrayList5));
                                                    i17 = 2131753064;
                                                    r13 = 0;
                                                }
                                                ayb.v(r13, i17, b0, r13);
                                                hc6Var4 = hc6Var5;
                                                z12 = z19;
                                            }
                                            hc6Var4.run();
                                            return;
                                        }
                                        TLRPC.User b26 = kq7.w1(i12).b2(l5);
                                        if (b26 != null && b26.bot) {
                                            kq7.w1(i12).N3(null, b26, str36, 0, f31Var3, z26, z27);
                                        }
                                        hc6Var4 = hc6Var5;
                                        z12 = true;
                                        hc6Var4.run();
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
                                    f31Var3 = f31Var4;
                                }
                                str44 = str59;
                                i10 = i23;
                                hc6Var5 = hc6Var8;
                                i11 = i25;
                                if (z25) {
                                }
                                if (str36 != null) {
                                }
                                z12 = true;
                                hc6Var4.run();
                                return;
                            }
                            hc6Var4.run();
                            return;
                        } catch (Exception e7) {
                            mk4.g(e7, z12);
                            return;
                        }
                        hc6Var4 = hc6Var8;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof rx1) {
                                ((rx1) R).ec();
                            }
                            Typeface typeface = an.a;
                            try {
                                Double.parseDouble(str52);
                                z13 = true;
                            } catch (NumberFormatException unused2) {
                                z13 = false;
                            }
                            if (z13) {
                                x51.b0(R).t(qo6.M0(2131747750, null), null).j();
                            } else {
                                x51.b0(R).t(qo6.M0(2131747703, null), null).j();
                            }
                        }
                        z12 = true;
                    }
                };
                f31Var2 = f31Var2;
                e2.a(str, str31, qheVar);
                iArr = iArr2;
                dfVar = dfVar4;
                b = 0;
                hc6Var = null;
                if (iArr[b] != 0) {
                }
            }
        }
        i7 = i;
        b = 0;
        iArr = iArr2;
        hc6Var = null;
        dfVar = dfVar4;
        if (iArr[b] != 0) {
        }
    }

    public final void D(int i) {
        Q1 = this;
        Set set = l90.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - pxa.F) >= 86400) {
            pxa.F = currentTimeMillis;
            Utilities.f.b(new bf(currentTimeMillis, (Object) hk4.k(4), (byte) 6));
        }
        if (a41.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - pxa.G) >= 3600) {
                pxa.G = currentTimeMillis2;
                Utilities.f.b(new wy0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT < 26 || i != 0) && !this.C1) {
            Utilities.e.c(new dz1(this, i, (byte) 2), 2000L);
        }
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        p01 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        if (!an.S1() || this.u0 == null) {
            return;
        }
        Boolean bool = an.L;
        if (bool != null) {
            if (bool.booleanValue() != (org.telegram.messenger.a.b != null && org.telegram.messenger.a.b.getResources().getBoolean(R.bool.isTablet))) {
                return;
            }
        }
        if (an.E || (an.R1() && getResources().getConfiguration().orientation != 2)) {
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.u0.getFragmentStack();
            if (!fragmentStack.isEmpty()) {
                while (fragmentStack.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar = fragmentStack.get(0);
                    if (eVar instanceof rx1) {
                        rx1 rx1Var = (rx1) eVar;
                        rx1Var.r5 = true;
                        rx1Var.s5 = true;
                    }
                    eVar.onPause();
                    eVar.onFragmentDestroy();
                    eVar.setParentLayout(null);
                    fragmentStack.remove(eVar);
                    this.s0.b(-1, eVar);
                }
                xf8 xf8Var = this.C0;
                if (xf8Var == null || xf8Var.b.getVisibility() != 0) {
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
                if (eVar2 instanceof rx1) {
                    rx1 rx1Var2 = (rx1) eVar2;
                    rx1Var2.r5 = true;
                    rx1Var2.s5 = true;
                }
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                eVar2.setParentLayout(null);
                fragmentStack2.remove(eVar2);
                this.u0.b(-1, eVar2);
            }
            xf8 xf8Var2 = this.C0;
            if (xf8Var2 == null || xf8Var2.b.getVisibility() != 0) {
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
        if (an.S1()) {
            getWindow().setSoftInputMode(16);
            ze6 ze6Var = new ze6(this, this);
            this.v0 = ze6Var;
            vx3 vx3Var = this.B0;
            if (indexOfChild != -1) {
                vx3Var.addView(ze6Var, indexOfChild, tzg.c(-1.0f, -1));
            } else {
                vx3Var.addView(ze6Var, tzg.c(-1.0f, -1));
            }
            ub1 ub1Var = new ub1(this, null);
            this.x0 = ub1Var;
            ub1Var.setOccupyStatusBar(false);
            this.x0.O(ord.q0());
            this.v0.addView(this.x0, tzg.w(-1, -1));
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
            this.w0.setOnClickListener(new o30((byte) 9));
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
            vx3 vx3Var2 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild != -1) {
                vx3Var2.addView(actionBarLayout3.getView(), indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                vx3Var2.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        nug.a(this, pxa.t1, false);
    }

    public final void G() {
        ActionBarLayout actionBarLayout;
        if (this.s0 == null || this.o1 || !mfe.h(this.S).o()) {
            return;
        }
        boolean z = c4b.n(this.S).a;
        List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
        boolean z2 = !fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof w3b);
        if (!z2 && an.S1() && (actionBarLayout = this.t0) != null) {
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
            z2 = fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof w3b);
        }
        if (z != z2) {
            if (an.S1()) {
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
            this.s0.b(-3, z ? new w3b(null) : new lw6());
            this.s0.W(true, true);
            if (an.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
        }
    }

    public final df G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            df o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new bh(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        px1 px1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        org.telegram.ui.ActionBar.e eVar = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, arrayList) : null;
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            eVar = arrayList.size() > 1 ? (org.telegram.ui.ActionBar.e) w50.g(2, arrayList) : null;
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
                        ArrayList<si0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            si0 si0Var = (si0) w50.g(1, eVar.sheetsStack);
                            if (si0Var.s()) {
                                z4 = si0Var.f();
                            }
                        }
                    } else {
                        si0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    }
                }
            } else {
                z4 = gr2.h(ord.v0(null, ord.m8, true)) > 0.699999988079071d;
            }
            an.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            int v0 = (eVar == null || !z) ? ord.v0(null, ord.U6, true) : eVar.getNavigationBarColor();
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (!rx1Var.Oc || (rx1Var.w.s != 1 && ((px1Var = rx1Var.Na) == null || !px1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                n94 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        si0 si0Var2 = v.sheetsStack.get(i);
                        if (si0Var2.w()) {
                            v0 = si0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = nz0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((nz0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || an.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            an.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    @Override // tp3
    public final boolean I() {
        ArrayList arrayList = this.Y;
        return (arrayList != null && arrayList.size() == 1) || this.V != null;
    }

    public final void I0(t15 t15Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = this.j0;
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = this.h0;
                eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, arrayList3) : null;
            } else {
                eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList2);
            }
        } else {
            eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
        }
        if (x51.a(eVar)) {
            t15Var.a(x51.b0(eVar)).j();
        }
    }

    public final void J(boolean z) {
        wg2 wg2Var;
        long j;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = false;
        if (sharedInstance == null || (wg2Var = sharedInstance.groupCall) == null) {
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
            j = mfe.h(this.S).n;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(j);
        boolean z4 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted) ? false : true;
        if (z4 && groupCallParticipant.raise_hand_rating != 0) {
            z2 = true;
        }
        this.p0 = z2;
        if (z || !z3 || z2 || z4 || pl5.r5 != null) {
            return;
        }
        O0(38);
    }

    public final void J0() {
        boolean z;
        byte b;
        boolean z2;
        no6 no6Var;
        if (!mfe.h(this.S).o()) {
            return;
        }
        try {
            if (this.K0 || org.telegram.messenger.a.x) {
                return;
            }
            String string = kq7.g1().getString("language_showed2", "");
            final String str = kq7.w1(this.S).y3;
            if (string.equals(str)) {
                if (a41.a) {
                    mk4.b("alert already showed for ".concat(string));
                    return;
                }
                return;
            }
            final no6[] no6VarArr = new no6[2];
            byte b2 = 0;
            String str2 = str.contains("-") ? str.split("-")[0] : str;
            String str3 = "in".equals(str2) ? "id" : "iw".equals(str2) ? "he" : "jw".equals(str2) ? "jv" : null;
            int i = 0;
            while (true) {
                if (i >= qo6.D0().J.size()) {
                    b = b2;
                    z2 = true;
                    break;
                }
                try {
                    no6 no6Var2 = (no6) qo6.D0().J.get(i);
                    b = b2;
                    z2 = true;
                    z2 = true;
                    try {
                        if (no6Var2.c.equals("en")) {
                            no6VarArr[b] = no6Var2;
                        }
                        if (no6Var2.c.replace("_", "-").equals(str) || no6Var2.c.equals(str2) || no6Var2.c.equals(str3)) {
                            no6VarArr[1] = no6Var2;
                        }
                        if (no6VarArr[b] != null && no6VarArr[1] != null) {
                            break;
                        }
                        i++;
                        b2 = b;
                    } catch (Exception e) {
                        e = e;
                        z = z2;
                        mk4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    z = z2;
                    mk4.g(e, z);
                    return;
                }
            }
            no6 no6Var3 = no6VarArr[b];
            if (no6Var3 == null || (no6Var = no6VarArr[z2 ? 1 : 0]) == null || no6Var3 == no6Var) {
                return;
            }
            if (a41.a) {
                mk4.b("show lang alert for " + no6VarArr[b].b() + " and " + no6VarArr[z2 ? 1 : 0].b());
            }
            this.L0 = null;
            this.M0 = null;
            boolean z3 = z2 ? 1 : 0;
            this.K0 = z3;
            i3d i3dVar = new i3d();
            i3dVar.lang_pack = "android";
            i3dVar.lang_code = no6VarArr[z3 ? 1 : 0].c();
            i3dVar.keys.add("English");
            i3dVar.keys.add("ChooseYourLanguage");
            i3dVar.keys.add("ChooseYourLanguageOther");
            i3dVar.keys.add("ChangeLanguageLater");
            final byte b3 = b;
            ConnectionsManager.getInstance(this.S).sendRequest(i3dVar, new RequestDelegate(this) { // from class: zd6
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
                            final no6[] no6VarArr2 = no6VarArr;
                            final String str5 = str;
                            an.h3(new Runnable() { // from class: ne6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    String str6 = str5;
                                    no6[] no6VarArr3 = no6VarArr2;
                                    HashMap hashMap2 = hashMap;
                                    LaunchActivity launchActivity2 = launchActivity;
                                    switch (b5) {
                                        case 0:
                                            String str7 = LaunchActivity.I1;
                                            launchActivity2.M0 = hashMap2;
                                            if (launchActivity2.L0 != null) {
                                                launchActivity2.K0(no6VarArr3[1], no6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity2.L0 = hashMap2;
                                            if (launchActivity2.M0 != null) {
                                                launchActivity2.K0(no6VarArr3[1], no6VarArr3[0], str6);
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
                            final no6[] no6VarArr3 = no6VarArr;
                            final String str7 = str;
                            an.h3(new Runnable() { // from class: ne6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    no6[] no6VarArr32 = no6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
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
            i3d i3dVar2 = new i3d();
            i3dVar2.lang_pack = "android";
            i3dVar2.lang_code = no6VarArr[b3].c();
            i3dVar2.keys.add("English");
            i3dVar2.keys.add("ChooseYourLanguage");
            i3dVar2.keys.add("ChooseYourLanguageOther");
            i3dVar2.keys.add("ChangeLanguageLater");
            final byte b4 = 1;
            ConnectionsManager.getInstance(this.S).sendRequest(i3dVar2, new RequestDelegate(this) { // from class: zd6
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
                            final no6[] no6VarArr2 = no6VarArr;
                            final String str5 = str;
                            an.h3(new Runnable() { // from class: ne6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b42;
                                    String str62 = str5;
                                    no6[] no6VarArr32 = no6VarArr2;
                                    HashMap hashMap22 = hashMap;
                                    LaunchActivity launchActivity22 = launchActivity;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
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
                            final no6[] no6VarArr3 = no6VarArr;
                            final String str7 = str;
                            an.h3(new Runnable() { // from class: ne6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    no6[] no6VarArr32 = no6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(no6VarArr32[1], no6VarArr32[0], str62);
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
        if (an.S1()) {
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
    public final void K0(no6 no6Var, no6 no6Var2, String str) {
        boolean z;
        boolean z2;
        int i;
        no6 no6Var3;
        no6 no6Var4;
        int i2;
        boolean z3 = true;
        try {
            this.K0 = false;
            no6 no6Var5 = no6Var;
            if (!no6Var5.j) {
                try {
                    if (!qo6.D0().B.h()) {
                        z2 = false;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = U(2131752031, "ChooseYourLanguage", this.L0);
                        dfVar.W = U(2131752031, "ChooseYourLanguage", this.M0);
                        LinearLayout linearLayout = new LinearLayout(this);
                        linearLayout.setOrientation(1);
                        xb6[] xb6VarArr = new xb6[2];
                        String U = U(2131751050, "English", this.L0);
                        if (z2) {
                            no6Var3 = no6Var2;
                            no6Var4 = no6Var5;
                        } else {
                            no6Var4 = no6Var2;
                            no6Var3 = no6Var5;
                        }
                        no6[] no6VarArr = {no6Var3, no6Var4};
                        if (!z2) {
                            no6Var5 = no6Var2;
                        }
                        no6[] no6VarArr2 = {no6Var5};
                        i2 = 0;
                        for (i = 2; i2 < i; i = 2) {
                            xb6 xb6Var = new xb6(this);
                            xb6VarArr[i2] = xb6Var;
                            no6 no6Var6 = no6VarArr[i2];
                            String str2 = no6Var6 == no6Var2 ? U : null;
                            xb6Var.b.setText(str2 != null ? str2 : no6Var6.a);
                            xb6Var.c.setText(no6Var6.b);
                            xb6Var.e = no6Var6;
                            xb6Var.d = z3;
                            xb6VarArr[i2].setTag(Integer.valueOf(i2));
                            xb6 xb6Var2 = xb6VarArr[i2];
                            int i3 = ord.C5;
                            qsd.R(xb6Var2, ord.d0(ord.v0(null, i3, false), 2, -1), null, qsd.M(i3), null);
                            xb6VarArr[i2].a.a(i2 == 0, false);
                            linearLayout.addView(xb6VarArr[i2], tzg.o(-1, 50));
                            xb6VarArr[i2].setOnClickListener(new j46(no6VarArr2, xb6VarArr, (byte) 5));
                            i2++;
                            z3 = true;
                        }
                        xb6 xb6Var3 = new xb6(this);
                        String U2 = U(2131752030, "ChooseYourLanguageOther", this.L0);
                        String U3 = U(2131752030, "ChooseYourLanguageOther", this.M0);
                        xb6Var3.b.setText(U2);
                        xb6Var3.c.setText(U3);
                        xb6Var3.a.a(false, false);
                        xb6Var3.e = null;
                        xb6Var3.d = false;
                        int i4 = ord.C5;
                        e4a d0 = ord.d0(ord.v0(null, i4, false), 2, -1);
                        msd M = qsd.M(i4);
                        xb6Var3.setBackground(d0);
                        qsd.j(xb6Var3, d0, null, M, null);
                        xb6Var3.setOnClickListener(new t75(this, (byte) 22));
                        linearLayout.addView(xb6Var3, tzg.o(-1, 50));
                        alertDialog$Builder.n(linearLayout);
                        alertDialog$Builder.g(qo6.M0(2131747396, null), new j04(this, no6VarArr2, (byte) 17));
                        this.J0 = G0(alertDialog$Builder);
                        kq7.g1().edit().putString("language_showed2", str).commit();
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    mk4.g(e, z);
                    return;
                }
            }
            z2 = true;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = U(2131752031, "ChooseYourLanguage", this.L0);
            dfVar2.W = U(2131752031, "ChooseYourLanguage", this.M0);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            xb6[] xb6VarArr2 = new xb6[2];
            String U4 = U(2131751050, "English", this.L0);
            if (z2) {
            }
            no6[] no6VarArr3 = {no6Var3, no6Var4};
            if (!z2) {
            }
            no6[] no6VarArr22 = {no6Var5};
            i2 = 0;
            while (i2 < i) {
            }
            xb6 xb6Var32 = new xb6(this);
            String U22 = U(2131752030, "ChooseYourLanguageOther", this.L0);
            String U32 = U(2131752030, "ChooseYourLanguageOther", this.M0);
            xb6Var32.b.setText(U22);
            xb6Var32.c.setText(U32);
            xb6Var32.a.a(false, false);
            xb6Var32.e = null;
            xb6Var32.d = false;
            int i42 = ord.C5;
            e4a d02 = ord.d0(ord.v0(null, i42, false), 2, -1);
            msd M2 = qsd.M(i42);
            xb6Var32.setBackground(d02);
            qsd.j(xb6Var32, d02, null, M2, null);
            xb6Var32.setOnClickListener(new t75(this, (byte) 22));
            linearLayout2.addView(xb6Var32, tzg.o(-1, 50));
            alertDialog$Builder2.n(linearLayout2);
            alertDialog$Builder2.g(qo6.M0(2131747396, null), new j04(this, no6VarArr22, (byte) 17));
            this.J0 = G0(alertDialog$Builder2);
            kq7.g1().edit().putString("language_showed2", str).commit();
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    public final void L0(boolean z, boolean z2, int i, int i2, bg3 bg3Var) {
        if (this.B0 == null || isFinishing()) {
            return;
        }
        if (this.C0 == null) {
            this.C0 = new xf8(this);
        }
        pxa.v = true;
        int i3 = 0;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        lvb.w();
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.s4()) {
            MediaController.x().l(true, true, false, false);
        }
        this.C0.show();
        wf8 wf8Var = this.C0.b;
        ArrayList arrayList = this.D0;
        arrayList.isEmpty();
        wf8Var.m(z2, i, i2, new hc6(this, bg3Var, (byte) 5));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vf8 vf8Var = (vf8) arrayList.get(i4);
            if (z) {
                arrayList.size();
            }
            vf8Var.m(z2, i, i2, null);
        }
        pxa.A = true;
        lf lfVar = new lf(this, (byte) 4);
        this.C0.b.setDelegate(lfVar);
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((vf8) obj).setDelegate(lfVar);
        }
        try {
            c58.n(mfe.w0).Y();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Type inference failed for: r13v3, types: [qo6] */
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
        kq7 w1 = kq7.w1(this.S);
        b03 r = b03.r(this.S);
        ArrayList arrayList = new ArrayList(r.i0);
        ArrayList arrayList2 = new ArrayList();
        String str4 = null;
        boolean z = false;
        if (str2 != null) {
            String i = wn8.i(str2, false);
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
                            String S0 = qo6.D0().S0(lowerCase, true, false);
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
                                    strArr2[z ? 1 : 0] = b03.m(z ? 1 : 0, b2.first_name, b2.last_name).toLowerCase();
                                    String S02 = qo6.D0().S0(strArr2[z ? 1 : 0], r7, z);
                                    strArr2[r7] = S02;
                                    if (strArr2[z ? 1 : 0].equals(S02)) {
                                        strArr2[r7] = str4;
                                    }
                                    if (zfe.B(b2)) {
                                        strArr2[2] = qo6.M0(2131745828, str4).toLowerCase();
                                    } else if (b2.self) {
                                        strArr2[2] = qo6.M0(2131745463, str4).toLowerCase();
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
                                                String p = zfe.p(b2);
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
        if ((dialog == null || !dialog.isShowing()) && !pxa.A) {
            int i = this.S;
            c4b n = c4b.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T == null || T.getParentActivity() == null || (T instanceof w3b)) {
                return;
            }
            TLRPC.User f = mfe.h(i).f();
            String k = (f == null || TextUtils.isEmpty(f.phone)) ? "" : ayb.k(new StringBuilder("+"), f.phone, wn8.g());
            byte b = 1;
            if (n.p() && !this.r1) {
                this.r1 = true;
                this.p1 = w3b.k0(T);
                return;
            }
            int B = n.B();
            if (B == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131744865, null);
                alertDialog$Builder.a.X = an.X2(qo6.a0(null, null, 2131744866, k));
                alertDialog$Builder.j(qo6.M0(2131744867, null), new ce6(this, i, b));
                alertDialog$Builder.g(qo6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder.a);
                this.p1 = showDialog;
            } else {
                if (B != 1) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder2.a.V = qo6.M0(2131744856, null);
                alertDialog$Builder2.a.X = qo6.M0(2131744857, null);
                alertDialog$Builder2.j(qo6.M0(2131744852, null), new i6(T, (byte) 4));
                alertDialog$Builder2.g(qo6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder2.a);
                this.p1 = showDialog;
            }
            if (showDialog != null) {
                n.M = false;
                n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                Utilities.d.b(new y3b(n, (byte) 12));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        Object[] objArr = 0;
        if (this.E0 == null) {
            final bod bodVar = new bod(this);
            qsd.h(ord.X5, null, bodVar);
            LinearLayout linearLayout = new LinearLayout(this);
            final byte b = 1;
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.logo_middle);
            linearLayout.addView(imageView, tzg.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = ord.A6;
            kl4.w(textView, i2, null, 1, 17.0f);
            textView.setText(qo6.M0(2131746348, null));
            linearLayout.addView(textView, tzg.t(-2, -2, 3, 0, 20, 0, 0));
            pj6 pj6Var = new pj6(this, null);
            bodVar.a = pj6Var;
            qsd.X(pj6Var, i2, null);
            qsd.G(pj6Var, ord.D6, null);
            pj6Var.setTextSize(1, 15.0f);
            pj6Var.setOnLinkPressListener(new d29(bodVar, b));
            pj6Var.setGravity(51);
            pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
            linearLayout.addView(pj6Var, tzg.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            bodVar.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            bodVar.addView(scrollView, tzg.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            bodVar.addView(linearLayout2, tzg.e(-1, -2, 80));
            z71 z71Var = new z71(null, this, true);
            z71Var.e();
            z71Var.setRoundRadius(24);
            z71Var.i(qo6.M0(2131751527, null), false, true);
            linearLayout2.addView(z71Var, tzg.m(1.0f, 0, 48, 0, 8, 0));
            final Object[] objArr2 = objArr == true ? 1 : 0;
            z71Var.setOnClickListener(new View.OnClickListener() { // from class: ynd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr2;
                    bod bodVar2 = bodVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = qo6.M0(2131743647, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            alertDialog$Builder.j(qo6.M0(2131751525, null), new znd(bodVar2, b3));
                            alertDialog$Builder.g(qo6.M0(2131753710, null), null);
                            dfVar.X = qo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (bodVar2.c.min_age_confirm == 0) {
                                bodVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = qo6.M0(2131743427, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.j(qo6.M0(2131754259, null), new znd(bodVar2, (byte) 1));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                dfVar2.X = qo6.a0("TosAgeText", null, 2131743428, qo6.G(bodVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            z71 z71Var2 = new z71(null, this, true);
            z71Var2.setRoundRadius(24);
            z71Var2.i(qo6.M0(2131754712, null), false, true);
            linearLayout2.addView(z71Var2, tzg.m(1.0f, 0, 48, 8, 0, 0));
            z71Var2.setOnClickListener(new View.OnClickListener() { // from class: ynd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    bod bodVar2 = bodVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = qo6.M0(2131743647, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            alertDialog$Builder.j(qo6.M0(2131751525, null), new znd(bodVar2, b3));
                            alertDialog$Builder.g(qo6.M0(2131753710, null), null);
                            dfVar.X = qo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (bodVar2.c.min_age_confirm == 0) {
                                bodVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = qo6.M0(2131743427, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.j(qo6.M0(2131754259, null), new znd(bodVar2, (byte) 1));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                dfVar2.X = qo6.a0("TosAgeText", null, 2131743428, qo6.G(bodVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            View view = new View(this);
            qsd.h(ord.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            bodVar.addView(view, layoutParams);
            mv mvVar = new mv((Object) bodVar, (Object) linearLayout2, (Object) layoutParams, (Object) view, (byte) 26);
            WeakHashMap weakHashMap = sne.a;
            kne.i(bodVar, mvVar);
            this.E0 = bodVar;
            bodVar.setAlpha(0.0f);
            this.B0.addView(this.E0, tzg.c(-1.0f, -1));
            this.E0.setDelegate(new oe6(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = mfe.h(i).d0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            mfe.h(i).d0 = tL_help_termsOfService;
            mfe.h(i).u(false);
        }
        bod bodVar2 = this.E0;
        if (bodVar2.getVisibility() != 0) {
            bodVar2.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        vh7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = an.M(10.0f);
        int M2 = an.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        c41 c41Var = new c41(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(c41Var, i4, i5, 33);
                    }
                }
            }
        }
        bodVar2.a.setText(spannableStringBuilder);
        bodVar2.c = tL_help_termsOfService;
        bodVar2.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(an.F).setListener(null).start();
    }

    public final yw5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        return !arrayList.isEmpty() ? (yw5) w50.g(1, arrayList) : actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || this.h0.isEmpty() || sharedInstance.groupCall == null) {
            return;
        }
        TLRPC.Chat chat = sharedInstance.getChat();
        org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
        if (eVar instanceof lw6) {
            eVar = ((lw6) eVar).k0();
        }
        UndoView undoView = null;
        if (eVar instanceof rx1) {
            rx1 rx1Var = (rx1) eVar;
            if (chat != null && rx1Var.a() == (-chat.id)) {
                chat = null;
            }
            rx1Var.o6();
            undoView = rx1Var.R3;
        } else if (eVar instanceof zp3) {
            undoView = ((zp3) eVar).D3();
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

    public final p01 P() {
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
        Q0(i, new ye5((byte) 21));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        return xu6.N1(this.S, false).getInt("currentViewNum", 0) != 0 ? new xu6() : new o46();
    }

    public final void Q0(int i, g45 g45Var) {
        if (i == mfe.w0 || !mfe.q(i)) {
            return;
        }
        this.o1 = true;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        mfe.w0 = i;
        mfe.h(0).u(false);
        B();
        e38.e().k(e38.l4, Integer.valueOf(i));
        if (an.S1()) {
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
        this.s0.b(-3, (lw6) g45Var.k(null));
        this.s0.W(true, true);
        if (an.S1()) {
            this.t0.W(true, true);
            this.u0.W(true, true);
        }
        if (!org.telegram.messenger.a.x) {
            ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        }
        if (mfe.h(i).d0 != null) {
            N0(i, mfe.h(i).d0);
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
            vc6 vc6Var = (connectionState == 1 || connectionState == 4) ? new vc6(this, (byte) 8) : null;
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = vc6Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, vc6Var);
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
    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, f31 r134, boolean r135, boolean r136) {
        /*
            Method dump skipped, instructions count: 17148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, f31, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, TLRPC.User user, String str, f31 f31Var) {
        kq7 w1 = kq7.w1(i);
        j1d j1dVar = new j1d();
        j1dVar.user_id = w1.u1(user);
        j1dVar.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(j1dVar, new oc((byte) 0), new dg5(this, f31Var, w1, i, user));
    }

    @Override // uw5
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
            PhotoViewer.s0().H2();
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
        Boolean bool = an.L;
        if (bool != null) {
            an.L = null;
            if (bool.booleanValue() != an.S1()) {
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
                        if (!(eVar instanceof lw6)) {
                            if (eVar instanceof zp3) {
                                zp3 zp3Var = (zp3) eVar;
                                if (zp3Var.R3() && !zp3Var.N3()) {
                                    j3 = 0;
                                    if (zp3Var.d3 != 0) {
                                        if (!(eVar instanceof rx1)) {
                                            rx1 rx1Var = (rx1) eVar;
                                            if (!rx1Var.f8()) {
                                                arrayList2.add(eVar);
                                                if (j4 == j3) {
                                                    j4 = rx1Var.a();
                                                    j = rx1Var.c();
                                                }
                                            }
                                        }
                                        arrayList.add(eVar);
                                    }
                                }
                            }
                            j3 = 0;
                            if (!(eVar instanceof rx1)) {
                            }
                            arrayList.add(eVar);
                        }
                        arrayList3.add(eVar);
                    }
                    j2 = j4;
                }
                F0();
                this.s0.W(true, true);
                if (an.S1()) {
                    this.u0.W(true, true);
                    this.t0.W(true, true);
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        Object obj3 = (org.telegram.ui.ActionBar.e) obj2;
                        if (obj3 instanceof lw6) {
                            obj3 = ((lw6) obj3).Q;
                        }
                        if (obj3 instanceof zp3) {
                            zp3 zp3Var2 = (zp3) obj3;
                            if (zp3Var2.R3()) {
                                zs7 zs7Var = zp3Var2.u2;
                                zs7Var.a = j2;
                                zs7Var.b = j;
                                yp3[] yp3VarArr = zp3Var2.i0;
                                if (yp3VarArr != null) {
                                    for (yp3 yp3Var : yp3VarArr) {
                                        if (yp3Var.a() && an.S1()) {
                                            yp3Var.d.s = zs7Var.a;
                                        }
                                    }
                                    int i3 = kq7.A5;
                                    zp3Var2.O5(512, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // uw5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (an.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        yw5[] yw5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            yw5 yw5Var = yw5VarArr[i];
            if (yw5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) yw5Var).C();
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
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String[] strArr;
        char c;
        org.telegram.ui.ActionBar.e eVar;
        y8a y8aVar;
        pl5 pl5Var;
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
        if (i == e38.J2) {
            while (true) {
                if (b2 >= 4) {
                    b2 = -1;
                    break;
                } else if (mfe.h(b2 == true ? 1 : 0).o()) {
                    break;
                } else {
                    b2 = (b2 == true ? 1 : 0) + 1;
                }
            }
            bod bodVar = this.E0;
            if (bodVar != null) {
                bodVar.setVisibility(8);
            }
            if (b2 != -1) {
                P0(b2);
                return;
            }
            mv9.h0(true);
            K();
            this.s0.Y();
            if (an.S1()) {
                this.t0.Y();
                this.u0.Y();
            }
            o46 o46Var = new o46();
            o46Var.R = true;
            u0(o46Var);
            return;
        }
        if (i == e38.h3 || i == e38.i3) {
            G();
            return;
        }
        if (i == e38.j3) {
            M0();
            return;
        }
        if (i == e38.t3) {
            Long l = (Long) objArr[0];
            l.getClass();
            x0(l, null, null, objArr.length > 1 ? (wf2) objArr[1] : null);
            return;
        }
        if (i == e38.t4) {
            if (objArr[0] != this) {
                f0();
                finish();
                return;
            }
            return;
        }
        if (i == e38.V1) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.g0 != connectionState) {
                if (a41.a) {
                    mk4.b("switch to state " + connectionState);
                }
                this.g0 = connectionState;
                R0();
                return;
            }
            return;
        }
        if (i == e38.l0 || i == e38.f5) {
            return;
        }
        byte b3 = 3;
        if (i == e38.O0) {
            Integer num = (Integer) objArr[0];
            if (num.intValue() != 6) {
                if (num.intValue() != 3 || this.H0 == null) {
                    if (num.intValue() == 4) {
                        N0(i2, (TLRPC.TL_help_termsOfService) objArr[1]);
                        return;
                    }
                    org.telegram.ui.ActionBar.e eVar2 = !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, this.h0) : null;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    alertDialog$Builder.a.V = qo6.M0(R.string.AppName, null);
                    if (eVar2 != null) {
                        HashMap hashMap = new HashMap();
                        int i4 = ord.F5;
                        hashMap.put("info1", Integer.valueOf(eVar2.getThemedColor(i4)));
                        hashMap.put("info2", Integer.valueOf(eVar2.getThemedColor(i4)));
                        alertDialog$Builder.l(R.raw.not_available, 52, eVar2.getThemedColor(i4), hashMap);
                        alertDialog$Builder.m(i4, eVar2.getResourceProvider());
                        alertDialog$Builder.a.a0 = true;
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        alertDialog$Builder.g(qo6.M0(2131747965, null), new ce6(this, i2, b2));
                    }
                    if (num.intValue() == 5) {
                        alertDialog$Builder.a.X = qo6.M0(2131747694, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                    } else if (num.intValue() == 0) {
                        alertDialog$Builder.a.X = qo6.M0(2131747696, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                    } else if (num.intValue() == 1) {
                        alertDialog$Builder.f(qo6.M0(2131747695, null));
                        alertDialog$Builder.j(qo6.L0(2131747396), null);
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
                                valueOf.setSpan(new u51(this, (byte) 7), indexOf, indexOf2 - 1, 33);
                            }
                        }
                        alertDialog$Builder.f(valueOf);
                        if (str.startsWith("AUTH_KEY_DROP_")) {
                            alertDialog$Builder.j(qo6.L0(2131752532), null);
                            alertDialog$Builder.g(qo6.L0(2131748382), new lf(this, b3));
                        } else if (str.startsWith("PREMIUM_")) {
                            alertDialog$Builder.k(qo6.L0(2131743680));
                            alertDialog$Builder.j(qo6.L0(2131747396), null);
                        } else {
                            alertDialog$Builder.j(qo6.L0(2131747396), null);
                        }
                    } else if (num.intValue() == 3) {
                        alertDialog$Builder.k(qo6.L0(2131746175));
                        alertDialog$Builder.f(qo6.L0(2131743227));
                        alertDialog$Builder.j(qo6.L0(2131747396), null);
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
        if (i == e38.T0) {
            HashMap hashMap2 = (HashMap) objArr[0];
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            alertDialog$Builder2.k(qo6.L0(R.string.AppName));
            alertDialog$Builder2.j(qo6.L0(2131747396), null);
            alertDialog$Builder2.g(qo6.L0(2131744977), new wg((Object) this, (Object) hashMap2, i2, (byte) 7));
            alertDialog$Builder2.f(qo6.L0(2131744978));
            if (this.h0.isEmpty()) {
                return;
            }
            ((org.telegram.ui.ActionBar.e) w50.g(1, this.h0)).showDialog(alertDialog$Builder2.a);
            return;
        }
        if (i == e38.I4) {
            ub1 ub1Var = this.x0;
            if (ub1Var != null) {
                ub1Var.O(ord.q0());
                return;
            }
            return;
        }
        if (i == e38.p0) {
            this.h1.j();
            return;
        }
        if (i == e38.G4) {
            boolean z5 = this.h0.size() > 1 && (w50.g(1, this.h0) instanceof ProfileActivity);
            z0((!z5 || ((ProfileActivity) w50.g(1, this.h0)).N2()) ? z5 : false);
            return;
        }
        if (i == e38.H4) {
            J0();
            return;
        }
        if (i == e38.e1) {
            if (this.h0.isEmpty()) {
                return;
            }
            LaunchActivity launchActivity = N1;
            if (launchActivity == null || launchActivity.P() == null || N1.P().m((TLRPC.TL_webPage) objArr[0]) == null) {
                ((org.telegram.ui.ActionBar.e) w50.g(1, this.h0)).createArticleViewer(false).L(null, (TLRPC.TL_webPage) objArr[0], (String) objArr[1], null);
                return;
            }
            return;
        }
        if (i == e38.P) {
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
            int i6 = ord.F5;
            alertDialog$Builder3.l(R.raw.permission_request_contacts, 72, ord.t0(i6), null);
            alertDialog$Builder3.m(i6, null);
            alertDialog$Builder3.k(qo6.L0(2131743267));
            alertDialog$Builder3.f(qo6.L0(2131743268));
            alertDialog$Builder3.j(qo6.L0(2131747396), new de6(i2, hashMap3, booleanValue, booleanValue2, (byte) 0));
            alertDialog$Builder3.g(qo6.L0(2131752532), new de6(i2, hashMap3, booleanValue, booleanValue2, (byte) 1));
            alertDialog$Builder3.a.A0 = new de6(i2, hashMap3, booleanValue, booleanValue2, (byte) 2);
            df dfVar = alertDialog$Builder3.a;
            eVar3.showDialog(dfVar);
            dfVar.setCanceledOnTouchOutside(false);
            return;
        }
        if (i == e38.w4) {
            qsd.b0(null, true);
            c0();
            if (!((Boolean) objArr[0]).booleanValue()) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, ord.t0(ord.m8) | (-16777216)));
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
        if (i != e38.C4) {
            if (i == e38.P0) {
                try {
                    ((Status) objArr[0]).d(this, e38.V1);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            if (i == e38.a2) {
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
                        Utilities.e.b(new c56((Object) this, (Object) this.V0, (Object) file, (byte) 11));
                        return;
                    } else {
                        s0(this.W0, this.U0, this.V0);
                        j0();
                        return;
                    }
                }
                if (str4.equals(str3)) {
                    this.S0 = null;
                    File file2 = new File(org.telegram.messenger.a.h(), qz6.q(new StringBuilder("remote"), this.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = this.W0;
                    nrd j0 = ord.j0(file2, tL_theme.title, tL_theme);
                    if (j0 != null) {
                        if (j0.c != null && !new File(j0.c).exists()) {
                            btc btcVar = new btc();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = j0.e;
                            btcVar.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(j0.I).sendRequest(btcVar, new l34(this, j0, (byte) 15));
                            return;
                        }
                        TLRPC.TL_theme tL_theme2 = this.W0;
                        nrd r = ord.r(file2, tL_theme2.title, tL_theme2, true);
                        if (r != null) {
                            u0(new jud(r, true, 0, false, false));
                        }
                    }
                    j0();
                    return;
                }
                return;
            }
            if (i == e38.b2) {
                String str6 = (String) objArr[0];
                if (str6.equals(this.S0) || str6.equals(this.T0)) {
                    j0();
                    return;
                }
                return;
            }
            if (i == e38.T4) {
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
            if (i == e38.A4) {
                H(objArr.length > 0 && ((Boolean) objArr[0]).booleanValue(), true, !this.Z0);
                return;
            }
            if (i == e38.x1) {
                if (objArr.length <= 1 || this.h0.isEmpty()) {
                    return;
                }
                dl.c0(this.S, (TLRPC.TL_error) objArr[2], (org.telegram.ui.ActionBar.e) w50.g(1, this.h0), (TLObject) objArr[1], new Object[0]);
                return;
            }
            if (i == e38.t5) {
                dl.c0(this.S, (TLRPC.TL_error) objArr[1], (org.telegram.ui.ActionBar.e) w50.g(1, this.h0), (TLObject) objArr[0], new Object[0]);
                return;
            }
            if (i == e38.z1) {
                q57.e0(i2).j2(this, (TLObject) objArr[0], 2, !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, this.h0) : null, false, true);
                return;
            }
            if (i == e38.Y4) {
                if (this.h0.isEmpty()) {
                    return;
                }
                int intValue = ((Integer) objArr[0]).intValue();
                FrameLayout frameLayout = (!pl5.s5 || (pl5Var = pl5.r5) == null) ? null : pl5Var.c;
                if (pl5.s5 && (y8aVar = y8a.T0) != null) {
                    frameLayout = y8aVar.f;
                }
                FrameLayout frameLayout2 = frameLayout;
                if (frameLayout2 == null) {
                    c = 1;
                    eVar = (org.telegram.ui.ActionBar.e) w50.g(1, this.h0);
                } else {
                    c = 1;
                    eVar = null;
                }
                switch (intValue) {
                    case 0:
                        TLRPC.Document document = (TLRPC.Document) objArr[c];
                        int intValue2 = ((Integer) objArr[2]).intValue();
                        vmb vmbVar = new vmb(this, null, 1, intValue2, document, null);
                        int i7 = (intValue2 == 6 || intValue2 == 7) ? 3500 : 1500;
                        if (eVar == null) {
                            q51.f(frameLayout2, vmbVar, i7).j();
                            break;
                        } else {
                            q51.g(eVar, vmbVar, i7).j();
                            break;
                        }
                        break;
                    case 1:
                        if (eVar == null) {
                            x51.a0(frameLayout2, null).t((String) objArr[1], null).j();
                            break;
                        } else {
                            x51.b0(eVar).t((String) objArr[1], null).j();
                            break;
                        }
                    case 2:
                        (frameLayout2 != null ? x51.a0(frameLayout2, null) : x51.b0(eVar)).t(qo6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742174 : 2131752349), null).j();
                        break;
                    case 3:
                        (frameLayout2 != null ? x51.a0(frameLayout2, null) : x51.b0(eVar)).t(qo6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742155 : 2131752210), null).j();
                        break;
                    case 4:
                        if (eVar == null) {
                            x51.a0(frameLayout2, null).u((String) objArr[1], (String) objArr[2], null).j();
                            break;
                        } else {
                            x51.b0(eVar).u((String) objArr[1], (String) objArr[2], eVar.getResourceProvider()).j();
                            break;
                        }
                    case 5:
                        gt gtVar = new gt(this, (df6) objArr[c]);
                        if (eVar == null) {
                            q51.f(frameLayout2, gtVar, 1500).j();
                            break;
                        } else {
                            q51.g(eVar, gtVar, 1500).j();
                            break;
                        }
                    case 6:
                        if (eVar == null) {
                            x51.a0(frameLayout2, null).T((String) objArr[c]).j();
                            break;
                        } else {
                            x51.b0(eVar).T((String) objArr[c]).j();
                            break;
                        }
                }
                return;
            }
            if (i == e38.x2) {
                J(false);
                return;
            }
            if (i == e38.r5) {
                if (this.h0.isEmpty()) {
                    return;
                }
                org.telegram.ui.ActionBar.e eVar4 = (org.telegram.ui.ActionBar.e) w50.g(1, this.h0);
                if (eVar4.getParentActivity() != null) {
                    eVar4.showDialog(new kh6(((Integer) objArr[0]).intValue(), this.S, null, eVar4.getParentActivity(), eVar4));
                    return;
                }
                return;
            }
            if (i == e38.o5) {
                kq7.w1(this.S).d4.edit().remove("transcribeButtonPressed").apply();
                return;
            }
            if (i == e38.w5) {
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
            if (i == e38.A5) {
                long longValue = ((Long) objArr[0]).longValue();
                if (((Boolean) objArr[1]).booleanValue()) {
                    jx4.q(longValue, this.s0);
                    return;
                }
                return;
            }
            if (i == e38.V5) {
                if (this.A1 == null) {
                    TLParseException tLParseException = (TLParseException) objArr[0];
                    StringBuilder sb = new StringBuilder();
                    sb.append(tLParseException.getMessage());
                    sb.append("\n\n");
                    sb.append(an.E0());
                    StringBuilder sb2 = new StringBuilder();
                    StringWriter stringWriter = new StringWriter();
                    tLParseException.printStackTrace(new PrintWriter(stringWriter));
                    sb2.append(an.E0());
                    sb2.append("\n\n");
                    sb2.append(stringWriter);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(this, null);
                    alertDialog$Builder4.k("TL Error");
                    alertDialog$Builder4.f(sb);
                    alertDialog$Builder4.g(qo6.L0(2131751690), new t55((Object) sb2, (byte) 27));
                    alertDialog$Builder4.j(qo6.L0(2131747396), null);
                    alertDialog$Builder4.i(new zc6(this, (byte) 1));
                    df o = alertDialog$Builder4.o();
                    this.A1 = o;
                    o.setCanceledOnTouchOutside(true);
                    return;
                }
                return;
            }
            if (i != e38.W5) {
                if (i == e38.Z5) {
                    us0 us0Var = (us0) objArr[0];
                    org.telegram.ui.ActionBar.e R = R();
                    x51 b0 = R instanceof rx1 ? x51.b0(R) : x51.Y();
                    String r2 = dm3.r(this.S, us0Var.a);
                    n5c n5cVar = us0Var.b;
                    an.i3(new hc6(this, n5cVar instanceof o5c ? b0.H(R.raw.contact_check, an.X2(qo6.Z(2131749016, r2))) : n5cVar instanceof p5c ? b0.H(R.raw.e_hand_2, an.X2(qo6.Z(2131749015, r2))) : n5cVar instanceof q5c ? b0.Q(R.raw.timer_toast, 24, an.X2(qo6.Z(2131749014, r2))) : null, b), 400L);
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
                sb3.append(an.E0());
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(this, null);
                alertDialog$Builder5.k("Memory Leak Found");
                alertDialog$Builder5.f(sb3);
                alertDialog$Builder5.j(qo6.L0(2131747396), null);
                alertDialog$Builder5.i(new zc6(this, (byte) 2));
                df o2 = alertDialog$Builder5.o();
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
                zp3.I4 = false;
                r7 = z7;
                c3 = c6;
                nrd nrdVar = (nrd) objArr[c2];
                boolean booleanValue4 = ((Boolean) objArr[r7]).booleanValue();
                int intValue5 = ((Integer) objArr[c3]).intValue();
                Runnable runnable2 = objArr.length > 7 ? (Runnable) objArr[7] : null;
                actionBarLayout = this.s0;
                if (actionBarLayout != null) {
                    actionBarLayout.e(new xw5(nrdVar, intValue5, booleanValue4, r7), runnable2);
                    if (an.S1()) {
                        ActionBarLayout actionBarLayout3 = this.t0;
                        if (actionBarLayout3 != null) {
                            runnable = null;
                            actionBarLayout3.e(new xw5(nrdVar, intValue5, booleanValue4, r7), null);
                        } else {
                            runnable = null;
                        }
                        ActionBarLayout actionBarLayout4 = this.u0;
                        if (actionBarLayout4 != null) {
                            actionBarLayout4.e(new xw5(nrdVar, intValue5, booleanValue4, r7), runnable);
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
                tj9 tj9Var = (tj9) objArr[5];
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
                    bitmap = an.C0(getWindow());
                    z3 = bitmap != null;
                } else {
                    z3 = false;
                    bitmap = null;
                }
                if (bitmap == null) {
                    bitmap = an.M3(this.B0);
                }
                if (bitmap != null && tj9Var != null) {
                    pud.a(bitmap, z3 ? null : this.B0, tj9Var);
                }
                View view2 = this.I0;
                if (view2 != null && view2.getBackground() != null) {
                    this.I0.getBackground().setAlpha(e38.d4);
                }
                this.y0.removeView(this.q0);
                this.q0 = new pud(this);
                qj9 animatedDrawable = tj9Var != null ? tj9Var.getAnimatedDrawable() : null;
                c5 = 3;
                try {
                    this.y0.addView(this.q0, 1, tzg.c(-1.0f, -1));
                    this.r0.setVisibility(8);
                    if (tj9Var != null) {
                        pud pudVar = this.q0;
                        ColorFilter colorFilter = animatedDrawable != null ? animatedDrawable.getColorFilter() : null;
                        pudVar.n = tj9Var;
                        pudVar.r = colorFilter;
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
                        pud pudVar2 = this.q0;
                        l02 l02Var = pud.x;
                        float f2 = 0.0f;
                        if (!booleanValue5) {
                            f2 = f;
                            f = 0.0f;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pudVar2, l02Var, f2, f);
                        ofFloat.setDuration(450L);
                        ofFloat.setInterpolator(tz3.e);
                        ofFloat.addListener(new k8(this, tj9Var, animatedDrawable, (byte) 9));
                        if (this.I0 != null) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new ee6(this, b2));
                            ofFloat2.setDuration(ofFloat.getDuration());
                            ofFloat2.start();
                        }
                        an.i3(new vc6(this, (byte) 7), booleanValue5 ? (measuredHeight - iArr[1]) / an.M(2.25f) : 50L);
                        ofFloat.start();
                        z = z2;
                        c4 = c5;
                    } catch (Throwable th) {
                        th = th;
                        mk4.f(th);
                        try {
                            this.q0.setImageDrawable(null);
                            this.y0.removeView(this.q0);
                            zp3.I4 = false;
                            z = z2;
                            c4 = c5;
                        } catch (Exception e) {
                            mk4.f(e);
                            z = z2;
                            c4 = c5;
                        }
                        c2 = 0;
                        r7 = z;
                        c3 = c4;
                        nrd nrdVar2 = (nrd) objArr[c2];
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
        nrd nrdVar22 = (nrd) objArr[c2];
        boolean booleanValue422 = ((Boolean) objArr[r7]).booleanValue();
        int intValue522 = ((Integer) objArr[c3]).intValue();
        if (objArr.length > 7) {
        }
        actionBarLayout = this.s0;
        if (actionBarLayout != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (((rx1) r0).ma() != false) goto L62;
     */
    @Override // zu2, android.app.Activity, android.view.Window.Callback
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
                    if (!arrayList.isEmpty() && ((!PhotoViewer.D0() || !PhotoViewer.s0().W0()) && keyEvent.getRepeatCount() == 0)) {
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
                        if (!(eVar instanceof rx1) || org.telegram.ui.ActionBar.e.hasSheets(eVar) || !((rx1) eVar).ma()) {
                            if (an.S1()) {
                                ArrayList arrayList2 = this.j0;
                                if (!arrayList2.isEmpty()) {
                                    org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList2);
                                    if (eVar2 instanceof rx1) {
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
                mk4.g(e, true);
                return false;
            }
        }
        ewb lastStoryViewer = R.getLastStoryViewer();
        lastStoryViewer.getClass();
        if (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) {
            lastStoryViewer.r(keyEvent);
            return true;
        }
        return true;
    }

    public final boolean e0(boolean z) {
        boolean z2;
        au4 au4Var = nug.a;
        if (au4Var != null) {
            if (au4Var.s) {
                if (z) {
                    au4Var.c(false);
                }
            }
            return false;
        }
        xf8 xf8Var = this.C0;
        if (xf8Var == null || xf8Var.b.getVisibility() != 0) {
            x01 x01Var = this.A0;
            if (x01Var == null || !(z2 = x01Var.b0)) {
                df dfVar = mea.L;
                if (dfVar != null) {
                    if (z) {
                        dfVar.dismiss();
                        mea.L = null;
                        return false;
                    }
                } else if (h13.g0 == null || !h13.e().E) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        if (z) {
                            SecretMediaViewer.d().c(true, false);
                            return false;
                        }
                    } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                        if (z) {
                            PhotoViewer.s0().B(true, false);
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
                    h13.e().c();
                    return false;
                }
            } else if (z && z2) {
                x01Var.a(false);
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
        u04 u04Var = this.c1;
        if (u04Var != null) {
            an.r(u04Var);
            this.c1 = null;
        }
        if (this.U) {
            return;
        }
        this.U = true;
        t5f t5fVar = this.s1;
        if (t5fVar != null) {
            t5fVar.a();
            this.s1 = null;
        }
        t5f t5fVar2 = this.t1;
        if (t5fVar2 != null) {
            t5fVar2.a();
            this.t1 = null;
        }
        ge6 ge6Var = this.v1;
        if (ge6Var == null || (hashSet = il6.n) == null) {
            return;
        }
        hashSet.remove(ge6Var);
    }

    public final void g0(Intent intent, f31 f31Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, f31Var, true, false);
    }

    @Override // uw5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        if (an.S1()) {
            boolean z = eVar instanceof zp3;
            if (z || (eVar instanceof lw6)) {
                boolean z2 = actionBarLayout != this.s0;
                if (z2 && z && !((zp3) eVar).R3()) {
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
            } else if (!(eVar instanceof rx1) || ((rx1) eVar).f8()) {
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout != actionBarLayout2) {
                    actionBarLayout2.getView().setVisibility(0);
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                            break;
                        }
                        if (mfe.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof xu6) && i == -1) {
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
            if (a41.a) {
                mk4.b("cancel lockRunnable onPasscodePause");
            }
            an.r(this.c1);
            this.c1 = null;
        }
        if (pxa.q.length() != 0) {
            pxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            u04 u04Var = new u04(this, (byte) 21);
            this.c1 = u04Var;
            if (pxa.v) {
                an.i3(u04Var, 1000L);
                if (a41.a) {
                    mk4.b("schedule app lock in 1000");
                }
            } else if (pxa.w != 0) {
                if (a41.a) {
                    mk4.b("schedule app lock in " + ((pxa.w * 1000) + 1000));
                }
                an.i3(this.c1, (pxa.w * 1000) + 1000);
            }
        } else {
            pxa.z = 0;
        }
        pxa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (a41.a) {
                mk4.b("cancel lockRunnable onPasscodeResume");
            }
            an.r(this.c1);
            this.c1 = null;
        }
        if (an.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (pxa.z != 0) {
            pxa.z = 0;
            pxa.z();
            if (a41.a) {
                mk4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override // uw5
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(true, false);
            return true;
        }
        if (!o.F() || !o.u().Z) {
            return false;
        }
        o.u().l(true, false);
        return true;
    }

    public final void j0() {
        df dfVar = this.Y0;
        if (dfVar != null) {
            try {
                dfVar.dismiss();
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

    @Override // uw5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (an.S1()) {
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
            bundle.putString("selectAlertString", qo6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", qo6.M0(2131745150, null));
        } else if (arrayList2.size() != 1) {
            bundle.putString("selectAlertString", qo6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", qo6.M0(2131745187, null));
        }
        zp3 zp3Var = new zp3(bundle);
        zp3Var.H2 = this;
        if (this.V != null || ((arrayList = this.Y) != null && !arrayList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Y;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList3.addAll(rx1.c6(this.Y, false, null));
            }
            String str2 = this.V;
            if (str2 != null) {
                arrayList3.add(new t17(0, str2, 0, true, 0, 0));
            }
            if (!arrayList3.isEmpty()) {
                if (!TextUtils.isEmpty(this.X)) {
                    ((t17) arrayList3.get(0)).a = this.X;
                }
                CharSequence charSequence = this.X;
                if (arrayList3.isEmpty()) {
                    zp3Var.I2 = null;
                } else {
                    zp3Var.I2 = arrayList3;
                    zp3Var.J2 = null;
                    zp3Var.R2 = false;
                    if (zp3Var.G1 != null) {
                        zp3Var.K2(charSequence);
                    } else {
                        zp3Var.e4 = charSequence;
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.X)) {
            CharSequence charSequence2 = this.X;
            int i = kxa.M;
            if (charSequence2 != null && charSequence2.length() != 0) {
                try {
                    matcher = an.S.matcher(charSequence2);
                } catch (Exception unused) {
                }
                if (matcher.find()) {
                    str = charSequence2.subSequence(matcher.start(), matcher.end()).toString();
                    CharSequence charSequence3 = this.X;
                    if (str == null) {
                        zp3Var.g5(charSequence3, str);
                    } else if (charSequence3 == null || charSequence3.length() == 0) {
                        zp3Var.K2 = null;
                    } else {
                        zp3Var.K2 = charSequence3;
                        zp3Var.J2 = null;
                        zp3Var.I2 = null;
                        if (zp3Var.G1 != null) {
                            zp3Var.K2(charSequence3);
                        } else {
                            zp3Var.e4 = charSequence3;
                        }
                    }
                }
            }
            str = null;
            CharSequence charSequence32 = this.X;
            if (str == null) {
            }
        }
        ((ActionBarLayout) O()).U(zp3Var, !an.S1() || (actionBarLayout = this.t0) == null ? !(this.s0.getFragmentStack().size() <= 1 || !(this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1) instanceof lw6)) : !(actionBarLayout.getFragmentStack().isEmpty() || !(this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1) instanceof lw6)), !z);
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        lvb.w();
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            pl5Var.dismiss();
        }
        y8a y8aVar = y8a.T0;
        if (y8aVar != null) {
            y8aVar.dismiss();
        }
        if (z || !an.S1()) {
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
    @Override // uw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(ActionBarLayout actionBarLayout, vw5 vw5Var) {
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        ActionBarLayout actionBarLayout4;
        int i;
        ActionBarLayout actionBarLayout5;
        ActionBarLayout actionBarLayout6;
        ActionBarLayout actionBarLayout7;
        ActionBarLayout actionBarLayout8;
        org.telegram.ui.ActionBar.e eVar = vw5Var.a;
        boolean z = vw5Var.b;
        boolean z2 = vw5Var.c;
        if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        if (an.S1()) {
            if (eVar instanceof lw6) {
                ActionBarLayout actionBarLayout9 = this.s0;
                if (actionBarLayout != actionBarLayout9) {
                    actionBarLayout9.Z();
                    yw5 O = O();
                    vw5Var.b = z;
                    vw5Var.c = z2;
                    vw5Var.d = false;
                    ((ActionBarLayout) O).R(vw5Var);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                        return false;
                    }
                    return false;
                }
                if ((!(eVar instanceof rx1) && !((rx1) eVar).f8()) || vw5Var.g || (actionBarLayout == (actionBarLayout3 = this.u0) && (actionBarLayout3.getFragmentStack().size() > 1 || !(this.u0.getLastFragment() instanceof rx1)))) {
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
                                vw5Var.c = true;
                                vw5Var.b = z;
                                vw5Var.d = false;
                                actionBarLayout11.R(vw5Var);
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
                                yw5 O2 = O();
                                vw5Var.b = this.s0.getFragmentStack().size() > 1;
                                vw5Var.c = z2;
                                vw5Var.d = false;
                                ((ActionBarLayout) O2).R(vw5Var);
                                return false;
                            }
                            yw5 O3 = O();
                            vw5Var.b = this.s0.getFragmentStack().size() > 1;
                            vw5Var.c = z2;
                            vw5Var.d = false;
                            ((ActionBarLayout) O3).R(vw5Var);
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
                            yw5 O4 = O();
                            vw5Var.c = z2;
                            vw5Var.d = false;
                            ((ActionBarLayout) O4).R(vw5Var);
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
                        if (mfe.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof xu6) || i != -1) {
                        this.w0.setBackgroundColor(2130706432);
                    } else {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    }
                    ActionBarLayout actionBarLayout15 = this.t0;
                    vw5Var.b = z;
                    vw5Var.c = z2;
                    vw5Var.d = false;
                    actionBarLayout15.R(vw5Var);
                    return false;
                }
            } else {
                if (eVar instanceof zp3) {
                    zp3 zp3Var = (zp3) eVar;
                    if (zp3Var.R3() && actionBarLayout != (actionBarLayout2 = this.s0)) {
                        actionBarLayout2.Z();
                        yw5 O5 = O();
                        vw5Var.b = z;
                        vw5Var.c = z2;
                        vw5Var.d = false;
                        ((ActionBarLayout) O5).R(vw5Var);
                        this.t0.Z();
                        this.t0.getView().setVisibility(8);
                        if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                            return false;
                        }
                        return false;
                    }
                    if (actionBarLayout == this.s0) {
                        if (zp3Var.getArguments() != null) {
                            if (zp3Var.getArguments().getInt("folderId", 0) != 1) {
                            }
                        }
                    }
                }
                if (!(eVar instanceof rx1)) {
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
                    if (eVar instanceof xu6) {
                    }
                    this.w0.setBackgroundColor(2130706432);
                    ActionBarLayout actionBarLayout152 = this.t0;
                    vw5Var.b = z;
                    vw5Var.c = z2;
                    vw5Var.d = false;
                    actionBarLayout152.R(vw5Var);
                    return false;
                }
            }
        }
        return true;
    }

    public final void l0(TL_account.Password password) {
        String str;
        xu6 xu6Var = new xu6();
        vc6 vc6Var = new vc6(this, (byte) 3);
        xu6Var.J = (byte) 3;
        xu6Var.a = 12;
        xu6Var.j0 = vc6Var;
        if (password == null || (str = password.login_email_pattern) == null) {
            u0(xu6Var);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = password.login_email_pattern.indexOf(42);
        int lastIndexOf = password.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            gqd gqdVar = new gqd();
            gqdVar.a |= 256;
            gqdVar.b = indexOf;
            int i = lastIndexOf + 1;
            gqdVar.c = i;
            valueOf.setSpan(new hqd(gqdVar, 0), indexOf, i, 0);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = valueOf;
        dfVar.X = qo6.M0(2131751124, null);
        alertDialog$Builder.j(qo6.M0(2131752491, null), new j04(this, xu6Var, (byte) 16));
        g19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num != null) {
            uyc uycVar = new uyc();
            uycVar.channel = kq7.w1(this.S).j1(-j);
            uycVar.id.add(kq7.l1(num.intValue()));
            ConnectionsManager.getInstance(this.S).sendRequest(uycVar, new RequestDelegate() { // from class: uc6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    an.h3(new jd6(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
                }
            });
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        u0(u3e.O0(this, bundle));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        rx1 rx1Var = new rx1(qz6.j(j, "user_id"));
        u0(rx1Var);
        an.i3(new c56((Object) tL_error, (Object) rx1Var, kq7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, f31 f31Var) {
        if (f31Var != null) {
            f31Var.d();
        }
        kq7 w1 = kq7.w1(i);
        h1d h1dVar = new h1d();
        h1dVar.token = str;
        ConnectionsManager.getInstance(i).sendRequest(h1dVar, new vw0(this, (Object) f31Var, (Object) w1, i, str2, (byte) 5));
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
            if (an.S1()) {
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
            if (menu != null && !this.s0.q(menu) && an.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (an.S1()) {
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

    @Override // by4, av2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        fn8 currentPeerView;
        jq2 jq2Var;
        VoIPService sharedInstance;
        if (pxa.q.length() != 0 && pxa.z != 0) {
            pxa.z = 0;
            if (a41.a) {
                mk4.b("reset lastPauseTime onActivityResult");
            }
            mfe.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                pl5 pl5Var = pl5.r5;
                if (pl5Var != null) {
                    pl5Var.C();
                }
                y8a y8aVar = y8a.T0;
                if (y8aVar != null) {
                    y8aVar.e();
                }
                an.i3(new vc6(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i >= 22336 && i <= 22399) {
            mf5 mf5Var = zvg.b;
            if (mf5Var != null && mf5Var.e == this && mf5Var.f && mf5Var.g == i) {
                mf5Var.c(i2 != -1 ? "AUTH_CANCELED" : null);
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
            Utilities.d.b(new lfe((byte) 25, lq6.f(this.S), i2 == -1));
            return;
        }
        if (i == 521) {
            yi2 yi2Var = this.w1;
            if (yi2Var != null) {
                yi2Var.a(Boolean.valueOf(i2 == -1));
                this.w1 = null;
                return;
            }
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (jq2Var = themeEditorView.m) != null) {
            jq2Var.s(i, i2, intent);
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            eVar.onActivityResultFragment(i, i2, intent);
            if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
                if (i == 0 || i == 2) {
                    currentPeerView.d0();
                    z61 z61Var = currentPeerView.m2;
                    if (z61Var != null) {
                        z61Var.s1.F0(i, intent, null);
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
                        z61 z61Var2 = currentPeerView.m2;
                        if (z61Var2 != null) {
                            z61Var2.dismiss();
                        }
                        currentPeerView.U(true);
                    }
                }
            }
        }
        if (an.S1()) {
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
            ActionBarLayout actionBarLayout3 = this.t0;
            if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
        }
        e38.e().k(e38.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // av2, android.app.Activity
    public final void onBackPressed() {
        if (e0(true)) {
            if (!an.S1()) {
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

    @Override // av2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        int j;
        an.v(this, configuration);
        this.z1.a();
        an.w3(getWindow());
        super.onConfigurationChanged(configuration);
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !an.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mu4 mu4Var = ((hv8) arrayList.get(i2)).e;
                if (mu4Var != null) {
                    boolean z = mu4Var.d;
                    if (mu4Var.k != null && !mu4Var.O) {
                        Activity activity = mu4Var.c;
                        an.v(activity, activity.getResources().getConfiguration());
                        ju4.b = null;
                        ju4.c = null;
                        if (z) {
                            mu4Var.E = 1.0f;
                            i = mu4Var.B;
                            j = mu4Var.C;
                        } else {
                            Point point = an.q;
                            mu4Var.E = (Math.min(point.x, point.y) - (mu4.n() * 2.0f)) / mu4Var.i();
                            i = (int) (mu4Var.i() * mu4Var.D);
                            ev8 ev8Var = mu4Var.b;
                            int R = ev8Var.R();
                            int q0 = ev8Var.q0();
                            float f = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
                            j = (int) (((int) (mu4.j(f) * f)) * mu4Var.D);
                        }
                        if (mu4Var.B != i || mu4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = mu4Var.g;
                            mu4Var.B = i;
                            layoutParams.width = i;
                            mu4Var.C = j;
                            layoutParams.height = j;
                            mu4Var.v();
                        }
                        z8b z8bVar = mu4Var.H;
                        z8bVar.b = mu4Var.F;
                        z8bVar.c = true;
                        z8bVar.m.i = mu4.p(r6, mu4Var.B);
                        mu4Var.H.h();
                        z8b z8bVar2 = mu4Var.I;
                        z8bVar2.b = mu4Var.G;
                        z8bVar2.c = true;
                        z8bVar2.m.i = mu4.e(r6, mu4Var.C);
                        mu4Var.I.h();
                    }
                }
            }
        }
        an.d3();
        a0();
        F();
        an.h3(new vc6(this, (byte) 6));
        i24 i24Var = i24.Q1;
        if (i24Var != null) {
            i24Var.W(configuration);
        }
        yp0 yp0Var = yp0.n1;
        if (yp0Var != null) {
            yp0Var.W(configuration);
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
                mk4.g(e, true);
            }
        }
        if (ord.o == 3) {
            ord.B(false);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:0|1|(1:3)(1:219)|4|(2:10|(2:29|30)(2:14|(2:18|(1:28))))|32|(2:33|34)|35|(1:37)|38|(1:42)|43|(1:46)|47|(4:49|50|51|(1:53))|57|(1:59)|60|(3:66|(1:68)(1:215)|(3:70|71|(23:73|74|75|85|(1:87)|88|89|90|91|(1:93)(1:167)|(1:95)|96|(1:98)|99|(1:165)|103|104|105|(2:107|(1:109))|110|(1:112)|113|(14:115|(1:117)|118|119|(4:127|(1:(1:130)(1:133))(1:134)|131|132)|(1:136)|137|138|139|(1:141)|143|(3:145|(1:147)|148)(2:151|(3:153|(1:155)|156))|149|150)(2:159|160))))|216|85|(0)|88|89|90|91|(0)(0)|(0)|96|(0)|99|(1:101)|163|165|103|104|105|(0)|110|(0)|113|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(43:0|1|(1:3)(1:219)|4|(2:10|(2:29|30)(2:14|(2:18|(1:28))))|32|33|34|35|(1:37)|38|(1:42)|43|(1:46)|47|(4:49|50|51|(1:53))|57|(1:59)|60|(3:66|(1:68)(1:215)|(3:70|71|(23:73|74|75|85|(1:87)|88|89|90|91|(1:93)(1:167)|(1:95)|96|(1:98)|99|(1:165)|103|104|105|(2:107|(1:109))|110|(1:112)|113|(14:115|(1:117)|118|119|(4:127|(1:(1:130)(1:133))(1:134)|131|132)|(1:136)|137|138|139|(1:141)|143|(3:145|(1:147)|148)(2:151|(3:153|(1:155)|156))|149|150)(2:159|160))))|216|85|(0)|88|89|90|91|(0)(0)|(0)|96|(0)|99|(1:101)|163|165|103|104|105|(0)|110|(0)|113|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x05dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x05dd, code lost:
    
        mk4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0507, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0508, code lost:
    
        mk4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r14v6, types: [android.app.AppOpsManager$OnOpChangedListener, gv8] */
    @Override // by4, av2, zu2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        long j;
        br4 br4Var;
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
        boolean z = a41.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        an.v(this, getResources().getConfiguration());
        this.S = mfe.w0;
        this.i1 = new tl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i = Build.VERSION.SDK_INT;
        tl tlVar = this.i1;
        if (i >= 33) {
            registerReceiver(tlVar, intentFilter, 2);
        } else {
            registerReceiver(tlVar, intentFilter);
        }
        if (!mfe.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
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
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, ord.v0(null, ord.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        getWindow().setFormat(-1);
        x94 x94Var = new x94(getWindow(), new ye5((byte) 22));
        this.h1 = x94Var;
        x94Var.a();
        super.onCreate(bundle);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            an.E = isInMultiWindowMode();
        }
        ord.M();
        ord.Q(this);
        if (pxa.q.length() != 0 && pxa.v) {
            pxa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = an.a;
        this.s0 = new ActionBarLayout(this, true);
        af6 af6Var = new af6(objArr2 == true ? 1 : 0, this, this);
        this.y0 = af6Var;
        af6Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new u8f(this.y0);
        rh3 c = rh3.c();
        bf6 bf6Var = new bf6(this, false);
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity != null && launchActivity != this) {
            ((c1c) c.e).c();
        }
        c.f = this;
        c.a = false;
        c.b = false;
        c1c c1cVar = (c1c) c.e;
        c1cVar.b = this;
        c1cVar.d = bf6Var;
        c1cVar.n = null;
        c1cVar.c = new f1c(this);
        ((ViewGroup) getWindow().getDecorView()).addView(c1cVar.c);
        Context context = org.telegram.messenger.a.b;
        final vp8 vp8Var = new vp8(c, (byte) 15);
        if (b4h.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() { // from class: gv8
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final void onOpChanged(String str3, String str4) {
                    if (packageName.equals(str4)) {
                        an.h3(vp8Var);
                    }
                }
            };
            b4h.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i2 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, b4h.a);
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        pud pudVar = new pud(this);
        this.q0 = pudVar;
        pudVar.setVisibility(8);
        vx3 vx3Var = new vx3(this);
        this.B0 = vx3Var;
        vx3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new ue6());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, tzg.c(-1.0f, -1));
        x61 x61Var = new x61((Context) this, (byte) 4);
        this.r0 = x61Var;
        x61Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, tzg.c(48.0f, 48));
        this.r0.setVisibility(8);
        af6 af6Var2 = this.y0;
        x01 x01Var = new x01(this);
        this.A0 = x01Var;
        af6Var2.addView(x01Var);
        af6 af6Var3 = this.y0;
        ve6 ve6Var = new ve6(this);
        ve6Var.setVisibility(8);
        this.z0 = ve6Var;
        af6Var3.addView(ve6Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new vc6(this, (byte) 9));
        this.s0.setDelegate(this);
        ord.n1(true);
        B();
        R0();
        e38 e2 = e38.e();
        int i3 = e38.t4;
        e2.k(i3, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        t5f t5fVar = this.t1;
        if (t5fVar != null) {
            t5fVar.a();
            this.t1 = null;
        }
        t5f t5fVar2 = new t5f(e38.e(), this);
        t5fVar2.b(e38.O0);
        t5fVar2.b(e38.G4);
        t5fVar2.b(e38.H4);
        t5fVar2.b(e38.w4);
        t5fVar2.b(e38.C4);
        t5fVar2.b(e38.A4);
        t5fVar2.b(i3);
        t5fVar2.b(e38.p0);
        t5fVar2.b(e38.I4);
        t5fVar2.b(e38.T4);
        t5fVar2.b(e38.Y4);
        t5fVar2.b(e38.w5);
        t5fVar2.b(e38.t5);
        t5fVar2.b(e38.V5);
        t5fVar2.b(e38.W5);
        this.t1 = t5fVar2;
        ge6 ge6Var = new ge6(this, b);
        this.v1 = ge6Var;
        il6.a(ge6Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (mfe.h(this.S).o()) {
                this.s0.b(-1, new lw6());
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
                                    rx1 rx1Var = new rx1(bundle2);
                                    long j2 = bundle.getLong("topic_id");
                                    long j3 = bundle2.getLong("chat_id");
                                    if (j2 != 0 && j3 != 0) {
                                        TLRPC.Chat O0 = kq7.w1(this.S).O0(Long.valueOf(j3));
                                        if (yg2.c0(O0) && !yg2.a(O0) && !yg2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j3);
                                            org.telegram.ui.ActionBar.e O02 = u3e.O0(this, bundle3);
                                            if (O02 instanceof u3e) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        jx4.a(rx1Var, zs7.a(-j3, j2));
                                    }
                                    if (this.s0.b(-1, rx1Var)) {
                                        rx1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                j = 0;
                                if (string.equals("group") && bundle2 != null) {
                                    ap5 ap5Var = new ap5(bundle2);
                                    if (this.s0.b(-1, ap5Var)) {
                                        ap5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                j = 0;
                                if (string.equals("channel") && bundle2 != null) {
                                    fl1 fl1Var = new fl1(bundle2);
                                    if (this.s0.b(-1, fl1Var)) {
                                        fl1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    j = 0;
                                    bundle2.putLong("user_id", mfe.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new jua(null));
                                    break;
                                }
                                break;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        mk4.g(e, true);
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
                        if (a41.a) {
                        }
                        if (!lowerCase.contains("flyme")) {
                        }
                        an.y = true;
                        View rootView = getWindow().getDecorView().getRootView();
                        ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                        ig5 ig5Var = new ig5(rootView, (byte) 2);
                        this.k0 = ig5Var;
                        viewTreeObserver.addOnGlobalLayoutListener(ig5Var);
                        MediaController.x().N0 = this;
                        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
                        boolean z2 = a41.a;
                        String valueOf = String.valueOf(mfe.h(mfe.w0).n);
                        if (mfe.h(mfe.w0).f() != null) {
                        }
                        if (ConnectionsManager.getInstance(mfe.w0).isTestBackend()) {
                        }
                        br4Var = (br4) yq4.c().b(br4.class);
                        if (br4Var == null) {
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
                    if (a41.a) {
                        mk4.b("OS name " + lowerCase + " " + lowerCase3);
                    }
                    if ((!lowerCase.contains("flyme") || lowerCase3.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                        an.y = true;
                        View rootView2 = getWindow().getDecorView().getRootView();
                        ViewTreeObserver viewTreeObserver2 = rootView2.getViewTreeObserver();
                        ig5 ig5Var2 = new ig5(rootView2, (byte) 2);
                        this.k0 = ig5Var2;
                        viewTreeObserver2.addOnGlobalLayoutListener(ig5Var2);
                    }
                    MediaController.x().N0 = this;
                    ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
                    boolean z22 = a41.a;
                    String valueOf2 = String.valueOf(mfe.h(mfe.w0).n);
                    if (mfe.h(mfe.w0).f() != null) {
                        String p = zfe.p(mfe.h(mfe.w0).f());
                        if (!TextUtils.isEmpty(p)) {
                            valueOf2 = "@" + p;
                        }
                    }
                    if (ConnectionsManager.getInstance(mfe.w0).isTestBackend()) {
                        valueOf2 = valueOf2.concat(" [TEST SERVER]");
                    }
                    br4Var = (br4) yq4.c().b(br4.class);
                    if (br4Var == null) {
                        throw new NullPointerException("FirebaseCrashlytics component is not present.");
                    }
                    yf1 yf1Var = br4Var.a;
                    ((y43) ((ta7) yf1Var.n).b).a(new sz2((Object) yf1Var, (Object) valueOf2, (byte) 6));
                    br4Var.b("version", "public");
                    br4Var.b("model", Build.MODEL);
                    br4Var.b("manufacturer", Build.MANUFACTURER);
                    if (Build.VERSION.SDK_INT >= 31) {
                        str = Build.SOC_MODEL;
                        br4Var.b("soc_model", str);
                        str2 = Build.SOC_MANUFACTURER;
                        br4Var.b("soc_manufacturer", str2);
                    }
                    br4Var.b("device", Build.DEVICE);
                    br4Var.b("product", Build.PRODUCT);
                    br4Var.b("hardware", Build.HARDWARE);
                    br4Var.b("user", Build.USER);
                    br4Var.a();
                    dug.b(true);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - w6h.a.getLong("last_checked", j42) >= 86400000 && w6h.a.getInt("dismissed_count", 0) < 3) {
                        Pattern pattern = dl.a;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        alertDialog$Builder.a.V = qo6.M0(2131754236, null);
                        alertDialog$Builder.a.X = an.X2(qo6.M0(e3h.a() ? i4 >= 31 ? 2131754234 : 2131754233 : 2131754235, null));
                        int i5 = ord.F5;
                        alertDialog$Builder.l(R.raw.permission_request_apk, 72, ord.v0(null, i5, false), null);
                        alertDialog$Builder.m(i5, null);
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new lf(this, objArr == true ? 1 : 0));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
                        alertDialog$Builder.a.show();
                        w6h.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
                    }
                    if (i4 >= 31) {
                        getWindow().getDecorView().addOnAttachStateChangeListener(new we6(this));
                    }
                    q51.a(this.y0, new d10((byte) 8));
                    getWindow().getDecorView().setSystemUiVisibility(1792);
                    Window window = getWindow();
                    try {
                        an.T(window);
                        if (i4 >= 28) {
                            window.setNavigationBarDividerColor(0);
                        }
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                    BackupAgent.a();
                    mv9.h0(false);
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 34) {
                        if (this.m1 == null) {
                            this.m1 = new xe6(this);
                        }
                        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
                    } else if (i6 >= 33) {
                        if (this.n1 == null) {
                            this.n1 = new ye6(this);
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
        if (a41.a) {
        }
        if (!lowerCase.contains("flyme")) {
        }
        an.y = true;
        View rootView22 = getWindow().getDecorView().getRootView();
        ViewTreeObserver viewTreeObserver22 = rootView22.getViewTreeObserver();
        ig5 ig5Var22 = new ig5(rootView22, (byte) 2);
        this.k0 = ig5Var22;
        viewTreeObserver22.addOnGlobalLayoutListener(ig5Var22);
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        boolean z222 = a41.a;
        String valueOf22 = String.valueOf(mfe.h(mfe.w0).n);
        if (mfe.h(mfe.w0).f() != null) {
        }
        if (ConnectionsManager.getInstance(mfe.w0).isTestBackend()) {
        }
        br4Var = (br4) yq4.c().b(br4.class);
        if (br4Var == null) {
        }
    }

    @Override // by4, android.app.Activity
    public final void onDestroy() {
        n05 n05Var;
        ArrayList arrayList;
        af6 af6Var;
        mf5 mf5Var = zvg.b;
        if (mf5Var != null && mf5Var.e == this) {
            mf5Var.c("AUTH_CANCELED");
            zvg.b.e();
        }
        rh3 c = rh3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((hv8) arrayList2.get(size)).b();
            }
            ((c1c) c.e).c();
            c.f = null;
            ((ArrayList) c.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        tl tlVar = this.i1;
        if (tlVar != null) {
            unregisterReceiver(tlVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.p9 != null) {
                PhotoViewer.p9.L();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.s0().L();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                bf6 bf6Var = d.n1;
                if (bf6Var != null) {
                    bf6Var.a();
                    d.n1 = null;
                }
                e38.f(d.a).n(d, e38.v);
                e38.f(d.a).n(d, e38.n0);
                e38.f(d.a).n(d, e38.k0);
                d.s = false;
                d.P = null;
                qz5 qz5Var = d.k0;
                if (qz5Var != null) {
                    qz5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (af6Var = d.d) != null) {
                    try {
                        if (af6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (h13.g0 != null) {
                h13 e2 = h13.e();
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
                        mk4.g(e3, true);
                    }
                    h13.g0 = null;
                    e38.e().k(e38.m1, 8);
                }
            }
            pl5 pl5Var = pl5.r5;
            if (pl5Var != null) {
                pl5Var.C();
            }
            y8a y8aVar = y8a.T0;
            if (y8aVar != null) {
                y8aVar.e();
            }
            int i2 = ord.a;
            i24 i24Var = i24.Q1;
            if (i24Var != null) {
                i24Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            au4 au4Var = nug.a;
            if (au4Var != null) {
                au4Var.e.edit().putFloat("x", (float) au4Var.c.m.i).putFloat("y", (float) au4Var.d.m.i).commit();
            }
            nug.a = null;
            SparseArray sparseArray = pn.r;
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
                mk4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            mk4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        q51.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        x94 x94Var = this.h1;
        if (x94Var != null) {
            x94Var.h();
        }
        if (i3 < 24 || (n05Var = this.l1) == null) {
            return;
        }
        n05Var.b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !pxa.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (o.F() && o.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (!an.S1()) {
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
            if (an.S1()) {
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

    @Override // av2, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        an.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override // av2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override // by4, android.app.Activity
    public final void onPause() {
        VoIPService sharedInstance;
        mu4 mu4Var;
        iv8 iv8Var;
        super.onPause();
        M1 = false;
        v7f.q(true);
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            c1c c1cVar = (c1c) c.e;
            LaunchActivity launchActivity = c1cVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && c1cVar.f == null && c1cVar.e != null && an.J1(launchActivity)) {
                c1cVar.i(c1cVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                hv8 hv8Var = (hv8) arrayList.get(i);
                if (hv8Var.c == 1 && (mu4Var = hv8Var.e) != null && !mu4Var.h && (iv8Var = mu4Var.m) != null && mu4Var.o != null && iv8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = mu4Var.m.getBitmap();
                        if (bitmap != null) {
                            mu4Var.o.setImageBitmap(bitmap);
                            mu4Var.o.setVisibility(0);
                            mu4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                }
            }
        }
        e38.e().k(e38.l1, Integer.valueOf(TLObject.FLAG_12));
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new wy0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (an.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        xf8 xf8Var = this.C0;
        if (xf8Var != null) {
            xf8Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((vf8) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.B(false, false);
            } else {
                rle rleVar = s0.J2;
                if (rleVar != null && s0.c3) {
                    rleVar.r0(an.J1(s0.H));
                }
            }
        }
        lvb lvbVar = lvb.K2;
        if (lvbVar != null) {
            lvbVar.u(false);
            cvb cvbVar = lvbVar.g1;
            if (cvbVar != null) {
                cvbVar.f.u();
            }
            bvb bvbVar = lvbVar.b1;
            if (bvbVar != null) {
                bvbVar.x(0, true);
            }
        }
        sre.a(this);
        yqe yqeVar = yqe.p1;
        if (yqeVar != null) {
            boolean isInteractive = ((PowerManager) yqeVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(yqeVar.b);
            boolean z = canDrawOverlays || b4h.a(yqeVar.b);
            if (yqeVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = yqe.p1.x0.getMeasuredHeight();
                yqe yqeVar2 = yqe.p1;
                sre.f(yqeVar2.b, yqeVar2.a, yqeVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = yqe.p1.u0;
                if (windowInsets != null) {
                    sre.Z = windowInsets.getSystemWindowInsetTop();
                    yqe.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (yqeVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (sre.d() != null) {
                sre.d().e();
            }
        } else if (sre.d() != null) {
            sre.d().e();
        }
        HashMap hashMap = q8b.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                p8b p8bVar = ((q8b) it.next()).f;
                if (p8bVar != null) {
                    p8bVar.b = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r7.f != null) goto L10;
     */
    @Override // av2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        hv8 hv8Var;
        View view;
        hv8 hv8Var2;
        super.onPictureInPictureModeChanged(z, configuration);
        c1c c1cVar = (c1c) rh3.c().e;
        if (c1cVar.f == null) {
            if (z && (hv8Var2 = c1cVar.e) != null) {
                c1cVar.i(hv8Var2);
            }
        }
        if (z) {
            rh3.e("system: complete enter");
            c1cVar.i = true;
            if (c1cVar.o && (hv8Var = c1cVar.f) != null && (view = c1cVar.h) != null) {
                hv8Var.a.I(view);
            }
            if (c1cVar.o) {
                c1cVar.o = false;
                hv8 hv8Var3 = c1cVar.f;
                if (hv8Var3 != null && Build.VERSION.SDK_INT >= 26) {
                    c1cVar.a(hv8Var3);
                }
            }
            bf6 bf6Var = c1cVar.d;
            if (bf6Var != null) {
                bf6Var.b(true);
            }
            View view2 = c1cVar.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            f1c f1cVar = c1cVar.c;
            if (f1cVar != null) {
                f1cVar.requestLayout();
            }
        } else if (c1cVar.a.a) {
            c1cVar.d();
        } else {
            rh3.e("system: closed by the user");
            c1cVar.i = false;
            c1cVar.o = false;
            bf6 bf6Var2 = c1cVar.d;
            if (bf6Var2 != null) {
                bf6Var2.b(false);
            }
            hv8 hv8Var4 = c1cVar.f;
            if (hv8Var4 != null) {
                hv8Var4.b();
            }
        }
        if (z || this.x1) {
            return;
        }
        if (PhotoViewer.p9 != null) {
            PhotoViewer.p9.L();
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.s0().B(false, false);
        }
    }

    @Override // android.app.Activity
    public final boolean onPictureInPictureRequested() {
        ((c1c) rh3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((c1c) rh3.c().e).f(pictureInPictureUiState);
    }

    @Override // by4, av2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        z = false;
        byte b = 1;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                c4b n = c4b.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z = true;
                }
                Utilities.d.b(new vc8((byte) 11, (Object) n, z));
                this.q1 = -1;
                return;
            }
            return;
        }
        if (v(i, strArr, iArr)) {
            org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
            if (this.s0.getFragmentStack().size() != 0) {
                this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            if (an.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            yqe.h(iArr, i);
            lvb lvbVar = lvb.K2;
            if (lvbVar != null) {
                ua3 ua3Var = lvbVar.a;
                Activity activity = lvbVar.b;
                boolean z2 = iArr != null && iArr.length == 1 && iArr[0] == 0;
                if (i == 111) {
                    lvbVar.w2 = !z2;
                    if (z2 && lvbVar.j0 == 0) {
                        lvbVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            lvbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new utb(lvbVar, z ? (byte) 1 : (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z2) {
                        MediaController.M();
                        lvbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ua3Var, activity);
                        int i3 = ord.F5;
                        alertDialog$Builder.l(R.raw.permission_request_folder, 72, ord.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746864, null));
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new aub(lvbVar, b));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ua3Var, activity);
                        int i4 = ord.F5;
                        alertDialog$Builder2.l(R.raw.permission_request_camera, 72, ord.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = an.X2(qo6.M0(2131746874, null));
                        alertDialog$Builder2.j(qo6.M0(2131746865, null), new aub(lvbVar, (byte) 3));
                        alertDialog$Builder2.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (z2) {
                        f53 f53Var = lvbVar.C2;
                        if (f53Var != null) {
                            f53Var.run();
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ua3Var, activity);
                        int i5 = ord.F5;
                        alertDialog$Builder3.l(R.raw.permission_request_folder, 72, ord.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = an.X2(qo6.M0(2131746878, null));
                        alertDialog$Builder3.j(qo6.M0(2131746865, null), new aub(lvbVar, (byte) 6));
                        alertDialog$Builder3.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    }
                    lvbVar.C2 = null;
                }
            }
            e38.e().k(e38.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                e38.e().k(e38.x5, Integer.valueOf(i6));
            }
            e38.e().k(e38.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override // by4, android.app.Activity
    public final void onResume() {
        xr9 xr9Var;
        LaunchActivity launchActivity;
        super.onResume();
        byte b = 0;
        v7f.q(false);
        M1 = true;
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            c1c c1cVar = (c1c) c.e;
            if (c1cVar.f != null && (launchActivity = c1cVar.b) != null && !an.J1(launchActivity)) {
                c1cVar.d();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                hv8 hv8Var = (hv8) arrayList.get(i);
                mu4 mu4Var = hv8Var.e;
                if (mu4Var != null && hv8Var.c == 1 && mu4Var.i && !mu4Var.O) {
                    if ((!mu4Var.d && mu4Var.b.y() && Settings.canDrawOverlays(mu4Var.c)) != mu4Var.h) {
                        mu4Var.m();
                        mu4Var.a();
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
        if (ord.o == 3) {
            ord.B(false);
        }
        lq6[] lq6VarArr = lq6.S;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (mfe.h(i3).o() && !lq6.f(i3).M.isEmpty()) {
                lq6.q();
                break;
            }
            i3++;
        }
        J(true);
        e38.e().k(e38.m1, Integer.valueOf(TLObject.FLAG_12));
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        kq7.w1(this.S).o5(null);
        J0();
        Utilities.d.b(new xt3((byte) 19));
        D(0);
        s35 s35Var = s35.n;
        if (s35Var != null) {
            i11 i11Var = s35Var.l;
            if (s35Var.e) {
                an.r(s35Var.k);
                int i4 = (s35Var.i || i11Var.a >= 0) ? 1 : 0;
                i11Var.a = -1L;
                s35Var.i = false;
                s35Var.d(i4, 0);
            }
        }
        i0();
        xf8 xf8Var = this.C0;
        if (xf8Var == null || xf8Var.b.getVisibility() != 0) {
            this.s0.N();
            if (an.S1()) {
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
            if (an.S1()) {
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
                ((vf8) obj2).l();
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            ut8 ut8Var = s0.i0;
            if (ut8Var != null) {
                ut8Var.invalidate();
                an.i3(new xr7((Object) s0, (int) b, (byte) 9), 100L);
            }
            rle rleVar = s0.J2;
            if (rleVar != null) {
                rleVar.o0(rleVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            bt8 bt8Var = s0.P1;
            if (bt8Var != null && (xr9Var = bt8Var.A0.d) != null) {
                xr9Var.postRunnable(xr9Var.x);
            }
        }
        lvb lvbVar = lvb.K2;
        if (lvbVar != null) {
            lvbVar.P();
        }
        G();
        if (mfe.h(mfe.w0).d0 != null) {
            int i6 = mfe.w0;
            N0(i6, mfe.h(i6).d0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = pxa.f1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = mfe.w0;
                if (this.F0 == null) {
                    pn0 pn0Var = new pn0(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = ord.X5;
                    pn0Var.x = new GradientDrawable(orientation, new int[]{ord.v0(null, i8, false), 0});
                    pn0Var.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ord.v0(null, i8, false), 0});
                    qsd.h(i8, null, pn0Var);
                    int i9 = (int) (an.m / an.p);
                    FrameLayout frameLayout = new FrameLayout(this);
                    pn0Var.addView(frameLayout, new FrameLayout.LayoutParams(-1, an.M(176.0f) + an.m));
                    tj9 tj9Var = new tj9(this);
                    tj9Var.f(R.raw.qr_code_logo, e38.s1, e38.s1, null);
                    tj9Var.d();
                    tj9Var.getAnimatedDrawable().G(1);
                    tj9Var.setScaleType(ImageView.ScaleType.CENTER);
                    tj9Var.setPadding(0, 0, 0, an.M(14.0f));
                    frameLayout.addView(tj9Var, tzg.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    tj9Var.setOnClickListener(new on0(pn0Var));
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    pn0Var.f = scrollView;
                    an.z3(scrollView, ord.v0(null, ord.m8, false));
                    scrollView.setPadding(0, an.M(16.0f), 0, an.M(16.0f));
                    scrollView.setClipToPadding(false);
                    pn0Var.addView(scrollView, tzg.d(-1, -1.0f, 51, 27.0f, i9 + e38.H2, 27.0f, 130.0f));
                    scrollView.addView(frameLayout2);
                    TextView textView = new TextView(this);
                    int i10 = ord.A6;
                    qsd.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(an.o());
                    textView.setText(qo6.M0(2131743265, null));
                    frameLayout2.addView(textView, tzg.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    pn0Var.a = textView2;
                    qsd.X(textView2, i10, null);
                    qsd.G(textView2, ord.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new wm(b));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(an.M(2.0f), 1.0f);
                    frameLayout2.addView(textView2, tzg.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    me meVar = new me(this, b2);
                    pn0Var.d = meVar;
                    meVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    meVar.setBackgroundDrawable(grd.f(ord.xi, 4.0f));
                    meVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    pn0Var.addView(meVar, tzg.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    meVar.setOnClickListener(new on0(pn0Var, this));
                    TextView textView3 = new TextView(this);
                    pn0Var.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(an.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    meVar.addView(textView3, tzg.e(-2, -2, 17));
                    me meVar2 = new me((byte) 4, (Context) this, (Object) pn0Var);
                    pn0Var.c = meVar2;
                    meVar2.setWillNotDraw(false);
                    meVar2.setAlpha(0.0f);
                    meVar2.setScaleX(0.1f);
                    meVar2.setScaleY(0.1f);
                    meVar2.setVisibility(4);
                    vj9 vj9Var = new vj9(meVar2);
                    pn0Var.e = vj9Var;
                    vj9Var.d(null, true, false);
                    vj9Var.o = -1;
                    meVar.addView(meVar2, tzg.e(36, 36, 17));
                    this.F0 = pn0Var;
                    this.B0.addView(pn0Var, tzg.c(-1.0f, -1));
                }
                pn0 pn0Var2 = this.F0;
                pn0Var2.w = 0;
                pn0Var2.n = tL_help_appUpdate;
                pn0Var2.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    pn0Var2.r = hk4.t(null, document);
                }
                if (pn0Var2.getVisibility() != 0) {
                    pn0Var2.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                vh7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                pn0Var2.a.setText(spannableStringBuilder);
                boolean z = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = pn0Var2.b;
                if (z) {
                    textView4.setText(qo6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", an.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(qo6.M0(2131743271, null));
                }
                e38.f(pn0Var2.s).b(pn0Var2, e38.a2);
                e38.f(pn0Var2.s).b(pn0Var2, e38.b2);
                e38.f(pn0Var2.s).b(pn0Var2, e38.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        sre.a(this);
        yqe yqeVar = yqe.p1;
        if (yqeVar != null) {
            if (sre.d() != null) {
                sre.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                yqeVar.y();
            } else if (VoIPService.getSharedState() == null) {
                yqeVar.x0.b();
            }
            yqeVar.M0 = ((KeyguardManager) yqeVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (sre.d() != null) {
                sre.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (sre.d() != null) {
            sre.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = q8b.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                p8b p8bVar = ((q8b) it.next()).f;
                if (p8bVar != null) {
                    p8bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        xu xuVar = P1;
        if (xuVar != null) {
            xuVar.run();
            P1 = null;
        }
        kq7 w1 = kq7.w1(this.S);
        if (w1.A3.contains("SETUP_LOGIN_EMAIL") || w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            Utilities.d.b(new xn7(kq7.w1(this.S), (byte) 10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #0 {Exception -> 0x012f, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:9:0x0018, B:11:0x00a1, B:15:0x00af, B:17:0x00be, B:19:0x00c2, B:20:0x012b, B:24:0x00cc, B:27:0x00d2, B:28:0x00db, B:30:0x00df, B:31:0x00e5, B:33:0x00e9, B:35:0x00f2, B:36:0x00f8, B:39:0x0102, B:40:0x010b, B:43:0x0111, B:45:0x0119, B:46:0x0122, B:48:0x0126, B:50:0x0030, B:52:0x0034, B:54:0x003e, B:55:0x0056, B:57:0x0062, B:59:0x007a, B:61:0x0086), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // av2, zu2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSaveInstanceState(Bundle bundle) {
        org.telegram.ui.ActionBar.e eVar;
        try {
            super.onSaveInstanceState(bundle);
            if (an.S1()) {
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
                    if ((eVar instanceof rx1) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "chat");
                        rx1 rx1Var = (rx1) eVar;
                        if (rx1Var.B4 && rx1Var.k4 == 0) {
                            bundle.putLong("topic_id", rx1Var.c());
                        }
                    } else if ((eVar instanceof ap5) && arguments != null) {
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
                    } else if ((eVar instanceof fl1) && arguments != null && arguments.getInt("step") == 0) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "channel");
                    } else if (eVar instanceof jua) {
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
            mk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r1 != null) goto L31;
     */
    @Override // by4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        mu4 mu4Var;
        iv8 iv8Var;
        super.onStart();
        this.x1 = true;
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = true;
            for (int i = 0; i < arrayList.size(); i++) {
                hv8 hv8Var = (hv8) arrayList.get(i);
                if (hv8Var.c == 1 && (mu4Var = hv8Var.e) != null && !mu4Var.h && (iv8Var = mu4Var.m) != null) {
                    iv8Var.post(new en4(mu4Var, iv8Var, (byte) 15));
                }
            }
        }
        WeakReference weakReference = g31.e;
        Activity activity = weakReference == null ? null : (Activity) weakReference.get();
        if (activity != null && activity != this) {
            g31.z(activity);
        }
        if (g31.b == null) {
            g31.e = new WeakReference(this);
            try {
                if (TextUtils.isEmpty(g31.d)) {
                    String a = dpg.a(this);
                    g31.d = a;
                }
                e31 e31Var = new e31();
                fra fraVar = new fra();
                fraVar.b = new WeakReference(e31Var);
                g31.c = fraVar;
                String str = g31.d;
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(str)) {
                    intent.setPackage(str);
                }
                if (!bindService(intent, fraVar, 33)) {
                    g31.c = null;
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        org.telegram.messenger.a.y = false;
        wm5.k(this);
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            pl5Var.j1();
        }
        y8a y8aVar = y8a.T0;
        if (y8aVar != null) {
            y8aVar.L0 = false;
            y8aVar.v();
        }
    }

    @Override // by4, android.app.Activity
    public final void onStop() {
        mu4 mu4Var;
        super.onStop();
        mf5 mf5Var = zvg.b;
        if (mf5Var != null && mf5Var.e == this && Build.VERSION.SDK_INT < 30) {
            mf5 mf5Var2 = zvg.b;
            if (!mf5Var2.f) {
                mf5Var2.c("AUTH_CANCELED");
                zvg.b.e();
            }
        }
        this.x1 = false;
        rh3 c = rh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((c1c) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                hv8 hv8Var = (hv8) arrayList.get(i);
                byte b = hv8Var.c;
                ev8 ev8Var = hv8Var.a;
                if (b == 1 && (mu4Var = hv8Var.e) != null && !mu4Var.h && ev8Var.E0()) {
                    ev8Var.b();
                    hv8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        g31.z(this);
        org.telegram.messenger.a.y = true;
        wm5.k(this);
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            pl5Var.i1();
        }
        y8a y8aVar = y8a.T0;
        if (y8aVar != null) {
            y8aVar.L0 = true;
            y8aVar.v();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        ((c1c) rh3.c().e).g();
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
                ((org.telegram.ui.ActionBar.e) xr1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, f31 f31Var) {
        if (f31Var != null) {
            f31Var.d();
        }
        kq7 w1 = kq7.w1(i);
        w1.e2().a(str, null, new he6((byte) 0, i, this, w1, f31Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        vpb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i >= jArr2.length) {
                z2 = true;
                break;
            }
            TLRPC.User b2 = kq7.w1(this.S).b2(Long.valueOf(jArr2[i]));
            if (b2 != null && !b2.stories_hidden) {
                z2 = false;
                break;
            }
            i++;
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            npb S1 = kq7.w1(this.S).S1();
            ArrayList arrayList = new ArrayList(z2 ? S1.h : S1.g);
            boolean z3 = z2;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    TLRPC.User b22 = kq7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = kuf.f(i4, 1, jArr2[i4], arrayList3);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = kuf.f(i4, 1, jArr2[i4], arrayList2);
                }
            }
            if (!arrayList3.isEmpty() && z) {
                kq7 w1 = kq7.w1(this.S);
                int[] iArr = {arrayList3.size()};
                c56 c56Var = new c56((Object) this, (Object) iArr, (Object) jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    long longValue = ((Long) arrayList3.get(i5)).longValue();
                    nid nidVar = new nid();
                    TLRPC.InputPeer n1 = w1.n1(longValue);
                    nidVar.peer = n1;
                    if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(nidVar, new zl7((Object) w1, longValue, (Object) c56Var, (byte) 3));
                    }
                }
                return;
            }
            long e = mfe.h(this.S).e();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer);
                if (n != e && !arrayList2.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (R instanceof zp3) {
                try {
                    a = vpb.a(((zp3) R).I0.h);
                } catch (Exception unused) {
                }
                vpb vpbVar = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, vpbVar, false);
            }
            a = null;
            vpb vpbVar2 = a;
            R.getOrCreateStoryViewer().z();
            R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, vpbVar2, false);
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        fpb fpbVar;
        fpb z2;
        vh7 f;
        vh7 f2;
        TL_stories.StoryItem storyItem2;
        npb S1 = kq7.w1(this.S).S1();
        TL_stories.PeerStories x = S1.x(j);
        vpb vpbVar = null;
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
                    if (R instanceof zp3) {
                        try {
                            vpbVar = vpb.a(((zp3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    vpb vpbVar2 = vpbVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, vpbVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            fpb z3 = S1.z(0, -1, j, true);
            if (z3 == null || (f2 = z3.f(i)) == null) {
                z3 = null;
            } else {
                storyItem = f2.l;
            }
            if (storyItem != null || (z2 = S1.z(1, -1, j, true)) == null || (f = z2.f(i)) == null) {
                fpbVar = z3;
            } else {
                storyItem = f.l;
                fpbVar = z2;
            }
            if (storyItem != null && fpbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof zp3) {
                    try {
                        vpbVar = vpb.a(((zp3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                vpb vpbVar3 = vpbVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, fpbVar, null, vpbVar3, false);
                return;
            }
        }
        qid qidVar = new qid();
        qidVar.peer = kq7.w1(this.S).n1(j);
        qidVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(qidVar, new fe6(this, i, j, z));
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
    @Override // tp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(zp3 zp3Var, ArrayList arrayList, final CharSequence charSequence, boolean z, boolean z2, int i, final int i2, u3e u3eVar) {
        rx1 rx1Var;
        final rx1 rx1Var2;
        CharSequence charSequence2;
        boolean z3;
        vh7 vh7Var;
        rx1 rx1Var3;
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
        final int currentAccount = zp3Var != null ? zp3Var.getCurrentAccount() : launchActivity4.S;
        Uri uri = launchActivity4.b0;
        boolean z10 = true;
        boolean z11 = false;
        if (uri != null) {
            ArrayList arrayList6 = launchActivity4.a0 != null ? new ArrayList(launchActivity4.a0) : null;
            df dfVar = new df(3, null, launchActivity4);
            wpa.B(currentAccount).P(((zs7) arrayList5.get(0)).a, launchActivity4.b0, launchActivity4.a0, new ae6(launchActivity4, currentAccount, zp3Var, z, arrayList6, uri, dfVar));
            try {
                dfVar.r(300L);
            } catch (Exception unused) {
            }
            launchActivity3 = launchActivity4;
            r10 = 0;
        } else {
            zp3 zp3Var2 = zp3Var;
            final boolean z12 = zp3Var2 == null || zp3Var2.O2 || z2;
            int i7 = i != 0 ? i : zp3Var2 == null ? 0 : zp3Var2.P2;
            boolean z13 = zp3Var2 != null && zp3Var2.R2;
            if (arrayList5.size() <= 1) {
                long j3 = ((zs7) arrayList5.get(0)).a;
                Bundle m = sw2.m("scrollToTopOnResume", true);
                if (!an.S1()) {
                    e38.f(currentAccount).k(e38.s, new Object[0]);
                }
                if (dm3.B(j3)) {
                    m.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (dm3.D(j3)) {
                    m.putLong("user_id", j3);
                } else {
                    m.putLong("chat_id", -j3);
                }
                if (kq7.w1(currentAccount).C(m, zp3Var2, null, null)) {
                    rx1 rx1Var4 = new rx1(m);
                    jx4.a(rx1Var4, (zs7) arrayList5.get(0));
                    rx1Var = rx1Var4;
                }
                return false;
            }
            rx1Var = null;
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
                if (dl.h(launchActivity4, launchActivity4.S, ((zs7) arrayList5.get(i8)).a, size2 > 1)) {
                    return false;
                }
            }
            if (u3eVar != null) {
                u3eVar.removeSelfFromStack();
            }
            ArrayList arrayList11 = launchActivity4.e0;
            if (arrayList11 != null && arrayList11.size() == 1) {
                ArrayList arrayList12 = launchActivity4.h0;
                if (!arrayList12.isEmpty()) {
                    io8 io8Var = new io8((org.telegram.ui.ActionBar.e) w50.g(1, arrayList12), null, null, launchActivity4.f0, null, null, null, null, null);
                    rx1Var2 = rx1Var;
                    final int i9 = i7;
                    io8Var.D1 = new x52() { // from class: be6
                        @Override // x52
                        public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z14, int i10, long j4) {
                            vh7 vh7Var2;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message2;
                            String str2 = LaunchActivity.I1;
                            rx1 rx1Var5 = rx1Var2;
                            if (rx1Var5 != null) {
                                ((ActionBarLayout) LaunchActivity.this.O()).U(rx1Var5, true, false);
                            }
                            k5 a = k5.a(mfe.w0);
                            int i11 = a.a;
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList13 = arrayList5;
                                if (i12 >= arrayList13.size()) {
                                    return;
                                }
                                long j5 = ((zs7) arrayList13.get(i12)).a;
                                long j6 = ((zs7) arrayList13.get(i12)).b;
                                if (j6 == 0 || (g = kq7.w1(i11).m4.g(-j5, j6)) == null || (message2 = g.topicStartMessage) == null) {
                                    vh7Var2 = null;
                                } else {
                                    vh7Var2 = new vh7(i11, message2, false, false);
                                    vh7Var2.p = true;
                                }
                                vh7 vh7Var3 = vh7Var2;
                                int i13 = i9;
                                int i14 = i10 != 0 ? i10 : i13;
                                int i15 = i2;
                                upa g2 = upa.g(tL_userContact_old2, j5, vh7Var3, vh7Var3, null, null, z14, i14, i15);
                                CharSequence charSequence11 = charSequence;
                                if (TextUtils.isEmpty(charSequence11)) {
                                    g2.Q = 0L;
                                }
                                g2.L = false;
                                wpa.B(currentAccount).q0(g2);
                                if (!TextUtils.isEmpty(charSequence11)) {
                                    wpa.Z(a, charSequence11, j5, 0L, z12, i10 != 0 ? i10 : i13, i15);
                                }
                                i12++;
                            }
                        }

                        @Override // x52
                        public final void a(ArrayList arrayList13, String str2, boolean z14, int i10, long j4, boolean z15) {
                        }
                    };
                    ((org.telegram.ui.ActionBar.e) w50.g(1, arrayList12)).showDialog(io8Var);
                    launchActivity3 = launchActivity4;
                    rx1 rx1Var5 = rx1Var2;
                    if (zp3Var != null && rx1Var5 == null && !z10) {
                        zp3Var.finishFragment();
                    }
                    r10 = 0;
                }
            }
            rx1Var2 = rx1Var;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence2 = charSequence;
            } else {
                launchActivity4.X = charSequence;
                charSequence2 = null;
            }
            Object[] objArr = zp3Var2 != null && zp3Var2.G3();
            if (objArr != false) {
                ArrayList arrayList13 = zp3Var2.I2;
                ArrayList arrayList14 = new ArrayList();
                if (arrayList13 != null) {
                    int size3 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList13.get(i10);
                        i10++;
                        t17 t17Var = (t17) obj;
                        vpa vpaVar = new vpa();
                        boolean z14 = t17Var.b;
                        if (z14 || (str = t17Var.h) == null) {
                            String str2 = t17Var.I;
                            if (str2 != null) {
                                vpaVar.c = str2;
                            }
                        } else {
                            vpaVar.c = str;
                        }
                        vpaVar.e = t17Var.c;
                        vpaVar.f = t17Var.g;
                        vpaVar.o = z14;
                        vpaVar.p = t17Var.d();
                        vpaVar.q = t17Var.i();
                        boolean z15 = z11;
                        vpaVar.z = t17Var.m;
                        vpaVar.A = t17Var.P;
                        CharSequence charSequence11 = t17Var.a;
                        vpaVar.d = charSequence11 != null ? charSequence11.toString() : null;
                        vpaVar.i = t17Var.n;
                        vpaVar.j = t17Var.r;
                        vpaVar.h = t17Var.x;
                        vpaVar.k = t17Var.s;
                        vpaVar.r = t17Var.L;
                        vpaVar.x = t17Var.c();
                        arrayList14.add(vpaVar);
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
                    ArrayList Z = q57.e0(launchActivity4.S).Z(charSequenceArr, z16, true);
                    CharSequence charSequence13 = charSequenceArr[z16 ? 1 : 0];
                    String charSequence14 = charSequence13 == null ? null : charSequence13.toString();
                    for (int i11 = 0; i11 < launchActivity4.Y.size(); i11++) {
                        vpa vpaVar2 = (vpa) launchActivity4.Y.get(i11);
                        if (i11 == 0) {
                            vpaVar2.d = charSequence14;
                            vpaVar2.i = Z;
                        } else {
                            vpaVar2.d = null;
                            vpaVar2.i = null;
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
                long j4 = ((zs7) arrayList5.get(i12)).a;
                long j5 = ((zs7) arrayList5.get(i12)).b;
                k5 a = k5.a(mfe.w0);
                int i13 = a.a;
                if (j5 != 0) {
                    z3 = z17;
                    TLRPC.TL_forumTopic g = kq7.w1(i13).m4.g(-j4, j5);
                    if (g != null && (message = g.topicStartMessage) != null) {
                        vh7 vh7Var2 = new vh7(i13, message, false, false);
                        vh7Var2.p = true;
                        vh7Var = vh7Var2;
                        if (rx1Var2 == null) {
                            ((ActionBarLayout) launchActivity4.O()).U(rx1Var2, zp3Var2 != null, zp3Var2 == null || launchActivity4.V != null || ((arrayList4 = launchActivity4.Y) != null && arrayList4.size() > 0));
                            boolean z18 = zp3Var2 != null;
                            String str3 = launchActivity4.V;
                            if (str3 == null || j5 != 0 || objArr == true) {
                                ArrayList arrayList15 = launchActivity4.Y;
                                if (arrayList15 == null || arrayList15.size() <= 0 || j5 != 0 || objArr == true) {
                                    boolean z19 = z13;
                                    z3 = z18;
                                    CharSequence charSequence16 = charSequence15;
                                    i3 = i13;
                                    rx1Var3 = rx1Var2;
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
                                        wpa.V(k5Var, arrayList16, arrayList16, null, charSequence8, null, j2, vh7Var, vh7Var, z12, i7);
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
                                                ((vpa) launchActivity4.Y.get(0)).i = q57.e0(launchActivity4.S).Z(charSequenceArr2, false, true);
                                                ((vpa) launchActivity4.Y.get(0)).d = charSequenceArr2[0].toString();
                                                launchActivity4.X = null;
                                            }
                                            ArrayList arrayList18 = launchActivity4.Y;
                                            int i14 = i7;
                                            vh7 vh7Var3 = vh7Var;
                                            wpa.W(k5Var, arrayList18, j2, vh7Var3, vh7Var, null, null, z19, arrayList18.size() > 1, null, null, z12, i14, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                            j2 = j2;
                                            z13 = z19;
                                            i7 = i14;
                                            vh7Var = vh7Var3;
                                        }
                                        charSequence15 = charSequence16;
                                    }
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    ArrayList arrayList19 = launchActivity4.Y;
                                    CharSequence charSequence20 = (charSequence2 == null || charSequence2.length() == 0) ? launchActivity4.X : charSequence2;
                                    boolean z20 = z13;
                                    ArrayList c6 = rx1.c6(arrayList19, rx1Var2.B(), charSequence20);
                                    if (c6.isEmpty()) {
                                        z3 = z18;
                                        charSequence9 = charSequence15;
                                        i3 = i13;
                                        z9 = false;
                                        rx1Var3 = rx1Var2;
                                        j = j5;
                                        charSequence10 = null;
                                    } else {
                                        if (rx1Var2.getParentActivity() != null) {
                                            boolean[] zArr = new boolean[c6.size()];
                                            Arrays.fill(zArr, true);
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            PhotoViewer.s0().U1(null, rx1Var2, rx1Var2.Na);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            ArrayList arrayList20 = new ArrayList(c6);
                                            int size4 = c6.size() - 1;
                                            lv1 lv1Var = new lv1(rx1Var2, c6, zArr);
                                            i3 = i13;
                                            rx1 rx1Var6 = rx1Var2;
                                            j = j5;
                                            s0.p1(arrayList20, size4, 0, false, lv1Var, rx1Var6);
                                            rx1Var3 = rx1Var6;
                                            charSequence10 = null;
                                        } else {
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            i3 = i13;
                                            rx1Var3 = rx1Var2;
                                            j = j5;
                                            charSequence10 = null;
                                            rx1Var3.N6(charSequence20, null);
                                            rx1Var3.Nb(0, c6, false, false);
                                            rx1Var3.K4();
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
                                rx1Var2.Qa(launchActivity4.X, str3);
                                launchActivity4.X = null;
                                z3 = z18;
                                j2 = j4;
                                i3 = i13;
                                z7 = true;
                                z8 = false;
                                rx1Var3 = rx1Var2;
                                k5Var = a;
                                j = j5;
                            }
                            z4 = z13;
                            z6 = z7;
                            z5 = z8;
                        } else {
                            rx1Var3 = rx1Var2;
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
                                wpa.V(k5Var, arrayList21, arrayList21, null, charSequence3, null, j2, vh7Var, vh7Var, z12, i7);
                                charSequence15 = charSequence3;
                            } else {
                                charSequence15 = charSequence21;
                            }
                            if (launchActivity4.Y != null) {
                                CharSequence charSequence24 = launchActivity4.X;
                                if (charSequence24 != null && charSequence24.length() <= 1024) {
                                    CharSequence[] charSequenceArr3 = {launchActivity4.X};
                                    ((vpa) launchActivity4.Y.get(0)).i = q57.e0(launchActivity4.S).Z(charSequenceArr3, false, true);
                                    ((vpa) launchActivity4.Y.get(0)).d = charSequenceArr3[0].toString();
                                    launchActivity4.X = null;
                                }
                                ArrayList arrayList22 = launchActivity4.Y;
                                int i15 = i7;
                                vh7 vh7Var4 = vh7Var;
                                boolean z21 = z13;
                                wpa.W(k5Var, arrayList22, j2, vh7Var4, vh7Var, null, null, z21, arrayList22.size() > 1, null, null, z12, i15, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                j2 = j2;
                                z4 = z21;
                                i7 = i15;
                                vh7Var = vh7Var4;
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
                            wpa.V(k5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence25, launchActivity4.c0, j2, vh7Var, vh7Var, z12, i7);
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
                                tL_document.id = pxa.p();
                                tL_document.user_id = mfe.h(i3).e();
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
                                ArrayList Z2 = q57.e0(launchActivity4.S).Z(charSequenceArr4, false, true);
                                wpa B = wpa.B(i3);
                                String absolutePath = file.getAbsolutePath();
                                CharSequence charSequence26 = charSequenceArr4[0];
                                long j6 = j2;
                                vh7 vh7Var5 = vh7Var;
                                int i16 = i7;
                                upa f = upa.f(tL_document, null, absolutePath, j6, vh7Var5, vh7Var, charSequence26 == null ? null : charSequence26.toString(), Z2, null, null, z12, i16, i2, 0, null, null, false);
                                j2 = j6;
                                vh7Var = vh7Var5;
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
                                    D0(k5Var2, zp3Var2, charSequence6, j2, vh7Var, j7, z12, i7, i2);
                                } else {
                                    i5 = i4;
                                }
                                arrayList3 = launchActivity.e0;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    i6 = i5;
                                    while (i6 < launchActivity.e0.size()) {
                                        TLRPC.User user = (TLRPC.User) launchActivity.e0.get(i6);
                                        wpa B2 = wpa.B(currentAccount);
                                        long j8 = j2;
                                        vh7 vh7Var6 = vh7Var;
                                        upa g2 = upa.g(user, j8, vh7Var6, vh7Var, null, null, z12, i7, i2);
                                        j2 = j8;
                                        vh7Var = vh7Var6;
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
                                    D0(k5Var2, zp3Var, charSequence7, j2, vh7Var, j7, z12, i7, i2);
                                }
                                i12++;
                                zp3Var2 = zp3Var;
                                arrayList5 = arrayList;
                                charSequence2 = charSequence7;
                                rx1Var2 = rx1Var3;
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
                        zp3Var2 = zp3Var;
                        arrayList5 = arrayList;
                        charSequence2 = charSequence7;
                        rx1Var2 = rx1Var3;
                        launchActivity4 = launchActivity2;
                        z13 = z4;
                        z17 = z22;
                        charSequence15 = charSequence5;
                    }
                } else {
                    z3 = z17;
                }
                vh7Var = null;
                if (rx1Var2 == null) {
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
                wpa.V(k5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence252, launchActivity4.c0, j2, vh7Var, vh7Var, z12, i7);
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
                zp3Var2 = zp3Var;
                arrayList5 = arrayList;
                charSequence2 = charSequence7;
                rx1Var2 = rx1Var3;
                launchActivity4 = launchActivity2;
                z13 = z4;
                z17 = z222;
                charSequence15 = charSequence5;
            }
            z10 = z17;
            launchActivity3 = launchActivity4;
            rx1 rx1Var52 = rx1Var2;
            if (zp3Var != null) {
                zp3Var.finishFragment();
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

    public final void s0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, nrd nrdVar) {
        int i = nrdVar.j0;
        mrd d = nrdVar.d(tL_theme, this.S, 0);
        nrdVar.d0 = nrdVar.c0;
        nrdVar.u(d.a);
        d.s = tL_wallPaper;
        u0(new jud(nrdVar, i != nrdVar.j0, 0, false, false));
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        an.g = -10;
        an.h = -10;
        an.i = null;
        super.setRequestedOrientation(i);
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
            tL_forumTopic2 = kq7.w1(i).m4.g(chat.id, i6);
        } else {
            i6 = i2;
            tL_forumTopic2 = tL_forumTopic;
        }
        if (tL_forumTopic2 == null) {
            r6d r6dVar = new r6d();
            r6dVar.peer = kq7.w1(this.S).n1(-chat.id);
            r6dVar.topics.add(Integer.valueOf(i6));
            ConnectionsManager.getInstance(i).sendRequest(r6dVar, new RequestDelegate() { // from class: od6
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
                    an.h3(new Runnable() { // from class: sd6
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = LaunchActivity.I1;
                            if (tL_error == null) {
                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                fv6 fv6Var = new fv6();
                                for (int i12 = 0; i12 < tL_messages_forumTopics.messages.size(); i12++) {
                                    fv6Var.k(tL_messages_forumTopics.messages.get(i12).id, tL_messages_forumTopics.messages.get(i12));
                                }
                                int i13 = i7;
                                kq7.w1(i13).q4(tL_messages_forumTopics.users, false);
                                kq7.w1(i13).j4(tL_messages_forumTopics.chats, false);
                                u2e u2eVar = kq7.w1(i13).m4;
                                TLRPC.Chat chat3 = chat2;
                                u2eVar.v(chat3.id, tL_messages_forumTopics.topics, fv6Var, false, 2, -1);
                                u2e u2eVar2 = kq7.w1(i13).m4;
                                long j = chat3.id;
                                int i14 = i8;
                                LaunchActivity.this.t0(i13, i14, chat3, i9, u2eVar2.g(j, i14), runnable2, str3, num2, bArr2, i10, arrayList3, i11);
                            }
                        }
                    });
                }
            });
            return;
        }
        ArrayList arrayList3 = this.h0;
        org.telegram.ui.ActionBar.e eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, arrayList3) : null;
        if (eVar instanceof rx1) {
            rx1 rx1Var = (rx1) eVar;
            if (rx1Var.a() == (-chat.id) && rx1Var.B4 && rx1Var.c() == tL_forumTopic2.id) {
                if (str != null) {
                    rx1Var.Yb(i3, i5, str);
                }
                rx1Var.p8 = num;
                rx1Var.Eb(i3, i4, true, 0, true, 0, null, null, null);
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
        rx1 rx1Var2 = new rx1(bundle);
        if (arrayList.isEmpty()) {
            TLRPC.Message message = new TLRPC.Message();
            message.id = 1;
            message.action = new TLRPC.TL_messageActionChannelMigrateFrom();
            arrayList2 = arrayList;
            arrayList2.add(new vh7(i, message, false, false));
        } else {
            arrayList2 = arrayList;
        }
        rx1Var2.cc(arrayList2, chat, i3, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i3 != tL_forumTopic2.id) {
            if (str != null) {
                rx1Var2.Yb(i3, i5, str);
            } else {
                rx1Var2.p8 = num;
                rx1Var2.k8 = i3;
            }
            rx1Var2.Eb(i3, i4, true, 0, true, 0, null, null, null);
        }
        u0(rx1Var2);
        if (runnable == null) {
        }
    }

    public final void u0(org.telegram.ui.ActionBar.e eVar) {
        ((ActionBarLayout) O()).S(eVar);
    }

    public final boolean v0(org.telegram.ui.ActionBar.e eVar, boolean z, boolean z2) {
        return ((ActionBarLayout) O()).U(eVar, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (r7 == null) goto L28;
     */
    @Override // tp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(zp3 zp3Var) {
        urb l;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = this.Y;
        if (arrayList == null || arrayList.isEmpty()) {
            String str = this.V;
            if (str != null) {
                t17 t17Var = new t17(0, str, 0, true, 0, 0);
                try {
                    Bitmap q = wpa.q(1, str);
                    File file = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            q.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            t17Var.c = file.getAbsolutePath();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                mk4.g(th, true);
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
                l = urb.l(t17Var);
            }
            l = null;
        } else {
            ArrayList c6 = rx1.c6(this.Y, false, null);
            if (!c6.isEmpty()) {
                l = urb.l((t17) c6.get(0));
            }
            l = null;
        }
        if (l == null) {
            return false;
        }
        xz n = kq7.w1(this.S).S1().n();
        if (n != null && n.a(this.S, 1)) {
            zp3Var.showDialog(new kh6(n.b(), this.S, null, this, zp3Var));
            return false;
        }
        l.o = true;
        l.M = false;
        lvb.D(this, this.S).S(null, l, 0L);
        zp3Var.finishFragment();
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
                n94 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                ge6 ge6Var = new ge6(this, b);
                TLRPC.User b2 = kq7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    ge6Var.a(b2);
                    return;
                } else {
                    at7.b0(this.S).a.b(new zi2((Object) this, j, (Object) ge6Var, (byte) 29));
                    return;
                }
            }
            if (arrayList.get(i) instanceof nz0) {
                nz0 nz0Var = (nz0) arrayList.get(i);
                if (nz0Var.isShowing() && nz0Var.M == j) {
                    return;
                }
            }
            i++;
        }
    }

    public final void x0(Long l, hc6 hc6Var, f31 f31Var, wf2 wf2Var) {
        vj1 I0 = kq7.w1(this.S).I0();
        if (f31Var != null) {
            f31Var.d();
        }
        I0.a(l.longValue(), new lg5(this, f31Var, hc6Var, I0, l, wf2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final f31 f31Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final hc6 hc6Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        o5d o5dVar = new o5d();
        u3c u3cVar = new u3c();
        u3cVar.bot_id = kq7.w1(i).u1(user);
        u3cVar.short_name = str26;
        o5dVar.app = u3cVar;
        ConnectionsManager.getInstance(i).sendRequest(o5dVar, new RequestDelegate() { // from class: dd6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final f31 f31Var2 = f31Var;
                if (f31Var2 != null) {
                    f31Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (tL_error == null) {
                    final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                    final hc6 hc6Var2 = hc6Var;
                    final TLRPC.User user2 = user;
                    final String str31 = str27;
                    final boolean z17 = z6;
                    final boolean z18 = z5;
                    an.h3(new Runnable() { // from class: ld6
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str32 = LaunchActivity.I1;
                            hc6Var2.run();
                            AtomicBoolean atomicBoolean = new AtomicBoolean();
                            LaunchActivity launchActivity2 = LaunchActivity.this;
                            ArrayList arrayList = launchActivity2.h0;
                            e eVar = (arrayList == null || arrayList.isEmpty()) ? null : (e) w50.g(1, arrayList);
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            TLRPC.TL_messages_botApp tL_messages_botApp2 = tL_messages_botApp;
                            String str33 = str31;
                            boolean z19 = z14;
                            boolean z20 = z15;
                            boolean z21 = z16;
                            boolean z22 = z13;
                            td6 td6Var = new td6(launchActivity2, eVar, i8, user3, tL_messages_botApp2, atomicBoolean, str33, z19, z20, z21, z22);
                            if (z17) {
                                td6Var.run();
                                return;
                            }
                            if (tL_messages_botApp2.inactive && z18) {
                                eq3 eq3Var = new eq3(td6Var, (byte) 22);
                                f31 f31Var3 = f31Var2;
                                m4f.a(launchActivity2, eq3Var, f31Var3 != null ? new m46(f31Var3, (byte) 5) : null);
                            } else if (tL_messages_botApp2.request_write_access || z22) {
                                dl.m(eVar, atomicBoolean, user3, td6Var);
                            } else {
                                td6Var.run();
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
                an.h3(new Runnable() { // from class: kd6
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
                        launchActivity2.C0(i13, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, z26, num5, l5, l6, num6, str72, hashMap3, str73, str74, str75, str76, tL_wallPaper3, str77, str78, str79, str80, z27, str81, z28 ? 1 : 0, i8, str54, str55, str56, null, null, f31Var2, z13, i9, false, i10, i11, null, null, z22, str57, z14, z15, z16, z23, z24, str58, null, z25, null);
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
        ofArgb.addUpdateListener(new ee6(this, (byte) 1));
        this.F1.addListener(new dp(this, i, (byte) 5));
        this.F1.setInterpolator(d93.h);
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

    @Override // uw5
    public final void e(int[] iArr) {
    }
}
