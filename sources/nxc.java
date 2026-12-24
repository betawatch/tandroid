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
import org.telegram.tlgen.TLMethod_bots_getAdminedBots;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class nxc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static ixc b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(lxc lxcVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(htc.F(cn.M(14.0f)));
        arrayList.add(htc.v(xo6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            int i3 = chat.participants_count;
            if (i3 > 0) {
                M0 = xo6.H(',', str, i3);
            } else {
                M0 = xo6.M0(hh2.V(chat) ? 2131752247 : 2131748274, null);
            }
            arrayList.add(kxc.i(chat, chat.title, M0, lxcVar.j == (-chat.id)));
        }
    }

    public static void b(lxc lxcVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = lxcVar.a;
        h8c h8cVar = lxcVar.f;
        p89 p89Var = new p89(activity, (byte) 21);
        p89Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = lxcVar.e.backdrop;
        int[] c2 = tL_shareThemeBackdropOption == null ? h05.c(0) : new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c2[0], c2[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(cn.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, cn.M(4.0f));
        textView.setBackground(gradientDrawable);
        p89Var.addView(textView, mgf.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(l8c.q1(0.5f, l8c.u0(l8c.s6, h8cVar)), PorterDuff.Mode.SRC_IN));
        p89Var.addView(imageView, mgf.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        if (tLObject == null) {
            yg0Var.setImageDrawable(m(activity, h8cVar));
        } else {
            le0 le0Var = new le0((h8c) null);
            le0Var.o(tLObject);
            yg0Var.g(tLObject, le0Var);
        }
        p89Var.addView(yg0Var, mgf.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        ef efVar = alertDialog$Builder.a;
        efVar.P0 = -1.0f;
        efVar.Z = p89Var;
        efVar.V = str;
        efVar.X = cn.W2(str2);
        alertDialog$Builder.j(xo6.M0(2131746306, null), new qf(runnable, (byte) 16));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        y14 y14Var = alertDialog$Builder.o().n;
        if (y14Var == null || !(y14Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) y14Var.getLayoutParams()).topMargin -= cn.M(2.33f);
        y14Var.requestLayout();
    }

    public static void c(int i, String str, c05 c05Var, an0 an0Var) {
        c F = c.F(i);
        if (F.R()) {
            te5 D = F.D();
            pg pgVar = new pg((Object) D, (Object) c05Var, i, (Object) str, (Object) r9, (Object) an0Var, (byte) 14);
            Runnable[] runnableArr = {pgVar};
            ArrayList arrayList = D.d;
            if (!arrayList.contains(pgVar)) {
                arrayList.add(pgVar);
            }
            runnableArr[0].run();
            return;
        }
        TL_wallet.WalletState walletState = F.e;
        if (walletState != null) {
            return;
        }
        smb smbVar = new smb((byte) 3, i, (Object) F, (Object) c05Var, (Object) an0Var, str);
        if (walletState != null) {
            smbVar.run();
            return;
        }
        F.w.add(smbVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static ixc d(final int i, i01 i01Var) {
        ixc ixcVar = b;
        if (ixcVar != null && ixcVar.a.get() == i01Var) {
            return b;
        }
        final ixc ixcVar2 = new ixc(i01Var);
        b = ixcVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_bots_getAdminedBots(), new RequestDelegate() { // from class: exc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final ixc ixcVar3 = ixcVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        cn.g3(new Runnable() { // from class: gxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
                        cn.g3(new Runnable() { // from class: gxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new RequestDelegate() { // from class: exc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final ixc ixcVar3 = ixcVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        cn.g3(new Runnable() { // from class: gxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
                        cn.g3(new Runnable() { // from class: gxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
        return ixcVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof TLRPC.User ? uwc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : xo6.M0(2131750397, null);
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

    public static void g(Activity activity, int i, c05 c05Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, h8c h8cVar) {
        WeakReference weakReference = e;
        lxc lxcVar = weakReference == null ? null : (lxc) weakReference.get();
        if (lxcVar != null && lxcVar.c == c05Var && lxcVar.l) {
            return;
        }
        ixc d2 = d(i, c05Var);
        lxc lxcVar2 = new lxc(activity, i, c05Var, str, tL_collectibleInfo, h8cVar);
        lxcVar2.a(d2);
        byte b2 = 0;
        d2.d = new fxc(lxcVar2, d2, b2);
        e = new WeakReference(lxcVar2);
        mxc mxcVar = new mxc(lxcVar2);
        lxcVar2.n = new fxc(lxcVar2, mxcVar, (byte) 2);
        lxcVar2.m = new hxc(mxcVar, b2);
        lxcVar2.l = true;
        mxcVar.setOnDismissListener(new fr8(lxcVar2, (byte) 15));
        lxcVar2.o = new d61(mxcVar.c, lxcVar2.f);
        mxcVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == hwc.h(i).e()) {
            return xo6.M0(2131750394, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, c05 c05Var, String str, long j, String str2) {
        if (!c05Var.L) {
            c05Var.k1.assigned_to = pq7.v1(i).B1(j);
            c05Var.k1 = c05Var.k1;
            c05Var.l1.run();
            byte b2 = 1;
            c0 c0Var = new c0(c05Var, i, b2);
            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
            TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
            tL_inputCollectibleUsername.username = str;
            tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new kd5(c0Var, b2));
        }
        y50.w(str2, k(), R.raw.contact_check, 36);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(d61 d61Var, String str) {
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
                        M0 = xo6.M0(2131742563, null);
                        break;
                    case 1:
                        M0 = xo6.M0(2131749489, null);
                        break;
                    case 2:
                    case 3:
                        M0 = xo6.M0(2131749490, null);
                        break;
                    case 4:
                        M0 = xo6.M0(2131749485, null);
                        break;
                    case 5:
                        M0 = xo6.M0(2131750412, null);
                        break;
                    case 6:
                        M0 = xo6.M0(2131750413, null);
                        break;
                    case 7:
                        M0 = xo6.M0(2131743119, null);
                        break;
                    case '\b':
                        M0 = xo6.M0(2131750411, null);
                        break;
                    default:
                        M0 = d61.W(str);
                        break;
                }
            } else {
                M0 = xo6.a0(null, null, 2131750604, xo6.z(Utilities.z(str).intValue()));
            }
        } else {
            M0 = xo6.M0(2131743325, null);
        }
        d61Var.t(M0, null).j();
    }

    public static d61 k() {
        WeakReference weakReference = e;
        lxc lxcVar = weakReference == null ? null : (lxc) weakReference.get();
        if (lxcVar != null && lxcVar.l) {
            return lxcVar.o;
        }
        WeakReference weakReference2 = c;
        i01 i01Var = weakReference2 != null ? (i01) weakReference2.get() : null;
        return (i01Var == null || !i01Var.isShowing() || i01Var.L) ? d61.Y() : new d61(i01Var.c, i01Var.K0);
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

    public static sr2 m(Context context, h8c h8cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.u0(l8c.E7, h8cVar), l8c.u0(l8c.F7, h8cVar)});
        gradientDrawable.setShape(1);
        sr2 sr2Var = new sr2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        sr2Var.e = M;
        sr2Var.f = M2;
        return sr2Var;
    }
}
