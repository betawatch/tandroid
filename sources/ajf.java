// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ajf {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static m7g b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(yif yifVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zef.F(pm.M(14.0f)));
        arrayList.add(zef.v(md6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            jlb jlbVar = (jlb) obj;
            int i3 = jlbVar.participants_count;
            if (i3 > 0) {
                M0 = md6.H(',', str, i3);
            } else {
                M0 = md6.M0(lc2.V(jlbVar) ? 2131752247 : 2131748244, null);
            }
            arrayList.add(xif.i(jlbVar, jlbVar.title, M0, yifVar.j == (-jlbVar.id)));
        }
    }

    public static void b(yif yifVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = yifVar.a;
        ave aveVar = yifVar.f;
        byte b2 = 28;
        eg8 eg8Var = new eg8(activity, (byte) 28);
        eg8Var.setClipChildren(false);
        ovc ovcVar = yifVar.e.backdrop;
        int[] c2 = ovcVar == null ? eng.c(0) : new int[]{ovcVar.center_color | (-16777216), ovcVar.edge_color | (-16777216), ovcVar.pattern_color | (-16777216), ovcVar.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c2[0], c2[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(pm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, pm.M(4.0f));
        textView.setBackground(gradientDrawable);
        eg8Var.addView(textView, f2i.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(eve.q1(0.5f, eve.u0(eve.s6, aveVar)), PorterDuff.Mode.SRC_IN));
        eg8Var.addView(imageView, f2i.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(activity);
        vf0Var.setRoundRadius(pm.M(28.0f));
        if (tLObject == null) {
            vf0Var.setImageDrawable(m(activity, aveVar));
        } else {
            md0 md0Var = new md0((ave) null);
            md0Var.q(tLObject);
            vf0Var.h(tLObject, md0Var);
        }
        eg8Var.addView(vf0Var, f2i.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
        bf bfVar = alertDialog$Builder.a;
        bfVar.P0 = -1.0f;
        bfVar.Z = eg8Var;
        bfVar.V = str;
        bfVar.X = pm.X2(str2);
        alertDialog$Builder.j(md6.M0(2131746276, null), new qo9(yifVar, runnable, b2));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        qv3 qv3Var = alertDialog$Builder.o().n;
        if (qv3Var == null || !(qv3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) qv3Var.getLayoutParams()).topMargin -= pm.M(2.33f);
        qv3Var.requestLayout();
    }

    public static void c(int i, String str, pr4 pr4Var, rl0 rl0Var) {
        c F = c.F(i);
        if (F.R()) {
            u55 D = F.D();
            ug ugVar = new ug((Object) D, (Object) pr4Var, i, (Object) str, (Object) r9, (Object) rl0Var, (byte) 15);
            Runnable[] runnableArr = {ugVar};
            ArrayList arrayList = D.d;
            if (!arrayList.contains(ugVar)) {
                arrayList.add(ugVar);
            }
            runnableArr[0].run();
            return;
        }
        ecd ecdVar = F.e;
        if (ecdVar != null) {
            return;
        }
        v0b v0bVar = new v0b((byte) 3, i, (Object) F, (Object) pr4Var, (Object) rl0Var, str);
        if (ecdVar != null) {
            v0bVar.run();
            return;
        }
        F.w.add(v0bVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static m7g d(final int i, ny0 ny0Var) {
        m7g m7gVar = b;
        if (m7gVar != null && ((WeakReference) m7gVar.b).get() == ny0Var) {
            return b;
        }
        final m7g m7gVar2 = new m7g(ny0Var);
        b = m7gVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new m1e(), new RequestDelegate() { // from class: sif
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                byte b3 = b2;
                final int i2 = i;
                final m7g m7gVar3 = m7gVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 1;
                        pm.h3(new Runnable() { // from class: uif
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                m7g m7gVar4 = m7gVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) m7gVar4.d;
                                        if (tLObject2 instanceof zld) {
                                            arrayList.addAll(((zld) tLObject2).chats);
                                            rd7.w1(i3).h4(arrayList, false);
                                            mif mifVar = (mif) m7gVar4.e;
                                            if (mifVar != null) {
                                                mifVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) m7gVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof w8d) {
                                                    arrayList2.add((w8d) obj);
                                                }
                                            }
                                            rd7.w1(i3).o4(arrayList2, false);
                                            mif mifVar2 = (mif) m7gVar4.e;
                                            if (mifVar2 != null) {
                                                mifVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 0;
                        pm.h3(new Runnable() { // from class: uif
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                m7g m7gVar4 = m7gVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) m7gVar4.d;
                                        if (tLObject2 instanceof zld) {
                                            arrayList.addAll(((zld) tLObject2).chats);
                                            rd7.w1(i3).h4(arrayList, false);
                                            mif mifVar = (mif) m7gVar4.e;
                                            if (mifVar != null) {
                                                mifVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) m7gVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof w8d) {
                                                    arrayList2.add((w8d) obj);
                                                }
                                            }
                                            rd7.w1(i3).o4(arrayList2, false);
                                            mif mifVar2 = (mif) m7gVar4.e;
                                            if (mifVar2 != null) {
                                                mifVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        final byte b3 = 1;
        ConnectionsManager.getInstance(i).sendRequest(new u2e(), new RequestDelegate() { // from class: sif
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                byte b32 = b3;
                final int i2 = i;
                final m7g m7gVar3 = m7gVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 1;
                        pm.h3(new Runnable() { // from class: uif
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                m7g m7gVar4 = m7gVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) m7gVar4.d;
                                        if (tLObject2 instanceof zld) {
                                            arrayList.addAll(((zld) tLObject2).chats);
                                            rd7.w1(i3).h4(arrayList, false);
                                            mif mifVar = (mif) m7gVar4.e;
                                            if (mifVar != null) {
                                                mifVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) m7gVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof w8d) {
                                                    arrayList2.add((w8d) obj);
                                                }
                                            }
                                            rd7.w1(i3).o4(arrayList2, false);
                                            mif mifVar2 = (mif) m7gVar4.e;
                                            if (mifVar2 != null) {
                                                mifVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 0;
                        pm.h3(new Runnable() { // from class: uif
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                m7g m7gVar4 = m7gVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) m7gVar4.d;
                                        if (tLObject2 instanceof zld) {
                                            arrayList.addAll(((zld) tLObject2).chats);
                                            rd7.w1(i3).h4(arrayList, false);
                                            mif mifVar = (mif) m7gVar4.e;
                                            if (mifVar != null) {
                                                mifVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) m7gVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof w8d) {
                                                    arrayList2.add((w8d) obj);
                                                }
                                            }
                                            rd7.w1(i3).o4(arrayList2, false);
                                            mif mifVar2 = (mif) m7gVar4.e;
                                            if (mifVar2 != null) {
                                                mifVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        return m7gVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof w8d ? hif.r((w8d) tLObject) : tLObject instanceof jlb ? ((jlb) tLObject).title : md6.M0(2131750396, null);
    }

    public static bvd f(int i, String str) {
        c F = c.F(i);
        if (TextUtils.isEmpty(str) || !F.R()) {
            return null;
        }
        ArrayList arrayList = F.D().a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bvd bvdVar = (bvd) obj;
            if (str.equalsIgnoreCase(l(i, bvdVar))) {
                return bvdVar;
            }
        }
        return null;
    }

    public static void g(Activity activity, int i, pr4 pr4Var, String str, kjd kjdVar, ave aveVar) {
        WeakReference weakReference = e;
        yif yifVar = weakReference == null ? null : (yif) weakReference.get();
        if (yifVar != null && yifVar.c == pr4Var && yifVar.l) {
            return;
        }
        m7g d2 = d(i, pr4Var);
        yif yifVar2 = new yif(activity, i, pr4Var, str, kjdVar, aveVar);
        yifVar2.a(d2);
        d2.e = new mif(yifVar2, d2, (byte) 1);
        e = new WeakReference(yifVar2);
        zif zifVar = new zif(yifVar2);
        yifVar2.n = new mif(yifVar2, zifVar, (byte) 2);
        yifVar2.m = new tif(zifVar, (byte) 0);
        yifVar2.l = true;
        zifVar.setOnDismissListener(new vc8(yifVar2, (byte) 15));
        yifVar2.o = new d41(zifVar.c, yifVar2.f);
        zifVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return md6.M0(2131750392, null);
        }
        if ((tLObject instanceof w8d) && ((w8d) tLObject).id == yhf.h(i).e()) {
            return md6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, pr4 pr4Var, String str, long j, String str2) {
        if (!pr4Var.L) {
            pr4Var.k1.assigned_to = rd7.w1(i).C1(j);
            pr4Var.k1 = pr4Var.k1;
            pr4Var.l1.run();
            c0 c0Var = new c0(pr4Var, i, (byte) 1);
            t6e t6eVar = new t6e();
            bzb bzbVar = new bzb();
            bzbVar.username = str;
            t6eVar.collectible = bzbVar;
            ConnectionsManager.getInstance(i).sendRequest(t6eVar, new l45(c0Var, (byte) 2));
        }
        b50.w(str2, k(), R.raw.contact_check, 36);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(d41 d41Var, String str) {
        String M0;
        if (c.P(str)) {
            return;
        }
        if (str != null) {
            char c2 = 0;
            if (!str.startsWith("FLOOD_WAIT_")) {
                switch (str.hashCode()) {
                    case -783781934:
                        break;
                    case -530436904:
                        if (str.equals("WALLET_SEND_UNCERTAIN")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -351457906:
                        if (str.equals("WALLET_SEND_FAILED")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 86960902:
                        if (str.equals("WALLET_TRANSFER_SEND_FAILED")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 239979146:
                        if (str.equals("WALLET_UNSUPPORTED_SEND_MODE")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 319640795:
                        if (str.equals("ASSIGN_OWNER_INVALID")) {
                            c2 = 5;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 880334963:
                        if (str.equals("COLLECTIBLE_NFT_NOT_OWNED")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1119911759:
                        if (str.equals("USERNAMES_ACTIVE_TOO_MUCH")) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1149363434:
                        if (str.equals("WALLET_UNAVAILABLE")) {
                            c2 = '\b';
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        M0 = md6.M0(2131742467, null);
                        break;
                    case 1:
                        M0 = md6.M0(2131749492, null);
                        break;
                    case 2:
                    case 3:
                        M0 = md6.M0(2131749493, null);
                        break;
                    case 4:
                        M0 = md6.M0(2131749488, null);
                        break;
                    case 5:
                        M0 = md6.M0(2131750411, null);
                        break;
                    case 6:
                        M0 = md6.M0(2131750412, null);
                        break;
                    case 7:
                        M0 = md6.M0(2131743024, null);
                        break;
                    case '\b':
                        M0 = md6.M0(2131750410, null);
                        break;
                    default:
                        M0 = d41.W(str);
                        break;
                }
            } else {
                M0 = md6.a0(null, null, 2131750604, md6.z(Utilities.A(str).intValue()));
            }
        } else {
            M0 = md6.M0(2131743230, null);
        }
        d41Var.t(M0, null).j();
    }

    public static d41 k() {
        WeakReference weakReference = e;
        yif yifVar = weakReference == null ? null : (yif) weakReference.get();
        if (yifVar != null && yifVar.l) {
            return yifVar.o;
        }
        WeakReference weakReference2 = c;
        ny0 ny0Var = weakReference2 != null ? (ny0) weakReference2.get() : null;
        return (ny0Var == null || !ny0Var.isShowing() || ny0Var.L) ? d41.Y() : new d41(ny0Var.c, ny0Var.K0);
    }

    public static String l(int i, bvd bvdVar) {
        if (bvdVar != null && bvdVar.gift == null && !TextUtils.isEmpty(bvdVar.name)) {
            if (!c.b(bvdVar.collection_address, ConnectionsManager.getInstance(i).isTestBackend() ? "UQDZHFndpcOMMeX14z5DRzIZcPtij2Apq13d_jysAJHnip7J" : "UQCA14o1-VWhS2efqoh_9M1b_A9DtKTuoqfmkn83AbJzwi4n")) {
                return null;
            }
            Matcher matcher = a.matcher(bvdVar.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static mm2 m(Context context, ave aveVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.u0(eve.E7, aveVar), eve.u0(eve.F7, aveVar)});
        gradientDrawable.setShape(1);
        mm2 mm2Var = new mm2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        mm2Var.e = M;
        mm2Var.f = M2;
        return mm2Var;
    }
}
