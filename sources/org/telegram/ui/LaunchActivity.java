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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class LaunchActivity extends mj0 implements sw5, m28, sp3 {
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
    public ux3 B0;
    public df B1;
    public xe8 C0;
    public boolean C1;
    public long D1;
    public smd E0;
    public int[] E1;
    public pn0 F0;
    public ValueAnimator F1;
    public fyb G1;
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
    public eqd V0;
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
    public wla b1;
    public String c0;
    public t04 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public w94 h1;
    public tl i1;
    public f7f j1;
    public gg5 k0;
    public boolean k1;
    public ArrayList l0;
    public m05 l1;
    public ArrayList m0;
    public ve6 m1;
    public String n0;
    public we6 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public gtd q0;
    public w61 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public e4f s1;
    public ActionBarLayout t0;
    public e4f t1;
    public ActionBarLayout u0;
    public xe6 v0;
    public ee6 v1;
    public FrameLayout w0;
    public xi2 w1;
    public tb1 x0;
    public boolean x1;
    public ye6 y0;
    public ViewGroup y1;
    public te6 z0;
    public final t98 z1;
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
    public final re6 g1 = new re6();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new t98(this);
        this.H1 = 0;
    }

    public static void D0(k5 k5Var, yp3 yp3Var, CharSequence charSequence, long j, hh7 hh7Var, long j2, boolean z, int i, int i2) {
        kwa kwaVar;
        kwa kwaVar2;
        int i3 = k5Var.a;
        boolean z2 = yp3Var == null || (kwaVar2 = yp3Var.L2) == null || kwaVar2.n;
        TLRPC.WebPage webPage = null;
        if (z2 && yp3Var != null && (kwaVar = yp3Var.L2) != null) {
            webPage = kwaVar.getLoadedWebPage();
        }
        TLRPC.WebPage webPage2 = webPage;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (webPage2 == null && z2) {
            xoa.Z(k5Var, charSequence, j, j2, z, i, i2);
            return;
        }
        CharSequence G = xoa.G(charSequence);
        if (G == null || G.length() == 0) {
            return;
        }
        CharSequence[] charSequenceArr = {G};
        xoa.B(i3).q0(voa.b(charSequenceArr[0].toString(), j, hh7Var, hh7Var, webPage2, z2, c57.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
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
            z4f b = z4f.b(i, j, j, tL_attachMenuBot.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
                TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(tL_attachMenuBot.bot_id));
                String I12 = b2 == null ? null : wp7.w1(i).I1(b2.restriction_reason);
                if (!TextUtils.isEmpty(I12)) {
                    wp7.w1(i);
                    wp7.m5(I12, R);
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
            m94 v = T.getParentLayout() instanceof ActionBarLayout ? ((ActionBarLayout) T.getParentLayout()).v() : null;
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
            return ((ActionBarLayout) ((ww5) w50.g(1, N1.T))).r();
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
            return ((ww5) w50.g(1, N1.T)).getLastFragment();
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
            return ((ww5) w50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getSafeLastFragment();
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        return str2 == null ? oo6.M0(i, str) : str2;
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
                lk4.g(e, true);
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
        fyb fybVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity == null || (decorView = launchActivity.getWindow().getDecorView()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ((fybVar = launchActivity.G1) == null || ((View) fybVar.a) != decorView)) {
            launchActivity.G1 = new fyb(decorView);
        }
        fyb fybVar2 = launchActivity.G1;
        if (fybVar2 != null) {
            View view = (View) fybVar2.a;
            ArrayList arrayList = fybVar2.b;
            if (arrayList.size() < 7) {
                float max = (Math.max(Math.max(izg.a(0.0f, 0.0f, f, f2), izg.a(view.getWidth(), 0.0f, f, f2)), Math.max(izg.a(0.0f, view.getHeight(), f, f2), izg.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (an.p * 1200.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                eyb eybVar = new eyb(f, f2, f3);
                ofFloat.addUpdateListener(new lnb(fybVar2, eybVar, (byte) 1));
                ofFloat.addListener(new ag8((Object) fybVar2, (Object) eybVar, (byte) 21));
                ofFloat.setInterpolator(c93.g);
                ofFloat.setDuration((long) (max * 1000.0f));
                arrayList.add(eybVar);
                fybVar2.i();
                ofFloat.start();
            }
        }
    }

    public static ze6 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new ze6(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = z31.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        hk0 e = hk0.e();
        String str = e.a;
        ek0 ek0Var = (str == null || (i = e.b) == 0) ? null : new ek0(str, i, e.c);
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        an7 an7Var = new an7((Object) this, z3, (Object) ek0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        hk0.e().a(an7Var, z);
    }

    public final int A0(final int i, final fc6 fc6Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final TLRPC.Chat chat, final Runnable runnable, final String str, final int i2, final int i3) {
        if (chat == null) {
            return 0;
        }
        final r4d r4dVar = new r4d();
        r4dVar.peer = wp7.p1(chat);
        r4dVar.msg_id = num2 != null ? num.intValue() : (int) l.longValue();
        return ConnectionsManager.getInstance(i).sendRequest(r4dVar, new RequestDelegate() { // from class: uc6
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
                final r4d r4dVar2 = r4dVar;
                final fc6 fc6Var2 = fc6Var;
                an.h3(new Runnable() { // from class: dd6
                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(5:3|(1:5)|6|7|(5:14|(3:16|(1:18)|19)(3:33|(1:(1:36)(1:(1:39)(1:40)))(1:(1:(1:43)(1:(1:45)(1:46))))|37)|20|(2:31|32)|(2:23|29)(1:30)))|47|48|(1:50)|20|(0)|(0)(0)|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
                    
                        lk4.g(r0, true);
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #0 {Exception -> 0x0152, blocks: (B:32:0x0149, B:23:0x014e), top: B:31:0x0149 }] */
                    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        fc6 fc6Var3;
                        String str4 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.TL_messages_discussionMessage;
                        Runnable runnable3 = runnable2;
                        if (z) {
                            TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            int i7 = i4;
                            wp7.w1(i7).q4(tL_messages_discussionMessage.users, false);
                            wp7.w1(i7).j4(tL_messages_discussionMessage.chats, false);
                            ArrayList arrayList2 = new ArrayList();
                            int size = tL_messages_discussionMessage.messages.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                arrayList2.add(new hh7(aee.w0, tL_messages_discussionMessage.messages.get(i8), true, true));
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
                                    bundle.putLong("chat_id", -hh7.E0(((hh7) arrayList2.get(0)).k));
                                    bundle.putInt("message_id", Math.max(1, num8.intValue()));
                                    qx1 qx1Var = new qx1(bundle);
                                    qx1Var.cc(arrayList2, chat3, r4dVar2.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
                                    if (num7 != null) {
                                        if (bArr3 != null) {
                                            qx1Var.q8 = bArr3;
                                            qx1Var.k8 = num7.intValue();
                                        } else if (str5 != null) {
                                            qx1Var.Yb(num7.intValue(), i9, str5);
                                        } else {
                                            qx1Var.p8 = num9;
                                            qx1Var.k8 = num7.intValue();
                                        }
                                    } else if (l3 != null) {
                                        if (bArr3 != null) {
                                            qx1Var.q8 = bArr3;
                                            qx1Var.k8 = num8.intValue();
                                        } else if (str5 != null) {
                                            qx1Var.Yb(num8.intValue(), i9, str5);
                                        } else {
                                            qx1Var.p8 = num9;
                                            qx1Var.k8 = num8.intValue();
                                        }
                                    }
                                    launchActivity2.u0(qx1Var);
                                }
                                fc6Var3 = fc6Var2;
                                if (fc6Var3 != null) {
                                    try {
                                        fc6Var3.run();
                                    } catch (Exception e) {
                                        lk4.g(e, true);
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
                            w51.b0((e) arrayList.get(arrayList.size() - 1)).t(oo6.M0(2131752259, null), null).j();
                        }
                        fc6Var3 = fc6Var2;
                        if (fc6Var3 != null) {
                        }
                        if (runnable3 == null) {
                        }
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S != aee.w0 || this.s1 == null) {
            e4f e4fVar = this.s1;
            if (e4fVar != null) {
                e4fVar.a();
                this.s1 = null;
            }
            int i = aee.w0;
            this.S = i;
            e4f e4fVar2 = new e4f(q28.f(i), this);
            e4fVar2.b(q28.t3);
            e4fVar2.b(q28.J2);
            e4fVar2.b(q28.l0);
            e4fVar2.b(q28.f5);
            e4fVar2.b(q28.V1);
            e4fVar2.b(q28.O0);
            e4fVar2.b(q28.h3);
            e4fVar2.b(q28.i3);
            e4fVar2.b(q28.j3);
            e4fVar2.b(q28.T0);
            e4fVar2.b(q28.e1);
            e4fVar2.b(q28.P);
            e4fVar2.b(q28.P0);
            e4fVar2.b(q28.a2);
            e4fVar2.b(q28.b2);
            e4fVar2.b(q28.x1);
            e4fVar2.b(q28.x2);
            e4fVar2.b(q28.z1);
            e4fVar2.b(q28.r5);
            e4fVar2.b(q28.o5);
            e4fVar2.b(q28.A5);
            e4fVar2.b(q28.Z5);
            this.s1 = e4fVar2;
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
    
        lk4.g(r6, true);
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
        int i = aee.w0;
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
        String s = gk4.s(MediaController.w(uri));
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
                        lk4.g(e, true);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            lk4.g(e2, true);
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
                                    lk4.g(e4, true);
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
                    lk4.g(e5, true);
                } catch (Exception e6) {
                    lk4.g(e6, true);
                }
            }
        }
        if (str != null) {
            h2d h2dVar = new h2d();
            h2dVar.import_head = str;
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(h2dVar, new fj(this, uri, i, dfVar));
            dfVar.setOnCancelListener(new ef4(b, i, iArr));
            try {
                dfVar.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            m05 m05Var = this.l1;
            if (m05Var == null && pwa.n) {
                m05Var = m05.a(this, this.y0);
                this.l1 = m05Var;
            }
            if (m05Var == null || pwa.n) {
                return;
            }
            m05Var.b();
            this.l1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, final String str26, final String str27, final e31 e31Var, final boolean z3, final int i4, final boolean z4, final int i5, final int i6, final String str28, final String str29, final boolean z5, final String str30, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str31, final Integer num3, final boolean z11, final byte[] bArr) {
        fc6 fc6Var;
        final byte b;
        df dfVar;
        int[] iArr;
        final int i7;
        h54 h54Var;
        cnb cnbVar;
        TLRPC.Chat chat;
        if (i2 == 0 && aee.c() >= 2 && hashMap != null) {
            dl.i(this, new zk() { // from class: ge6
                @Override // zk
                public final void a(int i8) {
                    String str32 = LaunchActivity.I1;
                    LaunchActivity launchActivity = LaunchActivity.this;
                    if (i8 != i) {
                        launchActivity.P0(i8);
                    }
                    launchActivity.C0(i8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, num, l, l2, num2, str13, hashMap, str14, str15, str16, str17, tL_wallPaper, str18, str19, str20, str21, z2, str22, 1, i3, str23, str24, str25, str26, str27, e31Var, z3, i4, z4, i5, i6, str28, str29, z5, str30, z6, z7, z8, z9, z10, str31, num3, z11, bArr);
                }
            }).show();
            return;
        }
        final e31 e31Var2 = e31Var;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        final byte b2 = 0;
        if (str16 != null) {
            SparseArray sparseArray = q28.e().a;
            int i8 = q28.p4;
            if (sparseArray.indexOfKey(i8) >= 0) {
                q28.e().k(i8, str16);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = oo6.M0(R.string.AppName, null);
            df dfVar2 = alertDialog$Builder.a;
            dfVar2.V = M0;
            dfVar2.X = an.X2(oo6.a0(null, null, 2131747332, str16));
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
            G0(alertDialog$Builder);
            return;
        }
        if (str17 != null) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            String M02 = oo6.M0(2131753848, null);
            df dfVar3 = alertDialog$Builder2.a;
            dfVar3.V = M02;
            dfVar3.X = oo6.M0(2131753838, null);
            alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
            G0(alertDialog$Builder2);
            return;
        }
        df dfVar4 = new df(3, null, this);
        final fc6 fc6Var2 = new fc6(e31Var2, dfVar4, (byte) 9);
        final int[] iArr2 = {0};
        if (str10 != null) {
            zzc zzcVar = new zzc();
            zzcVar.token = str10;
            final byte b3 = 0;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(zzcVar, new RequestDelegate(this) { // from class: ie6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            an.h3(new wc6(this.b, tLObject, i, str10, tL_error, fc6Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            an.h3(new ek7((Object) this.b, (Object) tLObject, i, (Object) str10, (Object) fc6Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            an.h3(new wc6(this.b, tL_error, tLObject, i, str10, fc6Var2));
                            break;
                    }
                }
            });
        } else if (str11 != null) {
            uyc uycVar = new uyc();
            uycVar.slug = str11;
            final byte b4 = 1;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(uycVar, new RequestDelegate(this) { // from class: ie6
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b4) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            an.h3(new wc6(this.b, tLObject, i, str11, tL_error, fc6Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            an.h3(new ek7((Object) this.b, (Object) tLObject, i, (Object) str11, (Object) fc6Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            an.h3(new wc6(this.b, tL_error, tLObject, i, str11, fc6Var2));
                            break;
                    }
                }
            });
        } else {
            byte b5 = 15;
            if (str29 != null) {
                g55 c5 = g55.c(this.S);
                xfe xfeVar = new xfe(this) { // from class: je6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // xfe
                    public final void a(Object obj, Object obj2) {
                        c55 b6;
                        byte b7 = b2;
                        fc6 fc6Var3 = fc6Var2;
                        switch (b7) {
                            case 0:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    rw2.v(null, 2131749682, w51.b0((e) w50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState != null && (b6 = g55.c(launchActivity.S).b(tL_StarGiftAuctionState.gift.id)) != null) {
                                    new j9b(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    fc6Var3.run();
                                    break;
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState2 = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    rw2.v(null, 2131749682, w51.b0((e) w50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState2 != null) {
                                    t10.V0(launchActivity2, null, launchActivity2.S, 0L, tL_StarGiftAuctionState2.gift.id, null);
                                }
                                try {
                                    fc6Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    lk4.g(e2, true);
                                }
                        }
                    }
                };
                w3c w3cVar = new w3c();
                w3cVar.slug = str29;
                rcd rcdVar = new rcd();
                rcdVar.auction = w3cVar;
                rcdVar.version = 0;
                iArr2[0] = c5.getConnectionsManager().sendRequestTyped(rcdVar, new oc(b2), new ui2(c5, xfeVar, b5));
            } else if (str28 != null) {
                g55 c6 = g55.c(this.S);
                final char c7 = c4 == true ? 1 : 0;
                xfe xfeVar2 = new xfe(this) { // from class: je6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // xfe
                    public final void a(Object obj, Object obj2) {
                        c55 b6;
                        byte b7 = c7;
                        fc6 fc6Var3 = fc6Var2;
                        switch (b7) {
                            case 0:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    rw2.v(null, 2131749682, w51.b0((e) w50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState != null && (b6 = g55.c(launchActivity.S).b(tL_StarGiftAuctionState.gift.id)) != null) {
                                    new j9b(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    fc6Var3.run();
                                    break;
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState2 = (TL_payments.TL_StarGiftAuctionState) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    rw2.v(null, 2131749682, w51.b0((e) w50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (tL_StarGiftAuctionState2 != null) {
                                    t10.V0(launchActivity2, null, launchActivity2.S, 0L, tL_StarGiftAuctionState2.gift.id, null);
                                }
                                try {
                                    fc6Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    lk4.g(e2, true);
                                }
                        }
                    }
                };
                w3c w3cVar2 = new w3c();
                w3cVar2.slug = str28;
                rcd rcdVar2 = new rcd();
                rcdVar2.auction = w3cVar2;
                rcdVar2.version = 0;
                iArr2[0] = c6.getConnectionsManager().sendRequestTyped(rcdVar2, new oc(b2), new ui2(c6, xfeVar2, b5));
            } else if (str19 != null) {
                hdd hddVar = new hdd();
                hddVar.slug = str19;
                final byte b6 = 2;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(hddVar, new RequestDelegate(this) { // from class: ie6
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (b6) {
                            case 0:
                                String str32 = LaunchActivity.I1;
                                an.h3(new wc6(this.b, tLObject, i, str19, tL_error, fc6Var2));
                                break;
                            case 1:
                                String str33 = LaunchActivity.I1;
                                an.h3(new ek7((Object) this.b, (Object) tLObject, i, (Object) str19, (Object) fc6Var2, (byte) 19));
                                break;
                            default:
                                String str34 = LaunchActivity.I1;
                                an.h3(new wc6(this.b, tL_error, tLObject, i, str19, fc6Var2));
                                break;
                        }
                    }
                });
            } else if (str18 != null) {
                icd icdVar = new icd();
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = str18;
                icdVar.invoice = tL_inputInvoiceSlug;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(icdVar, new vw0(this, (Object) tL_inputInvoiceSlug, (Object) fc6Var2, i, str18, (byte) 6));
            } else {
                if (str == null) {
                    String str32 = str3;
                    if (str2 == null) {
                        fc6Var = null;
                        ArrayList arrayList = this.h0;
                        if (str32 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                            tL_inputStickerSetShortName.short_name = str32;
                            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList);
                            if (eVar instanceof qx1) {
                                qx1 qx1Var = (qx1) eVar;
                                cnbVar = new cnb(this, eVar, tL_inputStickerSetShortName, null, (qx1Var.h1.getVisibility() == 0 || !((chat = qx1Var.e) == null || xg2.t(chat))) ? null : qx1Var.e0, qx1Var.getResourceProvider());
                                boolean g8 = qx1Var.g8();
                                cnbVar.j0 = g8;
                                cnbVar.h = g8;
                            } else {
                                cnbVar = new cnb(this, eVar, tL_inputStickerSetShortName, null, null, null);
                            }
                            cnbVar.J1 = str4 != null;
                            eVar.showDialog(cnbVar);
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
                            if (eVar2 instanceof qx1) {
                                qx1 qx1Var2 = (qx1) eVar2;
                                h54Var = new h54(eVar2, this, qx1Var2.getResourceProvider(), arrayList2);
                                boolean g82 = qx1Var2.g8();
                                h54Var.j0 = g82;
                                h54Var.h = g82;
                            } else {
                                h54Var = new h54(eVar2, this, null, arrayList2);
                            }
                            eVar2.showDialog(h54Var);
                            return;
                        }
                        if (str9 != null) {
                            yp3 yp3Var = new yp3(jl4.k(3, "onlySelect", "dialogsType", true));
                            yp3Var.H2 = new tp1(this, z, i, str9);
                            b = 0;
                            v0(yp3Var, false, true);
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
                                uqc uqcVar = new uqc();
                                uqcVar.bot_id = longValue;
                                uqcVar.scope = (String) hashMap.get("scope");
                                uqcVar.public_key = (String) hashMap.get("public_key");
                                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(uqcVar, new vc6(this, iArr2, i, fc6Var2, uqcVar, str33, str34, str35, (byte) 1));
                            } else if (str15 != null) {
                                m1d m1dVar = new m1d();
                                m1dVar.path = str15;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(m1dVar, new RequestDelegate(this) { // from class: he6
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (b) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                an.h3(new a56((Object) this.b, (Object) fc6Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                an.h3(new mi5((Object) this.b, (Object) fc6Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (str14 != null) {
                                y1d y1dVar = new y1d();
                                y1dVar.lang_code = str14;
                                y1dVar.lang_pack = "android";
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.S);
                                final char c8 = c2 == true ? 1 : 0;
                                iArr2[0] = connectionsManager.sendRequest(y1dVar, new RequestDelegate(this) { // from class: he6
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (c8) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                an.h3(new a56((Object) this.b, (Object) fc6Var2, (Object) tLObject, (byte) 6));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                an.h3(new mi5((Object) this.b, (Object) fc6Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (tL_wallPaper != null) {
                                if (TextUtils.isEmpty(tL_wallPaper.slug)) {
                                    try {
                                        TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                                        int i9 = wallPaperSettings.third_background_color;
                                        an.h3(new fc6(this, new atd(i9 != 0 ? new r1f(wallPaperSettings.background_color, wallPaperSettings.second_background_color, i9, wallPaperSettings.fourth_background_color, "c") : new r1f(wallPaperSettings.background_color, wallPaperSettings.second_background_color, an.u1(wallPaperSettings.rotation, false), "c"), null, true), (byte) 7));
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                }
                                trc trcVar = new trc();
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = tL_wallPaper.slug;
                                trcVar.wallpaper = tL_inputWallPaperSlug;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(trcVar, new oi5(this, fc6Var2, tL_wallPaper, (byte) 3));
                            } else {
                                if (str20 != null) {
                                    fc6 fc6Var3 = new fc6(this, e31Var2, (byte) 8);
                                    prc prcVar = new prc();
                                    prcVar.format = "android";
                                    c4c c4cVar = new c4c();
                                    c4cVar.slug = str20;
                                    prcVar.theme = c4cVar;
                                    dfVar = dfVar4;
                                    iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(prcVar, new oi5(this, dfVar, fc6Var2, (byte) 4));
                                    i7 = i;
                                    fc6Var = fc6Var3;
                                } else {
                                    dfVar = dfVar4;
                                    if (l == null || (num == null && !z5)) {
                                        iArr = iArr2;
                                        i7 = i;
                                        if (str30 != null) {
                                            msc mscVar = new msc();
                                            mscVar.slug = str30;
                                            ConnectionsManager.getInstance(this.S).sendRequest(mscVar, new wd6(this, c == true ? 1 : 0));
                                        }
                                    } else {
                                        if (l2 != null) {
                                            TLRPC.Chat O0 = wp7.w1(i).O0(l);
                                            if (O0 != null) {
                                                iArr2[0] = A0(i, fc6Var2, num, num2, l2, num3, null, O0, null, null, 0, -1);
                                            } else {
                                                jxc jxcVar = new jxc();
                                                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                                                tL_inputChannel.channel_id = l.longValue();
                                                jxcVar.id.add(tL_inputChannel);
                                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(jxcVar, new vc6(this, iArr2, i, fc6Var2, num, num2, l2, num3, (byte) 2));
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
                                            TLRPC.Chat O02 = wp7.w1(this.S).O0(l);
                                            if (O02 != null && xg2.R(O02) && z5) {
                                                x0(Long.valueOf(-l.longValue()), fc6Var2, e31Var2, null);
                                            } else if (O02 == null || !O02.forum) {
                                                org.telegram.ui.ActionBar.e eVar3 = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, arrayList) : null;
                                                if (eVar3 == null || wp7.w1(i).C(bundle, eVar3, null, null)) {
                                                    iArr = iArr2;
                                                    i7 = i;
                                                    an.h3(new ed6(this, bundle, l, iArr2, fc6Var2, z5, e31Var2, l2, num, num3, bArr, eVar3, i));
                                                }
                                            } else {
                                                m0(-l.longValue(), num, null, num3, bArr, new rc6(fc6Var2, (byte) 2), 0, -1);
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
                        g2d g2dVar = new g2d();
                        g2dVar.hash = str2;
                        iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(g2dVar, new vw0(this, i, dfVar4, fc6Var2, str2), 2);
                        i7 = i;
                        iArr = iArr2;
                        dfVar = dfVar4;
                        b = 0;
                    } else {
                        if (i2 == 1) {
                            n7d n7dVar = new n7d();
                            n7dVar.hash = str2;
                            fc6Var = null;
                            ConnectionsManager.getInstance(i).sendRequestTyped(n7dVar, null, new gq1((Object) this, (Object) fc6Var2, i, (byte) (c3 == true ? 1 : 0)), 2);
                        } else {
                            fc6Var = null;
                        }
                        i7 = i;
                        iArr = iArr2;
                        dfVar = dfVar4;
                        b = 0;
                    }
                    if (iArr[b] != 0) {
                        dfVar.setOnCancelListener(new zg(i7, iArr, fc6Var));
                        try {
                            if (e31Var2 != null) {
                                e31Var2.b = new nf5(i7, iArr, fc6Var);
                                e31Var2.d();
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
                if (e31Var2 != null) {
                    e31Var2.d();
                }
                mee e2 = wp7.w1(i).e2();
                i7 = i;
                ege egeVar = new ege() { // from class: ke6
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
                    
                        lk4.g(r0, true);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:105:0x043e  */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x050e  */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x061e  */
                    /* JADX WARN: Removed duplicated region for block: B:363:0x0414  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x03f4  */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x041a  */
                    /* JADX WARN: Type inference failed for: r13v40 */
                    /* JADX WARN: Type inference failed for: r13v41, types: [bqd, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r13v43 */
                    @Override // ege
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj) {
                        fc6 fc6Var4;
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
                        e31 e31Var3;
                        final boolean z14;
                        final String str43;
                        String str44;
                        int i10;
                        fc6 fc6Var5;
                        final int i11;
                        int i12;
                        String str45;
                        fc6 fc6Var6;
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
                        m94 v;
                        ArrayList<si0> arrayList4;
                        fc6 fc6Var7;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        ?? r13;
                        w51 b0;
                        int i17;
                        final String str50;
                        final Long l5 = (Long) obj;
                        String str51 = LaunchActivity.I1;
                        final LaunchActivity launchActivity3 = LaunchActivity.this;
                        ArrayList arrayList5 = launchActivity3.h0;
                        final fc6 fc6Var8 = fc6Var2;
                        Object[] objArr = 0;
                        byte b7 = 1;
                        if (l5 != null && l5.longValue() == Long.MAX_VALUE) {
                            try {
                                fc6Var8.run();
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, null, launchActivity3);
                            String M03 = oo6.M0(2131754333, null);
                            df dfVar5 = alertDialog$Builder3.a;
                            dfVar5.V = M03;
                            dfVar5.X = oo6.M0(2131754334, null);
                            g09.z(null, 2131747396, alertDialog$Builder3, null);
                            return;
                        }
                        if (launchActivity3.isFinishing()) {
                            return;
                        }
                        final boolean z20 = z4;
                        if (z20 && l5 != null) {
                            nob S1 = wp7.w1(launchActivity3.S).S1();
                            long longValue2 = l5.longValue();
                            mc6 mc6Var = new mc6(launchActivity3, fc6Var8, l5, objArr == true ? 1 : 0);
                            int i18 = S1.a;
                            TL_stories.PeerStories x = S1.x(longValue2);
                            if (x != null) {
                                for (int i19 = 0; i19 < x.stories.size(); i19++) {
                                    if ((x.stories.get(i19).media instanceof TLRPC.TL_messageMediaVideoStream) && !(x.stories.get(i19) instanceof TL_stories.TL_storyItemSkipped)) {
                                        mc6Var.a(x.stories.get(i19));
                                        return;
                                    }
                                }
                            }
                            long j2 = ((-93321425) + longValue2) << 12;
                            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) S1.E.f(j2);
                            if (storyItem != null) {
                                mc6Var.a(storyItem);
                                return;
                            }
                            dhd dhdVar = new dhd();
                            dhdVar.peer = wp7.w1(i18).n1(longValue2);
                            ConnectionsManager.getInstance(i18).sendRequest(dhdVar, new wnb(S1, j2, mc6Var));
                            return;
                        }
                        final int i20 = i4;
                        if (i20 != 0 && l5 != null) {
                            wp7.w1(launchActivity3.S).S1().f0(i20, l5.longValue(), new mc6(launchActivity3, fc6Var8, l5, b7));
                            return;
                        }
                        final int i21 = i5;
                        if (i21 != 0 && l5 != null) {
                            nob S12 = wp7.w1(launchActivity3.S).S1();
                            long longValue3 = l5.longValue();
                            jt2 jt2Var = new jt2((Object) launchActivity3, (Object) fc6Var8, (Object) l5, i21, (byte) 3);
                            int i22 = S12.a;
                            cob A = S12.A(longValue3, false);
                            if (A != null) {
                                hob b8 = A.b(i21);
                                if (b8 != null) {
                                    TL_stories.TL_storyAlbum tL_storyAlbum = new TL_stories.TL_storyAlbum();
                                    tL_storyAlbum.album_id = b8.a;
                                    tL_storyAlbum.title = b8.b;
                                    tL_storyAlbum.icon_photo = b8.c;
                                    tL_storyAlbum.icon_video = b8.d;
                                    jt2Var.a(tL_storyAlbum);
                                    return;
                                }
                                if (A.f) {
                                    jt2Var.a(null);
                                    return;
                                }
                            }
                            zgd zgdVar = new zgd();
                            zgdVar.peer = wp7.w1(i22).n1(longValue3);
                            ConnectionsManager.getInstance(i22).sendRequest(zgdVar, new f52(i21, jt2Var));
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
                                final e31 e31Var4 = e31Var2;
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
                                    e31Var3 = e31Var4;
                                    z14 = z22;
                                    str43 = str62;
                                } else {
                                    final TLRPC.User b22 = wp7.w1(i23).b2(l5);
                                    if (b22 != null) {
                                        if (b22.bot) {
                                            if (b22.bot_attach_menu) {
                                                str50 = str58;
                                                if (!c57.e0(i23).m(b22.id)) {
                                                    b4d b4dVar = new b4d();
                                                    wp7 w1 = wp7.w1(i23);
                                                    b4dVar.bot = w1.u1(w1.b2(l5));
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i23);
                                                    final int i26 = z23 ? 1 : 0;
                                                    connectionsManager2.sendRequest(b4dVar, new RequestDelegate() { // from class: nc6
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
                                                            final e31 e31Var5 = e31Var4;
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
                                                            final fc6 fc6Var9 = fc6Var8;
                                                            final int i32 = z34 ? 1 : 0;
                                                            an.h3(new Runnable() { // from class: cd6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    e31 e31Var6;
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
                                                                    final e31 e31Var7 = e31Var5;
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
                                                                        an.h3(new Runnable() { // from class: nd6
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
                                                                                launchActivity6.C0(i41, str147, str148, str149, str150, str151, str152, str153, str154, str155, str156, str157, str158, z57, num15, l13, l14, num16, str159, hashMap5, str160, str161, str162, str163, tL_wallPaper5, str164, str165, str166, str167, z58, str168, z59 ? 1 : 0, i36, str139, str140, str141, null, null, e31Var7, z48, i37, z56, i38, i39, str144, str145, z49, str142, z50, z51, z52, z53, z54, str143, num14, z55, bArr5);
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    TLObject tLObject2 = tLObject;
                                                                    if (tLObject2 instanceof e0c) {
                                                                        final TLRPC.TL_attachMenuBot tL_attachMenuBot = ((e0c) tLObject2).bot;
                                                                        boolean z57 = tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu);
                                                                        boolean z58 = tL_attachMenuBot.inactive;
                                                                        final boolean z59 = z57;
                                                                        final Long l13 = l10;
                                                                        final String str146 = str113;
                                                                        final String str147 = str114;
                                                                        final TLRPC.User user3 = user;
                                                                        final fc6 fc6Var10 = fc6Var9;
                                                                        if ((z58 || tL_attachMenuBot.side_menu_disclaimer_needed) && z59) {
                                                                            final int i41 = z47 ? 1 : 0;
                                                                            w2f.a(launchActivity5, new ege() { // from class: od6
                                                                                @Override // ege
                                                                                public final void a(Object obj2) {
                                                                                    String str148 = LaunchActivity.I1;
                                                                                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                                                                    tL_attachMenuBot2.inactive = false;
                                                                                    tL_attachMenuBot2.request_write_access = false;
                                                                                    jad jadVar = new jad();
                                                                                    int i42 = i35;
                                                                                    wp7 w12 = wp7.w1(i42);
                                                                                    jadVar.bot = w12.u1(w12.b2(l13));
                                                                                    jadVar.enabled = true;
                                                                                    jadVar.write_allowed = true;
                                                                                    ConnectionsManager.getInstance(i42).sendRequest(jadVar, new vy0(i42, (byte) 2), 66);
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
                                                                                    launchActivity6.y0(i42, str149, str150, str151, str152, str153, str154, str155, str156, str157, str158, str159, str160, z60, num15, l14, l15, num16, str161, hashMap5, str162, str163, str164, str165, tL_wallPaper5, str166, str167, str168, str169, z61, str170, z62 ? 1 : 0, i36, str139, str140, str141, str146, str147, e31Var7, z48, i37, i38, i39, z49, str142, user3, fc6Var10, z59, true, z50, z51, z52, z53, z54, str143, z55);
                                                                                }
                                                                            }, e31Var7 != null ? new k46(e31Var7, (byte) 5) : null);
                                                                            return;
                                                                        }
                                                                        if (tL_attachMenuBot.request_write_access) {
                                                                            e31Var6 = e31Var7;
                                                                            user2 = user3;
                                                                            str115 = str142;
                                                                            z44 = z49;
                                                                            i33 = i39;
                                                                            i34 = i38;
                                                                        } else {
                                                                            if (!z48) {
                                                                                launchActivity5.y0(i35, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, z45, num12, l11, l12, num13, str129, hashMap4, str130, str131, str132, str133, tL_wallPaper4, str134, str135, str136, str137, z46, str138, z47 ? 1 : 0, i36, str139, str140, str141, str146, str147, e31Var7, z48, i37, i38, i39, z49, str142, user3, fc6Var10, false, false, z50, z51, z52, z53, z54, str143, z55);
                                                                                return;
                                                                            }
                                                                            e31Var6 = e31Var7;
                                                                            user2 = user3;
                                                                            str115 = str142;
                                                                            z44 = z49;
                                                                            i33 = i39;
                                                                            i34 = i38;
                                                                        }
                                                                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                                                        e R = LaunchActivity.R();
                                                                        final TLRPC.User user4 = user2;
                                                                        final e31 e31Var8 = e31Var6;
                                                                        final int i42 = z47 ? 1 : 0;
                                                                        dl.m(R, atomicBoolean, user4, new Runnable() { // from class: pd6
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str148 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                int i43 = launchActivity6.S;
                                                                                Long l14 = l13;
                                                                                k5h.c(i43, l14.longValue());
                                                                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                                                                tL_attachMenuBot2.inactive = false;
                                                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                                tL_attachMenuBot2.request_write_access = !atomicBoolean2.get();
                                                                                jad jadVar = new jad();
                                                                                int i44 = i35;
                                                                                wp7 w12 = wp7.w1(i44);
                                                                                jadVar.bot = w12.u1(w12.b2(l14));
                                                                                jadVar.write_allowed = atomicBoolean2.get();
                                                                                ConnectionsManager.getInstance(i44).sendRequest(jadVar, new vy0(i44, (byte) 1), 66);
                                                                                launchActivity6.y0(i44, str117, str118, str119, str120, str121, str122, str123, str124, str125, str126, str127, str128, z45, num12, l11, l12, num13, str129, hashMap4, str130, str131, str132, str133, tL_wallPaper4, str134, str135, str136, str137, z46, str138, i42 ? 1 : 0, i36, str139, str140, str141, str146, str147, e31Var8, z48, i37, i34, i33, z44, str115, user4, fc6Var10, false, false, z50, z51, z52, z53, z54, str143, z55);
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
                                            launchActivity3.y0(i23, str52, str57, str50, str59, str60, str61, str62, str63, str64, str65, str66, str67, z22, num6, l6, l7, num7, str53, hashMap2, str68, str69, str70, str71, tL_wallPaper2, str72, str73, str74, str54, z21, str55, z23 ? 1 : 0, i24, str75, str76, str77, str56, str82, e31Var4, z24, i20, i21, i25, z25, str80, b22, fc6Var8, false, false, z26, z27, z28, z29, z30, str81, z31);
                                            return;
                                        }
                                        str38 = str61;
                                        str39 = str63;
                                        str40 = str67;
                                        str41 = str58;
                                        launchActivity = launchActivity3;
                                        str37 = str53;
                                        fc6Var5 = fc6Var8;
                                        z14 = z22;
                                        str36 = str82;
                                        i11 = i25;
                                        str43 = str62;
                                        str42 = str64;
                                        e31Var3 = e31Var4;
                                        str44 = str59;
                                        i10 = i23;
                                        if (z25) {
                                            i12 = i10;
                                            str45 = str60;
                                        } else {
                                            i12 = i10;
                                            str45 = str60;
                                            if (xg2.R(wp7.w1(i10).O0(Long.valueOf(-l5.longValue())))) {
                                                launchActivity.x0(l5, fc6Var5, e31Var3, null);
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
                                                        fc6Var6 = fc6Var5;
                                                        final fc6 fc6Var9 = fc6Var6;
                                                        if (str37 == null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putBoolean("onlySelect", true);
                                                            bundle2.putBoolean("cantSendToChannels", true);
                                                            bundle2.putInt("dialogsType", 1);
                                                            bundle2.putString("selectAlertString", oo6.M0(2131745180, null));
                                                            bundle2.putString("selectAlertStringGroup", oo6.M0(2131745181, null));
                                                            yp3 yp3Var2 = new yp3(bundle2);
                                                            yp3Var2.H2 = new oc6(launchActivity2, str37, i13, wp7.w1(i13).b2(l5));
                                                            if (an.S1()) {
                                                                z18 = !launchActivity2.t0.getFragmentStack().isEmpty() && (launchActivity2.t0.getFragmentStack().get(launchActivity2.t0.getFragmentStack().size() + (-1)) instanceof jw6);
                                                                z17 = true;
                                                            } else {
                                                                z17 = true;
                                                                z18 = launchActivity2.s0.getFragmentStack().size() > 1 && (launchActivity2.s0.getFragmentStack().get(launchActivity2.s0.getFragmentStack().size() - 1) instanceof jw6);
                                                            }
                                                            ((ActionBarLayout) launchActivity2.O()).U(yp3Var2, z18, z17);
                                                            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                                                                SecretMediaViewer.d().c(false, false);
                                                            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                                                                PhotoViewer.s0().B(false, true);
                                                            } else if (o.F() && o.u().Z) {
                                                                o.u().l(false, true);
                                                            }
                                                            nub.w();
                                                            nl5 nl5Var = nl5.r5;
                                                            if (nl5Var != null) {
                                                                nl5Var.dismiss();
                                                            }
                                                            z7a z7aVar = z7a.T0;
                                                            if (z7aVar != null) {
                                                                z7aVar.dismiss();
                                                            }
                                                            if (an.S1()) {
                                                                launchActivity2.s0.W(true, true);
                                                                launchActivity2.u0.W(true, true);
                                                            }
                                                            fc6Var4 = fc6Var9;
                                                        } else if (str38 == null && str43 == null) {
                                                            Bundle bundle3 = new Bundle();
                                                            TLRPC.User b23 = wp7.w1(i13).b2(l5);
                                                            final String str83 = str37;
                                                            if (l5.longValue() < 0) {
                                                                final LaunchActivity launchActivity5 = launchActivity2;
                                                                i14 = i13;
                                                                final Integer num9 = num4;
                                                                final TLRPC.Chat O03 = wp7.w1(i13).O0(Long.valueOf(-l5.longValue()));
                                                                if (!z31 || O03.linked_monoforum_id == 0) {
                                                                    num5 = num9;
                                                                    fc6Var7 = fc6Var9;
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
                                                                    if (wp7.w1(i14).O0(Long.valueOf(O03.linked_monoforum_id)) == null) {
                                                                        kxc kxcVar = new kxc();
                                                                        kxcVar.channel = wp7.k1(O03);
                                                                        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i14);
                                                                        final String str86 = str36;
                                                                        final String str87 = str40;
                                                                        final String str88 = str45;
                                                                        final e31 e31Var5 = e31Var3;
                                                                        final String str89 = str41;
                                                                        final int i27 = z23 ? 1 : 0;
                                                                        connectionsManager3.sendRequest(kxcVar, new RequestDelegate() { // from class: qc6
                                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                                String str90 = LaunchActivity.I1;
                                                                                final LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                                final int i28 = i14;
                                                                                final TLRPC.Chat chat2 = O03;
                                                                                final fc6 fc6Var10 = fc6Var9;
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
                                                                                final e31 e31Var6 = e31Var5;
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
                                                                                an.h3(new Runnable() { // from class: ad6
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        String str122 = LaunchActivity.I1;
                                                                                        TLObject tLObject2 = tLObject;
                                                                                        boolean z44 = tLObject2 instanceof tjc;
                                                                                        fc6 fc6Var11 = fc6Var10;
                                                                                        if (!z44) {
                                                                                            try {
                                                                                                fc6Var11.run();
                                                                                                return;
                                                                                            } catch (Exception e4) {
                                                                                                lk4.g(e4, true);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        tjc tjcVar = (tjc) tLObject2;
                                                                                        int i34 = i28;
                                                                                        wp7.w1(i34).q4(tjcVar.users, false);
                                                                                        wp7.w1(i34).j4(tjcVar.chats, false);
                                                                                        ms7.b0(i34).r1(tjcVar.users, tjcVar.chats, false, true);
                                                                                        if (wp7.w1(i34).O0(Long.valueOf(chat2.linked_monoforum_id)) == null) {
                                                                                            try {
                                                                                                fc6Var11.run();
                                                                                                return;
                                                                                            } catch (Exception e5) {
                                                                                                lk4.g(e5, true);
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
                                                                                        launchActivity7.C0(i34, str123, str124, str125, str126, str127, str128, str129, str130, str131, str132, str133, str134, z45, num13, l10, l11, num14, str135, hashMap4, str136, str137, str138, str139, tL_wallPaper4, str140, str141, str142, str143, z46, str144, z47 ? 1 : 0, i29, str113, str114, str115, str116, str117, e31Var6, z35, i30, z36, i31, i32, str118, str119, z37, str120, z38, z39, z40, z41, z42, str121, num12, z43, bArr4);
                                                                                    }
                                                                                });
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    num5 = num9;
                                                                    fc6Var7 = fc6Var9;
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
                                                                fc6Var4 = fc6Var7;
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
                                                                fc6Var4 = fc6Var9;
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
                                                            if (eVar4 == null || wp7.w1(i14).C(bundle3, eVar4, null, null)) {
                                                                boolean z32 = (eVar4 instanceof qx1) && ((qx1) eVar4).a() == j;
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
                                                                    qx1 qx1Var3 = (qx1) eVar4;
                                                                    if (qx1Var3.E8 != 0) {
                                                                        qx1Var3.getMessagesController().T4(str48, qx1Var3.f);
                                                                    } else {
                                                                        qx1Var3.j7 = true;
                                                                        wp7 messagesController = qx1Var3.getMessagesController();
                                                                        TLRPC.User user = qx1Var3.f;
                                                                        qx1Var3.D8 = str48;
                                                                        messagesController.T4(str48, user);
                                                                        qx1Var3.fd(false);
                                                                    }
                                                                } else {
                                                                    if (str49 == null || !z32) {
                                                                        long j3 = -j;
                                                                        TLRPC.Chat O04 = wp7.w1(launchActivity2.S).O0(Long.valueOf(j3));
                                                                        if (z29 || i16 > 0) {
                                                                            try {
                                                                                fc6Var4.run();
                                                                            } catch (Exception e4) {
                                                                                lk4.g(e4, true);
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
                                                                                if (l4.longValue() == aee.h(launchActivity2.S).e()) {
                                                                                    bundle4.putBoolean("my_profile", true);
                                                                                }
                                                                            }
                                                                            e n0 = i16 > 0 ? null : iu0.n0(launchActivity2.S, l4.longValue());
                                                                            ww5 O = launchActivity2.O();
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
                                                                            wp7.w1(i14).s0(j4, num10 == null ? 0 : num10.intValue(), new pe6(launchActivity2, fc6Var4, str91, eVar4, j4, num10, bundle3));
                                                                            return;
                                                                        }
                                                                        Long valueOf = (l3 != null || num5 == null) ? l3 : Long.valueOf(num5.intValue());
                                                                        if (valueOf != null && valueOf.longValue() != 0) {
                                                                            launchActivity2.m0(j, num5, null, num8, bArr4, new rc6(fc6Var4, (byte) 0), 0, -1);
                                                                            return;
                                                                        }
                                                                        fc6 fc6Var10 = fc6Var4;
                                                                        Bundle j5 = cz6.j(j3, "chat_id");
                                                                        if (str46 != null) {
                                                                            j5.putString("voicechat", str46);
                                                                        }
                                                                        if (z21) {
                                                                            j5.putBoolean("videochat", true);
                                                                        }
                                                                        launchActivity2.u0(h2e.O0(launchActivity2, j5));
                                                                        try {
                                                                            fc6Var10.run();
                                                                            return;
                                                                        } catch (Exception e5) {
                                                                            lk4.g(e5, true);
                                                                            return;
                                                                        }
                                                                    }
                                                                    qx1 qx1Var4 = (qx1) eVar4;
                                                                    qx1Var4.getClass();
                                                                    f0d f0dVar = new f0d();
                                                                    f0dVar.username = str49;
                                                                    qx1Var4.getConnectionsManager().sendRequest(f0dVar, new rp1(qx1Var4, (byte) 5));
                                                                }
                                                            }
                                                        } else {
                                                            int i30 = i13;
                                                            fc6Var4 = fc6Var9;
                                                            TLRPC.User b24 = wp7.w1(i30).b2(l5);
                                                            if (b24 == null || (b24.bot && b24.bot_nochats)) {
                                                                try {
                                                                    if (arrayList3.isEmpty()) {
                                                                        return;
                                                                    }
                                                                    w51.b0((e) arrayList3.get(arrayList3.size() - 1)).t(oo6.M0(2131753063, null), null).j();
                                                                    return;
                                                                } catch (Exception e6) {
                                                                    lk4.g(e6, true);
                                                                    return;
                                                                }
                                                            }
                                                            Bundle k = jl4.k(2, "onlySelect", "dialogsType", true);
                                                            k.putBoolean("resetDelegate", false);
                                                            k.putBoolean("closeFragment", false);
                                                            k.putBoolean("allowGroups", str38 != null);
                                                            k.putBoolean("allowChannels", str43 != null);
                                                            String str92 = TextUtils.isEmpty(str38) ? TextUtils.isEmpty(str43) ? null : str43 : str38;
                                                            yp3 yp3Var3 = new yp3(k);
                                                            yp3Var3.H2 = new pc6(launchActivity2, i30, b24, str39, str92, yp3Var3);
                                                            launchActivity2.u0(yp3Var3);
                                                        }
                                                    } else if (l5.longValue() < 0) {
                                                        fc6 fc6Var11 = fc6Var5;
                                                        int A0 = launchActivity4.A0(i12, fc6Var11, num6, num7, l7, null, null, wp7.w1(i12).O0(Long.valueOf(-l5.longValue())), null, null, 0, -1);
                                                        iArr2[0] = A0;
                                                        if (A0 != 0) {
                                                            return;
                                                        }
                                                        z12 = true;
                                                        fc6Var4 = fc6Var11;
                                                    }
                                                }
                                                fc6Var6 = fc6Var5;
                                                launchActivity2 = launchActivity4;
                                                arrayList3 = arrayList5;
                                                num4 = num6;
                                                l3 = l7;
                                                i13 = i12;
                                                final fc6 fc6Var92 = fc6Var6;
                                                if (str37 == null) {
                                                }
                                            } else {
                                                TLRPC.User b25 = wp7.w1(i12).b2(l5);
                                                if (b25 == null || !b25.bot) {
                                                    z19 = true;
                                                    r13 = 0;
                                                    b0 = w51.b0((e) w50.g(1, arrayList5));
                                                    i17 = 2131752929;
                                                } else if (b25.bot_attach_menu) {
                                                    long longValue5 = l5.longValue();
                                                    b4d b4dVar2 = new b4d();
                                                    wp7 w12 = wp7.w1(i12);
                                                    b4dVar2.bot = w12.u1(w12.b2(l5));
                                                    ConnectionsManager.getInstance(i12).sendRequest(b4dVar2, new pu0(launchActivity, i12, str36, str77, b25, str75, longValue5));
                                                    z19 = true;
                                                    fc6Var4 = fc6Var5;
                                                    z12 = z19;
                                                } else {
                                                    z19 = true;
                                                    b0 = w51.b0((e) w50.g(1, arrayList5));
                                                    i17 = 2131753064;
                                                    r13 = 0;
                                                }
                                                uwb.v(r13, i17, b0, r13);
                                                fc6Var4 = fc6Var5;
                                                z12 = z19;
                                            }
                                            fc6Var4.run();
                                            return;
                                        }
                                        TLRPC.User b26 = wp7.w1(i12).b2(l5);
                                        if (b26 != null && b26.bot) {
                                            wp7.w1(i12).N3(null, b26, str36, 0, e31Var3, z26, z27);
                                        }
                                        fc6Var4 = fc6Var5;
                                        z12 = true;
                                        fc6Var4.run();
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
                                    e31Var3 = e31Var4;
                                }
                                str44 = str59;
                                i10 = i23;
                                fc6Var5 = fc6Var8;
                                i11 = i25;
                                if (z25) {
                                }
                                if (str36 != null) {
                                }
                                z12 = true;
                                fc6Var4.run();
                                return;
                            }
                            fc6Var4.run();
                            return;
                        } catch (Exception e7) {
                            lk4.g(e7, z12);
                            return;
                        }
                        fc6Var4 = fc6Var8;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof qx1) {
                                ((qx1) R).ec();
                            }
                            Typeface typeface = an.a;
                            try {
                                Double.parseDouble(str52);
                                z13 = true;
                            } catch (NumberFormatException unused2) {
                                z13 = false;
                            }
                            if (z13) {
                                w51.b0(R).t(oo6.M0(2131747750, null), null).j();
                            } else {
                                w51.b0(R).t(oo6.M0(2131747703, null), null).j();
                            }
                        }
                        z12 = true;
                    }
                };
                e31Var2 = e31Var2;
                e2.a(str, str31, egeVar);
                iArr = iArr2;
                dfVar = dfVar4;
                b = 0;
                fc6Var = null;
                if (iArr[b] != 0) {
                }
            }
        }
        i7 = i;
        b = 0;
        iArr = iArr2;
        fc6Var = null;
        dfVar = dfVar4;
        if (iArr[b] != 0) {
        }
    }

    public final void D(int i) {
        Q1 = this;
        Set set = l90.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - pwa.F) >= 86400) {
            pwa.F = currentTimeMillis;
            Utilities.f.b(new bf(currentTimeMillis, (Object) gk4.k(4), (byte) 6));
        }
        if (z31.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - pwa.G) >= 3600) {
                pwa.G = currentTimeMillis2;
                Utilities.f.b(new wy0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT < 26 || i != 0) && !this.C1) {
            Utilities.e.c(new cz1(this, i, (byte) 2), 2000L);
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
                    if (eVar instanceof qx1) {
                        qx1 qx1Var = (qx1) eVar;
                        qx1Var.r5 = true;
                        qx1Var.s5 = true;
                    }
                    eVar.onPause();
                    eVar.onFragmentDestroy();
                    eVar.setParentLayout(null);
                    fragmentStack.remove(eVar);
                    this.s0.b(-1, eVar);
                }
                xe8 xe8Var = this.C0;
                if (xe8Var == null || xe8Var.b.getVisibility() != 0) {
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
                if (eVar2 instanceof qx1) {
                    qx1 qx1Var2 = (qx1) eVar2;
                    qx1Var2.r5 = true;
                    qx1Var2.s5 = true;
                }
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                eVar2.setParentLayout(null);
                fragmentStack2.remove(eVar2);
                this.u0.b(-1, eVar2);
            }
            xe8 xe8Var2 = this.C0;
            if (xe8Var2 == null || xe8Var2.b.getVisibility() != 0) {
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
            xe6 xe6Var = new xe6(this, this);
            this.v0 = xe6Var;
            ux3 ux3Var = this.B0;
            if (indexOfChild != -1) {
                ux3Var.addView(xe6Var, indexOfChild, hyg.c(-1.0f, -1));
            } else {
                ux3Var.addView(xe6Var, hyg.c(-1.0f, -1));
            }
            tb1 tb1Var = new tb1(this, null);
            this.x0 = tb1Var;
            tb1Var.setOccupyStatusBar(false);
            this.x0.O(fqd.q0());
            this.v0.addView(this.x0, hyg.w(-1, -1));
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
            ux3 ux3Var2 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild != -1) {
                ux3Var2.addView(actionBarLayout3.getView(), indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                ux3Var2.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        btg.a(this, pwa.t1, false);
    }

    public final void G() {
        ActionBarLayout actionBarLayout;
        if (this.s0 == null || this.o1 || !aee.h(this.S).o()) {
            return;
        }
        boolean z = d3b.n(this.S).a;
        List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
        boolean z2 = !fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof x2b);
        if (!z2 && an.S1() && (actionBarLayout = this.t0) != null) {
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
            z2 = fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof x2b);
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
            this.s0.b(-3, z ? new x2b(null) : new jw6());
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
            lk4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        ox1 ox1Var;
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
                z4 = fr2.h(fqd.v0(null, fqd.m8, true)) > 0.699999988079071d;
            }
            an.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            int v0 = (eVar == null || !z) ? fqd.v0(null, fqd.U6, true) : eVar.getNavigationBarColor();
            if (eVar instanceof qx1) {
                qx1 qx1Var = (qx1) eVar;
                if (!qx1Var.Oc || (qx1Var.w.s != 1 && ((ox1Var = qx1Var.Na) == null || !ox1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                m94 v = this.s0.v();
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

    @Override // sp3
    public final boolean I() {
        ArrayList arrayList = this.Y;
        return (arrayList != null && arrayList.size() == 1) || this.V != null;
    }

    public final void I0(s15 s15Var) {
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
        if (w51.a(eVar)) {
            s15Var.a(w51.b0(eVar)).j();
        }
    }

    public final void J(boolean z) {
        vg2 vg2Var;
        long j;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = false;
        if (sharedInstance == null || (vg2Var = sharedInstance.groupCall) == null) {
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
            j = aee.h(this.S).n;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vg2Var.d.f(j);
        boolean z4 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted) ? false : true;
        if (z4 && groupCallParticipant.raise_hand_rating != 0) {
            z2 = true;
        }
        this.p0 = z2;
        if (z || !z3 || z2 || z4 || nl5.r5 != null) {
            return;
        }
        O0(38);
    }

    public final void J0() {
        boolean z;
        byte b;
        boolean z2;
        lo6 lo6Var;
        if (!aee.h(this.S).o()) {
            return;
        }
        try {
            if (this.K0 || org.telegram.messenger.a.x) {
                return;
            }
            String string = wp7.g1().getString("language_showed2", "");
            final String str = wp7.w1(this.S).y3;
            if (string.equals(str)) {
                if (z31.a) {
                    lk4.b("alert already showed for ".concat(string));
                    return;
                }
                return;
            }
            final lo6[] lo6VarArr = new lo6[2];
            byte b2 = 0;
            String str2 = str.contains("-") ? str.split("-")[0] : str;
            String str3 = "in".equals(str2) ? "id" : "iw".equals(str2) ? "he" : "jw".equals(str2) ? "jv" : null;
            int i = 0;
            while (true) {
                if (i >= oo6.D0().J.size()) {
                    b = b2;
                    z2 = true;
                    break;
                }
                try {
                    lo6 lo6Var2 = (lo6) oo6.D0().J.get(i);
                    b = b2;
                    z2 = true;
                    z2 = true;
                    try {
                        if (lo6Var2.c.equals("en")) {
                            lo6VarArr[b] = lo6Var2;
                        }
                        if (lo6Var2.c.replace("_", "-").equals(str) || lo6Var2.c.equals(str2) || lo6Var2.c.equals(str3)) {
                            lo6VarArr[1] = lo6Var2;
                        }
                        if (lo6VarArr[b] != null && lo6VarArr[1] != null) {
                            break;
                        }
                        i++;
                        b2 = b;
                    } catch (Exception e) {
                        e = e;
                        z = z2;
                        lk4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    z = z2;
                    lk4.g(e, z);
                    return;
                }
            }
            lo6 lo6Var3 = lo6VarArr[b];
            if (lo6Var3 == null || (lo6Var = lo6VarArr[z2 ? 1 : 0]) == null || lo6Var3 == lo6Var) {
                return;
            }
            if (z31.a) {
                lk4.b("show lang alert for " + lo6VarArr[b].b() + " and " + lo6VarArr[z2 ? 1 : 0].b());
            }
            this.L0 = null;
            this.M0 = null;
            boolean z3 = z2 ? 1 : 0;
            this.K0 = z3;
            a2d a2dVar = new a2d();
            a2dVar.lang_pack = "android";
            a2dVar.lang_code = lo6VarArr[z3 ? 1 : 0].c();
            a2dVar.keys.add("English");
            a2dVar.keys.add("ChooseYourLanguage");
            a2dVar.keys.add("ChooseYourLanguageOther");
            a2dVar.keys.add("ChangeLanguageLater");
            final byte b3 = b;
            ConnectionsManager.getInstance(this.S).sendRequest(a2dVar, new RequestDelegate(this) { // from class: xd6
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
                            final lo6[] lo6VarArr2 = lo6VarArr;
                            final String str5 = str;
                            an.h3(new Runnable() { // from class: le6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    String str6 = str5;
                                    lo6[] lo6VarArr3 = lo6VarArr2;
                                    HashMap hashMap2 = hashMap;
                                    LaunchActivity launchActivity2 = launchActivity;
                                    switch (b5) {
                                        case 0:
                                            String str7 = LaunchActivity.I1;
                                            launchActivity2.M0 = hashMap2;
                                            if (launchActivity2.L0 != null) {
                                                launchActivity2.K0(lo6VarArr3[1], lo6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity2.L0 = hashMap2;
                                            if (launchActivity2.M0 != null) {
                                                launchActivity2.K0(lo6VarArr3[1], lo6VarArr3[0], str6);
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
                            final lo6[] lo6VarArr3 = lo6VarArr;
                            final String str7 = str;
                            an.h3(new Runnable() { // from class: le6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    lo6[] lo6VarArr32 = lo6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(lo6VarArr32[1], lo6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(lo6VarArr32[1], lo6VarArr32[0], str62);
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
            a2d a2dVar2 = new a2d();
            a2dVar2.lang_pack = "android";
            a2dVar2.lang_code = lo6VarArr[b3].c();
            a2dVar2.keys.add("English");
            a2dVar2.keys.add("ChooseYourLanguage");
            a2dVar2.keys.add("ChooseYourLanguageOther");
            a2dVar2.keys.add("ChangeLanguageLater");
            final byte b4 = 1;
            ConnectionsManager.getInstance(this.S).sendRequest(a2dVar2, new RequestDelegate(this) { // from class: xd6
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
                            final lo6[] lo6VarArr2 = lo6VarArr;
                            final String str5 = str;
                            an.h3(new Runnable() { // from class: le6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b42;
                                    String str62 = str5;
                                    lo6[] lo6VarArr32 = lo6VarArr2;
                                    HashMap hashMap22 = hashMap;
                                    LaunchActivity launchActivity22 = launchActivity;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(lo6VarArr32[1], lo6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(lo6VarArr32[1], lo6VarArr32[0], str62);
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
                            final lo6[] lo6VarArr3 = lo6VarArr;
                            final String str7 = str;
                            an.h3(new Runnable() { // from class: le6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    lo6[] lo6VarArr32 = lo6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(lo6VarArr32[1], lo6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(lo6VarArr32[1], lo6VarArr32[0], str62);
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
    public final void K0(lo6 lo6Var, lo6 lo6Var2, String str) {
        boolean z;
        boolean z2;
        int i;
        lo6 lo6Var3;
        lo6 lo6Var4;
        int i2;
        boolean z3 = true;
        try {
            this.K0 = false;
            lo6 lo6Var5 = lo6Var;
            if (!lo6Var5.j) {
                try {
                    if (!oo6.D0().B.h()) {
                        z2 = false;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = U(2131752031, "ChooseYourLanguage", this.L0);
                        dfVar.W = U(2131752031, "ChooseYourLanguage", this.M0);
                        LinearLayout linearLayout = new LinearLayout(this);
                        linearLayout.setOrientation(1);
                        vb6[] vb6VarArr = new vb6[2];
                        String U = U(2131751050, "English", this.L0);
                        if (z2) {
                            lo6Var3 = lo6Var2;
                            lo6Var4 = lo6Var5;
                        } else {
                            lo6Var4 = lo6Var2;
                            lo6Var3 = lo6Var5;
                        }
                        lo6[] lo6VarArr = {lo6Var3, lo6Var4};
                        if (!z2) {
                            lo6Var5 = lo6Var2;
                        }
                        lo6[] lo6VarArr2 = {lo6Var5};
                        i2 = 0;
                        for (i = 2; i2 < i; i = 2) {
                            vb6 vb6Var = new vb6(this);
                            vb6VarArr[i2] = vb6Var;
                            lo6 lo6Var6 = lo6VarArr[i2];
                            String str2 = lo6Var6 == lo6Var2 ? U : null;
                            vb6Var.b.setText(str2 != null ? str2 : lo6Var6.a);
                            vb6Var.c.setText(lo6Var6.b);
                            vb6Var.e = lo6Var6;
                            vb6Var.d = z3;
                            vb6VarArr[i2].setTag(Integer.valueOf(i2));
                            vb6 vb6Var2 = vb6VarArr[i2];
                            int i3 = fqd.C5;
                            hrd.R(vb6Var2, fqd.d0(fqd.v0(null, i3, false), 2, -1), null, hrd.M(i3), null);
                            vb6VarArr[i2].a.a(i2 == 0, false);
                            linearLayout.addView(vb6VarArr[i2], hyg.o(-1, 50));
                            vb6VarArr[i2].setOnClickListener(new h46(lo6VarArr2, vb6VarArr, (byte) 5));
                            i2++;
                            z3 = true;
                        }
                        vb6 vb6Var3 = new vb6(this);
                        String U2 = U(2131752030, "ChooseYourLanguageOther", this.L0);
                        String U3 = U(2131752030, "ChooseYourLanguageOther", this.M0);
                        vb6Var3.b.setText(U2);
                        vb6Var3.c.setText(U3);
                        vb6Var3.a.a(false, false);
                        vb6Var3.e = null;
                        vb6Var3.d = false;
                        int i4 = fqd.C5;
                        f3a d0 = fqd.d0(fqd.v0(null, i4, false), 2, -1);
                        drd M = hrd.M(i4);
                        vb6Var3.setBackground(d0);
                        hrd.j(vb6Var3, d0, null, M, null);
                        vb6Var3.setOnClickListener(new s75(this, (byte) 22));
                        linearLayout.addView(vb6Var3, hyg.o(-1, 50));
                        alertDialog$Builder.n(linearLayout);
                        alertDialog$Builder.g(oo6.M0(2131747396, null), new i04(this, lo6VarArr2, (byte) 17));
                        this.J0 = G0(alertDialog$Builder);
                        wp7.g1().edit().putString("language_showed2", str).commit();
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    lk4.g(e, z);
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
            vb6[] vb6VarArr2 = new vb6[2];
            String U4 = U(2131751050, "English", this.L0);
            if (z2) {
            }
            lo6[] lo6VarArr3 = {lo6Var3, lo6Var4};
            if (!z2) {
            }
            lo6[] lo6VarArr22 = {lo6Var5};
            i2 = 0;
            while (i2 < i) {
            }
            vb6 vb6Var32 = new vb6(this);
            String U22 = U(2131752030, "ChooseYourLanguageOther", this.L0);
            String U32 = U(2131752030, "ChooseYourLanguageOther", this.M0);
            vb6Var32.b.setText(U22);
            vb6Var32.c.setText(U32);
            vb6Var32.a.a(false, false);
            vb6Var32.e = null;
            vb6Var32.d = false;
            int i42 = fqd.C5;
            f3a d02 = fqd.d0(fqd.v0(null, i42, false), 2, -1);
            drd M2 = hrd.M(i42);
            vb6Var32.setBackground(d02);
            hrd.j(vb6Var32, d02, null, M2, null);
            vb6Var32.setOnClickListener(new s75(this, (byte) 22));
            linearLayout2.addView(vb6Var32, hyg.o(-1, 50));
            alertDialog$Builder2.n(linearLayout2);
            alertDialog$Builder2.g(oo6.M0(2131747396, null), new i04(this, lo6VarArr22, (byte) 17));
            this.J0 = G0(alertDialog$Builder2);
            wp7.g1().edit().putString("language_showed2", str).commit();
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    public final void L0(boolean z, boolean z2, int i, int i2, ag3 ag3Var) {
        if (this.B0 == null || isFinishing()) {
            return;
        }
        if (this.C0 == null) {
            this.C0 = new xe8(this);
        }
        pwa.v = true;
        int i3 = 0;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        nub.w();
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null && hh7Var.s4()) {
            MediaController.x().l(true, true, false, false);
        }
        this.C0.show();
        we8 we8Var = this.C0.b;
        ArrayList arrayList = this.D0;
        arrayList.isEmpty();
        we8Var.m(z2, i, i2, new fc6(this, ag3Var, (byte) 5));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ve8 ve8Var = (ve8) arrayList.get(i4);
            if (z) {
                arrayList.size();
            }
            ve8Var.m(z2, i, i2, null);
        }
        pwa.A = true;
        lf lfVar = new lf(this, (byte) 4);
        this.C0.b.setDelegate(lfVar);
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((ve8) obj).setDelegate(lfVar);
        }
        try {
            o48.n(aee.w0).Y();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Type inference failed for: r13v3, types: [oo6] */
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
        wp7 w1 = wp7.w1(this.S);
        a03 r = a03.r(this.S);
        ArrayList arrayList = new ArrayList(r.i0);
        ArrayList arrayList2 = new ArrayList();
        String str4 = null;
        boolean z = false;
        if (str2 != null) {
            String i = wm8.i(str2, false);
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
                            String S0 = oo6.D0().S0(lowerCase, true, false);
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
                                    strArr2[z ? 1 : 0] = a03.m(z ? 1 : 0, b2.first_name, b2.last_name).toLowerCase();
                                    String S02 = oo6.D0().S0(strArr2[z ? 1 : 0], r7, z);
                                    strArr2[r7] = S02;
                                    if (strArr2[z ? 1 : 0].equals(S02)) {
                                        strArr2[r7] = str4;
                                    }
                                    if (nee.B(b2)) {
                                        strArr2[2] = oo6.M0(2131745828, str4).toLowerCase();
                                    } else if (b2.self) {
                                        strArr2[2] = oo6.M0(2131745463, str4).toLowerCase();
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
                                                String p = nee.p(b2);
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
        if ((dialog == null || !dialog.isShowing()) && !pwa.A) {
            int i = this.S;
            d3b n = d3b.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T == null || T.getParentActivity() == null || (T instanceof x2b)) {
                return;
            }
            TLRPC.User f = aee.h(i).f();
            String k = (f == null || TextUtils.isEmpty(f.phone)) ? "" : uwb.k(new StringBuilder("+"), f.phone, wm8.g());
            byte b = 1;
            if (n.p() && !this.r1) {
                this.r1 = true;
                this.p1 = x2b.k0(T);
                return;
            }
            int B = n.B();
            if (B == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131744865, null);
                alertDialog$Builder.a.X = an.X2(oo6.a0(null, null, 2131744866, k));
                alertDialog$Builder.j(oo6.M0(2131744867, null), new ae6(this, i, b));
                alertDialog$Builder.g(oo6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder.a);
                this.p1 = showDialog;
            } else {
                if (B != 1) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder2.a.V = oo6.M0(2131744856, null);
                alertDialog$Builder2.a.X = oo6.M0(2131744857, null);
                alertDialog$Builder2.j(oo6.M0(2131744852, null), new i6(T, (byte) 4));
                alertDialog$Builder2.g(oo6.M0(2131744872, null), null);
                showDialog = T.showDialog(alertDialog$Builder2.a);
                this.p1 = showDialog;
            }
            if (showDialog != null) {
                n.M = false;
                n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                Utilities.d.b(new y2b(n, (byte) 12));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i, TLRPC.TL_help_termsOfService tL_help_termsOfService) {
        Object[] objArr = 0;
        if (this.E0 == null) {
            final smd smdVar = new smd(this);
            hrd.h(fqd.X5, null, smdVar);
            LinearLayout linearLayout = new LinearLayout(this);
            final byte b = 1;
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.logo_middle);
            linearLayout.addView(imageView, hyg.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = fqd.A6;
            jl4.w(textView, i2, null, 1, 17.0f);
            textView.setText(oo6.M0(2131746348, null));
            linearLayout.addView(textView, hyg.t(-2, -2, 3, 0, 20, 0, 0));
            nj6 nj6Var = new nj6(this, null);
            smdVar.a = nj6Var;
            hrd.X(nj6Var, i2, null);
            hrd.G(nj6Var, fqd.D6, null);
            nj6Var.setTextSize(1, 15.0f);
            nj6Var.setOnLinkPressListener(new d19(smdVar, b));
            nj6Var.setGravity(51);
            nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
            linearLayout.addView(nj6Var, hyg.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            smdVar.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            smdVar.addView(scrollView, hyg.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            smdVar.addView(linearLayout2, hyg.e(-1, -2, 80));
            y71 y71Var = new y71(null, this, true);
            y71Var.e();
            y71Var.setRoundRadius(24);
            y71Var.i(oo6.M0(2131751527, null), false, true);
            linearLayout2.addView(y71Var, hyg.m(1.0f, 0, 48, 0, 8, 0));
            final Object[] objArr2 = objArr == true ? 1 : 0;
            y71Var.setOnClickListener(new View.OnClickListener() { // from class: pmd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr2;
                    smd smdVar2 = smdVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = oo6.M0(2131743647, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            alertDialog$Builder.j(oo6.M0(2131751525, null), new qmd(smdVar2, b3));
                            alertDialog$Builder.g(oo6.M0(2131753710, null), null);
                            dfVar.X = oo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (smdVar2.c.min_age_confirm == 0) {
                                smdVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = oo6.M0(2131743427, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.j(oo6.M0(2131754259, null), new qmd(smdVar2, (byte) 1));
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                dfVar2.X = oo6.a0("TosAgeText", null, 2131743428, oo6.G(smdVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            y71 y71Var2 = new y71(null, this, true);
            y71Var2.setRoundRadius(24);
            y71Var2.i(oo6.M0(2131754712, null), false, true);
            linearLayout2.addView(y71Var2, hyg.m(1.0f, 0, 48, 8, 0, 0));
            y71Var2.setOnClickListener(new View.OnClickListener() { // from class: pmd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    smd smdVar2 = smdVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = oo6.M0(2131743647, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            alertDialog$Builder.j(oo6.M0(2131751525, null), new qmd(smdVar2, b3));
                            alertDialog$Builder.g(oo6.M0(2131753710, null), null);
                            dfVar.X = oo6.M0(2131743424, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (smdVar2.c.min_age_confirm == 0) {
                                smdVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = oo6.M0(2131743427, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                alertDialog$Builder2.j(oo6.M0(2131754259, null), new qmd(smdVar2, (byte) 1));
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                dfVar2.X = oo6.a0("TosAgeText", null, 2131743428, oo6.G(smdVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            View view = new View(this);
            hrd.h(fqd.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            smdVar.addView(view, layoutParams);
            mv mvVar = new mv((Object) smdVar, (Object) linearLayout2, (Object) layoutParams, (Object) view, (byte) 26);
            WeakHashMap weakHashMap = dme.a;
            vle.i(smdVar, mvVar);
            this.E0 = smdVar;
            smdVar.setAlpha(0.0f);
            this.B0.addView(this.E0, hyg.c(-1.0f, -1));
            this.E0.setDelegate(new me6(this));
        }
        TLRPC.TL_help_termsOfService tL_help_termsOfService2 = aee.h(i).d0;
        if (tL_help_termsOfService2 != tL_help_termsOfService && (tL_help_termsOfService2 == null || !tL_help_termsOfService2.id.data.equals(tL_help_termsOfService.id.data))) {
            aee.h(i).d0 = tL_help_termsOfService;
            aee.h(i).u(false);
        }
        smd smdVar2 = this.E0;
        if (smdVar2.getVisibility() != 0) {
            smdVar2.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_termsOfService.text);
        hh7.b(spannableStringBuilder, tL_help_termsOfService.entities, false, false, false, false, 0);
        int M = an.M(10.0f);
        int M2 = an.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        b41 b41Var = new b41(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(b41Var, i4, i5, 33);
                    }
                }
            }
        }
        smdVar2.a.setText(spannableStringBuilder);
        smdVar2.c = tL_help_termsOfService;
        smdVar2.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(an.F).setListener(null).start();
    }

    public final ww5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        return !arrayList.isEmpty() ? (ww5) w50.g(1, arrayList) : actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || this.h0.isEmpty() || sharedInstance.groupCall == null) {
            return;
        }
        TLRPC.Chat chat = sharedInstance.getChat();
        org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
        if (eVar instanceof jw6) {
            eVar = ((jw6) eVar).k0();
        }
        UndoView undoView = null;
        if (eVar instanceof qx1) {
            qx1 qx1Var = (qx1) eVar;
            if (chat != null && qx1Var.a() == (-chat.id)) {
                chat = null;
            }
            qx1Var.o6();
            undoView = qx1Var.R3;
        } else if (eVar instanceof yp3) {
            undoView = ((yp3) eVar).D3();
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
        Q0(i, new we5((byte) 22));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        return vu6.N1(this.S, false).getInt("currentViewNum", 0) != 0 ? new vu6() : new m46();
    }

    public final void Q0(int i, f45 f45Var) {
        if (i == aee.w0 || !aee.q(i)) {
            return;
        }
        this.o1 = true;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        aee.w0 = i;
        aee.h(0).u(false);
        B();
        q28.e().k(q28.l4, Integer.valueOf(i));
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
        this.s0.b(-3, (jw6) f45Var.k(null));
        this.s0.W(true, true);
        if (an.S1()) {
            this.t0.W(true, true);
            this.u0.W(true, true);
        }
        if (!org.telegram.messenger.a.x) {
            ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        }
        if (aee.h(i).d0 != null) {
            N0(i, aee.h(i).d0);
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
            tc6 tc6Var = (connectionState == 1 || connectionState == 4) ? new tc6(this, (byte) 8) : null;
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = tc6Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, tc6Var);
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
    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, e31 r134, boolean r135, boolean r136) {
        /*
            Method dump skipped, instructions count: 17148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, e31, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, TLRPC.User user, String str, e31 e31Var) {
        wp7 w1 = wp7.w1(i);
        b0d b0dVar = new b0d();
        b0dVar.user_id = w1.u1(user);
        b0dVar.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(b0dVar, new oc((byte) 0), new bg5(this, e31Var, w1, i, user));
    }

    @Override // sw5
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
                        if (!(eVar instanceof jw6)) {
                            if (eVar instanceof yp3) {
                                yp3 yp3Var = (yp3) eVar;
                                if (yp3Var.R3() && !yp3Var.N3()) {
                                    j3 = 0;
                                    if (yp3Var.d3 != 0) {
                                        if (!(eVar instanceof qx1)) {
                                            qx1 qx1Var = (qx1) eVar;
                                            if (!qx1Var.f8()) {
                                                arrayList2.add(eVar);
                                                if (j4 == j3) {
                                                    j4 = qx1Var.a();
                                                    j = qx1Var.c();
                                                }
                                            }
                                        }
                                        arrayList.add(eVar);
                                    }
                                }
                            }
                            j3 = 0;
                            if (!(eVar instanceof qx1)) {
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
                        if (obj3 instanceof jw6) {
                            obj3 = ((jw6) obj3).Q;
                        }
                        if (obj3 instanceof yp3) {
                            yp3 yp3Var2 = (yp3) obj3;
                            if (yp3Var2.R3()) {
                                ls7 ls7Var = yp3Var2.u2;
                                ls7Var.a = j2;
                                ls7Var.b = j;
                                xp3[] xp3VarArr = yp3Var2.i0;
                                if (xp3VarArr != null) {
                                    for (xp3 xp3Var : xp3VarArr) {
                                        if (xp3Var.a() && an.S1()) {
                                            xp3Var.d.s = ls7Var.a;
                                        }
                                    }
                                    int i3 = wp7.A5;
                                    yp3Var2.O5(512, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // sw5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (an.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        ww5[] ww5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            ww5 ww5Var = ww5VarArr[i];
            if (ww5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) ww5Var).C();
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
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String[] strArr;
        char c;
        org.telegram.ui.ActionBar.e eVar;
        z7a z7aVar;
        nl5 nl5Var;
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
        if (i == q28.J2) {
            while (true) {
                if (b2 >= 4) {
                    b2 = -1;
                    break;
                } else if (aee.h(b2 == true ? 1 : 0).o()) {
                    break;
                } else {
                    b2 = (b2 == true ? 1 : 0) + 1;
                }
            }
            smd smdVar = this.E0;
            if (smdVar != null) {
                smdVar.setVisibility(8);
            }
            if (b2 != -1) {
                P0(b2);
                return;
            }
            nu9.h0(true);
            K();
            this.s0.Y();
            if (an.S1()) {
                this.t0.Y();
                this.u0.Y();
            }
            m46 m46Var = new m46();
            m46Var.R = true;
            u0(m46Var);
            return;
        }
        if (i == q28.h3 || i == q28.i3) {
            G();
            return;
        }
        if (i == q28.j3) {
            M0();
            return;
        }
        if (i == q28.t3) {
            Long l = (Long) objArr[0];
            l.getClass();
            x0(l, null, null, objArr.length > 1 ? (vf2) objArr[1] : null);
            return;
        }
        if (i == q28.t4) {
            if (objArr[0] != this) {
                f0();
                finish();
                return;
            }
            return;
        }
        if (i == q28.V1) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.g0 != connectionState) {
                if (z31.a) {
                    lk4.b("switch to state " + connectionState);
                }
                this.g0 = connectionState;
                R0();
                return;
            }
            return;
        }
        if (i == q28.l0 || i == q28.f5) {
            return;
        }
        byte b3 = 3;
        if (i == q28.O0) {
            Integer num = (Integer) objArr[0];
            if (num.intValue() != 6) {
                if (num.intValue() != 3 || this.H0 == null) {
                    if (num.intValue() == 4) {
                        N0(i2, (TLRPC.TL_help_termsOfService) objArr[1]);
                        return;
                    }
                    org.telegram.ui.ActionBar.e eVar2 = !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, this.h0) : null;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    alertDialog$Builder.a.V = oo6.M0(R.string.AppName, null);
                    if (eVar2 != null) {
                        HashMap hashMap = new HashMap();
                        int i4 = fqd.F5;
                        hashMap.put("info1", Integer.valueOf(eVar2.getThemedColor(i4)));
                        hashMap.put("info2", Integer.valueOf(eVar2.getThemedColor(i4)));
                        alertDialog$Builder.l(R.raw.not_available, 52, eVar2.getThemedColor(i4), hashMap);
                        alertDialog$Builder.m(i4, eVar2.getResourceProvider());
                        alertDialog$Builder.a.a0 = true;
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        alertDialog$Builder.g(oo6.M0(2131747965, null), new ae6(this, i2, b2));
                    }
                    if (num.intValue() == 5) {
                        alertDialog$Builder.a.X = oo6.M0(2131747694, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                    } else if (num.intValue() == 0) {
                        alertDialog$Builder.a.X = oo6.M0(2131747696, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                    } else if (num.intValue() == 1) {
                        alertDialog$Builder.f(oo6.M0(2131747695, null));
                        alertDialog$Builder.j(oo6.L0(2131747396), null);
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
                                valueOf.setSpan(new t51(this, (byte) 7), indexOf, indexOf2 - 1, 33);
                            }
                        }
                        alertDialog$Builder.f(valueOf);
                        if (str.startsWith("AUTH_KEY_DROP_")) {
                            alertDialog$Builder.j(oo6.L0(2131752532), null);
                            alertDialog$Builder.g(oo6.L0(2131748382), new lf(this, b3));
                        } else if (str.startsWith("PREMIUM_")) {
                            alertDialog$Builder.k(oo6.L0(2131743680));
                            alertDialog$Builder.j(oo6.L0(2131747396), null);
                        } else {
                            alertDialog$Builder.j(oo6.L0(2131747396), null);
                        }
                    } else if (num.intValue() == 3) {
                        alertDialog$Builder.k(oo6.L0(2131746175));
                        alertDialog$Builder.f(oo6.L0(2131743227));
                        alertDialog$Builder.j(oo6.L0(2131747396), null);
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
        if (i == q28.T0) {
            HashMap hashMap2 = (HashMap) objArr[0];
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            alertDialog$Builder2.k(oo6.L0(R.string.AppName));
            alertDialog$Builder2.j(oo6.L0(2131747396), null);
            alertDialog$Builder2.g(oo6.L0(2131744977), new wg((Object) this, (Object) hashMap2, i2, (byte) 7));
            alertDialog$Builder2.f(oo6.L0(2131744978));
            if (this.h0.isEmpty()) {
                return;
            }
            ((org.telegram.ui.ActionBar.e) w50.g(1, this.h0)).showDialog(alertDialog$Builder2.a);
            return;
        }
        if (i == q28.I4) {
            tb1 tb1Var = this.x0;
            if (tb1Var != null) {
                tb1Var.O(fqd.q0());
                return;
            }
            return;
        }
        if (i == q28.p0) {
            this.h1.j();
            return;
        }
        if (i == q28.G4) {
            boolean z5 = this.h0.size() > 1 && (w50.g(1, this.h0) instanceof ProfileActivity);
            z0((!z5 || ((ProfileActivity) w50.g(1, this.h0)).N2()) ? z5 : false);
            return;
        }
        if (i == q28.H4) {
            J0();
            return;
        }
        if (i == q28.e1) {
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
        if (i == q28.P) {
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
            int i6 = fqd.F5;
            alertDialog$Builder3.l(R.raw.permission_request_contacts, 72, fqd.t0(i6), null);
            alertDialog$Builder3.m(i6, null);
            alertDialog$Builder3.k(oo6.L0(2131743267));
            alertDialog$Builder3.f(oo6.L0(2131743268));
            alertDialog$Builder3.j(oo6.L0(2131747396), new be6(i2, hashMap3, booleanValue, booleanValue2, (byte) 0));
            alertDialog$Builder3.g(oo6.L0(2131752532), new be6(i2, hashMap3, booleanValue, booleanValue2, (byte) 1));
            alertDialog$Builder3.a.A0 = new be6(i2, hashMap3, booleanValue, booleanValue2, (byte) 2);
            df dfVar = alertDialog$Builder3.a;
            eVar3.showDialog(dfVar);
            dfVar.setCanceledOnTouchOutside(false);
            return;
        }
        if (i == q28.w4) {
            hrd.b0(null, true);
            c0();
            if (!((Boolean) objArr[0]).booleanValue()) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, fqd.t0(fqd.m8) | (-16777216)));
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
        if (i != q28.C4) {
            if (i == q28.P0) {
                try {
                    ((Status) objArr[0]).d(this, q28.V1);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            if (i == q28.a2) {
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
                        Utilities.e.b(new a56((Object) this, (Object) this.V0, (Object) file, (byte) 11));
                        return;
                    } else {
                        s0(this.W0, this.U0, this.V0);
                        j0();
                        return;
                    }
                }
                if (str4.equals(str3)) {
                    this.S0 = null;
                    File file2 = new File(org.telegram.messenger.a.h(), cz6.q(new StringBuilder("remote"), this.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = this.W0;
                    eqd j0 = fqd.j0(file2, tL_theme.title, tL_theme);
                    if (j0 != null) {
                        if (j0.c != null && !new File(j0.c).exists()) {
                            trc trcVar = new trc();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = j0.e;
                            trcVar.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(j0.I).sendRequest(trcVar, new k34(this, j0, (byte) 15));
                            return;
                        }
                        TLRPC.TL_theme tL_theme2 = this.W0;
                        eqd r = fqd.r(file2, tL_theme2.title, tL_theme2, true);
                        if (r != null) {
                            u0(new atd(r, true, 0, false, false));
                        }
                    }
                    j0();
                    return;
                }
                return;
            }
            if (i == q28.b2) {
                String str6 = (String) objArr[0];
                if (str6.equals(this.S0) || str6.equals(this.T0)) {
                    j0();
                    return;
                }
                return;
            }
            if (i == q28.T4) {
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
            if (i == q28.A4) {
                H(objArr.length > 0 && ((Boolean) objArr[0]).booleanValue(), true, !this.Z0);
                return;
            }
            if (i == q28.x1) {
                if (objArr.length <= 1 || this.h0.isEmpty()) {
                    return;
                }
                dl.c0(this.S, (TLRPC.TL_error) objArr[2], (org.telegram.ui.ActionBar.e) w50.g(1, this.h0), (TLObject) objArr[1], new Object[0]);
                return;
            }
            if (i == q28.t5) {
                dl.c0(this.S, (TLRPC.TL_error) objArr[1], (org.telegram.ui.ActionBar.e) w50.g(1, this.h0), (TLObject) objArr[0], new Object[0]);
                return;
            }
            if (i == q28.z1) {
                c57.e0(i2).j2(this, (TLObject) objArr[0], 2, !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, this.h0) : null, false, true);
                return;
            }
            if (i == q28.Y4) {
                if (this.h0.isEmpty()) {
                    return;
                }
                int intValue = ((Integer) objArr[0]).intValue();
                FrameLayout frameLayout = (!nl5.s5 || (nl5Var = nl5.r5) == null) ? null : nl5Var.c;
                if (nl5.s5 && (z7aVar = z7a.T0) != null) {
                    frameLayout = z7aVar.f;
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
                        wlb wlbVar = new wlb(this, null, 1, intValue2, document, null);
                        int i7 = (intValue2 == 6 || intValue2 == 7) ? 3500 : 1500;
                        if (eVar == null) {
                            p51.f(frameLayout2, wlbVar, i7).j();
                            break;
                        } else {
                            p51.g(eVar, wlbVar, i7).j();
                            break;
                        }
                        break;
                    case 1:
                        if (eVar == null) {
                            w51.a0(frameLayout2, null).t((String) objArr[1], null).j();
                            break;
                        } else {
                            w51.b0(eVar).t((String) objArr[1], null).j();
                            break;
                        }
                    case 2:
                        (frameLayout2 != null ? w51.a0(frameLayout2, null) : w51.b0(eVar)).t(oo6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742174 : 2131752349), null).j();
                        break;
                    case 3:
                        (frameLayout2 != null ? w51.a0(frameLayout2, null) : w51.b0(eVar)).t(oo6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742155 : 2131752210), null).j();
                        break;
                    case 4:
                        if (eVar == null) {
                            w51.a0(frameLayout2, null).u((String) objArr[1], (String) objArr[2], null).j();
                            break;
                        } else {
                            w51.b0(eVar).u((String) objArr[1], (String) objArr[2], eVar.getResourceProvider()).j();
                            break;
                        }
                    case 5:
                        gt gtVar = new gt(this, (bf6) objArr[c]);
                        if (eVar == null) {
                            p51.f(frameLayout2, gtVar, 1500).j();
                            break;
                        } else {
                            p51.g(eVar, gtVar, 1500).j();
                            break;
                        }
                    case 6:
                        if (eVar == null) {
                            w51.a0(frameLayout2, null).T((String) objArr[c]).j();
                            break;
                        } else {
                            w51.b0(eVar).T((String) objArr[c]).j();
                            break;
                        }
                }
                return;
            }
            if (i == q28.x2) {
                J(false);
                return;
            }
            if (i == q28.r5) {
                if (this.h0.isEmpty()) {
                    return;
                }
                org.telegram.ui.ActionBar.e eVar4 = (org.telegram.ui.ActionBar.e) w50.g(1, this.h0);
                if (eVar4.getParentActivity() != null) {
                    eVar4.showDialog(new ih6(((Integer) objArr[0]).intValue(), this.S, null, eVar4.getParentActivity(), eVar4));
                    return;
                }
                return;
            }
            if (i == q28.o5) {
                wp7.w1(this.S).d4.edit().remove("transcribeButtonPressed").apply();
                return;
            }
            if (i == q28.w5) {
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
            if (i == q28.A5) {
                long longValue = ((Long) objArr[0]).longValue();
                if (((Boolean) objArr[1]).booleanValue()) {
                    ix4.q(longValue, this.s0);
                    return;
                }
                return;
            }
            if (i == q28.V5) {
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
                    alertDialog$Builder4.g(oo6.L0(2131751690), new s55((Object) sb2, (byte) 27));
                    alertDialog$Builder4.j(oo6.L0(2131747396), null);
                    alertDialog$Builder4.i(new xc6(this, (byte) 1));
                    df o = alertDialog$Builder4.o();
                    this.A1 = o;
                    o.setCanceledOnTouchOutside(true);
                    return;
                }
                return;
            }
            if (i != q28.W5) {
                if (i == q28.Z5) {
                    us0 us0Var = (us0) objArr[0];
                    org.telegram.ui.ActionBar.e R = R();
                    w51 b0 = R instanceof qx1 ? w51.b0(R) : w51.Y();
                    String r2 = cm3.r(this.S, us0Var.a);
                    g4c g4cVar = us0Var.b;
                    an.i3(new fc6(this, g4cVar instanceof h4c ? b0.H(R.raw.contact_check, an.X2(oo6.Z(2131749016, r2))) : g4cVar instanceof i4c ? b0.H(R.raw.e_hand_2, an.X2(oo6.Z(2131749015, r2))) : g4cVar instanceof j4c ? b0.Q(R.raw.timer_toast, 24, an.X2(oo6.Z(2131749014, r2))) : null, b), 400L);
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
                alertDialog$Builder5.j(oo6.L0(2131747396), null);
                alertDialog$Builder5.i(new xc6(this, (byte) 2));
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
                yp3.I4 = false;
                r7 = z7;
                c3 = c6;
                eqd eqdVar = (eqd) objArr[c2];
                boolean booleanValue4 = ((Boolean) objArr[r7]).booleanValue();
                int intValue5 = ((Integer) objArr[c3]).intValue();
                Runnable runnable2 = objArr.length > 7 ? (Runnable) objArr[7] : null;
                actionBarLayout = this.s0;
                if (actionBarLayout != null) {
                    actionBarLayout.e(new vw5(eqdVar, intValue5, booleanValue4, r7), runnable2);
                    if (an.S1()) {
                        ActionBarLayout actionBarLayout3 = this.t0;
                        if (actionBarLayout3 != null) {
                            runnable = null;
                            actionBarLayout3.e(new vw5(eqdVar, intValue5, booleanValue4, r7), null);
                        } else {
                            runnable = null;
                        }
                        ActionBarLayout actionBarLayout4 = this.u0;
                        if (actionBarLayout4 != null) {
                            actionBarLayout4.e(new vw5(eqdVar, intValue5, booleanValue4, r7), runnable);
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
                ti9 ti9Var = (ti9) objArr[5];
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
                if (bitmap != null && ti9Var != null) {
                    gtd.a(bitmap, z3 ? null : this.B0, ti9Var);
                }
                View view2 = this.I0;
                if (view2 != null && view2.getBackground() != null) {
                    this.I0.getBackground().setAlpha(q28.d4);
                }
                this.y0.removeView(this.q0);
                this.q0 = new gtd(this);
                qi9 animatedDrawable = ti9Var != null ? ti9Var.getAnimatedDrawable() : null;
                c5 = 3;
                try {
                    this.y0.addView(this.q0, 1, hyg.c(-1.0f, -1));
                    this.r0.setVisibility(8);
                    if (ti9Var != null) {
                        gtd gtdVar = this.q0;
                        ColorFilter colorFilter = animatedDrawable != null ? animatedDrawable.getColorFilter() : null;
                        gtdVar.n = ti9Var;
                        gtdVar.r = colorFilter;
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
                        gtd gtdVar2 = this.q0;
                        k02 k02Var = gtd.x;
                        float f2 = 0.0f;
                        if (!booleanValue5) {
                            f2 = f;
                            f = 0.0f;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gtdVar2, k02Var, f2, f);
                        ofFloat.setDuration(450L);
                        ofFloat.setInterpolator(sz3.e);
                        ofFloat.addListener(new k8(this, ti9Var, animatedDrawable, (byte) 9));
                        if (this.I0 != null) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new ce6(this, b2));
                            ofFloat2.setDuration(ofFloat.getDuration());
                            ofFloat2.start();
                        }
                        an.i3(new tc6(this, (byte) 7), booleanValue5 ? (measuredHeight - iArr[1]) / an.M(2.25f) : 50L);
                        ofFloat.start();
                        z = z2;
                        c4 = c5;
                    } catch (Throwable th) {
                        th = th;
                        lk4.f(th);
                        try {
                            this.q0.setImageDrawable(null);
                            this.y0.removeView(this.q0);
                            yp3.I4 = false;
                            z = z2;
                            c4 = c5;
                        } catch (Exception e) {
                            lk4.f(e);
                            z = z2;
                            c4 = c5;
                        }
                        c2 = 0;
                        r7 = z;
                        c3 = c4;
                        eqd eqdVar2 = (eqd) objArr[c2];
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
        eqd eqdVar22 = (eqd) objArr[c2];
        boolean booleanValue422 = ((Boolean) objArr[r7]).booleanValue();
        int intValue522 = ((Integer) objArr[c3]).intValue();
        if (objArr.length > 7) {
        }
        actionBarLayout = this.s0;
        if (actionBarLayout != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (((qx1) r0).ma() != false) goto L62;
     */
    @Override // yu2, android.app.Activity, android.view.Window.Callback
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
                        if (!(eVar instanceof qx1) || org.telegram.ui.ActionBar.e.hasSheets(eVar) || !((qx1) eVar).ma()) {
                            if (an.S1()) {
                                ArrayList arrayList2 = this.j0;
                                if (!arrayList2.isEmpty()) {
                                    org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) w50.g(1, arrayList2);
                                    if (eVar2 instanceof qx1) {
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
                lk4.g(e, true);
                return false;
            }
        }
        gvb lastStoryViewer = R.getLastStoryViewer();
        lastStoryViewer.getClass();
        if (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) {
            lastStoryViewer.r(keyEvent);
            return true;
        }
        return true;
    }

    public final boolean e0(boolean z) {
        boolean z2;
        zt4 zt4Var = btg.a;
        if (zt4Var != null) {
            if (zt4Var.s) {
                if (z) {
                    zt4Var.c(false);
                }
            }
            return false;
        }
        xe8 xe8Var = this.C0;
        if (xe8Var == null || xe8Var.b.getVisibility() != 0) {
            x01 x01Var = this.A0;
            if (x01Var == null || !(z2 = x01Var.b0)) {
                df dfVar = nda.L;
                if (dfVar != null) {
                    if (z) {
                        dfVar.dismiss();
                        nda.L = null;
                        return false;
                    }
                } else if (g13.g0 == null || !g13.e().E) {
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
                    g13.e().c();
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
        t04 t04Var = this.c1;
        if (t04Var != null) {
            an.r(t04Var);
            this.c1 = null;
        }
        if (this.U) {
            return;
        }
        this.U = true;
        e4f e4fVar = this.s1;
        if (e4fVar != null) {
            e4fVar.a();
            this.s1 = null;
        }
        e4f e4fVar2 = this.t1;
        if (e4fVar2 != null) {
            e4fVar2.a();
            this.t1 = null;
        }
        ee6 ee6Var = this.v1;
        if (ee6Var == null || (hashSet = gl6.n) == null) {
            return;
        }
        hashSet.remove(ee6Var);
    }

    public final void g0(Intent intent, e31 e31Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, e31Var, true, false);
    }

    @Override // sw5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        if (an.S1()) {
            boolean z = eVar instanceof yp3;
            if (z || (eVar instanceof jw6)) {
                boolean z2 = actionBarLayout != this.s0;
                if (z2 && z && !((yp3) eVar).R3()) {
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
            } else if (!(eVar instanceof qx1) || ((qx1) eVar).f8()) {
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout != actionBarLayout2) {
                    actionBarLayout2.getView().setVisibility(0);
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                            break;
                        }
                        if (aee.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof vu6) && i == -1) {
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
            if (z31.a) {
                lk4.b("cancel lockRunnable onPasscodePause");
            }
            an.r(this.c1);
            this.c1 = null;
        }
        if (pwa.q.length() != 0) {
            pwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            t04 t04Var = new t04(this, (byte) 21);
            this.c1 = t04Var;
            if (pwa.v) {
                an.i3(t04Var, 1000L);
                if (z31.a) {
                    lk4.b("schedule app lock in 1000");
                }
            } else if (pwa.w != 0) {
                if (z31.a) {
                    lk4.b("schedule app lock in " + ((pwa.w * 1000) + 1000));
                }
                an.i3(this.c1, (pwa.w * 1000) + 1000);
            }
        } else {
            pwa.z = 0;
        }
        pwa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (z31.a) {
                lk4.b("cancel lockRunnable onPasscodeResume");
            }
            an.r(this.c1);
            this.c1 = null;
        }
        if (an.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (pwa.z != 0) {
            pwa.z = 0;
            pwa.z();
            if (z31.a) {
                lk4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override // sw5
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

    @Override // sw5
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
            bundle.putString("selectAlertString", oo6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", oo6.M0(2131745150, null));
        } else if (arrayList2.size() != 1) {
            bundle.putString("selectAlertString", oo6.M0(2131745149, null));
            bundle.putString("selectAlertStringGroup", oo6.M0(2131745187, null));
        }
        yp3 yp3Var = new yp3(bundle);
        yp3Var.H2 = this;
        if (this.V != null || ((arrayList = this.Y) != null && !arrayList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Y;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList3.addAll(qx1.c6(this.Y, false, null));
            }
            String str2 = this.V;
            if (str2 != null) {
                arrayList3.add(new f17(0, str2, 0, true, 0, 0));
            }
            if (!arrayList3.isEmpty()) {
                if (!TextUtils.isEmpty(this.X)) {
                    ((f17) arrayList3.get(0)).a = this.X;
                }
                CharSequence charSequence = this.X;
                if (arrayList3.isEmpty()) {
                    yp3Var.I2 = null;
                } else {
                    yp3Var.I2 = arrayList3;
                    yp3Var.J2 = null;
                    yp3Var.R2 = false;
                    if (yp3Var.G1 != null) {
                        yp3Var.K2(charSequence);
                    } else {
                        yp3Var.e4 = charSequence;
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.X)) {
            CharSequence charSequence2 = this.X;
            int i = kwa.M;
            if (charSequence2 != null && charSequence2.length() != 0) {
                try {
                    matcher = an.S.matcher(charSequence2);
                } catch (Exception unused) {
                }
                if (matcher.find()) {
                    str = charSequence2.subSequence(matcher.start(), matcher.end()).toString();
                    CharSequence charSequence3 = this.X;
                    if (str == null) {
                        yp3Var.g5(charSequence3, str);
                    } else if (charSequence3 == null || charSequence3.length() == 0) {
                        yp3Var.K2 = null;
                    } else {
                        yp3Var.K2 = charSequence3;
                        yp3Var.J2 = null;
                        yp3Var.I2 = null;
                        if (yp3Var.G1 != null) {
                            yp3Var.K2(charSequence3);
                        } else {
                            yp3Var.e4 = charSequence3;
                        }
                    }
                }
            }
            str = null;
            CharSequence charSequence32 = this.X;
            if (str == null) {
            }
        }
        ((ActionBarLayout) O()).U(yp3Var, !an.S1() || (actionBarLayout = this.t0) == null ? !(this.s0.getFragmentStack().size() <= 1 || !(this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1) instanceof jw6)) : !(actionBarLayout.getFragmentStack().isEmpty() || !(this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1) instanceof jw6)), !z);
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        nub.w();
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null) {
            nl5Var.dismiss();
        }
        z7a z7aVar = z7a.T0;
        if (z7aVar != null) {
            z7aVar.dismiss();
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
    @Override // sw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(ActionBarLayout actionBarLayout, tw5 tw5Var) {
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        ActionBarLayout actionBarLayout4;
        int i;
        ActionBarLayout actionBarLayout5;
        ActionBarLayout actionBarLayout6;
        ActionBarLayout actionBarLayout7;
        ActionBarLayout actionBarLayout8;
        org.telegram.ui.ActionBar.e eVar = tw5Var.a;
        boolean z = tw5Var.b;
        boolean z2 = tw5Var.c;
        if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        if (an.S1()) {
            if (eVar instanceof jw6) {
                ActionBarLayout actionBarLayout9 = this.s0;
                if (actionBarLayout != actionBarLayout9) {
                    actionBarLayout9.Z();
                    ww5 O = O();
                    tw5Var.b = z;
                    tw5Var.c = z2;
                    tw5Var.d = false;
                    ((ActionBarLayout) O).R(tw5Var);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                        return false;
                    }
                    return false;
                }
                if ((!(eVar instanceof qx1) && !((qx1) eVar).f8()) || tw5Var.g || (actionBarLayout == (actionBarLayout3 = this.u0) && (actionBarLayout3.getFragmentStack().size() > 1 || !(this.u0.getLastFragment() instanceof qx1)))) {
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
                                tw5Var.c = true;
                                tw5Var.b = z;
                                tw5Var.d = false;
                                actionBarLayout11.R(tw5Var);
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
                                ww5 O2 = O();
                                tw5Var.b = this.s0.getFragmentStack().size() > 1;
                                tw5Var.c = z2;
                                tw5Var.d = false;
                                ((ActionBarLayout) O2).R(tw5Var);
                                return false;
                            }
                            ww5 O3 = O();
                            tw5Var.b = this.s0.getFragmentStack().size() > 1;
                            tw5Var.c = z2;
                            tw5Var.d = false;
                            ((ActionBarLayout) O3).R(tw5Var);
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
                            ww5 O4 = O();
                            tw5Var.c = z2;
                            tw5Var.d = false;
                            ((ActionBarLayout) O4).R(tw5Var);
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
                        if (aee.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof vu6) || i != -1) {
                        this.w0.setBackgroundColor(2130706432);
                    } else {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    }
                    ActionBarLayout actionBarLayout15 = this.t0;
                    tw5Var.b = z;
                    tw5Var.c = z2;
                    tw5Var.d = false;
                    actionBarLayout15.R(tw5Var);
                    return false;
                }
            } else {
                if (eVar instanceof yp3) {
                    yp3 yp3Var = (yp3) eVar;
                    if (yp3Var.R3() && actionBarLayout != (actionBarLayout2 = this.s0)) {
                        actionBarLayout2.Z();
                        ww5 O5 = O();
                        tw5Var.b = z;
                        tw5Var.c = z2;
                        tw5Var.d = false;
                        ((ActionBarLayout) O5).R(tw5Var);
                        this.t0.Z();
                        this.t0.getView().setVisibility(8);
                        if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                            return false;
                        }
                        return false;
                    }
                    if (actionBarLayout == this.s0) {
                        if (yp3Var.getArguments() != null) {
                            if (yp3Var.getArguments().getInt("folderId", 0) != 1) {
                            }
                        }
                    }
                }
                if (!(eVar instanceof qx1)) {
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
                    if (eVar instanceof vu6) {
                    }
                    this.w0.setBackgroundColor(2130706432);
                    ActionBarLayout actionBarLayout152 = this.t0;
                    tw5Var.b = z;
                    tw5Var.c = z2;
                    tw5Var.d = false;
                    actionBarLayout152.R(tw5Var);
                    return false;
                }
            }
        }
        return true;
    }

    public final void l0(TL_account.Password password) {
        String str;
        vu6 vu6Var = new vu6();
        tc6 tc6Var = new tc6(this, (byte) 3);
        vu6Var.J = (byte) 3;
        vu6Var.a = 12;
        vu6Var.j0 = tc6Var;
        if (password == null || (str = password.login_email_pattern) == null) {
            u0(vu6Var);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = password.login_email_pattern.indexOf(42);
        int lastIndexOf = password.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            xod xodVar = new xod();
            xodVar.a |= 256;
            xodVar.b = indexOf;
            int i = lastIndexOf + 1;
            xodVar.c = i;
            valueOf.setSpan(new yod(xodVar, 0), indexOf, i, 0);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = valueOf;
        dfVar.X = oo6.M0(2131751124, null);
        alertDialog$Builder.j(oo6.M0(2131752491, null), new i04(this, vu6Var, (byte) 16));
        g09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num != null) {
            mxc mxcVar = new mxc();
            mxcVar.channel = wp7.w1(this.S).j1(-j);
            mxcVar.id.add(wp7.l1(num.intValue()));
            ConnectionsManager.getInstance(this.S).sendRequest(mxcVar, new RequestDelegate() { // from class: sc6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    an.h3(new hd6(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
                }
            });
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        u0(h2e.O0(this, bundle));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        qx1 qx1Var = new qx1(cz6.j(j, "user_id"));
        u0(qx1Var);
        an.i3(new a56((Object) tL_error, (Object) qx1Var, wp7.w1(i).b2(Long.valueOf(j)), (byte) 8), 300L);
    }

    public final void o0(int i, String str, String str2, e31 e31Var) {
        if (e31Var != null) {
            e31Var.d();
        }
        wp7 w1 = wp7.w1(i);
        zzc zzcVar = new zzc();
        zzcVar.token = str;
        ConnectionsManager.getInstance(i).sendRequest(zzcVar, new vw0(this, (Object) e31Var, (Object) w1, i, str2, (byte) 5));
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
            lk4.g(e, true);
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

    @Override // ay4, zu2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        fm8 currentPeerView;
        iq2 iq2Var;
        VoIPService sharedInstance;
        if (pwa.q.length() != 0 && pwa.z != 0) {
            pwa.z = 0;
            if (z31.a) {
                lk4.b("reset lastPauseTime onActivityResult");
            }
            aee.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                nl5 nl5Var = nl5.r5;
                if (nl5Var != null) {
                    nl5Var.C();
                }
                z7a z7aVar = z7a.T0;
                if (z7aVar != null) {
                    z7aVar.e();
                }
                an.i3(new tc6(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i >= 22336 && i <= 22399) {
            kf5 kf5Var = lug.b;
            if (kf5Var != null && kf5Var.e == this && kf5Var.f && kf5Var.g == i) {
                kf5Var.c(i2 != -1 ? "AUTH_CANCELED" : null);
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
            Utilities.d.b(new zde((byte) 25, jq6.f(this.S), i2 == -1));
            return;
        }
        if (i == 521) {
            xi2 xi2Var = this.w1;
            if (xi2Var != null) {
                xi2Var.a(Boolean.valueOf(i2 == -1));
                this.w1 = null;
                return;
            }
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (iq2Var = themeEditorView.m) != null) {
            iq2Var.s(i, i2, intent);
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            eVar.onActivityResultFragment(i, i2, intent);
            if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
                if (i == 0 || i == 2) {
                    currentPeerView.d0();
                    y61 y61Var = currentPeerView.m2;
                    if (y61Var != null) {
                        y61Var.s1.F0(i, intent, null);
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
                        y61 y61Var2 = currentPeerView.m2;
                        if (y61Var2 != null) {
                            y61Var2.dismiss();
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
        q28.e().k(q28.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // zu2, android.app.Activity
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

    @Override // zu2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        int j;
        an.v(this, configuration);
        this.z1.a();
        an.w3(getWindow());
        super.onConfigurationChanged(configuration);
        qh3 c = qh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity == null || !an.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                lu4 lu4Var = ((hu8) arrayList.get(i2)).e;
                if (lu4Var != null) {
                    boolean z = lu4Var.d;
                    if (lu4Var.k != null && !lu4Var.O) {
                        Activity activity = lu4Var.c;
                        an.v(activity, activity.getResources().getConfiguration());
                        iu4.b = null;
                        iu4.c = null;
                        if (z) {
                            lu4Var.E = 1.0f;
                            i = lu4Var.B;
                            j = lu4Var.C;
                        } else {
                            Point point = an.q;
                            lu4Var.E = (Math.min(point.x, point.y) - (lu4.n() * 2.0f)) / lu4Var.i();
                            i = (int) (lu4Var.i() * lu4Var.D);
                            eu8 eu8Var = lu4Var.b;
                            int R = eu8Var.R();
                            int q0 = eu8Var.q0();
                            float f = (R <= 0 || q0 <= 0) ? 0.5625f : q0 / R;
                            j = (int) (((int) (lu4.j(f) * f)) * lu4Var.D);
                        }
                        if (lu4Var.B != i || lu4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = lu4Var.g;
                            lu4Var.B = i;
                            layoutParams.width = i;
                            lu4Var.C = j;
                            layoutParams.height = j;
                            lu4Var.v();
                        }
                        a8b a8bVar = lu4Var.H;
                        a8bVar.b = lu4Var.F;
                        a8bVar.c = true;
                        a8bVar.m.i = lu4.p(r6, lu4Var.B);
                        lu4Var.H.h();
                        a8b a8bVar2 = lu4Var.I;
                        a8bVar2.b = lu4Var.G;
                        a8bVar2.c = true;
                        a8bVar2.m.i = lu4.e(r6, lu4Var.C);
                        lu4Var.I.h();
                    }
                }
            }
        }
        an.d3();
        a0();
        F();
        an.h3(new tc6(this, (byte) 6));
        h24 h24Var = h24.Q1;
        if (h24Var != null) {
            h24Var.W(configuration);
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
                lk4.g(e, true);
            }
        }
        if (fqd.o == 3) {
            fqd.B(false);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:0|1|(1:3)(1:219)|4|(2:10|(2:29|30)(2:14|(2:18|(1:28))))|32|(2:33|34)|35|(1:37)|38|(1:42)|43|(1:46)|47|(4:49|50|51|(1:53))|57|(1:59)|60|(3:66|(1:68)(1:215)|(3:70|71|(23:73|74|75|85|(1:87)|88|89|90|91|(1:93)(1:167)|(1:95)|96|(1:98)|99|(1:165)|103|104|105|(2:107|(1:109))|110|(1:112)|113|(14:115|(1:117)|118|119|(4:127|(1:(1:130)(1:133))(1:134)|131|132)|(1:136)|137|138|139|(1:141)|143|(3:145|(1:147)|148)(2:151|(3:153|(1:155)|156))|149|150)(2:159|160))))|216|85|(0)|88|89|90|91|(0)(0)|(0)|96|(0)|99|(1:101)|163|165|103|104|105|(0)|110|(0)|113|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(43:0|1|(1:3)(1:219)|4|(2:10|(2:29|30)(2:14|(2:18|(1:28))))|32|33|34|35|(1:37)|38|(1:42)|43|(1:46)|47|(4:49|50|51|(1:53))|57|(1:59)|60|(3:66|(1:68)(1:215)|(3:70|71|(23:73|74|75|85|(1:87)|88|89|90|91|(1:93)(1:167)|(1:95)|96|(1:98)|99|(1:165)|103|104|105|(2:107|(1:109))|110|(1:112)|113|(14:115|(1:117)|118|119|(4:127|(1:(1:130)(1:133))(1:134)|131|132)|(1:136)|137|138|139|(1:141)|143|(3:145|(1:147)|148)(2:151|(3:153|(1:155)|156))|149|150)(2:159|160))))|216|85|(0)|88|89|90|91|(0)(0)|(0)|96|(0)|99|(1:101)|163|165|103|104|105|(0)|110|(0)|113|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x05dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x05dd, code lost:
    
        lk4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0507, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0508, code lost:
    
        lk4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r14v6, types: [android.app.AppOpsManager$OnOpChangedListener, gu8] */
    @Override // ay4, zu2, yu2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        long j;
        ar4 ar4Var;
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
        boolean z = z31.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        an.v(this, getResources().getConfiguration());
        this.S = aee.w0;
        this.i1 = new tl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i = Build.VERSION.SDK_INT;
        tl tlVar = this.i1;
        if (i >= 33) {
            registerReceiver(tlVar, intentFilter, 2);
        } else {
            registerReceiver(tlVar, intentFilter);
        }
        if (!aee.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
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
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, fqd.v0(null, fqd.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        getWindow().setFormat(-1);
        w94 w94Var = new w94(getWindow(), new we5((byte) 23));
        this.h1 = w94Var;
        w94Var.a();
        super.onCreate(bundle);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            an.E = isInMultiWindowMode();
        }
        fqd.M();
        fqd.Q(this);
        if (pwa.q.length() != 0 && pwa.v) {
            pwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = an.a;
        this.s0 = new ActionBarLayout(this, true);
        ye6 ye6Var = new ye6(objArr2 == true ? 1 : 0, this, this);
        this.y0 = ye6Var;
        ye6Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new f7f(this.y0);
        qh3 c = qh3.c();
        ze6 ze6Var = new ze6(this, false);
        LaunchActivity launchActivity = (LaunchActivity) c.f;
        if (launchActivity != null && launchActivity != this) {
            ((vzb) c.e).c();
        }
        c.f = this;
        c.a = false;
        c.b = false;
        vzb vzbVar = (vzb) c.e;
        vzbVar.b = this;
        vzbVar.d = ze6Var;
        vzbVar.n = null;
        vzbVar.c = new yzb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(vzbVar.c);
        Context context = org.telegram.messenger.a.b;
        final vo8 vo8Var = new vo8(c, (byte) 15);
        if (n2h.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() { // from class: gu8
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final void onOpChanged(String str3, String str4) {
                    if (packageName.equals(str4)) {
                        an.h3(vo8Var);
                    }
                }
            };
            n2h.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i2 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, n2h.a);
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        gtd gtdVar = new gtd(this);
        this.q0 = gtdVar;
        gtdVar.setVisibility(8);
        ux3 ux3Var = new ux3(this);
        this.B0 = ux3Var;
        ux3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new se6());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, hyg.c(-1.0f, -1));
        w61 w61Var = new w61((Context) this, (byte) 4);
        this.r0 = w61Var;
        w61Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, hyg.c(48.0f, 48));
        this.r0.setVisibility(8);
        ye6 ye6Var2 = this.y0;
        x01 x01Var = new x01(this);
        this.A0 = x01Var;
        ye6Var2.addView(x01Var);
        ye6 ye6Var3 = this.y0;
        te6 te6Var = new te6(this);
        te6Var.setVisibility(8);
        this.z0 = te6Var;
        ye6Var3.addView(te6Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new tc6(this, (byte) 9));
        this.s0.setDelegate(this);
        fqd.n1(true);
        B();
        R0();
        q28 e2 = q28.e();
        int i3 = q28.t4;
        e2.k(i3, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        e4f e4fVar = this.t1;
        if (e4fVar != null) {
            e4fVar.a();
            this.t1 = null;
        }
        e4f e4fVar2 = new e4f(q28.e(), this);
        e4fVar2.b(q28.O0);
        e4fVar2.b(q28.G4);
        e4fVar2.b(q28.H4);
        e4fVar2.b(q28.w4);
        e4fVar2.b(q28.C4);
        e4fVar2.b(q28.A4);
        e4fVar2.b(i3);
        e4fVar2.b(q28.p0);
        e4fVar2.b(q28.I4);
        e4fVar2.b(q28.T4);
        e4fVar2.b(q28.Y4);
        e4fVar2.b(q28.w5);
        e4fVar2.b(q28.t5);
        e4fVar2.b(q28.V5);
        e4fVar2.b(q28.W5);
        this.t1 = e4fVar2;
        ee6 ee6Var = new ee6(this, b);
        this.v1 = ee6Var;
        gl6.a(ee6Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (aee.h(this.S).o()) {
                this.s0.b(-1, new jw6());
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
                                    qx1 qx1Var = new qx1(bundle2);
                                    long j2 = bundle.getLong("topic_id");
                                    long j3 = bundle2.getLong("chat_id");
                                    if (j2 != 0 && j3 != 0) {
                                        TLRPC.Chat O0 = wp7.w1(this.S).O0(Long.valueOf(j3));
                                        if (xg2.c0(O0) && !xg2.a(O0) && !xg2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j3);
                                            org.telegram.ui.ActionBar.e O02 = h2e.O0(this, bundle3);
                                            if (O02 instanceof h2e) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        ix4.a(qx1Var, ls7.a(-j3, j2));
                                    }
                                    if (this.s0.b(-1, qx1Var)) {
                                        qx1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                j = 0;
                                if (string.equals("group") && bundle2 != null) {
                                    yo5 yo5Var = new yo5(bundle2);
                                    if (this.s0.b(-1, yo5Var)) {
                                        yo5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                j = 0;
                                if (string.equals("channel") && bundle2 != null) {
                                    el1 el1Var = new el1(bundle2);
                                    if (this.s0.b(-1, el1Var)) {
                                        el1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    j = 0;
                                    bundle2.putLong("user_id", aee.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new jta(null));
                                    break;
                                }
                                break;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        lk4.g(e, true);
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
                        if (z31.a) {
                        }
                        if (!lowerCase.contains("flyme")) {
                        }
                        an.y = true;
                        View rootView = getWindow().getDecorView().getRootView();
                        ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                        gg5 gg5Var = new gg5(rootView, (byte) 2);
                        this.k0 = gg5Var;
                        viewTreeObserver.addOnGlobalLayoutListener(gg5Var);
                        MediaController.x().N0 = this;
                        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
                        boolean z2 = z31.a;
                        String valueOf = String.valueOf(aee.h(aee.w0).n);
                        if (aee.h(aee.w0).f() != null) {
                        }
                        if (ConnectionsManager.getInstance(aee.w0).isTestBackend()) {
                        }
                        ar4Var = (ar4) xq4.c().b(ar4.class);
                        if (ar4Var == null) {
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
                    if (z31.a) {
                        lk4.b("OS name " + lowerCase + " " + lowerCase3);
                    }
                    if ((!lowerCase.contains("flyme") || lowerCase3.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                        an.y = true;
                        View rootView2 = getWindow().getDecorView().getRootView();
                        ViewTreeObserver viewTreeObserver2 = rootView2.getViewTreeObserver();
                        gg5 gg5Var2 = new gg5(rootView2, (byte) 2);
                        this.k0 = gg5Var2;
                        viewTreeObserver2.addOnGlobalLayoutListener(gg5Var2);
                    }
                    MediaController.x().N0 = this;
                    ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
                    boolean z22 = z31.a;
                    String valueOf2 = String.valueOf(aee.h(aee.w0).n);
                    if (aee.h(aee.w0).f() != null) {
                        String p = nee.p(aee.h(aee.w0).f());
                        if (!TextUtils.isEmpty(p)) {
                            valueOf2 = "@" + p;
                        }
                    }
                    if (ConnectionsManager.getInstance(aee.w0).isTestBackend()) {
                        valueOf2 = valueOf2.concat(" [TEST SERVER]");
                    }
                    ar4Var = (ar4) xq4.c().b(ar4.class);
                    if (ar4Var == null) {
                        throw new NullPointerException("FirebaseCrashlytics component is not present.");
                    }
                    xf1 xf1Var = ar4Var.a;
                    ((x43) ((fa7) xf1Var.n).b).a(new rz2((Object) xf1Var, (Object) valueOf2, (byte) 6));
                    ar4Var.b("version", "public");
                    ar4Var.b("model", Build.MODEL);
                    ar4Var.b("manufacturer", Build.MANUFACTURER);
                    if (Build.VERSION.SDK_INT >= 31) {
                        str = Build.SOC_MODEL;
                        ar4Var.b("soc_model", str);
                        str2 = Build.SOC_MANUFACTURER;
                        ar4Var.b("soc_manufacturer", str2);
                    }
                    ar4Var.b("device", Build.DEVICE);
                    ar4Var.b("product", Build.PRODUCT);
                    ar4Var.b("hardware", Build.HARDWARE);
                    ar4Var.b("user", Build.USER);
                    ar4Var.a();
                    tsg.b(true);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - j5h.a.getLong("last_checked", j42) >= 86400000 && j5h.a.getInt("dismissed_count", 0) < 3) {
                        Pattern pattern = dl.a;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        alertDialog$Builder.a.V = oo6.M0(2131754236, null);
                        alertDialog$Builder.a.X = an.X2(oo6.M0(s1h.a() ? i4 >= 31 ? 2131754234 : 2131754233 : 2131754235, null));
                        int i5 = fqd.F5;
                        alertDialog$Builder.l(R.raw.permission_request_apk, 72, fqd.v0(null, i5, false), null);
                        alertDialog$Builder.m(i5, null);
                        alertDialog$Builder.j(oo6.M0(2131746865, null), new lf(this, objArr == true ? 1 : 0));
                        alertDialog$Builder.g(oo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
                        alertDialog$Builder.a.show();
                        j5h.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
                    }
                    if (i4 >= 31) {
                        getWindow().getDecorView().addOnAttachStateChangeListener(new ue6(this));
                    }
                    p51.a(this.y0, new d10((byte) 8));
                    getWindow().getDecorView().setSystemUiVisibility(1792);
                    Window window = getWindow();
                    try {
                        an.T(window);
                        if (i4 >= 28) {
                            window.setNavigationBarDividerColor(0);
                        }
                    } catch (Throwable th) {
                        lk4.g(th, true);
                    }
                    BackupAgent.a();
                    nu9.h0(false);
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 34) {
                        if (this.m1 == null) {
                            this.m1 = new ve6(this);
                        }
                        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
                    } else if (i6 >= 33) {
                        if (this.n1 == null) {
                            this.n1 = new we6(this);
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
        if (z31.a) {
        }
        if (!lowerCase.contains("flyme")) {
        }
        an.y = true;
        View rootView22 = getWindow().getDecorView().getRootView();
        ViewTreeObserver viewTreeObserver22 = rootView22.getViewTreeObserver();
        gg5 gg5Var22 = new gg5(rootView22, (byte) 2);
        this.k0 = gg5Var22;
        viewTreeObserver22.addOnGlobalLayoutListener(gg5Var22);
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        boolean z222 = z31.a;
        String valueOf22 = String.valueOf(aee.h(aee.w0).n);
        if (aee.h(aee.w0).f() != null) {
        }
        if (ConnectionsManager.getInstance(aee.w0).isTestBackend()) {
        }
        ar4Var = (ar4) xq4.c().b(ar4.class);
        if (ar4Var == null) {
        }
    }

    @Override // ay4, android.app.Activity
    public final void onDestroy() {
        m05 m05Var;
        ArrayList arrayList;
        ye6 ye6Var;
        kf5 kf5Var = lug.b;
        if (kf5Var != null && kf5Var.e == this) {
            kf5Var.c("AUTH_CANCELED");
            lug.b.e();
        }
        qh3 c = qh3.c();
        ArrayList arrayList2 = (ArrayList) c.c;
        if (((LaunchActivity) c.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((hu8) arrayList2.get(size)).b();
            }
            ((vzb) c.e).c();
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
                ze6 ze6Var = d.n1;
                if (ze6Var != null) {
                    ze6Var.a();
                    d.n1 = null;
                }
                q28.f(d.a).n(d, q28.v);
                q28.f(d.a).n(d, q28.n0);
                q28.f(d.a).n(d, q28.k0);
                d.s = false;
                d.P = null;
                oz5 oz5Var = d.k0;
                if (oz5Var != null) {
                    oz5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (ye6Var = d.d) != null) {
                    try {
                        if (ye6Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (o.F()) {
                o.u().q();
            }
            if (g13.g0 != null) {
                g13 e2 = g13.e();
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
                        lk4.g(e3, true);
                    }
                    g13.g0 = null;
                    q28.e().k(q28.m1, 8);
                }
            }
            nl5 nl5Var = nl5.r5;
            if (nl5Var != null) {
                nl5Var.C();
            }
            z7a z7aVar = z7a.T0;
            if (z7aVar != null) {
                z7aVar.e();
            }
            int i2 = fqd.a;
            h24 h24Var = h24.Q1;
            if (h24Var != null) {
                h24Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            zt4 zt4Var = btg.a;
            if (zt4Var != null) {
                zt4Var.e.edit().putFloat("x", (float) zt4Var.c.m.i).putFloat("y", (float) zt4Var.d.m.i).commit();
            }
            btg.a = null;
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
                lk4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            lk4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        p51.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        w94 w94Var = this.h1;
        if (w94Var != null) {
            w94Var.h();
        }
        if (i3 < 24 || (m05Var = this.l1) == null) {
            return;
        }
        m05Var.b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !pwa.A) {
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

    @Override // zu2, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        an.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override // zu2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override // ay4, android.app.Activity
    public final void onPause() {
        VoIPService sharedInstance;
        lu4 lu4Var;
        iu8 iu8Var;
        super.onPause();
        M1 = false;
        g6f.q(true);
        qh3 c = qh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.b = false;
            vzb vzbVar = (vzb) c.e;
            LaunchActivity launchActivity = vzbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && vzbVar.f == null && vzbVar.e != null && an.J1(launchActivity)) {
                vzbVar.i(vzbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                hu8 hu8Var = (hu8) arrayList.get(i);
                if (hu8Var.c == 1 && (lu4Var = hu8Var.e) != null && !lu4Var.h && (iu8Var = lu4Var.m) != null && lu4Var.o != null && iu8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = lu4Var.m.getBitmap();
                        if (bitmap != null) {
                            lu4Var.o.setImageBitmap(bitmap);
                            lu4Var.o.setVisibility(0);
                            lu4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        lk4.g(th, true);
                    }
                }
            }
        }
        q28.e().k(q28.l1, Integer.valueOf(TLObject.FLAG_12));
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
        xe8 xe8Var = this.C0;
        if (xe8Var != null) {
            xe8Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((ve8) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.B(false, false);
            } else {
                cke ckeVar = s0.J2;
                if (ckeVar != null && s0.c3) {
                    ckeVar.r0(an.J1(s0.H));
                }
            }
        }
        nub nubVar = nub.K2;
        if (nubVar != null) {
            nubVar.u(false);
            dub dubVar = nubVar.g1;
            if (dubVar != null) {
                dubVar.f.u();
            }
            cub cubVar = nubVar.b1;
            if (cubVar != null) {
                cubVar.x(0, true);
            }
        }
        dqe.a(this);
        jpe jpeVar = jpe.p1;
        if (jpeVar != null) {
            boolean isInteractive = ((PowerManager) jpeVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(jpeVar.b);
            boolean z = canDrawOverlays || n2h.a(jpeVar.b);
            if (jpeVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = jpe.p1.x0.getMeasuredHeight();
                jpe jpeVar2 = jpe.p1;
                dqe.f(jpeVar2.b, jpeVar2.a, jpeVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = jpe.p1.u0;
                if (windowInsets != null) {
                    dqe.Z = windowInsets.getSystemWindowInsetTop();
                    jpe.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (jpeVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (dqe.d() != null) {
                dqe.d().e();
            }
        } else if (dqe.d() != null) {
            dqe.d().e();
        }
        HashMap hashMap = r7b.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                q7b q7bVar = ((r7b) it.next()).f;
                if (q7bVar != null) {
                    q7bVar.b = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r7.f != null) goto L10;
     */
    @Override // zu2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        hu8 hu8Var;
        View view;
        hu8 hu8Var2;
        super.onPictureInPictureModeChanged(z, configuration);
        vzb vzbVar = (vzb) qh3.c().e;
        if (vzbVar.f == null) {
            if (z && (hu8Var2 = vzbVar.e) != null) {
                vzbVar.i(hu8Var2);
            }
        }
        if (z) {
            qh3.e("system: complete enter");
            vzbVar.i = true;
            if (vzbVar.o && (hu8Var = vzbVar.f) != null && (view = vzbVar.h) != null) {
                hu8Var.a.I(view);
            }
            if (vzbVar.o) {
                vzbVar.o = false;
                hu8 hu8Var3 = vzbVar.f;
                if (hu8Var3 != null && Build.VERSION.SDK_INT >= 26) {
                    vzbVar.a(hu8Var3);
                }
            }
            ze6 ze6Var = vzbVar.d;
            if (ze6Var != null) {
                ze6Var.b(true);
            }
            View view2 = vzbVar.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            yzb yzbVar = vzbVar.c;
            if (yzbVar != null) {
                yzbVar.requestLayout();
            }
        } else if (vzbVar.a.a) {
            vzbVar.d();
        } else {
            qh3.e("system: closed by the user");
            vzbVar.i = false;
            vzbVar.o = false;
            ze6 ze6Var2 = vzbVar.d;
            if (ze6Var2 != null) {
                ze6Var2.b(false);
            }
            hu8 hu8Var4 = vzbVar.f;
            if (hu8Var4 != null) {
                hu8Var4.b();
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
        ((vzb) qh3.c().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((vzb) qh3.c().e).f(pictureInPictureUiState);
    }

    @Override // ay4, zu2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        z = false;
        byte b = 1;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                d3b n = d3b.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z = true;
                }
                Utilities.d.b(new hj8((byte) 10, (Object) n, z));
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
            jpe.h(iArr, i);
            nub nubVar = nub.K2;
            if (nubVar != null) {
                ta3 ta3Var = nubVar.a;
                Activity activity = nubVar.b;
                boolean z2 = iArr != null && iArr.length == 1 && iArr[0] == 0;
                if (i == 111) {
                    nubVar.w2 = !z2;
                    if (z2 && nubVar.j0 == 0) {
                        nubVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            nubVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new vsb(nubVar, z ? (byte) 1 : (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z2) {
                        MediaController.M();
                        nubVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ta3Var, activity);
                        int i3 = fqd.F5;
                        alertDialog$Builder.l(R.raw.permission_request_folder, 72, fqd.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = an.X2(oo6.M0(2131746864, null));
                        alertDialog$Builder.j(oo6.M0(2131746865, null), new btb(nubVar, b));
                        alertDialog$Builder.g(oo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ta3Var, activity);
                        int i4 = fqd.F5;
                        alertDialog$Builder2.l(R.raw.permission_request_camera, 72, fqd.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = an.X2(oo6.M0(2131746874, null));
                        alertDialog$Builder2.j(oo6.M0(2131746865, null), new btb(nubVar, (byte) 3));
                        alertDialog$Builder2.g(oo6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (z2) {
                        e53 e53Var = nubVar.C2;
                        if (e53Var != null) {
                            e53Var.run();
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ta3Var, activity);
                        int i5 = fqd.F5;
                        alertDialog$Builder3.l(R.raw.permission_request_folder, 72, fqd.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = an.X2(oo6.M0(2131746878, null));
                        alertDialog$Builder3.j(oo6.M0(2131746865, null), new btb(nubVar, (byte) 6));
                        alertDialog$Builder3.g(oo6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    }
                    nubVar.C2 = null;
                }
            }
            q28.e().k(q28.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                q28.e().k(q28.x5, Integer.valueOf(i6));
            }
            q28.e().k(q28.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override // ay4, android.app.Activity
    public final void onResume() {
        yq9 yq9Var;
        LaunchActivity launchActivity;
        super.onResume();
        byte b = 0;
        g6f.q(false);
        M1 = true;
        qh3 c = qh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        ArrayList arrayList2 = (ArrayList) c.d;
        if (this == ((LaunchActivity) c.f)) {
            c.b = true;
            vzb vzbVar = (vzb) c.e;
            if (vzbVar.f != null && (launchActivity = vzbVar.b) != null && !an.J1(launchActivity)) {
                vzbVar.d();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                hu8 hu8Var = (hu8) arrayList.get(i);
                lu4 lu4Var = hu8Var.e;
                if (lu4Var != null && hu8Var.c == 1 && lu4Var.i && !lu4Var.O) {
                    if ((!lu4Var.d && lu4Var.b.y() && Settings.canDrawOverlays(lu4Var.c)) != lu4Var.h) {
                        lu4Var.m();
                        lu4Var.a();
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
        if (fqd.o == 3) {
            fqd.B(false);
        }
        jq6[] jq6VarArr = jq6.S;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (aee.h(i3).o() && !jq6.f(i3).M.isEmpty()) {
                jq6.q();
                break;
            }
            i3++;
        }
        J(true);
        q28.e().k(q28.m1, Integer.valueOf(TLObject.FLAG_12));
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        wp7.w1(this.S).o5(null);
        J0();
        Utilities.d.b(new wt3((byte) 19));
        D(0);
        r35 r35Var = r35.n;
        if (r35Var != null) {
            i11 i11Var = r35Var.l;
            if (r35Var.e) {
                an.r(r35Var.k);
                int i4 = (r35Var.i || i11Var.a >= 0) ? 1 : 0;
                i11Var.a = -1L;
                r35Var.i = false;
                r35Var.d(i4, 0);
            }
        }
        i0();
        xe8 xe8Var = this.C0;
        if (xe8Var == null || xe8Var.b.getVisibility() != 0) {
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
                ((ve8) obj2).l();
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            us8 us8Var = s0.i0;
            if (us8Var != null) {
                us8Var.invalidate();
                an.i3(new jr7((Object) s0, (int) b, (byte) 9), 100L);
            }
            cke ckeVar = s0.J2;
            if (ckeVar != null) {
                ckeVar.o0(ckeVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            bs8 bs8Var = s0.P1;
            if (bs8Var != null && (yq9Var = bs8Var.A0.d) != null) {
                yq9Var.postRunnable(yq9Var.x);
            }
        }
        nub nubVar = nub.K2;
        if (nubVar != null) {
            nubVar.P();
        }
        G();
        if (aee.h(aee.w0).d0 != null) {
            int i6 = aee.w0;
            N0(i6, aee.h(i6).d0);
        } else {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = pwa.f1;
            if (tL_help_appUpdate != null && tL_help_appUpdate.can_not_skip) {
                int i7 = aee.w0;
                if (this.F0 == null) {
                    pn0 pn0Var = new pn0(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = fqd.X5;
                    pn0Var.x = new GradientDrawable(orientation, new int[]{fqd.v0(null, i8, false), 0});
                    pn0Var.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fqd.v0(null, i8, false), 0});
                    hrd.h(i8, null, pn0Var);
                    int i9 = (int) (an.m / an.p);
                    FrameLayout frameLayout = new FrameLayout(this);
                    pn0Var.addView(frameLayout, new FrameLayout.LayoutParams(-1, an.M(176.0f) + an.m));
                    ti9 ti9Var = new ti9(this);
                    ti9Var.f(R.raw.qr_code_logo, q28.s1, q28.s1, null);
                    ti9Var.d();
                    ti9Var.getAnimatedDrawable().G(1);
                    ti9Var.setScaleType(ImageView.ScaleType.CENTER);
                    ti9Var.setPadding(0, 0, 0, an.M(14.0f));
                    frameLayout.addView(ti9Var, hyg.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    ti9Var.setOnClickListener(new on0(pn0Var));
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    pn0Var.f = scrollView;
                    an.z3(scrollView, fqd.v0(null, fqd.m8, false));
                    scrollView.setPadding(0, an.M(16.0f), 0, an.M(16.0f));
                    scrollView.setClipToPadding(false);
                    pn0Var.addView(scrollView, hyg.d(-1, -1.0f, 51, 27.0f, i9 + q28.H2, 27.0f, 130.0f));
                    scrollView.addView(frameLayout2);
                    TextView textView = new TextView(this);
                    int i10 = fqd.A6;
                    hrd.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(an.o());
                    textView.setText(oo6.M0(2131743265, null));
                    frameLayout2.addView(textView, hyg.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    pn0Var.a = textView2;
                    hrd.X(textView2, i10, null);
                    hrd.G(textView2, fqd.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new wm(b));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(an.M(2.0f), 1.0f);
                    frameLayout2.addView(textView2, hyg.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    me meVar = new me(this, b2);
                    pn0Var.d = meVar;
                    meVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    meVar.setBackgroundDrawable(xpd.f(fqd.xi, 4.0f));
                    meVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    pn0Var.addView(meVar, hyg.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    meVar.setOnClickListener(new on0(pn0Var, this));
                    TextView textView3 = new TextView(this);
                    pn0Var.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(an.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    meVar.addView(textView3, hyg.e(-2, -2, 17));
                    me meVar2 = new me((byte) 4, (Context) this, (Object) pn0Var);
                    pn0Var.c = meVar2;
                    meVar2.setWillNotDraw(false);
                    meVar2.setAlpha(0.0f);
                    meVar2.setScaleX(0.1f);
                    meVar2.setScaleY(0.1f);
                    meVar2.setVisibility(4);
                    vi9 vi9Var = new vi9(meVar2);
                    pn0Var.e = vi9Var;
                    vi9Var.d(null, true, false);
                    vi9Var.o = -1;
                    meVar.addView(meVar2, hyg.e(36, 36, 17));
                    this.F0 = pn0Var;
                    this.B0.addView(pn0Var, hyg.c(-1.0f, -1));
                }
                pn0 pn0Var2 = this.F0;
                pn0Var2.w = 0;
                pn0Var2.n = tL_help_appUpdate;
                pn0Var2.s = i7;
                TLRPC.Document document = tL_help_appUpdate.document;
                if (document instanceof TLRPC.TL_document) {
                    pn0Var2.r = gk4.t(null, document);
                }
                if (pn0Var2.getVisibility() != 0) {
                    pn0Var2.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_help_appUpdate.text);
                hh7.b(spannableStringBuilder, tL_help_appUpdate.entities, false, false, false, false, 0);
                pn0Var2.a.setText(spannableStringBuilder);
                boolean z = tL_help_appUpdate.document instanceof TLRPC.TL_document;
                TextView textView4 = pn0Var2.b;
                if (z) {
                    textView4.setText(oo6.M0(2131743271, null).concat(String.format(Locale.US, " (%1$s)", an.j0(tL_help_appUpdate.document.size, false, false))));
                } else {
                    textView4.setText(oo6.M0(2131743271, null));
                }
                q28.f(pn0Var2.s).b(pn0Var2, q28.a2);
                q28.f(pn0Var2.s).b(pn0Var2, q28.b2);
                q28.f(pn0Var2.s).b(pn0Var2, q28.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        dqe.a(this);
        jpe jpeVar = jpe.p1;
        if (jpeVar != null) {
            if (dqe.d() != null) {
                dqe.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                jpeVar.y();
            } else if (VoIPService.getSharedState() == null) {
                jpeVar.x0.b();
            }
            jpeVar.M0 = ((KeyguardManager) jpeVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (dqe.d() != null) {
                dqe.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (dqe.d() != null) {
            dqe.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = r7b.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                q7b q7bVar = ((r7b) it.next()).f;
                if (q7bVar != null) {
                    q7bVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        xu xuVar = P1;
        if (xuVar != null) {
            xuVar.run();
            P1 = null;
        }
        wp7 w1 = wp7.w1(this.S);
        if (w1.A3.contains("SETUP_LOGIN_EMAIL") || w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            Utilities.d.b(new in7(wp7.w1(this.S), (byte) 10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #0 {Exception -> 0x012f, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:9:0x0018, B:11:0x00a1, B:15:0x00af, B:17:0x00be, B:19:0x00c2, B:20:0x012b, B:24:0x00cc, B:27:0x00d2, B:28:0x00db, B:30:0x00df, B:31:0x00e5, B:33:0x00e9, B:35:0x00f2, B:36:0x00f8, B:39:0x0102, B:40:0x010b, B:43:0x0111, B:45:0x0119, B:46:0x0122, B:48:0x0126, B:50:0x0030, B:52:0x0034, B:54:0x003e, B:55:0x0056, B:57:0x0062, B:59:0x007a, B:61:0x0086), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // zu2, yu2, android.app.Activity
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
                    if ((eVar instanceof qx1) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "chat");
                        qx1 qx1Var = (qx1) eVar;
                        if (qx1Var.B4 && qx1Var.k4 == 0) {
                            bundle.putLong("topic_id", qx1Var.c());
                        }
                    } else if ((eVar instanceof yo5) && arguments != null) {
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
                    } else if ((eVar instanceof el1) && arguments != null && arguments.getInt("step") == 0) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "channel");
                    } else if (eVar instanceof jta) {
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
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r1 != null) goto L31;
     */
    @Override // ay4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        lu4 lu4Var;
        iu8 iu8Var;
        super.onStart();
        this.x1 = true;
        qh3 c = qh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = true;
            for (int i = 0; i < arrayList.size(); i++) {
                hu8 hu8Var = (hu8) arrayList.get(i);
                if (hu8Var.c == 1 && (lu4Var = hu8Var.e) != null && !lu4Var.h && (iu8Var = lu4Var.m) != null) {
                    iu8Var.post(new dn4(lu4Var, iu8Var, (byte) 15));
                }
            }
        }
        WeakReference weakReference = f31.e;
        Activity activity = weakReference == null ? null : (Activity) weakReference.get();
        if (activity != null && activity != this) {
            f31.z(activity);
        }
        if (f31.b == null) {
            f31.e = new WeakReference(this);
            try {
                if (TextUtils.isEmpty(f31.d)) {
                    String a = rng.a(this);
                    f31.d = a;
                }
                d31 d31Var = new d31();
                gqa gqaVar = new gqa();
                gqaVar.b = new WeakReference(d31Var);
                f31.c = gqaVar;
                String str = f31.d;
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(str)) {
                    intent.setPackage(str);
                }
                if (!bindService(intent, gqaVar, 33)) {
                    f31.c = null;
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        org.telegram.messenger.a.y = false;
        um5.k(this);
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null) {
            nl5Var.j1();
        }
        z7a z7aVar = z7a.T0;
        if (z7aVar != null) {
            z7aVar.L0 = false;
            z7aVar.v();
        }
    }

    @Override // ay4, android.app.Activity
    public final void onStop() {
        lu4 lu4Var;
        super.onStop();
        kf5 kf5Var = lug.b;
        if (kf5Var != null && kf5Var.e == this && Build.VERSION.SDK_INT < 30) {
            kf5 kf5Var2 = lug.b;
            if (!kf5Var2.f) {
                kf5Var2.c("AUTH_CANCELED");
                lug.b.e();
            }
        }
        this.x1 = false;
        qh3 c = qh3.c();
        ArrayList arrayList = (ArrayList) c.c;
        if (this == ((LaunchActivity) c.f)) {
            c.a = false;
            ((vzb) c.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                hu8 hu8Var = (hu8) arrayList.get(i);
                byte b = hu8Var.c;
                eu8 eu8Var = hu8Var.a;
                if (b == 1 && (lu4Var = hu8Var.e) != null && !lu4Var.h && eu8Var.D0()) {
                    eu8Var.b();
                    hu8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        f31.z(this);
        org.telegram.messenger.a.y = true;
        um5.k(this);
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null) {
            nl5Var.i1();
        }
        z7a z7aVar = z7a.T0;
        if (z7aVar != null) {
            z7aVar.L0 = true;
            z7aVar.v();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        ((vzb) qh3.c().e).g();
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
                ((org.telegram.ui.ActionBar.e) wr1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null) {
                l6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, e31 e31Var) {
        if (e31Var != null) {
            e31Var.d();
        }
        wp7 w1 = wp7.w1(i);
        w1.e2().a(str, null, new fe6((byte) 0, i, this, w1, e31Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        vob a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i >= jArr2.length) {
                z2 = true;
                break;
            }
            TLRPC.User b2 = wp7.w1(this.S).b2(Long.valueOf(jArr2[i]));
            if (b2 != null && !b2.stories_hidden) {
                z2 = false;
                break;
            }
            i++;
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            nob S1 = wp7.w1(this.S).S1();
            ArrayList arrayList = new ArrayList(z2 ? S1.h : S1.g);
            boolean z3 = z2;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    TLRPC.User b22 = wp7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = vsf.f(i4, 1, jArr2[i4], arrayList3);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = vsf.f(i4, 1, jArr2[i4], arrayList2);
                }
            }
            if (!arrayList3.isEmpty() && z) {
                wp7 w1 = wp7.w1(this.S);
                int[] iArr = {arrayList3.size()};
                a56 a56Var = new a56((Object) this, (Object) iArr, (Object) jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    long longValue = ((Long) arrayList3.get(i5)).longValue();
                    dhd dhdVar = new dhd();
                    TLRPC.InputPeer n1 = w1.n1(longValue);
                    dhdVar.peer = n1;
                    if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(dhdVar, new kl7((Object) w1, longValue, (Object) a56Var, (byte) 3));
                    }
                }
                return;
            }
            long e = aee.h(this.S).e();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                long n = cm3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer);
                if (n != e && !arrayList2.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (R instanceof yp3) {
                try {
                    a = vob.a(((yp3) R).I0.h);
                } catch (Exception unused) {
                }
                vob vobVar = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, vobVar, false);
            }
            a = null;
            vob vobVar2 = a;
            R.getOrCreateStoryViewer().z();
            R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, vobVar2, false);
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        gob gobVar;
        gob z2;
        hh7 f;
        hh7 f2;
        TL_stories.StoryItem storyItem2;
        nob S1 = wp7.w1(this.S).S1();
        TL_stories.PeerStories x = S1.x(j);
        vob vobVar = null;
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
                    if (R instanceof yp3) {
                        try {
                            vobVar = vob.a(((yp3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    vob vobVar2 = vobVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, vobVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            gob z3 = S1.z(0, -1, j, true);
            if (z3 == null || (f2 = z3.f(i)) == null) {
                z3 = null;
            } else {
                storyItem = f2.l;
            }
            if (storyItem != null || (z2 = S1.z(1, -1, j, true)) == null || (f = z2.f(i)) == null) {
                gobVar = z3;
            } else {
                storyItem = f.l;
                gobVar = z2;
            }
            if (storyItem != null && gobVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof yp3) {
                    try {
                        vobVar = vob.a(((yp3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                vob vobVar3 = vobVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, gobVar, null, vobVar3, false);
                return;
            }
        }
        ghd ghdVar = new ghd();
        ghdVar.peer = wp7.w1(this.S).n1(j);
        ghdVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(ghdVar, new de6(this, i, j, z));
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
    @Override // sp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(yp3 yp3Var, ArrayList arrayList, final CharSequence charSequence, boolean z, boolean z2, int i, final int i2, h2e h2eVar) {
        qx1 qx1Var;
        final qx1 qx1Var2;
        CharSequence charSequence2;
        boolean z3;
        hh7 hh7Var;
        qx1 qx1Var3;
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
        final int currentAccount = yp3Var != null ? yp3Var.getCurrentAccount() : launchActivity4.S;
        Uri uri = launchActivity4.b0;
        boolean z10 = true;
        boolean z11 = false;
        if (uri != null) {
            ArrayList arrayList6 = launchActivity4.a0 != null ? new ArrayList(launchActivity4.a0) : null;
            df dfVar = new df(3, null, launchActivity4);
            xoa.B(currentAccount).P(((ls7) arrayList5.get(0)).a, launchActivity4.b0, launchActivity4.a0, new yd6(launchActivity4, currentAccount, yp3Var, z, arrayList6, uri, dfVar));
            try {
                dfVar.r(300L);
            } catch (Exception unused) {
            }
            launchActivity3 = launchActivity4;
            r10 = 0;
        } else {
            yp3 yp3Var2 = yp3Var;
            final boolean z12 = yp3Var2 == null || yp3Var2.O2 || z2;
            int i7 = i != 0 ? i : yp3Var2 == null ? 0 : yp3Var2.P2;
            boolean z13 = yp3Var2 != null && yp3Var2.R2;
            if (arrayList5.size() <= 1) {
                long j3 = ((ls7) arrayList5.get(0)).a;
                Bundle m = rw2.m("scrollToTopOnResume", true);
                if (!an.S1()) {
                    q28.f(currentAccount).k(q28.s, new Object[0]);
                }
                if (cm3.B(j3)) {
                    m.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (cm3.D(j3)) {
                    m.putLong("user_id", j3);
                } else {
                    m.putLong("chat_id", -j3);
                }
                if (wp7.w1(currentAccount).C(m, yp3Var2, null, null)) {
                    qx1 qx1Var4 = new qx1(m);
                    ix4.a(qx1Var4, (ls7) arrayList5.get(0));
                    qx1Var = qx1Var4;
                }
                return false;
            }
            qx1Var = null;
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
                if (dl.h(launchActivity4, launchActivity4.S, ((ls7) arrayList5.get(i8)).a, size2 > 1)) {
                    return false;
                }
            }
            if (h2eVar != null) {
                h2eVar.removeSelfFromStack();
            }
            ArrayList arrayList11 = launchActivity4.e0;
            if (arrayList11 != null && arrayList11.size() == 1) {
                ArrayList arrayList12 = launchActivity4.h0;
                if (!arrayList12.isEmpty()) {
                    in8 in8Var = new in8((org.telegram.ui.ActionBar.e) w50.g(1, arrayList12), null, null, launchActivity4.f0, null, null, null, null, null);
                    qx1Var2 = qx1Var;
                    final int i9 = i7;
                    in8Var.D1 = new w52() { // from class: zd6
                        @Override // w52
                        public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z14, int i10, long j4) {
                            hh7 hh7Var2;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message2;
                            String str2 = LaunchActivity.I1;
                            qx1 qx1Var5 = qx1Var2;
                            if (qx1Var5 != null) {
                                ((ActionBarLayout) LaunchActivity.this.O()).U(qx1Var5, true, false);
                            }
                            k5 a = k5.a(aee.w0);
                            int i11 = a.a;
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList13 = arrayList5;
                                if (i12 >= arrayList13.size()) {
                                    return;
                                }
                                long j5 = ((ls7) arrayList13.get(i12)).a;
                                long j6 = ((ls7) arrayList13.get(i12)).b;
                                if (j6 == 0 || (g = wp7.w1(i11).m4.g(-j5, j6)) == null || (message2 = g.topicStartMessage) == null) {
                                    hh7Var2 = null;
                                } else {
                                    hh7Var2 = new hh7(i11, message2, false, false);
                                    hh7Var2.p = true;
                                }
                                hh7 hh7Var3 = hh7Var2;
                                int i13 = i9;
                                int i14 = i10 != 0 ? i10 : i13;
                                int i15 = i2;
                                voa g2 = voa.g(tL_userContact_old2, j5, hh7Var3, hh7Var3, null, null, z14, i14, i15);
                                CharSequence charSequence11 = charSequence;
                                if (TextUtils.isEmpty(charSequence11)) {
                                    g2.Q = 0L;
                                }
                                g2.L = false;
                                xoa.B(currentAccount).q0(g2);
                                if (!TextUtils.isEmpty(charSequence11)) {
                                    xoa.Z(a, charSequence11, j5, 0L, z12, i10 != 0 ? i10 : i13, i15);
                                }
                                i12++;
                            }
                        }

                        @Override // w52
                        public final void a(ArrayList arrayList13, String str2, boolean z14, int i10, long j4, boolean z15) {
                        }
                    };
                    ((org.telegram.ui.ActionBar.e) w50.g(1, arrayList12)).showDialog(in8Var);
                    launchActivity3 = launchActivity4;
                    qx1 qx1Var5 = qx1Var2;
                    if (yp3Var != null && qx1Var5 == null && !z10) {
                        yp3Var.finishFragment();
                    }
                    r10 = 0;
                }
            }
            qx1Var2 = qx1Var;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence2 = charSequence;
            } else {
                launchActivity4.X = charSequence;
                charSequence2 = null;
            }
            Object[] objArr = yp3Var2 != null && yp3Var2.G3();
            if (objArr != false) {
                ArrayList arrayList13 = yp3Var2.I2;
                ArrayList arrayList14 = new ArrayList();
                if (arrayList13 != null) {
                    int size3 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList13.get(i10);
                        i10++;
                        f17 f17Var = (f17) obj;
                        woa woaVar = new woa();
                        boolean z14 = f17Var.b;
                        if (z14 || (str = f17Var.h) == null) {
                            String str2 = f17Var.I;
                            if (str2 != null) {
                                woaVar.c = str2;
                            }
                        } else {
                            woaVar.c = str;
                        }
                        woaVar.e = f17Var.c;
                        woaVar.f = f17Var.g;
                        woaVar.o = z14;
                        woaVar.p = f17Var.d();
                        woaVar.q = f17Var.i();
                        boolean z15 = z11;
                        woaVar.z = f17Var.m;
                        woaVar.A = f17Var.P;
                        CharSequence charSequence11 = f17Var.a;
                        woaVar.d = charSequence11 != null ? charSequence11.toString() : null;
                        woaVar.i = f17Var.n;
                        woaVar.j = f17Var.r;
                        woaVar.h = f17Var.x;
                        woaVar.k = f17Var.s;
                        woaVar.r = f17Var.L;
                        woaVar.x = f17Var.c();
                        arrayList14.add(woaVar);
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
                    ArrayList Z = c57.e0(launchActivity4.S).Z(charSequenceArr, z16, true);
                    CharSequence charSequence13 = charSequenceArr[z16 ? 1 : 0];
                    String charSequence14 = charSequence13 == null ? null : charSequence13.toString();
                    for (int i11 = 0; i11 < launchActivity4.Y.size(); i11++) {
                        woa woaVar2 = (woa) launchActivity4.Y.get(i11);
                        if (i11 == 0) {
                            woaVar2.d = charSequence14;
                            woaVar2.i = Z;
                        } else {
                            woaVar2.d = null;
                            woaVar2.i = null;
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
                long j4 = ((ls7) arrayList5.get(i12)).a;
                long j5 = ((ls7) arrayList5.get(i12)).b;
                k5 a = k5.a(aee.w0);
                int i13 = a.a;
                if (j5 != 0) {
                    z3 = z17;
                    TLRPC.TL_forumTopic g = wp7.w1(i13).m4.g(-j4, j5);
                    if (g != null && (message = g.topicStartMessage) != null) {
                        hh7 hh7Var2 = new hh7(i13, message, false, false);
                        hh7Var2.p = true;
                        hh7Var = hh7Var2;
                        if (qx1Var2 == null) {
                            ((ActionBarLayout) launchActivity4.O()).U(qx1Var2, yp3Var2 != null, yp3Var2 == null || launchActivity4.V != null || ((arrayList4 = launchActivity4.Y) != null && arrayList4.size() > 0));
                            boolean z18 = yp3Var2 != null;
                            String str3 = launchActivity4.V;
                            if (str3 == null || j5 != 0 || objArr == true) {
                                ArrayList arrayList15 = launchActivity4.Y;
                                if (arrayList15 == null || arrayList15.size() <= 0 || j5 != 0 || objArr == true) {
                                    boolean z19 = z13;
                                    z3 = z18;
                                    CharSequence charSequence16 = charSequence15;
                                    i3 = i13;
                                    qx1Var3 = qx1Var2;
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
                                        xoa.V(k5Var, arrayList16, arrayList16, null, charSequence8, null, j2, hh7Var, hh7Var, z12, i7);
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
                                                ((woa) launchActivity4.Y.get(0)).i = c57.e0(launchActivity4.S).Z(charSequenceArr2, false, true);
                                                ((woa) launchActivity4.Y.get(0)).d = charSequenceArr2[0].toString();
                                                launchActivity4.X = null;
                                            }
                                            ArrayList arrayList18 = launchActivity4.Y;
                                            int i14 = i7;
                                            hh7 hh7Var3 = hh7Var;
                                            xoa.W(k5Var, arrayList18, j2, hh7Var3, hh7Var, null, null, z19, arrayList18.size() > 1, null, null, z12, i14, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                            j2 = j2;
                                            z13 = z19;
                                            i7 = i14;
                                            hh7Var = hh7Var3;
                                        }
                                        charSequence15 = charSequence16;
                                    }
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    ArrayList arrayList19 = launchActivity4.Y;
                                    CharSequence charSequence20 = (charSequence2 == null || charSequence2.length() == 0) ? launchActivity4.X : charSequence2;
                                    boolean z20 = z13;
                                    ArrayList c6 = qx1.c6(arrayList19, qx1Var2.B(), charSequence20);
                                    if (c6.isEmpty()) {
                                        z3 = z18;
                                        charSequence9 = charSequence15;
                                        i3 = i13;
                                        z9 = false;
                                        qx1Var3 = qx1Var2;
                                        j = j5;
                                        charSequence10 = null;
                                    } else {
                                        if (qx1Var2.getParentActivity() != null) {
                                            boolean[] zArr = new boolean[c6.size()];
                                            Arrays.fill(zArr, true);
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            PhotoViewer.s0().U1(null, qx1Var2, qx1Var2.Na);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            ArrayList arrayList20 = new ArrayList(c6);
                                            int size4 = c6.size() - 1;
                                            kv1 kv1Var = new kv1(qx1Var2, c6, zArr);
                                            i3 = i13;
                                            qx1 qx1Var6 = qx1Var2;
                                            j = j5;
                                            s0.p1(arrayList20, size4, 0, false, kv1Var, qx1Var6);
                                            qx1Var3 = qx1Var6;
                                            charSequence10 = null;
                                        } else {
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            i3 = i13;
                                            qx1Var3 = qx1Var2;
                                            j = j5;
                                            charSequence10 = null;
                                            qx1Var3.N6(charSequence20, null);
                                            qx1Var3.Nb(0, c6, false, false);
                                            qx1Var3.K4();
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
                                qx1Var2.Qa(launchActivity4.X, str3);
                                launchActivity4.X = null;
                                z3 = z18;
                                j2 = j4;
                                i3 = i13;
                                z7 = true;
                                z8 = false;
                                qx1Var3 = qx1Var2;
                                k5Var = a;
                                j = j5;
                            }
                            z4 = z13;
                            z6 = z7;
                            z5 = z8;
                        } else {
                            qx1Var3 = qx1Var2;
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
                                xoa.V(k5Var, arrayList21, arrayList21, null, charSequence3, null, j2, hh7Var, hh7Var, z12, i7);
                                charSequence15 = charSequence3;
                            } else {
                                charSequence15 = charSequence21;
                            }
                            if (launchActivity4.Y != null) {
                                CharSequence charSequence24 = launchActivity4.X;
                                if (charSequence24 != null && charSequence24.length() <= 1024) {
                                    CharSequence[] charSequenceArr3 = {launchActivity4.X};
                                    ((woa) launchActivity4.Y.get(0)).i = c57.e0(launchActivity4.S).Z(charSequenceArr3, false, true);
                                    ((woa) launchActivity4.Y.get(0)).d = charSequenceArr3[0].toString();
                                    launchActivity4.X = null;
                                }
                                ArrayList arrayList22 = launchActivity4.Y;
                                int i15 = i7;
                                hh7 hh7Var4 = hh7Var;
                                boolean z21 = z13;
                                xoa.W(k5Var, arrayList22, j2, hh7Var4, hh7Var, null, null, z21, arrayList22.size() > 1, null, null, z12, i15, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                j2 = j2;
                                z4 = z21;
                                i7 = i15;
                                hh7Var = hh7Var4;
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
                            xoa.V(k5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence25, launchActivity4.c0, j2, hh7Var, hh7Var, z12, i7);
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
                                tL_document.id = pwa.p();
                                tL_document.user_id = aee.h(i3).e();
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
                                ArrayList Z2 = c57.e0(launchActivity4.S).Z(charSequenceArr4, false, true);
                                xoa B = xoa.B(i3);
                                String absolutePath = file.getAbsolutePath();
                                CharSequence charSequence26 = charSequenceArr4[0];
                                long j6 = j2;
                                hh7 hh7Var5 = hh7Var;
                                int i16 = i7;
                                voa f = voa.f(tL_document, null, absolutePath, j6, hh7Var5, hh7Var, charSequence26 == null ? null : charSequence26.toString(), Z2, null, null, z12, i16, i2, 0, null, null, false);
                                j2 = j6;
                                hh7Var = hh7Var5;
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
                                    D0(k5Var2, yp3Var2, charSequence6, j2, hh7Var, j7, z12, i7, i2);
                                } else {
                                    i5 = i4;
                                }
                                arrayList3 = launchActivity.e0;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    i6 = i5;
                                    while (i6 < launchActivity.e0.size()) {
                                        TLRPC.User user = (TLRPC.User) launchActivity.e0.get(i6);
                                        xoa B2 = xoa.B(currentAccount);
                                        long j8 = j2;
                                        hh7 hh7Var6 = hh7Var;
                                        voa g2 = voa.g(user, j8, hh7Var6, hh7Var, null, null, z12, i7, i2);
                                        j2 = j8;
                                        hh7Var = hh7Var6;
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
                                    D0(k5Var2, yp3Var, charSequence7, j2, hh7Var, j7, z12, i7, i2);
                                }
                                i12++;
                                yp3Var2 = yp3Var;
                                arrayList5 = arrayList;
                                charSequence2 = charSequence7;
                                qx1Var2 = qx1Var3;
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
                        yp3Var2 = yp3Var;
                        arrayList5 = arrayList;
                        charSequence2 = charSequence7;
                        qx1Var2 = qx1Var3;
                        launchActivity4 = launchActivity2;
                        z13 = z4;
                        z17 = z22;
                        charSequence15 = charSequence5;
                    }
                } else {
                    z3 = z17;
                }
                hh7Var = null;
                if (qx1Var2 == null) {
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
                xoa.V(k5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence252, launchActivity4.c0, j2, hh7Var, hh7Var, z12, i7);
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
                yp3Var2 = yp3Var;
                arrayList5 = arrayList;
                charSequence2 = charSequence7;
                qx1Var2 = qx1Var3;
                launchActivity4 = launchActivity2;
                z13 = z4;
                z17 = z222;
                charSequence15 = charSequence5;
            }
            z10 = z17;
            launchActivity3 = launchActivity4;
            qx1 qx1Var52 = qx1Var2;
            if (yp3Var != null) {
                yp3Var.finishFragment();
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

    public final void s0(TLRPC.TL_theme tL_theme, TLRPC.TL_wallPaper tL_wallPaper, eqd eqdVar) {
        int i = eqdVar.j0;
        dqd d = eqdVar.d(tL_theme, this.S, 0);
        eqdVar.d0 = eqdVar.c0;
        eqdVar.u(d.a);
        d.s = tL_wallPaper;
        u0(new atd(eqdVar, i != eqdVar.j0, 0, false, false));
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
            tL_forumTopic2 = wp7.w1(i).m4.g(chat.id, i6);
        } else {
            i6 = i2;
            tL_forumTopic2 = tL_forumTopic;
        }
        if (tL_forumTopic2 == null) {
            j5d j5dVar = new j5d();
            j5dVar.peer = wp7.w1(this.S).n1(-chat.id);
            j5dVar.topics.add(Integer.valueOf(i6));
            ConnectionsManager.getInstance(i).sendRequest(j5dVar, new RequestDelegate() { // from class: md6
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
                    an.h3(new Runnable() { // from class: qd6
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = LaunchActivity.I1;
                            if (tL_error == null) {
                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                dv6 dv6Var = new dv6();
                                for (int i12 = 0; i12 < tL_messages_forumTopics.messages.size(); i12++) {
                                    dv6Var.k(tL_messages_forumTopics.messages.get(i12).id, tL_messages_forumTopics.messages.get(i12));
                                }
                                int i13 = i7;
                                wp7.w1(i13).q4(tL_messages_forumTopics.users, false);
                                wp7.w1(i13).j4(tL_messages_forumTopics.chats, false);
                                h1e h1eVar = wp7.w1(i13).m4;
                                TLRPC.Chat chat3 = chat2;
                                h1eVar.v(chat3.id, tL_messages_forumTopics.topics, dv6Var, false, 2, -1);
                                h1e h1eVar2 = wp7.w1(i13).m4;
                                long j = chat3.id;
                                int i14 = i8;
                                LaunchActivity.this.t0(i13, i14, chat3, i9, h1eVar2.g(j, i14), runnable2, str3, num2, bArr2, i10, arrayList3, i11);
                            }
                        }
                    });
                }
            });
            return;
        }
        ArrayList arrayList3 = this.h0;
        org.telegram.ui.ActionBar.e eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) w50.g(1, arrayList3) : null;
        if (eVar instanceof qx1) {
            qx1 qx1Var = (qx1) eVar;
            if (qx1Var.a() == (-chat.id) && qx1Var.B4 && qx1Var.c() == tL_forumTopic2.id) {
                if (str != null) {
                    qx1Var.Yb(i3, i5, str);
                }
                qx1Var.p8 = num;
                qx1Var.Eb(i3, i4, true, 0, true, 0, null, null, null);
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
        qx1 qx1Var2 = new qx1(bundle);
        if (arrayList.isEmpty()) {
            TLRPC.Message message = new TLRPC.Message();
            message.id = 1;
            message.action = new TLRPC.TL_messageActionChannelMigrateFrom();
            arrayList2 = arrayList;
            arrayList2.add(new hh7(i, message, false, false));
        } else {
            arrayList2 = arrayList;
        }
        qx1Var2.cc(arrayList2, chat, i3, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i3 != tL_forumTopic2.id) {
            if (str != null) {
                qx1Var2.Yb(i3, i5, str);
            } else {
                qx1Var2.p8 = num;
                qx1Var2.k8 = i3;
            }
            qx1Var2.Eb(i3, i4, true, 0, true, 0, null, null, null);
        }
        u0(qx1Var2);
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
    @Override // sp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(yp3 yp3Var) {
        vqb l;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = this.Y;
        if (arrayList == null || arrayList.isEmpty()) {
            String str = this.V;
            if (str != null) {
                f17 f17Var = new f17(0, str, 0, true, 0, 0);
                try {
                    Bitmap q = xoa.q(1, str);
                    File file = new File(gk4.B(4), "-2147483648_" + pwa.p() + ".jpg");
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            q.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            f17Var.c = file.getAbsolutePath();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                lk4.g(th, true);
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
                l = vqb.l(f17Var);
            }
            l = null;
        } else {
            ArrayList c6 = qx1.c6(this.Y, false, null);
            if (!c6.isEmpty()) {
                l = vqb.l((f17) c6.get(0));
            }
            l = null;
        }
        if (l == null) {
            return false;
        }
        xz n = wp7.w1(this.S).S1().n();
        if (n != null && n.a(this.S, 1)) {
            yp3Var.showDialog(new ih6(n.b(), this.S, null, this, yp3Var));
            return false;
        }
        l.o = true;
        l.M = false;
        nub.D(this, this.S).S(null, l, 0L);
        yp3Var.finishFragment();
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
                m94 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                ee6 ee6Var = new ee6(this, b);
                TLRPC.User b2 = wp7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    ee6Var.a(b2);
                    return;
                } else {
                    ms7.b0(this.S).a.b(new yi2((Object) this, j, (Object) ee6Var, (byte) 29));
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

    public final void x0(Long l, fc6 fc6Var, e31 e31Var, vf2 vf2Var) {
        uj1 I0 = wp7.w1(this.S).I0();
        if (e31Var != null) {
            e31Var.d();
        }
        I0.a(l.longValue(), new jg5(this, e31Var, fc6Var, I0, l, vf2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final TLRPC.TL_wallPaper tL_wallPaper, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final e31 e31Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final TLRPC.User user, final fc6 fc6Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        g4d g4dVar = new g4d();
        n2c n2cVar = new n2c();
        n2cVar.bot_id = wp7.w1(i).u1(user);
        n2cVar.short_name = str26;
        g4dVar.app = n2cVar;
        ConnectionsManager.getInstance(i).sendRequest(g4dVar, new RequestDelegate() { // from class: bd6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final e31 e31Var2 = e31Var;
                if (e31Var2 != null) {
                    e31Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (tL_error == null) {
                    final TLRPC.TL_messages_botApp tL_messages_botApp = (TLRPC.TL_messages_botApp) tLObject;
                    final fc6 fc6Var2 = fc6Var;
                    final TLRPC.User user2 = user;
                    final String str31 = str27;
                    final boolean z17 = z6;
                    final boolean z18 = z5;
                    an.h3(new Runnable() { // from class: jd6
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str32 = LaunchActivity.I1;
                            fc6Var2.run();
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
                            rd6 rd6Var = new rd6(launchActivity2, eVar, i8, user3, tL_messages_botApp2, atomicBoolean, str33, z19, z20, z21, z22);
                            if (z17) {
                                rd6Var.run();
                                return;
                            }
                            if (tL_messages_botApp2.inactive && z18) {
                                dq3 dq3Var = new dq3(rd6Var, (byte) 22);
                                e31 e31Var3 = e31Var2;
                                w2f.a(launchActivity2, dq3Var, e31Var3 != null ? new k46(e31Var3, (byte) 5) : null);
                            } else if (tL_messages_botApp2.request_write_access || z22) {
                                dl.m(eVar, atomicBoolean, user3, rd6Var);
                            } else {
                                rd6Var.run();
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
                an.h3(new Runnable() { // from class: id6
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
                        launchActivity2.C0(i13, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, z26, num5, l5, l6, num6, str72, hashMap3, str73, str74, str75, str76, tL_wallPaper3, str77, str78, str79, str80, z27, str81, z28 ? 1 : 0, i8, str54, str55, str56, null, null, e31Var2, z13, i9, false, i10, i11, null, null, z22, str57, z14, z15, z16, z23, z24, str58, null, z25, null);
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
        ofArgb.addUpdateListener(new ce6(this, (byte) 1));
        this.F1.addListener(new dp(this, i, (byte) 5));
        this.F1.setInterpolator(c93.h);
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

    @Override // sw5
    public final void e(int[] iArr) {
    }
}
