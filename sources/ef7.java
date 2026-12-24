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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ef7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        ud6 ud6Var;
        k0c k0cVar;
        int i;
        float f;
        cv4 cv4Var = (cv4) this.c;
        gv4 gv4Var = (gv4) this.d;
        TextView textView = gv4Var.n;
        ud6 ud6Var2 = (ud6) this.e;
        k0c k0cVar2 = (k0c) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = cv4Var.h1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        long n = peer == null ? 0L : qi3.n(peer);
        hu huVar = new hu((Object) cv4Var, n, (byte) 16);
        if (gv4Var.w == n) {
            ud6Var = ud6Var2;
            k0cVar = k0cVar2;
        } else {
            gv4Var.w = n;
            boolean isLaidOut = gv4Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = gv4Var.s;
            gv4Var.s = null;
            gv4Var.r = null;
            if (view == null) {
                ud6Var = ud6Var2;
                k0cVar = k0cVar2;
            } else if (isLaidOut) {
                view.setClickable(false);
                ud6Var = ud6Var2;
                k0cVar = k0cVar2;
                view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(a73.h).withEndAction(new pi4(gv4Var, view, (byte) 12)).start();
            } else {
                ud6Var = ud6Var2;
                k0cVar = k0cVar2;
                gv4Var.removeView(view);
            }
            if (n != 0) {
                TLObject d2 = pk7.u1(this.b).d2(n);
                String k = d2 instanceof TLRPC.User ? moc.k((TLRPC.User) d2, true) : d2 instanceof TLRPC.Chat ? ((TLRPC.Chat) d2).title : "";
                int M = bm.M(16.0f);
                int M2 = bm.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(gv4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gv4Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = gv4Var.r;
                int[] iArr = gv4Var.M;
                String str = k;
                gradientDrawable2.setColor(fp2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(gv4Var.r);
                linearLayout.setOnClickListener(new th3(huVar, (byte) 22));
                mf0 mf0Var = new mf0(gv4Var.getContext());
                mf0Var.setRoundRadius(M / 2);
                ad0 ad0Var = new ad0((k0c) null);
                ad0Var.k(d2);
                mf0Var.g(d2, ad0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(mf0Var, layoutParams);
                TextView textView2 = new TextView(gv4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(sy3.m(bm.W2(wi6.a0(null, null, 2131750460, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-bm.M(1.0f));
                linearLayout.addView(textView2, o6f.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = o6f.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                gv4Var.addView(linearLayout, d);
                gv4Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            gv4Var.b();
            gv4Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = gv4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    gv4Var.s.setScaleX(0.8f);
                    gv4Var.s.setScaleY(0.8f);
                    float f2 = f;
                    gv4Var.s.animate().alpha(f2).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(a73.h).start();
                }
                float f3 = (gv4Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = gv4Var.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f3 != 0.0f) {
                    gv4Var.y = f3;
                    gv4Var.h.setTranslationY(gv4Var.x + f3);
                    textView.setTranslationY(f3);
                    gv4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f3;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    gv4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new dv4(gv4Var, (byte) 1));
                    gv4Var.E.setDuration(320L);
                    gv4Var.E.setInterpolator(a73.h);
                    gv4Var.E.start();
                }
            }
        }
        ud6 ud6Var3 = ud6Var;
        ud6Var3.setVisibility(tL_collectibleInfo.is_assigned_to_my_wallet ? 0 : 8);
        ud6Var3.setText(bm.H2(bm.R2(wi6.M0(tL_collectibleInfo.assigned_to == null ? 2131750443 : 2131750466, null), -1, 0, new mn4(cv4Var, (byte) 9), k0cVar), true));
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
        pqc pqcVar;
        sy4 sy4Var;
        long j;
        sy4 sy4Var2;
        int i;
        wy4 wy4Var = (wy4) this.c;
        int i2 = this.b;
        sy4 sy4Var3 = (sy4) this.d;
        vy4[] vy4VarArr = (vy4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            wy4Var.b.c = new ry4(wi6.M0(2131754284, null), wi6.M0(2131754277, null), wi6.M0(2131754272, null), wi6.M0(2131748860, null), wy4.o);
            pqcVar = wy4Var.b.s(i2);
            try {
                xy4 xy4Var = wy4Var.b;
                wy4Var.m = (((sy4) xy4Var.e) == null || ((je4) xy4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                zf4.g(th, true);
                sy4Var = pqcVar == null ? (sy4) pqcVar.c : (sy4) wy4Var.b.e;
                if (sy4Var == null) {
                }
                if (l21.a) {
                }
                if (sy4Var2 == null) {
                }
                Object[] objArr = new Object[vy4VarArr.length];
                if (sy4Var2 != null) {
                    while (i < vy4VarArr.length) {
                    }
                }
                bm.g3(new zga(wy4Var, sy4Var2, r5, iArr, sy4Var, vy4VarArr, sy4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            pqcVar = null;
        }
        sy4Var = pqcVar == null ? (sy4) pqcVar.c : (sy4) wy4Var.b.e;
        if (sy4Var == null) {
            j = elapsedRealtime;
            sy4Var2 = sy4Var;
        } else if (sy4Var3 == null) {
            j = elapsedRealtime;
            sy4Var2 = sy4.l;
        } else {
            j = elapsedRealtime;
            sy4Var2 = null;
        }
        if (l21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(pqcVar == null ? " no change" : (pqcVar.a ? " full" : " incremental") + ", " + pqcVar.b + " rows read, " + (sy4Var2.a.length + sy4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            zf4.b(sb.toString());
        }
        boolean z = sy4Var2 == null && sy4Var2 != sy4Var3;
        Object[] objArr2 = new Object[vy4VarArr.length];
        if (sy4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < vy4VarArr.length; i++) {
                try {
                    vy4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    zf4.g(th3, true);
                }
            }
        }
        bm.g3(new zga(wy4Var, sy4Var2, z, iArr, sy4Var, vy4VarArr, sy4Var3, objArr2));
    }

    private final void c() {
        j41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        n86 n86Var = (n86) this.f;
        String str2 = LaunchActivity.G1;
        e eVar = (e) o40.h(1, launchActivity.e0);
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
                pk7.u1(i).f4(arrayList2, false);
                pk7.u1(i).m4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    mr4 mr4Var = new mr4(eVar, false);
                    mr4Var.P1 = -1;
                    mr4Var.T1 = "";
                    mr4Var.U1 = new ArrayList();
                    mr4Var.W1 = "";
                    mr4Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    mr4Var.Z1 = arrayList3;
                    mr4Var.q2 = -1;
                    mr4Var.t2 = -5;
                    mr4Var.O1 = str;
                    mr4Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        mr4Var.T1 = tL_textWithEntities.text;
                        mr4Var.U1 = tL_textWithEntities.entities;
                        mr4Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        mr4Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        mr4Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        mr4Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        mr4Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                vj7 vj7Var = (vj7) arrayList4.get(i2);
                                if (vj7Var.a == mr4Var.P1) {
                                    mr4Var.T1 = vj7Var.b;
                                    mr4Var.U1 = vj7Var.c;
                                    mr4Var.V1 = vj7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    mr4Var.W0();
                    eVar.showDialog(mr4Var);
                    n86Var.run();
                    return;
                }
                b0 = j41.b0(eVar);
            } else {
                b0 = j41.b0(eVar);
            }
            n86Var.run();
            return;
        } catch (Exception e) {
            zf4.g(e, true);
            return;
        }
        m0c.x(null, 2131747806, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        n86 n86Var = (n86) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.G1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            n86Var.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = wi6.M0(R.string.AppName, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                deVar.U = wi6.M0(2131750638, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                deVar.U = wi6.M0(2131748748, null);
            } else {
                deVar.U = wi6.M0(2131748747, null);
            }
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            launchActivity.G0(alertDialog$Builder);
            return;
        }
        if (launchActivity.p0 == null || updates == null || updates.chats.isEmpty()) {
            return;
        }
        TLRPC.Chat chat = updates.chats.get(0);
        chat.left = false;
        chat.kicked = false;
        int i = this.b;
        pk7.u1(i).m4(updates.users, false);
        pk7.u1(i).f4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || pk7.u1(i).C(bundle, (e) o40.h(1, arrayList), null, null)) {
            zv1 zv1Var = new zv1(bundle);
            xw7.f(i).k(xw7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).T(zv1Var, false, true);
        }
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        de deVar = (de) this.f;
        String str = LaunchActivity.G1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.p0 == null) {
            ArrayList arrayList = launchActivity.X;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, launchActivity.Y);
            launchActivity.Y = null;
            launchActivity.k0(true);
        } else {
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle j = xu2.j("onlySelect", true);
            j.putString("importTitle", tL_messages_historyImportParsed.title);
            j.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                j.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                j.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = pk7.u1(i).n4.U3.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        j.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = pk7.u1(i).n4.T3.f.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            j.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        j.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                PhotoViewer.s0().C(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            xnb.w();
            jg5 jg5Var = jg5.o5;
            if (jg5Var != null) {
                jg5Var.dismiss();
            }
            y1a y1aVar = y1a.Q0;
            if (y1aVar != null) {
                y1aVar.dismiss();
            }
            if (bm.S1()) {
                launchActivity.p0.V(true, true);
                launchActivity.r0.V(true, true);
            }
            om3 om3Var = new om3(j);
            om3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).T(om3Var, !bm.S1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof qq6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof qq6), false);
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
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
        en7 en7Var = (en7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.e;
        TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            en7Var.b.beginTransaction();
            try {
                en7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = en7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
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
                                executeFast.bindLong(3, fc7.E0(message));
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
                sQLitePreparedStatement = en7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (feedPosition != null) {
                        try {
                            if (feedPosition.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(feedPosition.getObjectSize());
                                try {
                                    feedPosition.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (feedPosition2 != null || feedPosition2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(feedPosition2.getObjectSize());
                                        try {
                                            feedPosition2.serializeToStream(nativeByteBuffer2);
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
                                    en7Var.b.commitTransaction();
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
                    if (feedPosition2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    en7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        en7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                en7Var.b.commitTransaction();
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
                                en7Var.b.commitTransaction();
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
                en7Var.p(e, true);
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
        xw7 xw7Var = (xw7) this.c;
        View view = (View) this.d;
        qw7 qw7Var = (qw7) this.e;
        pw7 pw7Var = (pw7) this.f;
        view.removeOnAttachStateChangeListener(qw7Var);
        xw7Var.n(pw7Var, this.b);
    }

    private final void h() {
        f6a f6aVar = (f6a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == f6aVar.F) {
            f6aVar.d = arrayList;
            f6aVar.e = arrayList2;
            f6aVar.I = arrayList3;
            f6aVar.f.f(arrayList, null);
            f6aVar.E = false;
            f6aVar.f();
            f6aVar.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        cqc cqcVar = (cqc) this.e;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = (TLMethod_account_updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            cqcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = znc.h(i).f();
        if (f != null) {
            f.emoji_status = tLMethod_account_updateEmojiStatus.emoji_status;
            xw7.f(i).k(xw7.u5, f);
            pk7.u1(i).A5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        cqcVar.a(null);
    }

    private final void j() {
        TL_account.inputSimStatus inputsimstatus;
        String str;
        swa swaVar = (swa) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        p pVar = (p) this.f;
        String p = ho4.p(str2, "|", str3);
        if (!p.equals(swaVar.U)) {
            swaVar.U = p;
            wwa d = xwa.d(i > 0 ? i : swaVar.d, a.b, swaVar.a());
            if (d.b || (inputsimstatus = d.a) == null) {
                inputsimstatus = null;
            } else {
                inputsimstatus.trigger = swaVar.a ? "recovery" : "bind";
                inputsimstatus.seq = swaVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            }
            swaVar.W = inputsimstatus;
            c88 e = vwa.e(a.b);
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
            swaVar.V = ((inputsiminfo.flags & 1) == 0 && !inputsiminfo.ambiguous && TextUtils.isEmpty(str)) ? null : inputsiminfo;
        }
        bm.g3(new dra((Object) pVar, (Object) swaVar.V, (Object) swaVar.W, (byte) 5));
    }

    private final void k() {
        byte b;
        int i;
        cza czaVar = (cza) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        fc7 fc7Var = (fc7) this.e;
        yd2 yd2Var = (yd2) this.f;
        int[] iArr = czaVar.e;
        RLottieNative[] rLottieNativeArr = czaVar.e1;
        if (czaVar.V0) {
            bm.g3(new aza(czaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            b = 14;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                if (i2 == 0) {
                    b = 1;
                } else if (i2 == 1) {
                    b = 8;
                } else if (i2 != 2) {
                    b = i2 == 3 ? (byte) 20 : (byte) 2;
                }
                if (b < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(b);
                    uf4.I(znc.t0);
                    String z2 = bm.z2(uf4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        bm.g3(new bza(document, i, fc7Var, yd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        czaVar.f1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            bm.g3(new aza(czaVar, (byte) 3));
        } else {
            bm.g3(new b29(czaVar, i, yd2Var, b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05a9 A[Catch: Exception -> 0x0918, TryCatch #2 {Exception -> 0x0918, blocks: (B:233:0x0552, B:235:0x055c, B:237:0x0562, B:238:0x0565, B:240:0x05a3, B:242:0x05a9, B:244:0x05af, B:245:0x05b2, B:247:0x05b7, B:249:0x05bd, B:250:0x05c0, B:253:0x05ca, B:255:0x05d4, B:257:0x05e4, B:259:0x05f0, B:261:0x05fc, B:264:0x0644, B:266:0x064a, B:267:0x064d, B:269:0x0656, B:270:0x0659, B:271:0x0663, B:274:0x066d, B:280:0x0680, B:282:0x0686, B:290:0x06b7, B:292:0x06bd, B:406:0x060c, B:408:0x061c, B:410:0x0626, B:412:0x063f, B:418:0x056b, B:420:0x0575, B:422:0x057b, B:423:0x057e, B:424:0x0582, B:426:0x058c, B:428:0x0592, B:430:0x0598, B:431:0x059b), top: B:232:0x0552 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05d4 A[Catch: Exception -> 0x0918, TryCatch #2 {Exception -> 0x0918, blocks: (B:233:0x0552, B:235:0x055c, B:237:0x0562, B:238:0x0565, B:240:0x05a3, B:242:0x05a9, B:244:0x05af, B:245:0x05b2, B:247:0x05b7, B:249:0x05bd, B:250:0x05c0, B:253:0x05ca, B:255:0x05d4, B:257:0x05e4, B:259:0x05f0, B:261:0x05fc, B:264:0x0644, B:266:0x064a, B:267:0x064d, B:269:0x0656, B:270:0x0659, B:271:0x0663, B:274:0x066d, B:280:0x0680, B:282:0x0686, B:290:0x06b7, B:292:0x06bd, B:406:0x060c, B:408:0x061c, B:410:0x0626, B:412:0x063f, B:418:0x056b, B:420:0x0575, B:422:0x057b, B:423:0x057e, B:424:0x0582, B:426:0x058c, B:428:0x0592, B:430:0x0598, B:431:0x059b), top: B:232:0x0552 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x066d A[Catch: Exception -> 0x0918, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0918, blocks: (B:233:0x0552, B:235:0x055c, B:237:0x0562, B:238:0x0565, B:240:0x05a3, B:242:0x05a9, B:244:0x05af, B:245:0x05b2, B:247:0x05b7, B:249:0x05bd, B:250:0x05c0, B:253:0x05ca, B:255:0x05d4, B:257:0x05e4, B:259:0x05f0, B:261:0x05fc, B:264:0x0644, B:266:0x064a, B:267:0x064d, B:269:0x0656, B:270:0x0659, B:271:0x0663, B:274:0x066d, B:280:0x0680, B:282:0x0686, B:290:0x06b7, B:292:0x06bd, B:406:0x060c, B:408:0x061c, B:410:0x0626, B:412:0x063f, B:418:0x056b, B:420:0x0575, B:422:0x057b, B:423:0x057e, B:424:0x0582, B:426:0x058c, B:428:0x0592, B:430:0x0598, B:431:0x059b), top: B:232:0x0552 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x080e A[Catch: Exception -> 0x094a, TryCatch #1 {Exception -> 0x094a, blocks: (B:295:0x06d3, B:297:0x06e0, B:298:0x06ef, B:300:0x06f3, B:302:0x070a, B:303:0x070e, B:305:0x0714, B:306:0x0718, B:308:0x0727, B:309:0x073a, B:311:0x0740, B:313:0x074c, B:315:0x0756, B:317:0x0764, B:318:0x076a, B:320:0x0770, B:322:0x077a, B:324:0x0788, B:325:0x078c, B:327:0x0792, B:329:0x079c, B:331:0x07aa, B:332:0x07ae, B:334:0x07b4, B:336:0x07ba, B:338:0x07c4, B:340:0x07ca, B:341:0x07cd, B:342:0x07d2, B:345:0x07d9, B:347:0x07df, B:352:0x07f2, B:354:0x07f8, B:356:0x080e, B:363:0x0823, B:365:0x082d, B:367:0x0866, B:369:0x087d, B:370:0x0881, B:372:0x0887, B:373:0x088b, B:375:0x0895, B:376:0x089f, B:378:0x08a5, B:379:0x08af, B:382:0x08b8, B:384:0x08be, B:386:0x08c8, B:388:0x0901, B:389:0x090e, B:349:0x07ee, B:402:0x06e8), top: B:294:0x06d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05c7  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r9v21, types: [fo3, m6a] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e R;
        boolean z;
        String lowerCase;
        ek6 ek6Var;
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
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        str = "";
        long j3 = 0;
        byte b8 = 2;
        Address address3 = null;
        byte b9 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                pk7 pk7Var = (pk7) this.c;
                j74 j74Var = (j74) this.d;
                j74Var.b(pk7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                bm.g3(new hg7(pk7Var, j74Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.I1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    qb6 qb6Var = new qb6(11, i6, null, R.getParentActivity(), R);
                    qb6Var.p1(chat, arrayList, arrayList2, arrayList3, null);
                    qb6Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                de deVar = (de) this.e;
                int i7 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", tL_help_support.user.id);
                SerializedData serializedData = new SerializedData();
                tL_help_support.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    deVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    zf4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                en7.a0(i7).q1(arrayList4, null, z, z);
                pk7.u1(i7).l4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new zv1(bundle));
                break;
            case 3:
                de[] deVarArr = (de[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                an1 an1Var = (an1) this.e;
                e eVar2 = (e) this.f;
                byte b10 = 0;
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new zf(iArr, i8, an1Var, b10));
                    eVar2.showDialog(deVarArr[0]);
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
                        CharSequence z4 = o.z(oVar, oVar.v0[0].c.F, null, richText, richText, pageBlock, 1000);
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
                                if (indexOf == 0 || bm.M1(lowerCase.charAt(indexOf - 1))) {
                                    lx lxVar = new lx();
                                    lxVar.a = indexOf;
                                    lxVar.c = pageBlock;
                                    lxVar.b = obj;
                                    arrayList6.add(lxVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                bm.g3(new rw6((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                ek6 ek6Var2 = (ek6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                ek6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = ek6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = ek6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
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
                                ek6Var = ek6Var2;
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
                                        ek6Var = ek6Var2;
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
                                        if (ek6Var2.e) {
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
                                                tL_messageMediaVenue.address = wi6.M0(2131747195, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            ek6Var = ek6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                ek6Var = ek6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                ek6Var = ek6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? wi6.M0(2131747188, null) : wi6.M0(2131747053, null);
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
                                                                String[] strArr = qk6.Q;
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
                                                                bm.g3(new rw6((Object) ek6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue3.geo = tL_geoPoint3;
                                                tL_geoPoint3.lat = latitude;
                                                tL_geoPoint3._long = longitude;
                                                tL_messageMediaVenue3.query_id = -1L;
                                                tL_messageMediaVenue3.title = sb2.toString();
                                                tL_messageMediaVenue3.icon = "city";
                                                tL_messageMediaVenue3.emoji = qk6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = wi6.M0(2131747188, null);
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
                                                    bm.g3(new rw6((Object) ek6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue4.emoji = qk6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = wi6.M0(2131751710, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    bm.g3(new rw6((Object) ek6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                        if (ek6Var2.e) {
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
                                if (ek6Var2.e) {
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
                            ek6Var2 = ek6Var;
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
                    ek6Var = ek6Var2;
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
                    ek6Var2 = ek6Var;
                    address3 = null;
                }
                ek6Var = ek6Var2;
                i = i12;
                str2 = str6;
                bm.g3(new rw6((Object) ek6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(i16).m4(updates.users, false);
                    pk7.u1(i16).f4(updates.chats, false);
                    ArrayList z0 = pk7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = z0.get(i17);
                        i17++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.L1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        syc.g(LaunchActivity.L1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    pk7.u1(i16).m4(groupcall.users, false);
                    pk7.u1(i16).f4(groupcall.chats, false);
                    if (LaunchActivity.L1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        syc.g(LaunchActivity.L1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    j41.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                mf0 mf0Var = (mf0) this.d;
                mf0 mf0Var2 = (mf0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User Z1 = pk7.u1(i18).Z1(Long.valueOf(jArr[0]));
                    ad0 ad0Var = new ad0((k0c) null);
                    ad0Var.q(Z1);
                    mf0Var.g(Z1, ad0Var);
                } else {
                    TLRPC.Chat M0 = pk7.u1(i18).M0(Long.valueOf(-jArr[0]));
                    ad0 ad0Var2 = new ad0((k0c) null);
                    ad0Var2.p(M0);
                    mf0Var.g(M0, ad0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User Z12 = pk7.u1(i18).Z1(Long.valueOf(jArr[0]));
                    if (mf0Var2 != null) {
                        ad0 ad0Var3 = new ad0((k0c) null);
                        ad0Var3.q(Z12);
                        mf0Var2.g(Z12, ad0Var3);
                    }
                    if (textView != null) {
                        textView.setText(moc.r(Z12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = pk7.u1(i18).M0(Long.valueOf(-jArr[0]));
                    if (mf0Var2 != null) {
                        ad0 ad0Var4 = new ad0((k0c) null);
                        ad0Var4.p(M02);
                        mf0Var2.g(M02, ad0Var4);
                    }
                    if (textView != null) {
                        textView.setText(M02 != null ? M02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((zv1) this.c).z9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TLMethod_messages_getWebPagePreview) this.f);
                break;
            case 9:
                jv1 jv1Var = (jv1) this.c;
                fr1 fr1Var = (fr1) this.d;
                fr1Var.b = jv1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new ev1(jv1Var, fr1Var, (zv1) this.f));
                break;
            case 10:
                jv1 jv1Var2 = (jv1) this.c;
                int i19 = this.b;
                fc7 fc7Var = (fc7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                zv1 zv1Var = jv1Var2.a;
                zv1Var.sb(i19, fc7Var.i1(), true, fc7.E0(fc7Var.k) == zv1Var.e7 ? 1 : 0, true, 0, num, bArr, new tu1(jv1Var2, fc7Var, b9));
                break;
            case 11:
                ((eh3) this.c).W0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final mo3 mo3Var = (mo3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = mo3Var.k0;
                ?? r10 = mo3Var.w0;
                int i21 = mo3Var.t0;
                mo3Var.E0--;
                if (i20 == mo3Var.e0) {
                    mo3Var.g0 = i20;
                    if (mo3Var.f0 != i20) {
                        r9.b();
                    }
                    if (mo3Var.h0 != i20) {
                        mo3Var.J.clear();
                    }
                    mo3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!mo3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            pk7.u1(i21).l4(user, true, z3);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            pk7.u1(i21).d4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                pk7.u1(i21).i4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) pk7.u1(i21).T.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            en7 a0 = en7.a0(i21);
                            z2 = z3;
                            j2 = j;
                            a0.a.b(new fm7(a0, j2, new xm7() { // from class: do3
                                @Override // xm7
                                public final void a(int i24) {
                                    int i25 = mo3.this.t0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = bf2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        pk7.u1(i25).T.k(j5, tL_dialog);
                                        pk7.u1(i25).y.add(tL_dialog);
                                        pk7.u1(i25).k5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (mo3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            wl3 wl3Var = mo3Var.V;
                            ?? r4 = z2;
                            char c = (wl3Var == null || wl3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    lo3 lo3Var = (lo3) r10.get(r4);
                                    if (lo3Var != null && lo3Var.c == j2) {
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
                    pk7.u1(i21).m4(arrayList10, true);
                    mo3Var.s = arrayList8;
                    mo3Var.H = arrayList9;
                    r9.f(arrayList8, r10);
                    mo3Var.f();
                    wl3 wl3Var2 = mo3Var.V;
                    if (wl3Var2 != null) {
                        wl3Var2.d(mo3Var.E0 > 0 ? true : z5, true);
                        mo3Var.V.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                pq3 pq3Var = (pq3) this.d;
                uf4 uf4Var = (uf4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                xw7 f = xw7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(pq3Var, iArr2[i25]);
                }
                uf4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                a45 a45Var = (a45) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                cqc cqcVar = (cqc) this.f;
                long j5 = a45Var.S1;
                g35 g35Var = new g35(a45Var, cqcVar, b8);
                boolean z6 = starGift.limited;
                new l35(a45Var, context, i26, starGift, j5, g35Var, z6 && (disallowedGiftsSettings2 = a45Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, z6 && (disallowedGiftsSettings = a45Var.R1) != null && disallowedGiftsSettings.disallow_unique_stargifts).show();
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
                ((jd6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                ko6 ko6Var = (ko6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                j5 j5Var = new j5();
                j5Var.b = "inapp";
                j5Var.a = str9;
                arrayList11.add(j5Var.a());
                zf4.b("LoginBilling querying \"" + str9 + "\" product");
                mj0.h().o(arrayList11, new yg(ko6Var, str9, str10, str11, i27));
                break;
            case 22:
                p77 p77Var = (p77) this.c;
                Pair pair = (Pair) this.d;
                p77Var.b.i.O(((Integer) pair.first).intValue(), (f77) pair.second, (qh6) this.e, (t07) this.f, this.b);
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
                l61 l61Var = (l61) this.c;
                ry0[] ry0VarArr = (ry0[]) this.d;
                int i28 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                l61Var.setLoading(false);
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                }
                a9b.v(i28, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    j41.b0(T).V(Collections.singletonList(tLObject2), wi6.M0(2131744460, null), bm.W2(wi6.a0(null, null, 2131744459, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ef7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ef7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ef7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ ef7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
