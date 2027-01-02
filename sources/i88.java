// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i88 implements z02, c99, vb8, hmf, b31, rm0, zo5, qpf, sf9, mi9, jg9, cda, vu7, iof, iv9, cea, ky9, ub6 {
    public final /* synthetic */ byte a;
    public Object b;

    public i88(Context context) {
        boolean isEmpty;
        this.a = (byte) 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                U();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    public static int V(r1c r1cVar, c1c c1cVar) {
        if (r1cVar.attached_media == c1cVar) {
            return -2;
        }
        if (r1cVar.solution_media == c1cVar) {
            return -3;
        }
        int size = r1cVar.poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (r1cVar.poll.answers.get(i).input_media == c1cVar) {
                return i;
            }
        }
        return -1;
    }

    public static String Z(int i, a9c a9cVar) {
        SparseArray<String> sparseArray;
        if (a9cVar == null || (sparseArray = a9cVar.pollMediaAttachPaths) == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    public static c1c a0(r1c r1cVar) {
        c1c c1cVar = r1cVar.attached_media;
        if (c1cVar != null) {
            return c1cVar;
        }
        c1c c1cVar2 = r1cVar.solution_media;
        if (c1cVar2 != null) {
            return c1cVar2;
        }
        int size = r1cVar.poll.answers.size();
        for (int i = 0; i < size; i++) {
            c1c c1cVar3 = r1cVar.poll.answers.get(i).input_media;
            if (c1cVar3 != null) {
                return c1cVar3;
            }
        }
        return null;
    }

    public static c1c c0(r1c r1cVar, int i) {
        boc bocVar;
        if (i == -2) {
            return r1cVar.attached_media;
        }
        if (i == -3) {
            return r1cVar.solution_media;
        }
        if (i < 0 || i >= r1cVar.poll.answers.size() || (bocVar = r1cVar.poll.answers.get(i)) == null) {
            return null;
        }
        return bocVar.input_media;
    }

    public static fec d0(bfc bfcVar, int i) {
        boc bocVar;
        if (i == -2) {
            return bfcVar.attached_media;
        }
        if (i == -3) {
            return bfcVar.results.solution_media;
        }
        if (i < 0 || i >= bfcVar.poll.answers.size() || (bocVar = bfcVar.poll.answers.get(i)) == null) {
            return null;
        }
        return bocVar.media;
    }

    public static byte[] e0(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("option");
            if (queryParameter != null) {
                return Base64.decode(queryParameter, 9);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void h0(r1c r1cVar, int i) {
        boc bocVar;
        if (i == -2) {
            r1cVar.attached_media = null;
            return;
        }
        if (i == -3) {
            r1cVar.solution_media = null;
        } else {
            if (i < 0 || i >= r1cVar.poll.answers.size() || (bocVar = r1cVar.poll.answers.get(i)) == null) {
                return;
            }
            bocVar.input_media = null;
        }
    }

    public static void i0(a9c a9cVar, String str, int i) {
        if (a9cVar == null) {
            return;
        }
        SparseArray<String> sparseArray = a9cVar.pollMediaAttachPaths;
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            a9cVar.pollMediaAttachPaths = sparseArray;
        }
        sparseArray.put(i, str);
    }

    public static void j0(r1c r1cVar, int i, c1c c1cVar) {
        if (i == -2) {
            r1cVar.attached_media = c1cVar;
            return;
        }
        if (i == -3) {
            r1cVar.solution_media = c1cVar;
            return;
        }
        if (i < 0 || i >= r1cVar.poll.answers.size()) {
            return;
        }
        boc bocVar = r1cVar.poll.answers.get(i);
        if (bocVar instanceof foc) {
            bocVar.input_media = c1cVar;
            return;
        }
        foc focVar = new foc();
        focVar.input_media = c1cVar;
        focVar.text = bocVar.text;
        focVar.media = bocVar.media;
        focVar.option = bocVar.option;
        r1cVar.poll.answers.set(i, focVar);
    }

    public static void k0(bfc bfcVar, int i, fec fecVar) {
        if (i == -2) {
            bfcVar.attached_media = fecVar;
            return;
        }
        if (i == -3) {
            bfcVar.results.solution_media = fecVar;
            return;
        }
        if (i < 0 || i >= bfcVar.poll.answers.size()) {
            return;
        }
        boc bocVar = bfcVar.poll.answers.get(i);
        if (bocVar instanceof foc) {
            goc gocVar = new goc();
            gocVar.text = bocVar.text;
            gocVar.option = new byte[]{(byte) (i + 48)};
            gocVar.media = fecVar;
            bfcVar.poll.answers.set(i, gocVar);
            return;
        }
        bocVar.media = fecVar;
        foc focVar = new foc();
        focVar.text = bocVar.text;
        focVar.media = bocVar.media;
        focVar.option = bocVar.option;
    }

    @Override // cea
    public final void A(String str, boolean z) {
        yga ygaVar = (yga) this.b;
        e eVar = ygaVar.k1;
        if (!z) {
            ygaVar.f1(str);
            return;
        }
        ny0 j = qm8.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {md6.M0(2131747349, "Open"), md6.M0(2131751690, "Copy")};
        bj bjVar = new bj((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = bjVar;
        eVar.showDialog(j);
    }

    @Override // qpf
    public final int B(View view) {
        return k89.w(view) - ((ViewGroup.MarginLayoutParams) ((l89) view.getLayoutParams())).leftMargin;
    }

    @Override // sf9
    public final void B0(CharSequence charSequence) {
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null && charSequence != null && charSequence.length() > 0) {
                    ki9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
            default:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null && charSequence != null && charSequence.length() > 0) {
                    ii9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final void C(kg9 kg9Var, int i, int i2) {
        xh9 xh9Var;
        fte textSelectionHelper;
        hl9 hl9Var = (hl9) this.b;
        if (hl9Var.x || i == i2 || (xh9Var = hl9Var.s) == null || (textSelectionHelper = xh9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        kg9Var.post(new j01((Object) this, (Object) kg9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // mi9
    public final void D() {
        ch9 ch9Var = (ch9) this.b;
        ch9Var.H0(false, true);
        int i = ch9Var.M0;
        ch9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // b31
    public final void E(c31 c31Var, m21 m21Var, n21 n21Var, lx lxVar) {
        ((lg8) this.b).g(false, m21Var, n21Var, lxVar);
    }

    @Override // jg9
    public final void E1(kg9 kg9Var) {
        em0 em0Var;
        hl9 hl9Var = (hl9) this.b;
        xh9 xh9Var = hl9Var.s;
        if (xh9Var == null || (em0Var = hl9Var.a) == null) {
            return;
        }
        ni9 ni9Var = xh9Var.a;
        ArrayList arrayList = ni9Var.w3;
        long j = em0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((em0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                gh9 gh9Var = ni9Var.U3;
                if (gh9Var != null) {
                    gh9Var.d();
                }
                em0 em0Var2 = new em0(new akc(), 0, 0);
                ArrayList arrayList2 = em0Var.k;
                ArrayList arrayList3 = em0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    vd4.w(1, arrayList3);
                }
                arrayList.add(i + 1, em0Var2);
                ni9Var.C4();
                ni9Var.j3.O(false);
                gh9 gh9Var2 = ni9Var.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
                ni9Var.post(new mh9(ni9Var, em0Var2, (byte) 26));
            }
        }
    }

    @Override // mi9
    public final uv5 G(View view) {
        return uv5.K((ch9) this.b, view);
    }

    @Override // ky9
    public final int G0() {
        kla klaVar = ((lla) this.b).r;
        if (klaVar == null) {
            return 0;
        }
        return klaVar.c != null ? (r0.length - 1) * klaVar.d : klaVar.a() - klaVar.b();
    }

    @Override // qpf
    public final View G1(int i) {
        return ((k89) this.b).q(i);
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        w18 w18Var = (w18) xb6Var;
        if (((cd1) this.b).b) {
            c0b c0bVar = (c0b) w18Var.f;
            c0bVar.getClass();
            cd1 cd1Var = (cd1) this.b;
            cd1Var.h = c0bVar;
            ((reb) cd1Var.d).f(new npa((Object) this, (Object) c0bVar, (byte) 20));
            cd1 cd1Var2 = (cd1) this.b;
            Uri uri = (Uri) cd1Var2.e;
            uri.getClass();
            Uri uri2 = c0bVar.c;
            byte b = 0;
            if (uri2 != null) {
                String uri3 = uri2.toString();
                uri = (uri3 == null || yei.a(uri3)[0] == -1) ? yei.d(uri.toString(), uri2.toString()) : uri2;
            }
            cd1Var2.e = uri;
            long j3 = c0bVar.b;
            if (j3 == -9223372036854775807L) {
                j3 = 300000;
            }
            reb rebVar = (reb) ((cd1) this.b).i;
            rebVar.getClass();
            rebVar.g(new d0b((cd1) this.b, b), j3);
            sb6 a = cd1.a(w18Var, j, j2);
            yq yqVar = (yq) ((cd1) this.b).g;
            yqVar.getClass();
            yqVar.C(a, 8);
        }
    }

    @Override // cea
    public final void I(xcd xcdVar, n57 n57Var) {
        yga ygaVar = (yga) this.b;
        ew3.E0(ygaVar.k1, n57Var, ygaVar.g1, xcdVar.site_name, xcdVar.description, xcdVar.url, xcdVar.embed_url, xcdVar.embed_width, xcdVar.embed_height, -1, false);
    }

    @Override // z02
    public final void J(o1 o1Var) {
        jq7.f(((f98) this.b).g2).d(o1Var);
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // jg9
    public final boolean J1(boolean z) {
        return false;
    }

    @Override // jg9
    public final boolean K(kg9 kg9Var) {
        return false;
    }

    @Override // sf9
    public final ete K0() {
        switch (this.a) {
            case 15:
                return (fg9) this.b;
            default:
                return (ij9) this.b;
        }
    }

    @Override // mi9
    public final void L() {
        ch9 ch9Var = (ch9) this.b;
        ch9Var.M0();
        si3 si3Var = ch9Var.C0;
        if (si3Var == null) {
            return;
        }
        si3Var.setLocked(ch9Var.r0());
    }

    @Override // qpf
    public final int L1(View view) {
        return k89.x(view) + ((ViewGroup.MarginLayoutParams) ((l89) view.getLayoutParams())).rightMargin;
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // qpf
    public final int N() {
        return ((k89) this.b).C();
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    public final void O() {
        hb9 hb9Var = ((jb9) this.b).d;
        if (hb9Var != null) {
            gb9 gb9Var = hb9Var.s;
            if (gb9Var != null) {
                hb9Var.cancelRunnable(gb9Var);
                hb9Var.s = null;
            }
            gb9 gb9Var2 = new gb9(hb9Var, (byte) 2);
            hb9Var.s = gb9Var2;
            hb9Var.postRunnable(gb9Var2, 1L);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0357, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup P(Activity activity, int i) {
        boolean z;
        String str;
        da8 da8Var;
        om omVar;
        int i2;
        String str2;
        ea8 ea8Var = (ea8) this.b;
        ArrayList arrayList = ea8Var.E1;
        ArrayList arrayList2 = ea8Var.F1;
        boolean z2 = false;
        boolean z3 = i != 0;
        if (z3) {
            da8 da8Var2 = new da8(activity);
            TextView textView = new TextView(activity);
            da8Var2.a = textView;
            int i3 = eve.A6;
            int i4 = ea8.H1;
            ave aveVar = ea8Var.K0;
            boolean z4 = ea8Var.C1;
            fwe.X(textView, i3, aveVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((md6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z5 = md6.a0;
            da8Var2.addView(textView, f2i.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 17 : 64 : 72.0f, 10.0f, z5 ? 72.0f : z4 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            da8Var2.b = textView2;
            fwe.X(textView2, eve.t6, ea8Var.K0);
            qm8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(md6.a0 ? 5 : 3);
            boolean z6 = md6.a0;
            da8Var2.addView(textView2, f2i.d(-2, -2.0f, z6 ? 5 : 3, z6 ? z4 ? 17 : 64 : 72.0f, 35.0f, z6 ? 72.0f : z4 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            da8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            fwe.s(imageView, eve.g6, ea8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z7 = md6.a0;
            da8Var2.addView(imageView, f2i.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 20.0f, 20.0f, z7 ? 20.0f : 0.0f, 0.0f));
            da8Var = da8Var2;
            if (!z4) {
                Switch r8 = new Switch(activity, null);
                da8Var2.d = r8;
                int i5 = eve.G6;
                int i6 = eve.H6;
                int i7 = eve.X5;
                r8.d(i5, i6, i7, i7);
                da8Var2.addView(r8, f2i.d(37, 40.0f, (md6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                da8Var = da8Var2;
            }
        } else {
            ?? t1Var = new t1((byte) 10, activity, z2);
            t1Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = ea8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((om) arrayList2.get(0)).c(true);
                z = false;
            } else {
                x9d x9dVar = tL_userContact_old2.status;
                if (x9dVar == null || x9dVar.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = md6.d0(ea8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            md0 md0Var = new md0((ave) null);
            md0Var.s(pm.M(30.0f));
            md0Var.p(tL_userContact_old2);
            vf0 vf0Var = new vf0(activity);
            vf0Var.setRoundRadius(pm.M(40.0f));
            vf0Var.h(tL_userContact_old2, md0Var);
            t1Var.addView(vf0Var, f2i.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            qm8.w(textView3, 1, 17.0f);
            fwe.X(textView3, eve.d5, ea8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(wu2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            t1Var.addView(textView3, f2i.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            da8Var = t1Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                fwe.X(textView4, eve.l5, ea8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                t1Var.addView(textView4, f2i.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                da8Var = t1Var;
            }
        }
        if (z3) {
            da8 da8Var3 = da8Var;
            int i8 = ea8Var.y1;
            char c = 2;
            if (i < i8 || i >= ea8Var.z1) {
                omVar = (om) arrayList.get(i - ea8Var.A1);
                int i9 = omVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(omVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                omVar = (om) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z8 = i != ea8Var.x1 - 1;
            da8Var3.a.setText(omVar.c(true));
            TextView textView5 = da8Var3.b;
            int i10 = omVar.c;
            if (i10 == 4) {
                str2 = md6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = md6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = md6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(omVar.a(true)) ? md6.M0(2131751715, null) : md6.M0(2131751714, null);
            } else {
                int indexOf = omVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = omVar.b.substring(0, indexOf);
                    if (omVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = md6.M0(2131746823, null);
                                break;
                            case 2:
                                substring = md6.M0(2131746825, null);
                                break;
                            case 3:
                                substring = md6.M0(2131746824, null);
                                break;
                            case 4:
                                substring = md6.M0(2131746813, null);
                                break;
                            case 5:
                                substring = md6.M0(2131746814, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = da8Var3.d;
            if (r2 != null) {
                r2.c(omVar.d, false);
            }
            da8Var3.c.setImageResource(i2);
            da8Var3.e = z8;
            da8Var3.setWillNotDraw(!z8);
        }
        return da8Var;
    }

    @Override // vb8
    public final void Q(String str) {
        ((ec8) this.b).u0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05db A[Catch: ig2 | xo4 -> 0x066c, TryCatch #3 {ig2 | xo4 -> 0x066c, blocks: (B:295:0x05c1, B:296:0x05d7, B:298:0x05db, B:299:0x05de, B:301:0x05e2, B:303:0x05ec, B:305:0x05f2, B:310:0x05f7), top: B:294:0x05c1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lu6 R(xy6 xy6Var) {
        int i;
        ki4 ki4Var;
        ki4 ki4Var2;
        ki4 ki4Var3;
        float f;
        float f2;
        uk ukVar;
        float f3;
        float f4;
        float f5;
        byte b;
        xe9[] xe9VarArr;
        ig2 ig2Var;
        gl0 gl0Var;
        int i2;
        g93 g93Var;
        int i3;
        cri criVar;
        lu6 lu6Var;
        ArrayList arrayList;
        String str;
        int i4;
        double d;
        double abs;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        yhg yhgVar = (yhg) this.b;
        gl0 gl0Var2 = (gl0) xy6Var.c;
        if (gl0Var2 == null) {
            gl0Var2 = ((yy6) xy6Var.b).H();
            xy6Var.c = gl0Var2;
        }
        ya3 ya3Var = new ya3((Object) gl0Var2, (byte) 2);
        int i11 = 0;
        mi4 mi4Var = new mi4(gl0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) mi4Var.d;
        int i12 = gl0Var2.b;
        int i13 = gl0Var2.a;
        int i14 = (i12 * 3) / 388;
        int i15 = 3;
        if (i14 < 3) {
            i14 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i16 = i14 - 1;
        boolean z = false;
        while (true) {
            char c2 = c;
            int i17 = -1;
            i = i15;
            int i18 = 4;
            if (i16 >= i12 || z) {
                break;
            }
            int i19 = i11;
            int c3 = gl0Var2.c(i11, i16, i11);
            int i20 = i19;
            while (true) {
                if (c3 < i13) {
                    int c4 = gl0Var2.c(c3, i16, i17);
                    iArr[i19] = c4 - c3;
                    if (i19 != i18) {
                        i5 = i18;
                        i6 = i20;
                        if (c4 != i13) {
                            i7 = i19 + 1;
                            int c5 = gl0Var2.c(c4, i16, i6);
                            iArr[i7] = c5 - c4;
                            i19 = i7 + 1;
                            c3 = c5;
                            i18 = i5;
                            i17 = -1;
                            i20 = 0;
                        }
                    } else if (c4 == i13) {
                        if (mi4.D(iArr) && mi4Var.K(i16, i13, iArr)) {
                            i14 = iArr[i20];
                            if (mi4Var.b) {
                                z = mi4Var.L();
                            }
                        }
                    } else if (mi4.D(iArr) && mi4Var.K(i16, c4, iArr)) {
                        if (!mi4Var.b) {
                            if (arrayList2.size() > 1) {
                                int size = arrayList2.size();
                                int i21 = i20;
                                ki4 ki4Var4 = null;
                                while (true) {
                                    if (i21 >= size) {
                                        i8 = i18;
                                        i9 = 2;
                                        i10 = i20;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i21);
                                    i21++;
                                    i8 = i18;
                                    ki4 ki4Var5 = (ki4) obj;
                                    int i22 = size;
                                    if (ki4Var5.d >= 2) {
                                        if (ki4Var4 != null) {
                                            mi4Var.b = true;
                                            i9 = 2;
                                            i10 = ((int) (Math.abs(ki4Var4.a - ki4Var5.a) - Math.abs(ki4Var4.b - ki4Var5.b))) / 2;
                                            break;
                                        }
                                        ki4Var4 = ki4Var5;
                                    }
                                    i18 = i8;
                                    size = i22;
                                }
                            } else {
                                i8 = i18;
                                i10 = i20;
                                i9 = 2;
                            }
                            if (i10 > iArr[i9]) {
                                i16 += (i10 - r5) - 2;
                                i14 = i9;
                                break;
                            }
                        } else {
                            z = mi4Var.L();
                            i8 = i18;
                            i9 = 2;
                        }
                        int i23 = i20;
                        i20 = i23;
                        i14 = i9;
                        i18 = i8;
                        i17 = -1;
                        c3 = gl0Var2.c(c4, i16, i23);
                        i19 = i20;
                    } else {
                        i5 = i18;
                        i6 = i20;
                        iArr[i6] = iArr[2];
                        iArr[1] = iArr[i];
                        iArr[2] = iArr[i5];
                        i7 = i;
                        int c52 = gl0Var2.c(c4, i16, i6);
                        iArr[i7] = c52 - c4;
                        i19 = i7 + 1;
                        c3 = c52;
                        i18 = i5;
                        i17 = -1;
                        i20 = 0;
                    }
                }
            }
            i16 += i14;
            c = c2;
            i15 = i;
            i11 = 0;
        }
        int size2 = arrayList2.size();
        if (size2 < i) {
            throw rp7.a();
        }
        int size3 = arrayList2.size();
        int i24 = 0;
        int i25 = 0;
        while (i25 < size3) {
            Object obj2 = arrayList2.get(i25);
            i25++;
            if (((ki4) obj2).d >= 2) {
                i24++;
            }
        }
        if (i24 >= 3 || size2 > 25) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((ki4) it.next()).d < 2) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList2, mi4.f);
        ki4[] ki4VarArr = new ki4[3];
        int i26 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i27 = 2; i26 < arrayList2.size() - i27; i27 = 2) {
            ki4 ki4Var6 = (ki4) arrayList2.get(i26);
            float f6 = ki4Var6.c;
            i26++;
            int i28 = i26;
            while (i28 < arrayList2.size() - 1) {
                ki4 ki4Var7 = (ki4) arrayList2.get(i28);
                double q0 = mi4.q0(ki4Var6, ki4Var7);
                i28++;
                for (int i29 = i28; i29 < arrayList2.size(); i29++) {
                    ki4 ki4Var8 = (ki4) arrayList2.get(i29);
                    if (ki4Var8.c <= 1.4f * f6) {
                        double q02 = mi4.q0(ki4Var7, ki4Var8);
                        double q03 = mi4.q0(ki4Var6, ki4Var8);
                        if (q0 < q02) {
                            if (q02 <= q03) {
                                q03 = q02;
                                q02 = q03;
                            } else if (q0 >= q03) {
                                d = q03;
                                q03 = q0;
                                abs = Math.abs(q02 - (d * 2.0d)) + Math.abs(q02 - (q03 * 2.0d));
                                if (abs >= d2) {
                                    ki4VarArr[0] = ki4Var6;
                                    ki4VarArr[1] = ki4Var7;
                                    ki4VarArr[2] = ki4Var8;
                                    d2 = abs;
                                }
                            }
                            d = q0;
                            abs = Math.abs(q02 - (d * 2.0d)) + Math.abs(q02 - (q03 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (q02 < q03) {
                                d = q02;
                                if (q0 < q03) {
                                    q02 = q03;
                                    q03 = q0;
                                    abs = Math.abs(q02 - (d * 2.0d)) + Math.abs(q02 - (q03 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = q03;
                                q03 = q02;
                            }
                            q02 = q0;
                            abs = Math.abs(q02 - (d * 2.0d)) + Math.abs(q02 - (q03 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw rp7.a();
        }
        float a = xe9.a(ki4VarArr[0], ki4VarArr[1]);
        float a2 = xe9.a(ki4VarArr[1], ki4VarArr[2]);
        float a3 = xe9.a(ki4VarArr[0], ki4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            ki4Var = ki4VarArr[0];
            ki4Var2 = ki4VarArr[1];
            ki4Var3 = ki4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            ki4Var = ki4VarArr[2];
            ki4Var2 = ki4VarArr[0];
            ki4Var3 = ki4VarArr[1];
        } else {
            ki4Var = ki4VarArr[1];
            ki4Var2 = ki4VarArr[0];
            ki4Var3 = ki4VarArr[2];
        }
        float f7 = ki4Var.a;
        float f8 = ki4Var.b;
        if (s98.t(ki4Var2.a, f7, ki4Var3.b - f8, (ki4Var2.b - f8) * (ki4Var3.a - f7)) < 0.0f) {
            ki4 ki4Var9 = ki4Var3;
            ki4Var3 = ki4Var2;
            ki4Var2 = ki4Var9;
        }
        ki4VarArr[0] = ki4Var2;
        ki4VarArr[1] = ki4Var;
        ki4VarArr[2] = ki4Var3;
        float w = ya3Var.w(ki4Var, ki4Var3);
        float f9 = ki4Var.a;
        float f10 = ki4Var3.b;
        float f11 = ki4Var3.a;
        float w2 = ya3Var.w(ki4Var, ki4Var2);
        float f12 = ki4Var2.b;
        float f13 = ki4Var2.a;
        float f14 = (w2 + w) / 2.0f;
        if (Float.isNaN(f14) || f14 < 1.0f) {
            throw rp7.a();
        }
        float a4 = xe9.a(ki4Var, ki4Var3) / f14;
        int i30 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = xe9.a(ki4Var, ki4Var2) / f14;
        int i31 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i30) / 2;
        int i32 = i31 + 7;
        int i33 = i32 & 3;
        if (i33 == 0) {
            i32 = i31 + 8;
        } else if (i33 == 2) {
            i32 = i31 + 6;
        } else if (i33 == 3) {
            i32 = i31 + 5;
        }
        int i34 = i32;
        int[] iArr2 = hlf.e;
        if (i34 % 4 != 1) {
            throw xo4.a();
        }
        try {
            hlf c6 = hlf.c((i34 - 17) / 4);
            int i35 = (c6.a << 2) + 10;
            if (c6.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i35);
                int A = (int) vd4.A(f15, f9, f17, f9);
                int A2 = (int) vd4.A(f16, f8, f17, f8);
                f = f9;
                for (int i36 = 4; i36 <= 16; i36 <<= 1) {
                    try {
                        ukVar = ya3Var.J(f14, i36, A, A2);
                        break;
                    } catch (rp7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            ukVar = null;
            float f18 = i34 - 3.5f;
            if (ukVar != null) {
                f3 = ukVar.a;
                f4 = ukVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = ki4Var.a;
            float f21 = ki4Var.b;
            float f22 = ki4Var3.a;
            float f23 = ki4Var3.b;
            float f24 = ki4Var2.a;
            float f25 = ki4Var2.b;
            u98 a6 = u98.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            uk ukVar2 = ukVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            u98 a7 = u98.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i34 <= 0 || i34 <= 0) {
                throw rp7.a();
            }
            gl0 gl0Var3 = new gl0(i34, i34);
            int[] iArr3 = gl0Var3.d;
            int i37 = gl0Var3.c;
            int i38 = i34 << 1;
            ki4 ki4Var10 = ki4Var;
            float[] fArr = new float[i38];
            int i39 = 0;
            while (i39 < i34) {
                int i40 = i34;
                float f65 = i39 + 0.5f;
                float f66 = (f51 * f65) + f52;
                int i41 = i39;
                float f67 = (f57 * f65) + f58;
                float f68 = (f63 * f65) + f64;
                ki4 ki4Var11 = ki4Var2;
                int i42 = i38 - 1;
                ki4 ki4Var12 = ki4Var3;
                float f69 = f52;
                float f70 = 0.5f;
                int i43 = 0;
                while (i43 < i42) {
                    int i44 = i43;
                    float f71 = 1.0f / ((f62 * f70) + f68);
                    fArr[i44] = dja.z(f50, f70, f66, f71);
                    fArr[i44 + 1] = dja.z(f56, f70, f67, f71);
                    i43 = i44 + 2;
                    f70 += 1.0f;
                }
                int i45 = gl0Var2.b;
                int i46 = 0;
                boolean z2 = true;
                while (i46 < i42 && z2) {
                    int i47 = (int) fArr[i46];
                    int i48 = i46 + 1;
                    int i49 = i46;
                    int i50 = (int) fArr[i48];
                    int i51 = i42;
                    if (i47 < -1 || i47 > i13 || i50 < -1 || i50 > i45) {
                        throw rp7.a();
                    }
                    if (i47 == -1) {
                        fArr[i49] = 0.0f;
                    } else if (i47 == i13) {
                        fArr[i49] = i13 - 1;
                    } else {
                        z2 = false;
                        if (i50 != -1) {
                            fArr[i48] = 0.0f;
                        } else if (i50 == i45) {
                            fArr[i48] = i45 - 1;
                        } else {
                            i46 = i49 + 2;
                            i42 = i51;
                        }
                        z2 = true;
                        i46 = i49 + 2;
                        i42 = i51;
                    }
                    z2 = true;
                    if (i50 != -1) {
                    }
                    z2 = true;
                    i46 = i49 + 2;
                    i42 = i51;
                }
                int i52 = i38 - 2;
                boolean z3 = true;
                while (i52 >= 0 && z3) {
                    int i53 = (int) fArr[i52];
                    int i54 = i52 + 1;
                    int i55 = (int) fArr[i54];
                    int i56 = i52;
                    if (i53 < -1 || i53 > i13 || i55 < -1 || i55 > i45) {
                        throw rp7.a();
                    }
                    if (i53 == -1) {
                        fArr[i56] = 0.0f;
                    } else if (i53 == i13) {
                        fArr[i56] = i13 - 1;
                    } else {
                        z3 = false;
                        if (i55 != -1) {
                            fArr[i54] = 0.0f;
                        } else if (i55 == i45) {
                            fArr[i54] = i45 - 1;
                        } else {
                            i52 = i56 - 2;
                        }
                        z3 = true;
                        i52 = i56 - 2;
                    }
                    z3 = true;
                    if (i55 != -1) {
                    }
                    z3 = true;
                    i52 = i56 - 2;
                }
                int i57 = i41 * i37;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                while (i58 < i38) {
                    try {
                        int i61 = i38;
                        if (gl0Var2.b((int) fArr[i58], (int) fArr[i58 + 1])) {
                            i59 |= 1 << i60;
                        }
                        if ((i60 & 31) == 31) {
                            iArr3[(i60 >>> 5) + i57] = i59;
                            i59 = 0;
                        }
                        i58 += 2;
                        i60++;
                        i38 = i61;
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw rp7.a();
                    }
                }
                int i62 = i38;
                if (i59 != 0) {
                    iArr3[i57 + ((i40 - 1) >>> 5)] = i59;
                }
                i39 = i41 + 1;
                i34 = i40;
                ki4Var2 = ki4Var11;
                ki4Var3 = ki4Var12;
                f52 = f69;
                i38 = i62;
            }
            ki4 ki4Var13 = ki4Var2;
            ki4 ki4Var14 = ki4Var3;
            if (ukVar2 == null) {
                b = 3;
                xe9VarArr = new xe9[]{ki4Var13, ki4Var10, ki4Var14};
            } else {
                b = 3;
                xe9VarArr = new xe9[]{ki4Var13, ki4Var10, ki4Var14, ukVar2};
            }
            xe9[] xe9VarArr2 = xe9VarArr;
            mi4 mi4Var2 = new mi4(gl0Var3, b);
            try {
                g93Var = yhgVar.M(mi4Var2);
            } catch (ig2 e) {
                ig2Var = e;
                e = null;
                try {
                    mi4Var2.g0();
                    mi4Var2.d = null;
                    mi4Var2.e = null;
                    mi4Var2.b = true;
                    mi4Var2.f0();
                    mi4Var2.e0();
                    gl0Var = (gl0) mi4Var2.c;
                    i2 = 0;
                    while (i2 < gl0Var.a) {
                        int i63 = i2 + 1;
                        for (int i64 = i63; i64 < gl0Var.b; i64++) {
                            if (gl0Var.b(i2, i64) != gl0Var.b(i64, i2)) {
                                gl0Var.a(i64, i2);
                                gl0Var.a(i2, i64);
                            }
                        }
                        i2 = i63;
                    }
                    g93 M = yhgVar.M(mi4Var2);
                    M.e = new cri((byte) 25);
                    g93Var = M;
                    i3 = g93Var.f;
                    criVar = g93Var.e;
                    if (criVar != null) {
                    }
                    lu6Var = new lu6(g93Var.a, xe9VarArr2);
                    arrayList = g93Var.b;
                    if (arrayList != null) {
                    }
                    str = g93Var.c;
                    if (str != null) {
                    }
                    if (i3 >= 0) {
                        lu6Var.N0(we9.d, Integer.valueOf(i4));
                        lu6Var.N0(we9.e, Integer.valueOf(i3));
                    }
                    lu6Var.N0(we9.c, g93Var.d);
                    lu6Var.N0(we9.f, "]Q" + ((int) g93Var.h));
                    return lu6Var;
                } catch (ig2 | xo4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ig2Var;
                }
            } catch (xo4 e2) {
                e = e2;
                ig2Var = null;
                mi4Var2.g0();
                mi4Var2.d = null;
                mi4Var2.e = null;
                mi4Var2.b = true;
                mi4Var2.f0();
                mi4Var2.e0();
                gl0Var = (gl0) mi4Var2.c;
                i2 = 0;
                while (i2 < gl0Var.a) {
                }
                g93 M2 = yhgVar.M(mi4Var2);
                M2.e = new cri((byte) 25);
                g93Var = M2;
                i3 = g93Var.f;
                criVar = g93Var.e;
                if (criVar != null) {
                }
                lu6Var = new lu6(g93Var.a, xe9VarArr2);
                arrayList = g93Var.b;
                if (arrayList != null) {
                }
                str = g93Var.c;
                if (str != null) {
                }
                if (i3 >= 0) {
                }
                lu6Var.N0(we9.c, g93Var.d);
                lu6Var.N0(we9.f, "]Q" + ((int) g93Var.h));
                return lu6Var;
            }
            i3 = g93Var.f;
            criVar = g93Var.e;
            if (criVar != null) {
                criVar.getClass();
                if (xe9VarArr2.length >= 3) {
                    xe9 xe9Var = xe9VarArr2[0];
                    xe9VarArr2[0] = xe9VarArr2[2];
                    xe9VarArr2[2] = xe9Var;
                }
            }
            lu6Var = new lu6(g93Var.a, xe9VarArr2);
            arrayList = g93Var.b;
            if (arrayList != null) {
                lu6Var.N0(we9.a, arrayList);
            }
            str = g93Var.c;
            if (str != null) {
                lu6Var.N0(we9.b, str);
            }
            if (i3 >= 0 && (i4 = g93Var.g) >= 0) {
                lu6Var.N0(we9.d, Integer.valueOf(i4));
                lu6Var.N0(we9.e, Integer.valueOf(i3));
            }
            lu6Var.N0(we9.c, g93Var.d);
            lu6Var.N0(we9.f, "]Q" + ((int) g93Var.h));
            return lu6Var;
        } catch (IllegalArgumentException unused4) {
            throw xo4.a();
        }
    }

    @Override // rm0
    public final float R0() {
        return 0.0f;
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
        w18 w18Var = (w18) xb6Var;
        cd1 cd1Var = (cd1) this.b;
        if (cd1Var.b) {
            sb6 a = cd1.a(w18Var, j, j2);
            yq yqVar = (yq) cd1Var.g;
            yqVar.getClass();
            yqVar.K(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
        }
    }

    @Override // rm0
    public final int T() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        en0 en0Var = profileActivity.X5;
        return im2.f(profileActivity.t2(), 553648127, en0Var.a(en0Var.c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        i0d i0dVar;
        l5 accountInstance;
        boolean z5;
        String str;
        f98 f98Var = (f98) this.b;
        if (!f98Var.n0.q0 || (i0dVar = f98Var.s1.a) == null || (i0dVar instanceof m0d)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || f98Var.m2.s1.getSelectedPhotos().isEmpty())) {
            f51 f51Var = f98Var.m2;
            if (f51Var != null) {
                f51Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            f98Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = f98Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = f98Var.m2.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ?? r6 = 0;
        int i4 = 0;
        while (i4 < Math.ceil(selectedPhotos.size() / 10.0f)) {
            int i5 = i4 * 10;
            int min = Math.min(10, selectedPhotos.size() - i5);
            ?? arrayList = new ArrayList();
            for (int i6 = r6; i6 < min; i6++) {
                int i7 = i5 + i6;
                if (i7 < selectedPhotosOrder.size()) {
                    vp6 vp6Var = (vp6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    t6a t6aVar = new t6a();
                    boolean z7 = vp6Var.b;
                    if (z7 || (str = vp6Var.h) == null) {
                        String str2 = vp6Var.I;
                        if (str2 != null) {
                            t6aVar.c = str2;
                        }
                    } else {
                        t6aVar.c = str;
                    }
                    t6aVar.e = vp6Var.c;
                    t6aVar.f = vp6Var.g;
                    t6aVar.o = z7;
                    CharSequence charSequence = vp6Var.a;
                    t6aVar.d = charSequence != null ? charSequence.toString() : null;
                    t6aVar.i = vp6Var.n;
                    t6aVar.j = vp6Var.r;
                    t6aVar.h = vp6Var.x;
                    t6aVar.k = vp6Var.s;
                    t6aVar.r = vp6Var.L;
                    t6aVar.t = u6a.h(vp6Var.a);
                    t6aVar.u = vp6Var.M;
                    arrayList.add(t6aVar);
                    vp6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((t6a) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = f98Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = f98Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            u6a.W(accountInstance, arrayList, j3, null, null, i0dVar, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, f98Var.F1.getSendMonoForumPeerId(), f98Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        f98Var.F1.setFieldText("");
        f98Var.U(j2 <= 0 ? z10 : z11);
    }

    public final synchronized void U() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // sf9
    public final em0 U0() {
        switch (this.a) {
            case 15:
                return ((fg9) this.b).a;
            default:
                return ((ij9) this.b).a;
        }
    }

    @Override // c99
    public final void V0(View view, boolean z) {
        if (z == ((wb8) this.b).b0 && (view instanceof qa8)) {
            qa8 qa8Var = (qa8) view;
            qa8Var.y.d(qa8Var);
        }
    }

    @Override // cda
    public final boolean W() {
        if (!pm.H3()) {
            return true;
        }
        ((vq9) this.b).M.k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // sf9
    public final boolean W0() {
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null && ki9Var.a.e5()) {
                    break;
                }
                break;
            default:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null && ii9Var.a.e5()) {
                    break;
                }
                break;
        }
        return true;
    }

    public final pj8 X(int i) {
        return (pj8) ((SparseArray) this.b).get(i);
    }

    @Override // iv9
    public final boolean X1(int i) {
        return i == ((ida) this.b).r;
    }

    @Override // jg9
    public final boolean Y(kg9 kg9Var) {
        return false;
    }

    @Override // sf9
    public final void Y0(int i, int i2) {
        gh9 gh9Var;
        gh9 gh9Var2;
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null && (gh9Var = ki9Var.a.U3) != null) {
                    gh9Var.f(i, i2);
                    break;
                }
                break;
            default:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null && (gh9Var2 = ii9Var.a.U3) != null) {
                    gh9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // mi9
    public final boolean a(float f) {
        ch9 ch9Var = (ch9) this.b;
        FrameLayout frameLayout = ch9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        ch9Var.H0(z, true);
        return z;
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // mi9
    public final void b(wl9 wl9Var, String str) {
        ch9 ch9Var = (ch9) this.b;
        s4f s4fVar = ch9Var.D0;
        if (s4fVar == null) {
            s4fVar = new s4f(new jx8((Object) this, (byte) 12), ch9Var.getResourceProvider());
            ch9Var.D0 = s4fVar;
        }
        s4fVar.k(wl9Var, str);
    }

    @Override // cea
    public final boolean c() {
        return !((yga) this.b).r1;
    }

    @Override // c99
    public final boolean c1(int i) {
        wb8 wb8Var = (wb8) this.b;
        mp6 mp6Var = wb8Var.N;
        return wb8Var.b.containsKey(mp6Var != null ? Integer.valueOf(((vp6) mp6Var.e.get(i)).C) : ((zp6) wb8Var.f.get(i)).B);
    }

    @Override // sf9, jg9
    public final void d(kg9 kg9Var) {
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null) {
                    ni9 ni9Var = ki9Var.a;
                    ni9Var.r4(kg9Var);
                    ni9Var.s3.q(kg9Var, true);
                    break;
                }
                break;
            case 16:
            default:
                xh9 xh9Var = ((hl9) this.b).s;
                if (xh9Var != null) {
                    ni9 ni9Var2 = xh9Var.a;
                    ni9Var2.r4(kg9Var);
                    ni9Var2.s3.q(kg9Var, true);
                    break;
                }
                break;
            case 17:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null) {
                    ni9 ni9Var3 = ii9Var.a;
                    ni9Var3.r4(kg9Var);
                    ni9Var3.s3.q(kg9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // z02
    public final void d1() {
        ((f98) this.b).F1.W();
    }

    @Override // iof
    public final void e(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ne8 ne8Var = secretMediaViewer.H;
        if (ne8Var != null) {
            long U = ne8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
            secretMediaViewer.H.g0();
        }
    }

    @Override // mi9
    public final void f(yq yqVar, View view) {
        ch9 ch9Var = (ch9) this.b;
        uv5 K = uv5.K(ch9Var, view);
        K.h0 = true;
        ch9Var.B0 = k8i.c(K, ch9Var, ch9Var.getParentActivity(), ch9Var.getResourceProvider(), yqVar, false);
    }

    @Override // sf9
    public final void f1() {
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null) {
                    ni9 ni9Var = ki9Var.a;
                    gh9 gh9Var = ni9Var.U3;
                    if (gh9Var != null) {
                        gh9Var.g();
                    }
                    ni9Var.s3.onContentChanged();
                    break;
                }
                break;
            default:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null) {
                    ni9 ni9Var2 = ii9Var.a;
                    gh9 gh9Var2 = ni9Var2.U3;
                    if (gh9Var2 != null) {
                        gh9Var2.g();
                    }
                    ni9Var2.s3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // b31
    public final void g(c31 c31Var, m21 m21Var, zs0 zs0Var, r42 r42Var) {
        ((lg8) this.b).g(true, m21Var, zs0Var, r42Var);
    }

    public final void g0(int i) {
        SparseArray sparseArray = (SparseArray) this.b;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (sparseArray.keyAt(i2) > i) {
                if (i >= 0) {
                    SparseArray clone = sparseArray.clone();
                    sparseArray.clear();
                    int size2 = clone.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        int keyAt = clone.keyAt(i3);
                        pj8 pj8Var = (pj8) clone.valueAt(i3);
                        if (keyAt < i) {
                            sparseArray.put(keyAt, pj8Var);
                        }
                        if (keyAt > i) {
                            sparseArray.put(keyAt - 1, pj8Var);
                        }
                    }
                    return;
                }
                return;
            }
        }
        sparseArray.remove(i);
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        rjf rjfVar;
        lla llaVar = (lla) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(llaVar.s)) {
                sb.append(llaVar.s);
            }
            kla klaVar = llaVar.r;
            if (klaVar != null && (rjfVar = klaVar.e) != null) {
                CharSequence charSequence = (CharSequence) rjfVar.h(0, Integer.valueOf(llaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) llaVar.r.e.h(-1, Integer.valueOf(llaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) llaVar.r.e.h(1, Integer.valueOf(llaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            xc4.g(th, true);
            return llaVar.s;
        }
    }

    @Override // iof
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ne8 ne8Var = secretMediaViewer.H;
        if (ne8Var != null) {
            ne8Var.f0();
            long U = secretMediaViewer.H.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
        }
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        w18 w18Var = (w18) xb6Var;
        vb6 vb6Var = yy6.y;
        cd1 cd1Var = (cd1) this.b;
        if (!cd1Var.b) {
            return vb6Var;
        }
        int i2 = iOException instanceof ak5 ? ((ak5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = false;
        if (i2 == 410) {
            yy6 yy6Var = (yy6) cd1Var.j;
            yy6Var.getClass();
            yy6Var.h0(null);
            reb rebVar = (reb) cd1Var.i;
            rebVar.getClass();
            rebVar.h();
            j3 = -9223372036854775807L;
        } else {
            j3 = 300000;
            if (i2 == 429) {
                List list = (List) w18Var.d.d.get("Retry-After");
                if (list != null) {
                    try {
                        j3 = 1000 * Long.parseLong((String) list.get(0));
                    } catch (NumberFormatException unused) {
                        dog.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                    }
                }
            } else {
                c0b c0bVar = (c0b) cd1Var.h;
                if (c0bVar != null) {
                    long j4 = c0bVar.b;
                    if (j4 != -9223372036854775807L) {
                        j3 = j4;
                    }
                }
            }
        }
        byte b = 1;
        if (j3 != -9223372036854775807L) {
            reb rebVar2 = (reb) cd1Var.i;
            rebVar2.getClass();
            rebVar2.g(new d0b(cd1Var, b), j3);
        } else {
            z = true;
        }
        ((reb) cd1Var.d).f(new hu7(this, iOException, z));
        sb6 a = cd1.a(w18Var, j, j2);
        yq yqVar = (yq) cd1Var.g;
        yqVar.getClass();
        yqVar.H(a, 8, iOException, z);
        return vb6Var;
    }

    @Override // mi9
    public final void i(int i) {
        ((ch9) this.b).y0(74, i);
    }

    @Override // hmf
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override // mi9
    public final void j(u76 u76Var, View view) {
        ch9 ch9Var = (ch9) this.b;
        uv5 K = uv5.K(ch9Var, view);
        K.h0 = true;
        ch9Var.getParentActivity();
        ch9Var.getResourceProvider();
        ch9Var.B0 = k8i.b(K, ch9Var, u76Var, false);
    }

    @Override // vb8
    public final void k() {
        ec8 ec8Var = (ec8) this.b;
        ec8Var.a.i0();
        ec8Var.b.i0();
    }

    @Override // mi9
    public final void l() {
        ch9 ch9Var = (ch9) this.b;
        di9 di9Var = ch9Var.T.y3;
        ch9Var.K0((di9Var != null && di9Var.w() && ch9Var.T.N4()) ? 1 : 0, true);
        ch9Var.L0();
        ch9Var.J0();
    }

    @Override // rm0
    public final int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        en0 en0Var = profileActivity.X5;
        return eve.q1(profileActivity.t2(), en0Var.a(en0Var.e));
    }

    @Override // jg9
    public final void m1(Editable editable) {
        ((hl9) this.b).h();
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        int round;
        lla llaVar = (lla) this.b;
        kla klaVar = llaVar.r;
        if (klaVar == null || llaVar.n == null) {
            return;
        }
        if (klaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), llaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), llaVar.r.c.length - 1, 0);
            int[] iArr = llaVar.r.c;
            round = Math.round(pm.Y1(Math.round(((float) (length - Math.floor(length))) * llaVar.r.d) / llaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((llaVar.r.a() - llaVar.r.b()) * f) + klaVar.b());
        }
        int i = llaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = llaVar.f;
        if (i2 != round) {
            if (llaVar.c(i2) != llaVar.c(round)) {
                pm.c4(llaVar.e);
            }
            llaVar.f = round;
            llaVar.e(round, true);
            xjf xjfVar = llaVar.n;
            if (xjfVar != null) {
                xjfVar.a(Integer.valueOf(llaVar.f));
            }
        }
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        l5 accountInstance;
        f98 f98Var = (f98) this.b;
        i0d i0dVar = f98Var.s1.a;
        if (i0dVar == null || (i0dVar instanceof m0d)) {
            return;
        }
        accountInstance = f98Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = f98Var.f1;
        kp3 kp3Var = u6a.M;
        new Thread(new c5a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, i0dVar, null, j, z2, j2, null)).start();
        f98Var.U(j2 <= 0);
    }

    @Override // jg9
    public final boolean o() {
        return false;
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // mi9
    public final void onContentChanged() {
        ch9 ch9Var = (ch9) this.b;
        if (ch9Var.C0 != null) {
            boolean r3 = ch9Var.T.r3();
            ch9Var.P0 = r3;
            ch9Var.C0.h(r3);
            ch9Var.C0.invalidate();
        }
        si3 si3Var = ch9Var.C0;
        if (si3Var != null) {
            si3Var.setLocked(ch9Var.r0());
        }
        Runnable runnable = ch9Var.Q0;
        pm.r(runnable);
        pm.i3(runnable, 1000L);
    }

    @Override // mi9
    public final void p() {
        ch9 ch9Var = (ch9) this.b;
        ch9Var.M0 = ch9Var.O0;
        ch9Var.H0(false, false);
        ch9Var.K0(2, true);
    }

    @Override // sf9
    public final void r() {
        switch (this.a) {
            case 15:
                fg9 fg9Var = (fg9) this.b;
                ki9 ki9Var = fg9Var.W;
                if (ki9Var != null) {
                    ki9Var.a.c4(fg9Var.a);
                    break;
                }
                break;
            default:
                ij9 ij9Var = (ij9) this.b;
                ii9 ii9Var = ij9Var.R;
                if (ii9Var != null) {
                    ii9Var.a.c4(ij9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // rm0
    public final int r0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        en0 en0Var = profileActivity.X5;
        return im2.f(profileActivity.t2(), 352321535, en0Var.a(en0Var.d));
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        fu9 fu9Var = (fu9) this.b;
        fu9Var.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        fu9Var.s.requestLayout();
        return mbg.b;
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // c99
    public final void t(boolean z) {
        hm5 hm5Var;
        wb8 wb8Var = (wb8) this.b;
        wb8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            hm5Var = ((e) wb8Var).parentLayout;
            hm5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        wb8Var.O.j1(true);
    }

    @Override // qpf
    public final int t0() {
        k89 k89Var = (k89) this.b;
        return k89Var.m - k89Var.D();
    }

    @Override // sf9
    public final void t1() {
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null) {
                    ki9Var.a.f4();
                    break;
                }
                break;
            default:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null) {
                    ii9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // sf9
    public final fte u0() {
        switch (this.a) {
            case 15:
                ki9 ki9Var = ((fg9) this.b).W;
                if (ki9Var != null) {
                    return ki9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                ii9 ii9Var = ((ij9) this.b).R;
                if (ii9Var != null) {
                    return ii9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        w18 w18Var = (w18) xb6Var;
        cd1 cd1Var = (cd1) this.b;
        if (cd1Var.b) {
            sb6 a = cd1.a(w18Var, j, j2);
            yq yqVar = (yq) cd1Var.g;
            yqVar.getClass();
            yqVar.y(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    @Override // c99
    public final boolean w(int i) {
        return ((wb8) this.b).P.d(i) == 0;
    }

    @Override // rm0
    public final int w1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        en0 en0Var = profileActivity.X5;
        return eve.q1(profileActivity.t2(), en0Var.a(en0Var.b));
    }

    @Override // iv9
    public final void x(int i) {
        ida idaVar = (ida) this.b;
        lda ldaVar = idaVar.O;
        idaVar.s = i;
        if (idaVar.w != i) {
            idaVar.d.clear();
        }
        int i2 = idaVar.N;
        if (idaVar.b() != 0 || idaVar.e.e() || idaVar.M) {
            ldaVar.r2.b(i2);
        } else {
            ldaVar.K1.e(false, true);
        }
        idaVar.f();
        int i3 = lda.S2;
        ldaVar.z0(true);
    }

    @Override // z02
    public final boolean x0() {
        return ((f98) this.b).A0();
    }

    @Override // mi9
    public final void y(em0 em0Var) {
        ch9 ch9Var = (ch9) this.b;
        if (em0Var != null && (em0Var.b instanceof wjc) && pm.L1(ch9Var)) {
            f12 f12Var = new f12(ch9Var.getParentActivity(), ch9Var, false, false, false, ch9Var.getResourceProvider());
            f12Var.g3 = new qh7((byte) 26);
            f12Var.T0 = true;
            f12Var.E2.setVisibility(8);
            f12Var.y4 = new k78((Object) ch9Var, (Object) em0Var, (Object) f12Var, (byte) 6);
            f12Var.v0();
            f12Var.show();
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Runnable[] runnableArr = (Runnable[]) this.b;
        if (!imageReceiver.A() || runnableArr[0] == null) {
            return;
        }
        n39 x = imageReceiver.x();
        if (x == null) {
            runnableArr[0].run();
            runnableArr[0] = null;
        } else if (x.u()) {
            x.C0 = new xs8(runnableArr, (byte) 4);
        } else {
            runnableArr[0].run();
            runnableArr[0] = null;
        }
    }

    @Override // cda
    public final void F() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // jg9
    public final void f0() {
    }

    @Override // mi9
    public final void s() {
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }

    @Override // jg9
    public final void Q0(CharSequence charSequence) {
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // mi9
    public final void z(int i) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // mi9
    public final void q(kg9 kg9Var, boolean z) {
    }

    @Override // jg9
    public final void u(int i, int i2) {
    }

    public i88(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new yhg((byte) 25);
                break;
            case 25:
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public /* synthetic */ i88(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public i88(ArrayList arrayList) {
        this.a = (byte) 27;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }
}
