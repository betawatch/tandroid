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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements o79 {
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
        b37 b37Var = (b37) this.b;
        z27 z27Var = (z27) this.c;
        if (i == 0) {
            b37Var.getClass();
            return;
        }
        u27 adapter = b37Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = b37Var.getAdapter().J(i2);
            int i3 = b37Var.getAdapter().b0;
            int i4 = b37Var.getAdapter().c0;
            if (b37Var.getAdapter().J != null && i2 == 1) {
                jlb jlbVar = b37Var.getAdapter().p0;
                if (jlbVar == null && b37Var.getAdapter().K0 != null) {
                    jlbVar = b37Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(b37Var.getAdapter().J);
                if (jlbVar != null) {
                    str = "@" + lc2.K(false, jlbVar);
                } else {
                    str = "";
                }
                z27Var.Z(i3, i4, b50.k(sb, str, " "), false);
                return;
            }
            if (b37Var.getAdapter().J != null && i2 == 0) {
                z27Var.Z(i3, i4, b50.k(new StringBuilder(), b37Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof rsb) {
                if (view instanceof m0b) {
                    ((m0b) view).getSendAnimationData();
                }
                rsb rsbVar = (rsb) J;
                z27Var.A(rsbVar, n57.V(rsbVar), b37Var.getAdapter().L(i2));
            } else if (J instanceof jlb) {
                String K = lc2.K(false, (jlb) J);
                if (K != null) {
                    z27Var.Z(i3, i4, tm6.p("@", K, " "), false);
                }
            } else if (J instanceof w8d) {
                w8d w8dVar = (w8d) J;
                if (hif.p(w8dVar) != null) {
                    z27Var.Z(i3, i4, "@" + hif.p(w8dVar) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(vd4.r(hif.k(w8dVar, false), " "));
                    spannableString.setSpan(new gff(String.valueOf(w8dVar.id), 3, null), 0, spannableString.length(), 33);
                    z27Var.Z(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                z27Var.Z(i3, i4, J + " ", false);
            } else if (J instanceof qt6) {
                String str2 = ((qt6) J).a;
                z27Var.c0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        z27Var.Z(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = z27Var.D();
                        } catch (Exception e) {
                            xc4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        dsb e2 = en.e(yhf.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(n57.V(e2));
                        spannableString2.setSpan(e2 != null ? new pn(e2, fontMetricsInt) : new pn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        z27Var.Z(i3, i4, spannableString2, false);
                        b37Var.o(false);
                    }
                }
                z27Var.Z(i3, i4, str2, true);
                b37Var.o(false);
            }
            if (J instanceof ghb) {
                ghb ghbVar = (ghb) J;
                if ((!ghbVar.type.equals("photo") || (ghbVar.photo == null && ghbVar.content == null)) && ((!ghbVar.type.equals("gif") || (ghbVar.document == null && ghbVar.content == null)) && (!ghbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || ghbVar.document == null))) {
                    z27Var.V(ghbVar, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(b37Var.getAdapter().V);
                b37Var.U = arrayList;
                PhotoViewer.s0().U1(null, b37Var.h, b37Var.a);
                PhotoViewer.s0().p1(arrayList, b37Var.getAdapter().M(i2), 3, false, b37Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        el8 el8Var = (el8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = el8Var.t1;
        al8 al8Var = el8Var.l1;
        if (pm.G1(context)) {
            ArrayList arrayList = el8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof wre) {
                    int S = al8Var.S(i) - 1;
                    int Q = al8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    dl8 dl8Var = (dl8) el8Var.v1.get(S);
                    if (Q != dl8Var.b() || hashSet.contains(dl8Var)) {
                        return;
                    }
                    if (dl8Var.e && dl8Var.f < dl8Var.b.size()) {
                        int min = Math.min(dl8Var.f + 50, dl8Var.b.size());
                        dl8Var.f = min;
                        if (min == dl8Var.b.size()) {
                            dl8Var.e = false;
                        }
                        el8Var.z0(null);
                        al8Var.X(true);
                        return;
                    }
                    hashSet.add(dl8Var);
                    pbe pbeVar = new pbe();
                    pbeVar.peer = el8Var.s1;
                    pbeVar.id = el8Var.q1.j1();
                    pbeVar.limit = 50;
                    pbeVar.option = dl8Var.d;
                    pbeVar.offset = dl8Var.c;
                    ConnectionsManager.getInstance(el8Var.a).sendRequest(pbeVar, new c87(el8Var, dl8Var, (byte) 11));
                    return;
                }
                if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h == null && pollVotesAlert$UserCell.n == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    w8d w8dVar = pollVotesAlert$UserCell.h;
                    if (w8dVar != null) {
                        bundle.putLong("user_id", w8dVar.id);
                    } else {
                        bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                    }
                    el8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof ku1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                w8d l = ((ku1) T).l();
                                el8Var.k1.getChildAt(0);
                                if (l != null && l.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                jlb jlbVar = ((ku1) T).e;
                                if (jlbVar != null && jlbVar.id == pollVotesAlert$UserCell.n.id) {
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
        a9c a9cVar;
        w0d w0dVar;
        i0d i0dVar;
        i3a i3aVar = (i3a) this.b;
        v9b v9bVar = (v9b) this.c;
        e eVar = v9bVar.f;
        st stVar = i3aVar.x;
        t2a t2aVar = i3aVar.r;
        if (i < 0 || i >= ((ArrayList) stVar.d).size()) {
            return;
        }
        c3a c3aVar = (c3a) ((ArrayList) stVar.d).get(i);
        x0d x0dVar = c3aVar.b;
        t0d t0dVar = c3aVar.c;
        if (x0dVar instanceof y0d) {
            v9bVar.L(ProfileActivity.m3(x0dVar.user_id));
            return;
        }
        if (x0dVar instanceof a1d) {
            eVar.createOverlayStoryViewer().J(i3aVar.getContext(), ((a1d) c3aVar.b).story, w3b.a(t2aVar));
            return;
        }
        if (t0dVar instanceof u0d) {
            v9bVar.L(ProfileActivity.m3(pth.n(t0dVar.peer_id)));
            return;
        }
        if (!(t0dVar instanceof w0d)) {
            if (t0dVar instanceof v0d) {
                a9cVar = t0dVar.message;
            } else if (!(x0dVar instanceof z0d)) {
                return;
            } else {
                a9cVar = x0dVar.message;
            }
            Bundle bundle = new Bundle();
            long n = pth.n(a9cVar.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", a9cVar.id);
            v9bVar.L(new ku1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        h3a h3aVar = i3aVar.I;
        int i2 = 0;
        int i3 = -1;
        if (h3aVar != null) {
            int size = h3aVar.i.size();
            while (i2 < i3aVar.I.i.size()) {
                t0d t0dVar2 = (t0d) i3aVar.I.i.get(i2);
                if ((t0dVar2 instanceof w0d) && (i0dVar = (w0dVar = (w0d) t0dVar2).story) != null) {
                    i0dVar.dialogId = pth.n(w0dVar.peer_id);
                    if (t0dVar2 == t0dVar) {
                        i3 = arrayList.size();
                    }
                    arrayList.add(i0dVar);
                }
                i2++;
            }
            i2 = size;
        }
        if (i3 < 0 || arrayList.size() <= 1) {
            i3aVar.K = null;
            eVar.createOverlayStoryViewer().J(i3aVar.getContext(), ((w0d) t0dVar).story, w3b.a(t2aVar));
            return;
        }
        i3aVar.K = new i3b(i3aVar.w, arrayList);
        i3aVar.L = i2;
        h3a h3aVar2 = i3aVar.I;
        v9b createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = i3aVar.getContext();
        i3b i3bVar = i3aVar.K;
        w3b a = w3b.a(t2aVar);
        a.e = new mr9(h3aVar2, (byte) 7);
        createOverlayStoryViewer.G(context, i3, i3bVar, a);
    }

    private final void d(int i, View view) {
        d7f d7fVar = (d7f) this.b;
        wp1 wp1Var = (wp1) this.c;
        EditText editText = d7fVar.w;
        long a = ((z6f) ((ArrayList) d7fVar.s.d).get(i)).a();
        ku1 ku1Var = wp1Var.b;
        if (ku1Var.n8()) {
            ku1Var.Ja(a);
        } else {
            c8f c8fVar = ku1Var.k2;
            if (c8fVar != null) {
                c8fVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        d7fVar.d();
    }

    private final void e(int i, View view) {
        abf abfVar = (abf) this.b;
        ave aveVar = (ave) this.c;
        zef G = abfVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = abfVar.W1;
                if (charSequence == null || abfVar.V1) {
                    return;
                }
                pm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (yhf.h(abfVar.a).p()) {
                    rd7.w1(abfVar.a).o4.U(0L, !r4.F(0L));
                    abfVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new gn8(13, aveVar, abfVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        zif zifVar = (zif) this.b;
        yif yifVar = (yif) this.c;
        zef G = zifVar.S1.G(i - 1);
        if (G == null || !G.J(xif.class) || G.e) {
            return;
        }
        boolean z = yifVar.p;
        String str2 = yifVar.d;
        int i2 = yifVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        byte b = 3;
        if (obj == null) {
            if (!c.F(i2).R()) {
                ajf.j(yifVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (yifVar.p) {
                return;
            }
            yifVar.p = true;
            s6e s6eVar = new s6e();
            s6eVar.username = str2;
            Pattern pattern = ajf.a;
            bf bfVar = new bf(3, yifVar.f, yifVar.a);
            bfVar.setOnCancelListener(new ju0(yifVar, ConnectionsManager.getInstance(i2).sendRequest(s6eVar, new fja(yifVar, bfVar, (byte) 27), 1024), (byte) 10));
            bfVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        rd7 w1 = rd7.w1(i2);
        long j = yifVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = b50.i("@", str2);
        if (b2 != null || yifVar.e.is_assigned_to_my_wallet) {
            String M0 = md6.M0(2131750399, null);
            a0 = md6.a0(null, null, 2131750400, i3, ajf.h(i2, b2), ajf.h(i2, tLObject));
            str = M0;
        } else {
            str = md6.M0(2131750430, null);
            a0 = md6.a0(null, null, 2131750431, i3, ajf.h(i2, tLObject));
        }
        ajf.b(yifVar, tLObject, str, a0, new mif(yifVar, tLObject, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f9  */
    @Override // o79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        yg2 yg2Var;
        zef G;
        int i2;
        Object O;
        tu2 tu2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        zd2 zd2Var;
        x7b x7bVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                ave aveVar = (ave) this.c;
                zef G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, r0Var.getContext());
                    alertDialog$Builder.a.V = md6.M0(2131754995, null);
                    alertDialog$Builder.a.X = md6.M0(2131754994, null);
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    alertDialog$Builder.j(md6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                op0 op0Var = (op0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = op0Var.X1;
                if (view instanceof ieb) {
                    ieb iebVar = (ieb) view;
                    int type = iebVar.getType();
                    boolean z = iebVar.e.h;
                    boolean z2 = !z;
                    iebVar.setChecked(z2);
                    int i5 = ieb.P;
                    if (type == 0) {
                        op0Var.r2 = z2;
                        op0Var.b1(false, false);
                    } else if (type == 1) {
                        iebVar.setDivider(z2);
                        op0Var.q2 = z2;
                        op0Var.b1(false, false);
                        bo0 bo0Var = op0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < bo0Var.e.size()) {
                                ao0 ao0Var = (ao0) bo0Var.e.get(i6);
                                if (ao0Var.a == 15) {
                                    byte b2 = ao0Var.l;
                                    int i7 = ieb.P;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            bo0Var.s(i8);
                                        } else {
                                            bo0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        op0Var.a2.G();
                        boolean z3 = op0Var.q2;
                        fp0 fp0Var = op0Var.s2;
                        if (z3) {
                            pm.r(fp0Var);
                        } else {
                            pm.i3(fp0Var, 250L);
                        }
                    }
                }
                if (view instanceof zg0) {
                    if (view instanceof dp0) {
                        int selectedType = ((dp0) view).getSelectedType();
                        int i9 = dp0.w;
                        if (selectedType == 2) {
                            if (op0Var.b2 == selectedType) {
                                yg2 yg2Var2 = op0Var.l2;
                                if (yg2Var2 != null) {
                                    ((e2a) yg2Var2.b).Y0(1, arrayList);
                                    ((ro0) yg2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                yg2 yg2Var3 = op0Var.l2;
                                if (yg2Var3 != null) {
                                    ((e2a) yg2Var3.b).Y0(1, arrayList);
                                    ((ro0) yg2Var3.c).k1.E(1);
                                }
                            } else {
                                op0Var.c2 = selectedType;
                                op0Var.b1(true, true);
                                op0Var.a1(true);
                                op0Var.S0();
                            }
                        }
                        op0Var.b2 = selectedType;
                        op0Var.b1(true, true);
                        op0Var.a1(true);
                        op0Var.S0();
                    } else {
                        zg0 zg0Var = (zg0) view;
                        a89 a89Var = op0Var.m1;
                        if (zg0Var.b()) {
                            for (int i10 = 0; i10 < a89Var.getChildCount(); i10++) {
                                View childAt = a89Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(zg0Var)) {
                                    ((zg0) childAt).c(childAt == zg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof x18) {
                    int selectedType2 = ((x18) view).getSelectedType();
                    if (op0Var.d2 == selectedType2 && (yg2Var = op0Var.l2) != null) {
                        ((e2a) yg2Var.b).Y0(3, op0Var.Y1);
                        ((ro0) yg2Var.c).k1.E(1);
                    }
                    op0Var.d2 = selectedType2;
                    op0Var.b1(false, false);
                    break;
                } else if (view instanceof ss3) {
                    op0Var.f2 = ((zoc) ((ss3) view).getGifCode()).months;
                    op0Var.b1(false, false);
                    op0Var.a2.G();
                    break;
                } else if (view instanceof m83) {
                    Context context = eVar.getContext();
                    long j = op0Var.g2;
                    gp0 gp0Var = new gp0(op0Var);
                    ave aveVar2 = op0Var.K0;
                    pk pkVar = new pk(aveVar2);
                    int i11 = pkVar.b;
                    t25 t25Var = new t25(context, aveVar2);
                    ((ny0) t25Var.a).x0 = false;
                    gt7 gt7Var = new gt7(context, aveVar2);
                    int i12 = pkVar.a;
                    gt7Var.setTextColor(i12);
                    gt7Var.setTextOffset(pm.M(10.0f));
                    gt7Var.setItemCount(5);
                    mo0 mo0Var = new mo0(context, aveVar2);
                    mo0Var.setWrapSelectorWheel(true);
                    mo0Var.setAllItemsCount(24);
                    mo0Var.setItemCount(5);
                    mo0Var.setTextColor(i12);
                    mo0Var.setTextOffset(-pm.M(10.0f));
                    mo0Var.setTag("HOUR");
                    no0 no0Var = new no0(context, aveVar2);
                    no0Var.setWrapSelectorWheel(true);
                    no0Var.setAllItemsCount(60);
                    no0Var.setItemCount(5);
                    no0Var.setTextColor(i12);
                    no0Var.setTextOffset(-pm.M(34.0f));
                    wj wjVar = new wj(context, pkVar, gt7Var, mo0Var, no0Var);
                    wjVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    wjVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(md6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    sr2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    wjVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 16);
                    long f = rd7.w1(yhf.w0).r4.Q0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                    gt7Var.setMinValue(0);
                    gt7Var.setMaxValue(i14 - 1);
                    gt7Var.setWrapSelectorWheel(false);
                    gt7Var.setTag("DAY");
                    gt7Var.setFormatter(new go0(currentTimeMillis, calendar, i13, (byte) 0));
                    ho0 ho0Var = new ho0(wjVar, mo0Var, no0Var, i15, i16, gt7Var);
                    gt7Var.setOnValueChangedListener(ho0Var);
                    mo0Var.setMinValue(0);
                    mo0Var.setMaxValue(23);
                    linearLayout.addView(mo0Var, f2i.l(0.2f, 0, jq7.s4));
                    mo0Var.setFormatter(new gn0(c == true ? 1 : 0));
                    mo0Var.setOnValueChangedListener(ho0Var);
                    no0Var.setMinValue(0);
                    no0Var.setMaxValue(11);
                    no0Var.setValue(0);
                    no0Var.setFormatter(new gn0((byte) 2));
                    linearLayout.addView(no0Var, f2i.l(0.3f, 0, jq7.s4));
                    no0Var.setOnValueChangedListener(ho0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        no0Var.setValue(calendar.get(12) / 5);
                        mo0Var.setValue(calendar.get(11));
                        gt7Var.setValue(timeInMillis);
                        gt7Var.getValue();
                        ho0Var.f(gt7Var, gt7Var.getValue());
                        mo0Var.getValue();
                        ho0Var.f(mo0Var, mo0Var.getValue());
                    }
                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(pkVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(pm.o());
                    acVar.setBackground(wue.e(pkVar.h, 8.0f));
                    acVar.setText(md6.M0(2131753498, "BoostingConfirm"));
                    wjVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new sh(calendar, gt7Var, mo0Var, no0Var, gp0Var, t25Var));
                    ny0 ny0Var = (ny0) t25Var.a;
                    ny0Var.Q = wjVar;
                    ny0Var.show();
                    ny0Var.p0(i11);
                    ny0Var.E(i11);
                    pm.q3(ny0Var, im2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    yg2 yg2Var4 = op0Var.l2;
                    if (yg2Var4 != null) {
                        ((e2a) yg2Var4.b).Y0(2, op0Var.W1);
                        ((ro0) yg2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof fta) {
                    eyc option = ((fta) view).getOption();
                    if (option != null) {
                        op0Var.j2 = option.stars;
                        op0Var.b1(true, true);
                        op0Var.a1(true);
                        op0Var.S0();
                        break;
                    }
                } else if (view instanceof xwa) {
                    op0Var.e2 = true;
                    op0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((wp0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                qs0 qs0Var = (qs0) this.b;
                fe2 fe2Var = (fe2) this.c;
                jgf jgfVar = qs0Var.T1;
                if (jgfVar != null && (G = jgfVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof ybf) {
                        fe2Var.a(((ybf) obj).a);
                        qs0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((gh1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((mi1) this.b).e1((nlb) this.c, view, i);
                break;
            case 6:
                xc xcVar = (xc) this.b;
                ei1 ei1Var = (ei1) this.c;
                mi1 mi1Var = (mi1) xcVar.d;
                int i17 = ei1Var.d;
                tve tveVar = ei1Var.b;
                vz0 vz0Var = rd7.w1(i17).K3;
                if (vz0Var != null) {
                    ArrayList arrayList2 = (ArrayList) vz0Var.d;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((hd7) arrayList2.get(i)).c;
                        mi1Var.f = i2;
                        mi1Var.m1(true);
                        mi1Var.p1(true);
                        mi1Var.q1();
                        if (view.getLeft() >= pm.M(24.0f) + tveVar.getPaddingLeft()) {
                            tveVar.C0(-((pm.M(48.0f) + tveVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (tveVar.getMeasuredWidth() - tveVar.getPaddingRight()) - pm.M(24.0f)) {
                            tveVar.C0(s98.e(48.0f, tveVar.getMeasuredWidth() - tveVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                mi1Var.f = i2;
                mi1Var.m1(true);
                mi1Var.p1(true);
                mi1Var.q1();
                if (view.getLeft() >= pm.M(24.0f) + tveVar.getPaddingLeft()) {
                }
                break;
            case 7:
                ku1 ku1Var = (ku1) this.b;
                TLObject tLObject = (TLObject) ((s67) this.c).c.get(i);
                if (tLObject != null) {
                    ku1Var.T5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof w8d) {
                        bundle.putLong("user_id", ((w8d) tLObject).id);
                    } else if (tLObject instanceof jlb) {
                        bundle.putLong("chat_id", ((jlb) tLObject).id);
                    }
                    ku1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                f12 f12Var = (f12) this.b;
                ave aveVar3 = (ave) this.c;
                d02 d02Var = f12Var.F2;
                t02[] t02VarArr = f12Var.I1;
                e eVar2 = f12Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof v02) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (f12Var.S2 || f12Var.T2 || !f12Var.J()) {
                                if (!f12Var.S2 && !f12Var.T2) {
                                    l72 l72Var = new l72(1, f12Var, aveVar3, f12Var.getContext());
                                    f12Var.X0 = l72Var;
                                    f12Var.d1(l72Var);
                                }
                                f12Var.d1(f12Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (f12Var.F1 == null && (eVar2 instanceof ku1)) {
                                w8d l = ((ku1) eVar2).l();
                                if (f12.z0(l)) {
                                    w32 w32Var = new w32(f12Var, f12Var.getContext(), f12Var.Q2, l, aveVar3);
                                    f12Var.F1 = w32Var;
                                    t02VarArr[11] = w32Var;
                                }
                            }
                            t02 t02Var = f12Var.F1;
                            if (t02Var != null) {
                                f12Var.d1(t02Var);
                            }
                        } else if (intValue == 3) {
                            if (f12Var.U2 || !f12Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pm.X(f12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                f12Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (f12Var.R2 || !f12Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pm.X(f12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                f12Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (f12Var.X2 || !f12Var.J()) {
                                if (f12Var.X2 && f12Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    pm.X(f12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    f12Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((f12Var.X2 || !f12Var.J()) && pm.L1(eVar2)) {
                                if (f12Var.X2) {
                                    if (f12Var.x1 == null) {
                                        k42 k42Var = new k42(f12Var, f12Var.getContext(), aveVar3, (f12Var.L0 || f12Var.Y2) ? false : true);
                                        f12Var.x1 = k42Var;
                                        t02VarArr[5] = k42Var;
                                        i42 i42Var = f12Var.y4;
                                        if (i42Var != null) {
                                            k42Var.setDelegate(i42Var);
                                        } else {
                                            k42Var.setDelegate(new lz1(f12Var, b));
                                        }
                                    }
                                    f12Var.d1(f12Var.x1);
                                } else {
                                    l72 l72Var2 = new l72(6, f12Var, aveVar3, f12Var.getContext());
                                    f12Var.X0 = l72Var2;
                                    f12Var.d1(l72Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (f12Var.V2 || !f12Var.J()) {
                                if (f12Var.V2) {
                                    f12Var.f1(true, null);
                                } else {
                                    l72 l72Var3 = new l72(9, f12Var, aveVar3, f12Var.getContext());
                                    f12Var.X0 = l72Var3;
                                    f12Var.d1(l72Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (f12Var.B1 == null) {
                                x62 x62Var = new x62(f12Var, f12Var.a, f12Var.getContext());
                                f12Var.B1 = x62Var;
                                t02VarArr[7] = x62Var;
                                x62Var.setupBlurredSearchField(f12Var.N4);
                            }
                            f12Var.d1(f12Var.B1);
                        } else if (intValue == 12) {
                            if (f12Var.W2 || !f12Var.J()) {
                                if (f12Var.W2) {
                                    if (f12Var.w1 == null) {
                                        s62 s62Var = new s62(f12Var, f12Var.getContext(), true, aveVar3, null);
                                        f12Var.w1 = s62Var;
                                        t02VarArr[12] = s62Var;
                                        s62Var.setDelegate(new lz1(f12Var, (byte) 16));
                                    }
                                    f12Var.d1(f12Var.w1);
                                } else {
                                    l72 l72Var4 = new l72(9, f12Var, aveVar3, f12Var.getContext());
                                    f12Var.X0 = l72Var4;
                                    f12Var.d1(l72Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (f12Var.D1 == null) {
                                m32 m32Var = new m32(f12Var, f12Var.getContext(), aveVar3, true);
                                f12Var.D1 = m32Var;
                                t02VarArr[8] = m32Var;
                                m32Var.setDelegate(f12Var.h3);
                            }
                            f12Var.d1(f12Var.D1);
                        } else if (intValue == 14) {
                            if (f12Var.C1 == null) {
                                m32 m32Var2 = new m32(f12Var, f12Var.getContext(), aveVar3, false);
                                f12Var.C1 = m32Var2;
                                t02VarArr[9] = m32Var2;
                                m32Var2.setDelegate(f12Var.h3);
                            }
                            f12Var.d1(f12Var.C1);
                        } else if (intValue == 16) {
                            k72 k72Var = f12Var.E1;
                            if (k72Var == null) {
                                k72Var = new k72(f12Var.Q2, f12Var, aveVar3, f12Var.getContext());
                                f12Var.E1 = k72Var;
                                t02VarArr[10] = k72Var;
                            }
                            f12Var.d1(k72Var);
                        } else if (view.getTag() instanceof Integer) {
                            f12Var.g3.T1(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, f12Var.w0(), false, 0L);
                        }
                    } else if (view instanceof u02) {
                        u02 u02Var = (u02) view;
                        efb efbVar = u02Var.c;
                        if (efbVar == null) {
                            f12Var.g3.q0(u02Var.b);
                            f12Var.dismiss();
                        } else if (efbVar.inactive) {
                            mlf.f(f12Var.getContext(), new aw1(f12Var, u02Var, (byte) 2), null);
                        } else {
                            f12Var.a1(efbVar.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = pm.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        d02Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > d02Var.getMeasuredWidth()) {
                            d02Var.C0(i19 - d02Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                s22 s22Var = (s22) this.b;
                ave aveVar4 = (ave) this.c;
                m22 m22Var = s22Var.T;
                d89 adapter = s22Var.O.getAdapter();
                o22 o22Var = s22Var.U;
                if (adapter == o22Var) {
                    O = o22Var.E(i);
                } else {
                    int S = m22Var.S(i);
                    int Q = m22Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = m22Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (s22Var.Q.isEmpty()) {
                        if (O instanceof tu2) {
                            tu2 tu2Var2 = (tu2) O;
                            w8d w8dVar = tu2Var2.m;
                            if (w8dVar != null) {
                                str3 = w8dVar.first_name;
                                str4 = w8dVar.last_name;
                            } else {
                                str3 = tu2Var2.i;
                                str4 = tu2Var2.j;
                            }
                            tu2Var = tu2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            w8d w8dVar2 = (w8d) O;
                            tu2 tu2Var3 = new tu2();
                            String str7 = w8dVar2.first_name;
                            tu2Var3.i = str7;
                            String str8 = w8dVar2.last_name;
                            tu2Var3.j = str8;
                            tu2Var3.e.add(w8dVar2.phone);
                            tu2Var3.m = w8dVar2;
                            tu2Var = tu2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        ea8 ea8Var = new ea8(s22Var.d.n1, tu2Var, null, null, null, null, str, str2, aveVar4);
                        ea8Var.D1 = new e22(s22Var);
                        ea8Var.show();
                        break;
                    } else {
                        s22Var.d0((r22) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((hd2) this.b).r0((Context) this.c, view, i);
                break;
            case 11:
                ad3 ad3Var = (ad3) this.b;
                e eVar3 = (e) this.c;
                ae2 ae2Var = (ae2) ad3Var.c.d.get(i);
                dve j2 = ae2Var.a.j(ad3Var.r);
                kwe kweVar = ae2Var.a.c;
                if (kweVar == null) {
                    str5 = null;
                } else {
                    str5 = kweVar.b;
                    if (str5 == null) {
                        str5 = kweVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    kwe kweVar2 = ae2Var.a.c;
                    if (kweVar2 != null && (str6 = kweVar2.b) == null) {
                        str6 = kweVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j2 == null) {
                            i1d i1dVar = ((nz3) ae2Var.a.f.get(ad3Var.r)).b;
                            dve Q0 = eve.Q0(eve.p0(i1dVar.settings.get(((nz3) ae2Var.a.f.get(ad3Var.r)).d)));
                            if (Q0 != null) {
                                cve cveVar = (cve) Q0.g0.get(i1dVar.id);
                                if (cveVar == null) {
                                    cveVar = Q0.d(i1dVar, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = cveVar.a;
                                Q0.u(i3);
                            }
                            j2 = Q0;
                        }
                        eve.K1(j2, false, i3, view);
                        ad3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ad3Var.c.d.size();
                            zd2Var = ad3Var.c;
                            if (i4 < size) {
                                zd2Var.E(ad3Var.h);
                                for (int i20 = 0; i20 < ad3Var.a.getChildCount(); i20++) {
                                    zxe zxeVar = (zxe) ad3Var.a.getChildAt(i20);
                                    if (zxeVar != view && (x7bVar = zxeVar.N) != null) {
                                        pm.r(x7bVar);
                                        zxeVar.N.run();
                                    }
                                }
                                ((zxe) view).e();
                                if (j2 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ad3Var.n == 1 || j2.o()) ? "lastDarkTheme" : "lastDayTheme", j2.k());
                                    edit.commit();
                                }
                                eve.M1(eVar3);
                                break;
                            } else {
                                ((ae2) zd2Var.d.get(i4)).d = i4 == ad3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((nz3) ae2Var.a.f.get(ad3Var.r)).e;
                if (j2 == null) {
                }
                eve.K1(j2, false, i3, view);
                ad3Var.h = i;
                i4 = 0;
                while (true) {
                    size = ad3Var.c.d.size();
                    zd2Var = ad3Var.c;
                    if (i4 < size) {
                    }
                    ((ae2) zd2Var.d.get(i4)).d = i4 == ad3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((gv3) this.b).j0((Context) this.c, i);
                break;
            case 13:
                ((qe5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                mx5 mx5Var = (mx5) this.b;
                jlb jlbVar = (jlb) this.c;
                pv pvVar = mx5Var.o1;
                ArrayList arrayList3 = mx5Var.r1;
                if (!mx5Var.z1 && arrayList3.get(i) != mx5Var.v1) {
                    mx5Var.v1 = (ylc) arrayList3.get(i);
                    boolean z4 = view instanceof xe5;
                    if (z4) {
                        ((xe5) view).c(true, true);
                    } else if (view instanceof oda) {
                        ((oda) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = pvVar.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt2 = pvVar.getChildAt(i21);
                        if (childAt2 != view) {
                            if (z4) {
                                ((xe5) childAt2).c(false, true);
                            } else if (view instanceof oda) {
                                ((oda) childAt2).b(false, true);
                            }
                        }
                    }
                    if (mx5Var.u1 != 0) {
                        mx5Var.C0(true, jlbVar);
                        break;
                    }
                }
                break;
            case 15:
                ul6 ul6Var = (ul6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = ul6Var.o0;
                if (i == ul6Var.U) {
                    w8d w8dVar3 = (w8d) hashMap.get(Long.valueOf(ul6Var.e.admin_id));
                    if (w8dVar3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", w8dVar3.id);
                        rd7.w1(yhf.w0).n4(w8dVar3, false, false);
                        ul6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == ul6Var.y) {
                    f76 f76Var = new f76(0, ul6Var.n);
                    f76Var.W = ul6Var.w0;
                    ul6Var.presentFragment(f76Var);
                    break;
                } else {
                    int i22 = ul6Var.H;
                    if (i < i22 || i >= ul6Var.I) {
                        int i23 = ul6Var.L;
                        if (i < i23 || i >= ul6Var.M) {
                            if (i == ul6Var.R) {
                                if (!ul6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ul6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = md6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = md6.M0(2131751499, null);
                                    alertDialog$Builder2.j(md6.M0(2131751521, null), new nl6(ul6Var));
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    ul6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i24 = ul6Var.Y;
                                if (i >= i24 && i < ul6Var.Z) {
                                    llb llbVar = (llb) ul6Var.q0.get(i - i24);
                                    if (hashMap.containsKey(Long.valueOf(llbVar.admin_id))) {
                                        ul6Var.getMessagesController().n4((w8d) hashMap.get(Long.valueOf(llbVar.admin_id)), false, false);
                                    }
                                    ul6 ul6Var2 = new ul6(ul6Var.n, llbVar.invites_count, llbVar.admin_id);
                                    ul6Var2.u0(ul6Var.d, null);
                                    ul6Var.presentFragment(ul6Var2);
                                    break;
                                }
                            }
                        } else {
                            ou5 ou5Var = new ou5(context2, (cvb) ul6Var.n0.get(i - i23), ul6Var.d, hashMap, ul6Var, ul6Var.n, false, ul6Var.h);
                            ul6Var.p0 = ou5Var;
                            ou5Var.show();
                            break;
                        }
                    } else {
                        ou5 ou5Var2 = new ou5(context2, (cvb) ul6Var.m0.get(i - i22), ul6Var.d, hashMap, ul6Var, ul6Var.n, false, ul6Var.h);
                        ul6Var.p0 = ou5Var2;
                        ou5Var2.d2 = ul6Var.t0;
                        ou5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((zs7) this.b).k0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                j69 j69Var = (j69) this.b;
                jlb jlbVar2 = (jlb) this.c;
                ArrayList arrayList4 = j69Var.R1;
                if (view instanceof p2a) {
                    p2a p2aVar = (p2a) view;
                    if (p2aVar.getBoost().cooldown_until_date > 0) {
                        new d41(j69Var.c, j69Var.K0).G(R.raw.chats_infotip, 5, pm.X2(md6.G(cp0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(p2aVar.getBoost())) {
                            arrayList4.remove(p2aVar.getBoost());
                        } else {
                            arrayList4.add(p2aVar.getBoost());
                        }
                        p2aVar.c(arrayList4.contains(p2aVar.getBoost()), true);
                        j69Var.U0(true);
                        j69Var.V1.a(jlbVar2, arrayList4);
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
                ((UsersSelectActivity) this.b).h0((Context) this.c, view, i);
                break;
        }
    }
}
