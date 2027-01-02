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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h87(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        ave aveVar;
        boolean z;
        int i;
        float f;
        pr4 pr4Var = (pr4) this.c;
        sr4 sr4Var = (sr4) this.d;
        TextView textView = sr4Var.n;
        x76 x76Var = (x76) this.e;
        ave aveVar2 = (ave) this.f;
        kjd kjdVar = pr4Var.k1;
        ylc ylcVar = kjdVar.assigned_to;
        long n = ylcVar == null ? 0L : pth.n(ylcVar);
        uu uuVar = new uu((Object) pr4Var, n, (byte) 15);
        if (sr4Var.w == n) {
            aveVar = aveVar2;
        } else {
            sr4Var.w = n;
            boolean isLaidOut = sr4Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = sr4Var.s;
            sr4Var.s = null;
            sr4Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(q33.h).withEndAction(new of4(sr4Var, view, (byte) 20)).start();
                } else {
                    sr4Var.removeView(view);
                }
            }
            if (n != 0) {
                TLObject f2 = rd7.w1(this.b).f2(n);
                String k = f2 instanceof w8d ? hif.k((w8d) f2, true) : f2 instanceof jlb ? ((jlb) f2).title : "";
                int M = pm.M(16.0f);
                int M2 = pm.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(sr4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                sr4Var.r = gradientDrawable;
                String str = k;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = sr4Var.r;
                int[] iArr = sr4Var.P;
                z = isLaidOut;
                aveVar = aveVar2;
                gradientDrawable2.setColor(im2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(sr4Var.r);
                linearLayout.setOnClickListener(new af3(uuVar, (byte) 23));
                vf0 vf0Var = new vf0(sr4Var.getContext());
                vf0Var.setRoundRadius(M / 2);
                md0 md0Var = new md0((ave) null);
                md0Var.n(f2);
                vf0Var.h(f2, md0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(vf0Var, layoutParams);
                TextView textView2 = new TextView(sr4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(lw3.m(pm.X2(md6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-pm.M(1.0f));
                linearLayout.addView(textView2, f2i.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = f2i.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                sr4Var.addView(linearLayout, d);
                sr4Var.s = linearLayout;
            } else {
                aveVar = aveVar2;
                z = isLaidOut;
                i = 2;
                f = 1.0f;
            }
            sr4Var.b();
            sr4Var.requestLayout();
            if (z) {
                LinearLayout linearLayout2 = sr4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    sr4Var.s.setScaleX(0.8f);
                    sr4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    sr4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(q33.h).start();
                }
                float f4 = (sr4Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = sr4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    sr4Var.y = f4;
                    sr4Var.h.setTranslationY(sr4Var.x + f4);
                    textView.setTranslationY(f4);
                    sr4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    sr4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new qr4(sr4Var, (byte) 1));
                    sr4Var.H.setDuration(320L);
                    sr4Var.H.setInterpolator(q33.h);
                    sr4Var.H.start();
                }
            }
        }
        x76Var.setVisibility(kjdVar.is_assigned_to_my_wallet ? 0 : 8);
        x76Var.setText(pm.I2(pm.S2(md6.M0(kjdVar.assigned_to == null ? 2131750409 : 2131750433, null), -1, 0, new sh4(pr4Var, (byte) 13), aveVar), true));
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
        kkf kkfVar;
        ev4 ev4Var;
        long j;
        ev4 ev4Var2;
        int i;
        iv4 iv4Var = (iv4) this.c;
        int i2 = this.b;
        ev4 ev4Var3 = (ev4) this.d;
        hv4[] hv4VarArr = (hv4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            iv4Var.b.c = new dv4(md6.M0(2131754252, null), md6.M0(2131754245, null), md6.M0(2131754240, null), md6.M0(2131748830, null), iv4.o);
            kkfVar = iv4Var.b.s(i2);
            try {
                jv4 jv4Var = iv4Var.b;
                iv4Var.m = (((ev4) jv4Var.e) == null || ((ib4) jv4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                xc4.g(th, true);
                ev4Var = kkfVar == null ? (ev4) kkfVar.c : (ev4) iv4Var.b.e;
                if (ev4Var == null) {
                }
                if (i21.a) {
                }
                if (ev4Var2 == null) {
                }
                Object[] objArr = new Object[hv4VarArr.length];
                if (ev4Var2 != null) {
                    while (i < hv4VarArr.length) {
                    }
                }
                pm.h3(new s5a(iv4Var, ev4Var2, r5, iArr, ev4Var, hv4VarArr, ev4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            kkfVar = null;
        }
        ev4Var = kkfVar == null ? (ev4) kkfVar.c : (ev4) iv4Var.b.e;
        if (ev4Var == null) {
            j = elapsedRealtime;
            ev4Var2 = ev4Var;
        } else if (ev4Var3 == null) {
            j = elapsedRealtime;
            ev4Var2 = ev4.l;
        } else {
            j = elapsedRealtime;
            ev4Var2 = null;
        }
        if (i21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(kkfVar == null ? " no change" : (kkfVar.a ? " full" : " incremental") + ", " + kkfVar.b + " rows read, " + (ev4Var2.a.length + ev4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            xc4.b(sb.toString());
        }
        boolean z = ev4Var2 == null && ev4Var2 != ev4Var3;
        Object[] objArr2 = new Object[hv4VarArr.length];
        if (ev4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < hv4VarArr.length; i++) {
                try {
                    hv4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    xc4.g(th3, true);
                }
            }
        }
        pm.h3(new s5a(iv4Var, ev4Var2, z, iArr, ev4Var, hv4VarArr, ev4Var3, objArr2));
    }

    private final void c() {
        d41 b0;
        ArrayList<w8d> arrayList;
        ArrayList<jlb> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        y06 y06Var = (y06) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) b50.g(1, launchActivity.h0);
        try {
            if (tLObject instanceof thd) {
                thd thdVar = (thd) tLObject;
                boolean z = thdVar instanceof uhd;
                if (z) {
                    uhd uhdVar = (uhd) thdVar;
                    arrayList2 = uhdVar.chats;
                    arrayList = uhdVar.users;
                } else if (thdVar instanceof vhd) {
                    vhd vhdVar = (vhd) thdVar;
                    arrayList2 = vhdVar.chats;
                    arrayList = vhdVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                rd7.w1(i).h4(arrayList2, false);
                rd7.w1(i).o4(arrayList, false);
                if (!z || !((uhd) thdVar).peers.isEmpty()) {
                    bo4 bo4Var = new bo4(eVar, false);
                    bo4Var.S1 = -1;
                    bo4Var.W1 = "";
                    bo4Var.X1 = new ArrayList();
                    bo4Var.Z1 = "";
                    bo4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    bo4Var.c2 = arrayList3;
                    bo4Var.t2 = -1;
                    bo4Var.w2 = -5;
                    bo4Var.R1 = str;
                    bo4Var.T1 = thdVar;
                    arrayList3.clear();
                    if (z) {
                        uhd uhdVar2 = (uhd) thdVar;
                        h1d h1dVar = uhdVar2.title;
                        bo4Var.W1 = h1dVar.text;
                        bo4Var.X1 = h1dVar.entities;
                        bo4Var.Y1 = uhdVar2.title_noanimate;
                        bo4Var.a2 = uhdVar2.peers;
                    } else if (thdVar instanceof vhd) {
                        vhd vhdVar2 = (vhd) thdVar;
                        bo4Var.a2 = vhdVar2.missing_peers;
                        bo4Var.d2 = vhdVar2.already_peers;
                        bo4Var.S1 = vhdVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                xc7 xc7Var = (xc7) arrayList4.get(i2);
                                if (xc7Var.a == bo4Var.S1) {
                                    bo4Var.W1 = xc7Var.b;
                                    bo4Var.X1 = xc7Var.c;
                                    bo4Var.Y1 = xc7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    bo4Var.W0();
                    eVar.showDialog(bo4Var);
                    y06Var.run();
                    return;
                }
                b0 = d41.b0(eVar);
            } else {
                b0 = d41.b0(eVar);
            }
            y06Var.run();
            return;
        } catch (Exception e) {
            xc4.g(e, true);
            return;
        }
        dja.u(null, 2131747745, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        y06 y06Var = (y06) this.d;
        bvb bvbVar = (bvb) this.e;
        k8d k8dVar = (k8d) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            y06Var.run();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (bvbVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = md6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                bfVar.X = md6.M0(2131750605, null);
            } else if (bvbVar.text.equals("USERS_TOO_MUCH")) {
                bfVar.X = md6.M0(2131748718, null);
            } else {
                bfVar.X = md6.M0(2131748717, null);
            }
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            launchActivity.G0(alertDialog$Builder);
            return;
        }
        if (launchActivity.s0 == null || k8dVar == null || k8dVar.chats.isEmpty()) {
            return;
        }
        jlb jlbVar = k8dVar.chats.get(0);
        jlbVar.left = false;
        jlbVar.kicked = false;
        int i = this.b;
        rd7.w1(i).o4(k8dVar.users, false);
        rd7.w1(i).h4(k8dVar.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jlbVar.id);
        if (arrayList.isEmpty() || rd7.w1(i).C(bundle, (e) b50.g(1, arrayList), null, null)) {
            ku1 ku1Var = new ku1(bundle);
            jq7.f(i).k(jq7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(ku1Var, false, true);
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
            ond ondVar = (ond) tLObject;
            Bundle m = sr2.m("onlySelect", true);
            m.putString("importTitle", ondVar.title);
            m.putBoolean("allowSwitchAccount", true);
            if (ondVar.pm) {
                m.putInt("dialogsType", 12);
            } else if (ondVar.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ((Set) rd7.w1(i).r4.X3.g).iterator();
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
                    Iterator it2 = ((Set) rd7.w1(i).r4.W3.g).iterator();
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
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            dk3 dk3Var = new dk3(m);
            dk3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(dk3Var, !pm.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof dl6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof dl6), false);
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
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
        hg7 hg7Var = (hg7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        rvb rvbVar = (rvb) this.e;
        rvb rvbVar2 = (rvb) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            hg7Var.b.beginTransaction();
            try {
                hg7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = hg7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        a9c a9cVar = (a9c) arrayList.get(i3);
                        if (a9cVar != null && a9cVar.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(a9cVar.getObjectSize());
                            try {
                                a9cVar.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, n57.E0(a9cVar));
                                executeFast.bindInteger(4, a9cVar.id);
                                executeFast.bindInteger(5, a9cVar.date);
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
                sQLitePreparedStatement = hg7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (rvbVar != null) {
                        try {
                            if (rvbVar.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(rvbVar.getObjectSize());
                                try {
                                    rvbVar.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (rvbVar2 != null || rvbVar2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(rvbVar2.getObjectSize());
                                        try {
                                            rvbVar2.serializeToStream(nativeByteBuffer2);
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
                                    hg7Var.b.commitTransaction();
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
                    if (rvbVar2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    hg7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        hg7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                hg7Var.b.commitTransaction();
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
                                hg7Var.b.commitTransaction();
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
                hg7Var.p(e, true);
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
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        xjf xjfVar = (xjf) this.e;
        izd izdVar = (izd) this.f;
        if (!dja.b(xfb.b, tLObject)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            xjfVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        w8d f = yhf.h(i).f();
        if (f != null) {
            f.emoji_status = izdVar.emoji_status;
            jq7.f(i).k(jq7.v5, f);
            rd7.w1(i).C5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        xjfVar.a(null);
    }

    private final void h() {
        v4c v4cVar;
        String str;
        lja ljaVar = (lja) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        p pVar = (p) this.f;
        String s = vd4.s(str2, "|", str3);
        if (!s.equals(ljaVar.X)) {
            ljaVar.X = s;
            n41 m = v4.m(i > 0 ? i : ljaVar.d, a.b, ljaVar.a());
            if (m.b || (v4cVar = (v4c) m.c) == null) {
                v4cVar = null;
            } else {
                v4cVar.trigger = ljaVar.a ? "recovery" : "bind";
                v4cVar.seq = ljaVar.w();
                v4cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                v4cVar.fresh = true;
            }
            ljaVar.Z = v4cVar;
            h18 q = w4.q(a.b);
            t4c t4cVar = new t4c();
            int i2 = 0;
            if (i <= 0 || (((int[]) q.c).length != 0 && !q.b(i))) {
                int[] iArr = (int[]) q.c;
                i = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i > 0) {
                t4cVar.subscription_id = i;
                t4cVar.flags |= 1;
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
                t4cVar.carrier = str;
                if (str == null) {
                    str = (String) q.e;
                    t4cVar.carrier = str;
                }
            } else {
                t4cVar.ambiguous = ((int[]) q.c).length > 1;
                str = (String) q.e;
                t4cVar.carrier = str;
            }
            ljaVar.Y = ((t4cVar.flags & 1) == 0 && !t4cVar.ambiguous && TextUtils.isEmpty(str)) ? null : t4cVar;
        }
        pm.h3(new y9a((Object) pVar, (Object) ljaVar.Y, (Object) ljaVar.Z, (byte) 8));
    }

    private final void i() {
        byte b;
        int i;
        int i2;
        ula ulaVar = (ula) this.c;
        jpd jpdVar = (jpd) this.d;
        n57 n57Var = (n57) this.e;
        nb2 nb2Var = (nb2) this.f;
        int[] iArr = ulaVar.e;
        RLottieNative[] rLottieNativeArr = ulaVar.h1;
        if (ulaVar.Y0) {
            pm.h3(new sla(ulaVar, (byte) 0));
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
                if (i2 < jpdVar.documents.size()) {
                    dsb dsbVar = jpdVar.documents.get(i2);
                    sc4.I(yhf.w0);
                    String z2 = pm.z2(sc4.M(dsbVar, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        pm.h3(new tla(dsbVar, i, n57Var, nb2Var, jpdVar, (byte) 0));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(z2, iArr, null, null);
                        ulaVar.i1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            pm.h3(new sla(ulaVar, (byte) 1));
        } else {
            pm.h3(new ft8(ulaVar, i, nb2Var, b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05db A[Catch: Exception -> 0x0929, TryCatch #3 {Exception -> 0x0929, blocks: (B:237:0x0585, B:239:0x058f, B:241:0x0595, B:242:0x0598, B:244:0x05d5, B:246:0x05db, B:248:0x05e1, B:249:0x05e4, B:251:0x05e9, B:253:0x05ef, B:254:0x05f2, B:257:0x05fb, B:259:0x0605, B:261:0x0615, B:263:0x0621, B:265:0x062d, B:268:0x0675, B:270:0x067b, B:271:0x067e, B:273:0x0687, B:274:0x068a, B:275:0x0694, B:278:0x069e, B:284:0x06b1, B:286:0x06b7, B:294:0x06e8, B:296:0x06ee, B:412:0x063d, B:414:0x064d, B:416:0x0657, B:418:0x0670, B:424:0x059e, B:426:0x05a8, B:428:0x05ae, B:429:0x05b1, B:430:0x05b5, B:432:0x05bf, B:434:0x05c5, B:436:0x05cb, B:437:0x05ce), top: B:236:0x0585 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0605 A[Catch: Exception -> 0x0929, TryCatch #3 {Exception -> 0x0929, blocks: (B:237:0x0585, B:239:0x058f, B:241:0x0595, B:242:0x0598, B:244:0x05d5, B:246:0x05db, B:248:0x05e1, B:249:0x05e4, B:251:0x05e9, B:253:0x05ef, B:254:0x05f2, B:257:0x05fb, B:259:0x0605, B:261:0x0615, B:263:0x0621, B:265:0x062d, B:268:0x0675, B:270:0x067b, B:271:0x067e, B:273:0x0687, B:274:0x068a, B:275:0x0694, B:278:0x069e, B:284:0x06b1, B:286:0x06b7, B:294:0x06e8, B:296:0x06ee, B:412:0x063d, B:414:0x064d, B:416:0x0657, B:418:0x0670, B:424:0x059e, B:426:0x05a8, B:428:0x05ae, B:429:0x05b1, B:430:0x05b5, B:432:0x05bf, B:434:0x05c5, B:436:0x05cb, B:437:0x05ce), top: B:236:0x0585 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x069e A[Catch: Exception -> 0x0929, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0929, blocks: (B:237:0x0585, B:239:0x058f, B:241:0x0595, B:242:0x0598, B:244:0x05d5, B:246:0x05db, B:248:0x05e1, B:249:0x05e4, B:251:0x05e9, B:253:0x05ef, B:254:0x05f2, B:257:0x05fb, B:259:0x0605, B:261:0x0615, B:263:0x0621, B:265:0x062d, B:268:0x0675, B:270:0x067b, B:271:0x067e, B:273:0x0687, B:274:0x068a, B:275:0x0694, B:278:0x069e, B:284:0x06b1, B:286:0x06b7, B:294:0x06e8, B:296:0x06ee, B:412:0x063d, B:414:0x064d, B:416:0x0657, B:418:0x0670, B:424:0x059e, B:426:0x05a8, B:428:0x05ae, B:429:0x05b1, B:430:0x05b5, B:432:0x05bf, B:434:0x05c5, B:436:0x05cb, B:437:0x05ce), top: B:236:0x0585 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x081f A[Catch: Exception -> 0x0959, TryCatch #2 {Exception -> 0x0959, blocks: (B:299:0x0704, B:301:0x0711, B:302:0x0720, B:304:0x0724, B:306:0x073b, B:307:0x073f, B:309:0x0745, B:310:0x0749, B:312:0x0758, B:313:0x0761, B:315:0x0767, B:317:0x076d, B:319:0x0777, B:321:0x0785, B:322:0x078b, B:324:0x0791, B:326:0x079b, B:328:0x07ab, B:329:0x07b4, B:331:0x07ba, B:333:0x07c4, B:335:0x07d2, B:336:0x07d6, B:338:0x07dc, B:340:0x07e2, B:342:0x07ec, B:344:0x07f2, B:345:0x07f5, B:346:0x07fa, B:349:0x0801, B:351:0x0807, B:356:0x0819, B:358:0x081f, B:360:0x082d, B:367:0x0840, B:369:0x084a, B:371:0x0883, B:373:0x089a, B:374:0x089e, B:376:0x08a4, B:377:0x08a8, B:379:0x08b2, B:380:0x08b6, B:382:0x08bc, B:383:0x08c0, B:386:0x08c9, B:388:0x08cf, B:390:0x08d9, B:392:0x0912, B:393:0x091f, B:353:0x0815, B:408:0x0719), top: B:298:0x0704 }] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x082d A[Catch: Exception -> 0x0959, TryCatch #2 {Exception -> 0x0959, blocks: (B:299:0x0704, B:301:0x0711, B:302:0x0720, B:304:0x0724, B:306:0x073b, B:307:0x073f, B:309:0x0745, B:310:0x0749, B:312:0x0758, B:313:0x0761, B:315:0x0767, B:317:0x076d, B:319:0x0777, B:321:0x0785, B:322:0x078b, B:324:0x0791, B:326:0x079b, B:328:0x07ab, B:329:0x07b4, B:331:0x07ba, B:333:0x07c4, B:335:0x07d2, B:336:0x07d6, B:338:0x07dc, B:340:0x07e2, B:342:0x07ec, B:344:0x07f2, B:345:0x07f5, B:346:0x07fa, B:349:0x0801, B:351:0x0807, B:356:0x0819, B:358:0x081f, B:360:0x082d, B:367:0x0840, B:369:0x084a, B:371:0x0883, B:373:0x089a, B:374:0x089e, B:376:0x08a4, B:377:0x08a8, B:379:0x08b2, B:380:0x08b6, B:382:0x08bc, B:383:0x08c0, B:386:0x08c9, B:388:0x08cf, B:390:0x08d9, B:392:0x0912, B:393:0x091f, B:353:0x0815, B:408:0x0719), top: B:298:0x0704 }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x05f9  */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r9v45, types: [jv9, ul3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        e R;
        String lowerCase;
        h42 h42Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        Locale locale;
        String str3;
        List<Address> list;
        List<Address> list2;
        int i4;
        String thoroughfare;
        boolean z2;
        boolean z3;
        String countryName;
        boolean z4;
        boolean z5;
        Address address;
        StringBuilder sb;
        StringBuilder sb2;
        boolean z6;
        String str4;
        String str5;
        String str6;
        int i5;
        final long j;
        boolean z7;
        long j2;
        csb csbVar;
        csb csbVar2;
        str = "";
        long j3 = 0;
        Address address2 = null;
        byte b = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.c;
                c44 c44Var = (c44) this.d;
                c44Var.Q(rd7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                pm.h3(new o97(rd7Var, c44Var, (byte) 1));
                break;
            case 1:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                rkd rkdVar = (rkd) this.d;
                bf bfVar = (bf) this.e;
                int i6 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", rkdVar.user.id);
                SerializedData serializedData = new SerializedData();
                rkdVar.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    bfVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    xc4.g(e, true);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(rkdVar.user);
                hg7.c0(i6).s1(arrayList, null, z, z);
                rd7.w1(i6).n4(rkdVar.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", rkdVar.user.id);
                eVar.presentFragment(new ku1(bundle));
                break;
            case 2:
                int i7 = this.b;
                jlb jlbVar = (jlb) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                if (LaunchActivity.K1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    u56 u56Var = new u56(11, i7, null, R.getParentActivity(), R);
                    u56Var.p1(jlbVar, arrayList2, arrayList3, arrayList4, null);
                    u56Var.show();
                    break;
                }
                break;
            case 3:
                bf[] bfVarArr = (bf[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                hm1 hm1Var = (hm1) this.e;
                e eVar2 = (e) this.f;
                byte b2 = 0;
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.setOnCancelListener(new ah(iArr, i8, hm1Var, b2));
                    eVar2.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            case 4:
                l lVar = (l) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str7 = (String) this.f;
                int i9 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = arrayList5.get(i10);
                    oic oicVar = (oic) hashMap.get(obj);
                    if (obj instanceof qrc) {
                        qrc qrcVar = (qrc) obj;
                        CharSequence z9 = l.z(lVar, lVar.y0[0].c.I, null, qrcVar, qrcVar, oicVar, 1000);
                        if (!TextUtils.isEmpty(z9)) {
                            lowerCase = z9.toString().toLowerCase();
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
                            int indexOf = lowerCase.indexOf(str7, i11);
                            if (indexOf >= 0) {
                                int length = str7.length() + indexOf;
                                if (indexOf == 0 || pm.M1(lowerCase.charAt(indexOf - 1))) {
                                    sx sxVar = new sx();
                                    sxVar.a = indexOf;
                                    sxVar.c = oicVar;
                                    sxVar.b = obj;
                                    arrayList6.add(sxVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                pm.h3(new er6((Object) lVar, i9, (Object) arrayList6, (Object) str7, (byte) 4));
                break;
            case 5:
                h42 h42Var2 = (h42) this.c;
                Locale locale2 = (Locale) this.d;
                String str8 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                h42Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = h42Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str8, 5);
                    fromLocationName2 = h42Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str8, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address3 = fromLocationName.get(i3);
                    Address address4 = (fromLocationName2 == null || i3 >= fromLocationName2.size()) ? address2 : fromLocationName2.get(i3);
                    if (address3.hasLatitude() && address3.hasLongitude()) {
                        list2 = fromLocationName;
                        double latitude = address3.getLatitude();
                        double longitude = address3.getLongitude();
                        StringBuilder sb3 = new StringBuilder();
                        locale = locale2;
                        StringBuilder sb4 = new StringBuilder();
                        str3 = str;
                        StringBuilder sb5 = new StringBuilder();
                        String locality = address3.getLocality();
                        if (TextUtils.isEmpty(locality)) {
                            locality = address3.getAdminArea();
                        }
                        list = fromLocationName2;
                        String str9 = locality;
                        if (address4 != null && TextUtils.isEmpty(address4.getLocality())) {
                            address4.getAdminArea();
                        }
                        i = i12;
                        try {
                            thoroughfare = address3.getThoroughfare();
                            str2 = str8;
                        } catch (Exception unused2) {
                            h42Var = h42Var2;
                        }
                        if (TextUtils.isEmpty(thoroughfare)) {
                            i4 = i3;
                        } else {
                            i4 = i3;
                            try {
                            } catch (Exception unused3) {
                                h42Var = h42Var2;
                            }
                            if (!TextUtils.equals(thoroughfare, address3.getAdminArea())) {
                                if (sb5.length() > 0) {
                                    sb5.append(", ");
                                }
                                sb5.append(thoroughfare);
                                z2 = false;
                                if (TextUtils.isEmpty(str9)) {
                                    z3 = true;
                                } else {
                                    if (sb4.length() > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(str9);
                                    if (sb5 != null) {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(str9);
                                    }
                                    z3 = false;
                                }
                                StringBuilder sb6 = sb5;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                    z4 = z2;
                                    z5 = z3;
                                    address = address4;
                                } else {
                                    z4 = z2;
                                    z5 = z3;
                                    if ("US".equals(address3.getCountryCode()) || "AE".equals(address3.getCountryCode()) || ("GB".equals(address3.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                        String[] split = countryName.split(" ");
                                        int length2 = split.length;
                                        address = address4;
                                        str6 = str3;
                                        int i13 = 0;
                                        while (i13 < length2) {
                                            int i14 = i13;
                                            String str10 = split[i14];
                                            if (str10.length() > 0) {
                                                i5 = length2;
                                                str6 = str6 + str10.charAt(0);
                                            } else {
                                                i5 = length2;
                                            }
                                            i13 = i14 + 1;
                                            length2 = i5;
                                        }
                                    } else {
                                        address = address4;
                                        str6 = countryName;
                                    }
                                    if (sb4.length() > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(str6);
                                    if (sb3.length() > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(countryName);
                                }
                                if (h42Var2.e) {
                                    StringBuilder sb7 = new StringBuilder();
                                    try {
                                        String addressLine = address3.getAddressLine(0);
                                        if (!TextUtils.isEmpty(addressLine)) {
                                            sb7.append(addressLine);
                                        }
                                    } catch (Exception unused4) {
                                    }
                                    if (sb7.length() > 0) {
                                        gfc gfcVar = new gfc();
                                        fwb fwbVar = new fwb();
                                        gfcVar.geo = fwbVar;
                                        fwbVar.lat = latitude;
                                        fwbVar._long = longitude;
                                        gfcVar.query_id = -1L;
                                        gfcVar.title = sb7.toString();
                                        gfcVar.icon = "pin";
                                        gfcVar.address = md6.M0(2131747134, null);
                                        arrayList7.add(gfcVar);
                                    }
                                    h42Var = h42Var2;
                                } else {
                                    if (sb6 == null || sb6.length() <= 0) {
                                        sb = sb3;
                                        h42Var = h42Var2;
                                        sb2 = sb4;
                                    } else {
                                        gfc gfcVar2 = new gfc();
                                        sb = sb3;
                                        fwb fwbVar2 = new fwb();
                                        gfcVar2.geo = fwbVar2;
                                        fwbVar2.lat = latitude;
                                        fwbVar2._long = longitude;
                                        h42Var = h42Var2;
                                        try {
                                            gfcVar2.query_id = -1L;
                                            gfcVar2.title = sb6.toString();
                                            gfcVar2.icon = "pin";
                                            gfcVar2.address = z4 ? md6.M0(2131747127, null) : md6.M0(2131746992, null);
                                        } catch (Exception unused5) {
                                        }
                                        if (address != null) {
                                            ewb ewbVar = new ewb();
                                            gfcVar2.geoAddress = ewbVar;
                                            ewbVar.country_iso2 = address.getCountryCode();
                                            String locality2 = address.getLocality();
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getAdminArea();
                                            }
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getSubAdminArea();
                                            }
                                            String adminArea = address.getAdminArea();
                                            StringBuilder sb8 = new StringBuilder();
                                            if (TextUtils.isEmpty(adminArea)) {
                                                sb2 = sb4;
                                            } else {
                                                sb2 = sb4;
                                                gfcVar2.geoAddress.state = adminArea;
                                            }
                                            if (!TextUtils.isEmpty(locality2)) {
                                                gfcVar2.geoAddress.city = locality2;
                                            }
                                            if (!z4) {
                                                String thoroughfare2 = (TextUtils.equals(address.getThoroughfare(), str9) || TextUtils.equals(address.getThoroughfare(), address.getCountryName())) ? null : address.getThoroughfare();
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getSubLocality(), str9)) {
                                                    str4 = thoroughfare2;
                                                    if (!TextUtils.equals(address.getSubLocality(), address.getCountryName())) {
                                                        str5 = address.getSubLocality();
                                                        if (TextUtils.isEmpty(str5) && !TextUtils.equals(address.getLocality(), str9) && !TextUtils.equals(address.getLocality(), address.getCountryName())) {
                                                            str5 = address.getLocality();
                                                        }
                                                        if (!TextUtils.isEmpty(str5) || TextUtils.equals(str5, adminArea) || TextUtils.equals(str5, address.getCountryName())) {
                                                            sb8 = null;
                                                        } else {
                                                            if (sb8.length() > 0) {
                                                                sb8.append(", ");
                                                            }
                                                            sb8.append(str5);
                                                        }
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                String[] strArr = df6.T;
                                                                if (i15 < 19) {
                                                                    if (strArr[i15].equalsIgnoreCase(sb8.toString())) {
                                                                        z6 = true;
                                                                    } else {
                                                                        i15++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z6 = false;
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            gfcVar2.geoAddress.street = sb8.toString();
                                                        }
                                                        if (!z6) {
                                                            arrayList7.add(gfcVar2);
                                                            if (arrayList7.size() >= i2) {
                                                                pm.h3(new er6((Object) h42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    str4 = thoroughfare2;
                                                }
                                                str5 = str4;
                                                if (TextUtils.isEmpty(str5)) {
                                                    str5 = address.getLocality();
                                                }
                                                if (TextUtils.isEmpty(str5)) {
                                                }
                                                sb8 = null;
                                                if (!TextUtils.isEmpty(sb8)) {
                                                }
                                                z6 = false;
                                                if (!TextUtils.isEmpty(sb8)) {
                                                }
                                                if (!z6) {
                                                }
                                            }
                                        } else {
                                            sb2 = sb4;
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                    }
                                    if (!z5 && !hashSet2.contains(sb2.toString())) {
                                        gfc gfcVar3 = new gfc();
                                        fwb fwbVar3 = new fwb();
                                        gfcVar3.geo = fwbVar3;
                                        fwbVar3.lat = latitude;
                                        fwbVar3._long = longitude;
                                        gfcVar3.query_id = -1L;
                                        gfcVar3.title = sb2.toString();
                                        gfcVar3.icon = "city";
                                        gfcVar3.emoji = df6.b(address3.getCountryCode());
                                        hashSet2.add(gfcVar3.title);
                                        gfcVar3.address = md6.M0(2131747127, null);
                                        if (address != null) {
                                            ewb ewbVar2 = new ewb();
                                            gfcVar3.geoAddress = ewbVar2;
                                            ewbVar2.country_iso2 = address.getCountryCode();
                                            String locality3 = address.getLocality();
                                            if (TextUtils.isEmpty(locality3)) {
                                                locality3 = address.getAdminArea();
                                            }
                                            if (TextUtils.isEmpty(locality3)) {
                                                locality3 = address.getSubAdminArea();
                                            }
                                            String adminArea2 = address.getAdminArea();
                                            if (!TextUtils.isEmpty(adminArea2)) {
                                                gfcVar3.geoAddress.state = adminArea2;
                                            }
                                            if (!TextUtils.isEmpty(locality3)) {
                                                gfcVar3.geoAddress.city = locality3;
                                            }
                                        }
                                        arrayList7.add(gfcVar3);
                                        if (arrayList7.size() >= i2) {
                                            pm.h3(new er6((Object) h42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                        }
                                    }
                                    if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                        gfc gfcVar4 = new gfc();
                                        fwb fwbVar4 = new fwb();
                                        gfcVar4.geo = fwbVar4;
                                        fwbVar4.lat = latitude;
                                        fwbVar4._long = longitude;
                                        gfcVar4.query_id = -1L;
                                        gfcVar4.title = sb.toString();
                                        gfcVar4.icon = "country";
                                        gfcVar4.emoji = df6.b(address3.getCountryCode());
                                        hashSet.add(gfcVar4.title);
                                        gfcVar4.address = md6.M0(2131751677, null);
                                        if (address != null) {
                                            ewb ewbVar3 = new ewb();
                                            gfcVar4.geoAddress = ewbVar3;
                                            ewbVar3.country_iso2 = address.getCountryCode();
                                        }
                                        arrayList7.add(gfcVar4);
                                        if (arrayList7.size() >= i2) {
                                            pm.h3(new er6((Object) h42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                        }
                                    }
                                }
                            }
                        }
                        String subLocality = address3.getSubLocality();
                        if (TextUtils.isEmpty(subLocality)) {
                            String locality4 = address3.getLocality();
                            if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str9)) {
                                sb5 = null;
                                z2 = true;
                                if (TextUtils.isEmpty(str9)) {
                                }
                                StringBuilder sb62 = sb5;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (h42Var2.e) {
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
                        z2 = false;
                        if (TextUtils.isEmpty(str9)) {
                        }
                        StringBuilder sb622 = sb5;
                        countryName = address3.getCountryName();
                        if (TextUtils.isEmpty(countryName)) {
                        }
                        if (h42Var2.e) {
                        }
                    } else {
                        locale = locale2;
                        str3 = str;
                        list = fromLocationName2;
                        list2 = fromLocationName;
                        h42Var = h42Var2;
                        i = i12;
                        str2 = str8;
                        i4 = i3;
                    }
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    locale2 = locale;
                    str = str3;
                    i12 = i;
                    fromLocationName2 = list;
                    str8 = str2;
                    h42Var2 = h42Var;
                    address2 = null;
                }
                h42Var = h42Var2;
                i = i12;
                str2 = str8;
                pm.h3(new er6((Object) h42Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                bvb bvbVar = (bvb) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof k8d) {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(i16).o4(k8dVar.users, false);
                    rd7.w1(i16).h4(k8dVar.chats, false);
                    ArrayList A0 = rd7.A0(k8dVar, m4d.class);
                    int size2 = A0.size();
                    lwb lwbVar = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = A0.get(i17);
                        i17++;
                        lwbVar = ((m4d) obj2).call;
                    }
                    if (LaunchActivity.N1 != null && lwbVar != null) {
                        k0c k0cVar = new k0c();
                        k0cVar.id = lwbVar.id;
                        k0cVar.access_hash = lwbVar.access_hash;
                        efi.g(LaunchActivity.N1, i16, k0cVar, false, lwbVar, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof hsd) {
                    hsd hsdVar = (hsd) tLObject;
                    rd7.w1(i16).o4(hsdVar.users, false);
                    rd7.w1(i16).h4(hsdVar.chats, false);
                    if (LaunchActivity.N1 != null) {
                        k0c k0cVar2 = new k0c();
                        lwb lwbVar2 = hsdVar.call;
                        k0cVar2.id = lwbVar2.id;
                        k0cVar2.access_hash = lwbVar2.access_hash;
                        efi.g(LaunchActivity.N1, i16, k0cVar2, false, lwbVar2, hashSet3);
                        break;
                    }
                } else if (bvbVar != null) {
                    d41.b0(eVar3).f0(bvbVar, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                vf0 vf0Var = (vf0) this.d;
                vf0 vf0Var2 = (vf0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    w8d b22 = rd7.w1(i18).b2(Long.valueOf(jArr[0]));
                    md0 md0Var = new md0((ave) null);
                    md0Var.p(b22);
                    vf0Var.h(b22, md0Var);
                } else {
                    jlb O0 = rd7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    md0 md0Var2 = new md0((ave) null);
                    md0Var2.o(O0);
                    vf0Var.h(O0, md0Var2);
                }
                if (jArr[0] >= 0) {
                    w8d b23 = rd7.w1(i18).b2(Long.valueOf(jArr[0]));
                    if (vf0Var2 != null) {
                        md0 md0Var3 = new md0((ave) null);
                        md0Var3.p(b23);
                        vf0Var2.h(b23, md0Var3);
                    }
                    if (textView != null) {
                        textView.setText(hif.r(b23));
                        break;
                    }
                } else {
                    jlb O02 = rd7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    if (vf0Var2 != null) {
                        md0 md0Var4 = new md0((ave) null);
                        md0Var4.o(O02);
                        vf0Var2.h(O02, md0Var4);
                    }
                    if (textView != null) {
                        textView.setText(O02 != null ? O02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((ku1) this.c).L9(this.b, (Boolean) this.d, (xcd) this.e, (vce) this.f);
                break;
            case 9:
                wt1 wt1Var = (wt1) this.c;
                nq1 nq1Var = (nq1) this.d;
                nq1Var.b = wt1Var.a.getMessagesController().s0(-((jlb) this.e).id, this.b, new yy6((Object) wt1Var, (Object) nq1Var, this.f, (byte) 23));
                break;
            case 10:
                wt1 wt1Var2 = (wt1) this.c;
                int i19 = this.b;
                n57 n57Var = (n57) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                ku1 ku1Var = wt1Var2.a;
                ku1Var.Eb(i19, n57Var.j1(), true, n57.E0(n57Var.k) == ku1Var.i7 ? 1 : 0, true, 0, num, bArr, new pt1(wt1Var2, n57Var, b));
                break;
            case 11:
                ((df3) this.c).W0((TLObject) this.d, (r2c) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final uw9 uw9Var = (uw9) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = uw9Var.n0;
                ?? r10 = uw9Var.z0;
                int i21 = uw9Var.w0;
                uw9Var.H0--;
                if (i20 == uw9Var.h0) {
                    uw9Var.j0 = i20;
                    if (uw9Var.i0 != i20) {
                        r9.b();
                    }
                    if (uw9Var.k0 != i20) {
                        uw9Var.M.clear();
                    }
                    uw9Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!uw9Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof w8d) {
                            w8d w8dVar = (w8d) obj3;
                            rd7.w1(i21).n4(w8dVar, true, z8);
                            j = w8dVar.id;
                        } else if (obj3 instanceof jlb) {
                            jlb jlbVar2 = (jlb) obj3;
                            rd7.w1(i21).f4(true, jlbVar2);
                            j = -jlbVar2.id;
                        } else {
                            if (obj3 instanceof eub) {
                                rd7.w1(i21).k4((eub) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((krb) rd7.w1(i21).W.f(j)) != null) {
                            z7 = z8;
                            j2 = j;
                        } else {
                            hg7 c0 = hg7.c0(i21);
                            z7 = z8;
                            j2 = j;
                            c0.a.b(new if7(c0, j2, new ag7() { // from class: sl3
                                @Override // ag7
                                public final void a(int i24) {
                                    int i25 = uw9.this.w0;
                                    if (i24 != -1) {
                                        yrb yrbVar = new yrb();
                                        long j5 = j;
                                        yrbVar.id = j5;
                                        if (i24 != 0) {
                                            yrbVar.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof jlb) {
                                            yrbVar.flags = lc2.T((jlb) obj4) ? 1 : 0;
                                        }
                                        rd7.w1(i25).W.k(j5, yrbVar);
                                        rd7.w1(i25).y.add(yrbVar);
                                        rd7.w1(i25).m5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (uw9Var.R() && !(obj3 instanceof eub)) {
                            ki3 ki3Var = uw9Var.Y;
                            ?? r4 = z7;
                            char c = (ki3Var == null || ki3Var.a() != j2) ? z7 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    am3 am3Var = (am3) r10.get(r4);
                                    if (am3Var != null && am3Var.c == j2) {
                                        c = 1;
                                    }
                                    c = c;
                                    r4++;
                                }
                            }
                        }
                        i23++;
                        j3 = j4;
                        z8 = z7;
                    }
                    boolean z10 = z8;
                    rd7.w1(i21).o4(arrayList10, true);
                    uw9Var.s = arrayList8;
                    uw9Var.K = arrayList9;
                    r9.f(arrayList8, r10);
                    uw9Var.f();
                    ki3 ki3Var2 = uw9Var.Y;
                    if (ki3Var2 != null) {
                        ki3Var2.e(uw9Var.H0 > 0 ? true : z10, true);
                        uw9Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                co3 co3Var = (co3) this.d;
                sc4 sc4Var = (sc4) this.e;
                dsb dsbVar = (dsb) this.f;
                jq7 f = jq7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(co3Var, iArr2[i25]);
                }
                sc4Var.a0(dsbVar, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                h05 h05Var = (h05) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                cwc cwcVar = (cwc) this.e;
                xjf xjfVar = (xjf) this.f;
                long j5 = h05Var.V1;
                oz4 oz4Var = new oz4(h05Var, xjfVar, (byte) 2);
                boolean z11 = cwcVar.limited;
                new tz4(h05Var, context, i26, cwcVar, j5, oz4Var, z11 && (csbVar2 = h05Var.U1) != null && csbVar2.disallow_limited_stargifts, z11 && (csbVar = h05Var.U1) != null && csbVar.disallow_unique_stargifts).show();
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
                ((m76) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                zi6 zi6Var = (zi6) this.c;
                String str11 = (String) this.d;
                String str12 = (String) this.e;
                String str13 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                k5 k5Var = new k5();
                k5Var.b = "inapp";
                k5Var.a = str11;
                arrayList11.add(k5Var.a());
                xc4.b("LoginBilling querying \"" + str11 + "\" product");
                vj0.h().o(arrayList11, new zh(zi6Var, str11, str12, str13, i27));
                break;
            case 22:
                m17 m17Var = (m17) this.c;
                Pair pair = (Pair) this.d;
                m17Var.b.i.O(((Integer) pair.first).intValue(), (c17) pair.second, (sb6) this.e, (tu6) this.f, this.b);
                break;
            case 23:
                f();
                break;
            case 24:
                jq7 jq7Var = (jq7) this.c;
                View view = (View) this.d;
                cq7 cq7Var = (cq7) this.e;
                bq7 bq7Var = (bq7) this.f;
                int i28 = this.b;
                view.removeOnAttachStateChangeListener(cq7Var);
                jq7Var.n(bq7Var, i28);
                break;
            case 25:
                ut2 ut2Var = (ut2) this.c;
                int i29 = this.b;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                ArrayList arrayList14 = (ArrayList) this.f;
                if (i29 == ut2Var.H) {
                    ut2Var.d = arrayList12;
                    ut2Var.e = arrayList13;
                    ut2Var.K = arrayList14;
                    ut2Var.f.f(arrayList12, null);
                    ut2Var.y = false;
                    ut2Var.f();
                    ut2Var.F();
                    break;
                }
                break;
            case 26:
                g();
                break;
            case 27:
                h();
                break;
            case 28:
                i();
                break;
            default:
                e61 e61Var = (e61) this.c;
                ny0[] ny0VarArr = (ny0[]) this.d;
                int i30 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str14 = (String) this.f;
                e61Var.setLoading(false);
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                }
                nva.v(i30, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    d41.b0(T).V(Collections.singletonList(tLObject2), md6.M0(2131744393, null), pm.X2(md6.a0(null, null, 2131744392, str14)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h87(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ h87(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ h87(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ h87(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
