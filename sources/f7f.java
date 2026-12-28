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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class f7f {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static ewf b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(d7f d7fVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(d3f.F(nm.M(14.0f)));
        arrayList.add(d3f.v(ki6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            tub tubVar = (tub) obj;
            int i3 = tubVar.participants_count;
            if (i3 > 0) {
                M0 = ki6.H(',', str, i3);
            } else {
                M0 = ki6.M0(pe2.V(tubVar) ? 2131752247 : 2131748277, null);
            }
            arrayList.add(c7f.i(tubVar, tubVar.title, M0, d7fVar.j == (-tubVar.id)));
        }
    }

    public static void b(d7f d7fVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = d7fVar.a;
        wie wieVar = d7fVar.f;
        byte b2 = 28;
        am8 am8Var = new am8(activity, (byte) 28);
        am8Var.setClipChildren(false);
        qoc qocVar = d7fVar.e.backdrop;
        int[] c2 = qocVar == null ? bw4.c(0) : new int[]{qocVar.center_color | (-16777216), qocVar.edge_color | (-16777216), qocVar.pattern_color | (-16777216), qocVar.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c2[0], c2[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(nm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, nm.M(4.0f));
        textView.setBackground(gradientDrawable);
        am8Var.addView(textView, nqh.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(aje.q1(0.5f, aje.u0(aje.s6, wieVar)), PorterDuff.Mode.SRC_IN));
        am8Var.addView(imageView, nqh.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (tLObject == null) {
            cg0Var.setImageDrawable(m(activity, wieVar));
        } else {
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.q(tLObject);
            cg0Var.g(tLObject, sd0Var);
        }
        am8Var.addView(cg0Var, nqh.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, activity);
        ze zeVar = alertDialog$Builder.a;
        zeVar.P0 = -1.0f;
        zeVar.Z = am8Var;
        zeVar.V = str;
        zeVar.X = nm.X2(str2);
        alertDialog$Builder.j(ki6.M0(2131746309, null), new dx9(d7fVar, runnable, b2));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        ry3 ry3Var = alertDialog$Builder.o().n;
        if (ry3Var == null || !(ry3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) ry3Var.getLayoutParams()).topMargin -= nm.M(2.33f);
        ry3Var.requestLayout();
    }

    public static void c(int i, String str, wv4 wv4Var, am0 am0Var) {
        c F = c.F(i);
        if (F.R()) {
            ja5 D = F.D();
            pg pgVar = new pg((Object) D, (Object) wv4Var, i, (Object) str, (Object) r9, (Object) am0Var, (byte) 14);
            Runnable[] runnableArr = {pgVar};
            ArrayList arrayList = D.d;
            if (!arrayList.contains(pgVar)) {
                arrayList.add(pgVar);
            }
            runnableArr[0].run();
            return;
        }
        a2d a2dVar = F.e;
        if (a2dVar != null) {
            return;
        }
        dbb dbbVar = new dbb((byte) 3, i, (Object) F, (Object) wv4Var, (Object) am0Var, str);
        if (a2dVar != null) {
            dbbVar.run();
            return;
        }
        F.w.add(dbbVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static ewf d(final int i, dz0 dz0Var) {
        ewf ewfVar = b;
        if (ewfVar != null && ((WeakReference) ewfVar.b).get() == dz0Var) {
            return b;
        }
        final ewf ewfVar2 = new ewf(dz0Var);
        b = ewfVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new kpd(), new RequestDelegate() { // from class: x6f
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final ewf ewfVar3 = ewfVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        nm.h3(new Runnable() { // from class: z6f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        nm.h3(new Runnable() { // from class: z6f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new sqd(), new RequestDelegate() { // from class: x6f
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final ewf ewfVar3 = ewfVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        nm.h3(new Runnable() { // from class: z6f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        nm.h3(new Runnable() { // from class: z6f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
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
        return ewfVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof qzc ? n6f.r((qzc) tLObject) : tLObject instanceof tub ? ((tub) tLObject).title : ki6.M0(2131750396, null);
    }

    public static TL_wallet.nftItem f(int i, String str) {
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
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
            if (str.equalsIgnoreCase(l(i, nftitem))) {
                return nftitem;
            }
        }
        return null;
    }

    public static void g(Activity activity, int i, wv4 wv4Var, String str, j8d j8dVar, wie wieVar) {
        WeakReference weakReference = e;
        d7f d7fVar = weakReference == null ? null : (d7f) weakReference.get();
        if (d7fVar != null && d7fVar.c == wv4Var && d7fVar.l) {
            return;
        }
        ewf d2 = d(i, wv4Var);
        d7f d7fVar2 = new d7f(activity, i, wv4Var, str, j8dVar, wieVar);
        d7fVar2.a(d2);
        d2.e = new joe((Object) d7fVar2, (Object) d2, (byte) 25);
        e = new WeakReference(d7fVar2);
        e7f e7fVar = new e7f(d7fVar2);
        d7fVar2.n = new joe((Object) d7fVar2, (Object) e7fVar, (byte) 26);
        d7fVar2.m = new y6f(e7fVar, (byte) 0);
        d7fVar2.l = true;
        e7fVar.setOnDismissListener(new ri8(d7fVar2, (byte) 15));
        d7fVar2.o = new u41(e7fVar.c, d7fVar2.f);
        e7fVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return ki6.M0(2131750392, null);
        }
        if ((tLObject instanceof qzc) && ((qzc) tLObject).id == b6f.h(i).e()) {
            return ki6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, wv4 wv4Var, String str, long j, String str2) {
        if (!wv4Var.L) {
            wv4Var.k1.assigned_to = gj7.w1(i).C1(j);
            wv4Var.k1 = wv4Var.k1;
            wv4Var.l1.run();
            c0 c0Var = new c0(wv4Var, i, (byte) 1);
            rud rudVar = new rud();
            b3c b3cVar = new b3c();
            b3cVar.username = str;
            rudVar.collectible = b3cVar;
            ConnectionsManager.getInstance(i).sendRequest(rudVar, new b95(c0Var, (byte) 2));
        }
        h50.w(str2, k(), R.raw.contact_check, 36);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(u41 u41Var, String str) {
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
                        M0 = ki6.M0(2131742566, null);
                        break;
                    case 1:
                        M0 = ki6.M0(2131749492, null);
                        break;
                    case 2:
                    case 3:
                        M0 = ki6.M0(2131749493, null);
                        break;
                    case 4:
                        M0 = ki6.M0(2131749488, null);
                        break;
                    case 5:
                        M0 = ki6.M0(2131750411, null);
                        break;
                    case 6:
                        M0 = ki6.M0(2131750412, null);
                        break;
                    case 7:
                        M0 = ki6.M0(2131743122, null);
                        break;
                    case '\b':
                        M0 = ki6.M0(2131750410, null);
                        break;
                    default:
                        M0 = u41.W(str);
                        break;
                }
            } else {
                M0 = ki6.a0(null, null, 2131750604, ki6.z(Utilities.A(str).intValue()));
            }
        } else {
            M0 = ki6.M0(2131743328, null);
        }
        u41Var.t(M0, null).j();
    }

    public static u41 k() {
        WeakReference weakReference = e;
        d7f d7fVar = weakReference == null ? null : (d7f) weakReference.get();
        if (d7fVar != null && d7fVar.l) {
            return d7fVar.o;
        }
        WeakReference weakReference2 = c;
        dz0 dz0Var = weakReference2 != null ? (dz0) weakReference2.get() : null;
        return (dz0Var == null || !dz0Var.isShowing() || dz0Var.L) ? u41.Y() : new u41(dz0Var.c, dz0Var.K0);
    }

    public static String l(int i, TL_wallet.nftItem nftitem) {
        if (nftitem != null && nftitem.gift == null && !TextUtils.isEmpty(nftitem.name)) {
            if (!c.b(nftitem.collection_address, ConnectionsManager.getInstance(i).isTestBackend() ? "UQDZHFndpcOMMeX14z5DRzIZcPtij2Apq13d_jysAJHnip7J" : "UQCA14o1-VWhS2efqoh_9M1b_A9DtKTuoqfmkn83AbJzwi4n")) {
                return null;
            }
            Matcher matcher = a.matcher(nftitem.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static vo2 m(Context context, wie wieVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.u0(aje.E7, wieVar), aje.u0(aje.F7, wieVar)});
        gradientDrawable.setShape(1);
        vo2 vo2Var = new vo2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        vo2Var.e = M;
        vo2Var.f = M2;
        return vo2Var;
    }
}
