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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pk7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        tj6 tj6Var;
        z6c z6cVar;
        int i;
        float f;
        a05 a05Var = (a05) this.c;
        e05 e05Var = (e05) this.d;
        TextView textView = e05Var.n;
        tj6 tj6Var2 = (tj6) this.e;
        z6c z6cVar2 = (z6c) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = a05Var.k1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        long n = peer == null ? 0L : im3.n(peer);
        jv jvVar = new jv((Object) a05Var, n, (byte) 16);
        if (e05Var.w == n) {
            tj6Var = tj6Var2;
            z6cVar = z6cVar2;
        } else {
            e05Var.w = n;
            boolean isLaidOut = e05Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = e05Var.s;
            e05Var.s = null;
            e05Var.r = null;
            if (view == null) {
                tj6Var = tj6Var2;
                z6cVar = z6cVar2;
            } else if (isLaidOut) {
                view.setClickable(false);
                tj6Var = tj6Var2;
                z6cVar = z6cVar2;
                view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(k93.h).withEndAction(new jn4(e05Var, view, (byte) 20)).start();
            } else {
                tj6Var = tj6Var2;
                z6cVar = z6cVar2;
                e05Var.removeView(view);
            }
            if (n != 0) {
                TLObject f2 = cq7.w1(this.b).f2(n);
                String k = f2 instanceof TLRPC.User ? lvc.k((TLRPC.User) f2, true) : f2 instanceof TLRPC.Chat ? ((TLRPC.Chat) f2).title : "";
                int M = cn.M(16.0f);
                int M2 = cn.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(e05Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                e05Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = e05Var.r;
                int[] iArr = e05Var.P;
                String str = k;
                gradientDrawable2.setColor(mr2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(e05Var.r);
                linearLayout.setOnClickListener(new vk3(jvVar, (byte) 23));
                yg0 yg0Var = new yg0(e05Var.getContext());
                yg0Var.setRoundRadius(M / 2);
                le0 le0Var = new le0((z6c) null);
                le0Var.k(f2);
                yg0Var.g(f2, le0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(yg0Var, layoutParams);
                TextView textView2 = new TextView(e05Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(s24.m(cn.W2(uo6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-cn.M(1.0f));
                linearLayout.addView(textView2, eff.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = eff.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                e05Var.addView(linearLayout, d);
                e05Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            e05Var.b();
            e05Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = e05Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    e05Var.s.setScaleX(0.8f);
                    e05Var.s.setScaleY(0.8f);
                    float f3 = f;
                    e05Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(k93.h).start();
                }
                float f4 = (e05Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = e05Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    e05Var.y = f4;
                    e05Var.h.setTranslationY(e05Var.x + f4);
                    textView.setTranslationY(f4);
                    e05Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    e05Var.H = ofFloat;
                    ofFloat.addUpdateListener(new b05(e05Var, (byte) 1));
                    e05Var.H.setDuration(320L);
                    e05Var.H.setInterpolator(k93.h);
                    e05Var.H.start();
                }
            }
        }
        tj6 tj6Var3 = tj6Var;
        tj6Var3.setVisibility(tL_collectibleInfo.is_assigned_to_my_wallet ? 0 : 8);
        tj6Var3.setText(cn.H2(cn.R2(uo6.M0(tL_collectibleInfo.assigned_to == null ? 2131750409 : 2131750433, null), -1, 0, new yo4(a05Var, (byte) 16), z6cVar), true));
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
        pxc pxcVar;
        r35 r35Var;
        long j;
        r35 r35Var2;
        int i;
        v35 v35Var = (v35) this.c;
        int i2 = this.b;
        r35 r35Var3 = (r35) this.d;
        u35[] u35VarArr = (u35[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            v35Var.b.c = new q35(uo6.M0(2131754252, null), uo6.M0(2131754245, null), uo6.M0(2131754240, null), uo6.M0(2131748830, null), v35.o);
            pxcVar = v35Var.b.s(i2);
            try {
                w35 w35Var = v35Var.b;
                v35Var.m = (((r35) w35Var.e) == null || ((bj4) w35Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                rk4.g(th, true);
                r35Var = pxcVar == null ? (r35) pxcVar.c : (r35) v35Var.b.e;
                if (r35Var == null) {
                }
                if (e41.a) {
                }
                if (r35Var2 == null) {
                }
                Object[] objArr = new Object[u35VarArr.length];
                if (r35Var2 != null) {
                    while (i < u35VarArr.length) {
                    }
                }
                cn.g3(new pna(v35Var, r35Var2, r5, iArr, r35Var, u35VarArr, r35Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            pxcVar = null;
        }
        r35Var = pxcVar == null ? (r35) pxcVar.c : (r35) v35Var.b.e;
        if (r35Var == null) {
            j = elapsedRealtime;
            r35Var2 = r35Var;
        } else if (r35Var3 == null) {
            j = elapsedRealtime;
            r35Var2 = r35.l;
        } else {
            j = elapsedRealtime;
            r35Var2 = null;
        }
        if (e41.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(pxcVar == null ? " no change" : (pxcVar.a ? " full" : " incremental") + ", " + pxcVar.b + " rows read, " + (r35Var2.a.length + r35Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            rk4.b(sb.toString());
        }
        boolean z = r35Var2 == null && r35Var2 != r35Var3;
        Object[] objArr2 = new Object[u35VarArr.length];
        if (r35Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < u35VarArr.length; i++) {
                try {
                    u35VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    rk4.g(th3, true);
                }
            }
        }
        cn.g3(new pna(v35Var, r35Var2, z, iArr, r35Var, u35VarArr, r35Var3, objArr2));
    }

    private final void c() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ef efVar = (ef) this.f;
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
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle m = yw2.m("onlySelect", true);
            m.putString("importTitle", tL_messages_historyImportParsed.title);
            m.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                m.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = cq7.w1(i).r4.U3.f.iterator();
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
                    Iterator it2 = cq7.w1(i).r4.T3.f.iterator();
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
            uub.w();
            ul5 ul5Var = ul5.r5;
            if (ul5Var != null) {
                ul5Var.dismiss();
            }
            f8a f8aVar = f8a.T0;
            if (f8aVar != null) {
                f8aVar.dismiss();
            }
            if (cn.S1()) {
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            eq3 eq3Var = new eq3(m);
            eq3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(eq3Var, !cn.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof pw6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof pw6), false);
        }
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        mc6 mc6Var = (mc6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            mc6Var.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = uo6.M0(R.string.AppName, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                efVar.X = uo6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                efVar.X = uo6.M0(2131748718, null);
            } else {
                efVar.X = uo6.M0(2131748717, null);
            }
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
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
        cq7.w1(i).p4(updates.users, false);
        cq7.w1(i).i4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || cq7.w1(i).C(bundle, (e) y50.g(1, arrayList), null, null)) {
            wx1 wx1Var = new wx1(bundle);
            v28.f(i).k(v28.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(wx1Var, false, true);
        }
    }

    private final void e() {
        b61 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        mc6 mc6Var = (mc6) this.f;
        String str2 = LaunchActivity.I1;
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
                cq7.w1(i).i4(arrayList2, false);
                cq7.w1(i).p4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    lw4 lw4Var = new lw4(eVar, false);
                    lw4Var.S1 = -1;
                    lw4Var.W1 = "";
                    lw4Var.X1 = new ArrayList();
                    lw4Var.Z1 = "";
                    lw4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    lw4Var.c2 = arrayList3;
                    lw4Var.t2 = -1;
                    lw4Var.w2 = -5;
                    lw4Var.R1 = str;
                    lw4Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        lw4Var.W1 = tL_textWithEntities.text;
                        lw4Var.X1 = tL_textWithEntities.entities;
                        lw4Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        lw4Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        lw4Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        lw4Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        lw4Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ip7 ip7Var = (ip7) arrayList4.get(i2);
                                if (ip7Var.a == lw4Var.S1) {
                                    lw4Var.W1 = ip7Var.b;
                                    lw4Var.X1 = ip7Var.c;
                                    lw4Var.Y1 = ip7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    lw4Var.W0();
                    eVar.showDialog(lw4Var);
                    mc6Var.run();
                    return;
                }
                b0 = b61.b0(eVar);
            } else {
                b0 = b61.b0(eVar);
            }
            mc6Var.run();
            return;
        } catch (Exception e) {
            rk4.g(e, true);
            return;
        }
        bxb.v(null, 2131747778, b0, null);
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
        qs7 qs7Var = (qs7) this.c;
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
            qs7Var.b.beginTransaction();
            try {
                qs7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = qs7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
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
                                executeFast.bindLong(3, qh7.E0(message));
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
                sQLitePreparedStatement = qs7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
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
                                    qs7Var.b.commitTransaction();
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
                    qs7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        qs7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                qs7Var.b.commitTransaction();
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
                                qs7Var.b.commitTransaction();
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
                qs7Var.p(e, true);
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
        v28 v28Var = (v28) this.c;
        View view = (View) this.d;
        o28 o28Var = (o28) this.e;
        n28 n28Var = (n28) this.f;
        view.removeOnAttachStateChangeListener(o28Var);
        v28Var.n(n28Var, this.b);
    }

    private final void h() {
        pca pcaVar = (pca) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == pcaVar.I) {
            pcaVar.d = arrayList;
            pcaVar.e = arrayList2;
            pcaVar.L = arrayList3;
            pcaVar.f.f(arrayList, null);
            pcaVar.H = false;
            pcaVar.f();
            pcaVar.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        cxc cxcVar = (cxc) this.e;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = (TLMethod_account_updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            cxcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = yuc.h(i).f();
        if (f != null) {
            f.emoji_status = tLMethod_account_updateEmojiStatus.emoji_status;
            v28.f(i).k(v28.v5, f);
            cq7.w1(i).D5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        cxcVar.a(null);
    }

    private final void j() {
        TL_account.inputSimStatus inputsimstatus;
        String str;
        k3b k3bVar = (k3b) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        o oVar = (o) this.f;
        String r = pl4.r(str2, "|", str3);
        if (!r.equals(k3bVar.X)) {
            k3bVar.X = r;
            o3b d = p3b.d(i > 0 ? i : k3bVar.d, a.b, k3bVar.a());
            if (d.b || (inputsimstatus = d.a) == null) {
                inputsimstatus = null;
            } else {
                inputsimstatus.trigger = k3bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = k3bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            }
            k3bVar.Z = inputsimstatus;
            od8 e = n3b.e(a.b);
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
            k3bVar.Y = ((inputsiminfo.flags & 1) == 0 && !inputsiminfo.ambiguous && TextUtils.isEmpty(str)) ? null : inputsiminfo;
        }
        cn.g3(new pxa((Object) oVar, (Object) k3bVar.Y, (Object) k3bVar.Z, (byte) 6));
    }

    private final void k() {
        byte b;
        int i;
        x5b x5bVar = (x5b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        qh7 qh7Var = (qh7) this.e;
        dg2 dg2Var = (dg2) this.f;
        int[] iArr = x5bVar.e;
        RLottieNative[] rLottieNativeArr = x5bVar.h1;
        if (x5bVar.Y0) {
            cn.g3(new v5b(x5bVar, (byte) 2));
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
                    mk4.I(yuc.w0);
                    String z2 = cn.z2(mk4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        cn.g3(new w5b(document, i, qh7Var, dg2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        x5bVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            cn.g3(new v5b(x5bVar, (byte) 3));
        } else {
            cn.g3(new v79(x5bVar, i, dg2Var, b));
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
    /* JADX WARN: Type inference failed for: r9v21, types: [vr3, wca] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e R;
        boolean z;
        String lowerCase;
        dq6 dq6Var;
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
                cq7 cq7Var = (cq7) this.c;
                mb4 mb4Var = (mb4) this.d;
                mb4Var.b(cq7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                cn.g3(new ql7(cq7Var, mb4Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.K1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    ph6 ph6Var = new ph6(11, i6, null, R.getParentActivity(), R);
                    ph6Var.p1(chat, arrayList, arrayList2, arrayList3, null);
                    ph6Var.show();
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
                    rk4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                qs7.a0(i7).q1(arrayList4, null, z, z);
                cq7.w1(i7).o4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new wx1(bundle));
                break;
            case 3:
                ef[] efVarArr = (ef[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                vo1 vo1Var = (vo1) this.e;
                e eVar2 = (e) this.f;
                byte b10 = 0;
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new ah(iArr, i8, vo1Var, b10));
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
                cn.g3(new g27((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                dq6 dq6Var2 = (dq6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                dq6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = dq6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = dq6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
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
                                dq6Var = dq6Var2;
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
                                        dq6Var = dq6Var2;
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
                                        if (dq6Var2.e) {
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
                                                tL_messageMediaVenue.address = uo6.M0(2131747167, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            dq6Var = dq6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                dq6Var = dq6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                dq6Var = dq6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? uo6.M0(2131747160, null) : uo6.M0(2131747025, null);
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
                                                                String[] strArr = pq6.T;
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
                                                                cn.g3(new g27((Object) dq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue3.emoji = pq6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = uo6.M0(2131747160, null);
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
                                                    cn.g3(new g27((Object) dq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue4.emoji = pq6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = uo6.M0(2131751677, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    cn.g3(new g27((Object) dq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                        if (dq6Var2.e) {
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
                                if (dq6Var2.e) {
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
                            dq6Var2 = dq6Var;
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
                    dq6Var = dq6Var2;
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
                    dq6Var2 = dq6Var;
                    address3 = null;
                }
                dq6Var = dq6Var2;
                i = i12;
                str2 = str6;
                cn.g3(new g27((Object) dq6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(i16).p4(updates.users, false);
                    cq7.w1(i16).i4(updates.chats, false);
                    ArrayList A0 = cq7.A0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = A0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = A0.get(i17);
                        i17++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.N1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        t6d.g(LaunchActivity.N1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    cq7.w1(i16).p4(groupcall.users, false);
                    cq7.w1(i16).i4(groupcall.chats, false);
                    if (LaunchActivity.N1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        t6d.g(LaunchActivity.N1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    b61.b0(eVar3).g0(tL_error, false);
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
                    TLRPC.User b22 = cq7.w1(i18).b2(Long.valueOf(jArr[0]));
                    le0 le0Var = new le0((z6c) null);
                    le0Var.q(b22);
                    yg0Var.g(b22, le0Var);
                } else {
                    TLRPC.Chat O0 = cq7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    le0 le0Var2 = new le0((z6c) null);
                    le0Var2.p(O0);
                    yg0Var.g(O0, le0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User b23 = cq7.w1(i18).b2(Long.valueOf(jArr[0]));
                    if (yg0Var2 != null) {
                        le0 le0Var3 = new le0((z6c) null);
                        le0Var3.q(b23);
                        yg0Var2.g(b23, le0Var3);
                    }
                    if (textView != null) {
                        textView.setText(lvc.r(b23));
                        break;
                    }
                } else {
                    TLRPC.Chat O02 = cq7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    if (yg0Var2 != null) {
                        le0 le0Var4 = new le0((z6c) null);
                        le0Var4.p(O02);
                        yg0Var2.g(O02, le0Var4);
                    }
                    if (textView != null) {
                        textView.setText(O02 != null ? O02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((wx1) this.c).I9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TLMethod_messages_getWebPagePreview) this.f);
                break;
            case 9:
                gx1 gx1Var = (gx1) this.c;
                bt1 bt1Var = (bt1) this.d;
                bt1Var.b = gx1Var.a.getMessagesController().s0(-((TLRPC.Chat) this.e).id, this.b, new bx1(gx1Var, bt1Var, (wx1) this.f));
                break;
            case 10:
                gx1 gx1Var2 = (gx1) this.c;
                int i19 = this.b;
                qh7 qh7Var = (qh7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                wx1 wx1Var = gx1Var2.a;
                wx1Var.Bb(i19, qh7Var.i1(), true, qh7.E0(qh7Var.k) == wx1Var.h7 ? 1 : 0, true, 0, num, bArr, new pw1(gx1Var2, qh7Var, b9));
                break;
            case 11:
                ((zk3) this.c).W0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final cs3 cs3Var = (cs3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = cs3Var.n0;
                ?? r10 = cs3Var.z0;
                int i21 = cs3Var.w0;
                cs3Var.H0--;
                if (i20 == cs3Var.h0) {
                    cs3Var.j0 = i20;
                    if (cs3Var.i0 != i20) {
                        r9.b();
                    }
                    if (cs3Var.k0 != i20) {
                        cs3Var.M.clear();
                    }
                    cs3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!cs3Var.F(arrayList8.get(i22))) {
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
                            cq7.w1(i21).o4(user, true, z3);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            cq7.w1(i21).g4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                cq7.w1(i21).l4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) cq7.w1(i21).W.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            qs7 a0 = qs7.a0(i21);
                            z2 = z3;
                            j2 = j;
                            a0.a.b(new sr7(a0, j2, new js7() { // from class: tr3
                                @Override // js7
                                public final void a(int i24) {
                                    int i25 = cs3.this.w0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = fh2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        cq7.w1(i25).W.k(j5, tL_dialog);
                                        cq7.w1(i25).y.add(tL_dialog);
                                        cq7.w1(i25).n5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (cs3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            np3 np3Var = cs3Var.Y;
                            ?? r4 = z2;
                            char c = (np3Var == null || np3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    bs3 bs3Var = (bs3) r10.get(r4);
                                    if (bs3Var != null && bs3Var.c == j2) {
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
                    cq7.w1(i21).p4(arrayList10, true);
                    cs3Var.s = arrayList8;
                    cs3Var.K = arrayList9;
                    r9.f(arrayList8, r10);
                    cs3Var.f();
                    np3 np3Var2 = cs3Var.Y;
                    if (np3Var2 != null) {
                        np3Var2.d(cs3Var.H0 > 0 ? true : z5, true);
                        cs3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                fu3 fu3Var = (fu3) this.d;
                mk4 mk4Var = (mk4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                v28 f = v28.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(fu3Var, iArr2[i25]);
                }
                mk4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                b95 b95Var = (b95) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                cxc cxcVar = (cxc) this.f;
                long j5 = b95Var.V1;
                g85 g85Var = new g85(b95Var, cxcVar, b8);
                boolean z6 = starGift.limited;
                new l85(b95Var, context, i26, starGift, j5, g85Var, z6 && (disallowedGiftsSettings2 = b95Var.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, z6 && (disallowedGiftsSettings = b95Var.U1) != null && disallowedGiftsSettings.disallow_unique_stargifts).show();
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
                ((ij6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                ku6 ku6Var = (ku6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                x53 x53Var = new x53();
                x53Var.c = "inapp";
                x53Var.b = str9;
                arrayList11.add(x53Var.a());
                rk4.b("LoginBilling querying \"" + str9 + "\" product");
                yk0.h().o(arrayList11, new zh(ku6Var, str9, str10, str11, i27));
                break;
            case 22:
                ad7 ad7Var = (ad7) this.c;
                Pair pair = (Pair) this.d;
                ad7Var.b.i.O(((Integer) pair.first).intValue(), (qc7) pair.second, (on6) this.e, (h67) this.f, this.b);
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
                d81 d81Var = (d81) this.c;
                h01[] h01VarArr = (h01[]) this.d;
                int i28 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                d81Var.setLoading(false);
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                }
                zfb.v(i28, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    b61.b0(T).V(Collections.singletonList(tLObject2), uo6.M0(2131744432, null), cn.W2(uo6.a0(null, null, 2131744431, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pk7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ pk7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ pk7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ pk7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
