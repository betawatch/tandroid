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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class LaunchActivity extends mi0 implements dm5, fq7, xj3 {
    public static final String I1 = UUID.randomUUID().toString();
    public static final Pattern J1 = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");
    public static boolean K1;
    public static int L1;
    public static boolean M1;
    public static LaunchActivity N1;
    public static Pattern O1;
    public static ku P1;
    public static LaunchActivity Q1;
    public hz0 A0;
    public bf A1;
    public vr3 B0;
    public bf B1;
    public t28 C0;
    public boolean C1;
    public long D1;
    public qre E0;
    public int[] E1;
    public km0 F0;
    public ValueAnimator F1;
    public ddb G1;
    public bf H0;
    public int H1;
    public View I0;
    public bf J0;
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
    public qbd U0;
    public String V;
    public dve V0;
    public String W;
    public i1d W0;
    public CharSequence X;
    public boolean X0;
    public ArrayList Y;
    public bf Y0;
    public ArrayList Z;
    public ArrayList a0;
    public boolean a1;
    public Uri b0;
    public a4a b1;
    public String c0;
    public zq3 c1;
    public ArrayList d0;
    public ArrayList e0;
    public Uri f0;
    public int g0;
    public s24 h1;
    public il i1;
    public jag j1;
    public p75 k0;
    public boolean k1;
    public ArrayList l0;
    public es4 l1;
    public ArrayList m0;
    public j36 m1;
    public String n0;
    public k36 n1;
    public ActionMode o0;
    public boolean o1;
    public boolean p0;
    public Dialog p1;
    public uxe q0;
    public d51 r0;
    public boolean r1;
    public ActionBarLayout s0;
    public f8a s1;
    public ActionBarLayout t0;
    public f8a t1;
    public ActionBarLayout u0;
    public m36 v0;
    public w26 v1;
    public FrameLayout w0;
    public fe2 w1;
    public w91 x0;
    public boolean x1;
    public ks5 y0;
    public ViewGroup y1;
    public h36 z0;
    public final rx7 z1;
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
    public final f36 g1 = new f36();
    public int q1 = -1;
    public boolean u1 = true;

    public LaunchActivity() {
        System.identityHashCode(this);
        this.z1 = new rx7(this);
        this.H1 = 0;
    }

    public static void D0(l5 l5Var, dk3 dk3Var, CharSequence charSequence, long j, n57 n57Var, long j2, boolean z, int i, int i2) {
        tda tdaVar;
        tda tdaVar2;
        int i3 = l5Var.a;
        boolean z2 = dk3Var == null || (tdaVar2 = dk3Var.L2) == null || tdaVar2.n;
        xcd xcdVar = null;
        if (z2 && dk3Var != null && (tdaVar = dk3Var.L2) != null) {
            xcdVar = tdaVar.getLoadedWebPage();
        }
        xcd xcdVar2 = xcdVar;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (xcdVar2 == null && z2) {
            u6a.Z(l5Var, charSequence, j, j2, z, i, i2);
            return;
        }
        CharSequence G = u6a.G(charSequence);
        if (G == null || G.length() == 0) {
            return;
        }
        CharSequence[] charSequenceArr = {G};
        u6a.B(i3).q0(s6a.f(charSequenceArr[0].toString(), j, n57Var, n57Var, xcdVar2, z2, ut6.e0(i3).Z(charSequenceArr, true, true), null, null, z, i, i2, null, false));
    }

    public static void E(int i) {
        LaunchActivity launchActivity = Q1;
        if (launchActivity != null) {
            launchActivity.D(i);
        }
    }

    public static void H0(LaunchActivity launchActivity, int i, efb efbVar, String str, boolean z) {
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            long j = efbVar.bot_id;
            g8g b = g8g.b(i, j, j, efbVar.short_name, null, 1, 0, 0L, null, false, str, null, 2, false, false);
            if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
                w8d b2 = rd7.w1(i).b2(Long.valueOf(efbVar.bot_id));
                String I12 = b2 == null ? null : rd7.w1(i).I1(b2.restriction_reason);
                if (!TextUtils.isEmpty(I12)) {
                    rd7.w1(i);
                    rd7.k5(I12, R);
                    return;
                }
                xx0 xx0Var = new xx0(launchActivity, R.getResourceProvider());
                xx0Var.F0 = false;
                xx0Var.B(z);
                xx0Var.p0 = launchActivity;
                xx0Var.x(R, b);
                xx0Var.show();
            }
        }
    }

    public static void L() {
        ArrayList<sh0> arrayList;
        org.telegram.ui.ActionBar.e T = T();
        if (T != null) {
            h24 v = T.getParentLayout() instanceof ActionBarLayout ? ((ActionBarLayout) T.getParentLayout()).v() : null;
            if (v != null && (arrayList = v.sheetsStack) != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    v.sheetsStack.get(size).a(true);
                }
            }
            ArrayList<sh0> arrayList2 = T.sheetsStack;
            if (arrayList2 != null) {
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    T.sheetsStack.get(size2).a(true);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = xx0.e1.iterator();
            while (it.hasNext()) {
                arrayList3.add((xx0) it.next());
            }
            int size3 = arrayList3.size();
            int i = 0;
            while (i < size3) {
                Object obj = arrayList3.get(i);
                i++;
                ((xx0) obj).m(true);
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
            return ((ActionBarLayout) ((hm5) b50.g(1, N1.T))).r();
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
            return ((hm5) b50.g(1, N1.T)).getLastFragment();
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
            return ((hm5) b50.g(1, N1.T)).getSafeLastFragment();
        }
        LaunchActivity launchActivity2 = N1;
        if (launchActivity2 == null || launchActivity2.O() == null) {
            return null;
        }
        return N1.O().getSafeLastFragment();
    }

    public static String U(int i, String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        return str2 == null ? md6.M0(i, str) : str2;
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
                xc4.g(e, true);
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
        ddb ddbVar;
        LaunchActivity launchActivity = N1;
        if (launchActivity == null || (decorView = launchActivity.getWindow().getDecorView()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ((ddbVar = launchActivity.G1) == null || ((View) ddbVar.a) != decorView)) {
            launchActivity.G1 = new ddb(decorView);
        }
        ddb ddbVar2 = launchActivity.G1;
        if (ddbVar2 != null) {
            View view = (View) ddbVar2.a;
            ArrayList arrayList = ddbVar2.b;
            if (arrayList.size() < 7) {
                float max = (Math.max(Math.max(o3i.a(0.0f, 0.0f, f, f2), o3i.a(view.getWidth(), 0.0f, f, f2)), Math.max(o3i.a(0.0f, view.getHeight(), f, f2), o3i.a(view.getWidth(), view.getHeight(), f, f2))) * 2.0f) / (pm.p * 1200.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, max);
                cdb cdbVar = new cdb(f, f2, f3);
                ofFloat.addUpdateListener(new m2b(ddbVar2, cdbVar, (byte) 1));
                ofFloat.addListener(new t38((Object) ddbVar2, (Object) cdbVar, (byte) 22));
                ofFloat.setInterpolator(q33.g);
                ofFloat.setDuration((long) (max * 1000.0f));
                arrayList.add(cdbVar);
                ddbVar2.r();
                ofFloat.start();
            }
        }
    }

    public static n36 d0() {
        LaunchActivity launchActivity = N1;
        if (launchActivity != null) {
            return new n36(launchActivity, true);
        }
        return null;
    }

    public final void A(boolean z) {
        int i;
        org.telegram.messenger.a.t();
        org.telegram.messenger.a.m();
        if (!z) {
            boolean z2 = i21.a;
        }
        org.telegram.messenger.a.a.getClass();
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        hj0 e = hj0.e();
        String str = e.a;
        ej0 ej0Var = (str == null || (i = e.b) == 0) ? null : new ej0(str, i, e.c);
        boolean z3 = this.u1;
        this.u1 = false;
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        xa7 xa7Var = new xa7((Object) this, z3, (Object) ej0Var, (byte) 28);
        ((ApplicationLoaderImpl) aVar).getClass();
        hj0.e().a(xa7Var, z);
    }

    public final int A0(final int i, final y06 y06Var, final Integer num, final Integer num2, final Long l, final Integer num3, final byte[] bArr, final jlb jlbVar, final Runnable runnable, final String str, final int i2, final int i3) {
        if (jlbVar == null) {
            return 0;
        }
        final cae caeVar = new cae();
        caeVar.peer = rd7.o1(jlbVar);
        caeVar.msg_id = num2 != null ? num.intValue() : (int) l.longValue();
        return ConnectionsManager.getInstance(i).sendRequest(caeVar, new RequestDelegate() { // from class: n16
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                String str2 = LaunchActivity.I1;
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i4 = i;
                final jlb jlbVar2 = jlbVar;
                final Long l2 = l;
                final Integer num4 = num2;
                final Integer num5 = num;
                final Runnable runnable2 = runnable;
                final String str3 = str;
                final Integer num6 = num3;
                final byte[] bArr2 = bArr;
                final int i5 = i2;
                final int i6 = i3;
                final cae caeVar2 = caeVar;
                final y06 y06Var2 = y06Var;
                pm.h3(new Runnable() { // from class: t16
                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(5:3|(1:5)|6|7|(5:14|(3:16|(1:18)|19)(3:33|(1:(1:36)(1:(1:39)(1:40)))(1:(1:(1:43)(1:(1:45)(1:46))))|37)|20|(2:31|32)|(2:23|29)(1:30)))|47|48|(1:50)|20|(0)|(0)(0)|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
                    
                        xc4.g(r0, true);
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #0 {Exception -> 0x0152, blocks: (B:32:0x0149, B:23:0x014e), top: B:31:0x0149 }] */
                    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        y06 y06Var3;
                        String str4 = LaunchActivity.I1;
                        LaunchActivity launchActivity2 = LaunchActivity.this;
                        ArrayList arrayList = launchActivity2.h0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof omd;
                        Runnable runnable3 = runnable2;
                        if (z) {
                            omd omdVar = (omd) tLObject2;
                            int i7 = i4;
                            rd7.w1(i7).o4(omdVar.users, false);
                            rd7.w1(i7).h4(omdVar.chats, false);
                            ArrayList arrayList2 = new ArrayList();
                            int size = omdVar.messages.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                arrayList2.add(new n57(yhf.w0, omdVar.messages.get(i8), true, true));
                            }
                            boolean isEmpty = arrayList2.isEmpty();
                            jlb jlbVar3 = jlbVar2;
                            Long l3 = l2;
                            if (!isEmpty || (jlbVar3.forum && l3 != null && l3.longValue() == 1)) {
                                boolean z2 = jlbVar3.forum;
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
                                    launchActivity2.t0(i7, longValue, jlbVar3, num7.intValue(), null, runnable3, str5, num9, bArr3, i5, arrayList2, i9);
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -n57.E0(((n57) arrayList2.get(0)).k));
                                    bundle.putInt("message_id", Math.max(1, num8.intValue()));
                                    ku1 ku1Var = new ku1(bundle);
                                    ku1Var.cc(arrayList2, jlbVar3, caeVar2.msg_id, omdVar.read_inbox_max_id, omdVar.read_outbox_max_id, null);
                                    if (num7 != null) {
                                        if (bArr3 != null) {
                                            ku1Var.q8 = bArr3;
                                            ku1Var.k8 = num7.intValue();
                                        } else if (str5 != null) {
                                            ku1Var.Yb(num7.intValue(), i9, str5);
                                        } else {
                                            ku1Var.p8 = num9;
                                            ku1Var.k8 = num7.intValue();
                                        }
                                    } else if (l3 != null) {
                                        if (bArr3 != null) {
                                            ku1Var.q8 = bArr3;
                                            ku1Var.k8 = num8.intValue();
                                        } else if (str5 != null) {
                                            ku1Var.Yb(num8.intValue(), i9, str5);
                                        } else {
                                            ku1Var.p8 = num9;
                                            ku1Var.k8 = num8.intValue();
                                        }
                                    }
                                    launchActivity2.u0(ku1Var);
                                }
                                y06Var3 = y06Var2;
                                if (y06Var3 != null) {
                                    try {
                                        y06Var3.run();
                                    } catch (Exception e) {
                                        xc4.g(e, true);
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
                            d41.b0((e) arrayList.get(arrayList.size() - 1)).t(md6.M0(2131752259, null), null).j();
                        }
                        y06Var3 = y06Var2;
                        if (y06Var3 != null) {
                        }
                        if (runnable3 == null) {
                        }
                    }
                });
            }
        });
    }

    public final void B() {
        if (this.S != yhf.w0 || this.s1 == null) {
            f8a f8aVar = this.s1;
            if (f8aVar != null) {
                f8aVar.c();
                this.s1 = null;
            }
            int i = yhf.w0;
            this.S = i;
            f8a f8aVar2 = new f8a(jq7.f(i), this);
            f8aVar2.d(jq7.t3);
            f8aVar2.d(jq7.J2);
            f8aVar2.d(jq7.l0);
            f8aVar2.d(jq7.f5);
            f8aVar2.d(jq7.V1);
            f8aVar2.d(jq7.O0);
            f8aVar2.d(jq7.h3);
            f8aVar2.d(jq7.i3);
            f8aVar2.d(jq7.j3);
            f8aVar2.d(jq7.T0);
            f8aVar2.d(jq7.e1);
            f8aVar2.d(jq7.P);
            f8aVar2.d(jq7.P0);
            f8aVar2.d(jq7.a2);
            f8aVar2.d(jq7.b2);
            f8aVar2.d(jq7.x1);
            f8aVar2.d(jq7.x2);
            f8aVar2.d(jq7.z1);
            f8aVar2.d(jq7.r5);
            f8aVar2.d(jq7.o5);
            f8aVar2.d(jq7.A5);
            f8aVar2.d(jq7.Z5);
            this.s1 = f8aVar2;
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
    
        xc4.g(r6, true);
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
        int i = yhf.w0;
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
        bf bfVar = new bf(3, null, this);
        byte b = 1;
        int[] iArr = {0};
        String s = sc4.s(MediaController.w(uri));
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
                        xc4.g(e, true);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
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
                                    xc4.g(e4, true);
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
                    xc4.g(e5, true);
                } catch (Exception e6) {
                    xc4.g(e6, true);
                }
            }
        }
        if (str != null) {
            s7e s7eVar = new s7e();
            s7eVar.import_head = str;
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(s7eVar, new wi(this, uri, i, bfVar));
            bfVar.setOnCancelListener(new y74(b, i, iArr));
            try {
                bfVar.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void C() {
        if (Build.VERSION.SDK_INT >= 24) {
            es4 es4Var = this.l1;
            if (es4Var == null && yda.n) {
                es4Var = es4.a(this, this.y0);
                this.l1 = es4Var;
            }
            if (es4Var == null || yda.n) {
                return;
            }
            es4Var.b();
            this.l1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final qbd qbdVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, final String str26, final String str27, final o11 o11Var, final boolean z3, final int i4, final boolean z4, final int i5, final int i6, final String str28, final String str29, final boolean z5, final String str30, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str31, final Integer num3, final boolean z11, final byte[] bArr) {
        y06 y06Var;
        final byte b;
        bf bfVar;
        int[] iArr;
        final int i7;
        wy3 wy3Var;
        i2b i2bVar;
        jlb jlbVar;
        if (i2 == 0 && yhf.c() >= 2 && hashMap != null) {
            sk.i(this, new ok() { // from class: y26
                @Override // ok
                public final void a(int i8) {
                    String str32 = LaunchActivity.I1;
                    LaunchActivity launchActivity = LaunchActivity.this;
                    if (i8 != i) {
                        launchActivity.P0(i8);
                    }
                    launchActivity.C0(i8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, num, l, l2, num2, str13, hashMap, str14, str15, str16, str17, qbdVar, str18, str19, str20, str21, z2, str22, 1, i3, str23, str24, str25, str26, str27, o11Var, z3, i4, z4, i5, i6, str28, str29, z5, str30, z6, z7, z8, z9, z10, str31, num3, z11, bArr);
                }
            }).show();
            return;
        }
        final o11 o11Var2 = o11Var;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        final byte b2 = 0;
        if (str16 != null) {
            SparseArray sparseArray = jq7.e().a;
            int i8 = jq7.p4;
            if (sparseArray.indexOfKey(i8) >= 0) {
                jq7.e().k(i8, str16);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = md6.M0(R.string.AppName, null);
            bf bfVar2 = alertDialog$Builder.a;
            bfVar2.V = M0;
            bfVar2.X = pm.X2(md6.a0(null, null, 2131747299, str16));
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            G0(alertDialog$Builder);
            return;
        }
        if (str17 != null) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            String M02 = md6.M0(2131753848, null);
            bf bfVar3 = alertDialog$Builder2.a;
            bfVar3.V = M02;
            bfVar3.X = md6.M0(2131753838, null);
            alertDialog$Builder2.j(md6.M0(2131747363, null), null);
            G0(alertDialog$Builder2);
            return;
        }
        bf bfVar4 = new bf(3, null, this);
        final y06 y06Var2 = new y06(o11Var2, bfVar4, (byte) 9);
        final int[] iArr2 = {0};
        if (str10 != null) {
            m5e m5eVar = new m5e();
            m5eVar.token = str10;
            final byte b3 = 0;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(m5eVar, new RequestDelegate(this) { // from class: a36
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b3) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            pm.h3(new g16(this.b, tLObject, i, str10, bvbVar, y06Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            pm.h3(new h87((Object) this.b, (Object) tLObject, i, (Object) str10, (Object) y06Var2, (byte) 17));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            pm.h3(new g16(this.b, bvbVar, tLObject, i, str10, y06Var2));
                            break;
                    }
                }
            });
        } else if (str11 != null) {
            h4e h4eVar = new h4e();
            h4eVar.slug = str11;
            final byte b4 = 1;
            iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(h4eVar, new RequestDelegate(this) { // from class: a36
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b4) {
                        case 0:
                            String str32 = LaunchActivity.I1;
                            pm.h3(new g16(this.b, tLObject, i, str11, bvbVar, y06Var2));
                            break;
                        case 1:
                            String str33 = LaunchActivity.I1;
                            pm.h3(new h87((Object) this.b, (Object) tLObject, i, (Object) str11, (Object) y06Var2, (byte) 17));
                            break;
                        default:
                            String str34 = LaunchActivity.I1;
                            pm.h3(new g16(this.b, bvbVar, tLObject, i, str11, y06Var2));
                            break;
                    }
                }
            });
        } else {
            byte b5 = 15;
            if (str29 != null) {
                xw4 c5 = xw4.c(this.S);
                qjf qjfVar = new qjf(this) { // from class: b36
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // qjf
                    public final void a(Object obj, Object obj2) {
                        tw4 b6;
                        byte b7 = b2;
                        y06 y06Var3 = y06Var2;
                        switch (b7) {
                            case 0:
                                erd erdVar = (erd) obj;
                                bvb bvbVar = (bvb) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (bvbVar != null) {
                                    sr2.u(null, 2131749682, d41.b0((e) b50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (erdVar != null && (b6 = xw4.c(launchActivity.S).b(erdVar.gift.id)) != null) {
                                    new mpa(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    y06Var3.run();
                                    break;
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                erd erdVar2 = (erd) obj;
                                bvb bvbVar2 = (bvb) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (bvbVar2 != null) {
                                    sr2.u(null, 2131749682, d41.b0((e) b50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (erdVar2 != null) {
                                    z00.V0(launchActivity2, null, launchActivity2.S, 0L, erdVar2.gift.id, null);
                                }
                                try {
                                    y06Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    xc4.g(e2, true);
                                }
                        }
                    }
                };
                z4c z4cVar = new z4c();
                z4cVar.slug = str29;
                fie fieVar = new fie();
                fieVar.auction = z4cVar;
                fieVar.version = 0;
                iArr2[0] = c5.getConnectionsManager().sendRequestTyped(fieVar, new mc(b2), new de2(c5, qjfVar, b5));
            } else if (str28 != null) {
                xw4 c6 = xw4.c(this.S);
                final char c7 = c4 == true ? 1 : 0;
                qjf qjfVar2 = new qjf(this) { // from class: b36
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // qjf
                    public final void a(Object obj, Object obj2) {
                        tw4 b6;
                        byte b7 = c7;
                        y06 y06Var3 = y06Var2;
                        switch (b7) {
                            case 0:
                                erd erdVar = (erd) obj;
                                bvb bvbVar = (bvb) obj2;
                                String str32 = LaunchActivity.I1;
                                LaunchActivity launchActivity = this.b;
                                if (bvbVar != null) {
                                    sr2.u(null, 2131749682, d41.b0((e) b50.g(1, launchActivity.h0)), R.raw.error, 36);
                                } else if (erdVar != null && (b6 = xw4.c(launchActivity.S).b(erdVar.gift.id)) != null) {
                                    new mpa(launchActivity, null, launchActivity.S, b6.d.title, b6.h, false).show();
                                }
                                try {
                                    y06Var3.run();
                                    break;
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                                break;
                            default:
                                erd erdVar2 = (erd) obj;
                                bvb bvbVar2 = (bvb) obj2;
                                String str33 = LaunchActivity.I1;
                                LaunchActivity launchActivity2 = this.b;
                                if (bvbVar2 != null) {
                                    sr2.u(null, 2131749682, d41.b0((e) b50.g(1, launchActivity2.h0)), R.raw.error, 36);
                                } else if (erdVar2 != null) {
                                    z00.V0(launchActivity2, null, launchActivity2.S, 0L, erdVar2.gift.id, null);
                                }
                                try {
                                    y06Var3.run();
                                    break;
                                } catch (Exception e2) {
                                    xc4.g(e2, true);
                                }
                        }
                    }
                };
                z4c z4cVar2 = new z4c();
                z4cVar2.slug = str28;
                fie fieVar2 = new fie();
                fieVar2.auction = z4cVar2;
                fieVar2.version = 0;
                iArr2[0] = c6.getConnectionsManager().sendRequestTyped(fieVar2, new mc(b2), new de2(c6, qjfVar2, b5));
            } else if (str19 != null) {
                vie vieVar = new vie();
                vieVar.slug = str19;
                final byte b6 = 2;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(vieVar, new RequestDelegate(this) { // from class: a36
                    public final /* synthetic */ LaunchActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        switch (b6) {
                            case 0:
                                String str32 = LaunchActivity.I1;
                                pm.h3(new g16(this.b, tLObject, i, str19, bvbVar, y06Var2));
                                break;
                            case 1:
                                String str33 = LaunchActivity.I1;
                                pm.h3(new h87((Object) this.b, (Object) tLObject, i, (Object) str19, (Object) y06Var2, (byte) 17));
                                break;
                            default:
                                String str34 = LaunchActivity.I1;
                                pm.h3(new g16(this.b, bvbVar, tLObject, i, str19, y06Var2));
                                break;
                        }
                    }
                });
            } else if (str18 != null) {
                whe wheVar = new whe();
                t0c t0cVar = new t0c();
                t0cVar.slug = str18;
                wheVar.invoice = t0cVar;
                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(wheVar, new gv0(this, (Object) t0cVar, (Object) y06Var2, i, str18, (byte) 6));
            } else {
                if (str == null) {
                    String str32 = str3;
                    if (str2 == null) {
                        y06Var = null;
                        ArrayList arrayList = this.h0;
                        if (str32 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            m5c m5cVar = new m5c();
                            m5cVar.short_name = str32;
                            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) b50.g(1, arrayList);
                            if (eVar instanceof ku1) {
                                ku1 ku1Var = (ku1) eVar;
                                i2bVar = new i2b(this, eVar, m5cVar, null, (ku1Var.h1.getVisibility() == 0 || !((jlbVar = ku1Var.e) == null || lc2.t(jlbVar))) ? null : ku1Var.e0, ku1Var.getResourceProvider());
                                boolean g8 = ku1Var.g8();
                                i2bVar.j0 = g8;
                                i2bVar.h = g8;
                            } else {
                                i2bVar = new i2b(this, eVar, m5cVar, null, null, null);
                            }
                            i2bVar.J1 = str4 != null;
                            eVar.showDialog(i2bVar);
                            return;
                        }
                        if (str4 != null) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            m5c m5cVar2 = new m5c();
                            if (str32 == null) {
                                str32 = str4;
                            }
                            m5cVar2.short_name = str32;
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(m5cVar2);
                            org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) b50.g(1, arrayList);
                            if (eVar2 instanceof ku1) {
                                ku1 ku1Var2 = (ku1) eVar2;
                                wy3Var = new wy3(eVar2, this, ku1Var2.getResourceProvider(), arrayList2);
                                boolean g82 = ku1Var2.g8();
                                wy3Var.j0 = g82;
                                wy3Var.h = g82;
                            } else {
                                wy3Var = new wy3(eVar2, this, null, arrayList2);
                            }
                            eVar2.showDialog(wy3Var);
                            return;
                        }
                        if (str9 != null) {
                            dk3 dk3Var = new dk3(vd4.l(3, "onlySelect", "dialogsType", true));
                            dk3Var.H2 = new in1(this, z, i, str9);
                            b = 0;
                            v0(dk3Var, false, true);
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
                                nwd nwdVar = new nwd();
                                nwdVar.bot_id = longValue;
                                nwdVar.scope = (String) hashMap.get("scope");
                                nwdVar.public_key = (String) hashMap.get("public_key");
                                iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(nwdVar, new f16(this, iArr2, i, y06Var2, nwdVar, str33, str34, str35, (byte) 1));
                            } else if (str15 != null) {
                                z6e z6eVar = new z6e();
                                z6eVar.path = str15;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(z6eVar, new RequestDelegate(this) { // from class: z26
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, bvb bvbVar) {
                                        switch (b) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                pm.h3(new vt5(this.b, y06Var2, tLObject, (byte) 9));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                pm.h3(new x95((Object) this.b, (Object) y06Var2, (Object) tLObject, (Object) bvbVar, (byte) 8));
                                                break;
                                        }
                                    }
                                });
                            } else if (str14 != null) {
                                j7e j7eVar = new j7e();
                                j7eVar.lang_code = str14;
                                j7eVar.lang_pack = "android";
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.S);
                                final char c8 = c2 == true ? 1 : 0;
                                iArr2[0] = connectionsManager.sendRequest(j7eVar, new RequestDelegate(this) { // from class: z26
                                    public final /* synthetic */ LaunchActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // org.telegram.tgnet.RequestDelegate
                                    public final void run(TLObject tLObject, bvb bvbVar) {
                                        switch (c8) {
                                            case 0:
                                                String str36 = LaunchActivity.I1;
                                                pm.h3(new vt5(this.b, y06Var2, tLObject, (byte) 9));
                                                break;
                                            default:
                                                String str37 = LaunchActivity.I1;
                                                pm.h3(new x95((Object) this.b, (Object) y06Var2, (Object) tLObject, (Object) bvbVar, (byte) 8));
                                                break;
                                        }
                                    }
                                });
                            } else if (qbdVar != null) {
                                if (TextUtils.isEmpty(qbdVar.slug)) {
                                    try {
                                        nbd nbdVar = qbdVar.settings;
                                        int i9 = nbdVar.third_background_color;
                                        pm.h3(new y06(this, new oxe(i9 != 0 ? new b5g(nbdVar.background_color, nbdVar.second_background_color, i9, nbdVar.fourth_background_color, "c") : new b5g(nbdVar.background_color, nbdVar.second_background_color, pm.u1(nbdVar.rotation, false), "c"), null, true), (byte) 7));
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                }
                                ixd ixdVar = new ixd();
                                q6c q6cVar = new q6c();
                                q6cVar.slug = qbdVar.slug;
                                ixdVar.wallpaper = q6cVar;
                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(ixdVar, new y95(this, y06Var2, qbdVar, (byte) 3));
                            } else {
                                if (str20 != null) {
                                    y06 y06Var3 = new y06(this, o11Var2, (byte) 8);
                                    exd exdVar = new exd();
                                    exdVar.format = "android";
                                    e6c e6cVar = new e6c();
                                    e6cVar.slug = str20;
                                    exdVar.theme = e6cVar;
                                    bfVar = bfVar4;
                                    iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(exdVar, new y95(this, bfVar, y06Var2, (byte) 4));
                                    i7 = i;
                                    y06Var = y06Var3;
                                } else {
                                    bfVar = bfVar4;
                                    if (l == null || (num == null && !z5)) {
                                        iArr = iArr2;
                                        i7 = i;
                                        if (str30 != null) {
                                            byd bydVar = new byd();
                                            bydVar.slug = str30;
                                            ConnectionsManager.getInstance(this.S).sendRequest(bydVar, new o26(this, c == true ? 1 : 0));
                                        }
                                    } else {
                                        if (l2 != null) {
                                            jlb O0 = rd7.w1(i).O0(l);
                                            if (O0 != null) {
                                                iArr2[0] = A0(i, y06Var2, num, num2, l2, num3, null, O0, null, null, 0, -1);
                                            } else {
                                                w2e w2eVar = new w2e();
                                                iyb iybVar = new iyb();
                                                iybVar.channel_id = l.longValue();
                                                w2eVar.id.add(iybVar);
                                                iArr2[0] = ConnectionsManager.getInstance(this.S).sendRequest(w2eVar, new f16(this, iArr2, i, y06Var2, num, num2, l2, num3, (byte) 2));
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
                                            jlb O02 = rd7.w1(this.S).O0(l);
                                            if (O02 != null && lc2.R(O02) && z5) {
                                                x0(Long.valueOf(-l.longValue()), y06Var2, o11Var2, null);
                                            } else if (O02 == null || !O02.forum) {
                                                org.telegram.ui.ActionBar.e eVar3 = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) b50.g(1, arrayList) : null;
                                                if (eVar3 == null || rd7.w1(i).C(bundle, eVar3, null, null)) {
                                                    iArr = iArr2;
                                                    i7 = i;
                                                    pm.h3(new z16(this, bundle, l, iArr2, y06Var2, z5, o11Var2, l2, num, num3, bArr, eVar3, i));
                                                }
                                            } else {
                                                m0(-l.longValue(), num, null, num3, bArr, new m16(y06Var2, (byte) 2), 0, -1);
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
                        bfVar = bfVar4;
                    } else if (i2 == 0) {
                        r7e r7eVar = new r7e();
                        r7eVar.hash = str2;
                        iArr2[0] = ConnectionsManager.getInstance(i).sendRequest(r7eVar, new gv0(this, i, bfVar4, y06Var2, str2), 2);
                        i7 = i;
                        iArr = iArr2;
                        bfVar = bfVar4;
                        b = 0;
                    } else {
                        if (i2 == 1) {
                            zce zceVar = new zce();
                            zceVar.hash = str2;
                            y06Var = null;
                            ConnectionsManager.getInstance(i).sendRequestTyped(zceVar, null, new co1((Object) this, (Object) y06Var2, i, (byte) (c3 == true ? 1 : 0)), 2);
                        } else {
                            y06Var = null;
                        }
                        i7 = i;
                        iArr = iArr2;
                        bfVar = bfVar4;
                        b = 0;
                    }
                    if (iArr[b] != 0) {
                        bfVar.setOnCancelListener(new ah(i7, iArr, y06Var));
                        try {
                            if (o11Var2 != null) {
                                o11Var2.b = new x65(i7, iArr, y06Var);
                                o11Var2.d();
                            } else {
                                bfVar.r(300L);
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                if (o11Var2 != null) {
                    o11Var2.d();
                }
                yq e2 = rd7.w1(i).e2();
                i7 = i;
                xjf xjfVar = new xjf() { // from class: c36
                    /* JADX WARN: Can't wrap try/catch for region: R(7:59|(4:(11:63|(3:(1:369)|(1:372)|(1:375))|66|(3:68|(2:70|(5:72|(2:74|(2:76|77))(1:81)|78|79|80)(1:82))(1:366)|83)(1:367)|84|(2:86|(2:88|89))(1:365)|(3:91|(1:95)|96)(4:(5:118|(1:(2:358|(2:360|(1:362)(1:363)))(3:122|123|(11:125|(3:127|(1:158)(1:131)|132)(2:159|(1:164)(1:163))|133|(2:148|(2:153|(1:157))(1:152))(1:137)|138|(1:140)|141|(1:143)|144|(1:146)|147)(1:(2:326|(3:348|349|(2:351|352)(1:354))(7:332|(1:334)(1:347)|335|(1:337)(1:346)|338|(2:340|(1:342)(1:344))(1:345)|343))(17:167|(4:169|(2:171|(2:173|(2:175|176)(2:177|178)))|318|178)(3:319|(3:321|(1:323)|324)|325)|(1:317)(1:183)|184|(1:186)|(3:188|(1:190)|(1:192))|193|(1:195)|196|(1:198)|(1:200)|(1:202)|(1:204)(1:316)|(1:206)(1:315)|207|(1:314)(1:210)|(3:214|(1:313)(1:218)|(1:(2:253|(5:288|289|290|291|(8:293|(1:295)(1:308)|(2:297|(1:299))|(1:301)(1:307)|302|(1:304)|305|306)(1:309))(1:(4:282|(1:284)(1:287)|285|286)(2:(1:281)(1:261)|(8:267|(1:269)|270|(1:272)|273|274|275|277)(2:265|266))))(1:252))(12:221|(1:223)|224|(1:231)|232|(1:234)|235|236|(3:238|(3:240|241|242)(1:244)|243)|245|246|(1:248)(1:249)))))))|364|123|(0)(0))(4:107|(1:117)(2:111|(2:113|114)(1:115))|116|114)|98|99|101)|97|98|99|101)|98|99|101)|379|380|381|(7:383|(1:385)|386|387|388|389|(1:391)(1:392))|97) */
                    /* JADX WARN: Code restructure failed: missing block: B:370:0x018b, code lost:
                    
                        if (r3.longValue() > 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:373:0x0195, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:376:0x019f, code lost:
                    
                        if (r3.longValue() < 0) goto L65;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:395:0x0a8e, code lost:
                    
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:396:0x0a8c, code lost:
                    
                        r7 = true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:397:0x0a90, code lost:
                    
                        xc4.g(r0, true);
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x0507  */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x0617  */
                    /* JADX WARN: Type inference failed for: r13v23 */
                    /* JADX WARN: Type inference failed for: r13v24, types: [ave, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r13v25 */
                    @Override // xjf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj) {
                        y06 y06Var4;
                        boolean z12;
                        boolean z13;
                        String str36;
                        final String str37;
                        String str38;
                        o11 o11Var3;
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
                        y06 y06Var5;
                        int i11;
                        String str47;
                        y06 y06Var6;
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
                        h24 v;
                        ArrayList<sh0> arrayList3;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        ?? r13;
                        d41 b0;
                        int i16;
                        final String str52;
                        final String str53;
                        final Long l5 = (Long) obj;
                        String str54 = LaunchActivity.I1;
                        final LaunchActivity launchActivity4 = LaunchActivity.this;
                        ArrayList arrayList4 = launchActivity4.h0;
                        final y06 y06Var7 = y06Var2;
                        Object[] objArr = 0;
                        byte b7 = 1;
                        if (l5 != null && l5.longValue() == Long.MAX_VALUE) {
                            try {
                                y06Var7.run();
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, null, launchActivity4);
                            String M03 = md6.M0(2131754333, null);
                            bf bfVar5 = alertDialog$Builder3.a;
                            bfVar5.V = M03;
                            bfVar5.X = md6.M0(2131754334, null);
                            qm8.z(null, 2131747363, alertDialog$Builder3, null);
                            return;
                        }
                        if (launchActivity4.isFinishing()) {
                            return;
                        }
                        final boolean z20 = z4;
                        if (z20 && l5 != null) {
                            o3b S1 = rd7.w1(launchActivity4.S).S1();
                            long longValue2 = l5.longValue();
                            h16 h16Var = new h16(launchActivity4, y06Var7, l5, objArr == true ? 1 : 0);
                            int i17 = S1.a;
                            nmc x = S1.x(longValue2);
                            if (x != null) {
                                for (int i18 = 0; i18 < x.stories.size(); i18++) {
                                    if ((kdi.a(x.stories.get(i18)) instanceof hfc) && !(x.stories.get(i18) instanceof m0d)) {
                                        h16Var.a(x.stories.get(i18));
                                        return;
                                    }
                                }
                            }
                            long j2 = ((-93321425) + longValue2) << 12;
                            i0d i0dVar = (i0d) S1.E.f(j2);
                            if (i0dVar != null) {
                                h16Var.a(i0dVar);
                                return;
                            }
                            qme qmeVar = new qme();
                            qmeVar.peer = rd7.w1(i17).n1(longValue2);
                            ConnectionsManager.getInstance(i17).sendRequest(qmeVar, new y2b(S1, j2, h16Var, (byte) 0));
                            return;
                        }
                        final int i19 = i4;
                        if (i19 != 0 && l5 != null) {
                            rd7.w1(launchActivity4.S).S1().f0(i19, l5.longValue(), new h16(launchActivity4, y06Var7, l5, b7));
                            return;
                        }
                        final int i20 = i5;
                        if (i20 != 0 && l5 != null) {
                            o3b S12 = rd7.w1(launchActivity4.S).S1();
                            long longValue3 = l5.longValue();
                            lo2 lo2Var = new lo2((Object) launchActivity4, (Object) y06Var7, (Object) l5, i20, (byte) 3);
                            int i21 = S12.a;
                            c3b A = S12.A(longValue3, false);
                            if (A != null) {
                                h3b b8 = A.b(i20);
                                if (b8 != null) {
                                    g0d g0dVar = new g0d();
                                    g0dVar.album_id = b8.a;
                                    g0dVar.title = b8.b;
                                    g0dVar.icon_photo = b8.c;
                                    g0dVar.icon_video = b8.d;
                                    lo2Var.a(g0dVar);
                                    return;
                                }
                                if (A.f) {
                                    lo2Var.a(null);
                                    return;
                                }
                            }
                            nme nmeVar = new nme();
                            nmeVar.peer = rd7.w1(i21).n1(longValue3);
                            ConnectionsManager.getInstance(i21).sendRequest(nmeVar, new s12(i20, lo2Var));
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
                                final qbd qbdVar2 = qbdVar;
                                final String str75 = str18;
                                final String str76 = str19;
                                final String str77 = str20;
                                boolean z23 = i2;
                                final int i23 = i3;
                                final String str78 = str23;
                                final String str79 = str24;
                                final String str80 = str25;
                                final o11 o11Var4 = o11Var2;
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
                                    o11Var3 = o11Var4;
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
                                    y06Var5 = y06Var7;
                                } else {
                                    final w8d b22 = rd7.w1(i22).b2(l5);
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
                                        y06Var5 = y06Var7;
                                    } else {
                                        if (b22.bot) {
                                            if (b22.bot_attach_menu) {
                                                ut6 e0 = ut6.e0(i22);
                                                str52 = str60;
                                                str53 = str61;
                                                if (!e0.m(b22.id)) {
                                                    m9e m9eVar = new m9e();
                                                    rd7 w1 = rd7.w1(i22);
                                                    m9eVar.bot = w1.u1(w1.b2(l5));
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i22);
                                                    final int i25 = z23 ? 1 : 0;
                                                    connectionsManager2.sendRequest(m9eVar, new RequestDelegate() { // from class: i16
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, final bvb bvbVar) {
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
                                                            final qbd qbdVar3 = qbdVar2;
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
                                                            final o11 o11Var5 = o11Var4;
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
                                                            final w8d w8dVar = b22;
                                                            final y06 y06Var8 = y06Var7;
                                                            final int i31 = z34 ? 1 : 0;
                                                            pm.h3(new Runnable() { // from class: u16
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    o11 o11Var6;
                                                                    w8d w8dVar2;
                                                                    final String str118;
                                                                    final boolean z44;
                                                                    final int i32;
                                                                    final int i33;
                                                                    String str119 = LaunchActivity.I1;
                                                                    final LaunchActivity launchActivity6 = LaunchActivity.this;
                                                                    bvb bvbVar2 = bvbVar;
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
                                                                    final qbd qbdVar4 = qbdVar3;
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
                                                                    final o11 o11Var7 = o11Var5;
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
                                                                    if (bvbVar2 != null) {
                                                                        final boolean z56 = z36;
                                                                        final String str147 = str112;
                                                                        final String str148 = str113;
                                                                        final Integer num14 = num11;
                                                                        final byte[] bArr5 = bArr4;
                                                                        final int i39 = z47 ? 1 : 0;
                                                                        pm.h3(new Runnable() { // from class: a26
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
                                                                                qbd qbdVar5 = qbdVar4;
                                                                                String str167 = str137;
                                                                                String str168 = str138;
                                                                                String str169 = str139;
                                                                                String str170 = str140;
                                                                                boolean z58 = z46;
                                                                                String str171 = str141;
                                                                                boolean z59 = i39;
                                                                                launchActivity7.C0(i40, str150, str151, str152, str153, str154, str155, str156, str157, str158, str159, str160, str161, z57, num15, l13, l14, num16, str162, hashMap5, str163, str164, str165, str166, qbdVar5, str167, str168, str169, str170, z58, str171, z59 ? 1 : 0, i35, str142, str143, str144, null, null, o11Var7, z48, i36, z56, i37, i38, str147, str148, z49, str145, z50, z51, z52, z53, z54, str146, num14, z55, bArr5);
                                                                            }
                                                                        });
                                                                        return;
                                                                    }
                                                                    TLObject tLObject2 = tLObject;
                                                                    if (tLObject2 instanceof lfb) {
                                                                        final efb efbVar = ((lfb) tLObject2).bot;
                                                                        boolean z57 = efbVar != null && (efbVar.show_in_side_menu || efbVar.show_in_attach_menu);
                                                                        boolean z58 = efbVar.inactive;
                                                                        final boolean z59 = z57;
                                                                        final Long l13 = l10;
                                                                        final String str149 = str116;
                                                                        final String str150 = str117;
                                                                        final w8d w8dVar3 = w8dVar;
                                                                        final y06 y06Var9 = y06Var8;
                                                                        if ((z58 || efbVar.side_menu_disclaimer_needed) && z59) {
                                                                            final int i40 = z47 ? 1 : 0;
                                                                            mlf.f(launchActivity6, new xjf() { // from class: b26
                                                                                @Override // xjf
                                                                                public final void a(Object obj2) {
                                                                                    String str151 = LaunchActivity.I1;
                                                                                    efb efbVar2 = efbVar;
                                                                                    efbVar2.inactive = false;
                                                                                    efbVar2.request_write_access = false;
                                                                                    xfe xfeVar = new xfe();
                                                                                    int i41 = i34;
                                                                                    rd7 w12 = rd7.w1(i41);
                                                                                    xfeVar.bot = w12.u1(w12.b2(l13));
                                                                                    xfeVar.enabled = true;
                                                                                    xfeVar.write_allowed = true;
                                                                                    ConnectionsManager.getInstance(i41).sendRequest(xfeVar, new gx0(i41, (byte) 1), 66);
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
                                                                                    qbd qbdVar5 = qbdVar4;
                                                                                    String str169 = str137;
                                                                                    String str170 = str138;
                                                                                    String str171 = str139;
                                                                                    String str172 = str140;
                                                                                    boolean z61 = z46;
                                                                                    String str173 = str141;
                                                                                    boolean z62 = i40;
                                                                                    launchActivity7.y0(i41, str152, str153, str154, str155, str156, str157, str158, str159, str160, str161, str162, str163, z60, num15, l14, l15, num16, str164, hashMap5, str165, str166, str167, str168, qbdVar5, str169, str170, str171, str172, z61, str173, z62 ? 1 : 0, i35, str142, str143, str144, str149, str150, o11Var7, z48, i36, i37, i38, z49, str145, w8dVar3, y06Var9, z59, true, z50, z51, z52, z53, z54, str146, z55);
                                                                                }
                                                                            }, o11Var7 != null ? new rw5(o11Var7, (byte) 3) : null);
                                                                            return;
                                                                        }
                                                                        if (efbVar.request_write_access) {
                                                                            o11Var6 = o11Var7;
                                                                            w8dVar2 = w8dVar3;
                                                                            str118 = str145;
                                                                            z44 = z49;
                                                                            i32 = i38;
                                                                            i33 = i37;
                                                                        } else {
                                                                            if (!z48) {
                                                                                launchActivity6.y0(i34, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, z45, num12, l11, l12, num13, str132, hashMap4, str133, str134, str135, str136, qbdVar4, str137, str138, str139, str140, z46, str141, z47 ? 1 : 0, i35, str142, str143, str144, str149, str150, o11Var7, z48, i36, i37, i38, z49, str145, w8dVar3, y06Var9, false, false, z50, z51, z52, z53, z54, str146, z55);
                                                                                return;
                                                                            }
                                                                            o11Var6 = o11Var7;
                                                                            w8dVar2 = w8dVar3;
                                                                            str118 = str145;
                                                                            z44 = z49;
                                                                            i32 = i38;
                                                                            i33 = i37;
                                                                        }
                                                                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                                                        e R = LaunchActivity.R();
                                                                        final w8d w8dVar4 = w8dVar2;
                                                                        final o11 o11Var8 = o11Var6;
                                                                        final int i41 = z47 ? 1 : 0;
                                                                        sk.n(R, atomicBoolean, w8dVar4, new Runnable() { // from class: c26
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                String str151 = LaunchActivity.I1;
                                                                                LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                                int i42 = launchActivity7.S;
                                                                                Long l14 = l13;
                                                                                xai.c(i42, l14.longValue());
                                                                                efb efbVar2 = efbVar;
                                                                                efbVar2.inactive = false;
                                                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                                efbVar2.request_write_access = !atomicBoolean2.get();
                                                                                xfe xfeVar = new xfe();
                                                                                int i43 = i34;
                                                                                rd7 w12 = rd7.w1(i43);
                                                                                xfeVar.bot = w12.u1(w12.b2(l14));
                                                                                xfeVar.write_allowed = atomicBoolean2.get();
                                                                                ConnectionsManager.getInstance(i43).sendRequest(xfeVar, new gx0(i43, (byte) 2), 66);
                                                                                launchActivity7.y0(i43, str120, str121, str122, str123, str124, str125, str126, str127, str128, str129, str130, str131, z45, num12, l11, l12, num13, str132, hashMap4, str133, str134, str135, str136, qbdVar4, str137, str138, str139, str140, z46, str141, i41 ? 1 : 0, i35, str142, str143, str144, str149, str150, o11Var8, z48, i36, i33, i32, z44, str118, w8dVar4, y06Var9, false, false, z50, z51, z52, z53, z54, str146, z55);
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
                                            launchActivity4.y0(i22, str55, str52, str53, str62, str63, str64, str65, str66, str67, str68, str69, str70, z22, num6, l6, l7, num7, str56, hashMap2, str71, str72, str73, str74, qbdVar2, str75, str76, str77, str57, z21, str58, z23 ? 1 : 0, i23, str78, str79, str80, str59, str85, o11Var4, z24, i19, i20, i24, z25, str83, b22, y06Var7, false, false, z26, z27, z28, z29, z30, str84, z31);
                                            return;
                                        }
                                        str36 = str61;
                                        str38 = str70;
                                        launchActivity = launchActivity4;
                                        y06Var5 = y06Var7;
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
                                    o11Var3 = o11Var4;
                                }
                                final String str86 = str38;
                                if (z25) {
                                    i11 = i10;
                                    str47 = str42;
                                    if (lc2.R(rd7.w1(i10).O0(Long.valueOf(-l5.longValue())))) {
                                        launchActivity.x0(l5, y06Var5, o11Var3, null);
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
                                                y06Var6 = y06Var5;
                                                final y06 y06Var8 = y06Var6;
                                                if (str87 == null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putBoolean("onlySelect", true);
                                                    bundle2.putBoolean("cantSendToChannels", true);
                                                    bundle2.putInt("dialogsType", 1);
                                                    bundle2.putString("selectAlertString", md6.M0(2131745147, null));
                                                    bundle2.putString("selectAlertStringGroup", md6.M0(2131745148, null));
                                                    dk3 dk3Var2 = new dk3(bundle2);
                                                    dk3Var2.H2 = new j16(launchActivity2, str87, i12, rd7.w1(i12).b2(l5));
                                                    if (pm.S1()) {
                                                        z18 = !launchActivity2.t0.getFragmentStack().isEmpty() && (launchActivity2.t0.getFragmentStack().get(launchActivity2.t0.getFragmentStack().size() + (-1)) instanceof dl6);
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                        z18 = launchActivity2.s0.getFragmentStack().size() > 1 && (launchActivity2.s0.getFragmentStack().get(launchActivity2.s0.getFragmentStack().size() - 1) instanceof dl6);
                                                    }
                                                    ((ActionBarLayout) launchActivity2.O()).U(dk3Var2, z18, z17);
                                                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                                                        SecretMediaViewer.d().c(false, false);
                                                    } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                                                        PhotoViewer.s0().A(false, true);
                                                    } else if (l.F() && l.u().Z) {
                                                        l.u().l(false, true);
                                                    }
                                                    e9b.w();
                                                    vb5 vb5Var = vb5.r5;
                                                    if (vb5Var != null) {
                                                        vb5Var.dismiss();
                                                    }
                                                    vq9 vq9Var = vq9.T0;
                                                    if (vq9Var != null) {
                                                        vq9Var.dismiss();
                                                    }
                                                    if (pm.S1()) {
                                                        launchActivity2.s0.W(true, true);
                                                        launchActivity2.u0.W(true, true);
                                                    }
                                                    y06Var4 = y06Var8;
                                                } else if (str39 == null && str45 == null) {
                                                    Bundle bundle3 = new Bundle();
                                                    w8d b23 = rd7.w1(i12).b2(l5);
                                                    final LaunchActivity launchActivity6 = launchActivity2;
                                                    if (l5.longValue() < 0) {
                                                        final int i26 = i12;
                                                        num5 = num4;
                                                        final String str88 = str40;
                                                        final jlb O03 = rd7.w1(i26).O0(Long.valueOf(-l5.longValue()));
                                                        if (z31) {
                                                            final String str89 = str46;
                                                            if (O03.linked_monoforum_id != 0) {
                                                                final String str90 = str41;
                                                                if (rd7.w1(i26).O0(Long.valueOf(O03.linked_monoforum_id)) == null) {
                                                                    x2e x2eVar = new x2e();
                                                                    x2eVar.channel = rd7.k1(O03);
                                                                    ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i26);
                                                                    final String str91 = str44;
                                                                    final String str92 = str47;
                                                                    final o11 o11Var5 = o11Var3;
                                                                    final String str93 = str36;
                                                                    final int i27 = z23 ? 1 : 0;
                                                                    connectionsManager3.sendRequest(x2eVar, new RequestDelegate() { // from class: l16
                                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                                        public final void run(final TLObject tLObject, bvb bvbVar) {
                                                                            String str94 = LaunchActivity.I1;
                                                                            final LaunchActivity launchActivity7 = LaunchActivity.this;
                                                                            final int i28 = i26;
                                                                            final jlb jlbVar2 = O03;
                                                                            final y06 y06Var9 = y06Var8;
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
                                                                            final qbd qbdVar3 = qbdVar2;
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
                                                                            final o11 o11Var6 = o11Var5;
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
                                                                            pm.h3(new Runnable() { // from class: x16
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    String str126 = LaunchActivity.I1;
                                                                                    TLObject tLObject2 = tLObject;
                                                                                    boolean z44 = tLObject2 instanceof uld;
                                                                                    y06 y06Var10 = y06Var9;
                                                                                    if (!z44) {
                                                                                        try {
                                                                                            y06Var10.run();
                                                                                            return;
                                                                                        } catch (Exception e4) {
                                                                                            xc4.g(e4, true);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    uld uldVar = (uld) tLObject2;
                                                                                    int i34 = i28;
                                                                                    rd7.w1(i34).o4(uldVar.users, false);
                                                                                    rd7.w1(i34).h4(uldVar.chats, false);
                                                                                    hg7.c0(i34).s1(uldVar.users, uldVar.chats, false, true);
                                                                                    if (rd7.w1(i34).O0(Long.valueOf(jlbVar2.linked_monoforum_id)) == null) {
                                                                                        try {
                                                                                            y06Var10.run();
                                                                                            return;
                                                                                        } catch (Exception e5) {
                                                                                            xc4.g(e5, true);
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
                                                                                    qbd qbdVar4 = qbdVar3;
                                                                                    String str144 = str112;
                                                                                    String str145 = str113;
                                                                                    String str146 = str114;
                                                                                    String str147 = str115;
                                                                                    boolean z46 = z33;
                                                                                    String str148 = str116;
                                                                                    boolean z47 = i33;
                                                                                    launchActivity8.C0(i34, str127, str128, str129, str130, str131, str132, str133, str134, str135, str136, str137, str138, z45, num12, l10, l11, num13, str139, hashMap4, str140, str141, str142, str143, qbdVar4, str144, str145, str146, str147, z46, str148, z47 ? 1 : 0, i29, str117, str118, str119, str120, str121, o11Var6, z35, i30, z36, i31, i32, str122, str123, z37, str124, z38, z39, z40, z41, z42, str125, num11, z43, bArr4);
                                                                                }
                                                                            });
                                                                        }
                                                                    });
                                                                    return;
                                                                }
                                                                l4 = l5;
                                                                y06Var4 = y06Var8;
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
                                                        y06Var4 = y06Var8;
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
                                                        y06Var4 = y06Var8;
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
                                                    e eVar4 = (arrayList4.isEmpty() || str50 != null) ? null : (e) b50.g(1, arrayList4);
                                                    if (eVar4 == null || rd7.w1(i15).C(bundle3, eVar4, null, null)) {
                                                        boolean z32 = (eVar4 instanceof ku1) && ((ku1) eVar4).a() == j;
                                                        if (z16 && z32) {
                                                            ArrayList arrayList5 = new ArrayList();
                                                            ArrayList<sh0> arrayList6 = eVar4.sheetsStack;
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
                                                            ArrayList arrayList7 = new ArrayList(xx0.e1);
                                                            int size2 = arrayList7.size();
                                                            int i29 = 0;
                                                            while (i29 < size2) {
                                                                Object obj3 = arrayList7.get(i29);
                                                                i29++;
                                                                xx0 xx0Var = (xx0) obj3;
                                                                if (xx0Var.M == j) {
                                                                    xx0Var.m(true);
                                                                }
                                                            }
                                                            ku1 ku1Var3 = (ku1) eVar4;
                                                            if (ku1Var3.E8 != 0) {
                                                                ku1Var3.getMessagesController().R4(ku1Var3.f, str41);
                                                            } else {
                                                                ku1Var3.j7 = true;
                                                                rd7 messagesController = ku1Var3.getMessagesController();
                                                                w8d w8dVar = ku1Var3.f;
                                                                ku1Var3.D8 = str41;
                                                                messagesController.R4(w8dVar, str41);
                                                                ku1Var3.hd(false);
                                                            }
                                                        } else {
                                                            if (str51 == null || !z32) {
                                                                long j3 = -j;
                                                                jlb O04 = rd7.w1(launchActivity3.S).O0(Long.valueOf(j3));
                                                                if (z29 || i14 > 0) {
                                                                    String str95 = str48;
                                                                    try {
                                                                        y06Var4.run();
                                                                    } catch (Exception e4) {
                                                                        xc4.g(e4, true);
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
                                                                        if (l4.longValue() == yhf.h(launchActivity3.S).e()) {
                                                                            bundle4.putBoolean("my_profile", true);
                                                                        }
                                                                    }
                                                                    e l0 = i14 > 0 ? null : ws0.l0(launchActivity3.S, l4.longValue());
                                                                    hm5 O = launchActivity3.O();
                                                                    if (l0 == null) {
                                                                        l0 = new ProfileActivity(bundle4, null);
                                                                    }
                                                                    ((ActionBarLayout) O).S(l0);
                                                                    return;
                                                                }
                                                                if (O04 == null || !O04.forum) {
                                                                    long j4 = j;
                                                                    Integer num9 = num5;
                                                                    rd7 w12 = rd7.w1(i15);
                                                                    int intValue = num9 == null ? 0 : num9.intValue();
                                                                    wd2 wd2Var = new wd2();
                                                                    wd2Var.h = launchActivity3;
                                                                    wd2Var.b = y06Var4;
                                                                    wd2Var.c = str49;
                                                                    wd2Var.d = eVar4;
                                                                    wd2Var.a = j4;
                                                                    wd2Var.e = num9;
                                                                    wd2Var.f = bundle3;
                                                                    w12.s0(j4, intValue, wd2Var);
                                                                    return;
                                                                }
                                                                Long valueOf = (l3 != null || num5 == null) ? l3 : Long.valueOf(num5.intValue());
                                                                if (valueOf != null && valueOf.longValue() != 0) {
                                                                    launchActivity3.m0(j, num5, null, num8, bArr4, new m16(y06Var4, (byte) 0), 0, -1);
                                                                    return;
                                                                }
                                                                Bundle i30 = s98.i(j3, str48);
                                                                if (str50 != null) {
                                                                    i30.putString("voicechat", str50);
                                                                }
                                                                if (z21) {
                                                                    i30.putBoolean("videochat", true);
                                                                }
                                                                launchActivity3.u0(n6f.O0(launchActivity3, i30));
                                                                try {
                                                                    y06Var4.run();
                                                                    return;
                                                                } catch (Exception e5) {
                                                                    xc4.g(e5, true);
                                                                    return;
                                                                }
                                                            }
                                                            ku1 ku1Var4 = (ku1) eVar4;
                                                            ku1Var4.getClass();
                                                            s5e s5eVar = new s5e();
                                                            s5eVar.username = str51;
                                                            ku1Var4.getConnectionsManager().sendRequest(s5eVar, new gn1(ku1Var4, (byte) 5));
                                                        }
                                                    }
                                                } else {
                                                    int i31 = i12;
                                                    String str96 = str40;
                                                    y06Var4 = y06Var8;
                                                    LaunchActivity launchActivity7 = launchActivity2;
                                                    w8d b24 = rd7.w1(i31).b2(l5);
                                                    if (b24 == null || (b24.bot && b24.bot_nochats)) {
                                                        try {
                                                            if (arrayList4.isEmpty()) {
                                                                return;
                                                            }
                                                            d41.b0((e) arrayList4.get(arrayList4.size() - 1)).t(md6.M0(2131753063, null), null).j();
                                                            return;
                                                        } catch (Exception e6) {
                                                            xc4.g(e6, true);
                                                            return;
                                                        }
                                                    }
                                                    Bundle l8 = vd4.l(2, "onlySelect", "dialogsType", true);
                                                    l8.putBoolean("resetDelegate", false);
                                                    l8.putBoolean("closeFragment", false);
                                                    l8.putBoolean("allowGroups", str39 != null);
                                                    l8.putBoolean("allowChannels", str45 != null);
                                                    String str97 = TextUtils.isEmpty(str39) ? TextUtils.isEmpty(str45) ? null : str45 : str39;
                                                    dk3 dk3Var3 = new dk3(l8);
                                                    dk3Var3.H2 = new k16(launchActivity7, i31, b24, str96, str97, dk3Var3);
                                                    launchActivity7.u0(dk3Var3);
                                                }
                                            } else if (l5.longValue() < 0) {
                                                y06 y06Var9 = y06Var5;
                                                int A0 = launchActivity5.A0(i11, y06Var9, num6, num7, l7, null, null, rd7.w1(i11).O0(Long.valueOf(-l5.longValue())), null, null, 0, -1);
                                                iArr2[0] = A0;
                                                if (A0 != 0) {
                                                    return;
                                                }
                                                z12 = true;
                                                y06Var4 = y06Var9;
                                            }
                                        }
                                        y06Var6 = y06Var5;
                                        launchActivity2 = launchActivity5;
                                        num4 = num6;
                                        l3 = l7;
                                        i12 = i11;
                                        final y06 y06Var82 = y06Var6;
                                        if (str87 == null) {
                                        }
                                    } else {
                                        w8d b25 = rd7.w1(i11).b2(l5);
                                        if (b25 == null || !b25.bot) {
                                            z19 = true;
                                            r13 = 0;
                                            b0 = d41.b0((e) b50.g(1, arrayList4));
                                            i16 = 2131752929;
                                        } else if (b25.bot_attach_menu) {
                                            long longValue5 = l5.longValue();
                                            m9e m9eVar2 = new m9e();
                                            rd7 w13 = rd7.w1(i11);
                                            m9eVar2.bot = w13.u1(w13.b2(l5));
                                            ConnectionsManager.getInstance(i11).sendRequest(m9eVar2, new dt0(launchActivity, i11, str44, str80, b25, str78, longValue5));
                                            z19 = true;
                                            y06Var4 = y06Var5;
                                            z12 = z19;
                                        } else {
                                            z19 = true;
                                            b0 = d41.b0((e) b50.g(1, arrayList4));
                                            i16 = 2131753064;
                                            r13 = 0;
                                        }
                                        dja.u(r13, i16, b0, r13);
                                        y06Var4 = y06Var5;
                                        z12 = z19;
                                    }
                                    y06Var4.run();
                                    return;
                                }
                                w8d b26 = rd7.w1(i11).b2(l5);
                                if (b26 != null && b26.bot) {
                                    rd7.w1(i11).L3(null, b26, str44, 0, o11Var3, z26, z27);
                                }
                                y06Var4 = y06Var5;
                                z12 = true;
                                y06Var4.run();
                                return;
                            }
                            y06Var4.run();
                            return;
                        } catch (Exception e7) {
                            xc4.g(e7, z12);
                            return;
                        }
                        y06Var4 = y06Var7;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof ku1) {
                                ((ku1) R).gc();
                            }
                            Typeface typeface = pm.a;
                            try {
                                Double.parseDouble(str55);
                                z13 = true;
                            } catch (NumberFormatException unused2) {
                                z13 = false;
                            }
                            if (z13) {
                                d41.b0(R).t(md6.M0(2131747717, null), null).j();
                            } else {
                                d41.b0(R).t(md6.M0(2131747670, null), null).j();
                            }
                        }
                        z12 = true;
                    }
                };
                o11Var2 = o11Var2;
                e2.Q(str, str31, xjfVar);
                iArr = iArr2;
                bfVar = bfVar4;
                b = 0;
                y06Var = null;
                if (iArr[b] != 0) {
                }
            }
        }
        i7 = i;
        b = 0;
        iArr = iArr2;
        y06Var = null;
        bfVar = bfVar4;
        if (iArr[b] != 0) {
        }
    }

    public final void D(int i) {
        Q1 = this;
        Set set = p80.a;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (Math.abs(currentTimeMillis - yda.F) >= 86400) {
            yda.F = currentTimeMillis;
            Utilities.f.b(new ze(currentTimeMillis, (Object) sc4.k(4), (byte) 6));
        }
        if (i21.a) {
            int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
            if (Math.abs(currentTimeMillis2 - yda.G) >= 3600) {
                yda.G = currentTimeMillis2;
                Utilities.f.b(new hx0(currentTimeMillis2, (byte) 14));
            }
        }
        if ((Build.VERSION.SDK_INT < 26 || i != 0) && !this.C1) {
            Utilities.e.c(new vv1(this, i, (byte) 2), 2000L);
        }
    }

    public final void E0(int i) {
        this.B0.setInternalNavigationBarColor(i);
        yy0 P = P();
        if (P != null) {
            P.setNavigationBarColor(i);
        }
    }

    public final void F() {
        if (!pm.S1() || this.u0 == null) {
            return;
        }
        Boolean bool = pm.L;
        if (bool != null) {
            if (bool.booleanValue() != (org.telegram.messenger.a.b != null && org.telegram.messenger.a.b.getResources().getBoolean(R.bool.isTablet))) {
                return;
            }
        }
        if (pm.E || (pm.R1() && getResources().getConfiguration().orientation != 2)) {
            this.Q0 = true;
            List<org.telegram.ui.ActionBar.e> fragmentStack = this.u0.getFragmentStack();
            if (!fragmentStack.isEmpty()) {
                while (fragmentStack.size() > 0) {
                    org.telegram.ui.ActionBar.e eVar = fragmentStack.get(0);
                    if (eVar instanceof ku1) {
                        ku1 ku1Var = (ku1) eVar;
                        ku1Var.r5 = true;
                        ku1Var.s5 = true;
                    }
                    eVar.onPause();
                    eVar.onFragmentDestroy();
                    eVar.setParentLayout(null);
                    fragmentStack.remove(eVar);
                    this.s0.b(-1, eVar);
                }
                t28 t28Var = this.C0;
                if (t28Var == null || t28Var.b.getVisibility() != 0) {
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
                if (eVar2 instanceof ku1) {
                    ku1 ku1Var2 = (ku1) eVar2;
                    ku1Var2.r5 = true;
                    ku1Var2.s5 = true;
                }
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                eVar2.setParentLayout(null);
                fragmentStack2.remove(eVar2);
                this.u0.b(-1, eVar2);
            }
            t28 t28Var2 = this.C0;
            if (t28Var2 == null || t28Var2.b.getVisibility() != 0) {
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
        if (pm.S1()) {
            getWindow().setSoftInputMode(16);
            m36 m36Var = new m36(this, this);
            this.v0 = m36Var;
            vr3 vr3Var = this.B0;
            if (indexOfChild != -1) {
                vr3Var.addView(m36Var, indexOfChild, f2i.c(-1.0f, -1));
            } else {
                vr3Var.addView(m36Var, f2i.c(-1.0f, -1));
            }
            w91 w91Var = new w91(this, null);
            this.x0 = w91Var;
            w91Var.setOccupyStatusBar(false);
            this.x0.O(eve.q0());
            this.v0.addView(this.x0, f2i.w(-1, -1));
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
            this.w0.setOnTouchListener(new d7(this, r5));
            this.w0.setOnClickListener(new t20((byte) 9));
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
            vr3 vr3Var2 = this.B0;
            ActionBarLayout actionBarLayout3 = this.s0;
            if (indexOfChild != -1) {
                vr3Var2.addView(actionBarLayout3.getView(), indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                vr3Var2.addView(actionBarLayout3.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        hxh.a(this, yda.t1, false);
    }

    public final void G() {
        ActionBarLayout actionBarLayout;
        if (this.s0 == null || this.o1 || !yhf.h(this.S).o()) {
            return;
        }
        boolean z = lja.n(this.S).a;
        List<org.telegram.ui.ActionBar.e> fragmentStack = this.s0.getFragmentStack();
        boolean z2 = !fragmentStack.isEmpty() && (fragmentStack.get(0) instanceof eja);
        if (!z2 && pm.S1() && (actionBarLayout = this.t0) != null) {
            List<org.telegram.ui.ActionBar.e> fragmentStack2 = actionBarLayout.getFragmentStack();
            z2 = fragmentStack.isEmpty() && !fragmentStack2.isEmpty() && (fragmentStack2.get(0) instanceof eja);
        }
        if (z != z2) {
            if (pm.S1()) {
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
            this.s0.b(-3, z ? new eja(null) : new dl6());
            this.s0.W(true, true);
            if (pm.S1()) {
                this.t0.W(true, true);
                this.u0.W(true, true);
            }
        }
    }

    public final bf G0(AlertDialog$Builder alertDialog$Builder) {
        try {
            bf o = alertDialog$Builder.o();
            o.setCanceledOnTouchOutside(true);
            o.setOnDismissListener(new ch(this, o, (byte) 10));
            this.G0.add(o);
            return o;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public final void H(boolean z, boolean z2, boolean z3) {
        iu1 iu1Var;
        boolean z4;
        ArrayList arrayList = this.h0;
        boolean z5 = true;
        org.telegram.ui.ActionBar.e eVar = !arrayList.isEmpty() ? (org.telegram.ui.ActionBar.e) b50.g(1, arrayList) : null;
        char c = 2;
        if (eVar != null && (eVar.isRemovingFromStack() || eVar.isInPreviewMode())) {
            eVar = arrayList.size() > 1 ? (org.telegram.ui.ActionBar.e) b50.g(2, arrayList) : null;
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
                        ArrayList<sh0> arrayList2 = eVar.sheetsStack;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            sh0 sh0Var = (sh0) b50.g(1, eVar.sheetsStack);
                            if (sh0Var.s()) {
                                z4 = sh0Var.g();
                            }
                        }
                    } else {
                        sh0 lastSheet = actionBarLayout.v().getLastSheet();
                        if (lastSheet.s()) {
                            z4 = lastSheet.g();
                        }
                    }
                }
            } else {
                z4 = im2.h(eve.v0(null, eve.m8, true)) > 0.699999988079071d;
            }
            pm.p3(this, z4);
        }
        if (Build.VERSION.SDK_INT >= 26 && z3 && (!z || eVar == null || !eVar.isInPreviewMode())) {
            int v0 = (eVar == null || !z) ? eve.v0(null, eve.U6, true) : eVar.getNavigationBarColor();
            if (eVar instanceof ku1) {
                ku1 ku1Var = (ku1) eVar;
                if (!ku1Var.Oc || (ku1Var.w.s != 1 && ((iu1Var = ku1Var.Na) == null || !iu1Var.j))) {
                    c = 1;
                }
            } else {
                c = 0;
            }
            if (P() != null && P().L > 0) {
                c = 0;
            }
            if (this.s0.v() != null) {
                h24 v = this.s0.v();
                if (v.sheetsStack != null) {
                    for (int i = 0; i < v.sheetsStack.size(); i++) {
                        sh0 sh0Var2 = v.sheetsStack.get(i);
                        if (sh0Var2.w()) {
                            v0 = sh0Var2.e(v0);
                            c = 0;
                        }
                    }
                }
            }
            Iterator it = xx0.e1.iterator();
            while (it.hasNext()) {
                v0 = ((xx0) it.next()).e(v0);
                c = 0;
            }
            E0(v0);
            if ((c != 0 || pm.B(v0) < 0.721f) && c != 1) {
                z5 = false;
            }
            pm.m3(this, z5);
        }
        if (z2) {
            getWindow().setStatusBarColor(0);
        }
    }

    @Override // xj3
    public final boolean I() {
        ArrayList arrayList = this.Y;
        return (arrayList != null && arrayList.size() == 1) || this.V != null;
    }

    public final void I0(kt4 kt4Var) {
        org.telegram.ui.ActionBar.e eVar;
        ArrayList arrayList = this.i0;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = this.j0;
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = this.h0;
                eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) b50.g(1, arrayList3) : null;
            } else {
                eVar = (org.telegram.ui.ActionBar.e) b50.g(1, arrayList2);
            }
        } else {
            eVar = (org.telegram.ui.ActionBar.e) b50.g(1, arrayList);
        }
        if (d41.a(eVar)) {
            kt4Var.a(d41.b0(eVar)).j();
        }
    }

    public final void J(boolean z) {
        jc2 jc2Var;
        long j;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = false;
        if (sharedInstance == null || (jc2Var = sharedInstance.groupCall) == null) {
            this.p0 = false;
            return;
        }
        boolean z3 = this.p0;
        r2c groupCallPeer = sharedInstance.getGroupCallPeer();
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
            j = yhf.h(this.S).n;
        }
        pwb pwbVar = (pwb) jc2Var.d.f(j);
        boolean z4 = (pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted) ? false : true;
        if (z4 && pwbVar.raise_hand_rating != 0) {
            z2 = true;
        }
        this.p0 = z2;
        if (z || !z3 || z2 || z4 || vb5.r5 != null) {
            return;
        }
        O0(38);
    }

    public final void J0() {
        boolean z;
        byte b;
        boolean z2;
        jd6 jd6Var;
        if (!yhf.h(this.S).o()) {
            return;
        }
        try {
            if (this.K0 || org.telegram.messenger.a.x) {
                return;
            }
            String string = rd7.g1().getString("language_showed2", "");
            final String str = rd7.w1(this.S).y3;
            if (string.equals(str)) {
                if (i21.a) {
                    xc4.b("alert already showed for ".concat(string));
                    return;
                }
                return;
            }
            final jd6[] jd6VarArr = new jd6[2];
            byte b2 = 0;
            String str2 = str.contains("-") ? str.split("-")[0] : str;
            String str3 = "in".equals(str2) ? "id" : "iw".equals(str2) ? "he" : "jw".equals(str2) ? "jv" : null;
            int i = 0;
            while (true) {
                if (i >= md6.D0().J.size()) {
                    b = b2;
                    z2 = true;
                    break;
                }
                try {
                    jd6 jd6Var2 = (jd6) md6.D0().J.get(i);
                    b = b2;
                    z2 = true;
                    z2 = true;
                    try {
                        if (jd6Var2.c.equals("en")) {
                            jd6VarArr[b] = jd6Var2;
                        }
                        if (jd6Var2.c.replace("_", "-").equals(str) || jd6Var2.c.equals(str2) || jd6Var2.c.equals(str3)) {
                            jd6VarArr[1] = jd6Var2;
                        }
                        if (jd6VarArr[b] != null && jd6VarArr[1] != null) {
                            break;
                        }
                        i++;
                        b2 = b;
                    } catch (Exception e) {
                        e = e;
                        z = z2;
                        xc4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    z = z2;
                    xc4.g(e, z);
                    return;
                }
            }
            jd6 jd6Var3 = jd6VarArr[b];
            if (jd6Var3 == null || (jd6Var = jd6VarArr[z2 ? 1 : 0]) == null || jd6Var3 == jd6Var) {
                return;
            }
            if (i21.a) {
                xc4.b("show lang alert for " + jd6VarArr[b].b() + " and " + jd6VarArr[z2 ? 1 : 0].b());
            }
            this.L0 = null;
            this.M0 = null;
            boolean z3 = z2 ? 1 : 0;
            this.K0 = z3;
            l7e l7eVar = new l7e();
            l7eVar.lang_pack = "android";
            l7eVar.lang_code = jd6VarArr[z3 ? 1 : 0].c();
            l7eVar.keys.add("English");
            l7eVar.keys.add("ChooseYourLanguage");
            l7eVar.keys.add("ChooseYourLanguageOther");
            l7eVar.keys.add("ChangeLanguageLater");
            final byte b3 = b;
            ConnectionsManager.getInstance(this.S).sendRequest(l7eVar, new RequestDelegate(this) { // from class: p26
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    int i2 = 0;
                    switch (b3) {
                        case 0:
                            String str4 = LaunchActivity.I1;
                            final HashMap hashMap = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector = (Vector) tLObject;
                                while (i2 < vector.objects.size()) {
                                    g8c g8cVar = (g8c) vector.objects.get(i2);
                                    hashMap.put(g8cVar.key, g8cVar.value);
                                    i2++;
                                }
                            }
                            final byte b4 = 0;
                            final LaunchActivity launchActivity = this.b;
                            final jd6[] jd6VarArr2 = jd6VarArr;
                            final String str5 = str;
                            pm.h3(new Runnable() { // from class: o16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    String str6 = str5;
                                    jd6[] jd6VarArr3 = jd6VarArr2;
                                    HashMap hashMap2 = hashMap;
                                    LaunchActivity launchActivity2 = launchActivity;
                                    switch (b5) {
                                        case 0:
                                            String str7 = LaunchActivity.I1;
                                            launchActivity2.L0 = hashMap2;
                                            if (launchActivity2.M0 != null) {
                                                launchActivity2.K0(jd6VarArr3[1], jd6VarArr3[0], str6);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity2.M0 = hashMap2;
                                            if (launchActivity2.L0 != null) {
                                                launchActivity2.K0(jd6VarArr3[1], jd6VarArr3[0], str6);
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
                                    g8c g8cVar2 = (g8c) vector2.objects.get(i2);
                                    hashMap2.put(g8cVar2.key, g8cVar2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 1;
                            final LaunchActivity launchActivity2 = this.b;
                            final jd6[] jd6VarArr3 = jd6VarArr;
                            final String str7 = str;
                            pm.h3(new Runnable() { // from class: o16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    jd6[] jd6VarArr32 = jd6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(jd6VarArr32[1], jd6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(jd6VarArr32[1], jd6VarArr32[0], str62);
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
            l7e l7eVar2 = new l7e();
            l7eVar2.lang_pack = "android";
            l7eVar2.lang_code = jd6VarArr[b3].c();
            l7eVar2.keys.add("English");
            l7eVar2.keys.add("ChooseYourLanguage");
            l7eVar2.keys.add("ChooseYourLanguageOther");
            l7eVar2.keys.add("ChangeLanguageLater");
            final byte b4 = 1;
            ConnectionsManager.getInstance(this.S).sendRequest(l7eVar2, new RequestDelegate(this) { // from class: p26
                public final /* synthetic */ LaunchActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    int i2 = 0;
                    switch (b4) {
                        case 0:
                            String str4 = LaunchActivity.I1;
                            final HashMap hashMap = new HashMap();
                            if (tLObject instanceof Vector) {
                                Vector vector = (Vector) tLObject;
                                while (i2 < vector.objects.size()) {
                                    g8c g8cVar = (g8c) vector.objects.get(i2);
                                    hashMap.put(g8cVar.key, g8cVar.value);
                                    i2++;
                                }
                            }
                            final byte b42 = 0;
                            final LaunchActivity launchActivity = this.b;
                            final jd6[] jd6VarArr2 = jd6VarArr;
                            final String str5 = str;
                            pm.h3(new Runnable() { // from class: o16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b42;
                                    String str62 = str5;
                                    jd6[] jd6VarArr32 = jd6VarArr2;
                                    HashMap hashMap22 = hashMap;
                                    LaunchActivity launchActivity22 = launchActivity;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(jd6VarArr32[1], jd6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(jd6VarArr32[1], jd6VarArr32[0], str62);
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
                                    g8c g8cVar2 = (g8c) vector2.objects.get(i2);
                                    hashMap2.put(g8cVar2.key, g8cVar2.value);
                                    i2++;
                                }
                            }
                            final byte b5 = 1;
                            final LaunchActivity launchActivity2 = this.b;
                            final jd6[] jd6VarArr3 = jd6VarArr;
                            final String str7 = str;
                            pm.h3(new Runnable() { // from class: o16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    String str62 = str7;
                                    jd6[] jd6VarArr32 = jd6VarArr3;
                                    HashMap hashMap22 = hashMap2;
                                    LaunchActivity launchActivity22 = launchActivity2;
                                    switch (b52) {
                                        case 0:
                                            String str72 = LaunchActivity.I1;
                                            launchActivity22.L0 = hashMap22;
                                            if (launchActivity22.M0 != null) {
                                                launchActivity22.K0(jd6VarArr32[1], jd6VarArr32[0], str62);
                                                break;
                                            }
                                            break;
                                        default:
                                            String str8 = LaunchActivity.I1;
                                            launchActivity22.M0 = hashMap22;
                                            if (launchActivity22.L0 != null) {
                                                launchActivity22.K0(jd6VarArr32[1], jd6VarArr32[0], str62);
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
        if (pm.S1()) {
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
    public final void K0(jd6 jd6Var, jd6 jd6Var2, String str) {
        boolean z;
        boolean z2;
        int i;
        jd6 jd6Var3;
        jd6 jd6Var4;
        int i2;
        boolean z3 = true;
        try {
            this.K0 = false;
            jd6 jd6Var5 = jd6Var;
            if (!jd6Var5.j) {
                try {
                    if (!md6.D0().B.h()) {
                        z2 = false;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = U(2131752031, "ChooseYourLanguage", this.L0);
                        bfVar.W = U(2131752031, "ChooseYourLanguage", this.M0);
                        LinearLayout linearLayout = new LinearLayout(this);
                        linearLayout.setOrientation(1);
                        m06[] m06VarArr = new m06[2];
                        String U = U(2131751050, "English", this.L0);
                        if (z2) {
                            jd6Var3 = jd6Var2;
                            jd6Var4 = jd6Var5;
                        } else {
                            jd6Var4 = jd6Var2;
                            jd6Var3 = jd6Var5;
                        }
                        jd6[] jd6VarArr = {jd6Var3, jd6Var4};
                        if (!z2) {
                            jd6Var5 = jd6Var2;
                        }
                        jd6[] jd6VarArr2 = {jd6Var5};
                        i2 = 0;
                        for (i = 2; i2 < i; i = 2) {
                            m06 m06Var = new m06(this);
                            m06VarArr[i2] = m06Var;
                            jd6 jd6Var6 = jd6VarArr[i2];
                            String str2 = jd6Var6 == jd6Var2 ? U : null;
                            m06Var.b.setText(str2 != null ? str2 : jd6Var6.a);
                            m06Var.c.setText(jd6Var6.b);
                            m06Var.e = jd6Var6;
                            m06Var.d = z3;
                            m06VarArr[i2].setTag(Integer.valueOf(i2));
                            m06 m06Var2 = m06VarArr[i2];
                            int i3 = eve.C5;
                            fwe.R(m06Var2, eve.d0(eve.v0(null, i3, false), 2, -1), null, fwe.M(i3), null);
                            m06VarArr[i2].a.a(i2 == 0, false);
                            linearLayout.addView(m06VarArr[i2], f2i.o(-1, 50));
                            m06VarArr[i2].setOnClickListener(new iv5(jd6VarArr2, m06VarArr, (byte) 4));
                            i2++;
                            z3 = true;
                        }
                        m06 m06Var3 = new m06(this);
                        String U2 = U(2131752030, "ChooseYourLanguageOther", this.L0);
                        String U3 = U(2131752030, "ChooseYourLanguageOther", this.M0);
                        m06Var3.b.setText(U2);
                        m06Var3.c.setText(U3);
                        m06Var3.a.a(false, false);
                        m06Var3.e = null;
                        m06Var3.d = false;
                        int i4 = eve.C5;
                        km9 d0 = eve.d0(eve.v0(null, i4, false), 2, -1);
                        bwe M = fwe.M(i4);
                        m06Var3.setBackground(d0);
                        fwe.j(m06Var3, d0, null, M, null);
                        m06Var3.setOnClickListener(new gz4(this, (byte) 22));
                        linearLayout.addView(m06Var3, f2i.o(-1, 50));
                        alertDialog$Builder.n(linearLayout);
                        alertDialog$Builder.g(md6.M0(2131747363, null), new ju3(this, jd6VarArr2, (byte) 17));
                        this.J0 = G0(alertDialog$Builder);
                        rd7.g1().edit().putString("language_showed2", str).commit();
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    xc4.g(e, z);
                    return;
                }
            }
            z2 = true;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = U(2131752031, "ChooseYourLanguage", this.L0);
            bfVar2.W = U(2131752031, "ChooseYourLanguage", this.M0);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            m06[] m06VarArr2 = new m06[2];
            String U4 = U(2131751050, "English", this.L0);
            if (z2) {
            }
            jd6[] jd6VarArr3 = {jd6Var3, jd6Var4};
            if (!z2) {
            }
            jd6[] jd6VarArr22 = {jd6Var5};
            i2 = 0;
            while (i2 < i) {
            }
            m06 m06Var32 = new m06(this);
            String U22 = U(2131752030, "ChooseYourLanguageOther", this.L0);
            String U32 = U(2131752030, "ChooseYourLanguageOther", this.M0);
            m06Var32.b.setText(U22);
            m06Var32.c.setText(U32);
            m06Var32.a.a(false, false);
            m06Var32.e = null;
            m06Var32.d = false;
            int i42 = eve.C5;
            km9 d02 = eve.d0(eve.v0(null, i42, false), 2, -1);
            bwe M2 = fwe.M(i42);
            m06Var32.setBackground(d02);
            fwe.j(m06Var32, d02, null, M2, null);
            m06Var32.setOnClickListener(new gz4(this, (byte) 22));
            linearLayout2.addView(m06Var32, f2i.o(-1, 50));
            alertDialog$Builder2.n(linearLayout2);
            alertDialog$Builder2.g(md6.M0(2131747363, null), new ju3(this, jd6VarArr22, (byte) 17));
            this.J0 = G0(alertDialog$Builder2);
            rd7.g1().edit().putString("language_showed2", str).commit();
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    public final void L0(boolean z, boolean z2, int i, int i2, la3 la3Var) {
        if (this.B0 == null || isFinishing()) {
            return;
        }
        if (this.C0 == null) {
            this.C0 = new t28(this);
        }
        yda.v = true;
        int i3 = 0;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        e9b.w();
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null && n57Var.u4()) {
            MediaController.x().l(true, true, false, false);
        }
        this.C0.show();
        s28 s28Var = this.C0.b;
        ArrayList arrayList = this.D0;
        arrayList.isEmpty();
        s28Var.m(z2, i, i2, new y06(this, la3Var, (byte) 6));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            q28 q28Var = (q28) arrayList.get(i4);
            if (z) {
                arrayList.size();
            }
            q28Var.m(z2, i, i2, null);
        }
        yda.A = true;
        jf jfVar = new jf(this, (byte) 4);
        this.C0.b.setDelegate(jfVar);
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((q28) obj).setDelegate(jfVar);
        }
        try {
            is7.o(yhf.w0).d0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Type inference failed for: r13v3, types: [md6] */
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
        w8d b2;
        rd7 w1 = rd7.w1(this.S);
        wu2 r = wu2.r(this.S);
        ArrayList arrayList = new ArrayList(r.i0);
        ArrayList arrayList2 = new ArrayList();
        String str4 = null;
        boolean z = false;
        if (str2 != null) {
            String i = x98.i(str2, false);
            ppb ppbVar = (ppb) r.o0.get(i);
            if (ppbVar == null) {
                ppbVar = (ppb) r.p0.get(i.substring(Math.max(0, i.length() - 7)));
            }
            if (ppbVar != null) {
                w8d b22 = w1.b2(Long.valueOf(ppbVar.user_id));
                if (b22 == null || b22.self) {
                    str3 = null;
                    if (arrayList2.isEmpty() && str3 != null) {
                        lowerCase = str3.trim().toLowerCase();
                        if (!TextUtils.isEmpty(lowerCase)) {
                            ?? r7 = 1;
                            String S0 = md6.D0().S0(lowerCase, true, false);
                            if (lowerCase.equals(S0) || S0.length() == 0) {
                                S0 = null;
                            }
                            String[] strArr = {lowerCase, S0};
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                ppb ppbVar2 = (ppb) arrayList.get(i2);
                                if (ppbVar2 != null && (b2 = w1.b2(Long.valueOf(ppbVar2.user_id))) != null && !b2.self) {
                                    char c = 3;
                                    String[] strArr2 = new String[3];
                                    strArr2[z ? 1 : 0] = wu2.m(z ? 1 : 0, b2.first_name, b2.last_name).toLowerCase();
                                    String S02 = md6.D0().S0(strArr2[z ? 1 : 0], r7, z);
                                    strArr2[r7] = S02;
                                    if (strArr2[z ? 1 : 0].equals(S02)) {
                                        strArr2[r7] = str4;
                                    }
                                    if (hif.B(b2)) {
                                        strArr2[2] = md6.M0(2131745795, str4).toLowerCase();
                                    } else if (b2.self) {
                                        strArr2[2] = md6.M0(2131745430, str4).toLowerCase();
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
                                                String p = hif.p(b2);
                                                if (i4 == 0 && p != null && p.startsWith(str5)) {
                                                    i4 = 1;
                                                }
                                                if (i4 != 0) {
                                                    arrayList2.add(ppbVar2);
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
                arrayList2.add(ppbVar);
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
        if ((dialog == null || !dialog.isShowing()) && !yda.A) {
            int i = this.S;
            lja n = lja.n(i);
            org.telegram.ui.ActionBar.e T = T();
            if (T == null || T.getParentActivity() == null || (T instanceof eja)) {
                return;
            }
            w8d f = yhf.h(i).f();
            String l = (f == null || TextUtils.isEmpty(f.phone)) ? "" : dja.l(new StringBuilder("+"), f.phone, x98.g());
            byte b = 1;
            if (n.p() && !this.r1) {
                this.r1 = true;
                this.p1 = eja.i0(T);
                return;
            }
            int B = n.B();
            if (B == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131744832, null);
                alertDialog$Builder.a.X = pm.X2(md6.a0(null, null, 2131744833, l));
                alertDialog$Builder.j(md6.M0(2131744834, null), new s26(this, i, b));
                alertDialog$Builder.g(md6.M0(2131744839, null), null);
                showDialog = T.showDialog(alertDialog$Builder.a);
                this.p1 = showDialog;
            } else {
                if (B != 1) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(T.getParentActivity());
                alertDialog$Builder2.a.V = md6.M0(2131744823, null);
                alertDialog$Builder2.a.X = md6.M0(2131744824, null);
                alertDialog$Builder2.j(md6.M0(2131744819, null), new j6(T, (byte) 4));
                alertDialog$Builder2.g(md6.M0(2131744839, null), null);
                showDialog = T.showDialog(alertDialog$Builder2.a);
                this.p1 = showDialog;
            }
            if (showDialog != null) {
                n.M = false;
                n.z().edit().putInt("simb_prompted", n.getConnectionsManager().getCurrentTime()).apply();
                Utilities.d.b(new gja(n, (byte) 12));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i, skd skdVar) {
        Object[] objArr = 0;
        if (this.E0 == null) {
            final qre qreVar = new qre(this);
            fwe.h(eve.X5, null, qreVar);
            LinearLayout linearLayout = new LinearLayout(this);
            final byte b = 1;
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.logo_middle);
            linearLayout.addView(imageView, f2i.t(-2, -2, 3, 0, 28, 0, 0));
            TextView textView = new TextView(this);
            int i2 = eve.A6;
            vd4.x(textView, i2, null, 1, 17.0f);
            textView.setText(md6.M0(2131746315, null));
            linearLayout.addView(textView, f2i.t(-2, -2, 3, 0, 20, 0, 0));
            x76 x76Var = new x76(this, null);
            qreVar.a = x76Var;
            fwe.X(x76Var, i2, null);
            fwe.G(x76Var, eve.D6, null);
            x76Var.setTextSize(1, 15.0f);
            x76Var.setOnLinkPressListener(new nn8(qreVar, b));
            x76Var.setGravity(51);
            x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
            linearLayout.addView(x76Var, f2i.t(-1, -2, 3, 0, 15, 0, 15));
            ScrollView scrollView = new ScrollView(this);
            qreVar.d = scrollView;
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setOverScrollMode(2);
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            qreVar.addView(scrollView, f2i.c(-1.0f, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            qreVar.addView(linearLayout2, f2i.e(-1, -2, 80));
            e61 e61Var = new e61(null, this, true);
            e61Var.e();
            e61Var.setRoundRadius(24);
            e61Var.i(md6.M0(2131751527, null), false, true);
            linearLayout2.addView(e61Var, f2i.m(1.0f, 0, 48, 0, 8, 0));
            final Object[] objArr2 = objArr == true ? 1 : 0;
            e61Var.setOnClickListener(new View.OnClickListener() { // from class: nre
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr2;
                    qre qreVar2 = qreVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = md6.M0(2131743549, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            alertDialog$Builder.j(md6.M0(2131751525, null), new ore(qreVar2, b3));
                            alertDialog$Builder.g(md6.M0(2131753710, null), null);
                            bfVar.X = md6.M0(2131743326, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (qreVar2.c.min_age_confirm == 0) {
                                qreVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = md6.M0(2131743329, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                alertDialog$Builder2.j(md6.M0(2131754259, null), new ore(qreVar2, (byte) 1));
                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                bfVar2.X = md6.a0("TosAgeText", null, 2131743330, md6.G(qreVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            e61 e61Var2 = new e61(null, this, true);
            e61Var2.setRoundRadius(24);
            e61Var2.i(md6.M0(2131754712, null), false, true);
            linearLayout2.addView(e61Var2, f2i.m(1.0f, 0, 48, 8, 0, 0));
            e61Var2.setOnClickListener(new View.OnClickListener() { // from class: nre
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    qre qreVar2 = qreVar;
                    byte b3 = 0;
                    switch (b2) {
                        case 0:
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(view.getContext());
                            String M0 = md6.M0(2131743549, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            alertDialog$Builder.j(md6.M0(2131751525, null), new ore(qreVar2, b3));
                            alertDialog$Builder.g(md6.M0(2131753710, null), null);
                            bfVar.X = md6.M0(2131743326, null);
                            alertDialog$Builder.o();
                            break;
                        default:
                            if (qreVar2.c.min_age_confirm == 0) {
                                qreVar2.a();
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(view.getContext());
                                String M02 = md6.M0(2131743329, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                alertDialog$Builder2.j(md6.M0(2131754259, null), new ore(qreVar2, (byte) 1));
                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                bfVar2.X = md6.a0("TosAgeText", null, 2131743330, md6.G(qreVar2.c.min_age_confirm, "Years", new Object[0]));
                                alertDialog$Builder2.o();
                                break;
                            }
                    }
                }
            });
            View view = new View(this);
            fwe.h(eve.X6, null, view);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
            layoutParams.gravity = 80;
            qreVar.addView(view, layoutParams);
            zu zuVar = new zu((Object) qreVar, (Object) linearLayout2, (Object) layoutParams, (Object) view, (byte) 26);
            WeakHashMap weakHashMap = eqf.a;
            wpf.i(qreVar, zuVar);
            this.E0 = qreVar;
            qreVar.setAlpha(0.0f);
            this.B0.addView(this.E0, f2i.c(-1.0f, -1));
            this.E0.setDelegate(new o53((Object) this, (byte) 24));
        }
        skd skdVar2 = yhf.h(i).d0;
        if (skdVar2 != skdVar && (skdVar2 == null || !skdVar2.id.data.equals(skdVar.id.data))) {
            yhf.h(i).d0 = skdVar;
            yhf.h(i).u(false);
        }
        qre qreVar2 = this.E0;
        if (qreVar2.getVisibility() != 0) {
            qreVar2.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(skdVar.text);
        n57.b(spannableStringBuilder, skdVar.entities, false, false, false, false, 0);
        int M = pm.M(10.0f);
        int M2 = pm.M(4.0f);
        int length = spannableStringBuilder.length() - 2;
        for (int i3 = 0; i3 < length; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n') {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i4) == '-') {
                    int i5 = i3 + 2;
                    if (spannableStringBuilder.charAt(i5) == ' ') {
                        k21 k21Var = new k21(M, M2);
                        spannableStringBuilder.replace(i4, i3 + 3, (CharSequence) "\u0000\u0000");
                        spannableStringBuilder.setSpan(k21Var, i4, i5, 33);
                    }
                }
            }
        }
        qreVar2.a.setText(spannableStringBuilder);
        qreVar2.c = skdVar;
        qreVar2.e = i;
        this.E0.animate().alpha(1.0f).setDuration(150L).setInterpolator(pm.F).setListener(null).start();
    }

    public final hm5 O() {
        ActionBarLayout actionBarLayout = this.s0;
        ArrayList arrayList = this.T;
        return !arrayList.isEmpty() ? (hm5) b50.g(1, arrayList) : actionBarLayout;
    }

    public final void O0(int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || this.h0.isEmpty() || sharedInstance.groupCall == null) {
            return;
        }
        jlb chat = sharedInstance.getChat();
        org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
        if (eVar instanceof dl6) {
            eVar = ((dl6) eVar).u0();
        }
        UndoView undoView = null;
        if (eVar instanceof ku1) {
            ku1 ku1Var = (ku1) eVar;
            if (chat != null && ku1Var.a() == (-chat.id)) {
                chat = null;
            }
            ku1Var.o6();
            undoView = ku1Var.R3;
        } else if (eVar instanceof dk3) {
            undoView = ((dk3) eVar).D3();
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

    public final yy0 P() {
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
        Q0(i, new g65((byte) 21));
    }

    public final org.telegram.ui.ActionBar.e Q() {
        return pj6.N1(this.S, false).getInt("currentViewNum", 0) != 0 ? new pj6() : new qt5();
    }

    public final void Q0(int i, wv4 wv4Var) {
        if (i == yhf.w0 || !yhf.q(i)) {
            return;
        }
        this.o1 = true;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        yhf.w0 = i;
        yhf.h(0).u(false);
        B();
        jq7.e().k(jq7.l4, Integer.valueOf(i));
        if (pm.S1()) {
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
        this.s0.b(-3, (dl6) wv4Var.j(null));
        this.s0.W(true, true);
        if (pm.S1()) {
            this.t0.W(true, true);
            this.u0.W(true, true);
        }
        if (!org.telegram.messenger.a.x) {
            ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        }
        if (yhf.h(i).d0 != null) {
            N0(i, yhf.h(i).d0);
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
                i = 2131742558;
            } else if (connectionState == 5) {
                str = "Updating";
                i = 2131743161;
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
            e16 e16Var = (connectionState == 1 || connectionState == 4) ? new e16(this, (byte) 8) : null;
            ActionBarLayout actionBarLayout = this.s0;
            actionBarLayout.Q0 = str;
            actionBarLayout.R0 = i;
            actionBarLayout.S0 = e16Var;
            for (int i2 = 0; i2 < actionBarLayout.Y0.size(); i2++) {
                ((org.telegram.ui.ActionBar.e) actionBarLayout.Y0.get(i2)).setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, e16Var);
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
    public final boolean W(android.content.Intent r130, boolean r131, boolean r132, boolean r133, o11 r134, boolean r135, boolean r136) {
        /*
            Method dump skipped, instructions count: 17152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.W(android.content.Intent, boolean, boolean, boolean, o11, boolean, boolean):boolean");
    }

    public final void X() {
        ActionMode actionMode = this.o0;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
    }

    public final void Y(int i, w8d w8dVar, String str, o11 o11Var) {
        rd7 w1 = rd7.w1(i);
        o5e o5eVar = new o5e();
        o5eVar.user_id = w1.u1(w8dVar);
        o5eVar.token = str;
        ConnectionsManager.getInstance(i).sendRequestTyped(o5eVar, new mc((byte) 0), new k75(this, o11Var, w1, i, w8dVar));
    }

    @Override // dm5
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
        Boolean bool = pm.L;
        if (bool != null) {
            pm.L = null;
            if (bool.booleanValue() != pm.S1()) {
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
                        if (!(eVar instanceof dl6)) {
                            if (eVar instanceof dk3) {
                                dk3 dk3Var = (dk3) eVar;
                                if (dk3Var.R3() && !dk3Var.N3()) {
                                    j3 = 0;
                                    if (dk3Var.d3 != 0) {
                                        if (!(eVar instanceof ku1)) {
                                            ku1 ku1Var = (ku1) eVar;
                                            if (!ku1Var.f8()) {
                                                arrayList2.add(eVar);
                                                if (j4 == j3) {
                                                    j4 = ku1Var.a();
                                                    j = ku1Var.b();
                                                }
                                            }
                                        }
                                        arrayList.add(eVar);
                                    }
                                }
                            }
                            j3 = 0;
                            if (!(eVar instanceof ku1)) {
                            }
                            arrayList.add(eVar);
                        }
                        arrayList3.add(eVar);
                    }
                    j2 = j4;
                }
                F0();
                this.s0.W(true, true);
                if (pm.S1()) {
                    this.u0.W(true, true);
                    this.t0.W(true, true);
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        Object obj3 = (org.telegram.ui.ActionBar.e) obj2;
                        if (obj3 instanceof dl6) {
                            obj3 = ((dl6) obj3).Q;
                        }
                        if (obj3 instanceof dk3) {
                            dk3 dk3Var2 = (dk3) obj3;
                            if (dk3Var2.R3()) {
                                gg7 gg7Var = dk3Var2.u2;
                                gg7Var.a = j2;
                                gg7Var.b = j;
                                ck3[] ck3VarArr = dk3Var2.i0;
                                if (ck3VarArr != null) {
                                    for (ck3 ck3Var : ck3VarArr) {
                                        if (ck3Var.a() && pm.S1()) {
                                            ck3Var.d.s = gg7Var.a;
                                        }
                                    }
                                    int i3 = rd7.A5;
                                    dk3Var2.Q5(512, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // dm5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (pm.S1() && actionBarLayout == this.t0) {
            this.u0.W(z, z);
            this.s0.W(z, z);
        }
    }

    public final void c0() {
        hm5[] hm5VarArr = {this.s0, this.t0, this.u0};
        for (int i = 0; i < 3; i++) {
            hm5 hm5Var = hm5VarArr[i];
            if (hm5Var instanceof ActionBarLayout) {
                ((ActionBarLayout) hm5Var).C();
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
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String[] strArr;
        char c;
        org.telegram.ui.ActionBar.e eVar;
        vq9 vq9Var;
        vb5 vb5Var;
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
        if (i == jq7.J2) {
            while (true) {
                if (b2 >= 4) {
                    b2 = -1;
                    break;
                } else if (yhf.h(b2 == true ? 1 : 0).o()) {
                    break;
                } else {
                    b2 = (b2 == true ? 1 : 0) + 1;
                }
            }
            qre qreVar = this.E0;
            if (qreVar != null) {
                qreVar.setVisibility(8);
            }
            if (b2 != -1) {
                P0(b2);
                return;
            }
            re9.e0(true);
            K();
            this.s0.Y();
            if (pm.S1()) {
                this.t0.Y();
                this.u0.Y();
            }
            qt5 qt5Var = new qt5();
            qt5Var.R = true;
            u0(qt5Var);
            return;
        }
        if (i == jq7.h3 || i == jq7.i3) {
            G();
            return;
        }
        if (i == jq7.j3) {
            M0();
            return;
        }
        if (i == jq7.t3) {
            Long l = (Long) objArr[0];
            l.getClass();
            x0(l, null, null, objArr.length > 1 ? (nb2) objArr[1] : null);
            return;
        }
        if (i == jq7.t4) {
            if (objArr[0] != this) {
                f0();
                finish();
                return;
            }
            return;
        }
        if (i == jq7.V1) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.g0 != connectionState) {
                if (i21.a) {
                    xc4.b("switch to state " + connectionState);
                }
                this.g0 = connectionState;
                R0();
                return;
            }
            return;
        }
        if (i == jq7.l0 || i == jq7.f5) {
            return;
        }
        byte b3 = 3;
        byte b4 = 2;
        if (i == jq7.O0) {
            Integer num = (Integer) objArr[0];
            if (num.intValue() != 6) {
                if (num.intValue() != 3 || this.H0 == null) {
                    if (num.intValue() == 4) {
                        N0(i2, (skd) objArr[1]);
                        return;
                    }
                    org.telegram.ui.ActionBar.e eVar2 = !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) b50.g(1, this.h0) : null;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                    if (eVar2 != null) {
                        HashMap hashMap = new HashMap();
                        int i4 = eve.F5;
                        hashMap.put("info1", Integer.valueOf(eVar2.getThemedColor(i4)));
                        hashMap.put("info2", Integer.valueOf(eVar2.getThemedColor(i4)));
                        alertDialog$Builder.l(R.raw.not_available, 52, eVar2.getThemedColor(i4), hashMap);
                        alertDialog$Builder.m(i4, eVar2.getResourceProvider());
                        alertDialog$Builder.a.a0 = true;
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        alertDialog$Builder.g(md6.M0(2131747932, null), new s26(this, i2, b2));
                    }
                    if (num.intValue() == 5) {
                        alertDialog$Builder.a.X = md6.M0(2131747661, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                    } else if (num.intValue() == 0) {
                        alertDialog$Builder.a.X = md6.M0(2131747663, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                    } else if (num.intValue() == 1) {
                        alertDialog$Builder.f(md6.M0(2131747662, null));
                        alertDialog$Builder.j(md6.L0(2131747363), null);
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
                                valueOf.setSpan(new a41(this, (byte) 7), indexOf, indexOf2 - 1, 33);
                            }
                        }
                        alertDialog$Builder.f(valueOf);
                        if (str.startsWith("AUTH_KEY_DROP_")) {
                            alertDialog$Builder.j(md6.L0(2131752532), null);
                            alertDialog$Builder.g(md6.L0(2131748349), new jf(this, b3));
                        } else if (str.startsWith("PREMIUM_")) {
                            alertDialog$Builder.k(md6.L0(2131743582));
                            alertDialog$Builder.j(md6.L0(2131747363), null);
                        } else {
                            alertDialog$Builder.j(md6.L0(2131747363), null);
                        }
                    } else if (num.intValue() == 3) {
                        alertDialog$Builder.k(md6.L0(2131746142));
                        alertDialog$Builder.f(md6.L0(2131743129));
                        alertDialog$Builder.j(md6.L0(2131747363), null);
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
        if (i == jq7.T0) {
            HashMap hashMap2 = (HashMap) objArr[0];
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this);
            alertDialog$Builder2.k(md6.L0(R.string.AppName));
            alertDialog$Builder2.j(md6.L0(2131747363), null);
            alertDialog$Builder2.g(md6.L0(2131744944), new xg((Object) this, (Object) hashMap2, i2, (byte) 7));
            alertDialog$Builder2.f(md6.L0(2131744945));
            if (this.h0.isEmpty()) {
                return;
            }
            ((org.telegram.ui.ActionBar.e) b50.g(1, this.h0)).showDialog(alertDialog$Builder2.a);
            return;
        }
        if (i == jq7.I4) {
            w91 w91Var = this.x0;
            if (w91Var != null) {
                w91Var.O(eve.q0());
                return;
            }
            return;
        }
        if (i == jq7.p0) {
            this.h1.j();
            return;
        }
        if (i == jq7.G4) {
            boolean z5 = this.h0.size() > 1 && (b50.g(1, this.h0) instanceof ProfileActivity);
            z0((!z5 || ((ProfileActivity) b50.g(1, this.h0)).N2()) ? z5 : false);
            return;
        }
        if (i == jq7.H4) {
            J0();
            return;
        }
        if (i == jq7.e1) {
            if (this.h0.isEmpty()) {
                return;
            }
            LaunchActivity launchActivity = N1;
            if (launchActivity == null || launchActivity.P() == null || N1.P().l((hdd) objArr[0]) == null) {
                ((org.telegram.ui.ActionBar.e) b50.g(1, this.h0)).createArticleViewer(false).L(null, (hdd) objArr[0], (String) objArr[1], null);
                return;
            }
            return;
        }
        if (i == jq7.P) {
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
            int i6 = eve.F5;
            alertDialog$Builder3.l(R.raw.permission_request_contacts, 72, eve.t0(i6), null);
            alertDialog$Builder3.m(i6, null);
            alertDialog$Builder3.k(md6.L0(2131743169));
            alertDialog$Builder3.f(md6.L0(2131743170));
            alertDialog$Builder3.j(md6.L0(2131747363), new t26(i2, hashMap3, booleanValue, booleanValue2, (byte) 0));
            alertDialog$Builder3.g(md6.L0(2131752532), new t26(i2, hashMap3, booleanValue, booleanValue2, (byte) 1));
            alertDialog$Builder3.a.A0 = new t26(i2, hashMap3, booleanValue, booleanValue2, (byte) 2);
            bf bfVar = alertDialog$Builder3.a;
            eVar3.showDialog(bfVar);
            bfVar.setCanceledOnTouchOutside(false);
            return;
        }
        if (i == jq7.w4) {
            fwe.b0(null, true);
            c0();
            if (!((Boolean) objArr[0]).booleanValue()) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, eve.t0(eve.m8) | (-16777216)));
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
        if (i != jq7.C4) {
            if (i == jq7.P0) {
                try {
                    ((Status) objArr[0]).d(this, jq7.V1);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            if (i == jq7.a2) {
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
                        Utilities.e.b(new vt5(this, this.V0, file, (byte) 11));
                        return;
                    } else {
                        s0(this.W0, this.U0, this.V0);
                        j0();
                        return;
                    }
                }
                if (str4.equals(str3)) {
                    this.S0 = null;
                    File file2 = new File(org.telegram.messenger.a.h(), tm6.s(new StringBuilder("remote"), this.W0.id, ".attheme"));
                    i1d i1dVar = this.W0;
                    dve j0 = eve.j0(file2, i1dVar.title, i1dVar);
                    if (j0 != null) {
                        if (j0.c != null && !new File(j0.c).exists()) {
                            ixd ixdVar = new ixd();
                            q6c q6cVar = new q6c();
                            q6cVar.slug = j0.e;
                            ixdVar.wallpaper = q6cVar;
                            ConnectionsManager.getInstance(j0.I).sendRequest(ixdVar, new fx3(this, j0, (byte) 15));
                            return;
                        }
                        i1d i1dVar2 = this.W0;
                        dve r = eve.r(file2, i1dVar2.title, i1dVar2, true);
                        if (r != null) {
                            u0(new oxe(r, true, 0, false, false));
                        }
                    }
                    j0();
                    return;
                }
                return;
            }
            if (i == jq7.b2) {
                String str6 = (String) objArr[0];
                if (str6.equals(this.S0) || str6.equals(this.T0)) {
                    j0();
                    return;
                }
                return;
            }
            if (i == jq7.T4) {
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
            if (i == jq7.A4) {
                H(objArr.length > 0 && ((Boolean) objArr[0]).booleanValue(), true, !this.Z0);
                return;
            }
            if (i == jq7.x1) {
                if (objArr.length <= 1 || this.h0.isEmpty()) {
                    return;
                }
                sk.c0(this.S, (bvb) objArr[2], (org.telegram.ui.ActionBar.e) b50.g(1, this.h0), (TLObject) objArr[1], new Object[0]);
                return;
            }
            if (i == jq7.t5) {
                sk.c0(this.S, (bvb) objArr[1], (org.telegram.ui.ActionBar.e) b50.g(1, this.h0), (TLObject) objArr[0], new Object[0]);
                return;
            }
            if (i == jq7.z1) {
                ut6.e0(i2).j2(this, (TLObject) objArr[0], 2, !this.h0.isEmpty() ? (org.telegram.ui.ActionBar.e) b50.g(1, this.h0) : null, false, true);
                return;
            }
            if (i == jq7.Y4) {
                if (this.h0.isEmpty()) {
                    return;
                }
                int intValue = ((Integer) objArr[0]).intValue();
                FrameLayout frameLayout = (!vb5.s5 || (vb5Var = vb5.r5) == null) ? null : vb5Var.c;
                if (vb5.s5 && (vq9Var = vq9.T0) != null) {
                    frameLayout = vq9Var.f;
                }
                FrameLayout frameLayout2 = frameLayout;
                if (frameLayout2 == null) {
                    c = 1;
                    eVar = (org.telegram.ui.ActionBar.e) b50.g(1, this.h0);
                } else {
                    c = 1;
                    eVar = null;
                }
                switch (intValue) {
                    case 0:
                        dsb dsbVar = (dsb) objArr[c];
                        int intValue2 = ((Integer) objArr[2]).intValue();
                        f1b f1bVar = new f1b(this, null, 1, intValue2, dsbVar, null);
                        int i7 = (intValue2 == 6 || intValue2 == 7) ? 3500 : 1500;
                        if (eVar == null) {
                            w31.f(frameLayout2, f1bVar, i7).j();
                            break;
                        } else {
                            w31.g(eVar, f1bVar, i7).j();
                            break;
                        }
                        break;
                    case 1:
                        if (eVar == null) {
                            d41.a0(frameLayout2, null).t((String) objArr[1], null).j();
                            break;
                        } else {
                            d41.b0(eVar).t((String) objArr[1], null).j();
                            break;
                        }
                    case 2:
                        (frameLayout2 != null ? d41.a0(frameLayout2, null) : d41.b0(eVar)).t(md6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742075 : 2131752349), null).j();
                        break;
                    case 3:
                        (frameLayout2 != null ? d41.a0(frameLayout2, null) : d41.b0(eVar)).t(md6.L0(((Long) objArr[c]).longValue() > 0 ? 2131742056 : 2131752210), null).j();
                        break;
                    case 4:
                        if (eVar == null) {
                            d41.a0(frameLayout2, null).u((String) objArr[1], (String) objArr[2], null).j();
                            break;
                        } else {
                            d41.b0(eVar).u((String) objArr[1], (String) objArr[2], eVar.getResourceProvider()).j();
                            break;
                        }
                    case 5:
                        vs vsVar = new vs(this, (p36) objArr[c]);
                        if (eVar == null) {
                            w31.f(frameLayout2, vsVar, 1500).j();
                            break;
                        } else {
                            w31.g(eVar, vsVar, 1500).j();
                            break;
                        }
                    case 6:
                        if (eVar == null) {
                            d41.a0(frameLayout2, null).T((String) objArr[c]).j();
                            break;
                        } else {
                            d41.b0(eVar).T((String) objArr[c]).j();
                            break;
                        }
                }
                return;
            }
            if (i == jq7.x2) {
                J(false);
                return;
            }
            if (i == jq7.r5) {
                if (this.h0.isEmpty()) {
                    return;
                }
                org.telegram.ui.ActionBar.e eVar4 = (org.telegram.ui.ActionBar.e) b50.g(1, this.h0);
                if (eVar4.getParentActivity() != null) {
                    eVar4.showDialog(new u56(((Integer) objArr[0]).intValue(), this.S, null, eVar4.getParentActivity(), eVar4));
                    return;
                }
                return;
            }
            if (i == jq7.o5) {
                rd7.w1(this.S).d4.edit().remove("transcribeButtonPressed").apply();
                return;
            }
            if (i == jq7.w5) {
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
            if (i == jq7.A5) {
                long longValue = ((Long) objArr[0]).longValue();
                if (((Boolean) objArr[1]).booleanValue()) {
                    dp4.q(longValue, this.s0);
                    return;
                }
                return;
            }
            if (i == jq7.V5) {
                if (this.A1 == null) {
                    TLParseException tLParseException = (TLParseException) objArr[0];
                    StringBuilder sb = new StringBuilder();
                    sb.append(tLParseException.getMessage());
                    sb.append("\n\n");
                    sb.append(pm.E0());
                    StringBuilder sb2 = new StringBuilder();
                    StringWriter stringWriter = new StringWriter();
                    tLParseException.printStackTrace(new PrintWriter(stringWriter));
                    sb2.append(pm.E0());
                    sb2.append("\n\n");
                    sb2.append(stringWriter);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(this, null);
                    alertDialog$Builder4.k("TL Error");
                    alertDialog$Builder4.f(sb);
                    alertDialog$Builder4.g(md6.L0(2131751690), new ix4((Object) sb2, (byte) 29));
                    alertDialog$Builder4.j(md6.L0(2131747363), null);
                    alertDialog$Builder4.i(new p16(this, (byte) 1));
                    bf o = alertDialog$Builder4.o();
                    this.A1 = o;
                    o.setCanceledOnTouchOutside(true);
                    return;
                }
                return;
            }
            if (i != jq7.W5) {
                if (i == jq7.Z5) {
                    lr0 lr0Var = (lr0) objArr[0];
                    org.telegram.ui.ActionBar.e R = R();
                    d41 b0 = R instanceof ku1 ? d41.b0(R) : d41.Y();
                    String r2 = pth.r(this.S, lr0Var.a);
                    l7c l7cVar = lr0Var.b;
                    pm.i3(new y06(this, l7cVar instanceof m7c ? b0.H(R.raw.contact_check, pm.X2(md6.Z(2131749016, r2))) : l7cVar instanceof n7c ? b0.H(R.raw.e_hand_2, pm.X2(md6.Z(2131749015, r2))) : l7cVar instanceof o7c ? b0.Q(R.raw.timer_toast, 24, pm.X2(md6.Z(2131749014, r2))) : null, b), 400L);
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
                sb3.append(pm.E0());
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(this, null);
                alertDialog$Builder5.k("Memory Leak Found");
                alertDialog$Builder5.f(sb3);
                alertDialog$Builder5.j(md6.L0(2131747363), null);
                alertDialog$Builder5.i(new p16(this, b4));
                bf o2 = alertDialog$Builder5.o();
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
                dk3.I4 = false;
                r4 = z7;
                c3 = c6;
                dve dveVar = (dve) objArr[c2];
                boolean booleanValue4 = ((Boolean) objArr[r4]).booleanValue();
                int intValue5 = ((Integer) objArr[c3]).intValue();
                Runnable runnable2 = objArr.length > 7 ? (Runnable) objArr[7] : null;
                actionBarLayout = this.s0;
                if (actionBarLayout != null) {
                    actionBarLayout.e(new gm5(dveVar, intValue5, booleanValue4, r4), runnable2);
                    if (pm.S1()) {
                        ActionBarLayout actionBarLayout3 = this.t0;
                        if (actionBarLayout3 != null) {
                            runnable = null;
                            actionBarLayout3.e(new gm5(dveVar, intValue5, booleanValue4, r4), null);
                        } else {
                            runnable = null;
                        }
                        ActionBarLayout actionBarLayout4 = this.u0;
                        if (actionBarLayout4 != null) {
                            actionBarLayout4.e(new gm5(dveVar, intValue5, booleanValue4, r4), runnable);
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
                p39 p39Var = (p39) objArr[5];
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
                    bitmap = pm.C0(getWindow());
                    z3 = bitmap != null;
                } else {
                    z3 = false;
                    bitmap = null;
                }
                if (bitmap == null) {
                    bitmap = pm.M3(this.B0);
                }
                if (bitmap != null && p39Var != null) {
                    uxe.a(bitmap, z3 ? null : this.B0, p39Var);
                }
                View view2 = this.I0;
                if (view2 != null && view2.getBackground() != null) {
                    this.I0.getBackground().setAlpha(jq7.d4);
                }
                this.y0.removeView(this.q0);
                this.q0 = new uxe(this);
                n39 animatedDrawable = p39Var != null ? p39Var.getAnimatedDrawable() : null;
                c5 = 3;
                try {
                    this.y0.addView(this.q0, 1, f2i.c(-1.0f, -1));
                    this.r0.setVisibility(8);
                    if (p39Var != null) {
                        uxe uxeVar = this.q0;
                        ColorFilter colorFilter = animatedDrawable != null ? animatedDrawable.getColorFilter() : null;
                        uxeVar.n = p39Var;
                        uxeVar.r = colorFilter;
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
                        uxe uxeVar2 = this.q0;
                        ex1 ex1Var = uxe.x;
                        float f2 = 0.0f;
                        if (!booleanValue5) {
                            f2 = f;
                            f = 0.0f;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uxeVar2, ex1Var, f2, f);
                        ofFloat.setDuration(450L);
                        ofFloat.setInterpolator(tt3.e);
                        ofFloat.addListener(new k8(this, p39Var, animatedDrawable, (byte) 10));
                        if (this.I0 != null) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new u26(this, b2));
                            ofFloat2.setDuration(ofFloat.getDuration());
                            ofFloat2.start();
                        }
                        pm.i3(new e16(this, (byte) 7), booleanValue5 ? (measuredHeight - iArr[1]) / pm.M(2.25f) : 50L);
                        ofFloat.start();
                        z = z2;
                        c4 = c5;
                    } catch (Throwable th) {
                        th = th;
                        xc4.f(th);
                        try {
                            this.q0.setImageDrawable(null);
                            this.y0.removeView(this.q0);
                            dk3.I4 = false;
                            z = z2;
                            c4 = c5;
                        } catch (Exception e) {
                            xc4.f(e);
                            z = z2;
                            c4 = c5;
                        }
                        c2 = 0;
                        r4 = z;
                        c3 = c4;
                        dve dveVar2 = (dve) objArr[c2];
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
        dve dveVar22 = (dve) objArr[c2];
        boolean booleanValue422 = ((Boolean) objArr[r4]).booleanValue();
        int intValue522 = ((Integer) objArr[c3]).intValue();
        if (objArr.length > 7) {
        }
        actionBarLayout = this.s0;
        if (actionBarLayout != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (((ku1) r0).ma() != false) goto L62;
     */
    @Override // zp2, android.app.Activity, android.view.Window.Callback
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
                        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) b50.g(1, arrayList);
                        if (!(eVar instanceof ku1) || org.telegram.ui.ActionBar.e.hasSheets(eVar) || !((ku1) eVar).ma()) {
                            if (pm.S1()) {
                                ArrayList arrayList2 = this.j0;
                                if (!arrayList2.isEmpty()) {
                                    org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) b50.g(1, arrayList2);
                                    if (eVar2 instanceof ku1) {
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
                xc4.g(e, true);
                return false;
            }
        }
        v9b lastStoryViewer = R.getLastStoryViewer();
        lastStoryViewer.getClass();
        if (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) {
            lastStoryViewer.r(keyEvent);
            return true;
        }
        return true;
    }

    public final boolean e0(boolean z) {
        boolean z2;
        xl4 xl4Var = hxh.a;
        if (xl4Var != null) {
            if (xl4Var.s) {
                if (z) {
                    xl4Var.c(false);
                }
            }
            return false;
        }
        t28 t28Var = this.C0;
        if (t28Var == null || t28Var.b.getVisibility() != 0) {
            hz0 hz0Var = this.A0;
            if (hz0Var == null || !(z2 = hz0Var.b0)) {
                bf bfVar = dw9.L;
                if (bfVar != null) {
                    if (z) {
                        bfVar.dismiss();
                        dw9.L = null;
                        return false;
                    }
                } else if (aw2.g0 == null || !aw2.e().E) {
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
                    aw2.e().c();
                    return false;
                }
            } else if (z && z2) {
                hz0Var.a(false);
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
        zq3 zq3Var = this.c1;
        if (zq3Var != null) {
            pm.r(zq3Var);
            this.c1 = null;
        }
        if (this.U) {
            return;
        }
        this.U = true;
        f8a f8aVar = this.s1;
        if (f8aVar != null) {
            f8aVar.c();
            this.s1 = null;
        }
        f8a f8aVar2 = this.t1;
        if (f8aVar2 != null) {
            f8aVar2.c();
            this.t1 = null;
        }
        w26 w26Var = this.v1;
        if (w26Var == null || (hashSet = a3i.n) == null) {
            return;
        }
        hashSet.remove(w26Var);
    }

    public final void g0(Intent intent, o11 o11Var) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, o11Var, true, false);
    }

    @Override // dm5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        if (pm.S1()) {
            boolean z = eVar instanceof dk3;
            if (z || (eVar instanceof dl6)) {
                boolean z2 = actionBarLayout != this.s0;
                if (z2 && z && !((dk3) eVar).R3()) {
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
            } else if (!(eVar instanceof ku1) || ((ku1) eVar).f8()) {
                ActionBarLayout actionBarLayout2 = this.t0;
                if (actionBarLayout != actionBarLayout2) {
                    actionBarLayout2.getView().setVisibility(0);
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                            break;
                        }
                        if (yhf.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof pj6) && i == -1) {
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
            if (i21.a) {
                xc4.b("cancel lockRunnable onPasscodePause");
            }
            pm.r(this.c1);
            this.c1 = null;
        }
        if (yda.q.length() != 0) {
            yda.z = (int) (SystemClock.elapsedRealtime() / 1000);
            zq3 zq3Var = new zq3(this, (byte) 26);
            this.c1 = zq3Var;
            if (yda.v) {
                pm.i3(zq3Var, 1000L);
                if (i21.a) {
                    xc4.b("schedule app lock in 1000");
                }
            } else if (yda.w != 0) {
                if (i21.a) {
                    xc4.b("schedule app lock in " + ((yda.w * 1000) + 1000));
                }
                pm.i3(this.c1, (yda.w * 1000) + 1000);
            }
        } else {
            yda.z = 0;
        }
        yda.z();
    }

    public final void i0() {
        if (this.c1 != null) {
            if (i21.a) {
                xc4.b("cancel lockRunnable onPasscodeResume");
            }
            pm.r(this.c1);
            this.c1 = null;
        }
        if (pm.r2(true)) {
            L0(true, false, -1, -1, null);
        }
        if (yda.z != 0) {
            yda.z = 0;
            yda.z();
            if (i21.a) {
                xc4.b("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    @Override // dm5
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
        bf bfVar = this.Y0;
        if (bfVar != null) {
            try {
                bfVar.dismiss();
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

    @Override // dm5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (pm.S1()) {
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
            bundle.putString("selectAlertString", md6.M0(2131745116, null));
            bundle.putString("selectAlertStringGroup", md6.M0(2131745117, null));
        } else if (arrayList2.size() != 1) {
            bundle.putString("selectAlertString", md6.M0(2131745116, null));
            bundle.putString("selectAlertStringGroup", md6.M0(2131745154, null));
        }
        dk3 dk3Var = new dk3(bundle);
        dk3Var.H2 = this;
        if (this.V != null || ((arrayList = this.Y) != null && !arrayList.isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Y;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList3.addAll(ku1.c6(this.Y, false, null));
            }
            String str2 = this.V;
            if (str2 != null) {
                arrayList3.add(new vp6(0, str2, 0, true, 0, 0));
            }
            if (!arrayList3.isEmpty()) {
                if (!TextUtils.isEmpty(this.X)) {
                    ((vp6) arrayList3.get(0)).a = this.X;
                }
                CharSequence charSequence = this.X;
                if (arrayList3.isEmpty()) {
                    dk3Var.I2 = null;
                } else {
                    dk3Var.I2 = arrayList3;
                    dk3Var.J2 = null;
                    dk3Var.R2 = false;
                    if (dk3Var.G1 != null) {
                        dk3Var.K2(charSequence);
                    } else {
                        dk3Var.e4 = charSequence;
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.X)) {
            CharSequence charSequence2 = this.X;
            int i = tda.M;
            if (charSequence2 != null && charSequence2.length() != 0) {
                try {
                    matcher = pm.S.matcher(charSequence2);
                } catch (Exception unused) {
                }
                if (matcher.find()) {
                    str = charSequence2.subSequence(matcher.start(), matcher.end()).toString();
                    CharSequence charSequence3 = this.X;
                    if (str == null) {
                        dk3Var.h5(charSequence3, str);
                    } else if (charSequence3 == null || charSequence3.length() == 0) {
                        dk3Var.K2 = null;
                    } else {
                        dk3Var.K2 = charSequence3;
                        dk3Var.J2 = null;
                        dk3Var.I2 = null;
                        if (dk3Var.G1 != null) {
                            dk3Var.K2(charSequence3);
                        } else {
                            dk3Var.e4 = charSequence3;
                        }
                    }
                }
            }
            str = null;
            CharSequence charSequence32 = this.X;
            if (str == null) {
            }
        }
        ((ActionBarLayout) O()).U(dk3Var, !pm.S1() || (actionBarLayout = this.t0) == null ? !(this.s0.getFragmentStack().size() <= 1 || !(this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1) instanceof dl6)) : !(actionBarLayout.getFragmentStack().isEmpty() || !(this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1) instanceof dl6)), !z);
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        e9b.w();
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null) {
            vb5Var.dismiss();
        }
        vq9 vq9Var = vq9.T0;
        if (vq9Var != null) {
            vq9Var.dismiss();
        }
        if (z || !pm.S1()) {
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
    @Override // dm5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(ActionBarLayout actionBarLayout, em5 em5Var) {
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        ActionBarLayout actionBarLayout4;
        int i;
        ActionBarLayout actionBarLayout5;
        ActionBarLayout actionBarLayout6;
        ActionBarLayout actionBarLayout7;
        ActionBarLayout actionBarLayout8;
        org.telegram.ui.ActionBar.e eVar = em5Var.a;
        boolean z = em5Var.b;
        boolean z2 = em5Var.c;
        if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        if (pm.S1()) {
            if (eVar instanceof dl6) {
                ActionBarLayout actionBarLayout9 = this.s0;
                if (actionBarLayout != actionBarLayout9) {
                    actionBarLayout9.Z();
                    hm5 O = O();
                    em5Var.b = z;
                    em5Var.c = z2;
                    em5Var.d = false;
                    ((ActionBarLayout) O).R(em5Var);
                    this.t0.Z();
                    this.t0.getView().setVisibility(8);
                    if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                        this.x0.setVisibility(0);
                        return false;
                    }
                    return false;
                }
                if ((!(eVar instanceof ku1) && !((ku1) eVar).f8()) || em5Var.g || (actionBarLayout == (actionBarLayout3 = this.u0) && (actionBarLayout3.getFragmentStack().size() > 1 || !(this.u0.getLastFragment() instanceof ku1)))) {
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
                                em5Var.c = true;
                                em5Var.b = z;
                                em5Var.d = false;
                                actionBarLayout11.R(em5Var);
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
                                hm5 O2 = O();
                                em5Var.b = this.s0.getFragmentStack().size() > 1;
                                em5Var.c = z2;
                                em5Var.d = false;
                                ((ActionBarLayout) O2).R(em5Var);
                                return false;
                            }
                            hm5 O3 = O();
                            em5Var.b = this.s0.getFragmentStack().size() > 1;
                            em5Var.c = z2;
                            em5Var.d = false;
                            ((ActionBarLayout) O3).R(em5Var);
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
                            hm5 O4 = O();
                            em5Var.c = z2;
                            em5Var.d = false;
                            ((ActionBarLayout) O4).R(em5Var);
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
                        if (yhf.h(i).o()) {
                            break;
                        }
                        i++;
                    }
                    if ((eVar instanceof pj6) || i != -1) {
                        this.w0.setBackgroundColor(2130706432);
                    } else {
                        this.x0.setVisibility(0);
                        this.w0.setBackgroundColor(0);
                    }
                    ActionBarLayout actionBarLayout15 = this.t0;
                    em5Var.b = z;
                    em5Var.c = z2;
                    em5Var.d = false;
                    actionBarLayout15.R(em5Var);
                    return false;
                }
            } else {
                if (eVar instanceof dk3) {
                    dk3 dk3Var = (dk3) eVar;
                    if (dk3Var.R3() && actionBarLayout != (actionBarLayout2 = this.s0)) {
                        actionBarLayout2.Z();
                        hm5 O5 = O();
                        em5Var.b = z;
                        em5Var.c = z2;
                        em5Var.d = false;
                        ((ActionBarLayout) O5).R(em5Var);
                        this.t0.Z();
                        this.t0.getView().setVisibility(8);
                        if (!this.Q0 && this.u0.getFragmentStack().isEmpty()) {
                            this.x0.setVisibility(0);
                            return false;
                        }
                        return false;
                    }
                    if (actionBarLayout == this.s0) {
                        if (dk3Var.getArguments() != null) {
                            if (dk3Var.getArguments().getInt("folderId", 0) != 1) {
                            }
                        }
                    }
                }
                if (!(eVar instanceof ku1)) {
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
                    if (eVar instanceof pj6) {
                    }
                    this.w0.setBackgroundColor(2130706432);
                    ActionBarLayout actionBarLayout152 = this.t0;
                    em5Var.b = z;
                    em5Var.c = z2;
                    em5Var.d = false;
                    actionBarLayout152.R(em5Var);
                    return false;
                }
            }
        }
        return true;
    }

    public final void l0(oed oedVar) {
        String str;
        pj6 pj6Var = new pj6();
        e16 e16Var = new e16(this, (byte) 3);
        pj6Var.J = (byte) 3;
        pj6Var.a = 12;
        pj6Var.j0 = e16Var;
        if (oedVar == null || (str = oedVar.login_email_pattern) == null) {
            u0(pj6Var);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = oedVar.login_email_pattern.indexOf(42);
        int lastIndexOf = oedVar.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            ute uteVar = new ute();
            uteVar.a |= 256;
            uteVar.b = indexOf;
            int i = lastIndexOf + 1;
            uteVar.c = i;
            valueOf.setSpan(new vte(uteVar, 0), indexOf, i, 0);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = valueOf;
        bfVar.X = md6.M0(2131751124, null);
        alertDialog$Builder.j(md6.M0(2131752491, null), new ju3(this, pj6Var, (byte) 16));
        qm8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void m0(final long j, final Integer num, final String str, final Integer num2, final byte[] bArr, final Runnable runnable, final int i, final int i2) {
        if (num != null) {
            z2e z2eVar = new z2e();
            z2eVar.channel = rd7.w1(this.S).j1(-j);
            z2eVar.id.add(rd7.l1(num.intValue()));
            ConnectionsManager.getInstance(this.S).sendRequest(z2eVar, new RequestDelegate() { // from class: d36
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    String str2 = LaunchActivity.I1;
                    pm.h3(new y16(LaunchActivity.this, tLObject, num, num2, bArr, j, runnable, str, i, i2));
                }
            });
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        u0(n6f.O0(this, bundle));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n0(int i, long j, bvb bvbVar) {
        ku1 ku1Var = new ku1(s98.i(j, "user_id"));
        u0(ku1Var);
        pm.i3(new vt5(bvbVar, ku1Var, rd7.w1(i).b2(Long.valueOf(j)), (byte) 7), 300L);
    }

    public final void o0(int i, String str, String str2, o11 o11Var) {
        if (o11Var != null) {
            o11Var.d();
        }
        rd7 w1 = rd7.w1(i);
        m5e m5eVar = new m5e();
        m5eVar.token = str;
        ConnectionsManager.getInstance(i).sendRequest(m5eVar, new gv0(this, (Object) o11Var, (Object) w1, i, str2, (byte) 5));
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
            if (pm.S1()) {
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
            if (menu != null && !this.s0.q(menu) && pm.S1() && !this.u0.q(menu)) {
                this.t0.q(menu);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (actionMode.getType() != 1) {
            ActionBarLayout actionBarLayout = this.s0;
            org.telegram.ui.ActionBar.a aVar = actionBarLayout.H;
            if (aVar != null) {
                aVar.setVisibility(8);
            }
            actionBarLayout.G0 = true;
            if (pm.S1()) {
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

    @Override // vp4, aq2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        f98 currentPeerView;
        ll2 ll2Var;
        VoIPService sharedInstance;
        if (yda.q.length() != 0 && yda.z != 0) {
            yda.z = 0;
            if (i21.a) {
                xc4.b("reset lastPauseTime onActivityResult");
            }
            yhf.h(this.S).u(false);
        }
        if (i == 105) {
            boolean canDrawOverlays = Settings.canDrawOverlays(this);
            org.telegram.messenger.a.J = canDrawOverlays;
            if (canDrawOverlays) {
                vb5 vb5Var = vb5.r5;
                if (vb5Var != null) {
                    vb5Var.C();
                }
                vq9 vq9Var = vq9.T0;
                if (vq9Var != null) {
                    vq9Var.e();
                }
                pm.i3(new e16(this, (byte) 5), 200L);
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i >= 22336 && i <= 22399) {
            u65 u65Var = ryh.b;
            if (u65Var != null && u65Var.e == this && u65Var.f && u65Var.g == i) {
                u65Var.c(i2 != -1 ? "AUTH_CANCELED" : null);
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
            Utilities.d.b(new xhf(df6.f(this.S), i2 == -1, (byte) 26));
            return;
        }
        if (i == 521) {
            fe2 fe2Var = this.w1;
            if (fe2Var != null) {
                fe2Var.a(Boolean.valueOf(i2 == -1));
                this.w1 = null;
                return;
            }
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (ll2Var = themeEditorView.m) != null) {
            ll2Var.z(i, i2, intent);
        }
        ActionBarLayout actionBarLayout = this.s0;
        if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
            org.telegram.ui.ActionBar.e eVar = this.s0.getFragmentStack().get(this.s0.getFragmentStack().size() - 1);
            eVar.onActivityResultFragment(i, i2, intent);
            if (eVar.getLastStoryViewer() != null && (currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView()) != null && i2 == -1) {
                if (i == 0 || i == 2) {
                    currentPeerView.d0();
                    f51 f51Var = currentPeerView.m2;
                    if (f51Var != null) {
                        f51Var.s1.F0(i, intent, null);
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
                        f51 f51Var2 = currentPeerView.m2;
                        if (f51Var2 != null) {
                            f51Var2.dismiss();
                        }
                        currentPeerView.U(true);
                    }
                }
            }
        }
        if (pm.S1()) {
            ActionBarLayout actionBarLayout2 = this.u0;
            if (actionBarLayout2 != null && actionBarLayout2.getFragmentStack().size() != 0) {
                this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
            ActionBarLayout actionBarLayout3 = this.t0;
            if (actionBarLayout3 != null && actionBarLayout3.getFragmentStack().size() != 0) {
                this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onActivityResultFragment(i, i2, intent);
            }
        }
        jq7.e().k(jq7.l5, Integer.valueOf(i), Integer.valueOf(i2), intent);
    }

    @Override // aq2, android.app.Activity
    public final void onBackPressed() {
        if (e0(true)) {
            if (!pm.S1()) {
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

    @Override // aq2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        int j;
        pm.v(this, configuration);
        this.z1.a();
        pm.w3(getWindow());
        super.onConfigurationChanged(configuration);
        cc3 b = cc3.b();
        ArrayList arrayList = (ArrayList) b.c;
        LaunchActivity launchActivity = (LaunchActivity) b.f;
        if (launchActivity == null || !pm.J1(launchActivity)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                jm4 jm4Var = ((bh8) arrayList.get(i2)).e;
                if (jm4Var != null) {
                    boolean z = jm4Var.d;
                    if (jm4Var.k != null && !jm4Var.O) {
                        Activity activity = jm4Var.c;
                        pm.v(activity, activity.getResources().getConfiguration());
                        gm4.b = null;
                        gm4.c = null;
                        if (z) {
                            jm4Var.E = 1.0f;
                            i = jm4Var.B;
                            j = jm4Var.C;
                        } else {
                            Point point = pm.q;
                            jm4Var.E = (Math.min(point.x, point.y) - (jm4.n() * 2.0f)) / jm4Var.i();
                            i = (int) (jm4Var.i() * jm4Var.D);
                            yg8 yg8Var = jm4Var.b;
                            int Q = yg8Var.Q();
                            int f0 = yg8Var.f0();
                            float f = (Q <= 0 || f0 <= 0) ? 0.5625f : f0 / Q;
                            j = (int) (((int) (jm4.j(f) * f)) * jm4Var.D);
                        }
                        if (jm4Var.B != i || jm4Var.C != j) {
                            WindowManager.LayoutParams layoutParams = jm4Var.g;
                            jm4Var.B = i;
                            layoutParams.width = i;
                            jm4Var.C = j;
                            layoutParams.height = j;
                            jm4Var.v();
                        }
                        eoa eoaVar = jm4Var.H;
                        eoaVar.b = jm4Var.F;
                        eoaVar.c = true;
                        eoaVar.m.i = jm4.p(r6, jm4Var.B);
                        jm4Var.H.h();
                        eoa eoaVar2 = jm4Var.I;
                        eoaVar2.b = jm4Var.G;
                        eoaVar2.c = true;
                        eoaVar2.m.i = jm4.e(r6, jm4Var.C);
                        jm4Var.I.h();
                    }
                }
            }
        }
        pm.d3();
        a0();
        F();
        pm.h3(new e16(this, (byte) 6));
        ew3 ew3Var = ew3.Q1;
        if (ew3Var != null) {
            ew3Var.W(configuration);
        }
        ro0 ro0Var = ro0.n1;
        if (ro0Var != null) {
            ro0Var.W(configuration);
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
                xc4.g(e, true);
            }
        }
        if (eve.o == 3) {
            eve.B(false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v7, types: [ah8, android.app.AppOpsManager$OnOpChangedListener] */
    @Override // vp4, aq2, zp2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String valueOf;
        aj4 aj4Var;
        String str;
        String str2;
        ActionBarLayout actionBarLayout;
        Intent intent;
        Uri data;
        byte b = 1;
        K1 = true;
        L1++;
        boolean z = i21.a;
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy()).detectLeakedClosableObjects().penaltyLog().build());
        N1 = this;
        org.telegram.messenger.a.v();
        pm.v(this, getResources().getConfiguration());
        this.S = yhf.w0;
        this.i1 = new il(this, (byte) 6);
        IntentFilter intentFilter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        int i = Build.VERSION.SDK_INT;
        il ilVar = this.i1;
        if (i >= 33) {
            registerReceiver(ilVar, intentFilter, 2);
        } else {
            registerReceiver(ilVar, intentFilter);
        }
        if (!yhf.h(this.S).o() && (intent = getIntent()) != null && intent.getAction() != null) {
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
            setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, eve.v0(null, eve.m8, false) | (-16777216)));
        } catch (Throwable unused) {
        }
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        getWindow().setFormat(-1);
        s24 s24Var = new s24(getWindow(), new g65((byte) 22));
        this.h1 = s24Var;
        s24Var.a();
        super.onCreate(bundle);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            pm.E = isInMultiWindowMode();
        }
        eve.M();
        eve.Q(this);
        if (yda.q.length() != 0 && yda.v) {
            yda.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = pm.a;
        this.s0 = new ActionBarLayout(this, true);
        ks5 ks5Var = new ks5((byte) 3, this, this);
        this.y0 = ks5Var;
        ks5Var.setClipToPadding(false);
        this.y0.setClipChildren(false);
        setContentView(this.y0);
        this.j1 = new jag(this.y0);
        cc3 b2 = cc3.b();
        n36 n36Var = new n36(this, false);
        LaunchActivity launchActivity = (LaunchActivity) b2.f;
        if (launchActivity != null && launchActivity != this) {
            ((seb) b2.e).c();
        }
        b2.f = this;
        b2.a = false;
        b2.b = false;
        seb sebVar = (seb) b2.e;
        sebVar.b = this;
        sebVar.d = n36Var;
        sebVar.n = null;
        sebVar.c = new veb(this);
        ((ViewGroup) getWindow().getDecorView()).addView(sebVar.c);
        Context context = org.telegram.messenger.a.b;
        final rb8 rb8Var = new rb8(b2, (byte) 15);
        if (w6i.a == null) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            final String packageName = context.getPackageName();
            ?? r14 = new AppOpsManager.OnOpChangedListener() { // from class: ah8
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final void onOpChanged(String str3, String str4) {
                    if (packageName.equals(str4)) {
                        pm.h3(rb8Var);
                    }
                }
            };
            w6i.a = r14;
            try {
                appOpsManager.startWatchingMode("android:system_alert_window", packageName, r14);
                if (i2 >= 26) {
                    appOpsManager.startWatchingMode("android:picture_in_picture", packageName, w6i.a);
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        uxe uxeVar = new uxe(this);
        this.q0 = uxeVar;
        uxeVar.setVisibility(8);
        vr3 vr3Var = new vr3(this);
        this.B0 = vr3Var;
        vr3Var.setActionBarLayout(this.s0);
        this.B0.addOnLayoutChangeListener(new g36());
        this.B0.setClipChildren(false);
        this.B0.setClipToPadding(false);
        this.y0.addView(this.B0, f2i.c(-1.0f, -1));
        d51 d51Var = new d51((Context) this, (byte) 4);
        this.r0 = d51Var;
        d51Var.setScaleType(ImageView.ScaleType.CENTER);
        this.y0.addView(this.r0, f2i.c(48.0f, 48));
        this.r0.setVisibility(8);
        ks5 ks5Var2 = this.y0;
        hz0 hz0Var = new hz0(this);
        this.A0 = hz0Var;
        ks5Var2.addView(hz0Var);
        ks5 ks5Var3 = this.y0;
        h36 h36Var = new h36(this);
        h36Var.setVisibility(8);
        this.z0 = h36Var;
        ks5Var3.addView(h36Var);
        F0();
        this.B0.setParentActionBarLayout(this.s0);
        this.s0.setDrawerLayoutContainer(this.B0);
        this.s0.setFragmentStack(this.h0);
        this.s0.setFragmentStackChangedListener(new e16(this, (byte) 9));
        this.s0.setDelegate(this);
        eve.n1(true);
        B();
        R0();
        jq7 e2 = jq7.e();
        int i3 = jq7.t4;
        e2.k(i3, this);
        this.g0 = ConnectionsManager.getInstance(this.S).getConnectionState();
        f8a f8aVar = this.t1;
        if (f8aVar != null) {
            f8aVar.c();
            this.t1 = null;
        }
        f8a f8aVar2 = new f8a(jq7.e(), this);
        f8aVar2.d(jq7.O0);
        f8aVar2.d(jq7.G4);
        f8aVar2.d(jq7.H4);
        f8aVar2.d(jq7.w4);
        f8aVar2.d(jq7.C4);
        f8aVar2.d(jq7.A4);
        f8aVar2.d(i3);
        f8aVar2.d(jq7.p0);
        f8aVar2.d(jq7.I4);
        f8aVar2.d(jq7.T4);
        f8aVar2.d(jq7.Y4);
        f8aVar2.d(jq7.w5);
        f8aVar2.d(jq7.t5);
        f8aVar2.d(jq7.V5);
        f8aVar2.d(jq7.W5);
        this.t1 = f8aVar2;
        w26 w26Var = new w26(this, b);
        this.v1 = w26Var;
        a3i.a(w26Var);
        if (this.s0.getFragmentStack().isEmpty() && ((actionBarLayout = this.t0) == null || actionBarLayout.getFragmentStack().isEmpty())) {
            if (yhf.h(this.S).o()) {
                this.s0.b(-1, new dl6());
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
                                    ku1 ku1Var = new ku1(bundle2);
                                    long j = bundle.getLong("topic_id");
                                    long j2 = bundle2.getLong("chat_id");
                                    if (j != 0 && j2 != 0) {
                                        jlb O0 = rd7.w1(this.S).O0(Long.valueOf(j2));
                                        if (lc2.c0(O0) && !lc2.a(O0) && !lc2.u0(O0)) {
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("chat_id", j2);
                                            org.telegram.ui.ActionBar.e O02 = n6f.O0(this, bundle3);
                                            if (O02 instanceof n6f) {
                                                this.s0.b(-1, O02);
                                            }
                                        }
                                        dp4.a(ku1Var, gg7.a(-j2, j));
                                    }
                                    if (this.s0.b(-1, ku1Var)) {
                                        ku1Var.u8 = bundle.getString("path");
                                        break;
                                    }
                                }
                                break;
                            case 98629247:
                                if (string.equals("group") && bundle2 != null) {
                                    ue5 ue5Var = new ue5(bundle2);
                                    if (this.s0.b(-1, ue5Var)) {
                                        ue5Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 738950403:
                                if (string.equals("channel") && bundle2 != null) {
                                    xi1 xi1Var = new xi1(bundle2);
                                    if (this.s0.b(-1, xi1Var)) {
                                        xi1Var.restoreSelfArgs(bundle);
                                        break;
                                    }
                                }
                                break;
                            case 1434631203:
                                if (string.equals("settings")) {
                                    bundle2.putLong("user_id", yhf.h(this.S).n);
                                    ProfileActivity profileActivity2 = new ProfileActivity(bundle2, null);
                                    this.s0.b(-1, profileActivity2);
                                    profileActivity2.restoreSelfArgs(bundle);
                                    break;
                                }
                                break;
                            case 1523894383:
                                if (string.equals("settings2")) {
                                    this.s0.b(-1, new xaa(null));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e3) {
                    xc4.g(e3, true);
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
            if (i21.a) {
                xc4.b("OS name " + lowerCase2 + " " + lowerCase3);
            }
            if ((lowerCase2.contains("flyme") || lowerCase3.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                pm.y = true;
                View rootView = getWindow().getDecorView().getRootView();
                ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                p75 p75Var = new p75(rootView, (byte) 2);
                this.k0 = p75Var;
                viewTreeObserver.addOnGlobalLayoutListener(p75Var);
            }
        } catch (Exception e4) {
            xc4.g(e4, true);
        }
        MediaController.x().N0 = this;
        ((ApplicationLoaderImpl) org.telegram.messenger.a.a).getClass();
        try {
            boolean z2 = i21.a;
            valueOf = String.valueOf(yhf.h(yhf.w0).n);
            if (yhf.h(yhf.w0).f() != null) {
                String p = hif.p(yhf.h(yhf.w0).f());
                if (!TextUtils.isEmpty(p)) {
                    valueOf = "@" + p;
                }
            }
            if (ConnectionsManager.getInstance(yhf.w0).isTestBackend()) {
                valueOf = valueOf.concat(" [TEST SERVER]");
            }
            aj4Var = (aj4) xi4.c().b(aj4.class);
        } catch (Throwable th) {
            xc4.g(th, true);
        }
        if (aj4Var == null) {
            throw new NullPointerException("FirebaseCrashlytics component is not present.");
        }
        vd1 vd1Var = aj4Var.a;
        ((pz2) ((yy6) vd1Var.n).b).a(new mu2((Object) vd1Var, (Object) valueOf, (byte) 6));
        aj4Var.b("version", "public");
        aj4Var.b("model", Build.MODEL);
        aj4Var.b("manufacturer", Build.MANUFACTURER);
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MODEL;
            aj4Var.b("soc_model", str);
            str2 = Build.SOC_MANUFACTURER;
            aj4Var.b("soc_manufacturer", str2);
        }
        aj4Var.b("device", Build.DEVICE);
        aj4Var.b("product", Build.PRODUCT);
        aj4Var.b("hardware", Build.HARDWARE);
        aj4Var.b("user", Build.USER);
        aj4Var.a();
        bxh.b(true);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28 && ((ActivityManager) getSystemService("activity")).isBackgroundRestricted() && System.currentTimeMillis() - wai.a.getLong("last_checked", 0L) >= 86400000 && wai.a.getInt("dismissed_count", 0) < 3) {
            Pattern pattern = sk.a;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            alertDialog$Builder.a.V = md6.M0(2131754236, null);
            alertDialog$Builder.a.X = pm.X2(md6.M0(e6i.a() ? i4 >= 31 ? 2131754234 : 2131754233 : 2131754235, null));
            int i5 = eve.F5;
            alertDialog$Builder.l(R.raw.permission_request_apk, 72, eve.v0(null, i5, false), null);
            alertDialog$Builder.m(i5, null);
            alertDialog$Builder.j(md6.M0(2131746832, null), new jf(this, objArr == true ? 1 : 0));
            alertDialog$Builder.g(md6.M0(2131751695, null), null);
            alertDialog$Builder.a.setOnDismissListener(new j5((byte) 2));
            alertDialog$Builder.a.show();
            wai.a.edit().putLong("last_checked", System.currentTimeMillis()).apply();
        }
        if (i4 >= 31) {
            getWindow().getDecorView().addOnAttachStateChangeListener(new i36(this));
        }
        w31.a(this.y0, new j00((byte) 8));
        getWindow().getDecorView().setSystemUiVisibility(1792);
        Window window = getWindow();
        try {
            pm.T(window);
            if (i4 >= 28) {
                window.setNavigationBarDividerColor(0);
            }
        } catch (Throwable th2) {
            xc4.g(th2, true);
        }
        BackupAgent.a();
        re9.e0(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            if (this.m1 == null) {
                this.m1 = new j36(this);
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.m1);
        } else if (i6 >= 33) {
            if (this.n1 == null) {
                this.n1 = new k36(this);
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n1);
        }
        C();
    }

    @Override // vp4, android.app.Activity
    public final void onDestroy() {
        es4 es4Var;
        ArrayList arrayList;
        ks5 ks5Var;
        u65 u65Var = ryh.b;
        if (u65Var != null && u65Var.e == this) {
            u65Var.c("AUTH_CANCELED");
            ryh.b.e();
        }
        cc3 b = cc3.b();
        ArrayList arrayList2 = (ArrayList) b.c;
        if (((LaunchActivity) b.f) == this) {
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((bh8) arrayList2.get(size)).b();
            }
            ((seb) b.e).c();
            b.f = null;
            ((ArrayList) b.d).clear();
        }
        int i = 0;
        K1 = false;
        L1--;
        il ilVar = this.i1;
        if (ilVar != null) {
            unregisterReceiver(ilVar);
            this.i1 = null;
        }
        if (L1 == 0) {
            if (PhotoViewer.t9 != null) {
                PhotoViewer.t9.M();
            }
            if (PhotoViewer.D0()) {
                PhotoViewer.s0().M();
            }
            if (SecretMediaViewer.e()) {
                SecretMediaViewer d = SecretMediaViewer.d();
                Runnable runnable = d.r1;
                if (runnable != null) {
                    runnable.run();
                    d.r1 = null;
                }
                n36 n36Var = d.n1;
                if (n36Var != null) {
                    n36Var.a();
                    d.n1 = null;
                }
                jq7.f(d.a).n(d, jq7.v);
                jq7.f(d.a).n(d, jq7.n0);
                jq7.f(d.a).n(d, jq7.k0);
                d.s = false;
                d.P = null;
                xo5 xo5Var = d.k0;
                if (xo5Var != null) {
                    xo5Var.a();
                    d.k0 = null;
                }
                d.j();
                if (d.b != null && (ks5Var = d.d) != null) {
                    try {
                        if (ks5Var.getParent() != null) {
                            ((WindowManager) d.b.getSystemService("window")).removeViewImmediate(d.d);
                        }
                        d.d = null;
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                SecretMediaViewer.z1 = null;
            }
            if (l.F()) {
                l.u().q();
            }
            if (aw2.g0 != null) {
                aw2 e2 = aw2.e();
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
                        xc4.g(e3, true);
                    }
                    aw2.g0 = null;
                    jq7.e().k(jq7.m1, 8);
                }
            }
            vb5 vb5Var = vb5.r5;
            if (vb5Var != null) {
                vb5Var.C();
            }
            vq9 vq9Var = vq9.T0;
            if (vq9Var != null) {
                vq9Var.e();
            }
            int i2 = eve.a;
            ew3 ew3Var = ew3.Q1;
            if (ew3Var != null) {
                ew3Var.A0();
            }
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            xl4 xl4Var = hxh.a;
            if (xl4Var != null) {
                xl4Var.e.edit().putFloat("x", (float) xl4Var.c.m.i).putFloat("y", (float) xl4Var.d.m.i).commit();
            }
            hxh.a = null;
            SparseArray sparseArray = en.r;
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
                xc4.g(e4, true);
            }
        }
        arrayList.clear();
        try {
            if (this.k0 != null) {
                getWindow().getDecorView().getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.k0);
            }
        } catch (Exception e5) {
            xc4.g(e5, true);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (this.m1 != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.m1);
            }
        } else if (i3 >= 33 && this.m1 != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n1);
        }
        w31.h(this.y0);
        VideoAds.dropCache();
        K();
        super.onDestroy();
        f0();
        s24 s24Var = this.h1;
        if (s24Var != null) {
            s24Var.g();
        }
        if (i3 < 24 || (es4Var = this.l1) == null) {
            return;
        }
        es4Var.b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 82 && !yda.A) {
            if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                return super.onKeyUp(i, keyEvent);
            }
            if (l.F() && l.u().Z) {
                return super.onKeyUp(i, keyEvent);
            }
            if (!pm.S1()) {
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
            if (pm.S1()) {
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

    @Override // aq2, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        pm.E = z;
        this.z1.a();
        F();
        super.onMultiWindowModeChanged(z);
    }

    @Override // aq2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a0();
        F();
        W(intent, true, false, false, null, true, true);
    }

    @Override // vp4, android.app.Activity
    public final void onPause() {
        VoIPService sharedInstance;
        jm4 jm4Var;
        ch8 ch8Var;
        super.onPause();
        M1 = false;
        l9g.q(true);
        cc3 b = cc3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.b = false;
            seb sebVar = (seb) b.e;
            LaunchActivity launchActivity = sebVar.b;
            if (launchActivity != null && Build.VERSION.SDK_INT >= 31 && sebVar.f == null && sebVar.e != null && pm.J1(launchActivity)) {
                sebVar.i(sebVar.e);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                bh8 bh8Var = (bh8) arrayList.get(i);
                if (bh8Var.c == 1 && (jm4Var = bh8Var.e) != null && !jm4Var.h && (ch8Var = jm4Var.m) != null && jm4Var.o != null && ch8Var.isAvailable()) {
                    try {
                        Bitmap bitmap = jm4Var.m.getBitmap();
                        if (bitmap != null) {
                            jm4Var.o.setImageBitmap(bitmap);
                            jm4Var.o.setVisibility(0);
                            jm4Var.m.setFirstFrameCallback(null);
                        }
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                }
            }
        }
        jq7.e().k(jq7.l1, Integer.valueOf(TLObject.FLAG_12));
        org.telegram.messenger.a.x = true;
        Utilities.d.b(new hx0(this.S, (byte) 5));
        h0();
        this.s0.M();
        if (pm.S1()) {
            ActionBarLayout actionBarLayout = this.u0;
            if (actionBarLayout != null) {
                actionBarLayout.M();
            }
            ActionBarLayout actionBarLayout2 = this.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.M();
            }
        }
        t28 t28Var = this.C0;
        if (t28Var != null) {
            t28Var.b.k();
        }
        ArrayList arrayList2 = this.D0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((q28) obj).k();
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ConnectionsManager.getInstance(this.S).setAppPaused(true, false);
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            if (s0.n2 != null) {
                s0.A(false, false);
            } else {
                aof aofVar = s0.J2;
                if (aofVar != null && s0.c3) {
                    aofVar.r0(pm.J1(s0.H));
                }
            }
        }
        e9b e9bVar = e9b.K2;
        if (e9bVar != null) {
            e9bVar.u(false);
            v8b v8bVar = e9bVar.g1;
            if (v8bVar != null) {
                v8bVar.f.u();
            }
            u8b u8bVar = e9bVar.b1;
            if (u8bVar != null) {
                u8bVar.x(0, true);
            }
        }
        buf.a(this);
        ktf ktfVar = ktf.p1;
        if (ktfVar != null) {
            boolean isInteractive = ((PowerManager) ktfVar.b.getSystemService("power")).isInteractive();
            boolean canDrawOverlays = Settings.canDrawOverlays(ktfVar.b);
            boolean z = canDrawOverlays || w6i.a(ktfVar.b);
            if (ktfVar.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting() && canDrawOverlays) {
                int measuredHeight = ktf.p1.x0.getMeasuredHeight();
                ktf ktfVar2 = ktf.p1;
                buf.f(ktfVar2.b, ktfVar2.a, ktfVar2.x0.getMeasuredWidth(), measuredHeight, 0);
                WindowInsets windowInsets = ktf.p1.u0;
                if (windowInsets != null) {
                    buf.Z = windowInsets.getSystemWindowInsetTop();
                    ktf.p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (ktfVar.q0 && ((!z || !isInteractive) && (sharedInstance = VoIPService.getSharedInstance()) != null)) {
                sharedInstance.setVideoState(false, 1);
            }
            if (buf.d() != null) {
                buf.d().e();
            }
        } else if (buf.d() != null) {
            buf.d().e();
        }
        HashMap hashMap = vna.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                una unaVar = ((vna) it.next()).f;
                if (unaVar != null) {
                    unaVar.b = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r7.f != null) goto L10;
     */
    @Override // aq2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        bh8 bh8Var;
        View view;
        bh8 bh8Var2;
        super.onPictureInPictureModeChanged(z, configuration);
        seb sebVar = (seb) cc3.b().e;
        if (sebVar.f == null) {
            if (z && (bh8Var2 = sebVar.e) != null) {
                sebVar.i(bh8Var2);
            }
        }
        if (z) {
            cc3.d("system: complete enter");
            sebVar.i = true;
            if (sebVar.o && (bh8Var = sebVar.f) != null && (view = sebVar.h) != null) {
                bh8Var.a.G(view);
            }
            if (sebVar.o) {
                sebVar.o = false;
                bh8 bh8Var3 = sebVar.f;
                if (bh8Var3 != null && Build.VERSION.SDK_INT >= 26) {
                    sebVar.a(bh8Var3);
                }
            }
            n36 n36Var = sebVar.d;
            if (n36Var != null) {
                n36Var.b(true);
            }
            View view2 = sebVar.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            veb vebVar = sebVar.c;
            if (vebVar != null) {
                vebVar.requestLayout();
            }
        } else if (sebVar.a.a) {
            sebVar.d();
        } else {
            cc3.d("system: closed by the user");
            sebVar.i = false;
            sebVar.o = false;
            n36 n36Var2 = sebVar.d;
            if (n36Var2 != null) {
                n36Var2.b(false);
            }
            bh8 bh8Var4 = sebVar.f;
            if (bh8Var4 != null) {
                bh8Var4.b();
            }
        }
        if (z || this.x1) {
            return;
        }
        if (PhotoViewer.t9 != null) {
            PhotoViewer.t9.M();
        }
        if (PhotoViewer.D0()) {
            PhotoViewer.s0().A(false, false);
        }
    }

    @Override // android.app.Activity
    public final boolean onPictureInPictureRequested() {
        ((seb) cc3.b().e).g();
        return super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        ((seb) cc3.b().e).f(pictureInPictureUiState);
    }

    @Override // vp4, aq2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        z = false;
        byte b = 1;
        if (i == 240) {
            int i2 = this.q1;
            if (i2 >= 0) {
                lja n = lja.n(i2);
                if (iArr.length > 0 && iArr[0] == 0) {
                    z = true;
                }
                Utilities.d.b(new hu7((Object) n, z, (byte) 12));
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
            if (pm.S1()) {
                if (this.u0.getFragmentStack().size() != 0) {
                    this.u0.getFragmentStack().get(this.u0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
                if (this.t0.getFragmentStack().size() != 0) {
                    this.t0.getFragmentStack().get(this.t0.getFragmentStack().size() - 1).onRequestPermissionsResultFragment(i, strArr, iArr);
                }
            }
            ktf.h(iArr, i);
            e9b e9bVar = e9b.K2;
            if (e9bVar != null) {
                e53 e53Var = e9bVar.a;
                Activity activity = e9bVar.b;
                boolean z2 = iArr != null && iArr.length == 1 && iArr[0] == 0;
                if (i == 111) {
                    e9bVar.w2 = !z2;
                    if (z2 && e9bVar.j0 == 0) {
                        e9bVar.E0.setCameraThumb(null);
                        if (CameraController.getInstance().isCameraInitied()) {
                            e9bVar.q();
                        } else {
                            CameraController.getInstance().initCamera(new n7b(e9bVar, z ? (byte) 1 : (byte) 0));
                        }
                    }
                } else if (i == 114) {
                    if (z2) {
                        MediaController.M();
                        e9bVar.d(true);
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e53Var, activity);
                        int i3 = eve.F5;
                        alertDialog$Builder.l(R.raw.permission_request_folder, 72, eve.v0(null, i3, false), null);
                        alertDialog$Builder.m(i3, null);
                        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746831, null));
                        alertDialog$Builder.j(md6.M0(2131746832, null), new t7b(e9bVar, b));
                        alertDialog$Builder.g(md6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                    }
                } else if (i == 112) {
                    if (!z2) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, e53Var, activity);
                        int i4 = eve.F5;
                        alertDialog$Builder2.l(R.raw.permission_request_camera, 72, eve.v0(null, i4, false), null);
                        alertDialog$Builder2.m(i4, null);
                        alertDialog$Builder2.a.X = pm.X2(md6.M0(2131746841, null));
                        alertDialog$Builder2.j(md6.M0(2131746832, null), new t7b(e9bVar, (byte) 3));
                        alertDialog$Builder2.g(md6.M0(2131751695, null), null);
                        alertDialog$Builder2.a.show();
                    }
                } else if (i == 115) {
                    if (z2) {
                        wz2 wz2Var = e9bVar.C2;
                        if (wz2Var != null) {
                            wz2Var.run();
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, e53Var, activity);
                        int i5 = eve.F5;
                        alertDialog$Builder3.l(R.raw.permission_request_folder, 72, eve.v0(null, i5, false), null);
                        alertDialog$Builder3.m(i5, null);
                        alertDialog$Builder3.a.X = pm.X2(md6.M0(2131746845, null));
                        alertDialog$Builder3.j(md6.M0(2131746832, null), new t7b(e9bVar, (byte) 6));
                        alertDialog$Builder3.g(md6.M0(2131751695, null), null);
                        alertDialog$Builder3.a.show();
                    }
                    e9bVar.C2 = null;
                }
            }
            jq7.e().k(jq7.m5, Integer.valueOf(i), strArr, iArr);
            if (this.e1.get(i, -1) >= 0) {
                int i6 = this.e1.get(i, -1);
                this.e1.delete(i);
                jq7.e().k(jq7.x5, Integer.valueOf(i6));
            }
            jq7.e().k(jq7.y5, Integer.valueOf(i), strArr, iArr);
        }
    }

    @Override // vp4, android.app.Activity
    public final void onResume() {
        hb9 hb9Var;
        LaunchActivity launchActivity;
        super.onResume();
        byte b = 0;
        l9g.q(false);
        M1 = true;
        cc3 b2 = cc3.b();
        ArrayList arrayList = (ArrayList) b2.c;
        ArrayList arrayList2 = (ArrayList) b2.d;
        if (this == ((LaunchActivity) b2.f)) {
            b2.b = true;
            seb sebVar = (seb) b2.e;
            if (sebVar.f != null && (launchActivity = sebVar.b) != null && !pm.J1(launchActivity)) {
                sebVar.d();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                bh8 bh8Var = (bh8) arrayList.get(i);
                jm4 jm4Var = bh8Var.e;
                if (jm4Var != null && bh8Var.c == 1 && jm4Var.i && !jm4Var.O) {
                    if ((!jm4Var.d && jm4Var.b.v() && Settings.canDrawOverlays(jm4Var.c)) != jm4Var.h) {
                        jm4Var.m();
                        jm4Var.a();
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
            b2.c();
        }
        byte b3 = 3;
        if (eve.o == 3) {
            eve.B(false);
        }
        df6[] df6VarArr = df6.S;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            if (yhf.h(i3).o() && !df6.f(i3).M.isEmpty()) {
                df6.q();
                break;
            }
            i3++;
        }
        J(true);
        jq7.e().k(jq7.m1, Integer.valueOf(TLObject.FLAG_12));
        MediaController x = MediaController.x();
        ViewGroup view = this.s0.getView();
        this.y1 = view;
        x.O0 = view;
        org.telegram.messenger.a.x = false;
        rd7.w1(this.S).m5(null);
        J0();
        Utilities.d.b(new yn3((byte) 19));
        D(0);
        iv4 iv4Var = iv4.n;
        if (iv4Var != null) {
            rz0 rz0Var = iv4Var.l;
            if (iv4Var.e) {
                pm.r(iv4Var.k);
                int i4 = (iv4Var.i || rz0Var.a >= 0) ? 1 : 0;
                rz0Var.a = -1L;
                iv4Var.i = false;
                iv4Var.d(i4, 0);
            }
        }
        i0();
        t28 t28Var = this.C0;
        if (t28Var == null || t28Var.b.getVisibility() != 0) {
            this.s0.N();
            if (pm.S1()) {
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
            if (pm.S1()) {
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
                ((q28) obj2).l();
            }
        }
        ConnectionsManager.getInstance(this.S).setAppPaused(false, false);
        R0();
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer s0 = PhotoViewer.s0();
            mf8 mf8Var = s0.i0;
            if (mf8Var != null) {
                mf8Var.invalidate();
                pm.i3(new ff7((Object) s0, (int) b, (byte) 9), 100L);
            }
            aof aofVar = s0.J2;
            if (aofVar != null) {
                aofVar.o0(aofVar.S() + 1);
                if (s0.c3) {
                    s0.J2.r0(true);
                }
            }
            ue8 ue8Var = s0.P1;
            if (ue8Var != null && (hb9Var = ue8Var.A0.d) != null) {
                hb9Var.postRunnable(hb9Var.x);
            }
        }
        e9b e9bVar = e9b.K2;
        if (e9bVar != null) {
            e9bVar.P();
        }
        G();
        if (yhf.h(yhf.w0).d0 != null) {
            int i6 = yhf.w0;
            N0(i6, yhf.h(i6).d0);
        } else {
            pjd pjdVar = yda.f1;
            if (pjdVar != null && pjdVar.can_not_skip) {
                int i7 = yhf.w0;
                if (this.F0 == null) {
                    km0 km0Var = new km0(this);
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    int i8 = eve.X5;
                    km0Var.x = new GradientDrawable(orientation, new int[]{eve.v0(null, i8, false), 0});
                    km0Var.y = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{eve.v0(null, i8, false), 0});
                    fwe.h(i8, null, km0Var);
                    int i9 = (int) (pm.m / pm.p);
                    FrameLayout frameLayout = new FrameLayout(this);
                    km0Var.addView(frameLayout, new FrameLayout.LayoutParams(-1, pm.M(176.0f) + pm.m));
                    p39 p39Var = new p39(this);
                    p39Var.f(R.raw.qr_code_logo, jq7.s1, jq7.s1, null);
                    p39Var.d();
                    p39Var.getAnimatedDrawable().G(1);
                    p39Var.setScaleType(ImageView.ScaleType.CENTER);
                    p39Var.setPadding(0, 0, 0, pm.M(14.0f));
                    frameLayout.addView(p39Var, f2i.d(-2, -2.0f, 17, 0.0f, i9, 0.0f, 0.0f));
                    p39Var.setOnClickListener(new jm0(km0Var));
                    FrameLayout frameLayout2 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    km0Var.f = scrollView;
                    pm.z3(scrollView, eve.v0(null, eve.m8, false));
                    scrollView.setPadding(0, pm.M(16.0f), 0, pm.M(16.0f));
                    scrollView.setClipToPadding(false);
                    km0Var.addView(scrollView, f2i.d(-1, -1.0f, 51, 27.0f, i9 + jq7.H2, 27.0f, 130.0f));
                    scrollView.addView(frameLayout2);
                    TextView textView = new TextView(this);
                    int i10 = eve.A6;
                    fwe.X(textView, i10, null);
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(49);
                    textView.setTypeface(pm.o());
                    textView.setText(md6.M0(2131743167, null));
                    frameLayout2.addView(textView, f2i.e(-2, -2, 49));
                    TextView textView2 = new TextView(this);
                    km0Var.a = textView2;
                    fwe.X(textView2, i10, null);
                    fwe.G(textView2, eve.D6, null);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setMovementMethod(new lm(b));
                    textView2.setGravity(49);
                    textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                    frameLayout2.addView(textView2, f2i.d(-2, -2.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                    ke keVar = new ke(this, b3);
                    km0Var.d = keVar;
                    keVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    keVar.setBackgroundDrawable(wue.f(eve.xi, 4.0f));
                    keVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    km0Var.addView(keVar, f2i.d(-2, 46.0f, 81, 0.0f, 0.0f, 0.0f, 45.0f));
                    keVar.setOnClickListener(new jm0(km0Var, this));
                    TextView textView3 = new TextView(this);
                    km0Var.b = textView3;
                    textView3.setGravity(17);
                    textView3.setTypeface(pm.o());
                    textView3.setTextColor(-1);
                    textView3.setTextSize(1, 14.0f);
                    keVar.addView(textView3, f2i.e(-2, -2, 17));
                    ke keVar2 = new ke((byte) 4, (Context) this, (Object) km0Var);
                    km0Var.c = keVar2;
                    keVar2.setWillNotDraw(false);
                    keVar2.setAlpha(0.0f);
                    keVar2.setScaleX(0.1f);
                    keVar2.setScaleY(0.1f);
                    keVar2.setVisibility(4);
                    r39 r39Var = new r39(keVar2);
                    km0Var.e = r39Var;
                    r39Var.d(null, true, false);
                    r39Var.o = -1;
                    keVar.addView(keVar2, f2i.e(36, 36, 17));
                    this.F0 = km0Var;
                    this.B0.addView(km0Var, f2i.c(-1.0f, -1));
                }
                km0 km0Var2 = this.F0;
                km0Var2.w = 0;
                km0Var2.n = pjdVar;
                km0Var2.s = i7;
                dsb dsbVar = pjdVar.document;
                if (dsbVar instanceof rsb) {
                    km0Var2.r = sc4.t(null, dsbVar);
                }
                if (km0Var2.getVisibility() != 0) {
                    km0Var2.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pjdVar.text);
                n57.b(spannableStringBuilder, pjdVar.entities, false, false, false, false, 0);
                km0Var2.a.setText(spannableStringBuilder);
                boolean z = pjdVar.document instanceof rsb;
                TextView textView4 = km0Var2.b;
                if (z) {
                    textView4.setText(md6.M0(2131743173, null).concat(String.format(Locale.US, " (%1$s)", pm.j0(pjdVar.document.size, false, false))));
                } else {
                    textView4.setText(md6.M0(2131743173, null));
                }
                jq7.f(km0Var2.s).b(km0Var2, jq7.a2);
                jq7.f(km0Var2.s).b(km0Var2, jq7.b2);
                jq7.f(km0Var2.s).b(km0Var2, jq7.Z1);
                org.telegram.messenger.a.t();
            }
        }
        A(false);
        org.telegram.messenger.a.J = Settings.canDrawOverlays(this);
        buf.a(this);
        ktf ktfVar = ktf.p1;
        if (ktfVar != null) {
            if (buf.d() != null) {
                buf.b();
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
                ktfVar.y();
            } else if (VoIPService.getSharedState() == null) {
                ktfVar.x0.b();
            }
            ktfVar.M0 = ((KeyguardManager) ktfVar.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
            if (buf.d() != null) {
                buf.d().getClass();
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 1) {
                    sharedInstance2.setVideoState(false, 2);
                }
            }
        } else if (buf.d() != null) {
            buf.d().getClass();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            if (sharedInstance3 != null && sharedInstance3.getVideoState(false) == 1) {
                sharedInstance3.setVideoState(false, 2);
            }
        }
        a0();
        HashMap hashMap = vna.n;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                una unaVar = ((vna) it.next()).f;
                if (unaVar != null) {
                    unaVar.b = false;
                }
            }
        }
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        ku kuVar = P1;
        if (kuVar != null) {
            kuVar.run();
            P1 = null;
        }
        rd7 w1 = rd7.w1(this.S);
        if (w1.A3.contains("SETUP_LOGIN_EMAIL") || w1.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
            Utilities.d.b(new vb7(rd7.w1(this.S), (byte) 5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #0 {Exception -> 0x012f, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:9:0x0018, B:11:0x00a1, B:15:0x00af, B:17:0x00be, B:19:0x00c2, B:20:0x012b, B:24:0x00cc, B:27:0x00d2, B:28:0x00db, B:30:0x00df, B:31:0x00e5, B:33:0x00e9, B:35:0x00f2, B:36:0x00f8, B:39:0x0102, B:40:0x010b, B:43:0x0111, B:45:0x0119, B:46:0x0122, B:48:0x0126, B:50:0x0030, B:52:0x0034, B:54:0x003e, B:55:0x0056, B:57:0x0062, B:59:0x007a, B:61:0x0086), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // aq2, zp2, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSaveInstanceState(Bundle bundle) {
        org.telegram.ui.ActionBar.e eVar;
        try {
            super.onSaveInstanceState(bundle);
            if (pm.S1()) {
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
                    if ((eVar instanceof ku1) && arguments != null) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "chat");
                        ku1 ku1Var = (ku1) eVar;
                        if (ku1Var.B4 && ku1Var.k4 == 0) {
                            bundle.putLong("topic_id", ku1Var.b());
                        }
                    } else if ((eVar instanceof ue5) && arguments != null) {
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
                    } else if ((eVar instanceof xi1) && arguments != null && arguments.getInt("step") == 0) {
                        bundle.putBundle("args", arguments);
                        bundle.putString("fragment", "channel");
                    } else if (eVar instanceof xaa) {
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
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r1 != null) goto L31;
     */
    @Override // vp4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        jm4 jm4Var;
        ch8 ch8Var;
        super.onStart();
        this.x1 = true;
        cc3 b = cc3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = true;
            for (int i = 0; i < arrayList.size(); i++) {
                bh8 bh8Var = (bh8) arrayList.get(i);
                if (bh8Var.c == 1 && (jm4Var = bh8Var.e) != null && !jm4Var.h && (ch8Var = jm4Var.m) != null) {
                    ch8Var.post(new of4(jm4Var, ch8Var, (byte) 15));
                }
            }
        }
        WeakReference weakReference = i4h.e;
        Activity activity = weakReference == null ? null : (Activity) weakReference.get();
        if (activity != null && activity != this) {
            i4h.z(activity);
        }
        if (i4h.b == null) {
            i4h.e = new WeakReference(this);
            try {
                if (TextUtils.isEmpty(i4h.d)) {
                    String a = xrh.a(this);
                    i4h.d = a;
                }
                n11 n11Var = new n11();
                c8a c8aVar = new c8a();
                c8aVar.b = new WeakReference(n11Var);
                i4h.c = c8aVar;
                String str = i4h.d;
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(str)) {
                    intent.setPackage(str);
                }
                if (!bindService(intent, c8aVar, 33)) {
                    i4h.c = null;
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        org.telegram.messenger.a.y = false;
        ad5.k(this);
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null) {
            vb5Var.j1();
        }
        vq9 vq9Var = vq9.T0;
        if (vq9Var != null) {
            vq9Var.L0 = false;
            vq9Var.v();
        }
    }

    @Override // vp4, android.app.Activity
    public final void onStop() {
        jm4 jm4Var;
        super.onStop();
        u65 u65Var = ryh.b;
        if (u65Var != null && u65Var.e == this && Build.VERSION.SDK_INT < 30) {
            u65 u65Var2 = ryh.b;
            if (!u65Var2.f) {
                u65Var2.c("AUTH_CANCELED");
                ryh.b.e();
            }
        }
        this.x1 = false;
        cc3 b = cc3.b();
        ArrayList arrayList = (ArrayList) b.c;
        if (this == ((LaunchActivity) b.f)) {
            b.a = false;
            ((seb) b.e).getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                bh8 bh8Var = (bh8) arrayList.get(i);
                byte b2 = bh8Var.c;
                yg8 yg8Var = bh8Var.a;
                if (b2 == 1 && (jm4Var = bh8Var.e) != null && !jm4Var.h && yg8Var.r0()) {
                    yg8Var.b();
                    bh8Var.e();
                }
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().h1();
        }
        i4h.z(this);
        org.telegram.messenger.a.y = true;
        ad5.k(this);
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null) {
            vb5Var.i1();
        }
        vq9 vq9Var = vq9.T0;
        if (vq9Var != null) {
            vq9Var.L0 = true;
            vq9Var.v();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        this.k1 = false;
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        ((seb) cc3.b().e).g();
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
                ((org.telegram.ui.ActionBar.e) op1.n(1, actionBarLayout.Y0)).onUserLeaveHint();
            }
            m6 m6Var = actionBarLayout.K;
            if (m6Var != null) {
                m6Var.onUserLeaveHint();
            }
        }
    }

    public final void p0(int i, String str, String str2, o11 o11Var) {
        if (o11Var != null) {
            o11Var.d();
        }
        rd7 w1 = rd7.w1(i);
        w1.e2().Q(str, null, new x26((byte) 0, i, this, w1, o11Var, str2));
    }

    public final void q0(long[] jArr, boolean z) {
        boolean z2;
        w3b a;
        long[] jArr2 = jArr;
        int i = 0;
        while (true) {
            if (i >= jArr2.length) {
                z2 = true;
                break;
            }
            w8d b2 = rd7.w1(this.S).b2(Long.valueOf(jArr2[i]));
            if (b2 != null && !b2.stories_hidden) {
                z2 = false;
                break;
            }
            i++;
        }
        org.telegram.ui.ActionBar.e R = R();
        if (R != null) {
            o3b S1 = rd7.w1(this.S).S1();
            ArrayList arrayList = new ArrayList(z2 ? S1.h : S1.g);
            boolean z3 = z2;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!z3) {
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < jArr2.length; i2++) {
                    w8d b22 = rd7.w1(this.S).b2(Long.valueOf(jArr2[i2]));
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
                    i4 = zlg.f(i4, 1, jArr2[i4], arrayList3);
                }
            } else {
                while (i4 < jArr2.length) {
                    i4 = zlg.f(i4, 1, jArr2[i4], arrayList2);
                }
            }
            if (!arrayList3.isEmpty() && z) {
                rd7 w1 = rd7.w1(this.S);
                int[] iArr = {arrayList3.size()};
                vt5 vt5Var = new vt5(this, iArr, jArr2, (byte) 10);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    long longValue = ((Long) arrayList3.get(i5)).longValue();
                    qme qmeVar = new qme();
                    r2c n1 = w1.n1(longValue);
                    qmeVar.peer = n1;
                    if (n1 instanceof z2c) {
                        iArr[0] = iArr[0] - 1;
                    } else {
                        ConnectionsManager.getInstance(this.S).sendRequest(qmeVar, new r97((Object) w1, longValue, (Object) vt5Var, (byte) 3));
                    }
                }
                return;
            }
            long e = yhf.h(this.S).e();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                long n = pth.n(((nmc) arrayList.get(i6)).peer);
                if (n != e && !arrayList2.contains(Long.valueOf(n)) && S1.K(n)) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (R instanceof dk3) {
                try {
                    a = w3b.a(((dk3) R).I0.h);
                } catch (Exception unused) {
                }
                w3b w3bVar = a;
                R.getOrCreateStoryViewer().z();
                R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, w3bVar, false);
            }
            a = null;
            w3b w3bVar2 = a;
            R.getOrCreateStoryViewer().z();
            R.getOrCreateStoryViewer().K(this, null, arrayList2, 0, null, null, w3bVar2, false);
        }
    }

    public final void r0(int i, long j, boolean z) {
        i0d i0dVar;
        g3b g3bVar;
        g3b z2;
        n57 f;
        n57 f2;
        i0d i0dVar2;
        o3b S1 = rd7.w1(this.S).S1();
        nmc x = S1.x(j);
        w3b w3bVar = null;
        if (x != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= x.stories.size()) {
                    i0dVar2 = null;
                    break;
                } else {
                    if (x.stories.get(i2).id == i) {
                        i0dVar2 = x.stories.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (i0dVar2 != null) {
                i0dVar2.dialogId = j;
                org.telegram.ui.ActionBar.e R = R();
                if (R != null) {
                    if (R instanceof dk3) {
                        try {
                            w3bVar = w3b.a(((dk3) R).I0.h);
                        } catch (Exception unused) {
                        }
                    }
                    w3b w3bVar2 = w3bVar;
                    R.getOrCreateStoryViewer().z();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(i0dVar2.dialogId));
                    if (z) {
                        R.getOrCreateStoryViewer().z1 = true;
                    }
                    R.getOrCreateStoryViewer().K(this, i0dVar2, arrayList, 0, null, x, w3bVar2, false);
                    return;
                }
                return;
            }
            i0dVar = i0dVar2;
        } else {
            i0dVar = null;
        }
        if (i0dVar == null) {
            g3b z3 = S1.z(0, -1, j, true);
            if (z3 == null || (f2 = z3.f(i)) == null) {
                z3 = null;
            } else {
                i0dVar = f2.l;
            }
            if (i0dVar != null || (z2 = S1.z(1, -1, j, true)) == null || (f = z2.f(i)) == null) {
                g3bVar = z3;
            } else {
                i0dVar = f.l;
                g3bVar = z2;
            }
            if (i0dVar != null && g3bVar != null) {
                i0dVar.dialogId = j;
                org.telegram.ui.ActionBar.e R2 = R();
                if (R2 == null) {
                    return;
                }
                if (R2 instanceof dk3) {
                    try {
                        w3bVar = w3b.a(((dk3) R2).I0.h);
                    } catch (Exception unused2) {
                    }
                }
                w3b w3bVar3 = w3bVar;
                R2.getOrCreateStoryViewer().z();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(i0dVar.dialogId));
                if (z) {
                    R2.getOrCreateStoryViewer().z1 = true;
                }
                R2.getOrCreateStoryViewer().K(this, i0dVar, arrayList2, 0, g3bVar, null, w3bVar3, false);
                return;
            }
        }
        tme tmeVar = new tme();
        tmeVar.peer = rd7.w1(this.S).n1(j);
        tmeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.S).sendRequest(tmeVar, new v26(this, i, j, z));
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
    @Override // xj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(dk3 dk3Var, ArrayList arrayList, final CharSequence charSequence, boolean z, boolean z2, int i, final int i2, n6f n6fVar) {
        ku1 ku1Var;
        final ku1 ku1Var2;
        CharSequence charSequence2;
        boolean z3;
        n57 n57Var;
        ku1 ku1Var3;
        long j;
        long j2;
        l5 l5Var;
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
        a9c a9cVar;
        String str;
        LaunchActivity launchActivity3;
        ?? r10;
        final LaunchActivity launchActivity4 = this;
        final ArrayList arrayList5 = arrayList;
        final int currentAccount = dk3Var != null ? dk3Var.getCurrentAccount() : launchActivity4.S;
        Uri uri = launchActivity4.b0;
        boolean z10 = true;
        boolean z11 = false;
        if (uri != null) {
            ArrayList arrayList6 = launchActivity4.a0 != null ? new ArrayList(launchActivity4.a0) : null;
            bf bfVar = new bf(3, null, launchActivity4);
            u6a.B(currentAccount).P(((gg7) arrayList5.get(0)).a, launchActivity4.b0, launchActivity4.a0, new q26(launchActivity4, currentAccount, dk3Var, z, arrayList6, uri, bfVar));
            try {
                bfVar.r(300L);
            } catch (Exception unused) {
            }
            launchActivity3 = launchActivity4;
            r10 = 0;
        } else {
            dk3 dk3Var2 = dk3Var;
            final boolean z12 = dk3Var2 == null || dk3Var2.O2 || z2;
            int i7 = i != 0 ? i : dk3Var2 == null ? 0 : dk3Var2.P2;
            boolean z13 = dk3Var2 != null && dk3Var2.R2;
            if (arrayList5.size() <= 1) {
                long j3 = ((gg7) arrayList5.get(0)).a;
                Bundle m = sr2.m("scrollToTopOnResume", true);
                if (!pm.S1()) {
                    jq7.f(currentAccount).k(jq7.s, new Object[0]);
                }
                if (pth.B(j3)) {
                    m.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (pth.D(j3)) {
                    m.putLong("user_id", j3);
                } else {
                    m.putLong("chat_id", -j3);
                }
                if (rd7.w1(currentAccount).C(m, dk3Var2, null, null)) {
                    ku1 ku1Var4 = new ku1(m);
                    dp4.a(ku1Var4, (gg7) arrayList5.get(0));
                    ku1Var = ku1Var4;
                }
                return false;
            }
            ku1Var = null;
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
                if (sk.h(launchActivity4, launchActivity4.S, ((gg7) arrayList5.get(i8)).a, size2 > 1)) {
                    return false;
                }
            }
            if (n6fVar != null) {
                n6fVar.removeSelfFromStack();
            }
            ArrayList arrayList11 = launchActivity4.e0;
            if (arrayList11 != null && arrayList11.size() == 1) {
                ArrayList arrayList12 = launchActivity4.h0;
                if (!arrayList12.isEmpty()) {
                    ea8 ea8Var = new ea8((org.telegram.ui.ActionBar.e) b50.g(1, arrayList12), null, null, launchActivity4.f0, null, null, null, null, null);
                    ku1Var2 = ku1Var;
                    final int i9 = i7;
                    ea8Var.D1 = new j22() { // from class: r26
                        @Override // j22
                        public final void o(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z14, int i10, long j4) {
                            n57 n57Var2;
                            xvb g;
                            a9c a9cVar2;
                            String str2 = LaunchActivity.I1;
                            ku1 ku1Var5 = ku1Var2;
                            if (ku1Var5 != null) {
                                ((ActionBarLayout) LaunchActivity.this.O()).U(ku1Var5, true, false);
                            }
                            l5 a = l5.a(yhf.w0);
                            int i11 = a.a;
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList13 = arrayList5;
                                if (i12 >= arrayList13.size()) {
                                    return;
                                }
                                long j5 = ((gg7) arrayList13.get(i12)).a;
                                long j6 = ((gg7) arrayList13.get(i12)).b;
                                if (j6 == 0 || (g = rd7.w1(i11).m4.g(-j5, j6)) == null || (a9cVar2 = g.topicStartMessage) == null) {
                                    n57Var2 = null;
                                } else {
                                    n57Var2 = new n57(i11, a9cVar2, false, false);
                                    n57Var2.p = true;
                                }
                                n57 n57Var3 = n57Var2;
                                int i13 = i9;
                                int i14 = i10 != 0 ? i10 : i13;
                                int i15 = i2;
                                s6a e = s6a.e(tL_userContact_old2, j5, n57Var3, n57Var3, null, null, z14, i14, i15);
                                CharSequence charSequence11 = charSequence;
                                if (TextUtils.isEmpty(charSequence11)) {
                                    e.Q = 0L;
                                }
                                e.L = false;
                                u6a.B(currentAccount).q0(e);
                                if (!TextUtils.isEmpty(charSequence11)) {
                                    u6a.Z(a, charSequence11, j5, 0L, z12, i10 != 0 ? i10 : i13, i15);
                                }
                                i12++;
                            }
                        }

                        @Override // j22
                        public final void k(ArrayList arrayList13, String str2, boolean z14, int i10, long j4, boolean z15) {
                        }
                    };
                    ((org.telegram.ui.ActionBar.e) b50.g(1, arrayList12)).showDialog(ea8Var);
                    launchActivity3 = launchActivity4;
                    ku1 ku1Var5 = ku1Var2;
                    if (dk3Var != null && ku1Var5 == null && !z10) {
                        dk3Var.finishFragment();
                    }
                    r10 = 0;
                }
            }
            ku1Var2 = ku1Var;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence2 = charSequence;
            } else {
                launchActivity4.X = charSequence;
                charSequence2 = null;
            }
            Object[] objArr = dk3Var2 != null && dk3Var2.G3();
            if (objArr != false) {
                ArrayList arrayList13 = dk3Var2.I2;
                ArrayList arrayList14 = new ArrayList();
                if (arrayList13 != null) {
                    int size3 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList13.get(i10);
                        i10++;
                        vp6 vp6Var = (vp6) obj;
                        t6a t6aVar = new t6a();
                        boolean z14 = vp6Var.b;
                        if (z14 || (str = vp6Var.h) == null) {
                            String str2 = vp6Var.I;
                            if (str2 != null) {
                                t6aVar.c = str2;
                            }
                        } else {
                            t6aVar.c = str;
                        }
                        t6aVar.e = vp6Var.c;
                        t6aVar.f = vp6Var.g;
                        t6aVar.o = z14;
                        t6aVar.p = vp6Var.d();
                        t6aVar.q = vp6Var.i();
                        boolean z15 = z11;
                        t6aVar.z = vp6Var.m;
                        t6aVar.A = vp6Var.P;
                        CharSequence charSequence11 = vp6Var.a;
                        t6aVar.d = charSequence11 != null ? charSequence11.toString() : null;
                        t6aVar.i = vp6Var.n;
                        t6aVar.j = vp6Var.r;
                        t6aVar.h = vp6Var.x;
                        t6aVar.k = vp6Var.s;
                        t6aVar.r = vp6Var.L;
                        t6aVar.x = vp6Var.c();
                        arrayList14.add(t6aVar);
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
                    ArrayList Z = ut6.e0(launchActivity4.S).Z(charSequenceArr, z16, true);
                    CharSequence charSequence13 = charSequenceArr[z16 ? 1 : 0];
                    String charSequence14 = charSequence13 == null ? null : charSequence13.toString();
                    for (int i11 = 0; i11 < launchActivity4.Y.size(); i11++) {
                        t6a t6aVar2 = (t6a) launchActivity4.Y.get(i11);
                        if (i11 == 0) {
                            t6aVar2.d = charSequence14;
                            t6aVar2.i = Z;
                        } else {
                            t6aVar2.d = null;
                            t6aVar2.i = null;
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
                long j4 = ((gg7) arrayList5.get(i12)).a;
                long j5 = ((gg7) arrayList5.get(i12)).b;
                l5 a = l5.a(yhf.w0);
                int i13 = a.a;
                if (j5 != 0) {
                    z3 = z17;
                    xvb g = rd7.w1(i13).m4.g(-j4, j5);
                    if (g != null && (a9cVar = g.topicStartMessage) != null) {
                        n57 n57Var2 = new n57(i13, a9cVar, false, false);
                        n57Var2.p = true;
                        n57Var = n57Var2;
                        if (ku1Var2 == null) {
                            ((ActionBarLayout) launchActivity4.O()).U(ku1Var2, dk3Var2 != null, dk3Var2 == null || launchActivity4.V != null || ((arrayList4 = launchActivity4.Y) != null && arrayList4.size() > 0));
                            boolean z18 = dk3Var2 != null;
                            String str3 = launchActivity4.V;
                            if (str3 == null || j5 != 0 || objArr == true) {
                                ArrayList arrayList15 = launchActivity4.Y;
                                if (arrayList15 == null || arrayList15.size() <= 0 || j5 != 0 || objArr == true) {
                                    boolean z19 = z13;
                                    z3 = z18;
                                    CharSequence charSequence16 = charSequence15;
                                    i3 = i13;
                                    ku1Var3 = ku1Var2;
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
                                        l5Var = a;
                                        u6a.V(l5Var, arrayList16, arrayList16, null, charSequence8, null, j2, n57Var, n57Var, z12, i7);
                                        z13 = z19;
                                        charSequence15 = charSequence8;
                                    } else {
                                        j2 = j4;
                                        l5Var = a;
                                        ArrayList arrayList17 = launchActivity4.Y;
                                        if (arrayList17 == null || arrayList17.size() <= 0) {
                                            z13 = z19;
                                        } else {
                                            CharSequence charSequence19 = launchActivity4.X;
                                            if (charSequence19 != null && charSequence19.length() <= 1024) {
                                                CharSequence[] charSequenceArr2 = {launchActivity4.X};
                                                ((t6a) launchActivity4.Y.get(0)).i = ut6.e0(launchActivity4.S).Z(charSequenceArr2, false, true);
                                                ((t6a) launchActivity4.Y.get(0)).d = charSequenceArr2[0].toString();
                                                launchActivity4.X = null;
                                            }
                                            ArrayList arrayList18 = launchActivity4.Y;
                                            int i14 = i7;
                                            n57 n57Var3 = n57Var;
                                            u6a.W(l5Var, arrayList18, j2, n57Var3, n57Var, null, null, z19, arrayList18.size() > 1, null, null, z12, i14, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                            j2 = j2;
                                            z13 = z19;
                                            i7 = i14;
                                            n57Var = n57Var3;
                                        }
                                        charSequence15 = charSequence16;
                                    }
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    ArrayList arrayList19 = launchActivity4.Y;
                                    CharSequence charSequence20 = (charSequence2 == null || charSequence2.length() == 0) ? launchActivity4.X : charSequence2;
                                    boolean z20 = z13;
                                    ArrayList c6 = ku1.c6(arrayList19, ku1Var2.B(), charSequence20);
                                    if (c6.isEmpty()) {
                                        z3 = z18;
                                        charSequence9 = charSequence15;
                                        i3 = i13;
                                        z9 = false;
                                        ku1Var3 = ku1Var2;
                                        j = j5;
                                        charSequence10 = null;
                                    } else {
                                        if (ku1Var2.getParentActivity() != null) {
                                            boolean[] zArr = new boolean[c6.size()];
                                            Arrays.fill(zArr, true);
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            PhotoViewer.s0().U1(null, ku1Var2, ku1Var2.Na);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            ArrayList arrayList20 = new ArrayList(c6);
                                            int size4 = c6.size() - 1;
                                            rs1 rs1Var = new rs1(ku1Var2, c6, zArr);
                                            i3 = i13;
                                            ku1 ku1Var6 = ku1Var2;
                                            j = j5;
                                            s0.p1(arrayList20, size4, 0, false, rs1Var, ku1Var6);
                                            ku1Var3 = ku1Var6;
                                            charSequence10 = null;
                                        } else {
                                            z3 = z18;
                                            charSequence9 = charSequence15;
                                            i3 = i13;
                                            ku1Var3 = ku1Var2;
                                            j = j5;
                                            charSequence10 = null;
                                            ku1Var3.N6(charSequence20, null);
                                            ku1Var3.Nb(0, c6, false, false);
                                            ku1Var3.K4();
                                        }
                                        z9 = true;
                                    }
                                    if (z9) {
                                        launchActivity4.X = charSequence10;
                                    }
                                    charSequence15 = charSequence9;
                                    j2 = j4;
                                    l5Var = a;
                                    z7 = false;
                                    z8 = z9;
                                    z13 = z20;
                                }
                            } else {
                                ku1Var2.Qa(launchActivity4.X, str3);
                                launchActivity4.X = null;
                                z3 = z18;
                                j2 = j4;
                                i3 = i13;
                                z7 = true;
                                z8 = false;
                                ku1Var3 = ku1Var2;
                                l5Var = a;
                                j = j5;
                            }
                            z4 = z13;
                            z6 = z7;
                            z5 = z8;
                        } else {
                            ku1Var3 = ku1Var2;
                            j = j5;
                            CharSequence charSequence21 = charSequence15;
                            j2 = j4;
                            l5Var = a;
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
                                u6a.V(l5Var, arrayList21, arrayList21, null, charSequence3, null, j2, n57Var, n57Var, z12, i7);
                                charSequence15 = charSequence3;
                            } else {
                                charSequence15 = charSequence21;
                            }
                            if (launchActivity4.Y != null) {
                                CharSequence charSequence24 = launchActivity4.X;
                                if (charSequence24 != null && charSequence24.length() <= 1024) {
                                    CharSequence[] charSequenceArr3 = {launchActivity4.X};
                                    ((t6a) launchActivity4.Y.get(0)).i = ut6.e0(launchActivity4.S).Z(charSequenceArr3, false, true);
                                    ((t6a) launchActivity4.Y.get(0)).d = charSequenceArr3[0].toString();
                                    launchActivity4.X = null;
                                }
                                ArrayList arrayList22 = launchActivity4.Y;
                                int i15 = i7;
                                n57 n57Var4 = n57Var;
                                boolean z21 = z13;
                                u6a.W(l5Var, arrayList22, j2, n57Var4, n57Var, null, null, z21, arrayList22.size() > 1, null, null, z12, i15, i2, false, null, null, 0L, false, 0L, 0L, null, null, false);
                                j2 = j2;
                                z4 = z21;
                                i7 = i15;
                                n57Var = n57Var4;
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
                            u6a.V(l5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence25, launchActivity4.c0, j2, n57Var, n57Var, z12, i7);
                            charSequence5 = charSequence25;
                        } else {
                            charSequence5 = charSequence15;
                        }
                        l5 l5Var2 = l5Var;
                        if (launchActivity4.W != null) {
                            File file = new File(launchActivity4.W);
                            if (file.exists()) {
                                rsb rsbVar = new rsb();
                                rsbVar.file_reference = new byte[0];
                                rsbVar.dc_id = TLObject.FLAG_31;
                                rsbVar.id = yda.p();
                                rsbVar.user_id = yhf.h(i3).e();
                                rsbVar.mime_type = "audio/ogg";
                                rsbVar.date = ConnectionsManager.getInstance(i3).getCurrentTime();
                                rsbVar.size = (int) file.length();
                                gsb gsbVar = new gsb();
                                gsbVar.voice = true;
                                byte[] waveform = MediaController.getWaveform(file.getAbsolutePath());
                                gsbVar.waveform = waveform;
                                if (waveform != null) {
                                    gsbVar.flags |= 4;
                                }
                                rsbVar.attributes.add(gsbVar);
                                i4 = 0;
                                CharSequence[] charSequenceArr4 = {launchActivity4.X};
                                ArrayList Z2 = ut6.e0(launchActivity4.S).Z(charSequenceArr4, false, true);
                                u6a B = u6a.B(i3);
                                String absolutePath = file.getAbsolutePath();
                                CharSequence charSequence26 = charSequenceArr4[0];
                                long j6 = j2;
                                n57 n57Var5 = n57Var;
                                int i16 = i7;
                                s6a b = s6a.b(rsbVar, null, absolutePath, j6, n57Var5, n57Var, charSequence26 == null ? null : charSequence26.toString(), Z2, null, null, z12, i16, i2, 0, null, null, false);
                                j2 = j6;
                                n57Var = n57Var5;
                                i7 = i16;
                                B.q0(b);
                                if (launchActivity4.X != null) {
                                    launchActivity4.X = null;
                                }
                                long j7 = j;
                                charSequence6 = launchActivity4.X;
                                launchActivity = launchActivity4;
                                if (charSequence6 != null) {
                                    i5 = i4;
                                    D0(l5Var2, dk3Var2, charSequence6, j2, n57Var, j7, z12, i7, i2);
                                } else {
                                    i5 = i4;
                                }
                                arrayList3 = launchActivity.e0;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    i6 = i5;
                                    while (i6 < launchActivity.e0.size()) {
                                        w8d w8dVar = (w8d) launchActivity.e0.get(i6);
                                        u6a B2 = u6a.B(currentAccount);
                                        long j8 = j2;
                                        n57 n57Var6 = n57Var;
                                        s6a e = s6a.e(w8dVar, j8, n57Var6, n57Var, null, null, z12, i7, i2);
                                        j2 = j8;
                                        n57Var = n57Var6;
                                        B2.q0(e);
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
                                    D0(l5Var2, dk3Var, charSequence7, j2, n57Var, j7, z12, i7, i2);
                                }
                                i12++;
                                dk3Var2 = dk3Var;
                                arrayList5 = arrayList;
                                charSequence2 = charSequence7;
                                ku1Var2 = ku1Var3;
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
                        dk3Var2 = dk3Var;
                        arrayList5 = arrayList;
                        charSequence2 = charSequence7;
                        ku1Var2 = ku1Var3;
                        launchActivity4 = launchActivity2;
                        z13 = z4;
                        z17 = z22;
                        charSequence15 = charSequence5;
                    }
                } else {
                    z3 = z17;
                }
                n57Var = null;
                if (ku1Var2 == null) {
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
                u6a.V(l5Var, launchActivity4.Z, launchActivity4.d0, launchActivity4.a0, charSequence252, launchActivity4.c0, j2, n57Var, n57Var, z12, i7);
                charSequence5 = charSequence252;
                l5 l5Var22 = l5Var;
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
                dk3Var2 = dk3Var;
                arrayList5 = arrayList;
                charSequence2 = charSequence7;
                ku1Var2 = ku1Var3;
                launchActivity4 = launchActivity2;
                z13 = z4;
                z17 = z222;
                charSequence15 = charSequence5;
            }
            z10 = z17;
            launchActivity3 = launchActivity4;
            ku1 ku1Var52 = ku1Var2;
            if (dk3Var != null) {
                dk3Var.finishFragment();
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

    public final void s0(i1d i1dVar, qbd qbdVar, dve dveVar) {
        int i = dveVar.j0;
        cve d = dveVar.d(i1dVar, this.S, 0);
        dveVar.d0 = dveVar.c0;
        dveVar.u(d.a);
        d.s = qbdVar;
        u0(new oxe(dveVar, i != dveVar.j0, 0, false, false));
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        pm.g = -10;
        pm.h = -10;
        pm.i = null;
        super.setRequestedOrientation(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(final int i, int i2, final jlb jlbVar, final int i3, xvb xvbVar, final Runnable runnable, final String str, final Integer num, final byte[] bArr, final int i4, final ArrayList arrayList, final int i5) {
        final int i6;
        xvb xvbVar2;
        ArrayList arrayList2;
        if (xvbVar == null) {
            i6 = i2;
            xvbVar2 = rd7.w1(i).m4.g(jlbVar.id, i6);
        } else {
            i6 = i2;
            xvbVar2 = xvbVar;
        }
        if (xvbVar2 == null) {
            tae taeVar = new tae();
            taeVar.peer = rd7.w1(this.S).n1(-jlbVar.id);
            taeVar.topics.add(Integer.valueOf(i6));
            ConnectionsManager.getInstance(i).sendRequest(taeVar, new RequestDelegate() { // from class: e26
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    String str2 = LaunchActivity.I1;
                    final LaunchActivity launchActivity = LaunchActivity.this;
                    final int i7 = i;
                    final jlb jlbVar2 = jlbVar;
                    final int i8 = i6;
                    final int i9 = i3;
                    final Runnable runnable2 = runnable;
                    final String str3 = str;
                    final Integer num2 = num;
                    final byte[] bArr2 = bArr;
                    final int i10 = i4;
                    final ArrayList arrayList3 = arrayList;
                    final int i11 = i5;
                    pm.h3(new Runnable() { // from class: j26
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = LaunchActivity.I1;
                            if (bvbVar == null) {
                                gnd gndVar = (gnd) tLObject;
                                xj6 xj6Var = new xj6();
                                for (int i12 = 0; i12 < gndVar.messages.size(); i12++) {
                                    xj6Var.k(gndVar.messages.get(i12).id, gndVar.messages.get(i12));
                                }
                                int i13 = i7;
                                rd7.w1(i13).o4(gndVar.users, false);
                                rd7.w1(i13).h4(gndVar.chats, false);
                                t5f t5fVar = rd7.w1(i13).m4;
                                jlb jlbVar3 = jlbVar2;
                                t5fVar.v(jlbVar3.id, gndVar.topics, xj6Var, false, 2, -1);
                                t5f t5fVar2 = rd7.w1(i13).m4;
                                long j = jlbVar3.id;
                                int i14 = i8;
                                LaunchActivity.this.t0(i13, i14, jlbVar3, i9, t5fVar2.g(j, i14), runnable2, str3, num2, bArr2, i10, arrayList3, i11);
                            }
                        }
                    });
                }
            });
            return;
        }
        ArrayList arrayList3 = this.h0;
        org.telegram.ui.ActionBar.e eVar = !arrayList3.isEmpty() ? (org.telegram.ui.ActionBar.e) b50.g(1, arrayList3) : null;
        if (eVar instanceof ku1) {
            ku1 ku1Var = (ku1) eVar;
            if (ku1Var.a() == (-jlbVar.id) && ku1Var.B4 && ku1Var.b() == xvbVar2.id) {
                if (str != null) {
                    ku1Var.Yb(i3, i5, str);
                }
                ku1Var.p8 = num;
                ku1Var.Eb(i3, i4, true, 0, true, 0, null, null, null);
                if (runnable == null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jlbVar.id);
        if (i3 != xvbVar2.id) {
            bundle.putInt("message_id", Math.max(1, i3));
        }
        if (num != null) {
            bundle.putInt("task_id", num.intValue());
        }
        ku1 ku1Var2 = new ku1(bundle);
        if (arrayList.isEmpty()) {
            lgc lgcVar = new lgc();
            lgcVar.id = 1;
            lgcVar.action = new k9c();
            arrayList2 = arrayList;
            arrayList2.add(new n57(i, lgcVar, false, false));
        } else {
            arrayList2 = arrayList;
        }
        ku1Var2.cc(arrayList2, jlbVar, i3, xvbVar2.read_inbox_max_id, xvbVar2.read_outbox_max_id, xvbVar2);
        if (i3 != xvbVar2.id) {
            if (str != null) {
                ku1Var2.Yb(i3, i5, str);
            } else {
                ku1Var2.p8 = num;
                ku1Var2.k8 = i3;
            }
            ku1Var2.Eb(i3, i4, true, 0, true, 0, null, null, null);
        }
        u0(ku1Var2);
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
    @Override // xj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(dk3 dk3Var) {
        s5b l;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = this.Y;
        if (arrayList == null || arrayList.isEmpty()) {
            String str = this.V;
            if (str != null) {
                vp6 vp6Var = new vp6(0, str, 0, true, 0, 0);
                try {
                    Bitmap q = u6a.q(1, str);
                    File file = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            q.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            vp6Var.c = file.getAbsolutePath();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                xc4.g(th, true);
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
                l = s5b.l(vp6Var);
            }
            l = null;
        } else {
            ArrayList c6 = ku1.c6(this.Y, false, null);
            if (!c6.isEmpty()) {
                l = s5b.l((vp6) c6.get(0));
            }
            l = null;
        }
        if (l == null) {
            return false;
        }
        dz n = rd7.w1(this.S).S1().n();
        if (n != null && n.a(this.S, 1)) {
            dk3Var.showDialog(new u56(n.b(), this.S, null, this, dk3Var));
            return false;
        }
        l.o = true;
        l.M = false;
        e9b.D(this, this.S).S(null, l, 0L);
        dk3Var.finishFragment();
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
                h24 v = this.s0.v();
                if (v != null && v.sheetsStack != null) {
                    for (int i3 = 0; i3 < v.sheetsStack.size(); i3++) {
                        if (v.sheetsStack.get(i3).s()) {
                            v.sheetsStack.get(i3);
                        }
                    }
                }
                w26 w26Var = new w26(this, b);
                w8d b2 = rd7.w1(this.S).b2(Long.valueOf(j));
                if (b2 != null) {
                    w26Var.a(b2);
                    return;
                } else {
                    hg7.c0(this.S).a.b(new ge2((Object) this, j, (Object) w26Var, (byte) 29));
                    return;
                }
            }
            if (arrayList.get(i) instanceof xx0) {
                xx0 xx0Var = (xx0) arrayList.get(i);
                if (xx0Var.isShowing() && xx0Var.M == j) {
                    return;
                }
            }
            i++;
        }
    }

    public final void x0(Long l, y06 y06Var, o11 o11Var, nb2 nb2Var) {
        xy6 I0 = rd7.w1(this.S).I0();
        if (o11Var != null) {
            o11Var.d();
        }
        I0.B(l.longValue(), new s75(this, o11Var, y06Var, I0, l, nb2Var, (byte) 2));
    }

    public final void y0(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final boolean z, final Integer num, final Long l, final Long l2, final Integer num2, final String str13, final HashMap hashMap, final String str14, final String str15, final String str16, final String str17, final qbd qbdVar, final String str18, final String str19, final String str20, final String str21, final boolean z2, final String str22, final int i2, final int i3, final String str23, final String str24, final String str25, String str26, final String str27, final o11 o11Var, final boolean z3, final int i4, final int i5, final int i6, final boolean z4, final String str28, final w8d w8dVar, final y06 y06Var, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final String str29, final boolean z12) {
        r9e r9eVar = new r9e();
        yxb yxbVar = new yxb();
        yxbVar.bot_id = rd7.w1(i).u1(w8dVar);
        yxbVar.short_name = str26;
        r9eVar.app = yxbVar;
        ConnectionsManager.getInstance(i).sendRequest(r9eVar, new RequestDelegate() { // from class: q16
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                String str30 = LaunchActivity.I1;
                final o11 o11Var2 = o11Var;
                if (o11Var2 != null) {
                    o11Var2.b();
                }
                final LaunchActivity launchActivity = LaunchActivity.this;
                final int i7 = i;
                final boolean z13 = z3;
                final boolean z14 = z7;
                final boolean z15 = z8;
                final boolean z16 = z9;
                if (bvbVar == null) {
                    final mld mldVar = (mld) tLObject;
                    final y06 y06Var2 = y06Var;
                    final w8d w8dVar2 = w8dVar;
                    final String str31 = str27;
                    final boolean z17 = z6;
                    final boolean z18 = z5;
                    pm.h3(new Runnable() { // from class: h26
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str32 = LaunchActivity.I1;
                            y06Var2.run();
                            AtomicBoolean atomicBoolean = new AtomicBoolean();
                            LaunchActivity launchActivity2 = LaunchActivity.this;
                            ArrayList arrayList = launchActivity2.h0;
                            e eVar = (arrayList == null || arrayList.isEmpty()) ? null : (e) b50.g(1, arrayList);
                            int i8 = i7;
                            w8d w8dVar3 = w8dVar2;
                            mld mldVar2 = mldVar;
                            String str33 = str31;
                            boolean z19 = z14;
                            boolean z20 = z15;
                            boolean z21 = z16;
                            boolean z22 = z13;
                            k26 k26Var = new k26(launchActivity2, eVar, i8, w8dVar3, mldVar2, atomicBoolean, str33, z19, z20, z21, z22);
                            if (z17) {
                                k26Var.run();
                                return;
                            }
                            if (mldVar2.inactive && z18) {
                                ik3 ik3Var = new ik3(k26Var, (byte) 22);
                                o11 o11Var3 = o11Var2;
                                mlf.f(launchActivity2, ik3Var, o11Var3 != null ? new rw5(o11Var3, (byte) 3) : null);
                            } else if (mldVar2.request_write_access || z22) {
                                sk.n(eVar, atomicBoolean, w8dVar3, k26Var);
                            } else {
                                k26Var.run();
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
                final qbd qbdVar2 = qbdVar;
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
                pm.h3(new Runnable() { // from class: g26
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
                        qbd qbdVar3 = qbdVar2;
                        String str77 = str49;
                        String str78 = str50;
                        String str79 = str51;
                        String str80 = str52;
                        boolean z27 = z20;
                        String str81 = str53;
                        boolean z28 = i12;
                        launchActivity2.C0(i13, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, z26, num5, l5, l6, num6, str72, hashMap3, str73, str74, str75, str76, qbdVar3, str77, str78, str79, str80, z27, str81, z28 ? 1 : 0, i8, str54, str55, str56, null, null, o11Var2, z13, i9, false, i10, i11, null, null, z22, str57, z14, z15, z16, z23, z24, str58, null, z25, null);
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
        ofArgb.addUpdateListener(new u26(this, (byte) 1));
        this.F1.addListener(new so(this, i, (byte) 5));
        this.F1.setInterpolator(q33.h);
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

    @Override // dm5
    public final void e(int[] iArr) {
    }
}
