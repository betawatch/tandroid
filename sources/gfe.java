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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class gfe {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static bfe b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(efe efeVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zae.F(an.M(14.0f)));
        arrayList.add(zae.v(oo6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            int i3 = chat.participants_count;
            if (i3 > 0) {
                M0 = oo6.H(',', str, i3);
            } else {
                M0 = oo6.M0(xg2.V(chat) ? 2131752247 : 2131748277, null);
            }
            arrayList.add(dfe.i(chat, chat.title, M0, efeVar.j == (-chat.id)));
        }
    }

    public static void b(efe efeVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = efeVar.a;
        bqd bqdVar = efeVar.f;
        l69 l69Var = new l69(activity, (byte) 22);
        l69Var.setClipChildren(false);
        l7c l7cVar = efeVar.e.backdrop;
        int[] c2 = l7cVar == null ? a05.c(0) : new int[]{l7cVar.center_color | (-16777216), l7cVar.edge_color | (-16777216), l7cVar.pattern_color | (-16777216), l7cVar.text_color | (-16777216)};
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
        l69Var.addView(textView, hyg.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(fqd.q1(0.5f, fqd.u0(fqd.s6, bqdVar)), PorterDuff.Mode.SRC_IN));
        l69Var.addView(imageView, hyg.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        if (tLObject == null) {
            vg0Var.setImageDrawable(m(activity, bqdVar));
        } else {
            je0 je0Var = new je0((bqd) null);
            je0Var.o(tLObject);
            vg0Var.g(tLObject, je0Var);
        }
        l69Var.addView(vg0Var, hyg.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, activity);
        df dfVar = alertDialog$Builder.a;
        dfVar.P0 = -1.0f;
        dfVar.Z = l69Var;
        dfVar.V = str;
        dfVar.X = an.X2(str2);
        alertDialog$Builder.j(oo6.M0(2131746309, null), new m5a((Object) efeVar, (Object) runnable, (byte) 28));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        s14 s14Var = alertDialog$Builder.o().n;
        if (s14Var == null || !(s14Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) s14Var.getLayoutParams()).topMargin -= an.M(2.33f);
        s14Var.requestLayout();
    }

    public static void c(int i, String str, vz4 vz4Var, wm0 wm0Var) {
        c F = c.F(i);
        if (F.R()) {
            le5 D = F.D();
            og ogVar = new og((Object) D, (Object) vz4Var, i, (Object) str, (Object) r9, (Object) wm0Var, (byte) 14);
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
        mlb mlbVar = new mlb((byte) 3, i, (Object) F, (Object) vz4Var, (Object) wm0Var, str);
        if (walletState != null) {
            mlbVar.run();
            return;
        }
        F.w.add(mlbVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static bfe d(final int i, d01 d01Var) {
        bfe bfeVar = b;
        if (bfeVar != null && bfeVar.a.get() == d01Var) {
            return b;
        }
        final bfe bfeVar2 = new bfe(d01Var);
        b = bfeVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new zvc(), new RequestDelegate() { // from class: xee
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final bfe bfeVar3 = bfeVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        an.h3(new Runnable() { // from class: zee
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                bfe bfeVar4 = bfeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = bfeVar4.b;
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
                                            wp7.w1(i3).q4(arrayList, false);
                                            vvd vvdVar = bfeVar4.d;
                                            if (vvdVar != null) {
                                                vvdVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = bfeVar4.c;
                                        if (tLObject2 instanceof yjc) {
                                            arrayList3.addAll(((yjc) tLObject2).chats);
                                            wp7.w1(i3).j4(arrayList3, false);
                                            vvd vvdVar2 = bfeVar4.d;
                                            if (vvdVar2 != null) {
                                                vvdVar2.run();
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
                        an.h3(new Runnable() { // from class: zee
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                bfe bfeVar4 = bfeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = bfeVar4.b;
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
                                            wp7.w1(i3).q4(arrayList, false);
                                            vvd vvdVar = bfeVar4.d;
                                            if (vvdVar != null) {
                                                vvdVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = bfeVar4.c;
                                        if (tLObject2 instanceof yjc) {
                                            arrayList3.addAll(((yjc) tLObject2).chats);
                                            wp7.w1(i3).j4(arrayList3, false);
                                            vvd vvdVar2 = bfeVar4.d;
                                            if (vvdVar2 != null) {
                                                vvdVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new hxc(), new RequestDelegate() { // from class: xee
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final bfe bfeVar3 = bfeVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        an.h3(new Runnable() { // from class: zee
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                bfe bfeVar4 = bfeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = bfeVar4.b;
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
                                            wp7.w1(i3).q4(arrayList, false);
                                            vvd vvdVar = bfeVar4.d;
                                            if (vvdVar != null) {
                                                vvdVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = bfeVar4.c;
                                        if (tLObject2 instanceof yjc) {
                                            arrayList3.addAll(((yjc) tLObject2).chats);
                                            wp7.w1(i3).j4(arrayList3, false);
                                            vvd vvdVar2 = bfeVar4.d;
                                            if (vvdVar2 != null) {
                                                vvdVar2.run();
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
                        an.h3(new Runnable() { // from class: zee
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                bfe bfeVar4 = bfeVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = bfeVar4.b;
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
                                            wp7.w1(i3).q4(arrayList, false);
                                            vvd vvdVar = bfeVar4.d;
                                            if (vvdVar != null) {
                                                vvdVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = bfeVar4.c;
                                        if (tLObject2 instanceof yjc) {
                                            arrayList3.addAll(((yjc) tLObject2).chats);
                                            wp7.w1(i3).j4(arrayList3, false);
                                            vvd vvdVar2 = bfeVar4.d;
                                            if (vvdVar2 != null) {
                                                vvdVar2.run();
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
        return bfeVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof TLRPC.User ? nee.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : oo6.M0(2131750396, null);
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

    public static void g(Activity activity, int i, vz4 vz4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, bqd bqdVar) {
        WeakReference weakReference = e;
        efe efeVar = weakReference == null ? null : (efe) weakReference.get();
        if (efeVar != null && efeVar.c == vz4Var && efeVar.l) {
            return;
        }
        bfe d2 = d(i, vz4Var);
        efe efeVar2 = new efe(activity, i, vz4Var, str, tL_collectibleInfo, bqdVar);
        efeVar2.a(d2);
        d2.d = new vvd((Object) efeVar2, (Object) d2, (byte) 25);
        e = new WeakReference(efeVar2);
        ffe ffeVar = new ffe(efeVar2);
        efeVar2.n = new vvd((Object) efeVar2, (Object) ffeVar, (byte) 26);
        efeVar2.m = new yee(ffeVar, (byte) 0);
        efeVar2.l = true;
        ffeVar.setOnDismissListener(new aq8(efeVar2, (byte) 15));
        efeVar2.o = new w51(ffeVar.c, efeVar2.f);
        ffeVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return oo6.M0(2131750392, null);
        }
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == aee.h(i).e()) {
            return oo6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, vz4 vz4Var, String str, long j, String str2) {
        if (!vz4Var.L) {
            vz4Var.k1.assigned_to = wp7.w1(i).C1(j);
            vz4Var.k1 = vz4Var.k1;
            vz4Var.l1.run();
            c0 c0Var = new c0(vz4Var, i, (byte) 1);
            g1d g1dVar = new g1d();
            z2c z2cVar = new z2c();
            z2cVar.username = str;
            g1dVar.collectible = z2cVar;
            ConnectionsManager.getInstance(i).sendRequest(g1dVar, new dd5(c0Var, (byte) 2));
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
    public static void j(w51 w51Var, String str) {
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
                        M0 = oo6.M0(2131742566, null);
                        break;
                    case 1:
                        M0 = oo6.M0(2131749492, null);
                        break;
                    case 2:
                    case 3:
                        M0 = oo6.M0(2131749493, null);
                        break;
                    case 4:
                        M0 = oo6.M0(2131749488, null);
                        break;
                    case 5:
                        M0 = oo6.M0(2131750411, null);
                        break;
                    case 6:
                        M0 = oo6.M0(2131750412, null);
                        break;
                    case 7:
                        M0 = oo6.M0(2131743122, null);
                        break;
                    case '\b':
                        M0 = oo6.M0(2131750410, null);
                        break;
                    default:
                        M0 = w51.W(str);
                        break;
                }
            } else {
                M0 = oo6.a0(null, null, 2131750604, oo6.z(Utilities.z(str).intValue()));
            }
        } else {
            M0 = oo6.M0(2131743328, null);
        }
        w51Var.t(M0, null).j();
    }

    public static w51 k() {
        WeakReference weakReference = e;
        efe efeVar = weakReference == null ? null : (efe) weakReference.get();
        if (efeVar != null && efeVar.l) {
            return efeVar.o;
        }
        WeakReference weakReference2 = c;
        d01 d01Var = weakReference2 != null ? (d01) weakReference2.get() : null;
        return (d01Var == null || !d01Var.isShowing() || d01Var.L) ? w51.Y() : new w51(d01Var.c, d01Var.K0);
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

    public static jr2 m(Context context, bqd bqdVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.u0(fqd.E7, bqdVar), fqd.u0(fqd.F7, bqdVar)});
        gradientDrawable.setShape(1);
        jr2 jr2Var = new jr2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        jr2Var.e = M;
        jr2Var.f = M2;
        return jr2Var;
    }
}
