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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fl7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        vj6 vj6Var;
        h8c h8cVar;
        int i;
        float f;
        c05 c05Var = (c05) this.c;
        g05 g05Var = (g05) this.d;
        TextView textView = g05Var.n;
        vj6 vj6Var2 = (vj6) this.e;
        h8c h8cVar2 = (h8c) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = c05Var.k1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        long n = peer == null ? 0L : km3.n(peer);
        jv jvVar = new jv((Object) c05Var, n, (byte) 16);
        if (g05Var.w == n) {
            vj6Var = vj6Var2;
            h8cVar = h8cVar2;
        } else {
            g05Var.w = n;
            boolean isLaidOut = g05Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = g05Var.s;
            g05Var.s = null;
            g05Var.r = null;
            if (view == null) {
                vj6Var = vj6Var2;
                h8cVar = h8cVar2;
            } else if (isLaidOut) {
                view.setClickable(false);
                vj6Var = vj6Var2;
                h8cVar = h8cVar2;
                view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(m93.h).withEndAction(new ln4(g05Var, view, (byte) 20)).start();
            } else {
                vj6Var = vj6Var2;
                h8cVar = h8cVar2;
                g05Var.removeView(view);
            }
            if (n != 0) {
                TLObject e2 = pq7.v1(this.b).e2(n);
                String k = e2 instanceof TLRPC.User ? uwc.k((TLRPC.User) e2, true) : e2 instanceof TLRPC.Chat ? ((TLRPC.Chat) e2).title : "";
                int M = cn.M(16.0f);
                int M2 = cn.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(g05Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                g05Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = g05Var.r;
                int[] iArr = g05Var.P;
                String str = k;
                gradientDrawable2.setColor(or2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(g05Var.r);
                linearLayout.setOnClickListener(new xk3(jvVar, (byte) 23));
                yg0 yg0Var = new yg0(g05Var.getContext());
                yg0Var.setRoundRadius(M / 2);
                le0 le0Var = new le0((h8c) null);
                le0Var.k(e2);
                yg0Var.g(e2, le0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(yg0Var, layoutParams);
                TextView textView2 = new TextView(g05Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(u24.m(cn.W2(xo6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-cn.M(1.0f));
                linearLayout.addView(textView2, mgf.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = mgf.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                g05Var.addView(linearLayout, d);
                g05Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            g05Var.b();
            g05Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = g05Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    g05Var.s.setScaleX(0.8f);
                    g05Var.s.setScaleY(0.8f);
                    float f2 = f;
                    g05Var.s.animate().alpha(f2).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(m93.h).start();
                }
                float f3 = (g05Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = g05Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f3 != 0.0f) {
                    g05Var.y = f3;
                    g05Var.h.setTranslationY(g05Var.x + f3);
                    textView.setTranslationY(f3);
                    g05Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f3;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    g05Var.H = ofFloat;
                    ofFloat.addUpdateListener(new d05(g05Var, (byte) 1));
                    g05Var.H.setDuration(320L);
                    g05Var.H.setInterpolator(m93.h);
                    g05Var.H.start();
                }
            }
        }
        vj6 vj6Var3 = vj6Var;
        vj6Var3.setVisibility(tL_collectibleInfo.is_assigned_to_my_wallet ? 0 : 8);
        vj6Var3.setText(cn.H2(cn.R2(xo6.M0(tL_collectibleInfo.assigned_to == null ? 2131750410 : 2131750433, null), -1, 0, new dp4(c05Var, (byte) 15), h8cVar), true));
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
        xyc xycVar;
        t35 t35Var;
        long j;
        t35 t35Var2;
        int i;
        x35 x35Var = (x35) this.c;
        int i2 = this.b;
        t35 t35Var3 = (t35) this.d;
        w35[] w35VarArr = (w35[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            x35Var.b.c = new s35(xo6.M0(2131754252, null), xo6.M0(2131754245, null), xo6.M0(2131754240, null), xo6.M0(2131748827, null), x35.o);
            xycVar = x35Var.b.s(i2);
            try {
                y35 y35Var = x35Var.b;
                x35Var.m = (((t35) y35Var.e) == null || ((dj4) y35Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                tk4.g(th, true);
                t35Var = xycVar == null ? (t35) xycVar.c : (t35) x35Var.b.e;
                if (t35Var == null) {
                }
                if (g41.a) {
                }
                if (t35Var2 == null) {
                }
                Object[] objArr = new Object[w35VarArr.length];
                if (t35Var2 != null) {
                    while (i < w35VarArr.length) {
                    }
                }
                cn.g3(new poa(x35Var, t35Var2, r5, iArr, t35Var, w35VarArr, t35Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            xycVar = null;
        }
        t35Var = xycVar == null ? (t35) xycVar.c : (t35) x35Var.b.e;
        if (t35Var == null) {
            j = elapsedRealtime;
            t35Var2 = t35Var;
        } else if (t35Var3 == null) {
            j = elapsedRealtime;
            t35Var2 = t35.l;
        } else {
            j = elapsedRealtime;
            t35Var2 = null;
        }
        if (g41.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(xycVar == null ? " no change" : (xycVar.a ? " full" : " incremental") + ", " + xycVar.b + " rows read, " + (t35Var2.a.length + t35Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            tk4.b(sb.toString());
        }
        boolean z = t35Var2 == null && t35Var2 != t35Var3;
        Object[] objArr2 = new Object[w35VarArr.length];
        if (t35Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < w35VarArr.length; i++) {
                try {
                    w35VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    tk4.g(th3, true);
                }
            }
        }
        cn.g3(new poa(x35Var, t35Var2, z, iArr, t35Var, w35VarArr, t35Var3, objArr2));
    }

    private final void c() {
        d61 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        pc6 pc6Var = (pc6) this.f;
        String str2 = LaunchActivity.J1;
        e eVar = (e) y50.g(1, launchActivity.h0);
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
                pq7.v1(i).h4(arrayList2, false);
                pq7.v1(i).o4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    nw4 nw4Var = new nw4(eVar, false);
                    nw4Var.S1 = -1;
                    nw4Var.W1 = "";
                    nw4Var.X1 = new ArrayList();
                    nw4Var.Z1 = "";
                    nw4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    nw4Var.c2 = arrayList3;
                    nw4Var.t2 = -1;
                    nw4Var.w2 = -5;
                    nw4Var.R1 = str;
                    nw4Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        nw4Var.W1 = tL_textWithEntities.text;
                        nw4Var.X1 = tL_textWithEntities.entities;
                        nw4Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        nw4Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        nw4Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        nw4Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        nw4Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                vp7 vp7Var = (vp7) arrayList4.get(i2);
                                if (vp7Var.a == nw4Var.S1) {
                                    nw4Var.W1 = vp7Var.b;
                                    nw4Var.X1 = vp7Var.c;
                                    nw4Var.Y1 = vp7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    nw4Var.W0();
                    eVar.showDialog(nw4Var);
                    pc6Var.run();
                    return;
                }
                b0 = d61.b0(eVar);
            } else {
                b0 = d61.b0(eVar);
            }
            pc6Var.run();
            return;
        } catch (Exception e) {
            tk4.g(e, true);
            return;
        }
        xyb.v(null, 2131747775, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        pc6 pc6Var = (pc6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.J1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            pc6Var.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = xo6.M0(R.string.AppName, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                efVar.X = xo6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                efVar.X = xo6.M0(2131748715, null);
            } else {
                efVar.X = xo6.M0(2131748714, null);
            }
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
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
        pq7.v1(i).o4(updates.users, false);
        pq7.v1(i).h4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || pq7.v1(i).C(bundle, (e) y50.g(1, arrayList), null, null)) {
            yx1 yx1Var = new yx1(bundle);
            j38.f(i).k(j38.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(yx1Var, false, true);
        }
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ef efVar = (ef) this.f;
        String str = LaunchActivity.J1;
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
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle m = ax2.m("onlySelect", true);
            m.putString("importTitle", tL_messages_historyImportParsed.title);
            m.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                m.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = pq7.v1(i).r4.U3.f.iterator();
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
                    Iterator it2 = pq7.v1(i).r4.T3.f.iterator();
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
            } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                PhotoViewer.r0().C(false, true);
            } else if (o.F() && o.u().Z) {
                o.u().l(false, true);
            }
            svb.w();
            yl5 yl5Var = yl5.r5;
            if (yl5Var != null) {
                yl5Var.dismiss();
            }
            f9a f9aVar = f9a.T0;
            if (f9aVar != null) {
                f9aVar.dismiss();
            }
            if (cn.S1()) {
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            gq3 gq3Var = new gq3(m);
            gq3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(gq3Var, !cn.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof sw6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof sw6), false);
        }
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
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
        et7 et7Var = (et7) this.c;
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
            et7Var.b.beginTransaction();
            try {
                et7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = et7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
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
                                executeFast.bindLong(3, fi7.E0(message));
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
                sQLitePreparedStatement = et7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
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
                                    et7Var.b.commitTransaction();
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
                    et7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        et7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                et7Var.b.commitTransaction();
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
                                et7Var.b.commitTransaction();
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
                et7Var.p(e, true);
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
        j38 j38Var = (j38) this.c;
        View view = (View) this.d;
        c38 c38Var = (c38) this.e;
        b38 b38Var = (b38) this.f;
        view.removeOnAttachStateChangeListener(c38Var);
        j38Var.n(b38Var, this.b);
    }

    private final void h() {
        pda pdaVar = (pda) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == pdaVar.I) {
            pdaVar.d = arrayList;
            pdaVar.e = arrayList2;
            pdaVar.L = arrayList3;
            pdaVar.f.f(arrayList, null);
            pdaVar.H = false;
            pdaVar.f();
            pdaVar.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        kyc kycVar = (kyc) this.e;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = (TLMethod_account_updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            kycVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = hwc.h(i).f();
        if (f != null) {
            f.emoji_status = tLMethod_account_updateEmojiStatus.emoji_status;
            j38.f(i).k(j38.v5, f);
            pq7.v1(i).C5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        kycVar.a(null);
    }

    private final void j() {
        TL_account.inputSimStatus inputsimstatus;
        String str;
        k4b k4bVar = (k4b) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        o oVar = (o) this.f;
        String r = rl4.r(str2, "|", str3);
        if (!r.equals(k4bVar.X)) {
            k4bVar.X = r;
            o4b d = p4b.d(i > 0 ? i : k4bVar.d, a.b, k4bVar.a());
            if (d.b || (inputsimstatus = d.a) == null) {
                inputsimstatus = null;
            } else {
                inputsimstatus.trigger = k4bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = k4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            }
            k4bVar.Z = inputsimstatus;
            oe8 e = n4b.e(a.b);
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
            k4bVar.Y = ((inputsiminfo.flags & 1) == 0 && !inputsiminfo.ambiguous && TextUtils.isEmpty(str)) ? null : inputsiminfo;
        }
        cn.g3(new sta((Object) oVar, (Object) k4bVar.Y, (Object) k4bVar.Z, (byte) 7));
    }

    private final void k() {
        byte b;
        int i;
        w6b w6bVar = (w6b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        fi7 fi7Var = (fi7) this.e;
        eg2 eg2Var = (eg2) this.f;
        int[] iArr = w6bVar.e;
        RLottieNative[] rLottieNativeArr = w6bVar.h1;
        if (w6bVar.Y0) {
            cn.g3(new u6b(w6bVar, (byte) 2));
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
                    ok4.I(hwc.w0);
                    String z2 = cn.z2(ok4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        cn.g3(new v6b(document, i, fi7Var, eg2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        w6bVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            cn.g3(new u6b(w6bVar, (byte) 3));
        } else {
            cn.g3(new s89(w6bVar, i, eg2Var, b));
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
    /* JADX WARN: Type inference failed for: r9v21, types: [wda, xr3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e R;
        boolean z;
        String lowerCase;
        gq6 gq6Var;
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
                pq7 pq7Var = (pq7) this.c;
                ob4 ob4Var = (ob4) this.d;
                ob4Var.b(pq7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                cn.g3(new hm7(pq7Var, ob4Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.L1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    rh6 rh6Var = new rh6(11, i6, null, R.getParentActivity(), R);
                    rh6Var.p1(chat, arrayList, arrayList2, arrayList3, null);
                    rh6Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                ef efVar = (ef) this.e;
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
                    efVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    tk4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                et7.a0(i7).q1(arrayList4, null, z, z);
                pq7.v1(i7).n4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new yx1(bundle));
                break;
            case 3:
                ef[] efVarArr = (ef[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                xo1 xo1Var = (xo1) this.e;
                e eVar2 = (e) this.f;
                byte b10 = 0;
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new ah(iArr, i8, xo1Var, b10));
                    eVar2.showDialog(efVarArr[0]);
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
                        CharSequence z4 = o.z(oVar, oVar.y0[0].c.I, null, richText, richText, pageBlock, 1000);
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
                                if (indexOf == 0 || cn.M1(lowerCase.charAt(indexOf - 1))) {
                                    oy oyVar = new oy();
                                    oyVar.a = indexOf;
                                    oyVar.c = pageBlock;
                                    oyVar.b = obj;
                                    arrayList6.add(oyVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                cn.g3(new u27((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                gq6 gq6Var2 = (gq6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                gq6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = gq6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = gq6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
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
                                gq6Var = gq6Var2;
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
                                        gq6Var = gq6Var2;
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
                                        if (gq6Var2.e) {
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
                                                tL_messageMediaVenue.address = xo6.M0(2131747164, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            gq6Var = gq6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                gq6Var = gq6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                gq6Var = gq6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? xo6.M0(2131747157, null) : xo6.M0(2131747022, null);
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
                                                                String[] strArr = sq6.T;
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
                                                                cn.g3(new u27((Object) gq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue3.emoji = sq6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = xo6.M0(2131747157, null);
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
                                                    cn.g3(new u27((Object) gq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue4.emoji = sq6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = xo6.M0(2131751677, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    cn.g3(new u27((Object) gq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                        if (gq6Var2.e) {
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
                                if (gq6Var2.e) {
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
                            gq6Var2 = gq6Var;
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
                    gq6Var = gq6Var2;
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
                    gq6Var2 = gq6Var;
                    address3 = null;
                }
                gq6Var = gq6Var2;
                i = i12;
                str2 = str6;
                cn.g3(new u27((Object) gq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(i16).o4(updates.users, false);
                    pq7.v1(i16).h4(updates.chats, false);
                    ArrayList z0 = pq7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = z0.get(i17);
                        i17++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.O1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        d8d.g(LaunchActivity.O1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    pq7.v1(i16).o4(groupcall.users, false);
                    pq7.v1(i16).h4(groupcall.chats, false);
                    if (LaunchActivity.O1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        d8d.g(LaunchActivity.O1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    d61.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                yg0 yg0Var = (yg0) this.d;
                yg0 yg0Var2 = (yg0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User a2 = pq7.v1(i18).a2(Long.valueOf(jArr[0]));
                    le0 le0Var = new le0((h8c) null);
                    le0Var.q(a2);
                    yg0Var.g(a2, le0Var);
                } else {
                    TLRPC.Chat N0 = pq7.v1(i18).N0(Long.valueOf(-jArr[0]));
                    le0 le0Var2 = new le0((h8c) null);
                    le0Var2.p(N0);
                    yg0Var.g(N0, le0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User a22 = pq7.v1(i18).a2(Long.valueOf(jArr[0]));
                    if (yg0Var2 != null) {
                        le0 le0Var3 = new le0((h8c) null);
                        le0Var3.q(a22);
                        yg0Var2.g(a22, le0Var3);
                    }
                    if (textView != null) {
                        textView.setText(uwc.r(a22));
                        break;
                    }
                } else {
                    TLRPC.Chat N02 = pq7.v1(i18).N0(Long.valueOf(-jArr[0]));
                    if (yg0Var2 != null) {
                        le0 le0Var4 = new le0((h8c) null);
                        le0Var4.p(N02);
                        yg0Var2.g(N02, le0Var4);
                    }
                    if (textView != null) {
                        textView.setText(N02 != null ? N02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((yx1) this.c).H9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TLMethod_messages_getWebPagePreview) this.f);
                break;
            case 9:
                ix1 ix1Var = (ix1) this.c;
                dt1 dt1Var = (dt1) this.d;
                dt1Var.b = ix1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new dx1(ix1Var, dt1Var, (yx1) this.f));
                break;
            case 10:
                ix1 ix1Var2 = (ix1) this.c;
                int i19 = this.b;
                fi7 fi7Var = (fi7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                yx1 yx1Var = ix1Var2.a;
                yx1Var.Ab(i19, fi7Var.i1(), true, fi7.E0(fi7Var.k) == yx1Var.h7 ? 1 : 0, true, 0, num, bArr, new rw1(ix1Var2, fi7Var, b9));
                break;
            case 11:
                ((bl3) this.c).W0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final es3 es3Var = (es3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = es3Var.n0;
                ?? r10 = es3Var.z0;
                int i21 = es3Var.w0;
                es3Var.H0--;
                if (i20 == es3Var.h0) {
                    es3Var.j0 = i20;
                    if (es3Var.i0 != i20) {
                        r9.b();
                    }
                    if (es3Var.k0 != i20) {
                        es3Var.M.clear();
                    }
                    es3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!es3Var.F(arrayList8.get(i22))) {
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
                            pq7.v1(i21).n4(user, true, z3);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            pq7.v1(i21).f4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                pq7.v1(i21).k4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) pq7.v1(i21).W.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            et7 a0 = et7.a0(i21);
                            z2 = z3;
                            j2 = j;
                            a0.a.b(new gs7(a0, j2, new xs7() { // from class: vr3
                                @Override // xs7
                                public final void a(int i24) {
                                    int i25 = es3.this.w0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = hh2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        pq7.v1(i25).W.k(j5, tL_dialog);
                                        pq7.v1(i25).y.add(tL_dialog);
                                        pq7.v1(i25).m5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (es3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            pp3 pp3Var = es3Var.Y;
                            ?? r4 = z2;
                            char c = (pp3Var == null || pp3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    ds3 ds3Var = (ds3) r10.get(r4);
                                    if (ds3Var != null && ds3Var.c == j2) {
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
                    pq7.v1(i21).o4(arrayList10, true);
                    es3Var.s = arrayList8;
                    es3Var.K = arrayList9;
                    r9.f(arrayList8, r10);
                    es3Var.f();
                    pp3 pp3Var2 = es3Var.Y;
                    if (pp3Var2 != null) {
                        pp3Var2.d(es3Var.H0 > 0 ? true : z5, true);
                        es3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                hu3 hu3Var = (hu3) this.d;
                ok4 ok4Var = (ok4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                j38 f = j38.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(hu3Var, iArr2[i25]);
                }
                ok4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                c95 c95Var = (c95) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                kyc kycVar = (kyc) this.f;
                long j5 = c95Var.V1;
                i85 i85Var = new i85(c95Var, kycVar, b8);
                boolean z6 = starGift.limited;
                new n85(c95Var, context, i26, starGift, j5, i85Var, z6 && (disallowedGiftsSettings2 = c95Var.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, z6 && (disallowedGiftsSettings = c95Var.U1) != null && disallowedGiftsSettings.disallow_unique_stargifts).show();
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
                ((kj6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                nu6 nu6Var = (nu6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                z53 z53Var = new z53();
                z53Var.c = "inapp";
                z53Var.b = str9;
                arrayList11.add(z53Var.a());
                tk4.b("LoginBilling querying \"" + str9 + "\" product");
                yk0.h().o(arrayList11, new zh(nu6Var, str9, str10, str11, i27));
                break;
            case 22:
                pd7 pd7Var = (pd7) this.c;
                Pair pair = (Pair) this.d;
                pd7Var.b.i.O(((Integer) pair.first).intValue(), (fd7) pair.second, (rn6) this.e, (w67) this.f, this.b);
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
                f81 f81Var = (f81) this.c;
                i01[] i01VarArr = (i01[]) this.d;
                int i28 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                f81Var.setLoading(false);
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                }
                ygb.v(i28, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    d61.b0(T).V(Collections.singletonList(tLObject2), xo6.M0(2131744429, null), cn.W2(xo6.a0(null, null, 2131744428, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fl7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fl7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fl7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ fl7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
