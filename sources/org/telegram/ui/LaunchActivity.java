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
import org.telegram.ui.l;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class LaunchActivity extends ti0 implements hr5, ax7, um3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static ju P1;
    public static LaunchActivity Q1;
    public xz0 A0;
    public ze A1;
    public vu3 B0;
    public ze B1;
    public u98 C0;
    public boolean C1;
    public long D1;
    public jie E0;
    public int[] E1;
    public tm0 F0;
    public ValueAnimator F1;
    public wpb G1;
    public ze H0;
    public int H1;
    public View I0;
    public ze J0;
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
    public q4d U0;
    public String V;
    public xle V0;
    public String W;
    public TLRPC.TL_theme W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public ze Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public oea b1;
    public String c0;
    public ru3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public i64 h1;
    public gl i1;
    public y2g j1;
    public fc5 k0;
    public boolean k1;
    public ArrayList l0;
    public ow4 l1;
    public ArrayList m0;
    public z86 m1;
    public String n0;
    public a96 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public uoe q0;
    public v51 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public zia s1;
    public ActionBarLayout t0;
    public zia t1;
    public ActionBarLayout u0;
    public c96 v0;
    public k86 v1;
    public FrameLayout w0;
    public ng2 w1;
    public qa1 x0;
    public boolean x1;
    public tx5 y0;
    public ViewGroup y1;
    public x86 z0;
    public final r48 z1;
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
    public final v86 g1 = new v86();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new r48(this);
        this.H1 = 0;
    }

    public static void D0(j5 j5Var, an3 an3Var, CharSequence charSequence, long j, dc7 dc7Var, long j2, boolean z, int i, int i2) {
        voa voaVar;
        voa voaVar2;
        int i3 = j5Var.a;
        boolean z2 = an3Var == null || (voaVar2 = an3Var.L2) == null || voaVar2.n;
        d5d d5dVar = null;
        if (z2 && an3Var != null && (voaVar = an3Var.L2) != null) {
            d5dVar = voaVar.getLoadedWebPage();
        }
        d5d d5dVar2 = d5dVar;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (d5dVar2 == null && z2) {
            oha.Z(j5Var, charSequence, j, j2, z, i, i2);
            return;
        }
        CharSequence G = oha.G(charSequence);
        if (G == null || G.length() == 0) {
            return;
        }
        CharSequence[] charSequenceArr = {G};
        oha.B(i3).q0(mha.c(charSequenceArr[0].toString(), j, dc7Var, dc7Var, d5dVar2, z2, zz6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, wrb wrbVar, String str, boolean z) {
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = wrbVar.bot_id;
            t0g b = t0g.b(i, j, j, wrbVar.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(wrbVar.bot_id));
                String I12 = b2 == null ? null : mk7.w1(i).I1(b2.restriction_reason);
                if (!TextUtils.isEmpty(I12)) {
                    mk7.w1(i);
                    mk7.k5(I12, R);
                    return;
                }
                ny0 ny0Var = new ny0(launchActivity, R.getResourceProvider());
                ny0Var.F0 = false;
                ny0Var.B(z);
                ny0Var.p0 = launchActivity;
                ny0Var.x(R, b);
                ny0Var.show();
            }
        }
    }

    public static void L() {
        ArrayList<zh0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            y54 v = T.getParentLayout() instanceof ActionBarLayout ? ((ActionBarLayout) T.getParentLayout()).v() : null;
            if (v != null && (arrayList = v.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    v.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<zh0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ny0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((ny0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((ny0) obj).m(true);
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
            return ((ActionBarLayout) ((lr5) h50.g(1, N1.T))).r();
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
            return ((lr5) h50.g(1, N1.T)).getLastFragment();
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
            return ((lr5) h50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getSafeLastFragment();
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        return str2 == null ? fj6.M0(i, str) : str2;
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
                ug4.g(e, true);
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
        wpb wpbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity == null || (decorView = launchActivity.getWindow().getDecorView()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ((wpbVar = launchActivity.G1) == null || ((View) wpbVar.a) != decorView)) {
            launchActivity.G1 = new wpb(decorView);
        }
        wpb wpbVar2 = launchActivity.G1;
        if (wpbVar2 != null) {
            View view = (View) wpbVar2.a;
            ArrayList arrayList = wpbVar2.b;
            if (arrayList.size() < 7) {
                float max = (Math.max(Math.max(lvh.a(0.0f, 0.0f, f, f2), lvh.a(view.getWidth(), 0.0f, f, f2)), Math.max(lvh.a(0.0f, view.getHeight(), f, f2), lvh.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (nm.p * 1200.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                vpb vpbVar = new vpb(f, f2, f3);
                ofFloat.addUpdateListener(new ueb(wpbVar2, vpbVar, (byte) 1));
                ofFloat.addListener(new wa8((Object) wpbVar2, (Object) vpbVar, (byte) 22));
                ofFloat.setInterpolator(i63.g);
                ofFloat.setDuration((long) (max * 1000.0f));
                arrayList.add(vpbVar);
                wpbVar2.i();
                ofFloat.start();
            }
        }
    }

    public static d96 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new d96(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = z21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        oj0 e = oj0.e();
        String str = e.a;
        lj0 lj0Var = (str == null || (i = e.b) == 0) ? null : new lj0(str, i, e.c);
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        lh7 lh7Var = new lh7((Object) this, z3, (Object) lj0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        oj0.e().a(lh7Var, z);
    }

    public final int A0(final int i, final m66 m66Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final bxb bxbVar, final Runnable runnable, final String str, final int i2, final int i3) {
        if (bxbVar == null) {
            return 0;
        }
        final w0e w0eVar = new w0e();
        w0eVar.peer = mk7.o1(bxbVar);
        w0eVar.msg_id = num2 != null ? num.intValue() : (int) l.longValue();
        return ConnectionsManager.getInstance(i).sendRequest(w0eVar, new RequestDelegate() { // from class: c76
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final bxb bxbVar2 = bxbVar;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final w0e w0eVar2 = w0eVar;
                final m66 m66Var2 = m66Var;
                nm.h3(new Runnable() { // from class: m76
                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(5:3|(1:5)|6|7|(5:14|(3:16|(1:18)|19)(3:33|(1:(1:36)(1:(1:39)(1:40)))(1:(1:(1:43)(1:(1:45)(1:46))))|37)|20|(2:31|32)|(2:23|29)(1:30)))|47|48|(1:50)|20|(0)|(0)(0)|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
                    
                        ug4.g(r0, true);
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #0 {Exception -> 0x0152, blocks: (B:32:0x0149, B:23:0x014e), top: B:31:0x0149 }] */
                    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        m66 m66Var3;
                        String str4 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof ced;
                        Runnable runnable3 = runnable2;
                        if (z) {
                            ced cedVar = (ced) tLObject2;
                            int i7 = i4;
                            mk7.w1(i7).o4(cedVar.users, false);
                            mk7.w1(i7).h4(cedVar.chats, false);
                            ArrayList arrayList2 = new ArrayList();
                            int size = cedVar.messages.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                arrayList2.add(new dc7(t9f.w0, cedVar.messages.get(i8), true, true));
                            }
                            boolean isEmpty = arrayList2.isEmpty();
                            bxb bxbVar3 = bxbVar2;
                            Long l3 = l2;
                            if (!isEmpty || (bxbVar3.forum && l3 != null && l3.longValue() == 1)) {
                                boolean z2 = bxbVar3.forum;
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
                                    launchActivity2.t0(i7, longValue, bxbVar3, num7.intValue(), null, runnable3, str5, num9, bArr3, i5, arrayList2, i9);
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -dc7.E0(((dc7) arrayList2.get(0)).k));
                                    bundle.putInt("message_id", Math.max(1, num8.intValue()));
                                    yv1 yv1Var = new yv1(bundle);
                                    yv1Var.cc(arrayList2, bxbVar3, w0eVar2.msg_id, cedVar.read_inbox_max_id, cedVar.read_outbox_max_id, null);
                                    if (num7 != null) {
                                        if (bArr3 != null) {
                                            yv1Var.q8 = bArr3;
                                            yv1Var.k8 = num7.intValue();
                                        } else if (str5 != null) {
                                            yv1Var.Yb(num7.intValue(), i9, str5);
                                        } else {
                                            yv1Var.p8 = num9;
                                            yv1Var.k8 = num7.intValue();
                                        }
                                    } else if (l3 != null) {
                                        if (bArr3 != null) {
                                            yv1Var.q8 = bArr3;
                                            yv1Var.k8 = num8.intValue();
                                        } else if (str5 != null) {
                                            yv1Var.Yb(num8.intValue(), i9, str5);
                                        } else {
                                            yv1Var.p8 = num9;
                                            yv1Var.k8 = num8.intValue();
                                        }
                                    }
                                    launchActivity2.u0(yv1Var);
                                }
                                m66Var3 = m66Var2;
                                if (m66Var3 != null) {
                                    try {
                                        m66Var3.run();
                                    } catch (Exception e) {
                                        ug4.g(e, true);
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
                            v41.b0((e) arrayList.get(arrayList.size() - 1)).t(fj6.M0(2131752259, null), null).j();
                        }
                        m66Var3 = m66Var2;
                        if (m66Var3 != null) {
                        }
                        if (runnable3 == null) {
                        }
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S != t9f.w0 || this.s1 == null) {
            zia ziaVar = this.s1;
            if (ziaVar != null) {
                ziaVar.a();
                this.s1 = null;
            }
            int i = t9f.w0;
            this.S = i;
            zia ziaVar2 = new zia(ex7.f(i), this);
            ziaVar2.b(ex7.t3);
            ziaVar2.b(ex7.J2);
            ziaVar2.b(ex7.l0);
            ziaVar2.b(ex7.f5);
            ziaVar2.b(ex7.V1);
            ziaVar2.b(ex7.O0);
            ziaVar2.b(ex7.h3);
            ziaVar2.b(ex7.i3);
            ziaVar2.b(ex7.j3);
            ziaVar2.b(ex7.T0);
            ziaVar2.b(ex7.e1);
            ziaVar2.b(ex7.P);
            ziaVar2.b(ex7.P0);
            ziaVar2.b(ex7.a2);
            ziaVar2.b(ex7.b2);
            ziaVar2.b(ex7.x1);
            ziaVar2.b(ex7.x2);
            ziaVar2.b(ex7.z1);
            ziaVar2.b(ex7.r5);
            ziaVar2.b(ex7.o5);
            ziaVar2.b(ex7.A5);
            ziaVar2.b(ex7.Z5);
            this.s1 = ziaVar2;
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
    
        ug4.g(r6, true);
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
        int i = t9f.w0;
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
        ze zeVar = new ze(3, null, this);
        byte b = 1;
        int[] iArr = {0};
        String s = pg4.s(MediaController.w(uri));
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
                        ug4.g(e, true);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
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
                                    ug4.g(e4, true);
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
                    ug4.g(e5, true);
                } catch (Exception e6) {
                    ug4.g(e6, true);
                }
            }
        }
        if (str != null) {
            myd mydVar = new myd();
            mydVar.import_head = str;
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(mydVar, new vi(this, uri, i, zeVar));
            zeVar.setOnCancelListener(new rb4(b, i, iArr));
            try {
                zeVar.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            ow4 ow4Var = this.l1;
            if (ow4Var == null && apa.n) {
                ow4Var = ow4.a(this, this.y0);
                this.l1 = ow4Var;
            }
            if (ow4Var == null || apa.n) {
                return;
            }
            ow4Var.b();
            this.l1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final q4d q4dVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, final String str26, final String str27, final e21 e21Var, final boolean z3, final int i4, final boolean z4, final int i5, final int i6, final String str28, final String str29, final boolean z5, final String str30, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str31, final Integer num3, final boolean z11, final byte[] bArr) {
        m66 m66Var;
        final byte b;
        ze zeVar;
        int[] iArr;
        final int i7;
        f24 f24Var;
        meb mebVar;
        bxb bxbVar;
        if (i2 == 0 && t9f.c() >= 2 && hashMap != null) {
            qk.i(this, new mk() { // from class: m86
                @Override // mk
                public final void a(int i8) {
                    String str32 = LaunchActivity.I1;
                    LaunchActivity launchActivity = LaunchActivity.this;
                    if (i8 != i) {
                        launchActivity.P0(i8);
                    }
                    launchActivity.C0(i8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, num, l, l2, num2, str13, hashMap, str14, str15, str16, str17, q4dVar, str18, str19, str20, str21, z2, str22, 1, i3, str23, str24, str25, str26, str27, e21Var, z3, i4, z4, i5, i6, str28, str29, z5, str30, z6, z7, z8, z9, z10, str31, num3, z11, bArr);
                }
            }).show();
            return;
        }
        final e21 e21Var2 = e21Var;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        final byte b2 = 0;
        if (str16 != null) {
            SparseArray sparseArray = ex7.e().a;
            int i8 = ex7.p4;
            if (sparseArray.indexOfKey(i8) >= 0) {
                ex7.e().k(i8, str16);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = fj6.M0(R.string.AppName, null);
            ze zeVar2 = alertDialog$Builder.a;
            zeVar2.V = M0;
            zeVar2.X = nm.X2(fj6.a0(null, null, 2131747299, str16));
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            G0(alertDialog$Builder);
            return;
        }
        if (str17 != null) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            String M02 = fj6.M0(2131753848, null);
            ze zeVar3 = alertDialog$Builder2.a;
            zeVar3.V = M02;
            zeVar3.X = fj6.M0(2131753838, null);
            alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
            G0(alertDialog$Builder2);
            return;
        }
        ze zeVar4 = new ze(3, null, this);
        final m66 m66Var2 = new m66(e21Var2, zeVar4, (byte) 9);
        final int[] iArr2 = {0};
        if (str10 != null) {
            fwd fwdVar = new fwd();
            fwdVar.token = str10;
            final byte b3 = 0;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(fwdVar, new RequestDelegate(this) { // from class: o86
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            nm.h3(new b76(this.b, tLObject, i, str10, tL_error, m66Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            nm.h3(new xe7((Object) this.b, (Object) tLObject, i, (Object) str10, (Object) m66Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            nm.h3(new b76(this.b, tL_error, tLObject, i, str10, m66Var2));
                            break;
                    }
                }
            });
        } else if (str11 != null) {
            avd avdVar = new avd();
            avdVar.slug = str11;
            final byte b4 = 1;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(avdVar, new RequestDelegate(this) { // from class: o86
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b4) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            nm.h3(new b76(this.b, tLObject, i, str11, tL_error, m66Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            nm.h3(new xe7((Object) this.b, (Object) tLObject, i, (Object) str11, (Object) m66Var2, (byte) 19));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            nm.h3(new b76(this.b, tL_error, tLObject, i, str11, m66Var2));
                            break;
                    }
                }
            });
        } else {
            byte b5 = 15;
            if (str29 != null) {
                h15 c5 = h15.c(this.S);
                nbf nbfVar = new nbf(this) { // from class: p86
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // nbf
                    public final void a(Object obj, Object obj2) {
                        d15 b6;
                        byte b7 = b2;
                        m66 m66Var3 = m66Var2;
                        switch (b7) {
                            case 0:
                                hid hidVar = (hid) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    eu2.v(null, 2131749682, v41.b0((e) h50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (hidVar != null && (b6 = h15.c(launchActivity.S).b(hidVar.gift.id)) != null) {
                                    new a1b(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    m66Var3.run();
                                    break;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                hid hidVar2 = (hid) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    eu2.v(null, 2131749682, v41.b0((e) h50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (hidVar2 != null) {
                                    e10.V0(launchActivity2, null, launchActivity2.S, 0L, hidVar2.gift.id, null);
                                }
                                try {
                                    m66Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    ug4.g(e2, true);
                                }
                        }
                    }
                };
                nac nacVar = new nac();
                nacVar.slug = str29;
                w8e w8eVar = new w8e();
                w8eVar.auction = nacVar;
                w8eVar.version = 0;
                iArr2[0] = c5.getConnectionsManager().sendRequestTyped(w8eVar, new lc(b2), new kg2(c5, nbfVar, b5));
            } else if (str28 != null) {
                h15 c6 = h15.c(this.S);
                final char c7 = c4 == true ? 1 : 0;
                nbf nbfVar2 = new nbf(this) { // from class: p86
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // nbf
                    public final void a(Object obj, Object obj2) {
                        d15 b6;
                        byte b7 = c7;
                        m66 m66Var3 = m66Var2;
                        switch (b7) {
                            case 0:
                                hid hidVar = (hid) obj;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (tL_error != null) {
                                    eu2.v(null, 2131749682, v41.b0((e) h50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (hidVar != null && (b6 = h15.c(launchActivity.S).b(hidVar.gift.id)) != null) {
                                    new a1b(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    m66Var3.run();
                                    break;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                hid hidVar2 = (hid) obj;
                                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (tL_error2 != null) {
                                    eu2.v(null, 2131749682, v41.b0((e) h50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (hidVar2 != null) {
                                    e10.V0(launchActivity2, null, launchActivity2.S, 0L, hidVar2.gift.id, null);
                                }
                                try {
                                    m66Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    ug4.g(e2, true);
                                }
                        }
                    }
                };
                nac nacVar2 = new nac();
                nacVar2.slug = str28;
                w8e w8eVar2 = new w8e();
                w8eVar2.auction = nacVar2;
                w8eVar2.version = 0;
                iArr2[0] = c6.getConnectionsManager().sendRequestTyped(w8eVar2, new lc(b2), new kg2(c6, nbfVar2, b5));
            } else if (str19 != null) {
                m9e m9eVar = new m9e();
                m9eVar.slug = str19;
                final byte b6 = 2;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(m9eVar, new RequestDelegate(this) { // from class: o86
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (b6) {
                            case 0:
                                String str32 = LaunchActivity.I1;
                                nm.h3(new b76(this.b, tLObject, i, str19, tL_error, m66Var2));
                                break;
                            case 1:
                                String str33 = LaunchActivity.I1;
                                nm.h3(new xe7((Object) this.b, (Object) tLObject, i, (Object) str19, (Object) m66Var2, (byte) 19));
                                break;
                            default:
                                String str34 = LaunchActivity.I1;
                                nm.h3(new b76(this.b, tL_error, tLObject, i, str19, m66Var2));
                                break;
                        }
                    }
                });
            } else if (str18 != null) {
                n8e n8eVar = new n8e();
                i7c i7cVar = new i7c();
                i7cVar.slug = str18;
                n8eVar.invoice = i7cVar;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(n8eVar, new vv0(this, (Object) i7cVar, (Object) m66Var2, i, str18, (byte) 6));
            } else {
                if (str == null) {
                    String str32 = str3;
                    if (str2 == null) {
                        m66Var = null;
                        ArrayList arrayList = this.h0;
                        if (str32 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            yac yacVar = new yac();
                            yacVar.short_name = str32;
                            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
                            if (eVar instanceof yv1) {
                                yv1 yv1Var = (yv1) eVar;
                                mebVar = new meb(this, eVar, yacVar, null, (yv1Var.h1.getVisibility() == 0 || !((bxbVar = yv1Var.e) == null || qe2.t(bxbVar))) ? null : yv1Var.e0, yv1Var.getResourceProvider());
                                boolean g8 = yv1Var.g8();
                                mebVar.j0 = g8;
                                mebVar.h = g8;
                            } else {
                                mebVar = new meb(this, eVar, yacVar, null, null, null);
                            }
                            mebVar.J1 = str4 != null;
                            eVar.showDialog(mebVar);
                            return;
                        }
                        if (str4 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            yac yacVar2 = new yac();
                            if (str32 == null) {
                                str32 = str4;
                            }
                            yacVar2.short_name = str32;
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(yacVar2);
                            org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
                            if (eVar2 instanceof yv1) {
                                yv1 yv1Var2 = (yv1) eVar2;
                                f24Var = new f24(eVar2, this, yv1Var2.getResourceProvider(), arrayList2);
                                boolean g82 = yv1Var2.g8();
                                f24Var.j0 = g82;
                                f24Var.h = g82;
                            } else {
                                f24Var = new f24(eVar2, this, null, arrayList2);
                            }
                            eVar2.showDialog(f24Var);
                            return;
                        }
                        if (str9 != null) {
                            an3 an3Var = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
                            an3Var.H2 = new ko1(this, z, i, str9);
                            b = 0;
                            v0(an3Var, false, true);
                            i7 = i;
                        } else {
                            b = 0;
                            if (hashMap != null) {
                                long longValue = Utilities.B((String) hashMap.get("bot_id")).longValue();
                                if (longValue == 0) {
                                    return;
                                }
                                String str33 = (String) hashMap.get("payload");
                                String str34 = (String) hashMap.get("nonce");
                                String str35 = (String) hashMap.get("callback_url");
                                gnd gndVar = new gnd();
                                gndVar.bot_id = longValue;
                                gndVar.scope = (String) hashMap.get("scope");
                                gndVar.public_key = (String) hashMap.get("public_key");
                                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(gndVar, new a76(this, iArr2, i, m66Var2, gndVar, str33, str34, str35, (byte) 1));
                            } else if (str15 != null) {
                                sxd sxdVar = new sxd();
                                sxdVar.path = str15;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(sxdVar, new RequestDelegate(this) { // from class: n86
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (b) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                nm.h3(new hz5(this.b, m66Var2, tLObject, (byte) 7));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                nm.h3(new me5((Object) this.b, (Object) m66Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (str14 != null) {
                                dyd dydVar = new dyd();
                                dydVar.lang_code = str14;
                                dydVar.lang_pack = "android";
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.S);
                                final char c8 = c2 == true ? 1 : 0;
                                iArr2[0] = connectionsManager.sendRequest(dydVar, new RequestDelegate(this) { // from class: n86
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                        switch (c8) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                nm.h3(new hz5(this.b, m66Var2, tLObject, (byte) 7));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                nm.h3(new me5((Object) this.b, (Object) m66Var2, (Object) tLObject, (Object) tL_error, (byte) 9));
                                                break;
                                        }
                                    }
                                });
                            } else if (q4dVar != null) {
                                if (TextUtils.isEmpty(q4dVar.slug)) {
                                    try {
                                        n4d n4dVar = q4dVar.settings;
                                        int i9 = n4dVar.third_background_color;
                                        nm.h3(new m66(this, new ooe(i9 != 0 ? new mxf(n4dVar.background_color, n4dVar.second_background_color, i9, n4dVar.fourth_background_color, "c") : new mxf(n4dVar.background_color, n4dVar.second_background_color, nm.u1(n4dVar.rotation, false), "c"), null, true), (byte) 7));
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                }
                                bod bodVar = new bod();
                                ccc cccVar = new ccc();
                                cccVar.slug = q4dVar.slug;
                                bodVar.wallpaper = cccVar;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(bodVar, new oe5(this, m66Var2, q4dVar, (byte) 3));
                            } else {
                                if (str20 != null) {
                                    m66 m66Var3 = new m66(this, e21Var2, (byte) 8);
                                    xnd xndVar = new xnd();
                                    xndVar.format = "android";
                                    qbc qbcVar = new qbc();
                                    qbcVar.slug = str20;
                                    xndVar.theme = qbcVar;
                                    zeVar = zeVar4;
                                    iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(xndVar, new oe5(this, zeVar, m66Var2, (byte) 4));
                                    i7 = i;
                                    m66Var = m66Var3;
                                } else {
                                    zeVar = zeVar4;
                                    if (l == null || (num == null && !z5)) {
                                        iArr = iArr2;
                                        i7 = i;
                                        if (str30 != null) {
                                            uod uodVar = new uod();
                                            uodVar.slug = str30;
                                            ConnectionsManager.getInstance(this.S).sendRequest(uodVar, new c86(this, c == true ? 1 : 0));
                                        }
                                    } else {
                                        if (l2 != null) {
                                            bxb O0 = mk7.w1(i).O0(l);
                                            if (O0 != null) {
                                                iArr2[0] = A0(i, m66Var2, num, num2, l2, num3, null, O0, null, null, 0, -1);
                                            } else {
                                                ptd ptdVar = new ptd();
                                                z4c z4cVar = new z4c();
                                                z4cVar.channel_id = l.longValue();
                                                ptdVar.id.add(z4cVar);
                                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(ptdVar, new a76(this, iArr2, i, m66Var2, num, num2, l2, num3, (byte) 2));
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
                                            bxb O02 = mk7.w1(this.S).O0(l);
                                            if (O02 != null && qe2.R(O02) && z5) {
                                                x0(Long.valueOf(-l.longValue()), m66Var2, e21Var2, null);
                                            } else if (O02 == null || !O02.forum) {
                                                org.telegram.ui.ActionBar.e eVar3 = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList) : null;
                                                if (eVar3 == null || mk7.w1(i).C(bundle, eVar3, null, null)) {
                                                    iArr = iArr2;
                                                    i7 = i;
                                                    nm.h3(new i76(this, bundle, l, iArr2, m66Var2, z5, e21Var2, l2, num, num3, bArr, eVar3, i));
                                                }
                                            } else {
                                                m0(-l.longValue(), num, null, num3, bArr, new z66(m66Var2, (byte) 2), 0, -1);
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
                        zeVar = zeVar4;
                    } else if (i2 == 0) {
                        lyd lydVar = new lyd();
                        lydVar.hash = str2;
                        iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(lydVar, new vv0(this, i, zeVar4, m66Var2, str2), 2);
                        i7 = i;
                        iArr = iArr2;
                        zeVar = zeVar4;
                        b = 0;
                    } else {
                        if (i2 == 1) {
                            s3e s3eVar = new s3e();
                            s3eVar.hash = str2;
                            m66Var = null;
                            ConnectionsManager.getInstance(i).sendRequestTyped(s3eVar, null, new ap1((Object) this, (Object) m66Var2, i, (byte) (c3 == true ? 1 : 0)), 2);
                        } else {
                            m66Var = null;
                        }
                        i7 = i;
                        iArr = iArr2;
                        zeVar = zeVar4;
                        b = 0;
                    }
                    if (iArr[b] != 0) {
                        zeVar.setOnCancelListener(new wg(i7, iArr, m66Var));
                        try {
                            if (e21Var2 != null) {
                                e21Var2.b = new nb5(i7, iArr, m66Var);
                                e21Var2.d();
                            } else {
                                zeVar.r(300L);
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                if (e21Var2 != null) {
                    e21Var2.d();
                }
                eaf e2 = mk7.w1(i).e2();
                i7 = i;
                ubf ubfVar = new ubf() { // from class: q86
                    /* JADX WARN: Can't wrap try/catch for region: R(7:59|(4:(11:63|(3:(1:369)|(1:372)|(1:375))|66|(3:68|(2:70|(5:72|(2:74|(2:76|77))(1:81)|78|79|80)(1:82))(1:366)|83)(1:367)|84|(2:86|(2:88|89))(1:365)|(3:91|(1:95)|96)(4:(5:118|(1:(2:358|(2:360|(1:362)(1:363)))(3:122|123|(11:125|(3:127|(1:158)(1:131)|132)(2:159|(1:164)(1:163))|133|(2:148|(2:153|(1:157))(1:152))(1:137)|138|(1:140)|141|(1:143)|144|(1:146)|147)(1:(2:326|(3:348|349|(2:351|352)(1:354))(7:332|(1:334)(1:347)|335|(1:337)(1:346)|338|(2:340|(1:342)(1:344))(1:345)|343))(17:167|(4:169|(2:171|(2:173|(2:175|176)(2:177|178)))|318|178)(3:319|(3:321|(1:323)|324)|325)|(1:317)(1:183)|184|(1:186)|(3:188|(1:190)|(1:192))|193|(1:195)|196|(1:198)|(1:200)|(1:202)|(1:204)(1:316)|(1:206)(1:315)|207|(1:314)(1:210)|(3:214|(1:313)(1:218)|(1:(2:253|(5:288|289|290|291|(8:293|(1:295)(1:308)|(2:297|(1:299))|(1:301)(1:307)|302|(1:304)|305|306)(1:309))(1:(4:282|(1:284)(1:287)|285|286)(2:(1:281)(1:261)|(8:267|(1:269)|270|(1:272)|273|274|275|277)(2:265|266))))(1:252))(12:221|(1:223)|224|(1:231)|232|(1:234)|235|236|(3:238|(3:240|241|242)(1:244)|243)|245|246|(1:248)(1:249)))))))|364|123|(0)(0))(4:107|(1:117)(2:111|(2:113|114)(1:115))|116|114)|98|99|101)|97|98|99|101)|98|99|101)|379|380|381|(7:383|(1:385)|386|387|388|389|(1:391)(1:392))|97) */
                    /* JADX WARN: Code restructure failed: missing block: B:370:0x0187, code lost:
                    
                        if (r3.longValue() > 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:373:0x0191, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:376:0x019b, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:395:0x0a8a, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:396:0x0a88, code lost:
                    
                        r7 = true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:397:0x0a8c, code lost:
                    
                        ug4.g(r0, true);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x0503  */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x0613  */
                    /* JADX WARN: Type inference failed for: r13v23 */
                    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.String, ule] */
                    /* JADX WARN: Type inference failed for: r13v25 */
                    @Override // ubf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj) {
                        m66 m66Var4;
                        boolean z12;
                        boolean z13;
                        String str36;
                        final String str37;
                        String str38;
                        e21 e21Var3;
                        final String str39;
                        String str40;
                        String str41;
                        String str42;
                        String str43;
                        String str44;
                        LaunchActivity launchActivity;
                        final boolean z14;
                        final String str45;
                        String str46;
                        int i10;
                        m66 m66Var5;
                        int i11;
                        String str47;
                        m66 m66Var6;
                        LaunchActivity launchActivity2;
                        Integer num4;
                        final Long l3;
                        int i12;
                        Long l4;
                        String str48;
                        final Integer num5;
                        String str49;
                        int i13;
                        int i14;
                        byte[] bArr2;
                        LaunchActivity launchActivity3;
                        int i15;
                        String str50;
                        long j;
                        boolean z15;
                        String str51;
                        boolean z16;
                        y54 v;
                        ArrayList<zh0> arrayList3;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        ?? r13;
                        v41 b0;
                        int i16;
                        final String str52;
                        final String str53;
                        final Long l5 = (Long) obj;
                        String str54 = LaunchActivity.I1;
                        final LaunchActivity launchActivity4 = LaunchActivity.this;
                        ArrayList arrayList4 = launchActivity4.h0;
                        final m66 m66Var7 = m66Var2;
                        Object[] objArr = 0;
                        byte b7 = 1;
                        if (l5 != null && l5.longValue() == Long.MAX_VALUE) {
                            try {
                                m66Var7.run();
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, null, launchActivity4);
                            String M03 = fj6.M0(2131754333, null);
                            ze zeVar5 = alertDialog$Builder3.a;
                            zeVar5.V = M03;
                            zeVar5.X = fj6.M0(2131754334, null);
                            nu8.z(null, 2131747363, alertDialog$Builder3, null);
                            return;
                        }
                        if (launchActivity4.isFinishing()) {
                            return;
                        }
                        final boolean z20 = z4;
                        if (z20 && l5 != null) {
                            xfb S1 = mk7.w1(launchActivity4.S).S1();
                            long longValue2 = l5.longValue();
                            u66 u66Var = new u66(launchActivity4, m66Var7, l5, objArr == true ? 1 : 0);
                            int i17 = S1.a;
                            flc x = S1.x(longValue2);
                            if (x != null) {
                                for (int i18 = 0; i18 < x.stories.size(); i18++) {
                                    if ((x.stories.get(i18).media instanceof TLRPC.TL_messageMediaVideoStream) && !(x.stories.get(i18) instanceof TL_stories.TL_storyItemSkipped)) {
                                        u66Var.a(x.stories.get(i18));
                                        return;
                                    }
                                }
                            }
                            long j2 = ((-93321425) + longValue2) << 12;
                            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) S1.E.f(j2);
                            if (storyItem != null) {
                                u66Var.a(storyItem);
                                return;
                            }
                            hde hdeVar = new hde();
                            hdeVar.peer = mk7.w1(i17).n1(longValue2);
                            ConnectionsManager.getInstance(i17).sendRequest(hdeVar, new gfb(S1, j2, u66Var));
                            return;
                        }
                        final int i19 = i4;
                        if (i19 != 0 && l5 != null) {
                            mk7.w1(launchActivity4.S).S1().f0(i19, l5.longValue(), new u66(launchActivity4, m66Var7, l5, b7));
                            return;
                        }
                        final int i20 = i5;
                        if (i20 != 0 && l5 != null) {
                            xfb S12 = mk7.w1(launchActivity4.S).S1();
                            long longValue3 = l5.longValue();
                            wq2 wq2Var = new wq2((Object) launchActivity4, (Object) m66Var7, (Object) l5, i20, (byte) 3);
                            int i21 = S12.a;
                            lfb A = S12.A(longValue3, false);
                            if (A != null) {
                                qfb b8 = A.b(i20);
                                if (b8 != null) {
                                    puc pucVar = new puc();
                                    pucVar.album_id = b8.a;
                                    pucVar.title = b8.b;
                                    pucVar.icon_photo = b8.c;
                                    pucVar.icon_video = b8.d;
                                    wq2Var.a(pucVar);
                                    return;
                                }
                                if (A.f) {
                                    wq2Var.a(null);
                                    return;
                                }
                            }
                            ede edeVar = new ede();
                            edeVar.peer = mk7.w1(i21).n1(longValue3);
                            ConnectionsManager.getInstance(i21).sendRequest(edeVar, new j32(i20, wq2Var));
                            return;
                        }
                        final String str55 = str;
                        try {
                            if (l5 != null && launchActivity4.s0 != null) {
                                final String str56 = str13;
                                final String str57 = str21;
                                final boolean z21 = z2;
                                final String str58 = str22;
                                if (str56 != null ? l5.longValue() <= 0 : str57 != null) {
                                    if (str57 != null) {
                                    }
                                    if (z21) {
                                    }
                                    if (str58 != null) {
                                    }
                                }
                                final String str59 = str26;
                                boolean isEmpty = TextUtils.isEmpty(str59);
                                final int i22 = i7;
                                String str60 = str2;
                                String str61 = str3;
                                final String str62 = str4;
                                final String str63 = str5;
                                final String str64 = str6;
                                final String str65 = str7;
                                final String str66 = str8;
                                final String str67 = str9;
                                final String str68 = str10;
                                final String str69 = str11;
                                final String str70 = str12;
                                final boolean z22 = z;
                                final Integer num6 = num;
                                final Long l6 = l;
                                final Long l7 = l2;
                                final Integer num7 = num2;
                                final HashMap hashMap2 = hashMap;
                                final String str71 = str14;
                                final String str72 = str15;
                                final String str73 = str16;
                                final String str74 = str17;
                                final q4d q4dVar2 = q4dVar;
                                final String str75 = str18;
                                final String str76 = str19;
                                final String str77 = str20;
                                boolean z23 = i2;
                                final int i23 = i3;
                                final String str78 = str23;
                                final String str79 = str24;
                                final String str80 = str25;
                                final e21 e21Var4 = e21Var2;
                                final boolean z24 = z3;
                                final int i24 = i6;
                                final String str81 = str28;
                                final String str82 = str29;
                                final boolean z25 = z5;
                                final String str83 = str30;
                                final boolean z26 = z6;
                                final boolean z27 = z7;
                                final boolean z28 = z8;
                                final boolean z29 = z9;
                                final boolean z30 = z10;
                                final String str84 = str31;
                                final Integer num8 = num3;
                                final boolean z31 = z11;
                                final byte[] bArr3 = bArr;
                                final String str85 = str27;
                                if (isEmpty) {
                                    str36 = str61;
                                    str37 = str67;
                                    str38 = str70;
                                    e21Var3 = e21Var4;
                                    str39 = str64;
                                    str40 = str66;
                                    str41 = str63;
                                    str42 = str60;
                                    str43 = str56;
                                    str44 = str85;
                                    launchActivity = launchActivity4;
                                    z14 = z22;
                                    str45 = str65;
                                    str46 = str62;
                                    i10 = i22;
                                    m66Var5 = m66Var7;
                                } else {
                                    final k2d b22 = mk7.w1(i22).b2(l5);
                                    if (b22 == null) {
                                        str36 = str61;
                                        str38 = str70;
                                        launchActivity = launchActivity4;
                                        str39 = str64;
                                        str40 = str66;
                                        z14 = z22;
                                        str41 = str63;
                                        str45 = str65;
                                        str42 = str60;
                                        str46 = str62;
                                        str43 = str56;
                                        i10 = i22;
                                        str44 = str85;
                                        m66Var5 = m66Var7;
                                    } else {
                                        if (b22.bot) {
                                            if (b22.bot_attach_menu) {
                                                zz6 e0 = zz6.e0(i22);
                                                str52 = str60;
                                                str53 = str61;
                                                if (!e0.m(b22.id)) {
                                                    f0e f0eVar = new f0e();
                                                    mk7 w1 = mk7.w1(i22);
                                                    f0eVar.bot = w1.u1(w1.b2(l5));
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i22);
                                                    final int i25 = z23 ? 1 : 0;
                                                    connectionsManager2.sendRequest(f0eVar, new RequestDelegate() { // from class: v66
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                            String str86 = LaunchActivity.I1;
                                                            final LaunchActivity launchActivity5 = LaunchActivity.this;
                                                            final int i26 = i22;
                                                            final String str87 = str55;
                                                            final String str88 = str52;
                                                            final String str89 = str53;
                                                            final String str90 = str62;
                                                            final String str91 = str63;
                                                            final String str92 = str64;
                                                            final String str93 = str65;
                                                            final String str94 = str66;
                                                            final String str95 = str67;
                                                            final String str96 = str68;
                                                            final String str97 = str69;
                                                            final String str98 = str70;
                                                            final boolean z32 = z22;
                                                            final Integer num9 = num6;
                                                            final Long l8 = l6;
                                                            final Long l9 = l7;
                                                            final Integer num10 = num7;
                                                            final String str99 = str56;
                                                            final HashMap hashMap3 = hashMap2;
                                                            final String str100 = str71;
                                                            final String str101 = str72;
                                                            final String str102 = str73;
                                                            final String str103 = str74;
                                                            final q4d q4dVar3 = q4dVar2;
                                                            final String str104 = str75;
                                                            final String str105 = str76;
                                                            final String str106 = str77;
                                                            final String str107 = str57;
                                                            final boolean z33 = z21;
                                                            final String str108 = str58;
                                                            boolean z34 = i25;
                                                            final int i27 = i23;
                                                            final String str109 = str78;
                                                            final String str110 = str79;
                                                            final String str111 = str80;
                                                            final e21 e21Var5 = e21Var4;
                                                            final boolean z35 = z24;
                                                            final int i28 = i19;
                                                            final boolean z36 = z20;
                                                            final int i29 = i20;
                                                            final int i30 = i24;
                                                            final String str112 = str81;
                                                            final String str113 = str82;
                                                            final boolean z37 = z25;
                                                            final String str114 = str83;
                                                            final boolean z38 = z26;
                                                            final boolean z39 = z27;
                                                            final boolean z40 = z28;
                                                            final boolean z41 = z29;
                                                            final boolean z42 = z30;
                                                            final String str115 = str84;
                                                            final Integer num11 = num8;
                                                            final boolean z43 = z31;
                                                            final byte[] bArr4 = bArr3;
                                                            final Long l10 = l5;
                                                            final String str116 = str59;
                                                            final String str117 = str85;
                                                            final k2d k2dVar = b22;
                                                            final m66 m66Var8 = m66Var7;
                                                            final int i31 = z34 ? 1 : 0;
                                                            nm.h3(new Runnable() { // from class: h76
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    e21 e21Var6;
                                                                    k2d k2dVar2;
                                                                    final String str118;
                                                                    final boolean z44;
                                                                    final int i32;
                                                                    final int i33;
                                                                    String str119 = LaunchActivity.I1;
                                                                    final LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                                    final int i34 = i26;
                                                                    final String str120 = str87;
                                                                    final String str121 = str88;
                                                                    final String str122 = str89;
                                                                    final String str123 = str90;
                                                                    final String str124 = str91;
                                                                    final String str125 = str92;
                                                                    final String str126 = str93;
                                                                    final String str127 = str94;
                                                                    final String str128 = str95;
                                                                    final String str129 = str96;
                                                                    final String str130 = str97;
                                                                    final String str131 = str98;
                                                                    final boolean z45 = z32;
                                                                    final Integer num12 = num9;
                                                                    final Long l11 = l8;
                                                                    final Long l12 = l9;
                                                                    final Integer num13 = num10;
                                                                    final String str132 = str99;
                                                                    final HashMap hashMap4 = hashMap3;
                                                                    final String str133 = str100;
                                                                    final String str134 = str101;
                                                                    final String str135 = str102;
                                                                    final String str136 = str103;
                                                                    final q4d q4dVar4 = q4dVar3;
                                                                    final String str137 = str104;
                                                                    final String str138 = str105;
                                                                    final String str139 = str106;
                                                                    final String str140 = str107;
                                                                    final boolean z46 = z33;
                                                                    final String str141 = str108;
                                                                    boolean z47 = i31;
                                                                    final int i35 = i27;
                                                                    final String str142 = str109;
                                                                    final String str143 = str110;
                                                                    final String str144 = str111;
                                                                    final e21 e21Var7 = e21Var5;
                                                                    final boolean z48 = z35;
                                                                    final int i36 = i28;
                                                                    final int i37 = i29;
                                                                    final int i38 = i30;
                                                                    final boolean z49 = z37;
                                                                    final String str145 = str114;
                                                                    final boolean z50 = z38;
                                                                    final boolean z51 = z39;
                                                                    final boolean z52 = z40;
                                                                    final boolean z53 = z41;
                                                                    final boolean z54 = z42;
                                                                    final String str146 = str115;
                                                                    final boolean z55 = z43;
                                                                    if (tL_error2 != null) {
                                                                        final boolean z56 = z36;
                                                                        final String str147 = str112;
                                                                        final String str148 = str113;
                                                                        final Integer num14 = num11;
                                                                        final byte[] bArr5 = bArr4;
                                                                        final int i39 = z47 ? 1 : 0;
                                                                        nm.h3(new Runnable() { // from class: q76
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str149 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                int i40 = i34;
                                                                                String str150 = str120;
                                                                                String str151 = str121;
                                                                                String str152 = str122;
                                                                                String str153 = str123;
                                                                                String str154 = str124;
                                                                                String str155 = str125;
                                                                                String str156 = str126;
                                                                                String str157 = str127;
                                                                                String str158 = str128;
                                                                                String str159 = str129;
                                                                                String str160 = str130;
                                                                                String str161 = str131;
                                                                                boolean z57 = z45;
                                                                                Integer num15 = num12;
                                                                                Long l13 = l11;
                                                                                Long l14 = l12;
                                                                                Integer num16 = num13;
                                                                                String str162 = str132;
                                                                                HashMap hashMap5 = hashMap4;
                                                                                String str163 = str133;
                                                                                String str164 = str134;
                                                                                String str165 = str135;
                                                                                String str166 = str136;
                                                                                q4d q4dVar5 = q4dVar4;
                                                                                String str167 = str137;
                                                                                String str168 = str138;
                                                                                String str169 = str139;
                                                                                String str170 = str140;
                                                                                boolean z58 = z46;
                                                                                String str171 = str141;
                                                                                boolean z59 = i39;
                                                                                launchActivity7.C0(i40, str150, str151, str152, str153, str154, str155, str156, str157, str158, str159, str160, str161, z57, num15, l13, l14, num16, str162, hashMap5, str163, str164, str165, str166, q4dVar5, str167, str168, str169, str170, z58, str171, z59 ? 1 : 0, i35, str142, str143, str144, null, null, e21Var7, z48, i36, z56, i37, i38, str147, str148, z49, str145, z50, z51, z52, z53, z54, str146, num14, z55, bArr5);
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    TLObject tLObject2 = tLObject;
                                                                    if (tLObject2 instanceof dsb) {
                                                                        final wrb wrbVar = ((dsb) tLObject2).bot;
                                                                        boolean z57 = wrbVar != null && (wrbVar.show_in_side_menu || wrbVar.show_in_attach_menu);
                                                                        boolean z58 = wrbVar.inactive;
                                                                        final boolean z59 = z57;
                                                                        final Long l13 = l10;
                                                                        final String str149 = str116;
                                                                        final String str150 = str117;
                                                                        final k2d k2dVar3 = k2dVar;
                                                                        final m66 m66Var9 = m66Var8;
                                                                        if ((z58 || wrbVar.side_menu_disclaimer_needed) && z59) {
                                                                            final int i40 = z47 ? 1 : 0;
                                                                            cc7.S(launchActivity6, new ubf() { // from class: r76
                                                                                @Override // ubf
                                                                                public final void a(Object obj2) {
                                                                                    String str151 = LaunchActivity.I1;
                                                                                    wrb wrbVar2 = wrbVar;
                                                                                    wrbVar2.inactive = false;
                                                                                    wrbVar2.request_write_access = false;
                                                                                    o6e o6eVar = new o6e();
                                                                                    int i41 = i34;
                                                                                    mk7 w12 = mk7.w1(i41);
                                                                                    o6eVar.bot = w12.u1(w12.b2(l13));
                                                                                    o6eVar.enabled = true;
                                                                                    o6eVar.write_allowed = true;
                                                                                    ConnectionsManager.getInstance(i41).sendRequest(o6eVar, new vx0(i41, (byte) 1), 66);
                                                                                    LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                    String str152 = str120;
                                                                                    String str153 = str121;
                                                                                    String str154 = str122;
                                                                                    String str155 = str123;
                                                                                    String str156 = str124;
                                                                                    String str157 = str125;
                                                                                    String str158 = str126;
                                                                                    String str159 = str127;
                                                                                    String str160 = str128;
                                                                                    String str161 = str129;
                                                                                    String str162 = str130;
                                                                                    String str163 = str131;
                                                                                    boolean z60 = z45;
                                                                                    Integer num15 = num12;
                                                                                    Long l14 = l11;
                                                                                    Long l15 = l12;
                                                                                    Integer num16 = num13;
                                                                                    String str164 = str132;
                                                                                    HashMap hashMap5 = hashMap4;
                                                                                    String str165 = str133;
                                                                                    String str166 = str134;
                                                                                    String str167 = str135;
                                                                                    String str168 = str136;
                                                                                    q4d q4dVar5 = q4dVar4;
                                                                                    String str169 = str137;
                                                                                    String str170 = str138;
                                                                                    String str171 = str139;
                                                                                    String str172 = str140;
                                                                                    boolean z61 = z46;
                                                                                    String str173 = str141;
                                                                                    boolean z62 = i40;
                                                                                    launchActivity7.y0(i41, str152, str153, str154, str155, str156, str157, str158, str159, str160, str161, str162, str163, z60, num15, l14, l15, num16, str164, hashMap5, str165, str166, str167, str168, q4dVar5, str169, str170, str171, str172, z61, str173, z62 ? 1 : 0, i35, str142, str143, str144, str149, str150, e21Var7, z48, i36, i37, i38, z49, str145, k2dVar3, m66Var9, z59, true, z50, z51, z52, z53, z54, str146, z55);
                                                                                }
                                                                            }, e21Var7 != null ? new yy5(e21Var7, (byte) 7) : null);
                                                                            return;
                                                                        }
                                                                        if (wrbVar.request_write_access) {
                                                                            e21Var6 = e21Var7;
                                                                            k2dVar2 = k2dVar3;
                                                                            str118 = str145;
                                                                            z44 = z49;
                                                                            i32 = i38;
                                                                            i33 = i37;
                                                                        } else {
                                                                            if (!z48) {
                                                                                launchActivity6.y0(i34, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, z45, num12, l11, l12, num13, str132, hashMap4, str133, str134, str135, str136, q4dVar4, str137, str138, str139, str140, z46, str141, z47 ? 1 : 0, i35, str142, str143, str144, str149, str150, e21Var7, z48, i36, i37, i38, z49, str145, k2dVar3, m66Var9, false, false, z50, z51, z52, z53, z54, str146, z55);
                                                                                return;
                                                                            }
                                                                            e21Var6 = e21Var7;
                                                                            k2dVar2 = k2dVar3;
                                                                            str118 = str145;
                                                                            z44 = z49;
                                                                            i32 = i38;
                                                                            i33 = i37;
                                                                        }
                                                                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                                                        e R = LaunchActivity.R();
                                                                        final k2d k2dVar4 = k2dVar2;
                                                                        final e21 e21Var8 = e21Var6;
                                                                        final int i41 = z47 ? 1 : 0;
                                                                        qk.n(R, atomicBoolean, k2dVar4, new Runnable() { // from class: s76
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str151 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                int i42 = launchActivity7.S;
                                                                                Long l14 = l13;
                                                                                f1i.c(i42, l14.longValue());
                                                                                wrb wrbVar2 = wrbVar;
                                                                                wrbVar2.inactive = false;
                                                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                                wrbVar2.request_write_access = !atomicBoolean2.get();
                                                                                o6e o6eVar = new o6e();
                                                                                int i43 = i34;
                                                                                mk7 w12 = mk7.w1(i43);
                                                                                o6eVar.bot = w12.u1(w12.b2(l14));
                                                                                o6eVar.write_allowed = atomicBoolean2.get();
                                                                                ConnectionsManager.getInstance(i43).sendRequest(o6eVar, new vx0(i43, (byte) 2), 66);
                                                                                launchActivity7.y0(i43, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, z45, num12, l11, l12, num13, str132, hashMap4, str133, str134, str135, str136, q4dVar4, str137, str138, str139, str140, z46, str141, i41 ? 1 : 0, i35, str142, str143, str144, str149, str150, e21Var8, z48, i36, i33, i32, z44, str118, k2dVar4, m66Var9, false, false, z50, z51, z52, z53, z54, str146, z55);
                                                                            }
                                                                        });
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else {
                                                str52 = str60;
                                                str53 = str61;
                                            }
                                            launchActivity4.y0(i22, str55, str52, str53, str62, str63, str64, str65, str66, str67, str68, str69, str70, z22, num6, l6, l7, num7, str56, hashMap2, str71, str72, str73, str74, q4dVar2, str75, str76, str77, str57, z21, str58, z23 ? 1 : 0, i23, str78, str79, str80, str59, str85, e21Var4, z24, i19, i20, i24, z25, str83, b22, m66Var7, false, false, z26, z27, z28, z29, z30, str84, z31);
                                            return;
                                        }
                                        str36 = str61;
                                        str38 = str70;
                                        launchActivity = launchActivity4;
                                        m66Var5 = m66Var7;
                                        str39 = str64;
                                        str40 = str66;
                                        z14 = z22;
                                        str41 = str63;
                                        str45 = str65;
                                        str42 = str60;
                                        str46 = str62;
                                        str43 = str56;
                                        i10 = i22;
                                        str44 = str85;
                                    }
                                    str37 = str67;
                                    e21Var3 = e21Var4;
                                }
                                final String str86 = str38;
                                if (z25) {
                                    i11 = i10;
                                    str47 = str42;
                                    if (qe2.R(mk7.w1(i10).O0(Long.valueOf(-l5.longValue())))) {
                                        launchActivity.x0(l5, m66Var5, e21Var3, null);
                                        return;
                                    }
                                } else {
                                    i11 = i10;
                                    str47 = str42;
                                }
                                if (str44 == null) {
                                    if (str78 == null || str79 != null) {
                                        final String str87 = str43;
                                        LaunchActivity launchActivity5 = launchActivity;
                                        if (num6 != null) {
                                            if (num7 == null && l7 == null) {
                                                launchActivity2 = launchActivity5;
                                                num4 = num6;
                                                l3 = l7;
                                                i12 = i11;
                                                m66Var6 = m66Var5;
                                                final m66 m66Var8 = m66Var6;
                                                if (str87 == null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putBoolean("onlySelect", true);
                                                    bundle2.putBoolean("cantSendToChannels", true);
                                                    bundle2.putInt("dialogsType", 1);
                                                    bundle2.putString("selectAlertString", fj6.M0(2131745147, null));
                                                    bundle2.putString("selectAlertStringGroup", fj6.M0(2131745148, null));
                                                    an3 an3Var2 = new an3(bundle2);
                                                    an3Var2.H2 = new w66(launchActivity2, str87, i12, mk7.w1(i12).b2(l5));
                                                    if (nm.S1()) {
                                                        z18 = !launchActivity2.t0.getFragmentStack().isEmpty() && (launchActivity2.t0.getFragmentStack().get(launchActivity2.t0.getFragmentStack().size() + (-1)) instanceof yq6);
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                        z18 = launchActivity2.s0.getFragmentStack().size() > 1 && (launchActivity2.s0.getFragmentStack().get(launchActivity2.s0.getFragmentStack().size() - 1) instanceof yq6);
                                                    }
                                                    ((ActionBarLayout) launchActivity2.O()).U(an3Var2, z18, z17);
                                                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                                                        SecretMediaViewer.d().c(false, false);
                                                    } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                                                        PhotoViewer.s0().A(false, true);
                                                    } else if (l.F() && l.u().Z) {
                                                        l.u().l(false, true);
                                                    }
                                                    rlb.w();
                                                    og5 og5Var = og5.r5;
                                                    if (og5Var != null) {
                                                        og5Var.dismiss();
                                                    }
                                                    d1a d1aVar = d1a.T0;
                                                    if (d1aVar != null) {
                                                        d1aVar.dismiss();
                                                    }
                                                    if (nm.S1()) {
                                                        launchActivity2.s0.W(true, true);
                                                        launchActivity2.u0.W(true, true);
                                                    }
                                                    m66Var4 = m66Var8;
                                                } else if (str39 == null && str45 == null) {
                                                    Bundle bundle3 = new Bundle();
                                                    k2d b23 = mk7.w1(i12).b2(l5);
                                                    final LaunchActivity launchActivity6 = launchActivity2;
                                                    if (l5.longValue() < 0) {
                                                        final int i26 = i12;
                                                        num5 = num4;
                                                        final String str88 = str40;
                                                        final bxb O03 = mk7.w1(i26).O0(Long.valueOf(-l5.longValue()));
                                                        if (z31) {
                                                            final String str89 = str46;
                                                            if (O03.linked_monoforum_id != 0) {
                                                                final String str90 = str41;
                                                                if (mk7.w1(i26).O0(Long.valueOf(O03.linked_monoforum_id)) == null) {
                                                                    qtd qtdVar = new qtd();
                                                                    qtdVar.channel = mk7.k1(O03);
                                                                    ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i26);
                                                                    final String str91 = str44;
                                                                    final String str92 = str47;
                                                                    final e21 e21Var5 = e21Var3;
                                                                    final String str93 = str36;
                                                                    final int i27 = z23 ? 1 : 0;
                                                                    connectionsManager3.sendRequest(qtdVar, new RequestDelegate() { // from class: y66
                                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                            String str94 = LaunchActivity.I1;
                                                                            final LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                            final int i28 = i26;
                                                                            final bxb bxbVar2 = O03;
                                                                            final m66 m66Var9 = m66Var8;
                                                                            final String str95 = str55;
                                                                            final String str96 = str92;
                                                                            final String str97 = str93;
                                                                            final String str98 = str89;
                                                                            final String str99 = str90;
                                                                            final String str100 = str39;
                                                                            final String str101 = str45;
                                                                            final String str102 = str88;
                                                                            final String str103 = str37;
                                                                            final String str104 = str68;
                                                                            final String str105 = str69;
                                                                            final String str106 = str86;
                                                                            final boolean z32 = z14;
                                                                            final Integer num9 = num5;
                                                                            final Long l8 = l6;
                                                                            final Long l9 = l3;
                                                                            final Integer num10 = num7;
                                                                            final String str107 = str87;
                                                                            final HashMap hashMap3 = hashMap2;
                                                                            final String str108 = str71;
                                                                            final String str109 = str72;
                                                                            final String str110 = str73;
                                                                            final String str111 = str74;
                                                                            final q4d q4dVar3 = q4dVar2;
                                                                            final String str112 = str75;
                                                                            final String str113 = str76;
                                                                            final String str114 = str77;
                                                                            final String str115 = str57;
                                                                            final boolean z33 = z21;
                                                                            final String str116 = str58;
                                                                            boolean z34 = i27;
                                                                            final int i29 = i23;
                                                                            final String str117 = str78;
                                                                            final String str118 = str79;
                                                                            final String str119 = str80;
                                                                            final String str120 = str59;
                                                                            final String str121 = str91;
                                                                            final e21 e21Var6 = e21Var5;
                                                                            final boolean z35 = z24;
                                                                            final int i30 = i19;
                                                                            final boolean z36 = z20;
                                                                            final int i31 = i20;
                                                                            final int i32 = i24;
                                                                            final String str122 = str81;
                                                                            final String str123 = str82;
                                                                            final boolean z37 = z25;
                                                                            final String str124 = str83;
                                                                            final boolean z38 = z26;
                                                                            final boolean z39 = z27;
                                                                            final boolean z40 = z28;
                                                                            final boolean z41 = z29;
                                                                            final boolean z42 = z30;
                                                                            final String str125 = str84;
                                                                            final Integer num11 = num8;
                                                                            final boolean z43 = z31;
                                                                            final byte[] bArr4 = bArr3;
                                                                            final int i33 = z34 ? 1 : 0;
                                                                            nm.h3(new Runnable() { // from class: j76
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    String str126 = LaunchActivity.I1;
                                                                                    TLObject tLObject2 = tLObject;
                                                                                    boolean z44 = tLObject2 instanceof jdd;
                                                                                    m66 m66Var10 = m66Var9;
                                                                                    if (!z44) {
                                                                                        try {
                                                                                            m66Var10.run();
                                                                                            return;
                                                                                        } catch (Exception e4) {
                                                                                            ug4.g(e4, true);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    jdd jddVar = (jdd) tLObject2;
                                                                                    int i34 = i28;
                                                                                    mk7.w1(i34).o4(jddVar.users, false);
                                                                                    mk7.w1(i34).h4(jddVar.chats, false);
                                                                                    cn7.c0(i34).s1(jddVar.users, jddVar.chats, false, true);
                                                                                    if (mk7.w1(i34).O0(Long.valueOf(bxbVar2.linked_monoforum_id)) == null) {
                                                                                        try {
                                                                                            m66Var10.run();
                                                                                            return;
                                                                                        } catch (Exception e5) {
                                                                                            ug4.g(e5, true);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    LaunchActivity launchActivity8 = LaunchActivity.this;
                                                                                    String str127 = str95;
                                                                                    String str128 = str96;
                                                                                    String str129 = str97;
                                                                                    String str130 = str98;
                                                                                    String str131 = str99;
                                                                                    String str132 = str100;
                                                                                    String str133 = str101;
                                                                                    String str134 = str102;
                                                                                    String str135 = str103;
                                                                                    String str136 = str104;
                                                                                    String str137 = str105;
                                                                                    String str138 = str106;
                                                                                    boolean z45 = z32;
                                                                                    Integer num12 = num9;
                                                                                    Long l10 = l8;
                                                                                    Long l11 = l9;
                                                                                    Integer num13 = num10;
                                                                                    String str139 = str107;
                                                                                    HashMap hashMap4 = hashMap3;
                                                                                    String str140 = str108;
                                                                                    String str141 = str109;
                                                                                    String str142 = str110;
                                                                                    String str143 = str111;
                                                                                    q4d q4dVar4 = q4dVar3;
                                                                                    String str144 = str112;
                                                                                    String str145 = str113;
                                                                                    String str146 = str114;
                                                                                    String str147 = str115;
                                                                                    boolean z46 = z33;
                                                                                    String str148 = str116;
                                                                                    boolean z47 = i33;
                                                                                    launchActivity8.C0(i34, str127, str128, str129, str130, str131, str132, str133, str134, str135, str136, str137, str138, z45, num12, l10, l11, num13, str139, hashMap4, str140, str141, str142, str143, q4dVar4, str144, str145, str146, str147, z46, str148, z47 ? 1 : 0, i29, str117, str118, str119, str120, str121, e21Var6, z35, i30, z36, i31, i32, str122, str123, z37, str124, z38, z39, z40, z41, z42, str125, num11, z43, bArr4);
                                                                                }
                                                                            });
                                                                        }
                                                                    });
                                                                    return;
                                                                }
                                                                l4 = l5;
                                                                m66Var4 = m66Var8;
                                                                str50 = str57;
                                                                str49 = str58;
                                                                i13 = i23;
                                                                i14 = i24;
                                                                bArr2 = bArr3;
                                                                launchActivity3 = launchActivity6;
                                                                str41 = str90;
                                                                i15 = i26;
                                                                bundle3.putLong("chat_id", O03.linked_monoforum_id);
                                                                j = -O03.linked_monoforum_id;
                                                                str48 = "chat_id";
                                                            }
                                                        }
                                                        l4 = l5;
                                                        m66Var4 = m66Var8;
                                                        str50 = str57;
                                                        str49 = str58;
                                                        i13 = i23;
                                                        i14 = i24;
                                                        bArr2 = bArr3;
                                                        launchActivity3 = launchActivity6;
                                                        i15 = i26;
                                                        bundle3.putLong("chat_id", -l4.longValue());
                                                        j = l4.longValue();
                                                        str48 = "chat_id";
                                                    } else {
                                                        l4 = l5;
                                                        str48 = "chat_id";
                                                        num5 = num4;
                                                        m66Var4 = m66Var8;
                                                        str49 = str58;
                                                        i13 = i23;
                                                        i14 = i24;
                                                        String str94 = str86;
                                                        bArr2 = bArr3;
                                                        launchActivity3 = launchActivity6;
                                                        i15 = i12;
                                                        str50 = str57;
                                                        bundle3.putLong("user_id", l4.longValue());
                                                        long longValue4 = l4.longValue();
                                                        if (str94 != null) {
                                                            if (str94.startsWith("@")) {
                                                                str94 = " ".concat(str94);
                                                            }
                                                            bundle3.putString("start_text", str94);
                                                        }
                                                        j = longValue4;
                                                    }
                                                    if (str41 == null || b23 == null || !b23.bot) {
                                                        z15 = false;
                                                    } else {
                                                        bundle3.putString("botUser", str41);
                                                        z15 = true;
                                                    }
                                                    if (launchActivity3.a1) {
                                                        launchActivity3.a1 = false;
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
                                                    if (str50 != null) {
                                                        bundle3.putString("voicechat", str50);
                                                    }
                                                    byte[] bArr4 = bArr2;
                                                    if (z21) {
                                                        bundle3.putBoolean("videochat", true);
                                                    }
                                                    if (str49 != null) {
                                                        bundle3.putString("livestream", str49);
                                                    }
                                                    if (i13 >= 0) {
                                                        bundle3.putInt("video_timestamp", i13);
                                                    }
                                                    if (str79 != null) {
                                                        str51 = str79;
                                                        bundle3.putString("attach_bot", str51);
                                                    } else {
                                                        str51 = str79;
                                                    }
                                                    if (str78 != null) {
                                                        z16 = z15;
                                                        bundle3.putString("attach_bot_start_command", str78);
                                                    } else {
                                                        z16 = z15;
                                                    }
                                                    e eVar4 = (arrayList4.isEmpty() || str50 != null) ? null : (e) h50.g(1, arrayList4);
                                                    if (eVar4 == null || mk7.w1(i15).C(bundle3, eVar4, null, null)) {
                                                        boolean z32 = (eVar4 instanceof yv1) && ((yv1) eVar4).a() == j;
                                                        if (z16 && z32) {
                                                            ArrayList arrayList5 = new ArrayList();
                                                            ArrayList<zh0> arrayList6 = eVar4.sheetsStack;
                                                            if (arrayList6 != null) {
                                                                arrayList5.addAll(arrayList6);
                                                            }
                                                            if ((eVar4.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar4.getParentLayout()).v()) != null && v != eVar4 && (arrayList3 = v.sheetsStack) != null) {
                                                                arrayList5.addAll(arrayList3);
                                                            }
                                                            int size = arrayList5.size();
                                                            int i28 = 0;
                                                            while (i28 < size) {
                                                                Object obj2 = arrayList5.get(i28);
                                                                i28++;
                                                            }
                                                            ArrayList arrayList7 = new ArrayList(ny0.e1);
                                                            int size2 = arrayList7.size();
                                                            int i29 = 0;
                                                            while (i29 < size2) {
                                                                Object obj3 = arrayList7.get(i29);
                                                                i29++;
                                                                ny0 ny0Var = (ny0) obj3;
                                                                if (ny0Var.M == j) {
                                                                    ny0Var.m(true);
                                                                }
                                                            }
                                                            yv1 yv1Var3 = (yv1) eVar4;
                                                            if (yv1Var3.E8 != 0) {
                                                                yv1Var3.getMessagesController().R4(yv1Var3.f, str41);
                                                            } else {
                                                                yv1Var3.j7 = true;
                                                                mk7 messagesController = yv1Var3.getMessagesController();
                                                                k2d k2dVar = yv1Var3.f;
                                                                yv1Var3.D8 = str41;
                                                                messagesController.R4(k2dVar, str41);
                                                                yv1Var3.hd(false);
                                                            }
                                                        } else {
                                                            if (str51 == null || !z32) {
                                                                long j3 = -j;
                                                                bxb O04 = mk7.w1(launchActivity3.S).O0(Long.valueOf(j3));
                                                                if (z29 || i14 > 0) {
                                                                    String str95 = str48;
                                                                    try {
                                                                        m66Var4.run();
                                                                    } catch (Exception e4) {
                                                                        ug4.g(e4, true);
                                                                    }
                                                                    if (launchActivity3.isFinishing()) {
                                                                        return;
                                                                    }
                                                                    Bundle bundle4 = new Bundle();
                                                                    if (l4.longValue() < 0) {
                                                                        bundle4.putLong(str95, -l4.longValue());
                                                                    } else {
                                                                        bundle4.putLong("user_id", l4.longValue());
                                                                    }
                                                                    if (i14 > 0) {
                                                                        bundle4.putBoolean("open_gifts", true);
                                                                        bundle4.putInt("open_gifts_collection", i14);
                                                                        if (l4.longValue() == t9f.h(launchActivity3.S).e()) {
                                                                            bundle4.putBoolean("my_profile", true);
                                                                        }
                                                                    }
                                                                    e n0 = i14 > 0 ? null : kt0.n0(launchActivity3.S, l4.longValue());
                                                                    lr5 O = launchActivity3.O();
                                                                    if (n0 == null) {
                                                                        n0 = new ProfileActivity(bundle4, null);
                                                                    }
                                                                    ((ActionBarLayout) O).S(n0);
                                                                    return;
                                                                }
                                                                if (O04 == null || !O04.forum) {
                                                                    long j4 = j;
                                                                    Integer num9 = num5;
                                                                    mk7 w12 = mk7.w1(i15);
                                                                    int intValue = num9 == null ? 0 : num9.intValue();
                                                                    bg2 bg2Var = new bg2();
                                                                    bg2Var.h = launchActivity3;
                                                                    bg2Var.b = m66Var4;
                                                                    bg2Var.c = str49;
                                                                    bg2Var.d = eVar4;
                                                                    bg2Var.a = j4;
                                                                    bg2Var.e = num9;
                                                                    bg2Var.f = bundle3;
                                                                    w12.s0(j4, intValue, bg2Var);
                                                                    return;
                                                                }
                                                                Long valueOf = (l3 != null || num5 == null) ? l3 : Long.valueOf(num5.intValue());
                                                                if (valueOf != null && valueOf.longValue() != 0) {
                                                                    launchActivity3.m0(j, num5, null, num8, bArr4, new z66(m66Var4, (byte) 0), 0, -1);
                                                                    return;
                                                                }
                                                                Bundle k = zt6.k(j3, str48);
                                                                if (str50 != null) {
                                                                    k.putString("voicechat", str50);
                                                                }
                                                                if (z21) {
                                                                    k.putBoolean("videochat", true);
                                                                }
                                                                launchActivity3.u0(xxe.O0(launchActivity3, k));
                                                                try {
                                                                    m66Var4.run();
                                                                    return;
                                                                } catch (Exception e5) {
                                                                    ug4.g(e5, true);
                                                                    return;
                                                                }
                                                            }
                                                            yv1 yv1Var4 = (yv1) eVar4;
                                                            yv1Var4.getClass();
                                                            lwd lwdVar = new lwd();
                                                            lwdVar.username = str51;
                                                            yv1Var4.getConnectionsManager().sendRequest(lwdVar, new io1(yv1Var4, (byte) 5));
                                                        }
                                                    }
                                                } else {
                                                    int i30 = i12;
                                                    String str96 = str40;
                                                    m66Var4 = m66Var8;
                                                    LaunchActivity launchActivity7 = launchActivity2;
                                                    k2d b24 = mk7.w1(i30).b2(l5);
                                                    if (b24 == null || (b24.bot && b24.bot_nochats)) {
                                                        try {
                                                            if (arrayList4.isEmpty()) {
                                                                return;
                                                            }
                                                            v41.b0((e) arrayList4.get(arrayList4.size() - 1)).t(fj6.M0(2131753063, null), null).j();
                                                            return;
                                                        } catch (Exception e6) {
                                                            ug4.g(e6, true);
                                                            return;
                                                        }
                                                    }
                                                    Bundle k2 = sh4.k(2, "onlySelect", "dialogsType", true);
                                                    k2.putBoolean("resetDelegate", false);
                                                    k2.putBoolean("closeFragment", false);
                                                    k2.putBoolean("allowGroups", str39 != null);
                                                    k2.putBoolean("allowChannels", str45 != null);
                                                    String str97 = TextUtils.isEmpty(str39) ? TextUtils.isEmpty(str45) ? null : str45 : str39;
                                                    an3 an3Var3 = new an3(k2);
                                                    an3Var3.H2 = new x66(launchActivity7, i30, b24, str96, str97, an3Var3);
                                                    launchActivity7.u0(an3Var3);
                                                }
                                            } else if (l5.longValue() < 0) {
                                                m66 m66Var9 = m66Var5;
                                                int A0 = launchActivity5.A0(i11, m66Var9, num6, num7, l7, null, null, mk7.w1(i11).O0(Long.valueOf(-l5.longValue())), null, null, 0, -1);
                                                iArr2[0] = A0;
                                                if (A0 != 0) {
                                                    return;
                                                }
                                                z12 = true;
                                                m66Var4 = m66Var9;
                                            }
                                        }
                                        m66Var6 = m66Var5;
                                        launchActivity2 = launchActivity5;
                                        num4 = num6;
                                        l3 = l7;
                                        i12 = i11;
                                        final m66 m66Var82 = m66Var6;
                                        if (str87 == null) {
                                        }
                                    } else {
                                        k2d b25 = mk7.w1(i11).b2(l5);
                                        if (b25 == null || !b25.bot) {
                                            z19 = true;
                                            r13 = 0;
                                            b0 = v41.b0((e) h50.g(1, arrayList4));
                                            i16 = 2131752929;
                                        } else if (b25.bot_attach_menu) {
                                            long longValue5 = l5.longValue();
                                            f0e f0eVar2 = new f0e();
                                            mk7 w13 = mk7.w1(i11);
                                            f0eVar2.bot = w13.u1(w13.b2(l5));
                                            ConnectionsManager.getInstance(i11).sendRequest(f0eVar2, new rt0(launchActivity, i11, str44, str80, b25, str78, longValue5));
                                            z19 = true;
                                            m66Var4 = m66Var5;
                                            z12 = z19;
                                        } else {
                                            z19 = true;
                                            b0 = v41.b0((e) h50.g(1, arrayList4));
                                            i16 = 2131753064;
                                            r13 = 0;
                                        }
                                        mob.w(r13, i16, b0, r13);
                                        m66Var4 = m66Var5;
                                        z12 = z19;
                                    }
                                    m66Var4.run();
                                    return;
                                }
                                k2d b26 = mk7.w1(i11).b2(l5);
                                if (b26 != null && b26.bot) {
                                    mk7.w1(i11).L3(null, b26, str44, 0, e21Var3, z26, z27);
                                }
                                m66Var4 = m66Var5;
                                z12 = true;
                                m66Var4.run();
                                return;
                            }
                            m66Var4.run();
                            return;
                        } catch (Exception e7) {
                            ug4.g(e7, z12);
                            return;
                        }
                        m66Var4 = m66Var7;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof yv1) {
                                ((yv1) R).gc();
                            }
                            Typeface typeface = nm.a;
                            try {
                                Double.parseDouble(str55);
                                z13 = true;
                            } catch (NumberFormatException unused2) {
                                z13 = false;
                            }
                            if (z13) {
                                v41.b0(R).t(fj6.M0(2131747717, null), null).j();
                            } else {
                                v41.b0(R).t(fj6.M0(2131747670, null), null).j();
                            }
                        }
                        z12 = true;
                    }
                };
                e21Var2 = e21Var2;
                e2.a(str, str31, ubfVar);
                iArr = iArr2;
                zeVar = zeVar4;
                b = 0;
                m66Var = null;
                if (iArr[b] != 0) {
                }
            }
        }
        i7 = i;
        b = 0;
        iArr = iArr2;
        m66Var = null;
        zeVar = zeVar4;
        if (iArr[b] != 0) {
        }
    }

    public final void D(int i) {
        Q1 = this;
        Set set = v80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - apa.F) >= 86400) {
            apa.F = currentTimeMillis;
            Utilities.f.b(new xe(currentTimeMillis, (Object) pg4.k(4), (byte) 6));
        }
        if (z21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - apa.G) >= 3600) {
                apa.G = currentTimeMillis2;
                Utilities.f.b(new wx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT < 26 || i != 0) && !this.C1) {
            Utilities.e.c(new jx1(this, i, (byte) 2), 2000L);
        }
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        oz0 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        if (!nm.S1() || this.u0 == null) {
            return;
        }
        Boolean bool = nm.L;
        if (bool != null) {
            if (bool.booleanValue() != (org.telegram.messenger.a.b != null && org.telegram.messenger.a.b.getResources().getBoolean(R.bool.isTablet))) {
                return;
            }
        }
        if (nm.E || (nm.R1() && getResources().getConfiguration().orientation != 2)) {
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.u0.getFragmentStack();
            if (!fragmentStack.isEmpty()) {
                while (fragmentStack.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar = fragmentStack.get(0);
                    if (eVar instanceof yv1) {
                        yv1 yv1Var = (yv1) eVar;
                        yv1Var.r5 = true;
                        yv1Var.s5 = true;
                    }
                    eVar.onPause();
                    eVar.onFragmentDestroy();
                    eVar.setParentLayout(null);
                    fragmentStack.remove(eVar);
                    this.s0.b(-1, eVar);
                }
                u98 u98Var = this.C0;
                if (u98Var == null || u98Var.b.getVisibility() != 0) {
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
                if (eVar2 instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar2;
                    yv1Var2.r5 = true;
                    yv1Var2.s5 = true;
                }
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                eVar2.setParentLayout(null);
                fragmentStack2.remove(eVar2);
                this.u0.b(-1, eVar2);
            }
            u98 u98Var2 = this.C0;
            if (u98Var2 == null || u98Var2.b.getVisibility() != 0) {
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
        if (nm.S1()) {
            getWindow().setSoftInputMode(16);
            c96 c96Var = new c96(this, this);
            this.v0 = c96Var;
            vu3 vu3Var = this.B0;
            if (indexOfChild != -1) {
                vu3Var.addView(c96Var, indexOfChild, euh.c(-1.0f, -1));
            } else {
                vu3Var.addView(c96Var, euh.c(-1.0f, -1));
            }
            qa1 qa1Var = new qa1(this, null);
            this.x0 = qa1Var;
            qa1Var.setOccupyStatusBar(false);
            this.x0.O(yle.q0());
            this.v0.addView(this.x0, euh.w(-1, -1));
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
            this.w0.setOnTouchListener(new b7(this, r5));
            this.w0.setOnClickListener(new z20((byte) 9));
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
            vu3 vu3Var2 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild != -1) {
                vu3Var2.addView(actionBarLayout3.getView(), indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                vu3Var2.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        woh.a(this, apa.t1, false);
    }

    public final void G() {
        ActionBarLayout actionBarLayout;
        if (this.s0 == null || this.o1 || !t9f.h(this.S).o()) {
            return;
        }
        boolean z = yua.n(this.S).a;
        List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
        boolean z2 = !fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof rua);
        if (!z2 && nm.S1() && (actionBarLayout = this.t0) != null) {
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
            z2 = fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof rua);
        }
        if (z != z2) {
            if (nm.S1()) {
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
            this.s0.b(-3, z ? new rua(null) : new yq6());
            this.s0.W(true, true);
            if (nm.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
        }
    }

    public final ze G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            ze o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new yg(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        wv1 wv1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        org.telegram.ui.ActionBar.e eVar = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList) : null;
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            eVar = arrayList.size() > 1 ? (org.telegram.ui.ActionBar.e) h50.g(2, arrayList) : null;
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
                        ArrayList<zh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            zh0 zh0Var = (zh0) h50.g(1, eVar.sheetsStack);
                            if (zh0Var.s()) {
                                z4 = zh0Var.f();
                            }
                        }
                    } else {
                        zh0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.f();
                        }
                    }
                }
            } else {
                z4 = so2.h(yle.v0(null, yle.m8, true)) > 0.699999988079071d;
            }
            nm.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            int v0 = (eVar == null || !z) ? yle.v0(null, yle.U6, true) : eVar.getNavigationBarColor();
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (!yv1Var.Oc || (yv1Var.w.s != 1 && ((wv1Var = yv1Var.Na) == null || !wv1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                y54 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        zh0 zh0Var2 = v.sheetsStack.get(i);
                        if (zh0Var2.w()) {
                            v0 = zh0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = ny0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((ny0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || nm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            nm.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    public final void I(boolean z) {
        oe2 oe2Var;
        long j;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = false;
        if (sharedInstance == null || (oe2Var = sharedInstance.groupCall) == null) {
            this.p0 = false;
            return;
        }
        boolean z3 = this.p0;
        g8c groupCallPeer = sharedInstance.getGroupCallPeer();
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
            j = t9f.h(this.S).n;
        }
        u3c u3cVar = (u3c) oe2Var.d.f(j);
        boolean z4 = (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted) ? false : true;
        if (z4 && u3cVar.raise_hand_rating != 0) {
            z2 = true;
        }
        this.p0 = z2;
        if (z || !z3 || z2 || z4 || og5.r5 != null) {
            return;
        }
        O0(38);
    }

    public final void I0(ux4 ux4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = this.j0;
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = this.h0;
                eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList3) : null;
            } else {
                eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList2);
            }
        } else {
            eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
        }
        if (v41.a(eVar)) {
            ux4Var.a(v41.b0(eVar)).j();
        }
    }

    public final void J() {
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
        if (nm.S1()) {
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

    public final void J0() {
        boolean z;
        byte b;
        boolean z2;
        cj6 cj6Var;
        if (!t9f.h(this.S).o()) {
            return;
        }
        try {
            if (this.K0 || org.telegram.messenger.a.x) {
                return;
            }
            String string = mk7.g1().getString("language_showed2", "");
            final String str = mk7.w1(this.S).y3;
            if (string.equals(str)) {
                if (z21.a) {
                    ug4.b("alert already showed for ".concat(string));
                    return;
                }
                return;
            }
            final cj6[] cj6VarArr = new cj6[2];
            byte b2 = 0;
            String str2 = str.contains("-") ? str.split("-")[0] : str;
            String str3 = "in".equals(str2) ? "id" : "iw".equals(str2) ? "he" : "jw".equals(str2) ? "jv" : null;
            int i = 0;
            while (true) {
                if (i >= fj6.D0().J.size()) {
                    b = b2;
                    z2 = true;
                    break;
                }
                try {
                    cj6 cj6Var2 = (cj6) fj6.D0().J.get(i);
                    b = b2;
                    z2 = true;
                    z2 = true;
                    try {
                        if (cj6Var2.c.equals("en")) {
                            cj6VarArr[b] = cj6Var2;
                        }
                        if (cj6Var2.c.replace("_", "-").equals(str) || cj6Var2.c.equals(str2) || cj6Var2.c.equals(str3)) {
                            cj6VarArr[1] = cj6Var2;
                        }
                        if (cj6VarArr[b] != null && cj6VarArr[1] != null) {
                            break;
                        }
                        i++;
                        b2 = b;
                    } catch (Exception e) {
                        e = e;
                        z = z2;
                        ug4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    z = z2;
                    ug4.g(e, z);
                    return;
                }
            }
            cj6 cj6Var3 = cj6VarArr[b];
            if (cj6Var3 == null || (cj6Var = cj6VarArr[z2 ? 1 : 0]) == null || cj6Var3 == cj6Var) {
                return;
            }
            if (z21.a) {
                ug4.b("show lang alert for " + cj6VarArr[b].b() + " and " + cj6VarArr[z2 ? 1 : 0].b());
            }
            this.L0 = null;
            this.M0 = null;
            boolean z3 = z2 ? 1 : 0;
            this.K0 = z3;
            fyd fydVar = new fyd();
            fydVar.lang_pack = "android";
            fydVar.lang_code = cj6VarArr[z3 ? 1 : 0].c();
            fydVar.keys.add("English");
            fydVar.keys.add("ChooseYourLanguage");
            fydVar.keys.add("ChooseYourLanguageOther");
            fydVar.keys.add("ChangeLanguageLater");
            final byte b3 = b;
            ConnectionsManager.getInstance(this.S).sendRequest(fydVar, new RequestDelegate(this) { // from class: d86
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
                                    gdc gdcVar = (gdc) vector.objects.get(i2);
                                    hashMap.put(gdcVar.key, gdcVar.value);
                                    i2++;
                                }
                            }
                            final byte b4 = 1;
                            final LaunchActivity launchActivity = this.b;
                            final cj6[] cj6VarArr2 = cj6VarArr;
                            final String str5 = str;
                            nm.h3(new Runnable() { // from class: r86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    String str6 = str5;
                                    cj6[] cj6VarArr3 = cj6VarArr2;
                                    HashMap hashMap2 = hashMap;
                                    LaunchActivity launchActivity2 = launchActivity;
                                    switch (b5) {
                                        case 0:
                                            String str7 = LaunchActivity.I1;
                                            launchActivity2.M0 = hashMap2;
                                            if (launchActivity2.L0 != null) {
                                                launchActivity2.K0(cj6VarArr3[1], cj6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity2.L0 = hashMap2;
                                            if (launchActivity2.M0 != null) {
                                                launchActivity2.K0(cj6VarArr3[1], cj6VarArr3[0], str6);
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
                                    gdc gdcVar2 = (gdc) vector2.objects.get(i2);
                                    hashMap2.put(gdcVar2.key, gdcVar2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 0;
                            final LaunchActivity launchActivity2 = this.b;
                            final cj6[] cj6VarArr3 = cj6VarArr;
                            final String str7 = str;
                            nm.h3(new Runnable() { // from class: r86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    cj6[] cj6VarArr32 = cj6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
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
            fyd fydVar2 = new fyd();
            fydVar2.lang_pack = "android";
            fydVar2.lang_code = cj6VarArr[b3].c();
            fydVar2.keys.add("English");
            fydVar2.keys.add("ChooseYourLanguage");
            fydVar2.keys.add("ChooseYourLanguageOther");
            fydVar2.keys.add("ChangeLanguageLater");
            final byte b4 = 1;
            ConnectionsManager.getInstance(this.S).sendRequest(fydVar2, new RequestDelegate(this) { // from class: d86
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
                                    gdc gdcVar = (gdc) vector.objects.get(i2);
                                    hashMap.put(gdcVar.key, gdcVar.value);
                                    i2++;
                                }
                            }
                            final byte b42 = 1;
                            final LaunchActivity launchActivity = this.b;
                            final cj6[] cj6VarArr2 = cj6VarArr;
                            final String str5 = str;
                            nm.h3(new Runnable() { // from class: r86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b42;
                                    String str62 = str5;
                                    cj6[] cj6VarArr32 = cj6VarArr2;
                                    HashMap hashMap22 = hashMap;
                                    LaunchActivity launchActivity22 = launchActivity;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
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
                                    gdc gdcVar2 = (gdc) vector2.objects.get(i2);
                                    hashMap2.put(gdcVar2.key, gdcVar2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 0;
                            final LaunchActivity launchActivity2 = this.b;
                            final cj6[] cj6VarArr3 = cj6VarArr;
                            final String str7 = str;
                            nm.h3(new Runnable() { // from class: r86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    cj6[] cj6VarArr32 = cj6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(cj6VarArr32[1], cj6VarArr32[0], str62);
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

    @Override // um3
    public final boolean K() {
        ArrayList arrayList = this.Y;
        return (arrayList != null && arrayList.size() == 1) || this.V != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0008, B:6:0x0024, B:9:0x005d, B:12:0x0067, B:15:0x006f, B:18:0x0081, B:21:0x008a, B:25:0x00be, B:28:0x0088, B:31:0x00e0), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(cj6 cj6Var, cj6 cj6Var2, String str) {
        boolean z;
        boolean z2;
        int i;
        cj6 cj6Var3;
        cj6 cj6Var4;
        int i2;
        boolean z3 = true;
        try {
            this.K0 = false;
            cj6 cj6Var5 = cj6Var;
            if (!cj6Var5.j) {
                try {
                    if (!fj6.D0().B.h()) {
                        z2 = false;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = U(2131752031, "ChooseYourLanguage", this.L0);
                        zeVar.W = U(2131752031, "ChooseYourLanguage", this.M0);
                        LinearLayout linearLayout = new LinearLayout(this);
                        linearLayout.setOrientation(1);
                        a66[] a66VarArr = new a66[2];
                        String U = U(2131751050, "English", this.L0);
                        if (z2) {
                            cj6Var3 = cj6Var2;
                            cj6Var4 = cj6Var5;
                        } else {
                            cj6Var4 = cj6Var2;
                            cj6Var3 = cj6Var5;
                        }
                        cj6[] cj6VarArr = {cj6Var3, cj6Var4};
                        if (!z2) {
                            cj6Var5 = cj6Var2;
                        }
                        cj6[] cj6VarArr2 = {cj6Var5};
                        i2 = 0;
                        for (i = 2; i2 < i; i = 2) {
                            a66 a66Var = new a66(this);
                            a66VarArr[i2] = a66Var;
                            cj6 cj6Var6 = cj6VarArr[i2];
                            String str2 = cj6Var6 == cj6Var2 ? U : null;
                            a66Var.b.setText(str2 != null ? str2 : cj6Var6.a);
                            a66Var.c.setText(cj6Var6.b);
                            a66Var.e = cj6Var6;
                            a66Var.d = z3;
                            a66VarArr[i2].setTag(Integer.valueOf(i2));
                            a66 a66Var2 = a66VarArr[i2];
                            int i3 = yle.C5;
                            ane.R(a66Var2, yle.d0(yle.v0(null, i3, false), 2, -1), null, ane.M(i3), null);
                            a66VarArr[i2].a.a(i2 == 0, false);
                            linearLayout.addView(a66VarArr[i2], euh.o(-1, 50));
                            a66VarArr[i2].setOnClickListener(new wy5(cj6VarArr2, a66VarArr, (byte) 5));
                            i2++;
                            z3 = true;
                        }
                        a66 a66Var3 = new a66(this);
                        String U2 = U(2131752030, "ChooseYourLanguageOther", this.L0);
                        String U3 = U(2131752030, "ChooseYourLanguageOther", this.M0);
                        a66Var3.b.setText(U2);
                        a66Var3.c.setText(U3);
                        a66Var3.a.a(false, false);
                        a66Var3.e = null;
                        a66Var3.d = false;
                        int i4 = yle.C5;
                        qw9 d0 = yle.d0(yle.v0(null, i4, false), 2, -1);
                        wme M = ane.M(i4);
                        a66Var3.setBackground(d0);
                        ane.j(a66Var3, d0, null, M, null);
                        a66Var3.setOnClickListener(new t35(this, (byte) 22));
                        linearLayout.addView(a66Var3, euh.o(-1, 50));
                        alertDialog$Builder.n(linearLayout);
                        alertDialog$Builder.g(fj6.M0(2131747363, null), new jx3(this, cj6VarArr2, (byte) 17));
                        this.J0 = G0(alertDialog$Builder);
                        mk7.g1().edit().putString("language_showed2", str).commit();
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    ug4.g(e, z);
                    return;
                }
            }
            z2 = true;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = U(2131752031, "ChooseYourLanguage", this.L0);
            zeVar2.W = U(2131752031, "ChooseYourLanguage", this.M0);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            a66[] a66VarArr2 = new a66[2];
            String U4 = U(2131751050, "English", this.L0);
            if (z2) {
            }
            cj6[] cj6VarArr3 = {cj6Var3, cj6Var4};
            if (!z2) {
            }
            cj6[] cj6VarArr22 = {cj6Var5};
            i2 = 0;
            while (i2 < i) {
            }
            a66 a66Var32 = new a66(this);
            String U22 = U(2131752030, "ChooseYourLanguageOther", this.L0);
            String U32 = U(2131752030, "ChooseYourLanguageOther", this.M0);
            a66Var32.b.setText(U22);
            a66Var32.c.setText(U32);
            a66Var32.a.a(false, false);
            a66Var32.e = null;
            a66Var32.d = false;
            int i42 = yle.C5;
            qw9 d02 = yle.d0(yle.v0(null, i42, false), 2, -1);
            wme M2 = ane.M(i42);
            a66Var32.setBackground(d02);
            ane.j(a66Var32, d02, null, M2, null);
            a66Var32.setOnClickListener(new t35(this, (byte) 22));
            linearLayout2.addView(a66Var32, euh.o(-1, 50));
            alertDialog$Builder2.n(linearLayout2);
            alertDialog$Builder2.g(fj6.M0(2131747363, null), new jx3(this, cj6VarArr22, (byte) 17));
            this.J0 = G0(alertDialog$Builder2);
            mk7.g1().edit().putString("language_showed2", str).commit();
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    public final void L0(boolean z, boolean z2, int i, int i2, fd3 fd3Var) {
        if (this.B0 == null || isFinishing()) {
            return;
        }
        if (this.C0 == null) {
            this.C0 = new u98(this);
        }
        apa.v = true;
        int i3 = 0;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        rlb.w();
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null && dc7Var.u4()) {
            MediaController.x().l(true, true, false, false);
        }
        this.C0.show();
        t98 t98Var = this.C0.b;
        ArrayList arrayList = this.D0;
        arrayList.isEmpty();
        t98Var.m(z2, i, i2, new m66(this, fd3Var, (byte) 5));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            r98 r98Var = (r98) arrayList.get(i4);
            if (z) {
                arrayList.size();
            }
            r98Var.m(z2, i, i2, null);
        }
        apa.A = true;
        gf gfVar = new gf(this, (byte) 4);
        this.C0.b.setDelegate(gfVar);
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((r98) obj).setDelegate(gfVar);
        }
        try {
            dz7.n(t9f.w0).Y();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Type inference failed for: r13v3, types: [fj6] */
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
        k2d b2;
        mk7 w1 = mk7.w1(this.S);
        jx2 r = jx2.r(this.S);
        ArrayList arrayList = new ArrayList(r.i0);
        ArrayList arrayList2 = new ArrayList();
        String str4 = null;
        boolean z = false;
        if (str2 != null) {
            String i = kh8.i(str2, false);
            zzb zzbVar = (zzb) r.o0.get(i);
            if (zzbVar == null) {
                zzbVar = (zzb) r.p0.get(i.substring(Math.max(0, i.length() - 7)));
            }
            if (zzbVar != null) {
                k2d b22 = w1.b2(Long.valueOf(zzbVar.user_id));
                if (b22 == null || b22.self) {
                    str3 = null;
                    if (arrayList2.isEmpty() && str3 != null) {
                        lowerCase = str3.trim().toLowerCase();
                        if (!TextUtils.isEmpty(lowerCase)) {
                            ?? r7 = 1;
                            String S0 = fj6.D0().S0(lowerCase, true, false);
                            if (lowerCase.equals(S0) || S0.length() == 0) {
                                S0 = null;
                            }
                            String[] strArr = {lowerCase, S0};
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                zzb zzbVar2 = (zzb) arrayList.get(i2);
                                if (zzbVar2 != null && (b2 = w1.b2(Long.valueOf(zzbVar2.user_id))) != null && !b2.self) {
                                    char c = 3;
                                    String[] strArr2 = new String[3];
                                    strArr2[z ? 1 : 0] = jx2.m(z ? 1 : 0, b2.first_name, b2.last_name).toLowerCase();
                                    String S02 = fj6.D0().S0(strArr2[z ? 1 : 0], r7, z);
                                    strArr2[r7] = S02;
                                    if (strArr2[z ? 1 : 0].equals(S02)) {
                                        strArr2[r7] = str4;
                                    }
                                    if (faf.B(b2)) {
                                        strArr2[2] = fj6.M0(2131745795, str4).toLowerCase();
                                    } else if (b2.self) {
                                        strArr2[2] = fj6.M0(2131745430, str4).toLowerCase();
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
                                                String p = faf.p(b2);
                                                if (i4 == 0 && p != null && p.startsWith(str5)) {
                                                    i4 = 1;
                                                }
                                                if (i4 != 0) {
                                                    arrayList2.add(zzbVar2);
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
                arrayList2.add(zzbVar);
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
        if ((dialog == null || !dialog.isShowing()) && !apa.A) {
            int i = this.S;
            yua n = yua.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T == null || T.getParentActivity() == null || (T instanceof rua)) {
                return;
            }
            k2d f = t9f.h(i).f();
            String l = (f == null || TextUtils.isEmpty(f.phone)) ? "" : mob.l(new StringBuilder("+"), f.phone, kh8.g());
            byte b = 1;
            if (n.p() && !this.r1) {
                this.r1 = true;
                this.p1 = rua.k0(T);
                return;
            }
            int B = n.B();
            if (B == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131744832, null);
                alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131744833, l));
                alertDialog$Builder.j(fj6.M0(2131744834, null), new g86(this, i, b));
                alertDialog$Builder.g(fj6.M0(2131744839, null), null);
                showDialog = T.showDialog(alertDialog$Builder.a);
                this.p1 = showDialog;
            } else {
                if (B != 1) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder2.a.V = fj6.M0(2131744823, null);
                alertDialog$Builder2.a.X = fj6.M0(2131744824, null);
                alertDialog$Builder2.j(fj6.M0(2131744819, null), new h6(T, (byte) 4));
                alertDialog$Builder2.g(fj6.M0(2131744839, null), null);
                showDialog = T.showDialog(alertDialog$Builder2.a);
                this.p1 = showDialog;
            }
            if (showDialog != null) {
                n.M = false;
                n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                Utilities.d.b(new tua(n, (byte) 12));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i, icd icdVar) {
        Object[] objArr = 0;
        if (this.E0 == null) {
            final jie jieVar = new jie(this);
            ane.h(yle.X5, null, jieVar);
            LinearLayout linearLayout = new LinearLayout(this);
            final byte b = 1;
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.logo_middle);
            linearLayout.addView(imageView, euh.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = yle.A6;
            sh4.w(textView, i2, null, 1, 17.0f);
            textView.setText(fj6.M0(2131746315, null));
            linearLayout.addView(textView, euh.t(-2, -2, 3, 0, 20, 0, 0));
            od6 od6Var = new od6(this, null);
            jieVar.a = od6Var;
            ane.X(od6Var, i2, null);
            ane.G(od6Var, yle.D6, null);
            od6Var.setTextSize(1, 15.0f);
            od6Var.setOnLinkPressListener(new lv8(jieVar, b));
            od6Var.setGravity(51);
            od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
            linearLayout.addView(od6Var, euh.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            jieVar.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            jieVar.addView(scrollView, euh.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            jieVar.addView(linearLayout2, euh.e(-1, -2, 80));
            w61 w61Var = new w61(null, this, true);
            w61Var.e();
            w61Var.setRoundRadius(24);
            w61Var.i(fj6.M0(2131751527, null), false, true);
            linearLayout2.addView(w61Var, euh.m(1.0f, 0, 48, 0, 8, 0));
            final Object[] objArr2 = objArr == true ? 1 : 0;
            w61Var.setOnClickListener(new View.OnClickListener() { // from class: gie
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr2;
                    jie jieVar2 = jieVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = fj6.M0(2131743613, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(fj6.M0(2131751525, null), new hie(jieVar2, b3));
                            alertDialog$Builder.g(fj6.M0(2131753710, null), null);
                            zeVar.X = fj6.M0(2131743390, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (jieVar2.c.min_age_confirm == 0) {
                                jieVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = fj6.M0(2131743393, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(fj6.M0(2131754259, null), new hie(jieVar2, (byte) 1));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                zeVar2.X = fj6.a0("TosAgeText", null, 2131743394, fj6.G(jieVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            w61 w61Var2 = new w61(null, this, true);
            w61Var2.setRoundRadius(24);
            w61Var2.i(fj6.M0(2131754712, null), false, true);
            linearLayout2.addView(w61Var2, euh.m(1.0f, 0, 48, 8, 0, 0));
            w61Var2.setOnClickListener(new View.OnClickListener() { // from class: gie
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    jie jieVar2 = jieVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = fj6.M0(2131743613, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            alertDialog$Builder.j(fj6.M0(2131751525, null), new hie(jieVar2, b3));
                            alertDialog$Builder.g(fj6.M0(2131753710, null), null);
                            zeVar.X = fj6.M0(2131743390, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (jieVar2.c.min_age_confirm == 0) {
                                jieVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = fj6.M0(2131743393, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                alertDialog$Builder2.j(fj6.M0(2131754259, null), new hie(jieVar2, (byte) 1));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                zeVar2.X = fj6.a0("TosAgeText", null, 2131743394, fj6.G(jieVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            View view = new View(this);
            ane.h(yle.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            jieVar.addView(view, layoutParams);
            yu yuVar = new yu((Object) jieVar, (Object) linearLayout2, (Object) layoutParams, (Object) view, (byte) 26);
            WeakHashMap weakHashMap = cif.a;
            uhf.i(jieVar, yuVar);
            this.E0 = jieVar;
            jieVar.setAlpha(0.0f);
            this.B0.addView(this.E0, euh.c(-1.0f, -1));
            this.E0.setDelegate(new be3((Object) this, (byte) 17));
        }
        icd icdVar2 = t9f.h(i).d0;
        if (icdVar2 != icdVar && (icdVar2 == null || !icdVar2.id.data.equals(icdVar.id.data))) {
            t9f.h(i).d0 = icdVar;
            t9f.h(i).u(false);
        }
        jie jieVar2 = this.E0;
        if (jieVar2.getVisibility() != 0) {
            jieVar2.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(icdVar.text);
        dc7.b(spannableStringBuilder, icdVar.entities, false, false, false, false, 0);
        int M = nm.M(10.0f);
        int M2 = nm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        b31 b31Var = new b31(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(b31Var, i4, i5, 33);
                    }
                }
            }
        }
        jieVar2.a.setText(spannableStringBuilder);
        jieVar2.c = icdVar;
        jieVar2.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(nm.F).setListener(null).start();
    }

    public final lr5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        return !arrayList.isEmpty() ? (lr5) h50.g(1, arrayList) : actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || this.h0.isEmpty() || sharedInstance.groupCall == null) {
            return;
        }
        bxb chat = sharedInstance.getChat();
        org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
        if (eVar instanceof yq6) {
            eVar = ((yq6) eVar).k0();
        }
        UndoView undoView = null;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            if (chat != null && yv1Var.a() == (-chat.id)) {
                chat = null;
            }
            yv1Var.o6();
            undoView = yv1Var.R3;
        } else if (eVar instanceof an3) {
            undoView = ((an3) eVar).D3();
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

    public final oz0 P() {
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
        Q0(i, new wa5((byte) 21));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        return kp6.N1(this.S, false).getInt("currentViewNum", 0) != 0 ? new kp6() : new bz5();
    }

    public final void Q0(int i, g05 g05Var) {
        if (i == t9f.w0 || !t9f.q(i)) {
            return;
        }
        this.o1 = true;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        t9f.w0 = i;
        t9f.h(0).u(false);
        B();
        ex7.e().k(ex7.l4, Integer.valueOf(i));
        if (nm.S1()) {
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
        this.s0.b(-3, (yq6) g05Var.k(null));
        this.s0.W(true, true);
        if (nm.S1()) {
            this.t0.W(true, true);
            this.u0.W(true, true);
        }
        if (!org.telegram.messenger.a.x) {
            ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        }
        if (t9f.h(i).d0 != null) {
            N0(i, t9f.h(i).d0);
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
                i = 2131742622;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743225;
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
            t66 t66Var = (connectionState == 1 || connectionState == 4) ? new t66(this, (byte) 8) : null;
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = t66Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, t66Var);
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
    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, e21 r134, boolean r135, boolean r136) {
        /*
            Method dump skipped, instructions count: 17152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, e21, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, k2d k2dVar, String str, e21 e21Var) {
        mk7 w1 = mk7.w1(i);
        hwd hwdVar = new hwd();
        hwdVar.user_id = w1.u1(k2dVar);
        hwdVar.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(hwdVar, new lc((byte) 0), new ac5(this, e21Var, w1, i, k2dVar));
    }

    @Override // hr5
    public final void a(float f) {
        if (l.F() && l.u().Z) {
            l u = l.u();
            u.Q();
            l.e0(u);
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
        Boolean bool = nm.L;
        if (bool != null) {
            nm.L = null;
            if (bool.booleanValue() != nm.S1()) {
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
                        if (!(eVar instanceof yq6)) {
                            if (eVar instanceof an3) {
                                an3 an3Var = (an3) eVar;
                                if (an3Var.R3() && !an3Var.N3()) {
                                    j3 = 0;
                                    if (an3Var.d3 != 0) {
                                        if (!(eVar instanceof yv1)) {
                                            yv1 yv1Var = (yv1) eVar;
                                            if (!yv1Var.f8()) {
                                                arrayList2.add(eVar);
                                                if (j4 == j3) {
                                                    j4 = yv1Var.a();
                                                    j = yv1Var.b();
                                                }
                                            }
                                        }
                                        arrayList.add(eVar);
                                    }
                                }
                            }
                            j3 = 0;
                            if (!(eVar instanceof yv1)) {
                            }
                            arrayList.add(eVar);
                        }
                        arrayList3.add(eVar);
                    }
                    j2 = j4;
                }
                F0();
                this.s0.W(true, true);
                if (nm.S1()) {
                    this.u0.W(true, true);
                    this.t0.W(true, true);
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        Object obj3 = (org.telegram.ui.ActionBar.e) obj2;
                        if (obj3 instanceof yq6) {
                            obj3 = ((yq6) obj3).Q;
                        }
                        if (obj3 instanceof an3) {
                            an3 an3Var2 = (an3) obj3;
                            if (an3Var2.R3()) {
                                bn7 bn7Var = an3Var2.u2;
                                bn7Var.a = j2;
                                bn7Var.b = j;
                                zm3[] zm3VarArr = an3Var2.i0;
                                if (zm3VarArr != null) {
                                    for (zm3 zm3Var : zm3VarArr) {
                                        if (zm3Var.a() && nm.S1()) {
                                            zm3Var.d.s = bn7Var.a;
                                        }
                                    }
                                    int i3 = mk7.A5;
                                    an3Var2.O5(512, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // hr5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (nm.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        lr5[] lr5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            lr5 lr5Var = lr5VarArr[i];
            if (lr5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) lr5Var).C();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0643  */
    /* JADX WARN: Type inference failed for: r4v105 */
    /* JADX WARN: Type inference failed for: r4v106 */
    /* JADX WARN: Type inference failed for: r4v50, types: [boolean] */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String[] strArr;
        char c;
        org.telegram.ui.ActionBar.e eVar;
        d1a d1aVar;
        og5 og5Var;
        char c2;
        char c3;
        ?? r4;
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
        if (i == ex7.J2) {
            while (true) {
                if (b2 >= 4) {
                    b2 = -1;
                    break;
                } else if (t9f.h(b2 == true ? 1 : 0).o()) {
                    break;
                } else {
                    b2 = (b2 == true ? 1 : 0) + 1;
                }
            }
            jie jieVar = this.E0;
            if (jieVar != null) {
                jieVar.setVisibility(8);
            }
            if (b2 != -1) {
                P0(b2);
                return;
            }
            zn9.h0(true);
            J();
            this.s0.Y();
            if (nm.S1()) {
                this.t0.Y();
                this.u0.Y();
            }
            bz5 bz5Var = new bz5();
            bz5Var.R = true;
            u0(bz5Var);
            return;
        }
        if (i == ex7.h3 || i == ex7.i3) {
            G();
            return;
        }
        if (i == ex7.j3) {
            M0();
            return;
        }
        if (i == ex7.t3) {
            Long l = (Long) objArr[0];
            l.getClass();
            x0(l, null, null, objArr.length > 1 ? (pd2) objArr[1] : null);
            return;
        }
        if (i == ex7.t4) {
            if (objArr[0] != this) {
                f0();
                finish();
                return;
            }
            return;
        }
        if (i == ex7.V1) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.g0 != connectionState) {
                if (z21.a) {
                    ug4.b("switch to state " + connectionState);
                }
                this.g0 = connectionState;
                R0();
                return;
            }
            return;
        }
        if (i == ex7.l0 || i == ex7.f5) {
            return;
        }
        byte b3 = 3;
        byte b4 = 2;
        if (i == ex7.O0) {
            Integer num = (Integer) objArr[0];
            if (num.intValue() != 6) {
                if (num.intValue() != 3 || this.H0 == null) {
                    if (num.intValue() == 4) {
                        N0(i2, (icd) objArr[1]);
                        return;
                    }
                    org.telegram.ui.ActionBar.e eVar2 = !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, this.h0) : null;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    alertDialog$Builder.a.V = fj6.M0(R.string.AppName, null);
                    if (eVar2 != null) {
                        HashMap hashMap = new HashMap();
                        int i4 = yle.F5;
                        hashMap.put("info1", Integer.valueOf(eVar2.getThemedColor(i4)));
                        hashMap.put("info2", Integer.valueOf(eVar2.getThemedColor(i4)));
                        alertDialog$Builder.l(R.raw.not_available, 52, eVar2.getThemedColor(i4), hashMap);
                        alertDialog$Builder.m(i4, eVar2.getResourceProvider());
                        alertDialog$Builder.a.a0 = true;
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        alertDialog$Builder.g(fj6.M0(2131747932, null), new g86(this, i2, b2));
                    }
                    if (num.intValue() == 5) {
                        alertDialog$Builder.a.X = fj6.M0(2131747661, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    } else if (num.intValue() == 0) {
                        alertDialog$Builder.a.X = fj6.M0(2131747663, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    } else if (num.intValue() == 1) {
                        alertDialog$Builder.f(fj6.M0(2131747662, null));
                        alertDialog$Builder.j(fj6.L0(2131747363), null);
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
                                valueOf.setSpan(new s41(this, (byte) 7), indexOf, indexOf2 - 1, 33);
                            }
                        }
                        alertDialog$Builder.f(valueOf);
                        if (str.startsWith("AUTH_KEY_DROP_")) {
                            alertDialog$Builder.j(fj6.L0(2131752532), null);
                            alertDialog$Builder.g(fj6.L0(2131748349), new gf(this, b3));
                        } else if (str.startsWith("PREMIUM_")) {
                            alertDialog$Builder.k(fj6.L0(2131743646));
                            alertDialog$Builder.j(fj6.L0(2131747363), null);
                        } else {
                            alertDialog$Builder.j(fj6.L0(2131747363), null);
                        }
                    } else if (num.intValue() == 3) {
                        alertDialog$Builder.k(fj6.L0(2131746142));
                        alertDialog$Builder.f(fj6.L0(2131743193));
                        alertDialog$Builder.j(fj6.L0(2131747363), null);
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
        if (i == ex7.T0) {
            HashMap hashMap2 = (HashMap) objArr[0];
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            alertDialog$Builder2.k(fj6.L0(R.string.AppName));
            alertDialog$Builder2.j(fj6.L0(2131747363), null);
            alertDialog$Builder2.g(fj6.L0(2131744944), new tg((Object) this, (Object) hashMap2, i2, (byte) 7));
            alertDialog$Builder2.f(fj6.L0(2131744945));
            if (this.h0.isEmpty()) {
                return;
            }
            ((org.telegram.ui.ActionBar.e) h50.g(1, this.h0)).showDialog(alertDialog$Builder2.a);
            return;
        }
        if (i == ex7.I4) {
            qa1 qa1Var = this.x0;
            if (qa1Var != null) {
                qa1Var.O(yle.q0());
                return;
            }
            return;
        }
        if (i == ex7.p0) {
            this.h1.k();
            return;
        }
        if (i == ex7.G4) {
            boolean z5 = this.h0.size() > 1 && (h50.g(1, this.h0) instanceof ProfileActivity);
            z0((!z5 || ((ProfileActivity) h50.g(1, this.h0)).N2()) ? z5 : false);
            return;
        }
        if (i == ex7.H4) {
            J0();
            return;
        }
        if (i == ex7.e1) {
            if (this.h0.isEmpty()) {
                return;
            }
            LaunchActivity launchActivity = N1;
            if (launchActivity == null || launchActivity.P() == null || N1.P().l((e5d) objArr[0]) == null) {
                ((org.telegram.ui.ActionBar.e) h50.g(1, this.h0)).createArticleViewer(false).L(null, (e5d) objArr[0], (String) objArr[1], null);
                return;
            }
            return;
        }
        if (i == ex7.P) {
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
            int i6 = yle.F5;
            alertDialog$Builder3.l(R.raw.permission_request_contacts, 72, yle.t0(i6), null);
            alertDialog$Builder3.m(i6, null);
            alertDialog$Builder3.k(fj6.L0(2131743233));
            alertDialog$Builder3.f(fj6.L0(2131743234));
            alertDialog$Builder3.j(fj6.L0(2131747363), new h86(i2, hashMap3, booleanValue, booleanValue2, (byte) 0));
            alertDialog$Builder3.g(fj6.L0(2131752532), new h86(i2, hashMap3, booleanValue, booleanValue2, (byte) 1));
            alertDialog$Builder3.a.A0 = new h86(i2, hashMap3, booleanValue, booleanValue2, (byte) 2);
            ze zeVar = alertDialog$Builder3.a;
            eVar3.showDialog(zeVar);
            zeVar.setCanceledOnTouchOutside(false);
            return;
        }
        if (i == ex7.w4) {
            ane.b0(null, true);
            c0();
            if (!((Boolean) objArr[0]).booleanValue()) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, yle.t0(yle.m8) | (-16777216)));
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
        if (i != ex7.C4) {
            if (i == ex7.P0) {
                try {
                    ((Status) objArr[0]).d(this, ex7.V1);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            if (i == ex7.a2) {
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
                        Utilities.e.b(new hz5(this, this.V0, file, (byte) 12));
                        return;
                    } else {
                        s0(this.W0, this.U0, this.V0);
                        j0();
                        return;
                    }
                }
                if (str4.equals(str3)) {
                    this.S0 = null;
                    File file2 = new File(org.telegram.messenger.a.h(), zt6.r(new StringBuilder("remote"), this.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = this.W0;
                    xle j0 = yle.j0(file2, tL_theme.title, tL_theme);
                    if (j0 != null) {
                        if (j0.c != null && !new File(j0.c).exists()) {
                            bod bodVar = new bod();
                            ccc cccVar = new ccc();
                            cccVar.slug = j0.e;
                            bodVar.wallpaper = cccVar;
                            ConnectionsManager.getInstance(j0.I).sendRequest(bodVar, new j04(this, j0, (byte) 15));
                            return;
                        }
                        TLRPC.TL_theme tL_theme2 = this.W0;
                        xle r = yle.r(file2, tL_theme2.title, tL_theme2, true);
                        if (r != null) {
                            u0(new ooe(r, true, 0, false, false));
                        }
                    }
                    j0();
                    return;
                }
                return;
            }
            if (i == ex7.b2) {
                String str6 = (String) objArr[0];
                if (str6.equals(this.S0) || str6.equals(this.T0)) {
                    j0();
                    return;
                }
                return;
            }
            if (i == ex7.T4) {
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
            if (i == ex7.A4) {
                H(objArr.length > 0 && ((Boolean) objArr[0]).booleanValue(), true, !this.Z0);
                return;
            }
            if (i == ex7.x1) {
                if (objArr.length <= 1 || this.h0.isEmpty()) {
                    return;
                }
                qk.c0(this.S, (TLRPC.TL_error) objArr[2], (org.telegram.ui.ActionBar.e) h50.g(1, this.h0), (TLObject) objArr[1], new Object[0]);
                return;
            }
            if (i == ex7.t5) {
                qk.c0(this.S, (TLRPC.TL_error) objArr[1], (org.telegram.ui.ActionBar.e) h50.g(1, this.h0), (TLObject) objArr[0], new Object[0]);
                return;
            }
            if (i == ex7.z1) {
                zz6.e0(i2).j2(this, (TLObject) objArr[0], 2, !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, this.h0) : null, false, true);
                return;
            }
            if (i == ex7.Y4) {
                if (this.h0.isEmpty()) {
                    return;
                }
                int intValue = ((Integer) objArr[0]).intValue();
                FrameLayout frameLayout = (!og5.s5 || (og5Var = og5.r5) == null) ? null : og5Var.c;
                if (og5.s5 && (d1aVar = d1a.T0) != null) {
                    frameLayout = d1aVar.f;
                }
                FrameLayout frameLayout2 = frameLayout;
                if (frameLayout2 == null) {
                    c = 1;
                    eVar = (org.telegram.ui.ActionBar.e) h50.g(1, this.h0);
                } else {
                    c = 1;
                    eVar = null;
                }
                switch (intValue) {
                    case 0:
                        TLRPC.Document document = (TLRPC.Document) objArr[c];
                        int intValue2 = ((Integer) objArr[2]).intValue();
                        gdb gdbVar = new gdb(this, null, 1, intValue2, document, null);
                        int i7 = (intValue2 == 6 || intValue2 == 7) ? 3500 : 1500;
                        if (eVar == null) {
                            o41.f(frameLayout2, gdbVar, i7).j();
                            break;
                        } else {
                            o41.g(eVar, gdbVar, i7).j();
                            break;
                        }
                        break;
                    case 1:
                        if (eVar == null) {
                            v41.a0(frameLayout2, null).t((String) objArr[1], null).j();
                            break;
                        } else {
                            v41.b0(eVar).t((String) objArr[1], null).j();
                            break;
                        }
                    case 2:
                        (frameLayout2 != null ? v41.a0(frameLayout2, null) : v41.b0(eVar)).t(fj6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742139 : 2131752349), null).j();
                        break;
                    case 3:
                        (frameLayout2 != null ? v41.a0(frameLayout2, null) : v41.b0(eVar)).t(fj6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742120 : 2131752210), null).j();
                        break;
                    case 4:
                        if (eVar == null) {
                            v41.a0(frameLayout2, null).u((String) objArr[1], (String) objArr[2], null).j();
                            break;
                        } else {
                            v41.b0(eVar).u((String) objArr[1], (String) objArr[2], eVar.getResourceProvider()).j();
                            break;
                        }
                    case 5:
                        ts tsVar = new ts(this, (f96) objArr[c]);
                        if (eVar == null) {
                            o41.f(frameLayout2, tsVar, 1500).j();
                            break;
                        } else {
                            o41.g(eVar, tsVar, 1500).j();
                            break;
                        }
                    case 6:
                        if (eVar == null) {
                            v41.a0(frameLayout2, null).T((String) objArr[c]).j();
                            break;
                        } else {
                            v41.b0(eVar).T((String) objArr[c]).j();
                            break;
                        }
                }
                return;
            }
            if (i == ex7.x2) {
                I(false);
                return;
            }
            if (i == ex7.r5) {
                if (this.h0.isEmpty()) {
                    return;
                }
                org.telegram.ui.ActionBar.e eVar4 = (org.telegram.ui.ActionBar.e) h50.g(1, this.h0);
                if (eVar4.getParentActivity() != null) {
                    eVar4.showDialog(new kb6(((Integer) objArr[0]).intValue(), this.S, null, eVar4.getParentActivity(), eVar4));
                    return;
                }
                return;
            }
            if (i == ex7.o5) {
                mk7.w1(this.S).d4.edit().remove("transcribeButtonPressed").apply();
                return;
            }
            if (i == ex7.w5) {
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
                    o9.F(this, strArr, this.f1);
                    return;
                }
                return;
            }
            if (i == ex7.A5) {
                long longValue = ((Long) objArr[0]).longValue();
                if (((Boolean) objArr[1]).booleanValue()) {
                    lt4.q(longValue, this.s0);
                    return;
                }
                return;
            }
            if (i == ex7.V5) {
                if (this.A1 == null) {
                    TLParseException tLParseException = (TLParseException) objArr[0];
                    StringBuilder sb = new StringBuilder();
                    sb.append(tLParseException.getMessage());
                    sb.append("\n\n");
                    sb.append(nm.E0());
                    StringBuilder sb2 = new StringBuilder();
                    StringWriter stringWriter = new StringWriter();
                    tLParseException.printStackTrace(new PrintWriter(stringWriter));
                    sb2.append(nm.E0());
                    sb2.append("\n\n");
                    sb2.append(stringWriter);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(this, null);
                    alertDialog$Builder4.k("TL Error");
                    alertDialog$Builder4.f(sb);
                    alertDialog$Builder4.g(fj6.L0(2131751690), new t15((Object) sb2, (byte) 29));
                    alertDialog$Builder4.j(fj6.L0(2131747363), null);
                    alertDialog$Builder4.i(new d76(this, (byte) 1));
                    ze o = alertDialog$Builder4.o();
                    this.A1 = o;
                    o.setCanceledOnTouchOutside(true);
                    return;
                }
                return;
            }
            if (i != ex7.W5) {
                if (i == ex7.Z5) {
                    wr0 wr0Var = (wr0) objArr[0];
                    org.telegram.ui.ActionBar.e R = R();
                    v41 b0 = R instanceof yv1 ? v41.b0(R) : v41.Y();
                    String r2 = gj3.r(this.S, wr0Var.a);
                    wcc wccVar = wr0Var.b;
                    nm.i3(new m66(this, wccVar instanceof xcc ? b0.H(R.raw.contact_check, nm.X2(fj6.Z(2131749016, r2))) : wccVar instanceof ycc ? b0.H(R.raw.e_hand_2, nm.X2(fj6.Z(2131749015, r2))) : wccVar instanceof zcc ? b0.Q(R.raw.timer_toast, 24, nm.X2(fj6.Z(2131749014, r2))) : null, b), 400L);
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
                sb3.append(nm.E0());
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(this, null);
                alertDialog$Builder5.k("Memory Leak Found");
                alertDialog$Builder5.f(sb3);
                alertDialog$Builder5.j(fj6.L0(2131747363), null);
                alertDialog$Builder5.i(new d76(this, b4));
                ze o2 = alertDialog$Builder5.o();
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
                an3.I4 = false;
                r4 = z7;
                c3 = c6;
                xle xleVar = (xle) objArr[c2];
                boolean booleanValue4 = ((Boolean) objArr[r4]).booleanValue();
                int intValue5 = ((Integer) objArr[c3]).intValue();
                Runnable runnable2 = objArr.length > 7 ? (Runnable) objArr[7] : null;
                actionBarLayout = this.s0;
                if (actionBarLayout != null) {
                    actionBarLayout.e(new kr5(xleVar, intValue5, booleanValue4, r4), runnable2);
                    if (nm.S1()) {
                        ActionBarLayout actionBarLayout3 = this.t0;
                        if (actionBarLayout3 != null) {
                            runnable = null;
                            actionBarLayout3.e(new kr5(xleVar, intValue5, booleanValue4, r4), null);
                        } else {
                            runnable = null;
                        }
                        ActionBarLayout actionBarLayout4 = this.u0;
                        if (actionBarLayout4 != null) {
                            actionBarLayout4.e(new kr5(xleVar, intValue5, booleanValue4, r4), runnable);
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
                lc9 lc9Var = (lc9) objArr[5];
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
                    bitmap = nm.C0(getWindow());
                    z3 = bitmap != null;
                } else {
                    z3 = false;
                    bitmap = null;
                }
                if (bitmap == null) {
                    bitmap = nm.M3(this.B0);
                }
                if (bitmap != null && lc9Var != null) {
                    uoe.a(bitmap, z3 ? null : this.B0, lc9Var);
                }
                View view2 = this.I0;
                if (view2 != null && view2.getBackground() != null) {
                    this.I0.getBackground().setAlpha(ex7.d4);
                }
                this.y0.removeView(this.q0);
                this.q0 = new uoe(this);
                ic9 animatedDrawable = lc9Var != null ? lc9Var.getAnimatedDrawable() : null;
                c5 = 3;
                try {
                    this.y0.addView(this.q0, 1, euh.c(-1.0f, -1));
                    this.r0.setVisibility(8);
                    if (lc9Var != null) {
                        uoe uoeVar = this.q0;
                        ColorFilter colorFilter = animatedDrawable != null ? animatedDrawable.getColorFilter() : null;
                        uoeVar.n = lc9Var;
                        uoeVar.r = colorFilter;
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
                        uoe uoeVar2 = this.q0;
                        ry1 ry1Var = uoe.x;
                        float f2 = 0.0f;
                        if (!booleanValue5) {
                            f2 = f;
                            f = 0.0f;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uoeVar2, ry1Var, f2, f);
                        ofFloat.setDuration(450L);
                        ofFloat.setInterpolator(tw3.e);
                        ofFloat.addListener(new i8(this, lc9Var, animatedDrawable, (byte) 10));
                        if (this.I0 != null) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new i86(this, b2));
                            ofFloat2.setDuration(ofFloat.getDuration());
                            ofFloat2.start();
                        }
                        nm.i3(new t66(this, (byte) 7), booleanValue5 ? (measuredHeight - iArr[1]) / nm.M(2.25f) : 50L);
                        ofFloat.start();
                        z = z2;
                        c4 = c5;
                    } catch (Throwable th) {
                        th = th;
                        ug4.f(th);
                        try {
                            this.q0.setImageDrawable(null);
                            this.y0.removeView(this.q0);
                            an3.I4 = false;
                            z = z2;
                            c4 = c5;
                        } catch (Exception e) {
                            ug4.f(e);
                            z = z2;
                            c4 = c5;
                        }
                        c2 = 0;
                        r4 = z;
                        c3 = c4;
                        xle xleVar2 = (xle) objArr[c2];
                        boolean booleanValue42 = ((Boolean) objArr[r4]).booleanValue();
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
        r4 = z;
        c3 = c4;
        xle xleVar22 = (xle) objArr[c2];
        boolean booleanValue422 = ((Boolean) objArr[r4]).booleanValue();
        int intValue522 = ((Integer) objArr[c3]).intValue();
        if (objArr.length > 7) {
        }
        actionBarLayout = this.s0;
        if (actionBarLayout != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (((yv1) r0).ma() != false) goto L62;
     */
    @Override // ls2, android.app.Activity, android.view.Window.Callback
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
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList);
                        if (!(eVar instanceof yv1) || org.telegram.ui.ActionBar.e.hasSheets(eVar) || !((yv1) eVar).ma()) {
                            if (nm.S1()) {
                                ArrayList arrayList2 = this.j0;
                                if (!arrayList2.isEmpty()) {
                                    org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) h50.g(1, arrayList2);
                                    if (eVar2 instanceof yv1) {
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
                ug4.g(e, true);
                return false;
            }
        }
        lmb lastStoryViewer = R.getLastStoryViewer();
        lastStoryViewer.getClass();
        if (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) {
            lastStoryViewer.r(keyEvent);
            return true;
        }
        return true;
    }

    public final boolean e0(boolean z) {
        boolean z2;
        dq4 dq4Var = woh.a;
        if (dq4Var != null) {
            if (dq4Var.s) {
                if (z) {
                    dq4Var.c(false);
                }
            }
            return false;
        }
        u98 u98Var = this.C0;
        if (u98Var == null || u98Var.b.getVisibility() != 0) {
            xz0 xz0Var = this.A0;
            if (xz0Var == null || !(z2 = xz0Var.b0)) {
                ze zeVar = m6a.L;
                if (zeVar != null) {
                    if (z) {
                        zeVar.dismiss();
                        m6a.L = null;
                        return false;
                    }
                } else if (oy2.g0 == null || !oy2.e().E) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        if (z) {
                            SecretMediaViewer.d().c(true, false);
                            return false;
                        }
                    } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                        if (z) {
                            PhotoViewer.s0().A(true, false);
                            return false;
                        }
                    } else {
                        if (!l.F() || !l.u().Z) {
                            return true;
                        }
                        if (z) {
                            l.u().l(true, false);
                        }
                    }
                } else if (z) {
                    oy2.e().c();
                    return false;
                }
            } else if (z && z2) {
                xz0Var.a(false);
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
        ru3 ru3Var = this.c1;
        if (ru3Var != null) {
            nm.r(ru3Var);
            this.c1 = null;
        }
        if (this.U) {
            return;
        }
        this.U = true;
        zia ziaVar = this.s1;
        if (ziaVar != null) {
            ziaVar.a();
            this.s1 = null;
        }
        zia ziaVar2 = this.t1;
        if (ziaVar2 != null) {
            ziaVar2.a();
            this.t1 = null;
        }
        k86 k86Var = this.v1;
        if (k86Var == null || (hashSet = tuh.n) == null) {
            return;
        }
        hashSet.remove(k86Var);
    }

    public final void g0(Intent intent, e21 e21Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, e21Var, true, false);
    }

    @Override // hr5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        if (nm.S1()) {
            boolean z = eVar instanceof an3;
            if (z || (eVar instanceof yq6)) {
                boolean z2 = actionBarLayout != this.s0;
                if (z2 && z && !((an3) eVar).R3()) {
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
            } else if (!(eVar instanceof yv1) || ((yv1) eVar).f8()) {
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout != actionBarLayout2) {
                    actionBarLayout2.getView().setVisibility(0);
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                            break;
                        }
                        if (t9f.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof kp6) && i == -1) {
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
            if (z21.a) {
                ug4.b("cancel lockRunnable onPasscodePause");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (apa.q.length() != 0) {
            apa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            ru3 ru3Var = new ru3(this, (byte) 24);
            this.c1 = ru3Var;
            if (apa.v) {
                nm.i3(ru3Var, 1000L);
                if (z21.a) {
                    ug4.b("schedule app lock in 1000");
                }
            } else if (apa.w != 0) {
                if (z21.a) {
                    ug4.b("schedule app lock in " + ((apa.w * 1000) + 1000));
                }
                nm.i3(this.c1, (apa.w * 1000) + 1000);
            }
        } else {
            apa.z = 0;
        }
        apa.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (z21.a) {
                ug4.b("cancel lockRunnable onPasscodeResume");
            }
            nm.r(this.c1);
            this.c1 = null;
        }
        if (nm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (apa.z != 0) {
            apa.z = 0;
            apa.z();
            if (z21.a) {
                ug4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override // hr5
    public final boolean j() {
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(true, false);
            return true;
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(true, false);
            return true;
        }
        if (!l.F() || !l.u().Z) {
            return false;
        }
        l.u().l(true, false);
        return true;
    }

    public final void j0() {
        ze zeVar = this.Y0;
        if (zeVar != null) {
            try {
                zeVar.dismiss();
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

    @Override // hr5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (nm.S1()) {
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
            bundle.putString("selectAlertString", fj6.M0(2131745116, null));
            bundle.putString("selectAlertStringGroup", fj6.M0(2131745117, null));
        } else if (arrayList2.size() != 1) {
            bundle.putString("selectAlertString", fj6.M0(2131745116, null));
            bundle.putString("selectAlertStringGroup", fj6.M0(2131745154, null));
        }
        an3 an3Var = new an3(bundle);
        an3Var.H2 = this;
        if (this.V != null || ((arrayList = this.Y) != null && !arrayList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Y;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList3.addAll(yv1.c6(this.Y, false, null));
            }
            String str2 = this.V;
            if (str2 != null) {
                arrayList3.add(new bw6(0, str2, 0, true, 0, 0));
            }
            if (!arrayList3.isEmpty()) {
                if (!TextUtils.isEmpty(this.X)) {
                    ((bw6) arrayList3.get(0)).a = this.X;
                }
                CharSequence charSequence = this.X;
                if (arrayList3.isEmpty()) {
                    an3Var.I2 = null;
                } else {
                    an3Var.I2 = arrayList3;
                    an3Var.J2 = null;
                    an3Var.R2 = false;
                    if (an3Var.G1 != null) {
                        an3Var.K2(charSequence);
                    } else {
                        an3Var.e4 = charSequence;
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.X)) {
            CharSequence charSequence2 = this.X;
            int i = voa.M;
            if (charSequence2 != null && charSequence2.length() != 0) {
                try {
                    matcher = nm.S.matcher(charSequence2);
                } catch (Exception unused) {
                }
                if (matcher.find()) {
                    str = charSequence2.subSequence(matcher.start(), matcher.end()).toString();
                    CharSequence charSequence3 = this.X;
                    if (str == null) {
                        an3Var.g5(charSequence3, str);
                    } else if (charSequence3 == null || charSequence3.length() == 0) {
                        an3Var.K2 = null;
                    } else {
                        an3Var.K2 = charSequence3;
                        an3Var.J2 = null;
                        an3Var.I2 = null;
                        if (an3Var.G1 != null) {
                            an3Var.K2(charSequence3);
                        } else {
                            an3Var.e4 = charSequence3;
                        }
                    }
                }
            }
            str = null;
            CharSequence charSequence32 = this.X;
            if (str == null) {
            }
        }
        ((ActionBarLayout) O()).U(an3Var, !nm.S1() || (actionBarLayout = this.t0) == null ? !(this.s0.getFragmentStack().size() <= 1 || !(this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1) instanceof yq6)) : !(actionBarLayout.getFragmentStack().isEmpty() || !(this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1) instanceof yq6)), !z);
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        rlb.w();
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            og5Var.dismiss();
        }
        d1a d1aVar = d1a.T0;
        if (d1aVar != null) {
            d1aVar.dismiss();
        }
        if (z || !nm.S1()) {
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
    @Override // hr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(ActionBarLayout actionBarLayout, ir5 ir5Var) {
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        ActionBarLayout actionBarLayout4;
        int i;
        ActionBarLayout actionBarLayout5;
        ActionBarLayout actionBarLayout6;
        ActionBarLayout actionBarLayout7;
        ActionBarLayout actionBarLayout8;
        org.telegram.ui.ActionBar.e eVar = ir5Var.a;
        boolean z = ir5Var.b;
        boolean z2 = ir5Var.c;
        if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        if (nm.S1()) {
            if (eVar instanceof yq6) {
                ActionBarLayout actionBarLayout9 = this.s0;
                if (actionBarLayout != actionBarLayout9) {
                    actionBarLayout9.Z();
                    lr5 O = O();
                    ir5Var.b = z;
                    ir5Var.c = z2;
                    ir5Var.d = false;
                    ((ActionBarLayout) O).R(ir5Var);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                        return false;
                    }
                    return false;
                }
                if ((!(eVar instanceof yv1) && !((yv1) eVar).f8()) || ir5Var.g || (actionBarLayout == (actionBarLayout3 = this.u0) && (actionBarLayout3.getFragmentStack().size() > 1 || !(this.u0.getLastFragment() instanceof yv1)))) {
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
                                ir5Var.c = true;
                                ir5Var.b = z;
                                ir5Var.d = false;
                                actionBarLayout11.R(ir5Var);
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
                                lr5 O2 = O();
                                ir5Var.b = this.s0.getFragmentStack().size() > 1;
                                ir5Var.c = z2;
                                ir5Var.d = false;
                                ((ActionBarLayout) O2).R(ir5Var);
                                return false;
                            }
                            lr5 O3 = O();
                            ir5Var.b = this.s0.getFragmentStack().size() > 1;
                            ir5Var.c = z2;
                            ir5Var.d = false;
                            ((ActionBarLayout) O3).R(ir5Var);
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
                            lr5 O4 = O();
                            ir5Var.c = z2;
                            ir5Var.d = false;
                            ((ActionBarLayout) O4).R(ir5Var);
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
                        if (t9f.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof kp6) || i != -1) {
                        this.w0.setBackgroundColor(2130706432);
                    } else {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    }
                    ActionBarLayout actionBarLayout15 = this.t0;
                    ir5Var.b = z;
                    ir5Var.c = z2;
                    ir5Var.d = false;
                    actionBarLayout15.R(ir5Var);
                    return false;
                }
            } else {
                if (eVar instanceof an3) {
                    an3 an3Var = (an3) eVar;
                    if (an3Var.R3() && actionBarLayout != (actionBarLayout2 = this.s0)) {
                        actionBarLayout2.Z();
                        lr5 O5 = O();
                        ir5Var.b = z;
                        ir5Var.c = z2;
                        ir5Var.d = false;
                        ((ActionBarLayout) O5).R(ir5Var);
                        this.t0.Z();
                        this.t0.getView().setVisibility(8);
                        if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                            return false;
                        }
                        return false;
                    }
                    if (actionBarLayout == this.s0) {
                        if (an3Var.getArguments() != null) {
                            if (an3Var.getArguments().getInt("folderId", 0) != 1) {
                            }
                        }
                    }
                }
                if (!(eVar instanceof yv1)) {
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
                    if (eVar instanceof kp6) {
                    }
                    this.w0.setBackgroundColor(2130706432);
                    ActionBarLayout actionBarLayout152 = this.t0;
                    ir5Var.b = z;
                    ir5Var.c = z2;
                    ir5Var.d = false;
                    actionBarLayout152.R(ir5Var);
                    return false;
                }
            }
        }
        return true;
    }

    public final void l0(j6d j6dVar) {
        String str;
        kp6 kp6Var = new kp6();
        t66 t66Var = new t66(this, (byte) 3);
        kp6Var.J = (byte) 3;
        kp6Var.a = 12;
        kp6Var.j0 = t66Var;
        if (j6dVar == null || (str = j6dVar.login_email_pattern) == null) {
            u0(kp6Var);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = j6dVar.login_email_pattern.indexOf(42);
        int lastIndexOf = j6dVar.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            oke okeVar = new oke();
            okeVar.a |= 256;
            okeVar.b = indexOf;
            int i = lastIndexOf + 1;
            okeVar.c = i;
            valueOf.setSpan(new pke(okeVar, 0), indexOf, i, 0);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = valueOf;
        zeVar.X = fj6.M0(2131751124, null);
        alertDialog$Builder.j(fj6.M0(2131752491, null), new jx3(this, kp6Var, (byte) 16));
        nu8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num != null) {
            std stdVar = new std();
            stdVar.channel = mk7.w1(this.S).j1(-j);
            stdVar.id.add(mk7.l1(num.intValue()));
            ConnectionsManager.getInstance(this.S).sendRequest(stdVar, new RequestDelegate() { // from class: s86
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    nm.h3(new n76(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
                }
            });
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        u0(xxe.O0(this, bundle));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n0(int i, long j, TLRPC.TL_error tL_error) {
        yv1 yv1Var = new yv1(zt6.k(j, "user_id"));
        u0(yv1Var);
        nm.i3(new hz5(tL_error, yv1Var, mk7.w1(i).b2(Long.valueOf(j)), (byte) 9), 300L);
    }

    public final void o0(int i, String str, String str2, e21 e21Var) {
        if (e21Var != null) {
            e21Var.d();
        }
        mk7 w1 = mk7.w1(i);
        fwd fwdVar = new fwd();
        fwdVar.token = str;
        ConnectionsManager.getInstance(i).sendRequest(fwdVar, new vv0(this, (Object) e21Var, (Object) w1, i, str2, (byte) 5));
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
            if (nm.S1()) {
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
            if (menu != null && !this.s0.q(menu) && nm.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (nm.S1()) {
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

    @Override // du4, ms2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        tg8 currentPeerView;
        vn2 vn2Var;
        VoIPService sharedInstance;
        if (apa.q.length() != 0 && apa.z != 0) {
            apa.z = 0;
            if (z21.a) {
                ug4.b("reset lastPauseTime onActivityResult");
            }
            t9f.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                og5 og5Var = og5.r5;
                if (og5Var != null) {
                    og5Var.C();
                }
                d1a d1aVar = d1a.T0;
                if (d1aVar != null) {
                    d1aVar.e();
                }
                nm.i3(new t66(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i >= 22336 && i <= 22399) {
            kb5 kb5Var = oqh.b;
            if (kb5Var != null && kb5Var.e == this && kb5Var.f && kb5Var.g == i) {
                kb5Var.c(i2 != -1 ? "AUTH_CANCELED" : null);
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
            Utilities.d.b(new s9f(zk6.f(this.S), i2 == -1, (byte) 26));
            return;
        }
        if (i == 521) {
            ng2 ng2Var = this.w1;
            if (ng2Var != null) {
                ng2Var.a(Boolean.valueOf(i2 == -1));
                this.w1 = null;
                return;
            }
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (vn2Var = themeEditorView.m) != null) {
            vn2Var.x(i, i2, intent);
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            eVar.onActivityResultFragment(i, i2, intent);
            if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
                if (i == 0 || i == 2) {
                    currentPeerView.d0();
                    x51 x51Var = currentPeerView.m2;
                    if (x51Var != null) {
                        x51Var.s1.F0(i, intent, null);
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
                        x51 x51Var2 = currentPeerView.m2;
                        if (x51Var2 != null) {
                            x51Var2.dismiss();
                        }
                        currentPeerView.U(true);
                    }
                }
            }
        }
        if (nm.S1()) {
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
            ActionBarLayout actionBarLayout3 = this.t0;
            if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
        }
        ex7.e().k(ex7.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // ms2, android.app.Activity
    public final void onBackPressed() {
        if (e0(true)) {
            if (!nm.S1()) {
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

    @Override // ms2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        int j;
        nm.v(this, configuration);
        this.z1.a();
        nm.w3(getWindow());
        super.onConfigurationChanged(configuration);
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !nm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                pq4 pq4Var = ((po8) arrayList.get(i2)).e;
                if (pq4Var != null) {
                    boolean z = pq4Var.d;
                    if (pq4Var.k != null && !pq4Var.O) {
                        Activity activity = pq4Var.c;
                        nm.v(activity, activity.getResources().getConfiguration());
                        mq4.b = null;
                        mq4.c = null;
                        if (z) {
                            pq4Var.E = 1.0f;
                            i = pq4Var.B;
                            j = pq4Var.C;
                        } else {
                            Point point = nm.q;
                            pq4Var.E = (Math.min(point.x, point.y) - (pq4.n() * 2.0f)) / pq4Var.i();
                            i = (int) (pq4Var.i() * pq4Var.D);
                            mo8 mo8Var = pq4Var.b;
                            int L = mo8Var.L();
                            int a0 = mo8Var.a0();
                            float f = (L <= 0 || a0 <= 0) ? 0.5625f : a0 / L;
                            j = (int) (((int) (pq4.j(f) * f)) * pq4Var.D);
                        }
                        if (pq4Var.B != i || pq4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = pq4Var.g;
                            pq4Var.B = i;
                            layoutParams.width = i;
                            pq4Var.C = j;
                            layoutParams.height = j;
                            pq4Var.v();
                        }
                        sza szaVar = pq4Var.H;
                        szaVar.b = pq4Var.F;
                        szaVar.c = true;
                        szaVar.m.i = pq4.p(r6, pq4Var.B);
                        pq4Var.H.h();
                        sza szaVar2 = pq4Var.I;
                        szaVar2.b = pq4Var.G;
                        szaVar2.c = true;
                        szaVar2.m.i = pq4.e(r6, pq4Var.C);
                        pq4Var.I.h();
                    }
                }
            }
        }
        nm.d3();
        a0();
        F();
        nm.h3(new t66(this, (byte) 6));
        hz3 hz3Var = hz3.Q1;
        if (hz3Var != null) {
            hz3Var.X(configuration);
        }
        bp0 bp0Var = bp0.n1;
        if (bp0Var != null) {
            bp0Var.X(configuration);
        }
        Drawable[] drawableArr = PhotoViewer.m9;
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
                ug4.g(e, true);
            }
        }
        if (yle.o == 3) {
            yle.B(false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v7, types: [android.app.AppOpsManager$OnOpChangedListener, oo8] */
    @Override // du4, ms2, ls2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String valueOf;
        hn4 hn4Var;
        String str;
        String str2;
        ActionBarLayout actionBarLayout;
        Intent intent;
        Uri data;
        byte b = 1;
        K1 = true;
        L1++;
        boolean z = z21.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        nm.v(this, getResources().getConfiguration());
        this.S = t9f.w0;
        this.i1 = new gl(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i = Build.VERSION.SDK_INT;
        gl glVar = this.i1;
        if (i >= 33) {
            registerReceiver(glVar, intentFilter, 2);
        } else {
            registerReceiver(glVar, intentFilter);
        }
        if (!t9f.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
            if ("android.intent.action.SEND".equals(intent.getAction()) || "android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
                super.onCreate(bundle);
                finish();
                return;
            } else if ("android.intent.action.VIEW".equals(intent.getAction()) && (data = intent.getData()) != null) {
                String lowerCase = data.toString().toLowerCase();
                if (!lowerCase.startsWith("tg:proxy") && !lowerCase.startsWith("tg://proxy") && !lowerCase.startsWith("tg:webproxy") && !lowerCase.startsWith("tg://webproxy") && !lowerCase.startsWith("tg:socks")) {
                    lowerCase.startsWith("tg://socks");
                }
            }
        }
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        Object[] objArr = 0;
        try {
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, yle.v0(null, yle.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new z9((byte) 0));
        getWindow().setFormat(-1);
        i64 i64Var = new i64(getWindow(), new wa5((byte) 22));
        this.h1 = i64Var;
        i64Var.a();
        super.onCreate(bundle);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            nm.E = isInMultiWindowMode();
        }
        yle.M();
        yle.Q(this);
        if (apa.q.length() != 0 && apa.v) {
            apa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = nm.a;
        this.s0 = new ActionBarLayout(this, true);
        tx5 tx5Var = new tx5((byte) 3, this, this);
        this.y0 = tx5Var;
        tx5Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new y2g(this.y0);
        xe3 b2 = xe3.b();
        d96 d96Var = new d96(this, false);
        LaunchActivity launchActivity = (LaunchActivity) b2.f;
        if (launchActivity != null && launchActivity != this) {
            ((lrb) b2.e).c();
        }
        b2.f = this;
        b2.a = false;
        b2.b = false;
        lrb lrbVar = (lrb) b2.e;
        lrbVar.b = this;
        lrbVar.d = d96Var;
        lrbVar.n = null;
        lrbVar.c = new orb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(lrbVar.c);
        Context context = org.telegram.messenger.a.b;
        final zh8 zh8Var = new zh8(b2, (byte) 19);
        if (jyh.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() { // from class: oo8
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final void onOpChanged(String str3, String str4) {
                    if (packageName.equals(str4)) {
                        nm.h3(zh8Var);
                    }
                }
            };
            jyh.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i2 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, jyh.a);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        uoe uoeVar = new uoe(this);
        this.q0 = uoeVar;
        uoeVar.setVisibility(8);
        vu3 vu3Var = new vu3(this);
        this.B0 = vu3Var;
        vu3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new w86());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, euh.c(-1.0f, -1));
        v51 v51Var = new v51((Context) this, (byte) 4);
        this.r0 = v51Var;
        v51Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, euh.c(48.0f, 48));
        this.r0.setVisibility(8);
        tx5 tx5Var2 = this.y0;
        xz0 xz0Var = new xz0(this);
        this.A0 = xz0Var;
        tx5Var2.addView(xz0Var);
        tx5 tx5Var3 = this.y0;
        x86 x86Var = new x86(this);
        x86Var.setVisibility(8);
        this.z0 = x86Var;
        tx5Var3.addView(x86Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new t66(this, (byte) 9));
        this.s0.setDelegate(this);
        yle.n1(true);
        B();
        R0();
        ex7 e2 = ex7.e();
        int i3 = ex7.t4;
        e2.k(i3, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        zia ziaVar = this.t1;
        if (ziaVar != null) {
            ziaVar.a();
            this.t1 = null;
        }
        zia ziaVar2 = new zia(ex7.e(), this);
        ziaVar2.b(ex7.O0);
        ziaVar2.b(ex7.G4);
        ziaVar2.b(ex7.H4);
        ziaVar2.b(ex7.w4);
        ziaVar2.b(ex7.C4);
        ziaVar2.b(ex7.A4);
        ziaVar2.b(i3);
        ziaVar2.b(ex7.p0);
        ziaVar2.b(ex7.I4);
        ziaVar2.b(ex7.T4);
        ziaVar2.b(ex7.Y4);
        ziaVar2.b(ex7.w5);
        ziaVar2.b(ex7.t5);
        ziaVar2.b(ex7.V5);
        ziaVar2.b(ex7.W5);
        this.t1 = ziaVar2;
        k86 k86Var = new k86(this, b);
        this.v1 = k86Var;
        tuh.a(k86Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (t9f.h(this.S).o()) {
                this.s0.b(-1, new yq6());
            } else {
                this.s0.b(-1, Q());
            }
            if (bundle != null) {
                try {
                    String string = bundle.getString("fragment");
                    if (string != null) {
                        Bundle bundle2 = bundle.getBundle("args");
                        switch (string.hashCode()) {
                            case -1529105743:
                                if (string.equals("wallpapers")) {
                                    WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(0);
                                    this.s0.b(-1, wallpapersListActivity);
                                    wallpapersListActivity.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case -1349522494:
                                if (string.equals("chat_profile") && bundle2 != null) {
                                    ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                    if (this.s0.b(-1, profileActivity)) {
                                        profileActivity.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 3052376:
                                if (string.equals("chat") && bundle2 != null) {
                                    yv1 yv1Var = new yv1(bundle2);
                                    long j = bundle.getLong("topic_id");
                                    long j2 = bundle2.getLong("chat_id");
                                    if (j != 0 && j2 != 0) {
                                        bxb O0 = mk7.w1(this.S).O0(Long.valueOf(j2));
                                        if (qe2.c0(O0) && !qe2.a(O0) && !qe2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j2);
                                            org.telegram.ui.ActionBar.e O02 = xxe.O0(this, bundle3);
                                            if (O02 instanceof xxe) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        lt4.a(yv1Var, bn7.a(-j2, j));
                                    }
                                    if (this.s0.b(-1, yv1Var)) {
                                        yv1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                if (string.equals("group") && bundle2 != null) {
                                    pj5 pj5Var = new pj5(bundle2);
                                    if (this.s0.b(-1, pj5Var)) {
                                        pj5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                if (string.equals("channel") && bundle2 != null) {
                                    vj1 vj1Var = new vj1(bundle2);
                                    if (this.s0.b(-1, vj1Var)) {
                                        vj1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    bundle2.putLong("user_id", t9f.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new ula(null));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
            }
        }
        F();
        H(false, true, !this.Z0);
        W(getIntent(), false, bundle != null, false, null, true, true);
        try {
            String str3 = Build.DISPLAY;
            String str4 = Build.USER;
            String lowerCase2 = str3 != null ? str3.toLowerCase() : "";
            String lowerCase3 = str4 != null ? lowerCase2.toLowerCase() : "";
            if (z21.a) {
                ug4.b("OS name " + lowerCase2 + " " + lowerCase3);
            }
            if ((lowerCase2.contains("flyme") || lowerCase3.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                nm.y = true;
                View rootView = getWindow().getDecorView().getRootView();
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                fc5 fc5Var = new fc5(rootView, (byte) 2);
                this.k0 = fc5Var;
                viewTreeObserver.addOnGlobalLayoutListener(fc5Var);
            }
        } catch (Exception e4) {
            ug4.g(e4, true);
        }
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        try {
            boolean z2 = z21.a;
            valueOf = String.valueOf(t9f.h(t9f.w0).n);
            if (t9f.h(t9f.w0).f() != null) {
                String p = faf.p(t9f.h(t9f.w0).f());
                if (!TextUtils.isEmpty(p)) {
                    valueOf = "@" + p;
                }
            }
            if (ConnectionsManager.getInstance(t9f.w0).isTestBackend()) {
                valueOf = valueOf.concat(" [TEST SERVER]");
            }
            hn4Var = (hn4) en4.c().b(hn4.class);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (hn4Var == null) {
            throw new NullPointerException("FirebaseCrashlytics component is not present.");
        }
        qe1 qe1Var = hn4Var.a;
        ((e23) ((d57) qe1Var.n).b).a(new zw2((Object) qe1Var, (Object) valueOf, (byte) 6));
        hn4Var.b("version", "public");
        hn4Var.b("model", Build.MODEL);
        hn4Var.b("manufacturer", Build.MANUFACTURER);
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MODEL;
            hn4Var.b("soc_model", str);
            str2 = Build.SOC_MANUFACTURER;
            hn4Var.b("soc_manufacturer", str2);
        }
        hn4Var.b("device", Build.DEVICE);
        hn4Var.b("product", Build.PRODUCT);
        hn4Var.b("hardware", Build.HARDWARE);
        hn4Var.b("user", Build.USER);
        hn4Var.a();
        roh.b(true);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - d1i.a.getLong("last_checked", 0L) >= 86400000 && d1i.a.getInt("dismissed_count", 0) < 3) {
            Pattern pattern = qk.a;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            alertDialog$Builder.a.V = fj6.M0(2131754236, null);
            alertDialog$Builder.a.X = nm.X2(fj6.M0(oxh.a() ? i4 >= 31 ? 2131754234 : 2131754233 : 2131754235, null));
            int i5 = yle.F5;
            alertDialog$Builder.l(R.raw.permission_request_apk, 72, yle.v0(null, i5, false), null);
            alertDialog$Builder.m(i5, null);
            alertDialog$Builder.j(fj6.M0(2131746832, null), new gf(this, objArr == true ? 1 : 0));
            alertDialog$Builder.g(fj6.M0(2131751695, null), null);
            alertDialog$Builder.a.setOnDismissListener(new h5((byte) 2));
            alertDialog$Builder.a.show();
            d1i.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
        }
        if (i4 >= 31) {
            getWindow().getDecorView().addOnAttachStateChangeListener(new y86(this));
        }
        o41.a(this.y0, new o00((byte) 8));
        getWindow().getDecorView().setSystemUiVisibility(1792);
        Window window = getWindow();
        try {
            nm.T(window);
            if (i4 >= 28) {
                window.setNavigationBarDividerColor(0);
            }
        } catch (Throwable th2) {
            ug4.g(th2, true);
        }
        BackupAgent.a();
        zn9.h0(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            if (this.m1 == null) {
                this.m1 = new z86(this);
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
        } else if (i6 >= 33) {
            if (this.n1 == null) {
                this.n1 = new a96(this);
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n1);
        }
        C();
    }

    @Override // du4, android.app.Activity
    public final void onDestroy() {
        ow4 ow4Var;
        ArrayList arrayList;
        tx5 tx5Var;
        kb5 kb5Var = oqh.b;
        if (kb5Var != null && kb5Var.e == this) {
            kb5Var.c("AUTH_CANCELED");
            oqh.b.e();
        }
        xe3 b = xe3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((po8) arrayList2.get(size)).b();
            }
            ((lrb) b.e).c();
            b.f = null;
            ((ArrayList) b.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        gl glVar = this.i1;
        if (glVar != null) {
            unregisterReceiver(glVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.t9 != null) {
                PhotoViewer.t9.L();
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
                d96 d96Var = d.n1;
                if (d96Var != null) {
                    d96Var.a();
                    d.n1 = null;
                }
                ex7.f(d.a).n(d, ex7.v);
                ex7.f(d.a).n(d, ex7.n0);
                ex7.f(d.a).n(d, ex7.k0);
                d.s = false;
                d.P = null;
                cu5 cu5Var = d.k0;
                if (cu5Var != null) {
                    cu5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (tx5Var = d.d) != null) {
                    try {
                        if (tx5Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (l.F()) {
                l.u().q();
            }
            if (oy2.g0 != null) {
                oy2 e2 = oy2.e();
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
                        ug4.g(e3, true);
                    }
                    oy2.g0 = null;
                    ex7.e().k(ex7.m1, 8);
                }
            }
            og5 og5Var = og5.r5;
            if (og5Var != null) {
                og5Var.C();
            }
            d1a d1aVar = d1a.T0;
            if (d1aVar != null) {
                d1aVar.e();
            }
            int i2 = yle.a;
            hz3 hz3Var = hz3.Q1;
            if (hz3Var != null) {
                hz3Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            dq4 dq4Var = woh.a;
            if (dq4Var != null) {
                dq4Var.e.edit().putFloat("x", (float) dq4Var.c.m.i).putFloat("y", (float) dq4Var.d.m.i).commit();
            }
            woh.a = null;
            SparseArray sparseArray = cn.r;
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
                ug4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            ug4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        o41.h(this.y0);
        VideoAds.dropCache();
        J();
        super.onDestroy();
        f0();
        i64 i64Var = this.h1;
        if (i64Var != null) {
            i64Var.g();
        }
        if (i3 < 24 || (ow4Var = this.l1) == null) {
            return;
        }
        ow4Var.b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !apa.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (l.F() && l.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (!nm.S1()) {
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
            if (nm.S1()) {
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

    @Override // ms2, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        nm.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override // ms2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override // du4, android.app.Activity
    public final void onPause() {
        VoIPService sharedInstance;
        pq4 pq4Var;
        qo8 qo8Var;
        super.onPause();
        M1 = false;
        z1g.q(true);
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            lrb lrbVar = (lrb) b.e;
            LaunchActivity launchActivity = lrbVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && lrbVar.f == null && lrbVar.e != null && nm.J1(launchActivity)) {
                lrbVar.i(lrbVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                po8 po8Var = (po8) arrayList.get(i);
                if (po8Var.c == 1 && (pq4Var = po8Var.e) != null && !pq4Var.h && (qo8Var = pq4Var.m) != null && pq4Var.o != null && qo8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = pq4Var.m.getBitmap();
                        if (bitmap != null) {
                            pq4Var.o.setImageBitmap(bitmap);
                            pq4Var.o.setVisibility(0);
                            pq4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
            }
        }
        ex7.e().k(ex7.l1, Integer.valueOf(TLObject.FLAG_12));
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new wx0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (nm.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        u98 u98Var = this.C0;
        if (u98Var != null) {
            u98Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((r98) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.A(false, false);
            } else {
                yff yffVar = s0.J2;
                if (yffVar != null && s0.c3) {
                    yffVar.r0(nm.J1(s0.H));
                }
            }
        }
        rlb rlbVar = rlb.K2;
        if (rlbVar != null) {
            rlbVar.u(false);
            ilb ilbVar = rlbVar.g1;
            if (ilbVar != null) {
                ilbVar.f.u();
            }
            hlb hlbVar = rlbVar.b1;
            if (hlbVar != null) {
                hlbVar.x(0, true);
            }
        }
        amf.a(this);
        jlf jlfVar = jlf.p1;
        if (jlfVar != null) {
            boolean isInteractive = ((PowerManager) jlfVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(jlfVar.b);
            boolean z = canDrawOverlays || jyh.a(jlfVar.b);
            if (jlfVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = jlf.p1.x0.getMeasuredHeight();
                jlf jlfVar2 = jlf.p1;
                amf.f(jlfVar2.b, jlfVar2.a, jlfVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = jlf.p1.u0;
                if (windowInsets != null) {
                    amf.Z = windowInsets.getSystemWindowInsetTop();
                    jlf.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (jlfVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (amf.d() != null) {
                amf.d().e();
            }
        } else if (amf.d() != null) {
            amf.d().e();
        }
        HashMap hashMap = jza.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                iza izaVar = ((jza) it.next()).f;
                if (izaVar != null) {
                    izaVar.b = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r7.f != null) goto L10;
     */
    @Override // ms2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        po8 po8Var;
        View view;
        po8 po8Var2;
        super.onPictureInPictureModeChanged(z, configuration);
        lrb lrbVar = (lrb) xe3.b().e;
        if (lrbVar.f == null) {
            if (z && (po8Var2 = lrbVar.e) != null) {
                lrbVar.i(po8Var2);
            }
        }
        if (z) {
            xe3.e("system: complete enter");
            lrbVar.i = true;
            if (lrbVar.o && (po8Var = lrbVar.f) != null && (view = lrbVar.h) != null) {
                po8Var.a.F(view);
            }
            if (lrbVar.o) {
                lrbVar.o = false;
                po8 po8Var3 = lrbVar.f;
                if (po8Var3 != null && Build.VERSION.SDK_INT >= 26) {
                    lrbVar.a(po8Var3);
                }
            }
            d96 d96Var = lrbVar.d;
            if (d96Var != null) {
                d96Var.b(true);
            }
            View view2 = lrbVar.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            orb orbVar = lrbVar.c;
            if (orbVar != null) {
                orbVar.requestLayout();
            }
        } else if (lrbVar.a.a) {
            lrbVar.d();
        } else {
            xe3.e("system: closed by the user");
            lrbVar.i = false;
            lrbVar.o = false;
            d96 d96Var2 = lrbVar.d;
            if (d96Var2 != null) {
                d96Var2.b(false);
            }
            po8 po8Var4 = lrbVar.f;
            if (po8Var4 != null) {
                po8Var4.b();
            }
        }
        if (z || this.x1) {
            return;
        }
        if (PhotoViewer.t9 != null) {
            PhotoViewer.t9.L();
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.s0().A(false, false);
        }
    }

    @Override // android.app.Activity
    public final boolean onPictureInPictureRequested() {
        ((lrb) xe3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((lrb) xe3.b().e).f(pictureInPictureUiState);
    }

    @Override // du4, ms2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        z = false;
        byte b = 1;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                yua n = yua.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z = true;
                }
                Utilities.d.b(new f18((Object) n, z, (byte) 12));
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
            if (nm.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            jlf.h(iArr, i);
            rlb rlbVar = rlb.K2;
            if (rlbVar != null) {
                y73 y73Var = rlbVar.a;
                Activity activity = rlbVar.b;
                boolean z2 = iArr != null && iArr.length == 1 && iArr[0] == 0;
                if (i == 111) {
                    rlbVar.w2 = !z2;
                    if (z2 && rlbVar.j0 == 0) {
                        rlbVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            rlbVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new bkb(rlbVar, z ? (byte) 1 : (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z2) {
                        MediaController.M();
                        rlbVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y73Var, activity);
                        int i3 = yle.F5;
                        alertDialog$Builder.l(R.raw.permission_request_folder, 72, yle.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746831, null));
                        alertDialog$Builder.j(fj6.M0(2131746832, null), new ikb(rlbVar, b));
                        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, y73Var, activity);
                        int i4 = yle.F5;
                        alertDialog$Builder2.l(R.raw.permission_request_camera, 72, yle.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = nm.X2(fj6.M0(2131746841, null));
                        alertDialog$Builder2.j(fj6.M0(2131746832, null), new ikb(rlbVar, (byte) 3));
                        alertDialog$Builder2.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (z2) {
                        l23 l23Var = rlbVar.C2;
                        if (l23Var != null) {
                            l23Var.run();
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, y73Var, activity);
                        int i5 = yle.F5;
                        alertDialog$Builder3.l(R.raw.permission_request_folder, 72, yle.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = nm.X2(fj6.M0(2131746845, null));
                        alertDialog$Builder3.j(fj6.M0(2131746832, null), new ikb(rlbVar, (byte) 6));
                        alertDialog$Builder3.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    }
                    rlbVar.C2 = null;
                }
            }
            ex7.e().k(ex7.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                ex7.e().k(ex7.x5, Integer.valueOf(i6));
            }
            ex7.e().k(ex7.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override // du4, android.app.Activity
    public final void onResume() {
        kk9 kk9Var;
        LaunchActivity launchActivity;
        super.onResume();
        byte b = 0;
        z1g.q(false);
        M1 = true;
        xe3 b2 = xe3.b();
        ArrayList arrayList = (ArrayList) b2.c;
        ArrayList arrayList2 = (ArrayList) b2.d;
        if (this == ((LaunchActivity) b2.f)) {
            b2.b = true;
            lrb lrbVar = (lrb) b2.e;
            if (lrbVar.f != null && (launchActivity = lrbVar.b) != null && !nm.J1(launchActivity)) {
                lrbVar.d();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                po8 po8Var = (po8) arrayList.get(i);
                pq4 pq4Var = po8Var.e;
                if (pq4Var != null && po8Var.c == 1 && pq4Var.i && !pq4Var.O) {
                    if ((!pq4Var.d && pq4Var.b.u() && Settings.canDrawOverlays(pq4Var.c)) != pq4Var.h) {
                        pq4Var.m();
                        pq4Var.a();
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
            b2.d();
        }
        byte b3 = 3;
        if (yle.o == 3) {
            yle.B(false);
        }
        zk6[] zk6VarArr = zk6.S;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (t9f.h(i3).o() && !zk6.f(i3).M.isEmpty()) {
                zk6.q();
                break;
            }
            i3++;
        }
        I(true);
        ex7.e().k(ex7.m1, Integer.valueOf(TLObject.FLAG_12));
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        mk7.w1(this.S).m5(null);
        J0();
        Utilities.d.b(new xq3((byte) 19));
        D(0);
        sz4 sz4Var = sz4.n;
        if (sz4Var != null) {
            h01 h01Var = sz4Var.l;
            if (sz4Var.e) {
                nm.r(sz4Var.k);
                int i4 = (sz4Var.i || h01Var.a >= 0) ? 1 : 0;
                h01Var.a = -1L;
                sz4Var.i = false;
                sz4Var.d(i4, 0);
            }
        }
        i0();
        u98 u98Var = this.C0;
        if (u98Var == null || u98Var.b.getVisibility() != 0) {
            this.s0.N();
            if (nm.S1()) {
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
            if (nm.S1()) {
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
                ((r98) obj2).l();
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        byte b4 = 9;
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            bn8 bn8Var = s0.i0;
            if (bn8Var != null) {
                bn8Var.invalidate();
                nm.i3(new yl7(s0, b, b4), 100L);
            }
            yff yffVar = s0.J2;
            if (yffVar != null) {
                yffVar.o0(yffVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            jm8 jm8Var = s0.P1;
            if (jm8Var != null && (kk9Var = jm8Var.A0.d) != null) {
                kk9Var.postRunnable(kk9Var.x);
            }
        }
        rlb rlbVar = rlb.K2;
        if (rlbVar != null) {
            rlbVar.P();
        }
        G();
        if (t9f.h(t9f.w0).d0 != null) {
            int i6 = t9f.w0;
            N0(i6, t9f.h(i6).d0);
        } else {
            ibd ibdVar = apa.f1;
            if (ibdVar != null && ibdVar.can_not_skip) {
                int i7 = t9f.w0;
                if (this.F0 == null) {
                    tm0 tm0Var = new tm0(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = yle.X5;
                    tm0Var.x = new GradientDrawable(orientation, new int[]{yle.v0(null, i8, false), 0});
                    tm0Var.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yle.v0(null, i8, false), 0});
                    ane.h(i8, null, tm0Var);
                    int i9 = (int) (nm.m / nm.p);
                    FrameLayout frameLayout = new FrameLayout(this);
                    tm0Var.addView(frameLayout, new FrameLayout.LayoutParams(-1, nm.M(176.0f) + nm.m));
                    lc9 lc9Var = new lc9(this);
                    lc9Var.f(R.raw.qr_code_logo, ex7.s1, ex7.s1, null);
                    lc9Var.d();
                    lc9Var.getAnimatedDrawable().G(1);
                    lc9Var.setScaleType(ImageView.ScaleType.CENTER);
                    lc9Var.setPadding(0, 0, 0, nm.M(14.0f));
                    frameLayout.addView(lc9Var, euh.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    lc9Var.setOnClickListener(new sm0(tm0Var));
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    tm0Var.f = scrollView;
                    nm.z3(scrollView, yle.v0(null, yle.m8, false));
                    scrollView.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    tm0Var.addView(scrollView, euh.d(-1, -1.0f, 51, 27.0f, i9 + ex7.H2, 27.0f, 130.0f));
                    scrollView.addView(frameLayout2);
                    TextView textView = new TextView(this);
                    int i10 = yle.A6;
                    ane.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(nm.o());
                    textView.setText(fj6.M0(2131743231, null));
                    frameLayout2.addView(textView, euh.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    tm0Var.a = textView2;
                    ane.X(textView2, i10, null);
                    ane.G(textView2, yle.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new jm(b));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                    frameLayout2.addView(textView2, euh.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ie ieVar = new ie(this, b3);
                    tm0Var.d = ieVar;
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ieVar.setBackgroundDrawable(qle.f(yle.xi, 4.0f));
                    ieVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    tm0Var.addView(ieVar, euh.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    ieVar.setOnClickListener(new sm0(tm0Var, this));
                    TextView textView3 = new TextView(this);
                    tm0Var.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(nm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    ieVar.addView(textView3, euh.e(-2, -2, 17));
                    ie ieVar2 = new ie((byte) 4, (Context) this, (Object) tm0Var);
                    tm0Var.c = ieVar2;
                    ieVar2.setWillNotDraw(false);
                    ieVar2.setAlpha(0.0f);
                    ieVar2.setScaleX(0.1f);
                    ieVar2.setScaleY(0.1f);
                    ieVar2.setVisibility(4);
                    nc9 nc9Var = new nc9(ieVar2);
                    tm0Var.e = nc9Var;
                    nc9Var.d(null, true, false);
                    nc9Var.o = -1;
                    ieVar.addView(ieVar2, euh.e(36, 36, 17));
                    this.F0 = tm0Var;
                    this.B0.addView(tm0Var, euh.c(-1.0f, -1));
                }
                tm0 tm0Var2 = this.F0;
                tm0Var2.w = 0;
                tm0Var2.n = ibdVar;
                tm0Var2.s = i7;
                TLRPC.Document document = ibdVar.document;
                if (document instanceof TLRPC.TL_document) {
                    tm0Var2.r = pg4.t(null, document);
                }
                if (tm0Var2.getVisibility() != 0) {
                    tm0Var2.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ibdVar.text);
                dc7.b(spannableStringBuilder, ibdVar.entities, false, false, false, false, 0);
                tm0Var2.a.setText(spannableStringBuilder);
                boolean z = ibdVar.document instanceof TLRPC.TL_document;
                TextView textView4 = tm0Var2.b;
                if (z) {
                    textView4.setText(fj6.M0(2131743237, null).concat(String.format(Locale.US, " (%1$s)", nm.j0(ibdVar.document.size, false, false))));
                } else {
                    textView4.setText(fj6.M0(2131743237, null));
                }
                ex7.f(tm0Var2.s).b(tm0Var2, ex7.a2);
                ex7.f(tm0Var2.s).b(tm0Var2, ex7.b2);
                ex7.f(tm0Var2.s).b(tm0Var2, ex7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        amf.a(this);
        jlf jlfVar = jlf.p1;
        if (jlfVar != null) {
            if (amf.d() != null) {
                amf.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                jlfVar.y();
            } else if (VoIPService.getSharedState() == null) {
                jlfVar.x0.b();
            }
            jlfVar.M0 = ((KeyguardManager) jlfVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (amf.d() != null) {
                amf.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (amf.d() != null) {
            amf.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = jza.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                iza izaVar = ((jza) it.next()).f;
                if (izaVar != null) {
                    izaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ju juVar = P1;
        if (juVar != null) {
            juVar.run();
            P1 = null;
        }
        mk7 w1 = mk7.w1(this.S);
        if (w1.A3.contains("SETUP_LOGIN_EMAIL") || w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            Utilities.d.b(new ei7(mk7.w1(this.S), (byte) 9));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #0 {Exception -> 0x012f, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:9:0x0018, B:11:0x00a1, B:15:0x00af, B:17:0x00be, B:19:0x00c2, B:20:0x012b, B:24:0x00cc, B:27:0x00d2, B:28:0x00db, B:30:0x00df, B:31:0x00e5, B:33:0x00e9, B:35:0x00f2, B:36:0x00f8, B:39:0x0102, B:40:0x010b, B:43:0x0111, B:45:0x0119, B:46:0x0122, B:48:0x0126, B:50:0x0030, B:52:0x0034, B:54:0x003e, B:55:0x0056, B:57:0x0062, B:59:0x007a, B:61:0x0086), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // ms2, ls2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSaveInstanceState(Bundle bundle) {
        org.telegram.ui.ActionBar.e eVar;
        try {
            super.onSaveInstanceState(bundle);
            if (nm.S1()) {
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
                    if ((eVar instanceof yv1) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "chat");
                        yv1 yv1Var = (yv1) eVar;
                        if (yv1Var.B4 && yv1Var.k4 == 0) {
                            bundle.putLong("topic_id", yv1Var.b());
                        }
                    } else if ((eVar instanceof pj5) && arguments != null) {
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
                    } else if ((eVar instanceof vj1) && arguments != null && arguments.getInt("step") == 0) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "channel");
                    } else if (eVar instanceof ula) {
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
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r1 != null) goto L31;
     */
    @Override // du4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        pq4 pq4Var;
        qo8 qo8Var;
        super.onStart();
        this.x1 = true;
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = true;
            for (int i = 0; i < arrayList.size(); i++) {
                po8 po8Var = (po8) arrayList.get(i);
                if (po8Var.c == 1 && (pq4Var = po8Var.e) != null && !pq4Var.h && (qo8Var = pq4Var.m) != null) {
                    qo8Var.post(new nj4(pq4Var, qo8Var, (byte) 15));
                }
            }
        }
        WeakReference weakReference = f21.e;
        Activity activity = weakReference == null ? null : (Activity) weakReference.get();
        if (activity != null && activity != this) {
            f21.z(activity);
        }
        if (f21.b == null) {
            f21.e = new WeakReference(this);
            try {
                if (TextUtils.isEmpty(f21.d)) {
                    String a = njh.a(this);
                    f21.d = a;
                }
                d21 d21Var = new d21();
                wia wiaVar = new wia();
                wiaVar.b = new WeakReference(d21Var);
                f21.c = wiaVar;
                String str = f21.d;
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(str)) {
                    intent.setPackage(str);
                }
                if (!bindService(intent, wiaVar, 33)) {
                    f21.c = null;
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        org.telegram.messenger.a.y = false;
        th5.k(this);
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            og5Var.j1();
        }
        d1a d1aVar = d1a.T0;
        if (d1aVar != null) {
            d1aVar.L0 = false;
            d1aVar.v();
        }
    }

    @Override // du4, android.app.Activity
    public final void onStop() {
        pq4 pq4Var;
        super.onStop();
        kb5 kb5Var = oqh.b;
        if (kb5Var != null && kb5Var.e == this && Build.VERSION.SDK_INT < 30) {
            kb5 kb5Var2 = oqh.b;
            if (!kb5Var2.f) {
                kb5Var2.c("AUTH_CANCELED");
                oqh.b.e();
            }
        }
        this.x1 = false;
        xe3 b = xe3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((lrb) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                po8 po8Var = (po8) arrayList.get(i);
                byte b2 = po8Var.c;
                mo8 mo8Var = po8Var.a;
                if (b2 == 1 && (pq4Var = po8Var.e) != null && !pq4Var.h && mo8Var.k0()) {
                    mo8Var.b();
                    po8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        f21.z(this);
        org.telegram.messenger.a.y = true;
        th5.k(this);
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            og5Var.i1();
        }
        d1a d1aVar = d1a.T0;
        if (d1aVar != null) {
            d1aVar.L0 = true;
            d1aVar.v();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        ((lrb) xe3.b().e).g();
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
                ((org.telegram.ui.ActionBar.e) oq1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            k6 k6Var = actionBarLayout.K;
            if (k6Var != null) {
                k6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, e21 e21Var) {
        if (e21Var != null) {
            e21Var.d();
        }
        mk7 w1 = mk7.w1(i);
        w1.e2().a(str, null, new l86((byte) 0, i, this, w1, e21Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        fgb a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i >= jArr2.length) {
                z2 = true;
                break;
            }
            k2d b2 = mk7.w1(this.S).b2(Long.valueOf(jArr2[i]));
            if (b2 != null && !b2.stories_hidden) {
                z2 = false;
                break;
            }
            i++;
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            xfb S1 = mk7.w1(this.S).S1();
            ArrayList arrayList = new ArrayList(z2 ? S1.h : S1.g);
            boolean z3 = z2;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    k2d b22 = mk7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = zkg.f(i4, 1, jArr2[i4], arrayList3);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = zkg.f(i4, 1, jArr2[i4], arrayList2);
                }
            }
            if (!arrayList3.isEmpty() && z) {
                mk7 w1 = mk7.w1(this.S);
                int[] iArr = {arrayList3.size()};
                hz5 hz5Var = new hz5(this, iArr, jArr2, (byte) 11);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    long longValue = ((Long) arrayList3.get(i5)).longValue();
                    hde hdeVar = new hde();
                    g8c n1 = w1.n1(longValue);
                    hdeVar.peer = n1;
                    if (n1 instanceof o8c) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(hdeVar, new eg7((Object) w1, longValue, (Object) hz5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = t9f.h(this.S).e();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                long n = gj3.n(((flc) arrayList.get(i6)).peer);
                if (n != e && !arrayList2.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (R instanceof an3) {
                try {
                    a = fgb.a(((an3) R).I0.h);
                } catch (Exception unused) {
                }
                fgb fgbVar = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, fgbVar, false);
            }
            a = null;
            fgb fgbVar2 = a;
            R.getOrCreateStoryViewer().z();
            R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, fgbVar2, false);
        }
    }

    public final void r0(int i, long j, boolean z) {
        TL_stories.StoryItem storyItem;
        pfb pfbVar;
        pfb z2;
        dc7 f;
        dc7 f2;
        TL_stories.StoryItem storyItem2;
        xfb S1 = mk7.w1(this.S).S1();
        flc x = S1.x(j);
        fgb fgbVar = null;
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
                    if (R instanceof an3) {
                        try {
                            fgbVar = fgb.a(((an3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    fgb fgbVar2 = fgbVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, storyItem2, arrayList, 0, null, x, fgbVar2, false);
                    return;
                }
                return;
            }
            storyItem = storyItem2;
        } else {
            storyItem = null;
        }
        if (storyItem == null) {
            pfb z3 = S1.z(0, -1, j, true);
            if (z3 == null || (f2 = z3.f(i)) == null) {
                z3 = null;
            } else {
                storyItem = f2.l;
            }
            if (storyItem != null || (z2 = S1.z(1, -1, j, true)) == null || (f = z2.f(i)) == null) {
                pfbVar = z3;
            } else {
                storyItem = f.l;
                pfbVar = z2;
            }
            if (storyItem != null && pfbVar != null) {
                storyItem.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof an3) {
                    try {
                        fgbVar = fgb.a(((an3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                fgb fgbVar3 = fgbVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(storyItem.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, storyItem, arrayList2, 0, pfbVar, null, fgbVar3, false);
                return;
            }
        }
        kde kdeVar = new kde();
        kdeVar.peer = mk7.w1(this.S).n1(j);
        kdeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(kdeVar, new j86(this, i, j, z));
    }

    public final void s0(TLRPC.TL_theme tL_theme, q4d q4dVar, xle xleVar) {
        int i = xleVar.j0;
        wle d = xleVar.d(tL_theme, this.S, 0);
        xleVar.d0 = xleVar.c0;
        xleVar.u(d.a);
        d.s = q4dVar;
        u0(new ooe(xleVar, i != xleVar.j0, 0, false, false));
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        nm.g = -10;
        nm.h = -10;
        nm.i = null;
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
    @Override // um3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(an3 an3Var, ArrayList arrayList, final CharSequence charSequence, boolean z, boolean z2, int i, final int i2, xxe xxeVar) {
        yv1 yv1Var;
        final yv1 yv1Var2;
        CharSequence charSequence2;
        boolean z3;
        dc7 dc7Var;
        yv1 yv1Var3;
        long j;
        long j2;
        j5 j5Var;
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
        final int currentAccount = an3Var != null ? an3Var.getCurrentAccount() : launchActivity4.S;
        Uri uri = launchActivity4.b0;
        boolean z10 = true;
        boolean z11 = false;
        if (uri != null) {
            ArrayList arrayList6 = launchActivity4.a0 != null ? new ArrayList(launchActivity4.a0) : null;
            ze zeVar = new ze(3, null, launchActivity4);
            oha.B(currentAccount).P(((bn7) arrayList5.get(0)).a, launchActivity4.b0, launchActivity4.a0, new e86(launchActivity4, currentAccount, an3Var, z, arrayList6, uri, zeVar));
            try {
                zeVar.r(300L);
            } catch (Exception unused) {
            }
            launchActivity3 = launchActivity4;
            r10 = 0;
        } else {
            an3 an3Var2 = an3Var;
            final boolean z12 = an3Var2 == null || an3Var2.O2 || z2;
            int i7 = i != 0 ? i : an3Var2 == null ? 0 : an3Var2.P2;
            boolean z13 = an3Var2 != null && an3Var2.R2;
            if (arrayList5.size() <= 1) {
                long j3 = ((bn7) arrayList5.get(0)).a;
                Bundle m = eu2.m("scrollToTopOnResume", true);
                if (!nm.S1()) {
                    ex7.f(currentAccount).k(ex7.s, new Object[0]);
                }
                if (gj3.B(j3)) {
                    m.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (gj3.D(j3)) {
                    m.putLong("user_id", j3);
                } else {
                    m.putLong("chat_id", -j3);
                }
                if (mk7.w1(currentAccount).C(m, an3Var2, null, null)) {
                    yv1 yv1Var4 = new yv1(m);
                    lt4.a(yv1Var4, (bn7) arrayList5.get(0));
                    yv1Var = yv1Var4;
                }
                return false;
            }
            yv1Var = null;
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
                if (qk.h(launchActivity4, launchActivity4.S, ((bn7) arrayList5.get(i8)).a, size2 > 1)) {
                    return false;
                }
            }
            if (xxeVar != null) {
                xxeVar.removeSelfFromStack();
            }
            ArrayList arrayList11 = launchActivity4.e0;
            if (arrayList11 != null && arrayList11.size() == 1) {
                ArrayList arrayList12 = launchActivity4.h0;
                if (!arrayList12.isEmpty()) {
                    rh8 rh8Var = new rh8((org.telegram.ui.ActionBar.e) h50.g(1, arrayList12), null, null, launchActivity4.f0, null, null, null, null, null);
                    yv1Var2 = yv1Var;
                    final int i9 = i7;
                    rh8Var.D1 = new a42() { // from class: f86
                        @Override // a42
                        public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z14, int i10, long j4) {
                            dc7 dc7Var2;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message2;
                            String str2 = LaunchActivity.I1;
                            yv1 yv1Var5 = yv1Var2;
                            if (yv1Var5 != null) {
                                ((ActionBarLayout) LaunchActivity.this.O()).U(yv1Var5, true, false);
                            }
                            j5 a = j5.a(t9f.w0);
                            int i11 = a.a;
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList13 = arrayList5;
                                if (i12 >= arrayList13.size()) {
                                    return;
                                }
                                long j5 = ((bn7) arrayList13.get(i12)).a;
                                long j6 = ((bn7) arrayList13.get(i12)).b;
                                if (j6 == 0 || (g = mk7.w1(i11).m4.g(-j5, j6)) == null || (message2 = g.topicStartMessage) == null) {
                                    dc7Var2 = null;
                                } else {
                                    dc7Var2 = new dc7(i11, message2, false, false);
                                    dc7Var2.p = true;
                                }
                                dc7 dc7Var3 = dc7Var2;
                                int i13 = i9;
                                int i14 = i10 != 0 ? i10 : i13;
                                int i15 = i2;
                                mha b = mha.b(tL_userContact_old2, j5, dc7Var3, dc7Var3, null, null, z14, i14, i15);
                                CharSequence charSequence11 = charSequence;
                                if (TextUtils.isEmpty(charSequence11)) {
                                    b.Q = 0L;
                                }
                                b.L = false;
                                oha.B(currentAccount).q0(b);
                                if (!TextUtils.isEmpty(charSequence11)) {
                                    oha.Z(a, charSequence11, j5, 0L, z12, i10 != 0 ? i10 : i13, i15);
                                }
                                i12++;
                            }
                        }

                        @Override // a42
                        public final void p0(ArrayList arrayList13, String str2, boolean z14, int i10, long j4, boolean z15) {
                        }
                    };
                    ((org.telegram.ui.ActionBar.e) h50.g(1, arrayList12)).showDialog(rh8Var);
                    launchActivity3 = launchActivity4;
                    yv1 yv1Var5 = yv1Var2;
                    if (an3Var != null && yv1Var5 == null && !z10) {
                        an3Var.finishFragment();
                    }
                    r10 = 0;
                }
            }
            yv1Var2 = yv1Var;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence2 = charSequence;
            } else {
                launchActivity4.X = charSequence;
                charSequence2 = null;
            }
            Object[] objArr = an3Var2 != null && an3Var2.G3();
            if (objArr != false) {
                ArrayList arrayList13 = an3Var2.I2;
                ArrayList arrayList14 = new ArrayList();
                if (arrayList13 != null) {
                    int size3 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList13.get(i10);
                        i10++;
                        bw6 bw6Var = (bw6) obj;
                        nha nhaVar = new nha();
                        boolean z14 = bw6Var.b;
                        if (z14 || (str = bw6Var.h) == null) {
                            String str2 = bw6Var.I;
                            if (str2 != null) {
                                nhaVar.c = str2;
                            }
                        } else {
                            nhaVar.c = str;
                        }
                        nhaVar.e = bw6Var.c;
                        nhaVar.f = bw6Var.g;
                        nhaVar.o = z14;
                        nhaVar.p = bw6Var.d();
                        nhaVar.q = bw6Var.i();
                        boolean z15 = z11;
                        nhaVar.z = bw6Var.m;
                        nhaVar.A = bw6Var.P;
                        CharSequence charSequence11 = bw6Var.a;
                        nhaVar.d = charSequence11 != null ? charSequence11.toString() : null;
                        nhaVar.i = bw6Var.n;
                        nhaVar.j = bw6Var.r;
                        nhaVar.h = bw6Var.x;
                        nhaVar.k = bw6Var.s;
                        nhaVar.r = bw6Var.L;
                        nhaVar.x = bw6Var.c();
                        arrayList14.add(nhaVar);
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
                    ArrayList Z = zz6.e0(launchActivity4.S).Z(charSequenceArr, z16, true);
                    CharSequence charSequence13 = charSequenceArr[z16 ? 1 : 0];
                    String charSequence14 = charSequence13 == null ? null : charSequence13.toString();
                    for (int i11 = 0; i11 < launchActivity4.Y.size(); i11++) {
                        nha nhaVar2 = (nha) launchActivity4.Y.get(i11);
                        if (i11 == 0) {
                            nhaVar2.d = charSequence14;
                            nhaVar2.i = Z;
                        } else {
                            nhaVar2.d = null;
                            nhaVar2.i = null;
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
                long j4 = ((bn7) arrayList5.get(i12)).a;
                long j5 = ((bn7) arrayList5.get(i12)).b;
                j5 a = j5.a(t9f.w0);
                int i13 = a.a;
                if (j5 != 0) {
                    z3 = z17;
                    TLRPC.TL_forumTopic g = mk7.w1(i13).m4.g(-j4, j5);
                    if (g != null && (message = g.topicStartMessage) != null) {
                        dc7 dc7Var2 = new dc7(i13, message, false, false);
                        dc7Var2.p = true;
                        dc7Var = dc7Var2;
                        if (yv1Var2 == null) {
                            ((ActionBarLayout) launchActivity4.O()).U(yv1Var2, an3Var2 != null, an3Var2 == null || launchActivity4.V != null || ((arrayList4 = launchActivity4.Y) != null && arrayList4.size() > 0));
                            boolean z18 = an3Var2 != null;
                            String str3 = launchActivity4.V;
                            if (str3 == null || j5 != 0 || objArr == true) {
                                ArrayList arrayList15 = launchActivity4.Y;
                                if (arrayList15 == null || arrayList15.size() <= 0 || j5 != 0 || objArr == true) {
                                    boolean z19 = z13;
                                    z3 = z18;
                                    CharSequence charSequence16 = charSequence15;
                                    i3 = i13;
                                    yv1Var3 = yv1Var2;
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
                                        j5Var = a;
                                        oha.V(j5Var, arrayList16, arrayList16, null, charSequence8, null, j2, dc7Var, dc7Var, z12, i7);
                                        z13 = z19;
                                        charSequence15 = charSequence8;
                                    } else {
                                        j2 = j4;
                                        j5Var = a;
                                        ArrayList arrayList17 = launchActivity4.Y;
                                        if (arrayList17 == null || arrayList17.size() <= 0) {
                                            z13 = z19;
                                        } else {
                                            CharSequence charSequence19 = launchActivity4.X;
                                            if (charSequence19 != null && charSequence19.length() <= 1024) {
                                                CharSequence[] charSequenceArr2 = {launchActivity4.X};
                                                ((nha) launchActivity4.Y.get(0)).i = zz6.e0(launchActivity4.S).Z(charSequenceArr2, false, true);
                                                ((nha) launchActivity4.Y.get(0)).d = charSequenceArr2[0].toString();
                                                launchActivity4.X = null;
                                            }
                                            ArrayList arrayList18 = launchActivity4.Y;
                                            int i14 = i7;
                                            dc7 dc7Var3 = dc7Var;
                                            oha.W(j5Var, arrayList18, j2, dc7Var3, dc7Var, null, null, z19, arrayList18.size() > 1, null, null, z12, i14, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                            j2 = j2;
                                            z13 = z19;
                                            i7 = i14;
                                            dc7Var = dc7Var3;
                                        }
                                        charSequence15 = charSequence16;
                                    }
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    ArrayList arrayList19 = launchActivity4.Y;
                                    CharSequence charSequence20 = (charSequence2 == null || charSequence2.length() == 0) ? launchActivity4.X : charSequence2;
                                    boolean z20 = z13;
                                    ArrayList c6 = yv1.c6(arrayList19, yv1Var2.C(), charSequence20);
                                    if (c6.isEmpty()) {
                                        z3 = z18;
                                        charSequence9 = charSequence15;
                                        i3 = i13;
                                        z9 = false;
                                        yv1Var3 = yv1Var2;
                                        j = j5;
                                        charSequence10 = null;
                                    } else {
                                        if (yv1Var2.getParentActivity() != null) {
                                            boolean[] zArr = new boolean[c6.size()];
                                            Arrays.fill(zArr, true);
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            PhotoViewer.s0().U1(null, yv1Var2, yv1Var2.Na);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            ArrayList arrayList20 = new ArrayList(c6);
                                            int size4 = c6.size() - 1;
                                            yt1 yt1Var = new yt1(yv1Var2, c6, zArr);
                                            i3 = i13;
                                            yv1 yv1Var6 = yv1Var2;
                                            j = j5;
                                            s0.p1(arrayList20, size4, 0, false, yt1Var, yv1Var6);
                                            yv1Var3 = yv1Var6;
                                            charSequence10 = null;
                                        } else {
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            i3 = i13;
                                            yv1Var3 = yv1Var2;
                                            j = j5;
                                            charSequence10 = null;
                                            yv1Var3.N6(charSequence20, null);
                                            yv1Var3.Nb(0, c6, false, false);
                                            yv1Var3.K4();
                                        }
                                        z9 = true;
                                    }
                                    if (z9) {
                                        launchActivity4.X = charSequence10;
                                    }
                                    charSequence15 = charSequence9;
                                    j2 = j4;
                                    j5Var = a;
                                    z7 = false;
                                    z8 = z9;
                                    z13 = z20;
                                }
                            } else {
                                yv1Var2.Qa(launchActivity4.X, str3);
                                launchActivity4.X = null;
                                z3 = z18;
                                j2 = j4;
                                i3 = i13;
                                z7 = true;
                                z8 = false;
                                yv1Var3 = yv1Var2;
                                j5Var = a;
                                j = j5;
                            }
                            z4 = z13;
                            z6 = z7;
                            z5 = z8;
                        } else {
                            yv1Var3 = yv1Var2;
                            j = j5;
                            CharSequence charSequence21 = charSequence15;
                            j2 = j4;
                            j5Var = a;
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
                                oha.V(j5Var, arrayList21, arrayList21, null, charSequence3, null, j2, dc7Var, dc7Var, z12, i7);
                                charSequence15 = charSequence3;
                            } else {
                                charSequence15 = charSequence21;
                            }
                            if (launchActivity4.Y != null) {
                                CharSequence charSequence24 = launchActivity4.X;
                                if (charSequence24 != null && charSequence24.length() <= 1024) {
                                    CharSequence[] charSequenceArr3 = {launchActivity4.X};
                                    ((nha) launchActivity4.Y.get(0)).i = zz6.e0(launchActivity4.S).Z(charSequenceArr3, false, true);
                                    ((nha) launchActivity4.Y.get(0)).d = charSequenceArr3[0].toString();
                                    launchActivity4.X = null;
                                }
                                ArrayList arrayList22 = launchActivity4.Y;
                                int i15 = i7;
                                dc7 dc7Var4 = dc7Var;
                                boolean z21 = z13;
                                oha.W(j5Var, arrayList22, j2, dc7Var4, dc7Var, null, null, z21, arrayList22.size() > 1, null, null, z12, i15, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                j2 = j2;
                                z4 = z21;
                                i7 = i15;
                                dc7Var = dc7Var4;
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
                            oha.V(j5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence25, launchActivity4.c0, j2, dc7Var, dc7Var, z12, i7);
                            charSequence5 = charSequence25;
                        } else {
                            charSequence5 = charSequence15;
                        }
                        j5 j5Var2 = j5Var;
                        if (launchActivity4.W != null) {
                            File file = new File(launchActivity4.W);
                            if (file.exists()) {
                                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                                tL_document.file_reference = new byte[0];
                                tL_document.dc_id = TLObject.FLAG_31;
                                tL_document.id = apa.p();
                                tL_document.user_id = t9f.h(i3).e();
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
                                ArrayList Z2 = zz6.e0(launchActivity4.S).Z(charSequenceArr4, false, true);
                                oha B = oha.B(i3);
                                String absolutePath = file.getAbsolutePath();
                                CharSequence charSequence26 = charSequenceArr4[0];
                                long j6 = j2;
                                dc7 dc7Var5 = dc7Var;
                                int i16 = i7;
                                mha g2 = mha.g(tL_document, null, absolutePath, j6, dc7Var5, dc7Var, charSequence26 == null ? null : charSequence26.toString(), Z2, null, null, z12, i16, i2, 0, null, null, false);
                                j2 = j6;
                                dc7Var = dc7Var5;
                                i7 = i16;
                                B.q0(g2);
                                if (launchActivity4.X != null) {
                                    launchActivity4.X = null;
                                }
                                long j7 = j;
                                charSequence6 = launchActivity4.X;
                                launchActivity = launchActivity4;
                                if (charSequence6 != null) {
                                    i5 = i4;
                                    D0(j5Var2, an3Var2, charSequence6, j2, dc7Var, j7, z12, i7, i2);
                                } else {
                                    i5 = i4;
                                }
                                arrayList3 = launchActivity.e0;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    i6 = i5;
                                    while (i6 < launchActivity.e0.size()) {
                                        k2d k2dVar = (k2d) launchActivity.e0.get(i6);
                                        oha B2 = oha.B(currentAccount);
                                        long j8 = j2;
                                        dc7 dc7Var6 = dc7Var;
                                        mha b = mha.b(k2dVar, j8, dc7Var6, dc7Var, null, null, z12, i7, i2);
                                        j2 = j8;
                                        dc7Var = dc7Var6;
                                        B2.q0(b);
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
                                    D0(j5Var2, an3Var, charSequence7, j2, dc7Var, j7, z12, i7, i2);
                                }
                                i12++;
                                an3Var2 = an3Var;
                                arrayList5 = arrayList;
                                charSequence2 = charSequence7;
                                yv1Var2 = yv1Var3;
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
                        an3Var2 = an3Var;
                        arrayList5 = arrayList;
                        charSequence2 = charSequence7;
                        yv1Var2 = yv1Var3;
                        launchActivity4 = launchActivity2;
                        z13 = z4;
                        z17 = z22;
                        charSequence15 = charSequence5;
                    }
                } else {
                    z3 = z17;
                }
                dc7Var = null;
                if (yv1Var2 == null) {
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
                oha.V(j5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence252, launchActivity4.c0, j2, dc7Var, dc7Var, z12, i7);
                charSequence5 = charSequence252;
                j5 j5Var22 = j5Var;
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
                an3Var2 = an3Var;
                arrayList5 = arrayList;
                charSequence2 = charSequence7;
                yv1Var2 = yv1Var3;
                launchActivity4 = launchActivity2;
                z13 = z4;
                z17 = z222;
                charSequence15 = charSequence5;
            }
            z10 = z17;
            launchActivity3 = launchActivity4;
            yv1 yv1Var52 = yv1Var2;
            if (an3Var != null) {
                an3Var.finishFragment();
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
    public final void t0(final int i, int i2, final bxb bxbVar, final int i3, TLRPC.TL_forumTopic tL_forumTopic, final Runnable runnable, final String str, final Integer num, final byte[] bArr, final int i4, final ArrayList arrayList, final int i5) {
        final int i6;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ArrayList arrayList2;
        if (tL_forumTopic == null) {
            i6 = i2;
            tL_forumTopic2 = mk7.w1(i).m4.g(bxbVar.id, i6);
        } else {
            i6 = i2;
            tL_forumTopic2 = tL_forumTopic;
        }
        if (tL_forumTopic2 == null) {
            n1e n1eVar = new n1e();
            n1eVar.peer = mk7.w1(this.S).n1(-bxbVar.id);
            n1eVar.topics.add(Integer.valueOf(i6));
            ConnectionsManager.getInstance(i).sendRequest(n1eVar, new RequestDelegate() { // from class: u76
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    String str2 = LaunchActivity.I1;
                    final LaunchActivity launchActivity = LaunchActivity.this;
                    final int i7 = i;
                    final bxb bxbVar2 = bxbVar;
                    final int i8 = i6;
                    final int i9 = i3;
                    final Runnable runnable2 = runnable;
                    final String str3 = str;
                    final Integer num2 = num;
                    final byte[] bArr2 = bArr;
                    final int i10 = i4;
                    final ArrayList arrayList3 = arrayList;
                    final int i11 = i5;
                    nm.h3(new Runnable() { // from class: w76
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = LaunchActivity.I1;
                            if (tL_error == null) {
                                ued uedVar = (ued) tLObject;
                                sp6 sp6Var = new sp6();
                                for (int i12 = 0; i12 < uedVar.messages.size(); i12++) {
                                    sp6Var.k(uedVar.messages.get(i12).id, uedVar.messages.get(i12));
                                }
                                int i13 = i7;
                                mk7.w1(i13).o4(uedVar.users, false);
                                mk7.w1(i13).h4(uedVar.chats, false);
                                wwe wweVar = mk7.w1(i13).m4;
                                bxb bxbVar3 = bxbVar2;
                                wweVar.v(bxbVar3.id, uedVar.topics, sp6Var, false, 2, -1);
                                wwe wweVar2 = mk7.w1(i13).m4;
                                long j = bxbVar3.id;
                                int i14 = i8;
                                LaunchActivity.this.t0(i13, i14, bxbVar3, i9, wweVar2.g(j, i14), runnable2, str3, num2, bArr2, i10, arrayList3, i11);
                            }
                        }
                    });
                }
            });
            return;
        }
        ArrayList arrayList3 = this.h0;
        org.telegram.ui.ActionBar.e eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) h50.g(1, arrayList3) : null;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            if (yv1Var.a() == (-bxbVar.id) && yv1Var.B4 && yv1Var.b() == tL_forumTopic2.id) {
                if (str != null) {
                    yv1Var.Yb(i3, i5, str);
                }
                yv1Var.p8 = num;
                yv1Var.Eb(i3, i4, true, 0, true, 0, null, null, null);
                if (runnable == null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", bxbVar.id);
        if (i3 != tL_forumTopic2.id) {
            bundle.putInt("message_id", Math.max(1, i3));
        }
        if (num != null) {
            bundle.putInt("task_id", num.intValue());
        }
        yv1 yv1Var2 = new yv1(bundle);
        if (arrayList.isEmpty()) {
            TLRPC.Message message = new TLRPC.Message();
            message.id = 1;
            message.action = new hec();
            arrayList2 = arrayList;
            arrayList2.add(new dc7(i, message, false, false));
        } else {
            arrayList2 = arrayList;
        }
        yv1Var2.cc(arrayList2, bxbVar, i3, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i3 != tL_forumTopic2.id) {
            if (str != null) {
                yv1Var2.Yb(i3, i5, str);
            } else {
                yv1Var2.p8 = num;
                yv1Var2.k8 = i3;
            }
            yv1Var2.Eb(i3, i4, true, 0, true, 0, null, null, null);
        }
        u0(yv1Var2);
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
    @Override // um3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(an3 an3Var) {
        fib l;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = this.Y;
        if (arrayList == null || arrayList.isEmpty()) {
            String str = this.V;
            if (str != null) {
                bw6 bw6Var = new bw6(0, str, 0, true, 0, 0);
                try {
                    Bitmap q = oha.q(1, str);
                    File file = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            q.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            bw6Var.c = file.getAbsolutePath();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                ug4.g(th, true);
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
                l = fib.l(bw6Var);
            }
            l = null;
        } else {
            ArrayList c6 = yv1.c6(this.Y, false, null);
            if (!c6.isEmpty()) {
                l = fib.l((bw6) c6.get(0));
            }
            l = null;
        }
        if (l == null) {
            return false;
        }
        iz n = mk7.w1(this.S).S1().n();
        if (n != null && n.a(this.S, 1)) {
            an3Var.showDialog(new kb6(n.b(), this.S, null, this, an3Var));
            return false;
        }
        l.o = true;
        l.M = false;
        rlb.D(this, this.S).S(null, l, 0L);
        an3Var.finishFragment();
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
                y54 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                k86 k86Var = new k86(this, b);
                k2d b2 = mk7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    k86Var.a(b2);
                    return;
                } else {
                    cn7.c0(this.S).a.b(new og2((Object) this, j, (Object) k86Var, (byte) 29));
                    return;
                }
            }
            if (arrayList.get(i) instanceof ny0) {
                ny0 ny0Var = (ny0) arrayList.get(i);
                if (ny0Var.isShowing() && ny0Var.M == j) {
                    return;
                }
            }
            i++;
        }
    }

    public final void x0(Long l, m66 m66Var, e21 e21Var, pd2 pd2Var) {
        li1 I0 = mk7.w1(this.S).I0();
        if (e21Var != null) {
            e21Var.d();
        }
        I0.a(l.longValue(), new ic5(this, e21Var, m66Var, I0, l, pd2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final q4d q4dVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final e21 e21Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final k2d k2dVar, final m66 m66Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        k0e k0eVar = new k0e();
        q4c q4cVar = new q4c();
        q4cVar.bot_id = mk7.w1(i).u1(k2dVar);
        q4cVar.short_name = str26;
        k0eVar.app = q4cVar;
        ConnectionsManager.getInstance(i).sendRequest(k0eVar, new RequestDelegate() { // from class: g76
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                String str30 = LaunchActivity.I1;
                final e21 e21Var2 = e21Var;
                if (e21Var2 != null) {
                    e21Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (tL_error == null) {
                    final cdd cddVar = (cdd) tLObject;
                    final m66 m66Var2 = m66Var;
                    final k2d k2dVar2 = k2dVar;
                    final String str31 = str27;
                    final boolean z17 = z6;
                    final boolean z18 = z5;
                    nm.h3(new Runnable() { // from class: p76
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str32 = LaunchActivity.I1;
                            m66Var2.run();
                            AtomicBoolean atomicBoolean = new AtomicBoolean();
                            LaunchActivity launchActivity2 = LaunchActivity.this;
                            ArrayList arrayList = launchActivity2.h0;
                            e eVar = (arrayList == null || arrayList.isEmpty()) ? null : (e) h50.g(1, arrayList);
                            int i8 = i7;
                            k2d k2dVar3 = k2dVar2;
                            cdd cddVar2 = cddVar;
                            String str33 = str31;
                            boolean z19 = z14;
                            boolean z20 = z15;
                            boolean z21 = z16;
                            boolean z22 = z13;
                            y76 y76Var = new y76(launchActivity2, eVar, i8, k2dVar3, cddVar2, atomicBoolean, str33, z19, z20, z21, z22);
                            if (z17) {
                                y76Var.run();
                                return;
                            }
                            if (cddVar2.inactive && z18) {
                                fn3 fn3Var = new fn3(y76Var, (byte) 22);
                                e21 e21Var3 = e21Var2;
                                cc7.S(launchActivity2, fn3Var, e21Var3 != null ? new yy5(e21Var3, (byte) 7) : null);
                            } else if (cddVar2.request_write_access || z22) {
                                qk.n(eVar, atomicBoolean, k2dVar3, y76Var);
                            } else {
                                y76Var.run();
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
                final q4d q4dVar2 = q4dVar;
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
                nm.h3(new Runnable() { // from class: o76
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
                        q4d q4dVar3 = q4dVar2;
                        String str77 = str49;
                        String str78 = str50;
                        String str79 = str51;
                        String str80 = str52;
                        boolean z27 = z20;
                        String str81 = str53;
                        boolean z28 = i12;
                        launchActivity2.C0(i13, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, z26, num5, l5, l6, num6, str72, hashMap3, str73, str74, str75, str76, q4dVar3, str77, str78, str79, str80, z27, str81, z28 ? 1 : 0, i8, str54, str55, str56, null, null, e21Var2, z13, i9, false, i10, i11, null, null, z22, str57, z14, z15, z16, z23, z24, str58, null, z25, null);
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
        ofArgb.addUpdateListener(new i86(this, (byte) 1));
        this.F1.addListener(new qo(this, i, (byte) 5));
        this.F1.setInterpolator(i63.h);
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

    @Override // hr5
    public final void e(int[] iArr) {
    }
}
