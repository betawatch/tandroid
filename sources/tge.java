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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class tge {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static oge b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(rge rgeVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(lce.F(an.M(14.0f)));
        arrayList.add(lce.v(qo6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            int i3 = chat.participants_count;
            if (i3 > 0) {
                M0 = qo6.H(',', str, i3);
            } else {
                M0 = qo6.M0(yg2.V(chat) ? 2131752247 : 2131748277, null);
            }
            arrayList.add(qge.i(chat, chat.title, M0, rgeVar.j == (-chat.id)));
        }
    }

    public static void b(rge rgeVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = rgeVar.a;
        krd krdVar = rgeVar.f;
        k79 k79Var = new k79(activity, (byte) 22);
        k79Var.setClipChildren(false);
        t8c t8cVar = rgeVar.e.backdrop;
        int[] c2 = t8cVar == null ? b05.c(0) : new int[]{t8cVar.center_color | (-16777216), t8cVar.edge_color | (-16777216), t8cVar.pattern_color | (-16777216), t8cVar.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c2[0], c2[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(an.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, an.M(4.0f));
        textView.setBackground(gradientDrawable);
        k79Var.addView(textView, tzg.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(ord.q1(0.5f, ord.u0(ord.s6, krdVar)), PorterDuff.Mode.SRC_IN));
        k79Var.addView(imageView, tzg.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        if (tLObject == null) {
            vg0Var.setImageDrawable(m(activity, krdVar));
        } else {
            je0 je0Var = new je0((krd) null);
            je0Var.o(tLObject);
            vg0Var.g(tLObject, je0Var);
        }
        k79Var.addView(vg0Var, tzg.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        df dfVar = alertDialog$Builder.a;
        dfVar.P0 = -1.0f;
        dfVar.Z = k79Var;
        dfVar.V = str;
        dfVar.X = an.X2(str2);
        alertDialog$Builder.j(qo6.M0(2131746309, null), new m6a((Object) rgeVar, (Object) runnable, (byte) 28));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        t14 t14Var = alertDialog$Builder.o().n;
        if (t14Var == null || !(t14Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) t14Var.getLayoutParams()).topMargin -= an.M(2.33f);
        t14Var.requestLayout();
    }

    public static void c(int i, String str, wz4 wz4Var, wm0 wm0Var) {
        c F = c.F(i);
        if (F.R()) {
            me5 D = F.D();
            og ogVar = new og((Object) D, (Object) wz4Var, i, (Object) str, (Object) r9, (Object) wm0Var, (byte) 14);
            Runnable[] runnableArr = {ogVar};
            ArrayList arrayList = D.d;
            if (!arrayList.contains(ogVar)) {
                arrayList.add(ogVar);
            }
            runnableArr[0].run();
            return;
        }
        TL_wallet.WalletState walletState = F.e;
        if (walletState != null) {
            return;
        }
        lmb lmbVar = new lmb((byte) 3, i, (Object) F, (Object) wz4Var, (Object) wm0Var, str);
        if (walletState != null) {
            lmbVar.run();
            return;
        }
        F.w.add(lmbVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static oge d(final int i, d01 d01Var) {
        oge ogeVar = b;
        if (ogeVar != null && ogeVar.a.get() == d01Var) {
            return b;
        }
        final oge ogeVar2 = new oge(d01Var);
        b = ogeVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new hxc(), new RequestDelegate() { // from class: jge
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final oge ogeVar3 = ogeVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        an.h3(new Runnable() { // from class: lge
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                oge ogeVar4 = ogeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = ogeVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            kq7.w1(i3).q4(arrayList, false);
                                            rud rudVar = ogeVar4.d;
                                            if (rudVar != null) {
                                                rudVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ogeVar4.c;
                                        if (tLObject2 instanceof glc) {
                                            arrayList3.addAll(((glc) tLObject2).chats);
                                            kq7.w1(i3).j4(arrayList3, false);
                                            rud rudVar2 = ogeVar4.d;
                                            if (rudVar2 != null) {
                                                rudVar2.run();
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
                        an.h3(new Runnable() { // from class: lge
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                oge ogeVar4 = ogeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = ogeVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            kq7.w1(i3).q4(arrayList, false);
                                            rud rudVar = ogeVar4.d;
                                            if (rudVar != null) {
                                                rudVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ogeVar4.c;
                                        if (tLObject2 instanceof glc) {
                                            arrayList3.addAll(((glc) tLObject2).chats);
                                            kq7.w1(i3).j4(arrayList3, false);
                                            rud rudVar2 = ogeVar4.d;
                                            if (rudVar2 != null) {
                                                rudVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new pyc(), new RequestDelegate() { // from class: jge
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final oge ogeVar3 = ogeVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        an.h3(new Runnable() { // from class: lge
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                oge ogeVar4 = ogeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = ogeVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            kq7.w1(i3).q4(arrayList, false);
                                            rud rudVar = ogeVar4.d;
                                            if (rudVar != null) {
                                                rudVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ogeVar4.c;
                                        if (tLObject2 instanceof glc) {
                                            arrayList3.addAll(((glc) tLObject2).chats);
                                            kq7.w1(i3).j4(arrayList3, false);
                                            rud rudVar2 = ogeVar4.d;
                                            if (rudVar2 != null) {
                                                rudVar2.run();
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
                        an.h3(new Runnable() { // from class: lge
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                oge ogeVar4 = ogeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = ogeVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            kq7.w1(i3).q4(arrayList, false);
                                            rud rudVar = ogeVar4.d;
                                            if (rudVar != null) {
                                                rudVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ogeVar4.c;
                                        if (tLObject2 instanceof glc) {
                                            arrayList3.addAll(((glc) tLObject2).chats);
                                            kq7.w1(i3).j4(arrayList3, false);
                                            rud rudVar2 = ogeVar4.d;
                                            if (rudVar2 != null) {
                                                rudVar2.run();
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
        return ogeVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof TLRPC.User ? zfe.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : qo6.M0(2131750396, null);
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

    public static void g(Activity activity, int i, wz4 wz4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, krd krdVar) {
        WeakReference weakReference = e;
        rge rgeVar = weakReference == null ? null : (rge) weakReference.get();
        if (rgeVar != null && rgeVar.c == wz4Var && rgeVar.l) {
            return;
        }
        oge d2 = d(i, wz4Var);
        rge rgeVar2 = new rge(activity, i, wz4Var, str, tL_collectibleInfo, krdVar);
        rgeVar2.a(d2);
        d2.d = new rud((Object) rgeVar2, (Object) d2, (byte) 28);
        e = new WeakReference(rgeVar2);
        sge sgeVar = new sge(rgeVar2);
        rgeVar2.n = new rud((Object) rgeVar2, (Object) sgeVar, (byte) 29);
        rgeVar2.m = new kge(sgeVar, (byte) 0);
        rgeVar2.l = true;
        sgeVar.setOnDismissListener(new ar8(rgeVar2, (byte) 15));
        rgeVar2.o = new x51(sgeVar.c, rgeVar2.f);
        sgeVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return qo6.M0(2131750392, null);
        }
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == mfe.h(i).e()) {
            return qo6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, wz4 wz4Var, String str, long j, String str2) {
        if (!wz4Var.L) {
            wz4Var.k1.assigned_to = kq7.w1(i).C1(j);
            wz4Var.k1 = wz4Var.k1;
            wz4Var.l1.run();
            c0 c0Var = new c0(wz4Var, i, (byte) 1);
            o2d o2dVar = new o2d();
            g4c g4cVar = new g4c();
            g4cVar.username = str;
            o2dVar.collectible = g4cVar;
            ConnectionsManager.getInstance(i).sendRequest(o2dVar, new ed5(c0Var, (byte) 2));
        }
        w50.w(str2, k(), R.raw.contact_check, 36);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(x51 x51Var, String str) {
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
                        M0 = qo6.M0(2131742566, null);
                        break;
                    case 1:
                        M0 = qo6.M0(2131749492, null);
                        break;
                    case 2:
                    case 3:
                        M0 = qo6.M0(2131749493, null);
                        break;
                    case 4:
                        M0 = qo6.M0(2131749488, null);
                        break;
                    case 5:
                        M0 = qo6.M0(2131750411, null);
                        break;
                    case 6:
                        M0 = qo6.M0(2131750412, null);
                        break;
                    case 7:
                        M0 = qo6.M0(2131743122, null);
                        break;
                    case '\b':
                        M0 = qo6.M0(2131750410, null);
                        break;
                    default:
                        M0 = x51.W(str);
                        break;
                }
            } else {
                M0 = qo6.a0(null, null, 2131750604, qo6.z(Utilities.z(str).intValue()));
            }
        } else {
            M0 = qo6.M0(2131743328, null);
        }
        x51Var.t(M0, null).j();
    }

    public static x51 k() {
        WeakReference weakReference = e;
        rge rgeVar = weakReference == null ? null : (rge) weakReference.get();
        if (rgeVar != null && rgeVar.l) {
            return rgeVar.o;
        }
        WeakReference weakReference2 = c;
        d01 d01Var = weakReference2 != null ? (d01) weakReference2.get() : null;
        return (d01Var == null || !d01Var.isShowing() || d01Var.L) ? x51.Y() : new x51(d01Var.c, d01Var.K0);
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

    public static kr2 m(Context context, krd krdVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.u0(ord.E7, krdVar), ord.u0(ord.F7, krdVar)});
        gradientDrawable.setShape(1);
        kr2 kr2Var = new kr2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        kr2Var.e = M;
        kr2Var.f = M2;
        return kr2Var;
    }
}
