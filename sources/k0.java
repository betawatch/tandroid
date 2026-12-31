// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        String str;
        l57 l57Var = (l57) this.b;
        j57 j57Var = (j57) this.c;
        if (i == 0) {
            l57Var.getClass();
            return;
        }
        d57 adapter = l57Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = l57Var.getAdapter().J(i2);
            int i3 = l57Var.getAdapter().b0;
            int i4 = l57Var.getAdapter().c0;
            if (l57Var.getAdapter().J != null && i2 == 1) {
                iqb iqbVar = l57Var.getAdapter().p0;
                if (iqbVar == null && l57Var.getAdapter().K0 != null) {
                    iqbVar = l57Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(l57Var.getAdapter().J);
                if (iqbVar != null) {
                    str = "@" + gd2.K(false, iqbVar);
                } else {
                    str = "";
                }
                j57Var.X(i3, i4, c50.k(sb, str, " "), false);
                return;
            }
            if (l57Var.getAdapter().J != null && i2 == 0) {
                j57Var.X(i3, i4, c50.k(new StringBuilder(), l57Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof m5b) {
                    ((m5b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                j57Var.L(tL_document, z77.V(tL_document), l57Var.getAdapter().L(i2));
            } else if (J instanceof iqb) {
                String K = gd2.K(false, (iqb) J);
                if (K != null) {
                    j57Var.X(i3, i4, zo6.o("@", K, " "), false);
                }
            } else if (J instanceof s8d) {
                s8d s8dVar = (s8d) J;
                if (iif.p(s8dVar) != null) {
                    j57Var.X(i3, i4, "@" + iif.p(s8dVar) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(of4.r(iif.k(s8dVar, false), " "));
                    spannableString.setSpan(new hff(String.valueOf(s8dVar.id), 3, null), 0, spannableString.length(), 33);
                    j57Var.X(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                j57Var.X(i3, i4, J + " ", false);
            } else if (J instanceof yv6) {
                String str2 = ((yv6) J).a;
                j57Var.c0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        j57Var.X(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = j57Var.G();
                        } catch (Exception e) {
                            qe4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = en.e(zhf.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(z77.V(e2));
                        spannableString2.setSpan(e2 != null ? new pn(e2, fontMetricsInt) : new pn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        j57Var.X(i3, i4, spannableString2, false);
                        l57Var.o(false);
                    }
                }
                j57Var.X(i3, i4, str2, true);
                l57Var.o(false);
            }
            if (J instanceof pmb) {
                pmb pmbVar = (pmb) J;
                if ((!pmbVar.type.equals("photo") || (pmbVar.photo == null && pmbVar.content == null)) && ((!pmbVar.type.equals("gif") || (pmbVar.document == null && pmbVar.content == null)) && (!pmbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || pmbVar.document == null))) {
                    j57Var.S(pmbVar, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(l57Var.getAdapter().V);
                l57Var.U = arrayList;
                PhotoViewer.q0().U1(null, l57Var.h, l57Var.a);
                PhotoViewer.q0().p1(arrayList, l57Var.getAdapter().M(i2), 3, false, l57Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        do8 do8Var = (do8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = do8Var.t1;
        zn8 zn8Var = do8Var.l1;
        if (pm.G1(context)) {
            ArrayList arrayList = do8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof rre) {
                    int S = zn8Var.S(i) - 1;
                    int Q = zn8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    co8 co8Var = (co8) do8Var.v1.get(S);
                    if (Q != co8Var.b() || hashSet.contains(co8Var)) {
                        return;
                    }
                    if (co8Var.e && co8Var.f < co8Var.b.size()) {
                        int min = Math.min(co8Var.f + 50, co8Var.b.size());
                        co8Var.f = min;
                        if (min == co8Var.b.size()) {
                            co8Var.e = false;
                        }
                        do8Var.y0(null);
                        zn8Var.X(true);
                        return;
                    }
                    hashSet.add(co8Var);
                    kbe kbeVar = new kbe();
                    kbeVar.peer = do8Var.s1;
                    kbeVar.id = do8Var.q1.j1();
                    kbeVar.limit = 50;
                    kbeVar.option = co8Var.d;
                    kbeVar.offset = co8Var.c;
                    ConnectionsManager.getInstance(do8Var.a).sendRequest(kbeVar, new pa7(do8Var, co8Var, (byte) 11));
                    return;
                }
                if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h == null && pollVotesAlert$UserCell.n == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    s8d s8dVar = pollVotesAlert$UserCell.h;
                    if (s8dVar != null) {
                        bundle.putLong("user_id", s8dVar.id);
                    } else {
                        bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                    }
                    do8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof wu1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                s8d h = ((wu1) T).h();
                                do8Var.k1.getChildAt(0);
                                if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                iqb iqbVar = ((wu1) T).e;
                                if (iqbVar != null && iqbVar.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            }
                        }
                        T.presentFragment(profileActivity);
                    }
                }
            }
        }
    }

    private final void c(int i, View view) {
        fac facVar;
        r0d r0dVar;
        e0d e0dVar;
        u7a u7aVar = (u7a) this.b;
        efb efbVar = (efb) this.c;
        e eVar = efbVar.f;
        st stVar = u7aVar.x;
        f7a f7aVar = u7aVar.r;
        if (i < 0 || i >= ((ArrayList) stVar.d).size()) {
            return;
        }
        o7a o7aVar = (o7a) ((ArrayList) stVar.d).get(i);
        s0d s0dVar = o7aVar.b;
        o0d o0dVar = o7aVar.c;
        if (s0dVar instanceof t0d) {
            efbVar.L(ProfileActivity.m3(s0dVar.user_id));
            return;
        }
        if (s0dVar instanceof v0d) {
            eVar.createOverlayStoryViewer().J(u7aVar.getContext(), ((v0d) o7aVar.b).story, b9b.a(f7aVar));
            return;
        }
        if (o0dVar instanceof p0d) {
            efbVar.L(ProfileActivity.m3(nth.n(o0dVar.peer_id)));
            return;
        }
        if (!(o0dVar instanceof r0d)) {
            if (o0dVar instanceof q0d) {
                facVar = o0dVar.message;
            } else if (!(s0dVar instanceof u0d)) {
                return;
            } else {
                facVar = s0dVar.message;
            }
            Bundle bundle = new Bundle();
            long n = nth.n(facVar.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", facVar.id);
            efbVar.L(new wu1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        t7a t7aVar = u7aVar.I;
        int i2 = 0;
        int i3 = -1;
        if (t7aVar != null) {
            int size = t7aVar.i.size();
            while (i2 < u7aVar.I.i.size()) {
                o0d o0dVar2 = (o0d) u7aVar.I.i.get(i2);
                if ((o0dVar2 instanceof r0d) && (e0dVar = (r0dVar = (r0d) o0dVar2).story) != null) {
                    e0dVar.dialogId = nth.n(r0dVar.peer_id);
                    if (o0dVar2 == o0dVar) {
                        i3 = arrayList.size();
                    }
                    arrayList.add(e0dVar);
                }
                i2++;
            }
            i2 = size;
        }
        if (i3 < 0 || arrayList.size() <= 1) {
            u7aVar.K = null;
            eVar.createOverlayStoryViewer().J(u7aVar.getContext(), ((r0d) o0dVar).story, b9b.a(f7aVar));
            return;
        }
        u7aVar.K = new n8b(u7aVar.w, arrayList);
        u7aVar.L = i2;
        t7a t7aVar2 = u7aVar.I;
        efb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = u7aVar.getContext();
        n8b n8bVar = u7aVar.K;
        b9b a = b9b.a(f7aVar);
        a.e = new uv9(t7aVar2, (byte) 7);
        createOverlayStoryViewer.G(context, i3, n8bVar, a);
    }

    private final void d(int i, View view) {
        b7f b7fVar = (b7f) this.b;
        gr1 gr1Var = (gr1) this.c;
        EditText editText = b7fVar.w;
        long a = ((x6f) ((ArrayList) b7fVar.s.d).get(i)).a();
        wu1 wu1Var = gr1Var.a;
        if (wu1Var.n8()) {
            wu1Var.Ja(a);
        } else {
            z7f z7fVar = wu1Var.k2;
            if (z7fVar != null) {
                z7fVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        b7fVar.d();
    }

    private final void e(int i, View view) {
        zaf zafVar = (zaf) this.b;
        wue wueVar = (wue) this.c;
        aff G = zafVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = zafVar.W1;
                if (charSequence == null || zafVar.V1) {
                    return;
                }
                pm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (zhf.h(zafVar.a).p()) {
                    gg7.w1(zafVar.a).o4.U(0L, !r4.F(0L));
                    zafVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new gq8(13, wueVar, zafVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        ajf ajfVar = (ajf) this.b;
        zif zifVar = (zif) this.c;
        aff G = ajfVar.S1.G(i - 1);
        if (G == null || !G.J(yif.class) || G.e) {
            return;
        }
        boolean z = zifVar.p;
        String str2 = zifVar.d;
        int i2 = zifVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        byte b = 3;
        if (obj == null) {
            if (!c.F(i2).R()) {
                bjf.j(zifVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (zifVar.p) {
                return;
            }
            zifVar.p = true;
            n6e n6eVar = new n6e();
            n6eVar.username = str2;
            Pattern pattern = bjf.a;
            bf bfVar = new bf(3, zifVar.f, zifVar.a);
            bfVar.setOnCancelListener(new mu0(zifVar, ConnectionsManager.getInstance(i2).sendRequest(n6eVar, new boa(zifVar, bfVar, (byte) 27), 1024), (byte) 10));
            bfVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        gg7 w1 = gg7.w1(i2);
        long j = zifVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = c50.i("@", str2);
        if (b2 != null || zifVar.e.is_assigned_to_my_wallet) {
            String M0 = rf6.M0(2131750399, null);
            a0 = rf6.a0(null, null, 2131750400, i3, bjf.h(i2, b2), bjf.h(i2, tLObject));
            str = M0;
        } else {
            str = rf6.M0(2131750430, null);
            a0 = rf6.a0(null, null, 2131750431, i3, bjf.h(i2, tLObject));
        }
        bjf.b(zifVar, tLObject, str, a0, new nif(zifVar, tLObject, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f7  */
    @Override // fb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        uh2 uh2Var;
        aff G;
        int i2;
        Object O;
        rv2 rv2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        ue2 ue2Var;
        ocb ocbVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                wue wueVar = (wue) this.c;
                aff G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, r0Var.getContext());
                    alertDialog$Builder.a.V = rf6.M0(2131754995, null);
                    alertDialog$Builder.a.X = rf6.M0(2131754994, null);
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.j(rf6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                rp0 rp0Var = (rp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = rp0Var.X1;
                if (view instanceof qjb) {
                    qjb qjbVar = (qjb) view;
                    int type = qjbVar.getType();
                    boolean z = qjbVar.e.h;
                    boolean z2 = !z;
                    qjbVar.setChecked(z2);
                    int i5 = qjb.P;
                    if (type == 0) {
                        rp0Var.r2 = z2;
                        rp0Var.b1(false, false);
                    } else if (type == 1) {
                        qjbVar.setDivider(z2);
                        rp0Var.q2 = z2;
                        rp0Var.b1(false, false);
                        eo0 eo0Var = rp0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < eo0Var.e.size()) {
                                do0 do0Var = (do0) eo0Var.e.get(i6);
                                if (do0Var.a == 15) {
                                    byte b2 = do0Var.l;
                                    int i7 = qjb.P;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            eo0Var.s(i8);
                                        } else {
                                            eo0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        rp0Var.a2.G();
                        boolean z3 = rp0Var.q2;
                        ip0 ip0Var = rp0Var.s2;
                        if (z3) {
                            pm.r(ip0Var);
                        } else {
                            pm.i3(ip0Var, 250L);
                        }
                    }
                }
                if (view instanceof ah0) {
                    if (view instanceof gp0) {
                        int selectedType = ((gp0) view).getSelectedType();
                        int i9 = gp0.w;
                        if (selectedType == 2) {
                            if (rp0Var.b2 == selectedType) {
                                uh2 uh2Var2 = rp0Var.l2;
                                if (uh2Var2 != null) {
                                    ((q6a) uh2Var2.b).Y0(1, arrayList);
                                    ((uo0) uh2Var2.c).k1.C(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                uh2 uh2Var3 = rp0Var.l2;
                                if (uh2Var3 != null) {
                                    ((q6a) uh2Var3.b).Y0(1, arrayList);
                                    ((uo0) uh2Var3.c).k1.C(1);
                                }
                            } else {
                                rp0Var.c2 = selectedType;
                                rp0Var.b1(true, true);
                                rp0Var.a1(true);
                                rp0Var.S0();
                            }
                        }
                        rp0Var.b2 = selectedType;
                        rp0Var.b1(true, true);
                        rp0Var.a1(true);
                        rp0Var.S0();
                    } else {
                        ah0 ah0Var = (ah0) view;
                        rb9 rb9Var = rp0Var.m1;
                        if (ah0Var.b()) {
                            for (int i10 = 0; i10 < rb9Var.getChildCount(); i10++) {
                                View childAt = rb9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(ah0Var)) {
                                    ((ah0) childAt).c(childAt == ah0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof n48) {
                    int selectedType2 = ((n48) view).getSelectedType();
                    if (rp0Var.d2 == selectedType2 && (uh2Var = rp0Var.l2) != null) {
                        ((q6a) uh2Var.b).Y0(3, rp0Var.Y1);
                        ((uo0) uh2Var.c).k1.C(1);
                    }
                    rp0Var.d2 = selectedType2;
                    rp0Var.b1(false, false);
                    break;
                } else if (view instanceof cu3) {
                    rp0Var.f2 = ((qpc) ((cu3) view).getGifCode()).months;
                    rp0Var.b1(false, false);
                    rp0Var.a2.G();
                    break;
                } else if (view instanceof r93) {
                    Context context = eVar.getContext();
                    long j = rp0Var.g2;
                    jp0 jp0Var = new jp0(rp0Var);
                    wue wueVar2 = rp0Var.K0;
                    pk pkVar = new pk(wueVar2);
                    int i11 = pkVar.b;
                    jt2 jt2Var = new jt2(context, wueVar2);
                    ((sy0) jt2Var.b).x0 = false;
                    vv7 vv7Var = new vv7(context, wueVar2);
                    int i12 = pkVar.a;
                    vv7Var.setTextColor(i12);
                    vv7Var.setTextOffset(pm.M(10.0f));
                    vv7Var.setItemCount(5);
                    po0 po0Var = new po0(context, wueVar2);
                    po0Var.setWrapSelectorWheel(true);
                    po0Var.setAllItemsCount(24);
                    po0Var.setItemCount(5);
                    po0Var.setTextColor(i12);
                    po0Var.setTextOffset(-pm.M(10.0f));
                    po0Var.setTag("HOUR");
                    qo0 qo0Var = new qo0(context, wueVar2);
                    qo0Var.setWrapSelectorWheel(true);
                    qo0Var.setAllItemsCount(60);
                    qo0Var.setItemCount(5);
                    qo0Var.setTextColor(i12);
                    qo0Var.setTextOffset(-pm.M(34.0f));
                    wj wjVar = new wj(context, pkVar, vv7Var, po0Var, qo0Var);
                    wjVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    wjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(rf6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    os2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    wjVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 16);
                    long f = gg7.w1(zhf.w0).r4.Q0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                    vv7Var.setMinValue(0);
                    vv7Var.setMaxValue(i14 - 1);
                    vv7Var.setWrapSelectorWheel(false);
                    vv7Var.setTag("DAY");
                    vv7Var.setFormatter(new jo0(currentTimeMillis, calendar, i13, (byte) 0));
                    ko0 ko0Var = new ko0(wjVar, po0Var, qo0Var, i15, i16, vv7Var);
                    vv7Var.setOnValueChangedListener(ko0Var);
                    po0Var.setMinValue(0);
                    po0Var.setMaxValue(23);
                    linearLayout.addView(po0Var, g2i.l(0.2f, 0, ws7.s4));
                    po0Var.setFormatter(new jn0(c == true ? 1 : 0));
                    po0Var.setOnValueChangedListener(ko0Var);
                    qo0Var.setMinValue(0);
                    qo0Var.setMaxValue(11);
                    qo0Var.setValue(0);
                    qo0Var.setFormatter(new jn0((byte) 2));
                    linearLayout.addView(qo0Var, g2i.l(0.3f, 0, ws7.s4));
                    qo0Var.setOnValueChangedListener(ko0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        qo0Var.setValue(calendar.get(12) / 5);
                        po0Var.setValue(calendar.get(11));
                        vv7Var.setValue(timeInMillis);
                        vv7Var.getValue();
                        ko0Var.f(vv7Var, vv7Var.getValue());
                        po0Var.getValue();
                        ko0Var.f(po0Var, po0Var.getValue());
                    }
                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(pkVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(pm.o());
                    acVar.setBackground(sue.e(pkVar.h, 8.0f));
                    acVar.setText(rf6.M0(2131753498, "BoostingConfirm"));
                    wjVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new qh(calendar, vv7Var, po0Var, qo0Var, jp0Var, jt2Var));
                    sy0 sy0Var = (sy0) jt2Var.b;
                    sy0Var.Q = wjVar;
                    sy0Var.show();
                    sy0Var.o0(i11);
                    sy0Var.E(i11);
                    pm.q3(sy0Var, en2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    uh2 uh2Var4 = rp0Var.l2;
                    if (uh2Var4 != null) {
                        ((q6a) uh2Var4.b).Y0(2, rp0Var.W1);
                        ((uo0) uh2Var4.c).k1.C(1);
                        break;
                    }
                } else if (view instanceof dya) {
                    byc option = ((dya) view).getOption();
                    if (option != null) {
                        rp0Var.j2 = option.stars;
                        rp0Var.b1(true, true);
                        rp0Var.a1(true);
                        rp0Var.S0();
                        break;
                    }
                } else if (view instanceof w1b) {
                    rp0Var.e2 = true;
                    rp0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((zp0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                ts0 ts0Var = (ts0) this.b;
                af2 af2Var = (af2) this.c;
                kgf kgfVar = ts0Var.T1;
                if (kgfVar != null && (G = kgfVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof xbf) {
                        af2Var.a(((xbf) obj).a);
                        ts0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((mh1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((ti1) this.b).e1((lqb) this.c, view, i);
                break;
            case 6:
                hi1 hi1Var = (hi1) this.b;
                li1 li1Var = (li1) this.c;
                ti1 ti1Var = hi1Var.c;
                int i17 = li1Var.d;
                pve pveVar = li1Var.b;
                a01 a01Var = gg7.w1(i17).K3;
                if (a01Var != null) {
                    ArrayList arrayList2 = (ArrayList) a01Var.d;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((wf7) arrayList2.get(i)).c;
                        ti1Var.f = i2;
                        ti1Var.m1(true);
                        ti1Var.p1(true);
                        ti1Var.q1();
                        if (view.getLeft() >= pm.M(24.0f) + pveVar.getPaddingLeft()) {
                            pveVar.C0(-((pm.M(48.0f) + pveVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (pveVar.getMeasuredWidth() - pveVar.getPaddingRight()) - pm.M(24.0f)) {
                            pveVar.C0(dd8.e(48.0f, pveVar.getMeasuredWidth() - pveVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                ti1Var.f = i2;
                ti1Var.m1(true);
                ti1Var.p1(true);
                ti1Var.q1();
                if (view.getLeft() >= pm.M(24.0f) + pveVar.getPaddingLeft()) {
                }
                break;
            case 7:
                wu1 wu1Var = (wu1) this.b;
                TLObject tLObject = (TLObject) ((g97) this.c).c.get(i);
                if (tLObject != null) {
                    wu1Var.T5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof s8d) {
                        bundle.putLong("user_id", ((s8d) tLObject).id);
                    } else if (tLObject instanceof iqb) {
                        bundle.putLong("chat_id", ((iqb) tLObject).id);
                    }
                    wu1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                s12 s12Var = (s12) this.b;
                wue wueVar3 = (wue) this.c;
                q02 q02Var = s12Var.F2;
                g12[] g12VarArr = s12Var.I1;
                e eVar2 = s12Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof i12) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (s12Var.S2 || s12Var.T2 || !s12Var.J()) {
                                if (!s12Var.S2 && !s12Var.T2) {
                                    c82 c82Var = new c82(1, s12Var, wueVar3, s12Var.getContext());
                                    s12Var.X0 = c82Var;
                                    s12Var.d1(c82Var);
                                }
                                s12Var.d1(s12Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (s12Var.F1 == null && (eVar2 instanceof wu1)) {
                                s8d h = ((wu1) eVar2).h();
                                if (s12.y0(h)) {
                                    j42 j42Var = new j42(s12Var, s12Var.getContext(), s12Var.Q2, h, wueVar3);
                                    s12Var.F1 = j42Var;
                                    g12VarArr[11] = j42Var;
                                }
                            }
                            g12 g12Var = s12Var.F1;
                            if (g12Var != null) {
                                s12Var.d1(g12Var);
                            }
                        } else if (intValue == 3) {
                            if (s12Var.U2 || !s12Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pm.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s12Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (s12Var.R2 || !s12Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pm.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s12Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (s12Var.X2 || !s12Var.J()) {
                                if (s12Var.X2 && s12Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    pm.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    s12Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((s12Var.X2 || !s12Var.J()) && pm.L1(eVar2)) {
                                if (s12Var.X2) {
                                    if (s12Var.x1 == null) {
                                        x42 x42Var = new x42(s12Var, s12Var.getContext(), wueVar3, (s12Var.L0 || s12Var.Y2) ? false : true);
                                        s12Var.x1 = x42Var;
                                        g12VarArr[5] = x42Var;
                                        v42 v42Var = s12Var.y4;
                                        if (v42Var != null) {
                                            x42Var.setDelegate(v42Var);
                                        } else {
                                            x42Var.setDelegate(new yz1(s12Var, b));
                                        }
                                    }
                                    s12Var.d1(s12Var.x1);
                                } else {
                                    c82 c82Var2 = new c82(6, s12Var, wueVar3, s12Var.getContext());
                                    s12Var.X0 = c82Var2;
                                    s12Var.d1(c82Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (s12Var.V2 || !s12Var.J()) {
                                if (s12Var.V2) {
                                    s12Var.f1(true, null);
                                } else {
                                    c82 c82Var3 = new c82(9, s12Var, wueVar3, s12Var.getContext());
                                    s12Var.X0 = c82Var3;
                                    s12Var.d1(c82Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (s12Var.B1 == null) {
                                n72 n72Var = new n72(s12Var, s12Var.a, s12Var.getContext());
                                s12Var.B1 = n72Var;
                                g12VarArr[7] = n72Var;
                                n72Var.setupBlurredSearchField(s12Var.N4);
                            }
                            s12Var.d1(s12Var.B1);
                        } else if (intValue == 12) {
                            if (s12Var.W2 || !s12Var.J()) {
                                if (s12Var.W2) {
                                    if (s12Var.w1 == null) {
                                        i72 i72Var = new i72(s12Var, s12Var.getContext(), true, wueVar3, null);
                                        s12Var.w1 = i72Var;
                                        g12VarArr[12] = i72Var;
                                        i72Var.setDelegate(new yz1(s12Var, (byte) 16));
                                    }
                                    s12Var.d1(s12Var.w1);
                                } else {
                                    c82 c82Var4 = new c82(9, s12Var, wueVar3, s12Var.getContext());
                                    s12Var.X0 = c82Var4;
                                    s12Var.d1(c82Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (s12Var.D1 == null) {
                                z32 z32Var = new z32(s12Var, s12Var.getContext(), wueVar3, true);
                                s12Var.D1 = z32Var;
                                g12VarArr[8] = z32Var;
                                z32Var.setDelegate(s12Var.h3);
                            }
                            s12Var.d1(s12Var.D1);
                        } else if (intValue == 14) {
                            if (s12Var.C1 == null) {
                                z32 z32Var2 = new z32(s12Var, s12Var.getContext(), wueVar3, false);
                                s12Var.C1 = z32Var2;
                                g12VarArr[9] = z32Var2;
                                z32Var2.setDelegate(s12Var.h3);
                            }
                            s12Var.d1(s12Var.C1);
                        } else if (intValue == 16) {
                            b82 b82Var = s12Var.E1;
                            if (b82Var == null) {
                                b82Var = new b82(s12Var.Q2, s12Var, wueVar3, s12Var.getContext());
                                s12Var.E1 = b82Var;
                                g12VarArr[10] = b82Var;
                            }
                            s12Var.d1(b82Var);
                        } else if (view.getTag() instanceof Integer) {
                            s12Var.g3.l1(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, s12Var.v0(), false, 0L);
                        }
                    } else if (view instanceof h12) {
                        h12 h12Var = (h12) view;
                        mkb mkbVar = h12Var.c;
                        if (mkbVar == null) {
                            s12Var.g3.V(h12Var.b);
                            s12Var.dismiss();
                        } else if (mkbVar.inactive) {
                            qqf.c(s12Var.getContext(), new mw1(s12Var, h12Var, (byte) 2), null);
                        } else {
                            s12Var.a1(mkbVar.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = pm.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        q02Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > q02Var.getMeasuredWidth()) {
                            q02Var.C0(i19 - q02Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                f32 f32Var = (f32) this.b;
                wue wueVar4 = (wue) this.c;
                z22 z22Var = f32Var.T;
                vb9 adapter = f32Var.O.getAdapter();
                b32 b32Var = f32Var.U;
                if (adapter == b32Var) {
                    O = b32Var.E(i);
                } else {
                    int S = z22Var.S(i);
                    int Q = z22Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = z22Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (f32Var.Q.isEmpty()) {
                        if (O instanceof rv2) {
                            rv2 rv2Var2 = (rv2) O;
                            s8d s8dVar = rv2Var2.m;
                            if (s8dVar != null) {
                                str3 = s8dVar.first_name;
                                str4 = s8dVar.last_name;
                            } else {
                                str3 = rv2Var2.i;
                                str4 = rv2Var2.j;
                            }
                            rv2Var = rv2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            s8d s8dVar2 = (s8d) O;
                            rv2 rv2Var3 = new rv2();
                            String str7 = s8dVar2.first_name;
                            rv2Var3.i = str7;
                            String str8 = s8dVar2.last_name;
                            rv2Var3.j = str8;
                            rv2Var3.e.add(s8dVar2.phone);
                            rv2Var3.m = s8dVar2;
                            rv2Var = rv2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        vc8 vc8Var = new vc8(f32Var.d.n1, rv2Var, null, null, null, null, str, str2, wueVar4);
                        vc8Var.D1 = new r22(f32Var);
                        vc8Var.show();
                        break;
                    } else {
                        f32Var.d0((e32) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((ce2) this.b).q0((Context) this.c, view, i);
                break;
            case 11:
                ee3 ee3Var = (ee3) this.b;
                e eVar3 = (e) this.c;
                ve2 ve2Var = (ve2) ee3Var.c.d.get(i);
                zue j2 = ve2Var.a.j(ee3Var.r);
                gwe gweVar = ve2Var.a.c;
                if (gweVar == null) {
                    str5 = null;
                } else {
                    str5 = gweVar.b;
                    if (str5 == null) {
                        str5 = gweVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    gwe gweVar2 = ve2Var.a.c;
                    if (gweVar2 != null && (str6 = gweVar2.b) == null) {
                        str6 = gweVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j2 == null) {
                            c1d c1dVar = ((d14) ve2Var.a.f.get(ee3Var.r)).b;
                            zue Q0 = ave.Q0(ave.p0(c1dVar.settings.get(((d14) ve2Var.a.f.get(ee3Var.r)).d)));
                            if (Q0 != null) {
                                yue yueVar = (yue) Q0.g0.get(c1dVar.id);
                                if (yueVar == null) {
                                    yueVar = Q0.d(c1dVar, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = yueVar.a;
                                Q0.u(i3);
                            }
                            j2 = Q0;
                        }
                        ave.K1(j2, false, i3, view);
                        ee3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ee3Var.c.d.size();
                            ue2Var = ee3Var.c;
                            if (i4 < size) {
                                ue2Var.E(ee3Var.h);
                                for (int i20 = 0; i20 < ee3Var.a.getChildCount(); i20++) {
                                    vxe vxeVar = (vxe) ee3Var.a.getChildAt(i20);
                                    if (vxeVar != view && (ocbVar = vxeVar.N) != null) {
                                        pm.r(ocbVar);
                                        vxeVar.N.run();
                                    }
                                }
                                ((vxe) view).e();
                                if (j2 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ee3Var.n == 1 || j2.o()) ? "lastDarkTheme" : "lastDayTheme", j2.k());
                                    edit.commit();
                                }
                                ave.M1(eVar3);
                                break;
                            } else {
                                ((ve2) ue2Var.d.get(i4)).d = i4 == ee3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((d14) ve2Var.a.f.get(ee3Var.r)).e;
                if (j2 == null) {
                }
                ave.K1(j2, false, i3, view);
                ee3Var.h = i;
                i4 = 0;
                while (true) {
                    size = ee3Var.c.d.size();
                    ue2Var = ee3Var.c;
                    if (i4 < size) {
                    }
                    ((ve2) ue2Var.d.get(i4)).d = i4 == ee3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((rw3) this.b).k0((Context) this.c, i);
                break;
            case 13:
                ((mg5) this.b).w0((Context) this.c, view, i);
                break;
            case 14:
                oz5 oz5Var = (oz5) this.b;
                iqb iqbVar = (iqb) this.c;
                pv pvVar = oz5Var.o1;
                ArrayList arrayList3 = oz5Var.r1;
                if (!oz5Var.z1 && arrayList3.get(i) != oz5Var.v1) {
                    oz5Var.v1 = (bnc) arrayList3.get(i);
                    boolean z4 = view instanceof tg5;
                    if (z4) {
                        ((tg5) view).c(true, true);
                    } else if (view instanceof eia) {
                        ((eia) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = pvVar.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt2 = pvVar.getChildAt(i21);
                        if (childAt2 != view) {
                            if (z4) {
                                ((tg5) childAt2).c(false, true);
                            } else if (view instanceof eia) {
                                ((eia) childAt2).b(false, true);
                            }
                        }
                    }
                    if (oz5Var.u1 != 0) {
                        oz5Var.B0(true, iqbVar);
                        break;
                    }
                }
                break;
            case 15:
                zn6 zn6Var = (zn6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = zn6Var.o0;
                if (i == zn6Var.U) {
                    s8d s8dVar3 = (s8d) hashMap.get(Long.valueOf(zn6Var.e.admin_id));
                    if (s8dVar3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", s8dVar3.id);
                        gg7.w1(zhf.w0).n4(s8dVar3, false, false);
                        zn6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == zn6Var.y) {
                    i96 i96Var = new i96(0, zn6Var.n);
                    i96Var.W = zn6Var.w0;
                    zn6Var.presentFragment(i96Var);
                    break;
                } else {
                    int i22 = zn6Var.H;
                    if (i < i22 || i >= zn6Var.I) {
                        int i23 = zn6Var.L;
                        if (i < i23 || i >= zn6Var.M) {
                            if (i == zn6Var.R) {
                                if (!zn6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zn6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = rf6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = rf6.M0(2131751499, null);
                                    alertDialog$Builder2.j(rf6.M0(2131751521, null), new sn6(zn6Var));
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    zn6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i24 = zn6Var.Y;
                                if (i >= i24 && i < zn6Var.Z) {
                                    kqb kqbVar = (kqb) zn6Var.q0.get(i - i24);
                                    if (hashMap.containsKey(Long.valueOf(kqbVar.admin_id))) {
                                        zn6Var.getMessagesController().n4((s8d) hashMap.get(Long.valueOf(kqbVar.admin_id)), false, false);
                                    }
                                    zn6 zn6Var2 = new zn6(zn6Var.n, kqbVar.invites_count, kqbVar.admin_id);
                                    zn6Var2.t0(zn6Var.d, null);
                                    zn6Var.presentFragment(zn6Var2);
                                    break;
                                }
                            }
                        } else {
                            qw5 qw5Var = new qw5(context2, (kxb) zn6Var.n0.get(i - i23), zn6Var.d, hashMap, zn6Var, zn6Var.n, false, zn6Var.h);
                            zn6Var.p0 = qw5Var;
                            qw5Var.show();
                            break;
                        }
                    } else {
                        qw5 qw5Var2 = new qw5(context2, (kxb) zn6Var.m0.get(i - i22), zn6Var.d, hashMap, zn6Var, zn6Var.n, false, zn6Var.h);
                        zn6Var.p0 = qw5Var2;
                        qw5Var2.d2 = zn6Var.t0;
                        qw5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((ov7) this.b).l0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                z99 z99Var = (z99) this.b;
                iqb iqbVar2 = (iqb) this.c;
                ArrayList arrayList4 = z99Var.R1;
                if (view instanceof b7a) {
                    b7a b7aVar = (b7a) view;
                    if (b7aVar.getBoost().cooldown_until_date > 0) {
                        new j41(z99Var.c, z99Var.K0).G(R.raw.chats_infotip, 5, pm.X2(rf6.G(fp0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(b7aVar.getBoost())) {
                            arrayList4.remove(b7aVar.getBoost());
                        } else {
                            arrayList4.add(b7aVar.getBoost());
                        }
                        b7aVar.c(arrayList4.contains(b7aVar.getBoost()), true);
                        z99Var.U0(true);
                        z99Var.V1.a(iqbVar2, arrayList4);
                        break;
                    }
                }
                break;
            case 21:
                c(i, view);
                break;
            case 22:
                d(i, view);
                break;
            case 23:
                e(i, view);
                break;
            case 24:
                g(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).i0((Context) this.c, view, i);
                break;
        }
    }
}
