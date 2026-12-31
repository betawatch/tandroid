// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ua7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        wue wueVar;
        boolean z;
        int i;
        float f;
        jt4 jt4Var = (jt4) this.c;
        mt4 mt4Var = (mt4) this.d;
        TextView textView = mt4Var.n;
        aa6 aa6Var = (aa6) this.e;
        wue wueVar2 = (wue) this.f;
        gjd gjdVar = jt4Var.k1;
        bnc bncVar = gjdVar.assigned_to;
        long n = bncVar == null ? 0L : nth.n(bncVar);
        uu uuVar = new uu((Object) jt4Var, n, (byte) 15);
        if (mt4Var.w == n) {
            wueVar = wueVar2;
        } else {
            mt4Var.w = n;
            boolean isLaidOut = mt4Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = mt4Var.s;
            mt4Var.s = null;
            mt4Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(t43.h).withEndAction(new hh4(mt4Var, view, (byte) 20)).start();
                } else {
                    mt4Var.removeView(view);
                }
            }
            if (n != 0) {
                TLObject f2 = gg7.w1(this.b).f2(n);
                String k = f2 instanceof s8d ? iif.k((s8d) f2, true) : f2 instanceof iqb ? ((iqb) f2).title : "";
                int M = pm.M(16.0f);
                int M2 = pm.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(mt4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                mt4Var.r = gradientDrawable;
                String str = k;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = mt4Var.r;
                int[] iArr = mt4Var.P;
                z = isLaidOut;
                wueVar = wueVar2;
                gradientDrawable2.setColor(en2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(mt4Var.r);
                linearLayout.setOnClickListener(new dg3(uuVar, (byte) 23));
                wf0 wf0Var = new wf0(mt4Var.getContext());
                wf0Var.setRoundRadius(M / 2);
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.n(f2);
                wf0Var.g(f2, nd0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(wf0Var, layoutParams);
                TextView textView2 = new TextView(mt4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-pm.M(1.0f));
                linearLayout.addView(textView2, g2i.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = g2i.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                mt4Var.addView(linearLayout, d);
                mt4Var.s = linearLayout;
            } else {
                wueVar = wueVar2;
                z = isLaidOut;
                i = 2;
                f = 1.0f;
            }
            mt4Var.b();
            mt4Var.requestLayout();
            if (z) {
                LinearLayout linearLayout2 = mt4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    mt4Var.s.setScaleX(0.8f);
                    mt4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    mt4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(t43.h).start();
                }
                float f4 = (mt4Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = mt4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    mt4Var.y = f4;
                    mt4Var.h.setTranslationY(mt4Var.x + f4);
                    textView.setTranslationY(f4);
                    mt4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    mt4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new kt4(mt4Var, (byte) 1));
                    mt4Var.H.setDuration(320L);
                    mt4Var.H.setInterpolator(t43.h);
                    mt4Var.H.start();
                }
            }
        }
        aa6Var.setVisibility(gjdVar.is_assigned_to_my_wallet ? 0 : 8);
        aa6Var.setText(pm.I2(pm.S2(rf6.M0(gjdVar.assigned_to == null ? 2131750409 : 2131750433, null), -1, 0, new lj4(jt4Var, (byte) 13), wueVar), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        lkf lkfVar;
        yw4 yw4Var;
        long j;
        yw4 yw4Var2;
        int i;
        cx4 cx4Var = (cx4) this.c;
        int i2 = this.b;
        yw4 yw4Var3 = (yw4) this.d;
        bx4[] bx4VarArr = (bx4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            cx4Var.b.c = new xw4(rf6.M0(2131754252, null), rf6.M0(2131754245, null), rf6.M0(2131754240, null), rf6.M0(2131748830, null), cx4.o);
            lkfVar = cx4Var.b.s(i2);
            try {
                dx4 dx4Var = cx4Var.b;
                cx4Var.m = (((yw4) dx4Var.e) == null || ((bd4) dx4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                qe4.g(th, true);
                yw4Var = lkfVar == null ? (yw4) lkfVar.c : (yw4) cx4Var.b.e;
                if (yw4Var == null) {
                }
                if (n21.a) {
                }
                if (yw4Var2 == null) {
                }
                Object[] objArr = new Object[bx4VarArr.length];
                if (yw4Var2 != null) {
                    while (i < bx4VarArr.length) {
                    }
                }
                pm.h3(new eaa(cx4Var, yw4Var2, r5, iArr, yw4Var, bx4VarArr, yw4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            lkfVar = null;
        }
        yw4Var = lkfVar == null ? (yw4) lkfVar.c : (yw4) cx4Var.b.e;
        if (yw4Var == null) {
            j = elapsedRealtime;
            yw4Var2 = yw4Var;
        } else if (yw4Var3 == null) {
            j = elapsedRealtime;
            yw4Var2 = yw4.l;
        } else {
            j = elapsedRealtime;
            yw4Var2 = null;
        }
        if (n21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(lkfVar == null ? " no change" : (lkfVar.a ? " full" : " incremental") + ", " + lkfVar.b + " rows read, " + (yw4Var2.a.length + yw4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            qe4.b(sb.toString());
        }
        boolean z = yw4Var2 == null && yw4Var2 != yw4Var3;
        Object[] objArr2 = new Object[bx4VarArr.length];
        if (yw4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < bx4VarArr.length; i++) {
                try {
                    bx4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    qe4.g(th3, true);
                }
            }
        }
        pm.h3(new eaa(cx4Var, yw4Var2, z, iArr, yw4Var, bx4VarArr, yw4Var3, objArr2));
    }

    private final void c() {
        j41 b0;
        ArrayList<s8d> arrayList;
        ArrayList<iqb> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        b36 b36Var = (b36) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) c50.g(1, launchActivity.h0);
        try {
            if (tLObject instanceof phd) {
                phd phdVar = (phd) tLObject;
                boolean z = phdVar instanceof qhd;
                if (z) {
                    qhd qhdVar = (qhd) phdVar;
                    arrayList2 = qhdVar.chats;
                    arrayList = qhdVar.users;
                } else if (phdVar instanceof rhd) {
                    rhd rhdVar = (rhd) phdVar;
                    arrayList2 = rhdVar.chats;
                    arrayList = rhdVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                gg7.w1(i).h4(arrayList2, false);
                gg7.w1(i).o4(arrayList, false);
                if (!z || !((qhd) phdVar).peers.isEmpty()) {
                    vp4 vp4Var = new vp4(eVar, false);
                    vp4Var.S1 = -1;
                    vp4Var.W1 = "";
                    vp4Var.X1 = new ArrayList();
                    vp4Var.Z1 = "";
                    vp4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    vp4Var.c2 = arrayList3;
                    vp4Var.t2 = -1;
                    vp4Var.w2 = -5;
                    vp4Var.R1 = str;
                    vp4Var.T1 = phdVar;
                    arrayList3.clear();
                    if (z) {
                        qhd qhdVar2 = (qhd) phdVar;
                        TLRPC.TL_textWithEntities tL_textWithEntities = qhdVar2.title;
                        vp4Var.W1 = tL_textWithEntities.text;
                        vp4Var.X1 = tL_textWithEntities.entities;
                        vp4Var.Y1 = qhdVar2.title_noanimate;
                        vp4Var.a2 = qhdVar2.peers;
                    } else if (phdVar instanceof rhd) {
                        rhd rhdVar2 = (rhd) phdVar;
                        vp4Var.a2 = rhdVar2.missing_peers;
                        vp4Var.d2 = rhdVar2.already_peers;
                        vp4Var.S1 = rhdVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                mf7 mf7Var = (mf7) arrayList4.get(i2);
                                if (mf7Var.a == vp4Var.S1) {
                                    vp4Var.W1 = mf7Var.b;
                                    vp4Var.X1 = mf7Var.c;
                                    vp4Var.Y1 = mf7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    vp4Var.W0();
                    eVar.showDialog(vp4Var);
                    b36Var.run();
                    return;
                }
                b0 = j41.b0(eVar);
            } else {
                b0 = j41.b0(eVar);
            }
            b36Var.run();
            return;
        } catch (Exception e) {
            qe4.g(e, true);
            return;
        }
        loa.v(null, 2131747745, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        b36 b36Var = (b36) this.d;
        jxb jxbVar = (jxb) this.e;
        g8d g8dVar = (g8d) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            b36Var.run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (jxbVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = rf6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                bfVar.X = rf6.M0(2131750605, null);
            } else if (jxbVar.text.equals("USERS_TOO_MUCH")) {
                bfVar.X = rf6.M0(2131748718, null);
            } else {
                bfVar.X = rf6.M0(2131748717, null);
            }
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            launchActivity.G0(alertDialog$Builder);
            return;
        }
        if (launchActivity.s0 == null || g8dVar == null || g8dVar.chats.isEmpty()) {
            return;
        }
        iqb iqbVar = g8dVar.chats.get(0);
        iqbVar.left = false;
        iqbVar.kicked = false;
        int i = this.b;
        gg7.w1(i).o4(g8dVar.users, false);
        gg7.w1(i).h4(g8dVar.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", iqbVar.id);
        if (arrayList.isEmpty() || gg7.w1(i).C(bundle, (e) c50.g(1, arrayList), null, null)) {
            wu1 wu1Var = new wu1(bundle);
            ws7.f(i).k(ws7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(wu1Var, false, true);
        }
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        bf bfVar = (bf) this.f;
        String str = LaunchActivity.I1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.s0 == null) {
            ArrayList arrayList = launchActivity.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, launchActivity.b0);
            launchActivity.b0 = null;
            launchActivity.k0(true);
        } else {
            jnd jndVar = (jnd) tLObject;
            Bundle m = os2.m("onlySelect", true);
            m.putString("importTitle", jndVar.title);
            m.putBoolean("allowSwitchAccount", true);
            if (jndVar.pm) {
                m.putInt("dialogsType", 12);
            } else if (jndVar.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ((Set) gg7.w1(i).r4.X3.g).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        m.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = ((Set) gg7.w1(i).r4.W3.g).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            m.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        m.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
                PhotoViewer.q0().A(false, true);
            } else if (l.F() && l.u().Z) {
                l.u().l(false, true);
            }
            neb.w();
            rd5 rd5Var = rd5.r5;
            if (rd5Var != null) {
                rd5Var.dismiss();
            }
            ev9 ev9Var = ev9.T0;
            if (ev9Var != null) {
                ev9Var.dismiss();
            }
            if (pm.S1()) {
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            jl3 jl3Var = new jl3(m);
            jl3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(jl3Var, !pm.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof hn6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof hn6), false);
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2 A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        wi7 wi7Var = (wi7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        zxb zxbVar = (zxb) this.e;
        zxb zxbVar2 = (zxb) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            wi7Var.b.beginTransaction();
            try {
                wi7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = wi7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        fac facVar = (fac) arrayList.get(i3);
                        if (facVar != null && facVar.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(facVar.getObjectSize());
                            try {
                                facVar.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, z77.E0(facVar));
                                executeFast.bindInteger(4, facVar.id);
                                executeFast.bindInteger(5, facVar.date);
                                executeFast.bindByteBuffer(6, nativeByteBuffer5);
                                executeFast.step();
                                nativeByteBuffer5.reuse();
                            } catch (Throwable th) {
                                nativeByteBuffer5.reuse();
                                throw th;
                            }
                        }
                        i3++;
                    } catch (Exception e) {
                        e = e;
                        i3 = 1;
                        sQLitePreparedStatement = null;
                        sQLitePreparedStatement2 = executeFast;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                    }
                }
                sQLitePreparedStatement = wi7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (zxbVar != null) {
                        try {
                            if (zxbVar.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(zxbVar.getObjectSize());
                                try {
                                    zxbVar.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (zxbVar2 != null || zxbVar2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(zxbVar2.getObjectSize());
                                        try {
                                            zxbVar2.serializeToStream(nativeByteBuffer2);
                                            sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer2);
                                            nativeByteBuffer4 = nativeByteBuffer2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            nativeByteBuffer3 = nativeByteBuffer;
                                            if (nativeByteBuffer3 != null) {
                                                nativeByteBuffer3.reuse();
                                            }
                                            if (nativeByteBuffer2 != null) {
                                                nativeByteBuffer2.reuse();
                                            }
                                            throw th;
                                        }
                                    }
                                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                                    sQLitePreparedStatement.step();
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (nativeByteBuffer4 != null) {
                                        nativeByteBuffer4.reuse();
                                    }
                                    wi7Var.b.commitTransaction();
                                    if (executeFast != null) {
                                        executeFast.dispose();
                                    }
                                    sQLitePreparedStatement.dispose();
                                } catch (Throwable th4) {
                                    th = th4;
                                    nativeByteBuffer2 = nativeByteBuffer4;
                                    nativeByteBuffer3 = nativeByteBuffer;
                                    if (nativeByteBuffer3 != null) {
                                    }
                                    if (nativeByteBuffer2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            nativeByteBuffer2 = null;
                            if (nativeByteBuffer3 != null) {
                            }
                            if (nativeByteBuffer2 != null) {
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement.bindNull(2);
                    nativeByteBuffer = null;
                    if (zxbVar2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    wi7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        wi7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                wi7Var.b.commitTransaction();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = i3;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i2 != 0) {
                            try {
                                wi7Var.b.commitTransaction();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = executeFast;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    if (i2 != 0) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                i3 = 1;
                sQLitePreparedStatement = null;
                wi7Var.p(e, true);
                if (sQLitePreparedStatement2 != null) {
                }
                if (sQLitePreparedStatement != null) {
                }
                if (i3 == 0) {
                }
            } catch (Throwable th8) {
                th = th8;
                sQLitePreparedStatement = null;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th9) {
            th = th9;
            sQLitePreparedStatement = null;
            i2 = i3;
            if (sQLitePreparedStatement2 != null) {
            }
            if (sQLitePreparedStatement != null) {
            }
            if (i2 != 0) {
            }
            throw th;
        }
    }

    private final void g() {
        ws7 ws7Var = (ws7) this.c;
        View view = (View) this.d;
        ps7 ps7Var = (ps7) this.e;
        os7 os7Var = (os7) this.f;
        view.removeOnAttachStateChangeListener(ps7Var);
        ws7Var.n(os7Var, this.b);
    }

    private final void h() {
        lz9 lz9Var = (lz9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == lz9Var.I) {
            lz9Var.d = arrayList;
            lz9Var.e = arrayList2;
            lz9Var.L = arrayList3;
            lz9Var.f.f(arrayList, null);
            lz9Var.H = false;
            lz9Var.f();
            lz9Var.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        yjf yjfVar = (yjf) this.e;
        dzd dzdVar = (dzd) this.f;
        if (!loa.d(flb.b, tLObject)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            yjfVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        s8d f = zhf.h(i).f();
        if (f != null) {
            f.emoji_status = dzdVar.emoji_status;
            ws7.f(i).k(ws7.v5, f);
            gg7.w1(i).C5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        yjfVar.a(null);
    }

    private final void j() {
        l6c l6cVar;
        String str;
        hoa hoaVar = (hoa) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        p pVar = (p) this.f;
        String s = of4.s(str2, "|", str3);
        if (!s.equals(hoaVar.X)) {
            hoaVar.X = s;
            t41 m = v4.m(i > 0 ? i : hoaVar.d, a.b, hoaVar.a());
            if (m.b || (l6cVar = (l6c) m.c) == null) {
                l6cVar = null;
            } else {
                l6cVar.trigger = hoaVar.a ? "recovery" : "bind";
                l6cVar.seq = hoaVar.w();
                l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                l6cVar.fresh = true;
            }
            hoaVar.Z = l6cVar;
            x38 q = w4.q(a.b);
            j6c j6cVar = new j6c();
            int i2 = 0;
            if (i <= 0 || (((int[]) q.c).length != 0 && !q.b(i))) {
                int[] iArr = (int[]) q.c;
                i = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i > 0) {
                j6cVar.subscription_id = i;
                j6cVar.flags |= 1;
                while (true) {
                    int[] iArr2 = (int[]) q.c;
                    if (i2 >= iArr2.length) {
                        str = null;
                        break;
                    } else {
                        if (iArr2[i2] == i) {
                            str = ((String[]) q.d)[i2];
                            break;
                        }
                        i2++;
                    }
                }
                j6cVar.carrier = str;
                if (str == null) {
                    str = (String) q.e;
                    j6cVar.carrier = str;
                }
            } else {
                j6cVar.ambiguous = ((int[]) q.c).length > 1;
                str = (String) q.e;
                j6cVar.carrier = str;
            }
            hoaVar.Y = ((j6cVar.flags & 1) == 0 && !j6cVar.ambiguous && TextUtils.isEmpty(str)) ? null : j6cVar;
        }
        pm.h3(new lea((Object) pVar, (Object) hoaVar.Y, (Object) hoaVar.Z, (byte) 8));
    }

    private final void k() {
        byte b;
        int i;
        int i2;
        qqa qqaVar = (qqa) this.c;
        dpd dpdVar = (dpd) this.d;
        z77 z77Var = (z77) this.e;
        hc2 hc2Var = (hc2) this.f;
        int[] iArr = qqaVar.e;
        RLottieNative[] rLottieNativeArr = qqaVar.h1;
        if (qqaVar.Y0) {
            pm.h3(new oqa(qqaVar, (byte) 0));
            return;
        }
        boolean z = false;
        int i3 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            b = 14;
            i = this.b;
            if (i3 >= length) {
                break;
            }
            if (rLottieNativeArr[i3] == null) {
                if (i3 == 0) {
                    i2 = 1;
                } else if (i3 == 1) {
                    i2 = 8;
                } else {
                    i2 = 2;
                    if (i3 == 2) {
                        i2 = 14;
                    } else if (i3 == 3) {
                        i2 = 20;
                    }
                }
                if (i2 < dpdVar.documents.size()) {
                    TLRPC.Document document = dpdVar.documents.get(i2);
                    le4.I(zhf.w0);
                    String z2 = pm.z2(le4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        pm.h3(new pqa(document, i, z77Var, hc2Var, dpdVar, (byte) 0));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(z2, iArr, null, null);
                        qqaVar.i1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            pm.h3(new oqa(qqaVar, (byte) 1));
        } else {
            pm.h3(new lw8(qqaVar, i, hc2Var, b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05ab A[Catch: Exception -> 0x091a, TryCatch #2 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05d6 A[Catch: Exception -> 0x091a, TryCatch #2 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x066f A[Catch: Exception -> 0x091a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0810 A[Catch: Exception -> 0x094c, TryCatch #1 {Exception -> 0x094c, blocks: (B:295:0x06d5, B:297:0x06e2, B:298:0x06f1, B:300:0x06f5, B:302:0x070c, B:303:0x0710, B:305:0x0716, B:306:0x071a, B:308:0x0729, B:309:0x073c, B:311:0x0742, B:313:0x074e, B:315:0x0758, B:317:0x0766, B:318:0x076c, B:320:0x0772, B:322:0x077c, B:324:0x078a, B:325:0x078e, B:327:0x0794, B:329:0x079e, B:331:0x07ac, B:332:0x07b0, B:334:0x07b6, B:336:0x07bc, B:338:0x07c6, B:340:0x07cc, B:341:0x07cf, B:342:0x07d4, B:345:0x07db, B:347:0x07e1, B:352:0x07f4, B:354:0x07fa, B:356:0x0810, B:363:0x0825, B:365:0x082f, B:367:0x0868, B:369:0x087f, B:370:0x0883, B:372:0x0889, B:373:0x088d, B:375:0x0897, B:376:0x08a1, B:378:0x08a7, B:379:0x08b1, B:382:0x08ba, B:384:0x08c0, B:386:0x08ca, B:388:0x0903, B:389:0x0910, B:349:0x07f0, B:402:0x06ea), top: B:294:0x06d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05c9  */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r9v22, types: [an3, sz9] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        e R;
        String lowerCase;
        u42 u42Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        byte b;
        Address address;
        Locale locale;
        String str3;
        List<Address> list;
        byte b2;
        List<Address> list2;
        int i4;
        byte b3;
        byte b4;
        String countryName;
        byte b5;
        byte b6;
        StringBuilder sb;
        StringBuilder sb2;
        Address address2;
        byte b7;
        String str4;
        int i5;
        final long j;
        boolean z2;
        long j2;
        ivb ivbVar;
        ivb ivbVar2;
        str = "";
        long j3 = 0;
        byte b8 = 2;
        Address address3 = null;
        byte b9 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.c;
                t54 t54Var = (t54) this.d;
                t54Var.P(gg7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                pm.h3(new bc7(gg7Var, t54Var, (byte) 1));
                break;
            case 1:
                bf[] bfVarArr = (bf[]) this.c;
                int[] iArr = (int[]) this.d;
                int i6 = this.b;
                om1 om1Var = (om1) this.e;
                e eVar = (e) this.f;
                byte b10 = 0;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new xg(iArr, i6, om1Var, b10));
                    eVar.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                nkd nkdVar = (nkd) this.d;
                bf bfVar2 = (bf) this.e;
                int i7 = this.b;
                e eVar2 = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", nkdVar.user.id);
                SerializedData serializedData = new SerializedData();
                nkdVar.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    bfVar2.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    qe4.g(e, true);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(nkdVar.user);
                wi7.c0(i7).s1(arrayList, null, z, z);
                gg7.w1(i7).n4(nkdVar.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", nkdVar.user.id);
                eVar2.presentFragment(new wu1(bundle));
                break;
            case 3:
                int i8 = this.b;
                iqb iqbVar = (iqb) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                if (LaunchActivity.K1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    z76 z76Var = new z76(11, i8, null, R.getParentActivity(), R);
                    z76Var.p1(iqbVar, arrayList2, arrayList3, arrayList4, null);
                    z76Var.show();
                    break;
                }
                break;
            case 4:
                l lVar = (l) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i9 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = arrayList5.get(i10);
                    wjc wjcVar = (wjc) hashMap.get(obj);
                    if (obj instanceof urc) {
                        urc urcVar = (urc) obj;
                        CharSequence z4 = l.z(lVar, lVar.y0[0].c.I, null, urcVar, urcVar, wjcVar, 1000);
                        if (!TextUtils.isEmpty(z4)) {
                            lowerCase = z4.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i11 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i11);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || pm.M1(lowerCase.charAt(indexOf - 1))) {
                                    sx sxVar = new sx();
                                    sxVar.a = indexOf;
                                    sxVar.c = wjcVar;
                                    sxVar.b = obj;
                                    arrayList6.add(sxVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                pm.h3(new jt6((Object) lVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                u42 u42Var2 = (u42) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                u42Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = u42Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = u42Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address4 = fromLocationName.get(i3);
                    if (fromLocationName2 != null) {
                        b = b8;
                        if (i3 < fromLocationName2.size()) {
                            address = fromLocationName2.get(i3);
                            if (address4.hasLatitude() || !address4.hasLongitude()) {
                                locale = locale2;
                                str3 = str;
                                list = fromLocationName2;
                                b2 = b9;
                                list2 = fromLocationName;
                                u42Var = u42Var2;
                                i = i12;
                                str2 = str6;
                                i4 = i3;
                            } else {
                                b2 = b9;
                                list2 = fromLocationName;
                                double latitude = address4.getLatitude();
                                double longitude = address4.getLongitude();
                                StringBuilder sb3 = new StringBuilder();
                                locale = locale2;
                                StringBuilder sb4 = new StringBuilder();
                                str3 = str;
                                StringBuilder sb5 = new StringBuilder();
                                String locality = address4.getLocality();
                                if (TextUtils.isEmpty(locality)) {
                                    locality = address4.getAdminArea();
                                }
                                list = fromLocationName2;
                                String str7 = locality;
                                if (address != null && TextUtils.isEmpty(address.getLocality())) {
                                    address.getAdminArea();
                                }
                                Address address5 = address;
                                String thoroughfare = address4.getThoroughfare();
                                i = i12;
                                if (TextUtils.isEmpty(thoroughfare)) {
                                    str2 = str6;
                                } else {
                                    str2 = str6;
                                    try {
                                    } catch (Exception unused2) {
                                        u42Var = u42Var2;
                                    }
                                    if (!TextUtils.equals(thoroughfare, address4.getAdminArea())) {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(thoroughfare);
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str7)) {
                                            b4 = b2;
                                        } else {
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str7);
                                            if (sb5 != null) {
                                                if (sb5.length() > 0) {
                                                    sb5.append(", ");
                                                }
                                                sb5.append(str7);
                                            }
                                            b4 = 0;
                                        }
                                        StringBuilder sb6 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                            b5 = b3;
                                            b6 = b4;
                                            i4 = i3;
                                        } else {
                                            b5 = b3;
                                            b6 = b4;
                                            if ("US".equals(address4.getCountryCode()) || "AE".equals(address4.getCountryCode()) || ("GB".equals(address4.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                                String[] split = countryName.split(" ");
                                                int length2 = split.length;
                                                i4 = i3;
                                                str4 = str3;
                                                int i13 = 0;
                                                while (i13 < length2) {
                                                    int i14 = i13;
                                                    String str8 = split[i14];
                                                    if (str8.length() > 0) {
                                                        i5 = length2;
                                                        str4 = str4 + str8.charAt(0);
                                                    } else {
                                                        i5 = length2;
                                                    }
                                                    i13 = i14 + 1;
                                                    length2 = i5;
                                                }
                                            } else {
                                                i4 = i3;
                                                str4 = countryName;
                                            }
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str4);
                                            if (sb3.length() > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(countryName);
                                        }
                                        if (u42Var2.e) {
                                            StringBuilder sb7 = new StringBuilder();
                                            try {
                                                String addressLine = address4.getAddressLine(0);
                                                if (!TextUtils.isEmpty(addressLine)) {
                                                    sb7.append(addressLine);
                                                }
                                            } catch (Exception unused3) {
                                            }
                                            if (sb7.length() > 0) {
                                                mgc mgcVar = new mgc();
                                                nyb nybVar = new nyb();
                                                mgcVar.geo = nybVar;
                                                nybVar.lat = latitude;
                                                nybVar._long = longitude;
                                                mgcVar.query_id = -1L;
                                                mgcVar.title = sb7.toString();
                                                mgcVar.icon = "pin";
                                                mgcVar.address = rf6.M0(2131747134, null);
                                                arrayList7.add(mgcVar);
                                            }
                                            u42Var = u42Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                u42Var = u42Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                mgc mgcVar2 = new mgc();
                                                sb = sb3;
                                                nyb nybVar2 = new nyb();
                                                mgcVar2.geo = nybVar2;
                                                nybVar2.lat = latitude;
                                                nybVar2._long = longitude;
                                                u42Var = u42Var2;
                                                try {
                                                    mgcVar2.query_id = -1L;
                                                    mgcVar2.title = sb6.toString();
                                                    mgcVar2.icon = "pin";
                                                    mgcVar2.address = b5 != 0 ? rf6.M0(2131747127, null) : rf6.M0(2131746992, null);
                                                } catch (Exception unused4) {
                                                }
                                                if (address5 != null) {
                                                    myb mybVar = new myb();
                                                    mgcVar2.geoAddress = mybVar;
                                                    mybVar.country_iso2 = address5.getCountryCode();
                                                    String locality2 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea = address5.getAdminArea();
                                                    StringBuilder sb8 = new StringBuilder();
                                                    if (TextUtils.isEmpty(adminArea)) {
                                                        sb2 = sb4;
                                                        address2 = address4;
                                                    } else {
                                                        sb2 = sb4;
                                                        myb mybVar2 = mgcVar2.geoAddress;
                                                        mybVar2.state = adminArea;
                                                        address2 = address4;
                                                        mybVar2.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality2)) {
                                                        myb mybVar3 = mgcVar2.geoAddress;
                                                        mybVar3.city = locality2;
                                                        mybVar3.flags |= 2;
                                                    }
                                                    if (b5 == 0) {
                                                        String thoroughfare2 = (TextUtils.equals(address5.getThoroughfare(), str7) || TextUtils.equals(address5.getThoroughfare(), address5.getCountryName())) ? null : address5.getThoroughfare();
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getSubLocality(), str7) && !TextUtils.equals(address5.getSubLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getSubLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getLocality(), str7) && !TextUtils.equals(address5.getLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address5.getCountryName())) {
                                                            sb8 = null;
                                                        } else {
                                                            if (sb8.length() > 0) {
                                                                sb8.append(", ");
                                                            }
                                                            sb8.append(thoroughfare2);
                                                        }
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                String[] strArr = ih6.T;
                                                                if (i15 < 19) {
                                                                    if (strArr[i15].equalsIgnoreCase(sb8.toString())) {
                                                                        b7 = b2;
                                                                    } else {
                                                                        i15++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b7 = 0;
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            myb mybVar4 = mgcVar2.geoAddress;
                                                            mybVar4.flags |= 4;
                                                            mybVar4.street = sb8.toString();
                                                        }
                                                        if (b7 == 0) {
                                                            arrayList7.add(mgcVar2);
                                                            if (arrayList7.size() >= i2) {
                                                                pm.h3(new jt6((Object) u42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    sb2 = sb4;
                                                    address2 = address4;
                                                }
                                                b7 = 0;
                                                if (b7 == 0) {
                                                }
                                            }
                                            if (b6 == 0 && !hashSet2.contains(sb2.toString())) {
                                                mgc mgcVar3 = new mgc();
                                                nyb nybVar3 = new nyb();
                                                mgcVar3.geo = nybVar3;
                                                nybVar3.lat = latitude;
                                                nybVar3._long = longitude;
                                                mgcVar3.query_id = -1L;
                                                mgcVar3.title = sb2.toString();
                                                mgcVar3.icon = "city";
                                                mgcVar3.emoji = ih6.b(address2.getCountryCode());
                                                hashSet2.add(mgcVar3.title);
                                                mgcVar3.address = rf6.M0(2131747127, null);
                                                if (address5 != null) {
                                                    myb mybVar5 = new myb();
                                                    mgcVar3.geoAddress = mybVar5;
                                                    mybVar5.country_iso2 = address5.getCountryCode();
                                                    String locality3 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea2 = address5.getAdminArea();
                                                    if (!TextUtils.isEmpty(adminArea2)) {
                                                        myb mybVar6 = mgcVar3.geoAddress;
                                                        mybVar6.state = adminArea2;
                                                        mybVar6.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality3)) {
                                                        myb mybVar7 = mgcVar3.geoAddress;
                                                        mybVar7.city = locality3;
                                                        mybVar7.flags |= 2;
                                                    }
                                                }
                                                arrayList7.add(mgcVar3);
                                                if (arrayList7.size() >= i2) {
                                                    pm.h3(new jt6((Object) u42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                            if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                                mgc mgcVar4 = new mgc();
                                                nyb nybVar4 = new nyb();
                                                mgcVar4.geo = nybVar4;
                                                nybVar4.lat = latitude;
                                                nybVar4._long = longitude;
                                                mgcVar4.query_id = -1L;
                                                mgcVar4.title = sb.toString();
                                                mgcVar4.icon = "country";
                                                mgcVar4.emoji = ih6.b(address2.getCountryCode());
                                                hashSet.add(mgcVar4.title);
                                                mgcVar4.address = rf6.M0(2131751677, null);
                                                if (address5 != null) {
                                                    myb mybVar8 = new myb();
                                                    mgcVar4.geoAddress = mybVar8;
                                                    mybVar8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(mgcVar4);
                                                if (arrayList7.size() >= i2) {
                                                    pm.h3(new jt6((Object) u42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                        }
                                    }
                                }
                                String subLocality = address4.getSubLocality();
                                if (TextUtils.isEmpty(subLocality)) {
                                    String locality4 = address4.getLocality();
                                    if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                        b3 = b2;
                                        sb5 = null;
                                        if (TextUtils.isEmpty(str7)) {
                                        }
                                        StringBuilder sb62 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                        }
                                        if (u42Var2.e) {
                                        }
                                    } else {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(locality4);
                                    }
                                } else {
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(subLocality);
                                }
                                b3 = 0;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb622 = sb5;
                                countryName = address4.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (u42Var2.e) {
                                }
                            }
                            i3 = i4 + 1;
                            fromLocationName = list2;
                            b8 = b;
                            b9 = b2;
                            locale2 = locale;
                            str = str3;
                            fromLocationName2 = list;
                            str6 = str2;
                            i12 = i;
                            u42Var2 = u42Var;
                            address3 = null;
                        }
                    } else {
                        b = b8;
                    }
                    address = address3;
                    if (address4.hasLatitude()) {
                    }
                    locale = locale2;
                    str3 = str;
                    list = fromLocationName2;
                    b2 = b9;
                    list2 = fromLocationName;
                    u42Var = u42Var2;
                    i = i12;
                    str2 = str6;
                    i4 = i3;
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    b8 = b;
                    b9 = b2;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i12 = i;
                    u42Var2 = u42Var;
                    address3 = null;
                }
                u42Var = u42Var2;
                i = i12;
                str2 = str6;
                pm.h3(new jt6((Object) u42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                jxb jxbVar = (jxb) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(i16).o4(g8dVar.users, false);
                    gg7.w1(i16).h4(g8dVar.chats, false);
                    ArrayList A0 = gg7.A0(g8dVar, i4d.class);
                    int size2 = A0.size();
                    tyb tybVar = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = A0.get(i17);
                        i17++;
                        tybVar = ((i4d) obj2).call;
                    }
                    if (LaunchActivity.N1 != null && tybVar != null) {
                        d2c d2cVar = new d2c();
                        d2cVar.id = tybVar.id;
                        d2cVar.access_hash = tybVar.access_hash;
                        pei.g(LaunchActivity.N1, i16, d2cVar, false, tybVar, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof csd) {
                    csd csdVar = (csd) tLObject;
                    gg7.w1(i16).o4(csdVar.users, false);
                    gg7.w1(i16).h4(csdVar.chats, false);
                    if (LaunchActivity.N1 != null) {
                        d2c d2cVar2 = new d2c();
                        tyb tybVar2 = csdVar.call;
                        d2cVar2.id = tybVar2.id;
                        d2cVar2.access_hash = tybVar2.access_hash;
                        pei.g(LaunchActivity.N1, i16, d2cVar2, false, tybVar2, hashSet3);
                        break;
                    }
                } else if (jxbVar != null) {
                    j41.b0(eVar3).f0(jxbVar, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                wf0 wf0Var = (wf0) this.d;
                wf0 wf0Var2 = (wf0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    s8d b22 = gg7.w1(i18).b2(Long.valueOf(jArr[0]));
                    nd0 nd0Var = new nd0((wue) null);
                    nd0Var.p(b22);
                    wf0Var.g(b22, nd0Var);
                } else {
                    iqb O0 = gg7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    nd0 nd0Var2 = new nd0((wue) null);
                    nd0Var2.o(O0);
                    wf0Var.g(O0, nd0Var2);
                }
                if (jArr[0] >= 0) {
                    s8d b23 = gg7.w1(i18).b2(Long.valueOf(jArr[0]));
                    if (wf0Var2 != null) {
                        nd0 nd0Var3 = new nd0((wue) null);
                        nd0Var3.p(b23);
                        wf0Var2.g(b23, nd0Var3);
                    }
                    if (textView != null) {
                        textView.setText(iif.r(b23));
                        break;
                    }
                } else {
                    iqb O02 = gg7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    if (wf0Var2 != null) {
                        nd0 nd0Var4 = new nd0((wue) null);
                        nd0Var4.o(O02);
                        wf0Var2.g(O02, nd0Var4);
                    }
                    if (textView != null) {
                        textView.setText(O02 != null ? O02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((wu1) this.c).L9(this.b, (Boolean) this.d, (tcd) this.e, (pce) this.f);
                break;
            case 9:
                iu1 iu1Var = (iu1) this.c;
                uq1 uq1Var = (uq1) this.d;
                uq1Var.b = iu1Var.a.getMessagesController().s0(-((iqb) this.e).id, this.b, new f17((Object) iu1Var, (Object) uq1Var, this.f, (byte) 23));
                break;
            case 10:
                iu1 iu1Var2 = (iu1) this.c;
                int i19 = this.b;
                z77 z77Var = (z77) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                wu1 wu1Var = iu1Var2.a;
                wu1Var.Eb(i19, z77Var.j1(), true, z77.E0(z77Var.k) == wu1Var.i7 ? 1 : 0, true, 0, num, bArr, new au1(iu1Var2, z77Var, b9));
                break;
            case 11:
                ((gg3) this.c).W0((TLObject) this.d, (h4c) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final in3 in3Var = (in3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = in3Var.n0;
                ?? r10 = in3Var.z0;
                int i21 = in3Var.w0;
                in3Var.H0--;
                if (i20 == in3Var.h0) {
                    in3Var.j0 = i20;
                    if (in3Var.i0 != i20) {
                        r9.b();
                    }
                    if (in3Var.k0 != i20) {
                        in3Var.M.clear();
                    }
                    in3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!in3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof s8d) {
                            s8d s8dVar = (s8d) obj3;
                            gg7.w1(i21).n4(s8dVar, true, z3);
                            j = s8dVar.id;
                        } else if (obj3 instanceof iqb) {
                            iqb iqbVar2 = (iqb) obj3;
                            gg7.w1(i21).f4(true, iqbVar2);
                            j = -iqbVar2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                gg7.w1(i21).k4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((qub) gg7.w1(i21).W.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            wi7 c0 = wi7.c0(i21);
                            z2 = z3;
                            j2 = j;
                            c0.a.b(new xh7(c0, j2, new pi7() { // from class: ym3
                                @Override // pi7
                                public final void a(int i24) {
                                    int i25 = in3.this.w0;
                                    if (i24 != -1) {
                                        evb evbVar = new evb();
                                        long j5 = j;
                                        evbVar.id = j5;
                                        if (i24 != 0) {
                                            evbVar.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof iqb) {
                                            evbVar.flags = gd2.T((iqb) obj4) ? 1 : 0;
                                        }
                                        gg7.w1(i25).W.k(j5, evbVar);
                                        gg7.w1(i25).y.add(evbVar);
                                        gg7.w1(i25).m5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (in3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            nj3 nj3Var = in3Var.Y;
                            ?? r4 = z2;
                            char c = (nj3Var == null || nj3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    hn3 hn3Var = (hn3) r10.get(r4);
                                    if (hn3Var != null && hn3Var.c == j2) {
                                        c = 1;
                                    }
                                    c = c;
                                    r4++;
                                }
                            }
                        }
                        i23++;
                        j3 = j4;
                        z3 = z2;
                    }
                    boolean z5 = z3;
                    gg7.w1(i21).o4(arrayList10, true);
                    in3Var.s = arrayList8;
                    in3Var.K = arrayList9;
                    r9.f(arrayList8, r10);
                    in3Var.f();
                    nj3 nj3Var2 = in3Var.Y;
                    if (nj3Var2 != null) {
                        nj3Var2.d(in3Var.H0 > 0 ? true : z5, true);
                        in3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                lp3 lp3Var = (lp3) this.d;
                le4 le4Var = (le4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                ws7 f = ws7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(lp3Var, iArr2[i25]);
                }
                le4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                d25 d25Var = (d25) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                fwc fwcVar = (fwc) this.e;
                yjf yjfVar = (yjf) this.f;
                long j5 = d25Var.V1;
                k15 k15Var = new k15(d25Var, yjfVar, b8);
                boolean z6 = fwcVar.limited;
                new p15(d25Var, context, i26, fwcVar, j5, k15Var, z6 && (ivbVar2 = d25Var.U1) != null && ivbVar2.disallow_limited_stargifts, z6 && (ivbVar = d25Var.U1) != null && ivbVar.disallow_unique_stargifts).show();
                break;
            case 17:
                c();
                break;
            case 18:
                d();
                break;
            case 19:
                e();
                break;
            case 20:
                ((p96) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                dl6 dl6Var = (dl6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                k5 k5Var = new k5();
                k5Var.b = "inapp";
                k5Var.a = str9;
                arrayList11.add(k5Var.a());
                qe4.b("LoginBilling querying \"" + str9 + "\" product");
                wj0.h().o(arrayList11, new yh(dl6Var, str9, str10, str11, i27));
                break;
            case 22:
                u37 u37Var = (u37) this.c;
                Pair pair = (Pair) this.d;
                u37Var.b.i.O(((Integer) pair.first).intValue(), (k37) pair.second, (ud6) this.e, (ax6) this.f, this.b);
                break;
            case 23:
                f();
                break;
            case 24:
                g();
                break;
            case 25:
                h();
                break;
            case 26:
                i();
                break;
            case 27:
                j();
                break;
            case 28:
                k();
                break;
            default:
                k61 k61Var = (k61) this.c;
                sy0[] sy0VarArr = (sy0[]) this.d;
                int i28 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                k61Var.setLoading(false);
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                }
                l0b.v(i28, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    j41.b0(T).V(Collections.singletonList(tLObject2), rf6.M0(2131744397, null), pm.X2(rf6.a0(null, null, 2131744396, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ua7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ua7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ua7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ ua7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
