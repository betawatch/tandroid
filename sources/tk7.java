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
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tk7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        krd krdVar;
        boolean z;
        int i;
        float f;
        wz4 wz4Var = (wz4) this.c;
        a05 a05Var = (a05) this.d;
        TextView textView = a05Var.n;
        pj6 pj6Var = (pj6) this.e;
        krd krdVar2 = (krd) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = wz4Var.k1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        long n = peer == null ? 0L : dm3.n(peer);
        hv hvVar = new hv((Object) wz4Var, n, (byte) 15);
        if (a05Var.w == n) {
            krdVar = krdVar2;
        } else {
            a05Var.w = n;
            boolean isLaidOut = a05Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = a05Var.s;
            a05Var.s = null;
            a05Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(d93.h).withEndAction(new en4(a05Var, view, (byte) 20)).start();
                } else {
                    a05Var.removeView(view);
                }
            }
            if (n != 0) {
                TLObject f2 = kq7.w1(this.b).f2(n);
                String k = f2 instanceof TLRPC.User ? zfe.k((TLRPC.User) f2, true) : f2 instanceof TLRPC.Chat ? ((TLRPC.Chat) f2).title : "";
                int M = an.M(16.0f);
                int M2 = an.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(a05Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                a05Var.r = gradientDrawable;
                String str = k;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = a05Var.r;
                int[] iArr = a05Var.P;
                z = isLaidOut;
                krdVar = krdVar2;
                gradientDrawable2.setColor(gr2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(a05Var.r);
                linearLayout.setOnClickListener(new pk3(hvVar, (byte) 23));
                vg0 vg0Var = new vg0(a05Var.getContext());
                vg0Var.setRoundRadius(M / 2);
                je0 je0Var = new je0((krd) null);
                je0Var.k(f2);
                vg0Var.g(f2, je0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(vg0Var, layoutParams);
                TextView textView2 = new TextView(a05Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(p24.m(an.X2(qo6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-an.M(1.0f));
                linearLayout.addView(textView2, tzg.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = tzg.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                a05Var.addView(linearLayout, d);
                a05Var.s = linearLayout;
            } else {
                krdVar = krdVar2;
                z = isLaidOut;
                i = 2;
                f = 1.0f;
            }
            a05Var.b();
            a05Var.requestLayout();
            if (z) {
                LinearLayout linearLayout2 = a05Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    a05Var.s.setScaleX(0.8f);
                    a05Var.s.setScaleY(0.8f);
                    float f3 = f;
                    a05Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(d93.h).start();
                }
                float f4 = (a05Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = a05Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    a05Var.y = f4;
                    a05Var.h.setTranslationY(a05Var.x + f4);
                    textView.setTranslationY(f4);
                    a05Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    a05Var.H = ofFloat;
                    ofFloat.addUpdateListener(new xz4(a05Var, (byte) 1));
                    a05Var.H.setDuration(320L);
                    a05Var.H.setInterpolator(d93.h);
                    a05Var.H.start();
                }
            }
        }
        pj6Var.setVisibility(tL_collectibleInfo.is_assigned_to_my_wallet ? 0 : 8);
        pj6Var.setText(an.I2(an.S2(qo6.M0(tL_collectibleInfo.assigned_to == null ? 2131750409 : 2131750433, null), -1, 0, new bp4(wz4Var, (byte) 14), krdVar), true));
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
        die dieVar;
        o35 o35Var;
        long j;
        o35 o35Var2;
        int i;
        s35 s35Var = (s35) this.c;
        int i2 = this.b;
        o35 o35Var3 = (o35) this.d;
        r35[] r35VarArr = (r35[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            s35Var.b.c = new n35(qo6.M0(2131754252, null), qo6.M0(2131754245, null), qo6.M0(2131754240, null), qo6.M0(2131748830, null), s35.o);
            dieVar = s35Var.b.s(i2);
            try {
                t35 t35Var = s35Var.b;
                s35Var.m = (((o35) t35Var.e) == null || ((wi4) t35Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                mk4.g(th, true);
                o35Var = dieVar == null ? (o35) dieVar.c : (o35) s35Var.b.e;
                if (o35Var == null) {
                }
                if (a41.a) {
                }
                if (o35Var2 == null) {
                }
                Object[] objArr = new Object[r35VarArr.length];
                if (o35Var2 != null) {
                    while (i < r35VarArr.length) {
                    }
                }
                an.h3(new hoa(s35Var, o35Var2, r5, iArr, o35Var, r35VarArr, o35Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            dieVar = null;
        }
        o35Var = dieVar == null ? (o35) dieVar.c : (o35) s35Var.b.e;
        if (o35Var == null) {
            j = elapsedRealtime;
            o35Var2 = o35Var;
        } else if (o35Var3 == null) {
            j = elapsedRealtime;
            o35Var2 = o35.l;
        } else {
            j = elapsedRealtime;
            o35Var2 = null;
        }
        if (a41.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(dieVar == null ? " no change" : (dieVar.a ? " full" : " incremental") + ", " + dieVar.b + " rows read, " + (o35Var2.a.length + o35Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            mk4.b(sb.toString());
        }
        boolean z = o35Var2 == null && o35Var2 != o35Var3;
        Object[] objArr2 = new Object[r35VarArr.length];
        if (o35Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < r35VarArr.length; i++) {
                try {
                    r35VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    mk4.g(th3, true);
                }
            }
        }
        an.h3(new hoa(s35Var, o35Var2, z, iArr, o35Var, r35VarArr, o35Var3, objArr2));
    }

    private final void c() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        df dfVar = (df) this.f;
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
            imc imcVar = (imc) tLObject;
            Bundle m = sw2.m("onlySelect", true);
            m.putString("importTitle", imcVar.title);
            m.putBoolean("allowSwitchAccount", true);
            if (imcVar.pm) {
                m.putInt("dialogsType", 12);
            } else if (imcVar.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = kq7.w1(i).r4.W3.f.iterator();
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
                    Iterator it2 = kq7.w1(i).r4.V3.f.iterator();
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
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            zp3 zp3Var = new zp3(m);
            zp3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(zp3Var, !an.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof lw6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof lw6), false);
        }
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hc6 hc6Var = (hc6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            hc6Var.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = qo6.M0(R.string.AppName, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                dfVar.X = qo6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                dfVar.X = qo6.M0(2131748718, null);
            } else {
                dfVar.X = qo6.M0(2131748717, null);
            }
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            launchActivity.G0(alertDialog$Builder);
            return;
        }
        if (launchActivity.s0 == null || updates == null || updates.chats.isEmpty()) {
            return;
        }
        TLRPC.Chat chat = updates.chats.get(0);
        chat.left = false;
        chat.kicked = false;
        int i = this.b;
        kq7.w1(i).q4(updates.users, false);
        kq7.w1(i).j4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || kq7.w1(i).C(bundle, (e) w50.g(1, arrayList), null, null)) {
            rx1 rx1Var = new rx1(bundle);
            e38.f(i).k(e38.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(rx1Var, false, true);
        }
    }

    private final void e() {
        x51 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        hc6 hc6Var = (hc6) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) w50.g(1, launchActivity.h0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                kq7.w1(i).j4(arrayList2, false);
                kq7.w1(i).q4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    hw4 hw4Var = new hw4(eVar, false);
                    hw4Var.S1 = -1;
                    hw4Var.W1 = "";
                    hw4Var.X1 = new ArrayList();
                    hw4Var.Z1 = "";
                    hw4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    hw4Var.c2 = arrayList3;
                    hw4Var.t2 = -1;
                    hw4Var.w2 = -5;
                    hw4Var.R1 = str;
                    hw4Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        hw4Var.W1 = tL_textWithEntities.text;
                        hw4Var.X1 = tL_textWithEntities.entities;
                        hw4Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        hw4Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        hw4Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        hw4Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        hw4Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                qp7 qp7Var = (qp7) arrayList4.get(i2);
                                if (qp7Var.a == hw4Var.S1) {
                                    hw4Var.W1 = qp7Var.b;
                                    hw4Var.X1 = qp7Var.c;
                                    hw4Var.Y1 = qp7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    hw4Var.W0();
                    eVar.showDialog(hw4Var);
                    hc6Var.run();
                    return;
                }
                b0 = x51.b0(eVar);
            } else {
                b0 = x51.b0(eVar);
            }
            hc6Var.run();
            return;
        } catch (Exception e) {
            mk4.g(e, true);
            return;
        }
        ayb.v(null, 2131747778, b0, null);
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
        at7 at7Var = (at7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        h3c h3cVar = (h3c) this.e;
        h3c h3cVar2 = (h3c) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            at7Var.b.beginTransaction();
            try {
                at7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = at7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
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
                                executeFast.bindLong(3, vh7.E0(message));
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
                sQLitePreparedStatement = at7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (h3cVar != null) {
                        try {
                            if (h3cVar.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(h3cVar.getObjectSize());
                                try {
                                    h3cVar.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (h3cVar2 != null || h3cVar2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(h3cVar2.getObjectSize());
                                        try {
                                            h3cVar2.serializeToStream(nativeByteBuffer2);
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
                                    at7Var.b.commitTransaction();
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
                    if (h3cVar2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    at7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        at7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                at7Var.b.commitTransaction();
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
                                at7Var.b.commitTransaction();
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
                at7Var.p(e, true);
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
        e38 e38Var = (e38) this.c;
        View view = (View) this.d;
        x28 x28Var = (x28) this.e;
        w28 w28Var = (w28) this.f;
        view.removeOnAttachStateChangeListener(x28Var);
        e38Var.n(w28Var, this.b);
    }

    private final void h() {
        hda hdaVar = (hda) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == hdaVar.I) {
            hdaVar.d = arrayList;
            hdaVar.e = arrayList2;
            hdaVar.L = arrayList3;
            hdaVar.f.f(arrayList, null);
            hdaVar.H = false;
            hdaVar.f();
            hdaVar.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        qhe qheVar = (qhe) this.e;
        bvc bvcVar = (bvc) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            qheVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = mfe.h(i).f();
        if (f != null) {
            f.emoji_status = bvcVar.emoji_status;
            e38.f(i).k(e38.v5, f);
            kq7.w1(i).E5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        qheVar.a(null);
    }

    private final void j() {
        TL_account.inputSimStatus inputsimstatus;
        String str;
        c4b c4bVar = (c4b) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        o oVar = (o) this.f;
        String r = kl4.r(str2, "|", str3);
        if (!r.equals(c4bVar.X)) {
            c4bVar.X = r;
            g4b d = h4b.d(i > 0 ? i : c4bVar.d, a.b, c4bVar.a());
            if (d.b || (inputsimstatus = d.a) == null) {
                inputsimstatus = null;
            } else {
                inputsimstatus.trigger = c4bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = c4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            }
            c4bVar.Z = inputsimstatus;
            je8 e = f4b.e(a.b);
            TL_account.inputSimInfo inputsiminfo = new TL_account.inputSimInfo();
            int i2 = 0;
            if (i <= 0 || (((int[]) e.c).length != 0 && !e.b(i))) {
                int[] iArr = (int[]) e.c;
                i = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i > 0) {
                inputsiminfo.subscription_id = i;
                inputsiminfo.flags |= 1;
                while (true) {
                    int[] iArr2 = (int[]) e.c;
                    if (i2 >= iArr2.length) {
                        str = null;
                        break;
                    } else {
                        if (iArr2[i2] == i) {
                            str = ((String[]) e.d)[i2];
                            break;
                        }
                        i2++;
                    }
                }
                inputsiminfo.carrier = str;
                if (str == null) {
                    str = (String) e.e;
                    inputsiminfo.carrier = str;
                }
            } else {
                inputsiminfo.ambiguous = ((int[]) e.c).length > 1;
                str = (String) e.e;
                inputsiminfo.carrier = str;
            }
            c4bVar.Y = ((inputsiminfo.flags & 1) == 0 && !inputsiminfo.ambiguous && TextUtils.isEmpty(str)) ? null : inputsiminfo;
        }
        an.h3(new kta((Object) oVar, (Object) c4bVar.Y, (Object) c4bVar.Z, (byte) 7));
    }

    private final void k() {
        int i;
        p6b p6bVar = (p6b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        vh7 vh7Var = (vh7) this.e;
        wf2 wf2Var = (wf2) this.f;
        int[] iArr = p6bVar.e;
        RLottieNative[] rLottieNativeArr = p6bVar.h1;
        if (p6bVar.Y0) {
            an.h3(new n6b(p6bVar, (byte) 2));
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
                    hk4.I(mfe.w0);
                    String z2 = an.z2(hk4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        an.h3(new o6b(document, i, vh7Var, wf2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        p6bVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            an.h3(new n6b(p6bVar, (byte) 3));
        } else {
            an.h3(new p89((Object) p6bVar, i, (Object) wf2Var, (byte) 16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x059c A[Catch: Exception -> 0x090b, TryCatch #1 {Exception -> 0x090b, blocks: (B:233:0x0545, B:235:0x054f, B:237:0x0555, B:238:0x0558, B:240:0x0596, B:242:0x059c, B:244:0x05a2, B:245:0x05a5, B:247:0x05aa, B:249:0x05b0, B:250:0x05b3, B:253:0x05bd, B:255:0x05c7, B:257:0x05d7, B:259:0x05e3, B:261:0x05ef, B:264:0x0637, B:266:0x063d, B:267:0x0640, B:269:0x0649, B:270:0x064c, B:271:0x0656, B:274:0x0660, B:280:0x0673, B:282:0x0679, B:290:0x06aa, B:292:0x06b0, B:406:0x05ff, B:408:0x060f, B:410:0x0619, B:412:0x0632, B:418:0x055e, B:420:0x0568, B:422:0x056e, B:423:0x0571, B:424:0x0575, B:426:0x057f, B:428:0x0585, B:430:0x058b, B:431:0x058e), top: B:232:0x0545 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05c7 A[Catch: Exception -> 0x090b, TryCatch #1 {Exception -> 0x090b, blocks: (B:233:0x0545, B:235:0x054f, B:237:0x0555, B:238:0x0558, B:240:0x0596, B:242:0x059c, B:244:0x05a2, B:245:0x05a5, B:247:0x05aa, B:249:0x05b0, B:250:0x05b3, B:253:0x05bd, B:255:0x05c7, B:257:0x05d7, B:259:0x05e3, B:261:0x05ef, B:264:0x0637, B:266:0x063d, B:267:0x0640, B:269:0x0649, B:270:0x064c, B:271:0x0656, B:274:0x0660, B:280:0x0673, B:282:0x0679, B:290:0x06aa, B:292:0x06b0, B:406:0x05ff, B:408:0x060f, B:410:0x0619, B:412:0x0632, B:418:0x055e, B:420:0x0568, B:422:0x056e, B:423:0x0571, B:424:0x0575, B:426:0x057f, B:428:0x0585, B:430:0x058b, B:431:0x058e), top: B:232:0x0545 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0660 A[Catch: Exception -> 0x090b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x090b, blocks: (B:233:0x0545, B:235:0x054f, B:237:0x0555, B:238:0x0558, B:240:0x0596, B:242:0x059c, B:244:0x05a2, B:245:0x05a5, B:247:0x05aa, B:249:0x05b0, B:250:0x05b3, B:253:0x05bd, B:255:0x05c7, B:257:0x05d7, B:259:0x05e3, B:261:0x05ef, B:264:0x0637, B:266:0x063d, B:267:0x0640, B:269:0x0649, B:270:0x064c, B:271:0x0656, B:274:0x0660, B:280:0x0673, B:282:0x0679, B:290:0x06aa, B:292:0x06b0, B:406:0x05ff, B:408:0x060f, B:410:0x0619, B:412:0x0632, B:418:0x055e, B:420:0x0568, B:422:0x056e, B:423:0x0571, B:424:0x0575, B:426:0x057f, B:428:0x0585, B:430:0x058b, B:431:0x058e), top: B:232:0x0545 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x07eb A[Catch: Exception -> 0x093d, TryCatch #0 {Exception -> 0x093d, blocks: (B:295:0x06c6, B:297:0x06d3, B:298:0x06e2, B:300:0x06e6, B:302:0x06fd, B:303:0x0701, B:305:0x0707, B:306:0x070b, B:308:0x071a, B:309:0x072d, B:311:0x0733, B:313:0x073f, B:315:0x0749, B:317:0x0757, B:318:0x075d, B:320:0x0763, B:322:0x076d, B:324:0x077b, B:325:0x077f, B:327:0x0785, B:329:0x078f, B:331:0x079d, B:332:0x07a1, B:334:0x07a7, B:336:0x07ad, B:338:0x07b7, B:340:0x07bd, B:341:0x07c0, B:342:0x07c5, B:345:0x07cc, B:347:0x07d2, B:352:0x07e5, B:354:0x07eb, B:356:0x0801, B:363:0x0816, B:365:0x0820, B:367:0x0859, B:369:0x0870, B:370:0x0874, B:372:0x087a, B:373:0x087e, B:375:0x0888, B:376:0x0892, B:378:0x0898, B:379:0x08a2, B:382:0x08ab, B:384:0x08b1, B:386:0x08bb, B:388:0x08f4, B:389:0x0901, B:349:0x07e1, B:402:0x06db), top: B:294:0x06c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0801 A[Catch: Exception -> 0x093d, TryCatch #0 {Exception -> 0x093d, blocks: (B:295:0x06c6, B:297:0x06d3, B:298:0x06e2, B:300:0x06e6, B:302:0x06fd, B:303:0x0701, B:305:0x0707, B:306:0x070b, B:308:0x071a, B:309:0x072d, B:311:0x0733, B:313:0x073f, B:315:0x0749, B:317:0x0757, B:318:0x075d, B:320:0x0763, B:322:0x076d, B:324:0x077b, B:325:0x077f, B:327:0x0785, B:329:0x078f, B:331:0x079d, B:332:0x07a1, B:334:0x07a7, B:336:0x07ad, B:338:0x07b7, B:340:0x07bd, B:341:0x07c0, B:342:0x07c5, B:345:0x07cc, B:347:0x07d2, B:352:0x07e5, B:354:0x07eb, B:356:0x0801, B:363:0x0816, B:365:0x0820, B:367:0x0859, B:369:0x0870, B:370:0x0874, B:372:0x087a, B:373:0x087e, B:375:0x0888, B:376:0x0892, B:378:0x0898, B:379:0x08a2, B:382:0x08ab, B:384:0x08b1, B:386:0x08bb, B:388:0x08f4, B:389:0x0901, B:349:0x07e1, B:402:0x06db), top: B:294:0x06c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05ba  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e R;
        boolean z;
        String lowerCase;
        zp6 zp6Var;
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
        boolean z2;
        List<Address> list2;
        int i4;
        boolean z3;
        boolean z4;
        String countryName;
        boolean z5;
        boolean z6;
        StringBuilder sb;
        StringBuilder sb2;
        Address address2;
        boolean z7;
        String str4;
        int i5;
        final long j;
        long j2;
        o2c o2cVar;
        o2c o2cVar2;
        str = "";
        long j3 = 0;
        byte b2 = 2;
        Address address3 = null;
        boolean z8 = true;
        boolean z9 = false;
        switch (this.a) {
            case 0:
                kq7 kq7Var = (kq7) this.c;
                ib4 ib4Var = (ib4) this.d;
                ib4Var.b(kq7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                an.h3(new yl7(kq7Var, ib4Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.K1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    kh6 kh6Var = new kh6(11, i6, null, R.getParentActivity(), R);
                    kh6Var.p1(chat, arrayList, arrayList2, arrayList3, null);
                    kh6Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                pkc pkcVar = (pkc) this.d;
                df dfVar = (df) this.e;
                int i7 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", pkcVar.user.id);
                SerializedData serializedData = new SerializedData();
                pkcVar.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    dfVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    mk4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(pkcVar.user);
                at7.b0(i7).r1(arrayList4, null, z, z);
                kq7.w1(i7).p4(pkcVar.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", pkcVar.user.id);
                eVar.presentFragment(new rx1(bundle));
                break;
            case 3:
                df[] dfVarArr = (df[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                ro1 ro1Var = (ro1) this.e;
                e eVar2 = (e) this.f;
                byte b3 = 0;
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new zg(iArr, i8, ro1Var, b3));
                    eVar2.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            case 4:
                o oVar = (o) this.c;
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
                        CharSequence z10 = o.z(oVar, oVar.y0[0].c.I, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z10)) {
                            lowerCase = z10.toString().toLowerCase();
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
                                if (indexOf == 0 || an.M1(lowerCase.charAt(indexOf - 1))) {
                                    my myVar = new my();
                                    myVar.a = indexOf;
                                    myVar.c = pageBlock;
                                    myVar.b = obj;
                                    arrayList6.add(myVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                an.h3(new n27((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                zp6 zp6Var2 = (zp6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                zp6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = zp6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = zp6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address4 = fromLocationName.get(i3);
                    if (fromLocationName2 != null) {
                        b = b2;
                        if (i3 < fromLocationName2.size()) {
                            address = fromLocationName2.get(i3);
                            if (address4.hasLatitude() || !address4.hasLongitude()) {
                                locale = locale2;
                                str3 = str;
                                list = fromLocationName2;
                                z2 = z8;
                                list2 = fromLocationName;
                                zp6Var = zp6Var2;
                                i = i12;
                                str2 = str6;
                                i4 = i3;
                            } else {
                                z2 = z8;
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
                                        zp6Var = zp6Var2;
                                    }
                                    if (!TextUtils.equals(thoroughfare, address4.getAdminArea())) {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(thoroughfare);
                                        z3 = false;
                                        if (TextUtils.isEmpty(str7)) {
                                            z4 = z2;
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
                                            z4 = false;
                                        }
                                        StringBuilder sb6 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                            z5 = z3;
                                            z6 = z4;
                                            i4 = i3;
                                        } else {
                                            z5 = z3;
                                            z6 = z4;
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
                                        if (zp6Var2.e) {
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
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue.geo = tL_geoPoint;
                                                tL_geoPoint.lat = latitude;
                                                tL_geoPoint._long = longitude;
                                                tL_messageMediaVenue.query_id = -1L;
                                                tL_messageMediaVenue.title = sb7.toString();
                                                tL_messageMediaVenue.icon = "pin";
                                                tL_messageMediaVenue.address = qo6.M0(2131747167, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            zp6Var = zp6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                zp6Var = zp6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                zp6Var = zp6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = z5 ? qo6.M0(2131747160, null) : qo6.M0(2131747025, null);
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
                                                    if (!z5) {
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
                                                                String[] strArr = lq6.T;
                                                                if (i15 < 19) {
                                                                    if (strArr[i15].equalsIgnoreCase(sb8.toString())) {
                                                                        z7 = z2;
                                                                    } else {
                                                                        i15++;
                                                                    }
                                                                }
                                                            }
                                                            if (!TextUtils.isEmpty(sb8)) {
                                                                TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                                tL_geoPointAddress4.flags |= 4;
                                                                tL_geoPointAddress4.street = sb8.toString();
                                                            }
                                                            if (!z7) {
                                                                arrayList7.add(tL_messageMediaVenue2);
                                                                if (arrayList7.size() >= i2) {
                                                                    an.h3(new n27((Object) zp6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z7 = false;
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                        }
                                                        if (!z7) {
                                                        }
                                                    }
                                                } else {
                                                    sb2 = sb4;
                                                    address2 = address4;
                                                }
                                                z7 = false;
                                                if (!z7) {
                                                }
                                            }
                                            if (!z6 && !hashSet2.contains(sb2.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue3.geo = tL_geoPoint3;
                                                tL_geoPoint3.lat = latitude;
                                                tL_geoPoint3._long = longitude;
                                                tL_messageMediaVenue3.query_id = -1L;
                                                tL_messageMediaVenue3.title = sb2.toString();
                                                tL_messageMediaVenue3.icon = "city";
                                                tL_messageMediaVenue3.emoji = lq6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = qo6.M0(2131747160, null);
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
                                                    an.h3(new n27((Object) zp6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                            if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue4.geo = tL_geoPoint4;
                                                tL_geoPoint4.lat = latitude;
                                                tL_geoPoint4._long = longitude;
                                                tL_messageMediaVenue4.query_id = -1L;
                                                tL_messageMediaVenue4.title = sb.toString();
                                                tL_messageMediaVenue4.icon = "country";
                                                tL_messageMediaVenue4.emoji = lq6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = qo6.M0(2131751677, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    an.h3(new n27((Object) zp6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                        }
                                    }
                                }
                                String subLocality = address4.getSubLocality();
                                if (TextUtils.isEmpty(subLocality)) {
                                    String locality4 = address4.getLocality();
                                    if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                        z3 = z2;
                                        sb5 = null;
                                        if (TextUtils.isEmpty(str7)) {
                                        }
                                        StringBuilder sb62 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                        }
                                        if (zp6Var2.e) {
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
                                z3 = false;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb622 = sb5;
                                countryName = address4.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (zp6Var2.e) {
                                }
                            }
                            i3 = i4 + 1;
                            fromLocationName = list2;
                            b2 = b;
                            z8 = z2;
                            locale2 = locale;
                            str = str3;
                            fromLocationName2 = list;
                            str6 = str2;
                            i12 = i;
                            zp6Var2 = zp6Var;
                            address3 = null;
                        }
                    } else {
                        b = b2;
                    }
                    address = address3;
                    if (address4.hasLatitude()) {
                    }
                    locale = locale2;
                    str3 = str;
                    list = fromLocationName2;
                    z2 = z8;
                    list2 = fromLocationName;
                    zp6Var = zp6Var2;
                    i = i12;
                    str2 = str6;
                    i4 = i3;
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    b2 = b;
                    z8 = z2;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i12 = i;
                    zp6Var2 = zp6Var;
                    address3 = null;
                }
                zp6Var = zp6Var2;
                i = i12;
                str2 = str6;
                an.h3(new n27((Object) zp6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(i16).q4(updates.users, false);
                    kq7.w1(i16).j4(updates.chats, false);
                    ArrayList A0 = kq7.A0(updates, fcc.class);
                    int size2 = A0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = A0.get(i17);
                        i17++;
                        groupCall = ((fcc) obj2).call;
                    }
                    if (LaunchActivity.N1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        lre.g(LaunchActivity.N1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    kq7.w1(i16).q4(groupcall.users, false);
                    kq7.w1(i16).j4(groupcall.chats, false);
                    if (LaunchActivity.N1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        lre.g(LaunchActivity.N1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    x51.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                vg0 vg0Var = (vg0) this.d;
                vg0 vg0Var2 = (vg0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User b22 = kq7.w1(i18).b2(Long.valueOf(jArr[0]));
                    je0 je0Var = new je0((krd) null);
                    je0Var.q(b22);
                    vg0Var.g(b22, je0Var);
                } else {
                    TLRPC.Chat O0 = kq7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    je0 je0Var2 = new je0((krd) null);
                    je0Var2.p(O0);
                    vg0Var.g(O0, je0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User b23 = kq7.w1(i18).b2(Long.valueOf(jArr[0]));
                    if (vg0Var2 != null) {
                        je0 je0Var3 = new je0((krd) null);
                        je0Var3.q(b23);
                        vg0Var2.g(b23, je0Var3);
                    }
                    if (textView != null) {
                        textView.setText(zfe.r(b23));
                        break;
                    }
                } else {
                    TLRPC.Chat O02 = kq7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    if (vg0Var2 != null) {
                        je0 je0Var4 = new je0((krd) null);
                        je0Var4.p(O02);
                        vg0Var2.g(O02, je0Var4);
                    }
                    if (textView != null) {
                        textView.setText(O02 != null ? O02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((rx1) this.c).L9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (t8d) this.f);
                break;
            case 9:
                bx1 bx1Var = (bx1) this.c;
                xs1 xs1Var = (xs1) this.d;
                xs1Var.b = bx1Var.a.getMessagesController().s0(-((TLRPC.Chat) this.e).id, this.b, new ww1(bx1Var, xs1Var, (rx1) this.f));
                break;
            case 10:
                bx1 bx1Var2 = (bx1) this.c;
                int i19 = this.b;
                vh7 vh7Var = (vh7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                rx1 rx1Var = bx1Var2.a;
                rx1Var.Eb(i19, vh7Var.i1(), true, vh7.E0(vh7Var.k) == rx1Var.i7 ? 1 : 0, true, 0, num, bArr, new lw1(bx1Var2, vh7Var, (byte) 0));
                break;
            case 11:
                ((tk3) this.c).W0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final yr3 yr3Var = (yr3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                rr3 rr3Var = yr3Var.n0;
                ArrayList arrayList11 = yr3Var.z0;
                int i21 = yr3Var.w0;
                yr3Var.H0--;
                if (i20 == yr3Var.h0) {
                    yr3Var.j0 = i20;
                    if (yr3Var.i0 != i20) {
                        rr3Var.b();
                    }
                    if (yr3Var.k0 != i20) {
                        yr3Var.M.clear();
                    }
                    yr3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!yr3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = arrayList11.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            kq7.w1(i21).p4(user, true, z9);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            kq7.w1(i21).h4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                kq7.w1(i21).m4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) kq7.w1(i21).W.f(j)) != null) {
                            j2 = j;
                        } else {
                            at7 b0 = at7.b0(i21);
                            j2 = j;
                            b0.a.b(new as7(b0, j2, new ts7() { // from class: pr3
                                @Override // ts7
                                public final void a(int i24) {
                                    int i25 = yr3.this.w0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = yg2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        kq7.w1(i25).W.k(j5, tL_dialog);
                                        kq7.w1(i25).y.add(tL_dialog);
                                        kq7.w1(i25).o5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (yr3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            ip3 ip3Var = yr3Var.Y;
                            boolean z11 = ip3Var != null && ip3Var.a() == j2;
                            int i24 = 0;
                            while (true) {
                                if (z11) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (i24 < size3) {
                                    xr3 xr3Var = (xr3) arrayList11.get(i24);
                                    if (xr3Var != null && xr3Var.c == j2) {
                                        z11 = true;
                                    }
                                    i24++;
                                }
                            }
                        }
                        i23++;
                        j3 = j4;
                        z9 = false;
                    }
                    kq7.w1(i21).q4(arrayList10, true);
                    yr3Var.s = arrayList8;
                    yr3Var.K = arrayList9;
                    rr3Var.f(arrayList8, arrayList11);
                    yr3Var.f();
                    ip3 ip3Var2 = yr3Var.Y;
                    if (ip3Var2 != null) {
                        ip3Var2.d(yr3Var.H0 > 0, true);
                        yr3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i25 = this.b;
                int[] iArr2 = (int[]) this.c;
                bu3 bu3Var = (bu3) this.d;
                hk4 hk4Var = (hk4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                e38 f = e38.f(i25);
                for (int i26 = 0; i26 < 3; i26++) {
                    f.a(bu3Var, iArr2[i26]);
                }
                hk4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                x85 x85Var = (x85) this.c;
                Context context = (Context) this.d;
                int i27 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                qhe qheVar = (qhe) this.f;
                long j5 = x85Var.V1;
                d85 d85Var = new d85(x85Var, qheVar, b2);
                boolean z12 = starGift.limited;
                new i85(x85Var, context, i27, starGift, j5, d85Var, z12 && (o2cVar2 = x85Var.U1) != null && o2cVar2.disallow_limited_stargifts, z12 && (o2cVar = x85Var.U1) != null && o2cVar.disallow_unique_stargifts).show();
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
                ((ej6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                hu6 hu6Var = (hu6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i28 = this.b;
                ArrayList arrayList12 = new ArrayList();
                r53 r53Var = new r53();
                r53Var.c = "inapp";
                r53Var.b = str9;
                arrayList12.add(r53Var.a());
                mk4.b("LoginBilling querying \"" + str9 + "\" product");
                vk0.h().o(arrayList12, new yh(hu6Var, str9, str10, str11, i28));
                break;
            case 22:
                hd7 hd7Var = (hd7) this.c;
                Pair pair = (Pair) this.d;
                hd7Var.b.i.O(((Integer) pair.first).intValue(), (xc7) pair.second, (kn6) this.e, (p67) this.f, this.b);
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
                z71 z71Var = (z71) this.c;
                d01[] d01VarArr = (d01[]) this.d;
                int i29 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                z71Var.setLoading(false);
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                sgb.v(i29, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    x51.b0(T).V(Collections.singletonList(tLObject2), qo6.M0(2131744432, null), an.X2(qo6.a0(null, null, 2131744431, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tk7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tk7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tk7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ tk7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
