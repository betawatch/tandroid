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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qd7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        kd6 kd6Var;
        wie wieVar;
        int i;
        float f;
        wv4 wv4Var = (wv4) this.c;
        aw4 aw4Var = (aw4) this.d;
        TextView textView = aw4Var.n;
        kd6 kd6Var2 = (kd6) this.e;
        wie wieVar2 = (wie) this.f;
        j8d j8dVar = wv4Var.k1;
        cic cicVar = j8dVar.assigned_to;
        long n = cicVar == null ? 0L : fj3.n(cicVar);
        tu tuVar = new tu((Object) wv4Var, n, (byte) 15);
        if (aw4Var.w == n) {
            kd6Var = kd6Var2;
            wieVar = wieVar2;
        } else {
            aw4Var.w = n;
            boolean isLaidOut = aw4Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = aw4Var.s;
            aw4Var.s = null;
            aw4Var.r = null;
            if (view == null) {
                kd6Var = kd6Var2;
                wieVar = wieVar2;
            } else if (isLaidOut) {
                view.setClickable(false);
                kd6Var = kd6Var2;
                wieVar = wieVar2;
                view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(h63.h).withEndAction(new mj4(aw4Var, view, (byte) 20)).start();
            } else {
                kd6Var = kd6Var2;
                wieVar = wieVar2;
                aw4Var.removeView(view);
            }
            if (n != 0) {
                TLObject f2 = gj7.w1(this.b).f2(n);
                String k = f2 instanceof qzc ? n6f.k((qzc) f2, true) : f2 instanceof tub ? ((tub) f2).title : "";
                int M = nm.M(16.0f);
                int M2 = nm.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(aw4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                aw4Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = aw4Var.r;
                int[] iArr = aw4Var.P;
                String str = k;
                gradientDrawable2.setColor(ro2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(aw4Var.r);
                linearLayout.setOnClickListener(new th3(tuVar, (byte) 23));
                cg0 cg0Var = new cg0(aw4Var.getContext());
                cg0Var.setRoundRadius(M / 2);
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.n(f2);
                cg0Var.g(f2, sd0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(cg0Var, layoutParams);
                TextView textView2 = new TextView(aw4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(nz3.m(nm.X2(ki6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-nm.M(1.0f));
                linearLayout.addView(textView2, nqh.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = nqh.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                aw4Var.addView(linearLayout, d);
                aw4Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            aw4Var.b();
            aw4Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = aw4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    aw4Var.s.setScaleX(0.8f);
                    aw4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    aw4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(h63.h).start();
                }
                float f4 = (aw4Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = aw4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    aw4Var.y = f4;
                    aw4Var.h.setTranslationY(aw4Var.x + f4);
                    textView.setTranslationY(f4);
                    aw4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    aw4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new xv4(aw4Var, (byte) 1));
                    aw4Var.H.setDuration(320L);
                    aw4Var.H.setInterpolator(h63.h);
                    aw4Var.H.start();
                }
            }
        }
        kd6 kd6Var3 = kd6Var;
        kd6Var3.setVisibility(j8dVar.is_assigned_to_my_wallet ? 0 : 8);
        kd6Var3.setText(nm.I2(nm.S2(ki6.M0(j8dVar.assigned_to == null ? 2131750409 : 2131750433, null), -1, 0, new zk4(wv4Var, (byte) 16), wieVar), true));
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
        q8f q8fVar;
        nz4 nz4Var;
        long j;
        nz4 nz4Var2;
        int i;
        rz4 rz4Var = (rz4) this.c;
        int i2 = this.b;
        nz4 nz4Var3 = (nz4) this.d;
        qz4[] qz4VarArr = (qz4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            rz4Var.b.c = new mz4(ki6.M0(2131754252, null), ki6.M0(2131754245, null), ki6.M0(2131754240, null), ki6.M0(2131748830, null), rz4.o);
            q8fVar = rz4Var.b.s(i2);
            try {
                sz4 sz4Var = rz4Var.b;
                rz4Var.m = (((nz4) sz4Var.e) == null || ((df4) sz4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                tg4.g(th, true);
                nz4Var = q8fVar == null ? (nz4) q8fVar.c : (nz4) rz4Var.b.e;
                if (nz4Var == null) {
                }
                if (y21.a) {
                }
                if (nz4Var2 == null) {
                }
                Object[] objArr = new Object[qz4VarArr.length];
                if (nz4Var2 != null) {
                    while (i < qz4VarArr.length) {
                    }
                }
                nm.h3(new gea(rz4Var, nz4Var2, r5, iArr, nz4Var, qz4VarArr, nz4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            q8fVar = null;
        }
        nz4Var = q8fVar == null ? (nz4) q8fVar.c : (nz4) rz4Var.b.e;
        if (nz4Var == null) {
            j = elapsedRealtime;
            nz4Var2 = nz4Var;
        } else if (nz4Var3 == null) {
            j = elapsedRealtime;
            nz4Var2 = nz4.l;
        } else {
            j = elapsedRealtime;
            nz4Var2 = null;
        }
        if (y21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(q8fVar == null ? " no change" : (q8fVar.a ? " full" : " incremental") + ", " + q8fVar.b + " rows read, " + (nz4Var2.a.length + nz4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            tg4.b(sb.toString());
        }
        boolean z = nz4Var2 == null && nz4Var2 != nz4Var3;
        Object[] objArr2 = new Object[qz4VarArr.length];
        if (nz4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < qz4VarArr.length; i++) {
                try {
                    qz4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    tg4.g(th3, true);
                }
            }
        }
        nm.h3(new gea(rz4Var, nz4Var2, z, iArr, nz4Var, qz4VarArr, nz4Var3, objArr2));
    }

    private final void c() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ze zeVar = (ze) this.f;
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
            icd icdVar = (icd) tLObject;
            Bundle m = du2.m("onlySelect", true);
            m.putString("importTitle", icdVar.title);
            m.putBoolean("allowSwitchAccount", true);
            if (icdVar.pm) {
                m.putInt("dialogsType", 12);
            } else if (icdVar.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ((Set) gj7.w1(i).r4.V3.g).iterator();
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
                    Iterator it2 = ((Set) gj7.w1(i).r4.U3.g).iterator();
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
            xjb.w();
            mg5 mg5Var = mg5.r5;
            if (mg5Var != null) {
                mg5Var.dismiss();
            }
            kz9 kz9Var = kz9.T0;
            if (kz9Var != null) {
                kz9Var.dismiss();
            }
            if (nm.S1()) {
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            zm3 zm3Var = new zm3(m);
            zm3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(zm3Var, !nm.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof dq6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof dq6), false);
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        j66 j66Var = (j66) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ezc ezcVar = (ezc) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            j66Var.run();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ki6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                zeVar.X = ki6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                zeVar.X = ki6.M0(2131748718, null);
            } else {
                zeVar.X = ki6.M0(2131748717, null);
            }
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            launchActivity.G0(alertDialog$Builder);
            return;
        }
        if (launchActivity.s0 == null || ezcVar == null || ezcVar.chats.isEmpty()) {
            return;
        }
        tub tubVar = ezcVar.chats.get(0);
        tubVar.left = false;
        tubVar.kicked = false;
        int i = this.b;
        gj7.w1(i).q4(ezcVar.users, false);
        gj7.w1(i).j4(ezcVar.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", tubVar.id);
        if (arrayList.isEmpty() || gj7.w1(i).C(bundle, (e) h50.g(1, arrayList), null, null)) {
            yv1 yv1Var = new yv1(bundle);
            yv7.f(i).k(yv7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(yv1Var, false, true);
        }
    }

    private final void e() {
        u41 b0;
        ArrayList<qzc> arrayList;
        ArrayList<tub> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        j66 j66Var = (j66) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) h50.g(1, launchActivity.h0);
        try {
            if (tLObject instanceof t6d) {
                t6d t6dVar = (t6d) tLObject;
                boolean z = t6dVar instanceof u6d;
                if (z) {
                    u6d u6dVar = (u6d) t6dVar;
                    arrayList2 = u6dVar.chats;
                    arrayList = u6dVar.users;
                } else if (t6dVar instanceof v6d) {
                    v6d v6dVar = (v6d) t6dVar;
                    arrayList2 = v6dVar.chats;
                    arrayList = v6dVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                gj7.w1(i).j4(arrayList2, false);
                gj7.w1(i).q4(arrayList, false);
                if (!z || !((u6d) t6dVar).peers.isEmpty()) {
                    is4 is4Var = new is4(eVar, false);
                    is4Var.S1 = -1;
                    is4Var.W1 = "";
                    is4Var.X1 = new ArrayList();
                    is4Var.Z1 = "";
                    is4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    is4Var.c2 = arrayList3;
                    is4Var.t2 = -1;
                    is4Var.w2 = -5;
                    is4Var.R1 = str;
                    is4Var.T1 = t6dVar;
                    arrayList3.clear();
                    if (z) {
                        u6d u6dVar2 = (u6d) t6dVar;
                        TLRPC.TL_textWithEntities tL_textWithEntities = u6dVar2.title;
                        is4Var.W1 = tL_textWithEntities.text;
                        is4Var.X1 = tL_textWithEntities.entities;
                        is4Var.Y1 = u6dVar2.title_noanimate;
                        is4Var.a2 = u6dVar2.peers;
                    } else if (t6dVar instanceof v6d) {
                        v6d v6dVar2 = (v6d) t6dVar;
                        is4Var.a2 = v6dVar2.missing_peers;
                        is4Var.d2 = v6dVar2.already_peers;
                        is4Var.S1 = v6dVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ni7 ni7Var = (ni7) arrayList4.get(i2);
                                if (ni7Var.a == is4Var.S1) {
                                    is4Var.W1 = ni7Var.b;
                                    is4Var.X1 = ni7Var.c;
                                    is4Var.Y1 = ni7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    is4Var.W0();
                    eVar.showDialog(is4Var);
                    j66Var.run();
                    return;
                }
                b0 = u41.b0(eVar);
            } else {
                b0 = u41.b0(eVar);
            }
            j66Var.run();
            return;
        } catch (Exception e) {
            tg4.g(e, true);
            return;
        }
        emb.w(null, 2131747778, b0, null);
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
        xl7 xl7Var = (xl7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        l0c l0cVar = (l0c) this.e;
        l0c l0cVar2 = (l0c) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            xl7Var.b.beginTransaction();
            try {
                xl7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = xl7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                        if (message != null && message.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(message.getObjectSize());
                            try {
                                message.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, xa7.E0(message));
                                executeFast.bindInteger(4, message.id);
                                executeFast.bindInteger(5, message.date);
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
                sQLitePreparedStatement = xl7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (l0cVar != null) {
                        try {
                            if (l0cVar.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(l0cVar.getObjectSize());
                                try {
                                    l0cVar.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (l0cVar2 != null || l0cVar2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(l0cVar2.getObjectSize());
                                        try {
                                            l0cVar2.serializeToStream(nativeByteBuffer2);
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
                                    xl7Var.b.commitTransaction();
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
                    if (l0cVar2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    xl7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        xl7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                xl7Var.b.commitTransaction();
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
                                xl7Var.b.commitTransaction();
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
                xl7Var.p(e, true);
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
        yv7 yv7Var = (yv7) this.c;
        View view = (View) this.d;
        rv7 rv7Var = (rv7) this.e;
        qv7 qv7Var = (qv7) this.f;
        view.removeOnAttachStateChangeListener(rv7Var);
        yv7Var.n(qv7Var, this.b);
    }

    private final void h() {
        o3a o3aVar = (o3a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == o3aVar.I) {
            o3aVar.d = arrayList;
            o3aVar.e = arrayList2;
            o3aVar.L = arrayList3;
            o3aVar.f.f(arrayList, null);
            o3aVar.H = false;
            o3aVar.f();
            o3aVar.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        d8f d8fVar = (d8f) this.e;
        gnd gndVar = (gnd) this.f;
        if (!emb.d(hqb.b, tLObject)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            d8fVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        qzc f = b6f.h(i).f();
        if (f != null) {
            f.emoji_status = gndVar.emoji_status;
            yv7.f(i).k(yv7.v5, f);
            gj7.w1(i).E5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        d8fVar.a(null);
    }

    private final void j() {
        s7c s7cVar;
        String str;
        eta etaVar = (eta) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        p pVar = (p) this.f;
        String r = rh4.r(str2, "|", str3);
        if (!r.equals(etaVar.X)) {
            etaVar.X = r;
            e51 m = t4.m(i > 0 ? i : etaVar.d, a.b, etaVar.a());
            if (m.b || (s7cVar = (s7c) m.c) == null) {
                s7cVar = null;
            } else {
                s7cVar.trigger = etaVar.a ? "recovery" : "bind";
                s7cVar.seq = etaVar.w();
                s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                s7cVar.fresh = true;
            }
            etaVar.Z = s7cVar;
            p68 q = u4.q(a.b);
            q7c q7cVar = new q7c();
            int i2 = 0;
            if (i <= 0 || (((int[]) q.c).length != 0 && !q.b(i))) {
                int[] iArr = (int[]) q.c;
                i = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i > 0) {
                q7cVar.subscription_id = i;
                q7cVar.flags |= 1;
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
                q7cVar.carrier = str;
                if (str == null) {
                    str = (String) q.e;
                    q7cVar.carrier = str;
                }
            } else {
                q7cVar.ambiguous = ((int[]) q.c).length > 1;
                str = (String) q.e;
                q7cVar.carrier = str;
            }
            etaVar.Y = ((q7cVar.flags & 1) == 0 && !q7cVar.ambiguous && TextUtils.isEmpty(str)) ? null : q7cVar;
        }
        nm.h3(new xna((Object) pVar, (Object) etaVar.Y, (Object) etaVar.Z, (byte) 6));
    }

    private final void k() {
        int i;
        nva nvaVar = (nva) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        xa7 xa7Var = (xa7) this.e;
        od2 od2Var = (od2) this.f;
        int[] iArr = nvaVar.e;
        RLottieNative[] rLottieNativeArr = nvaVar.h1;
        if (nvaVar.Y0) {
            nm.h3(new lva(nvaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                int i3 = i2 == 0 ? 1 : i2 == 1 ? 8 : i2 == 2 ? 14 : i2 == 3 ? 20 : 2;
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    og4.I(b6f.w0);
                    String z2 = nm.z2(og4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        nm.h3(new mva(document, i, xa7Var, od2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        nvaVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            nm.h3(new lva(nvaVar, (byte) 3));
        } else {
            nm.h3(new wz8((Object) nvaVar, i, (Object) od2Var, (byte) 16));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05ab A[Catch: Exception -> 0x091a, TryCatch #1 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05d6 A[Catch: Exception -> 0x091a, TryCatch #1 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x066f A[Catch: Exception -> 0x091a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0810 A[Catch: Exception -> 0x094c, TryCatch #0 {Exception -> 0x094c, blocks: (B:295:0x06d5, B:297:0x06e2, B:298:0x06f1, B:300:0x06f5, B:302:0x070c, B:303:0x0710, B:305:0x0716, B:306:0x071a, B:308:0x0729, B:309:0x073c, B:311:0x0742, B:313:0x074e, B:315:0x0758, B:317:0x0766, B:318:0x076c, B:320:0x0772, B:322:0x077c, B:324:0x078a, B:325:0x078e, B:327:0x0794, B:329:0x079e, B:331:0x07ac, B:332:0x07b0, B:334:0x07b6, B:336:0x07bc, B:338:0x07c6, B:340:0x07cc, B:341:0x07cf, B:342:0x07d4, B:345:0x07db, B:347:0x07e1, B:352:0x07f4, B:354:0x07fa, B:356:0x0810, B:363:0x0825, B:365:0x082f, B:367:0x0868, B:369:0x087f, B:370:0x0883, B:372:0x0889, B:373:0x088d, B:375:0x0897, B:376:0x08a1, B:378:0x08a7, B:379:0x08b1, B:382:0x08ba, B:384:0x08c0, B:386:0x08ca, B:388:0x0903, B:389:0x0910, B:349:0x07f0, B:402:0x06ea), top: B:294:0x06d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05c9  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r9v21, types: [qo3, v3a] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e R;
        boolean z;
        String lowerCase;
        sj6 sj6Var;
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
        lyb lybVar;
        lyb lybVar2;
        str = "";
        long j3 = 0;
        byte b8 = 2;
        Address address3 = null;
        byte b9 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.c;
                s74 s74Var = (s74) this.d;
                s74Var.b(gj7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                nm.h3(new ue7(gj7Var, s74Var, (byte) 1));
                break;
            case 1:
                ze[] zeVarArr = (ze[]) this.c;
                int[] iArr = (int[]) this.d;
                int i6 = this.b;
                gn1 gn1Var = (gn1) this.e;
                e eVar = (e) this.f;
                byte b10 = 0;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new wg(iArr, i6, gn1Var, b10));
                    eVar.showDialog(zeVarArr[0]);
                    break;
                }
                break;
            case 2:
                int i7 = this.b;
                tub tubVar = (tub) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.K1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    gb6 gb6Var = new gb6(11, i7, null, R.getParentActivity(), R);
                    gb6Var.p1(tubVar, arrayList, arrayList2, arrayList3, null);
                    gb6Var.show();
                    break;
                }
                break;
            case 3:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                n9d n9dVar = (n9d) this.d;
                ze zeVar2 = (ze) this.e;
                int i8 = this.b;
                e eVar2 = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", n9dVar.user.id);
                SerializedData serializedData = new SerializedData();
                n9dVar.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    zeVar2.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    tg4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(n9dVar.user);
                xl7.b0(i8).r1(arrayList4, null, z, z);
                gj7.w1(i8).p4(n9dVar.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", n9dVar.user.id);
                eVar2.presentFragment(new yv1(bundle));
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
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z4 = l.z(lVar, lVar.y0[0].c.I, null, richText, richText, pageBlock, 1000);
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
                                if (indexOf == 0 || nm.M1(lowerCase.charAt(indexOf - 1))) {
                                    wx wxVar = new wx();
                                    wxVar.a = indexOf;
                                    wxVar.c = pageBlock;
                                    wxVar.b = obj;
                                    arrayList6.add(wxVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                nm.h3(new qv6((Object) lVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                sj6 sj6Var2 = (sj6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                sj6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = sj6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = sj6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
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
                                sj6Var = sj6Var2;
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
                                        sj6Var = sj6Var2;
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
                                        if (sj6Var2.e) {
                                            StringBuilder sb7 = new StringBuilder();
                                            try {
                                                String addressLine = address4.getAddressLine(0);
                                                if (!TextUtils.isEmpty(addressLine)) {
                                                    sb7.append(addressLine);
                                                }
                                            } catch (Exception unused3) {
                                            }
                                            if (sb7.length() > 0) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                                u0c u0cVar = new u0c();
                                                tL_messageMediaVenue.geo = u0cVar;
                                                u0cVar.lat = latitude;
                                                u0cVar._long = longitude;
                                                tL_messageMediaVenue.query_id = -1L;
                                                tL_messageMediaVenue.title = sb7.toString();
                                                tL_messageMediaVenue.icon = "pin";
                                                tL_messageMediaVenue.address = ki6.M0(2131747167, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            sj6Var = sj6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                sj6Var = sj6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                u0c u0cVar2 = new u0c();
                                                tL_messageMediaVenue2.geo = u0cVar2;
                                                u0cVar2.lat = latitude;
                                                u0cVar2._long = longitude;
                                                sj6Var = sj6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? ki6.M0(2131747160, null) : ki6.M0(2131747025, null);
                                                } catch (Exception unused4) {
                                                }
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                                    tL_geoPointAddress.country_iso2 = address5.getCountryCode();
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
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress2.state = adminArea;
                                                        address2 = address4;
                                                        tL_geoPointAddress2.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality2)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress3.city = locality2;
                                                        tL_geoPointAddress3.flags |= 2;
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
                                                                String[] strArr = ek6.T;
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
                                                            TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                            tL_geoPointAddress4.flags |= 4;
                                                            tL_geoPointAddress4.street = sb8.toString();
                                                        }
                                                        if (b7 == 0) {
                                                            arrayList7.add(tL_messageMediaVenue2);
                                                            if (arrayList7.size() >= i2) {
                                                                nm.h3(new qv6((Object) sj6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                                u0c u0cVar3 = new u0c();
                                                tL_messageMediaVenue3.geo = u0cVar3;
                                                u0cVar3.lat = latitude;
                                                u0cVar3._long = longitude;
                                                tL_messageMediaVenue3.query_id = -1L;
                                                tL_messageMediaVenue3.title = sb2.toString();
                                                tL_messageMediaVenue3.icon = "city";
                                                tL_messageMediaVenue3.emoji = ek6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = ki6.M0(2131747160, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                    tL_geoPointAddress5.country_iso2 = address5.getCountryCode();
                                                    String locality3 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea2 = address5.getAdminArea();
                                                    if (!TextUtils.isEmpty(adminArea2)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress6 = tL_messageMediaVenue3.geoAddress;
                                                        tL_geoPointAddress6.state = adminArea2;
                                                        tL_geoPointAddress6.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality3)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress7 = tL_messageMediaVenue3.geoAddress;
                                                        tL_geoPointAddress7.city = locality3;
                                                        tL_geoPointAddress7.flags |= 2;
                                                    }
                                                }
                                                arrayList7.add(tL_messageMediaVenue3);
                                                if (arrayList7.size() >= i2) {
                                                    nm.h3(new qv6((Object) sj6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                            if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                                u0c u0cVar4 = new u0c();
                                                tL_messageMediaVenue4.geo = u0cVar4;
                                                u0cVar4.lat = latitude;
                                                u0cVar4._long = longitude;
                                                tL_messageMediaVenue4.query_id = -1L;
                                                tL_messageMediaVenue4.title = sb.toString();
                                                tL_messageMediaVenue4.icon = "country";
                                                tL_messageMediaVenue4.emoji = ek6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = ki6.M0(2131751677, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    nm.h3(new qv6((Object) sj6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                        if (sj6Var2.e) {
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
                                if (sj6Var2.e) {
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
                            sj6Var2 = sj6Var;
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
                    sj6Var = sj6Var2;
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
                    sj6Var2 = sj6Var;
                    address3 = null;
                }
                sj6Var = sj6Var2;
                i = i12;
                str2 = str6;
                nm.h3(new qv6((Object) sj6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(i16).q4(ezcVar.users, false);
                    gj7.w1(i16).j4(ezcVar.chats, false);
                    ArrayList A0 = gj7.A0(ezcVar, hvc.class);
                    int size2 = A0.size();
                    a1c a1cVar = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = A0.get(i17);
                        i17++;
                        a1cVar = ((hvc) obj2).call;
                    }
                    if (LaunchActivity.N1 != null && a1cVar != null) {
                        i4c i4cVar = new i4c();
                        i4cVar.id = a1cVar.id;
                        i4cVar.access_hash = a1cVar.access_hash;
                        yhf.g(LaunchActivity.N1, i16, i4cVar, false, a1cVar, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof ogd) {
                    ogd ogdVar = (ogd) tLObject;
                    gj7.w1(i16).q4(ogdVar.users, false);
                    gj7.w1(i16).j4(ogdVar.chats, false);
                    if (LaunchActivity.N1 != null) {
                        i4c i4cVar2 = new i4c();
                        a1c a1cVar2 = ogdVar.call;
                        i4cVar2.id = a1cVar2.id;
                        i4cVar2.access_hash = a1cVar2.access_hash;
                        yhf.g(LaunchActivity.N1, i16, i4cVar2, false, a1cVar2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    u41.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                cg0 cg0Var = (cg0) this.d;
                cg0 cg0Var2 = (cg0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    qzc b22 = gj7.w1(i18).b2(Long.valueOf(jArr[0]));
                    sd0 sd0Var = new sd0((wie) null);
                    sd0Var.p(b22);
                    cg0Var.g(b22, sd0Var);
                } else {
                    tub O0 = gj7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    sd0 sd0Var2 = new sd0((wie) null);
                    sd0Var2.o(O0);
                    cg0Var.g(O0, sd0Var2);
                }
                if (jArr[0] >= 0) {
                    qzc b23 = gj7.w1(i18).b2(Long.valueOf(jArr[0]));
                    if (cg0Var2 != null) {
                        sd0 sd0Var3 = new sd0((wie) null);
                        sd0Var3.p(b23);
                        cg0Var2.g(b23, sd0Var3);
                    }
                    if (textView != null) {
                        textView.setText(n6f.r(b23));
                        break;
                    }
                } else {
                    tub O02 = gj7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    if (cg0Var2 != null) {
                        sd0 sd0Var4 = new sd0((wie) null);
                        sd0Var4.o(O02);
                        cg0Var2.g(O02, sd0Var4);
                    }
                    if (textView != null) {
                        textView.setText(O02 != null ? O02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((yv1) this.c).L9(this.b, (Boolean) this.d, (j2d) this.e, (r0e) this.f);
                break;
            case 9:
                kv1 kv1Var = (kv1) this.c;
                lr1 lr1Var = (lr1) this.d;
                lr1Var.b = kv1Var.a.getMessagesController().s0(-((tub) this.e).id, this.b, new w37((Object) kv1Var, (Object) lr1Var, this.f, (byte) 22));
                break;
            case 10:
                kv1 kv1Var2 = (kv1) this.c;
                int i19 = this.b;
                xa7 xa7Var = (xa7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                yv1 yv1Var = kv1Var2.a;
                yv1Var.Eb(i19, xa7Var.j1(), true, xa7.E0(xa7Var.k) == yv1Var.i7 ? 1 : 0, true, 0, num, bArr, new xu1(kv1Var2, xa7Var, b9));
                break;
            case 11:
                ((xh3) this.c).W0((TLObject) this.d, (p5c) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final xo3 xo3Var = (xo3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = xo3Var.n0;
                ?? r10 = xo3Var.z0;
                int i21 = xo3Var.w0;
                xo3Var.H0--;
                if (i20 == xo3Var.h0) {
                    xo3Var.j0 = i20;
                    if (xo3Var.i0 != i20) {
                        r9.b();
                    }
                    if (xo3Var.k0 != i20) {
                        xo3Var.M.clear();
                    }
                    xo3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!xo3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof qzc) {
                            qzc qzcVar = (qzc) obj3;
                            gj7.w1(i21).p4(qzcVar, true, z3);
                            j = qzcVar.id;
                        } else if (obj3 instanceof tub) {
                            tub tubVar2 = (tub) obj3;
                            gj7.w1(i21).h4(tubVar2, true);
                            j = -tubVar2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                gj7.w1(i21).m4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((yxb) gj7.w1(i21).W.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            xl7 b0 = xl7.b0(i21);
                            z2 = z3;
                            j2 = j;
                            b0.a.b(new vk7(b0, j2, new ql7() { // from class: oo3
                                @Override // ql7
                                public final void a(int i24) {
                                    int i25 = xo3.this.w0;
                                    if (i24 != -1) {
                                        iyb iybVar = new iyb();
                                        long j5 = j;
                                        iybVar.id = j5;
                                        if (i24 != 0) {
                                            iybVar.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof tub) {
                                            iybVar.flags = pe2.T((tub) obj4) ? 1 : 0;
                                        }
                                        gj7.w1(i25).W.k(j5, iybVar);
                                        gj7.w1(i25).y.add(iybVar);
                                        gj7.w1(i25).o5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (xo3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            dl3 dl3Var = xo3Var.Y;
                            ?? r4 = z2;
                            char c = (dl3Var == null || dl3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    wo3 wo3Var = (wo3) r10.get(r4);
                                    if (wo3Var != null && wo3Var.c == j2) {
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
                    gj7.w1(i21).q4(arrayList10, true);
                    xo3Var.s = arrayList8;
                    xo3Var.K = arrayList9;
                    r9.f(arrayList8, r10);
                    xo3Var.f();
                    dl3 dl3Var2 = xo3Var.Y;
                    if (dl3Var2 != null) {
                        dl3Var2.e(xo3Var.H0 > 0 ? true : z5, true);
                        xo3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                ar3 ar3Var = (ar3) this.d;
                og4 og4Var = (og4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                yv7 f = yv7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(ar3Var, iArr2[i25]);
                }
                og4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                w45 w45Var = (w45) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                d8f d8fVar = (d8f) this.f;
                long j5 = w45Var.V1;
                b45 b45Var = new b45(w45Var, d8fVar, b8);
                boolean z6 = starGift.limited;
                new g45(w45Var, context, i26, starGift, j5, b45Var, z6 && (lybVar2 = w45Var.U1) != null && lybVar2.disallow_limited_stargifts, z6 && (lybVar = w45Var.U1) != null && lybVar.disallow_unique_stargifts).show();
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
                ((zc6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                zn6 zn6Var = (zn6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                q75 q75Var = new q75();
                q75Var.b = "inapp";
                q75Var.a = str9;
                arrayList11.add(q75Var.a());
                tg4.b("LoginBilling querying \"" + str9 + "\" product");
                ck0.h().o(arrayList11, new wh(zn6Var, str9, str10, str11, i27));
                break;
            case 22:
                k67 k67Var = (k67) this.c;
                Pair pair = (Pair) this.d;
                k67Var.b.i.O(((Integer) pair.first).intValue(), (a67) pair.second, (eh6) this.e, (rz6) this.f, this.b);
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
                v61 v61Var = (v61) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                int i28 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                v61Var.setLoading(false);
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                o5b.v(i28, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    u41.b0(T).V(Collections.singletonList(tLObject2), ki6.M0(2131744432, null), nm.X2(ki6.a0(null, null, 2131744431, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qd7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ qd7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ qd7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ qd7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
