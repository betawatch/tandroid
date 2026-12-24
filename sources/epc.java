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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class epc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static zoc b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(cpc cpcVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(ykc.F(bm.M(14.0f)));
        arrayList.add(ykc.v(wi6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            int i3 = chat.participants_count;
            if (i3 > 0) {
                M0 = wi6.H(',', str, i3);
            } else {
                M0 = wi6.M0(bf2.V(chat) ? 2131752279 : 2131748307, null);
            }
            arrayList.add(bpc.i(chat, chat.title, M0, cpcVar.j == (-chat.id)));
        }
    }

    public static void b(cpc cpcVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = cpcVar.a;
        k0c k0cVar = cpcVar.f;
        y19 y19Var = new y19(activity, (byte) 21);
        y19Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = cpcVar.e.backdrop;
        int[] c2 = tL_shareThemeBackdropOption == null ? hv4.c(0) : new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c2[0], c2[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(bm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, bm.M(4.0f));
        textView.setBackground(gradientDrawable);
        y19Var.addView(textView, n6f.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(p0c.p1(0.5f, p0c.u0(p0c.s6, k0cVar)), PorterDuff.Mode.SRC_IN));
        y19Var.addView(imageView, n6f.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (tLObject == null) {
            mf0Var.setImageDrawable(m(activity, k0cVar));
        } else {
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.o(tLObject);
            mf0Var.g(tLObject, ad0Var);
        }
        y19Var.addView(mf0Var, n6f.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        de deVar = alertDialog$Builder.a;
        deVar.M0 = -1.0f;
        deVar.W = y19Var;
        deVar.S = str;
        deVar.U = bm.W2(str2);
        alertDialog$Builder.j(wi6.M0(2131746337, null), new oe(runnable, (byte) 16));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        xx3 xx3Var = alertDialog$Builder.o().n;
        if (xx3Var == null || !(xx3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) xx3Var.getLayoutParams()).topMargin -= bm.M(2.33f);
        xx3Var.requestLayout();
    }

    public static void c(int i, String str, cv4 cv4Var, jl0 jl0Var) {
        c F = c.F(i);
        if (F.R()) {
            e95 D = F.D();
            of ofVar = new of((Object) D, (Object) cv4Var, i, (Object) str, (Object) r9, (Object) jl0Var, (byte) 14);
            Runnable[] runnableArr = {ofVar};
            ArrayList arrayList = D.d;
            if (!arrayList.contains(ofVar)) {
                arrayList.add(ofVar);
            }
            runnableArr[0].run();
            return;
        }
        TL_wallet.WalletState walletState = F.e;
        if (walletState != null) {
            return;
        }
        xeb xebVar = new xeb((byte) 3, i, (Object) F, (Object) cv4Var, (Object) jl0Var, str);
        if (walletState != null) {
            xebVar.run();
            return;
        }
        F.w.add(xebVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static zoc d(final int i, ry0 ry0Var) {
        zoc zocVar = b;
        if (zocVar != null && zocVar.a.get() == ry0Var) {
            return b;
        }
        final zoc zocVar2 = new zoc(ry0Var);
        b = zocVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_bots_getAdminedBots(), new RequestDelegate() { // from class: woc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final zoc zocVar3 = zocVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        bm.g3(new Runnable() { // from class: xoc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
                        bm.g3(new Runnable() { // from class: xoc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new RequestDelegate() { // from class: woc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final zoc zocVar3 = zocVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        bm.g3(new Runnable() { // from class: xoc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
                        bm.g3(new Runnable() { // from class: xoc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
        return zocVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof TLRPC.User ? moc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : wi6.M0(2131750430, null);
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

    public static void g(Activity activity, int i, cv4 cv4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, k0c k0cVar) {
        WeakReference weakReference = e;
        cpc cpcVar = weakReference == null ? null : (cpc) weakReference.get();
        if (cpcVar != null && cpcVar.c == cv4Var && cpcVar.l) {
            return;
        }
        zoc d2 = d(i, cv4Var);
        cpc cpcVar2 = new cpc(activity, i, cv4Var, str, tL_collectibleInfo, k0cVar);
        cpcVar2.a(d2);
        byte b2 = 15;
        d2.d = new pfc(cpcVar2, d2, b2);
        e = new WeakReference(cpcVar2);
        dpc dpcVar = new dpc(cpcVar2);
        cpcVar2.n = new pfc(cpcVar2, dpcVar, (byte) 17);
        cpcVar2.m = new yoc(dpcVar, (byte) 0);
        cpcVar2.l = true;
        dpcVar.setOnDismissListener(new qk8(cpcVar2, b2));
        cpcVar2.o = new j41(dpcVar.c, cpcVar2.f);
        dpcVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == znc.h(i).e()) {
            return wi6.M0(2131750427, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, cv4 cv4Var, String str, long j, String str2) {
        if (!cv4Var.I) {
            cv4Var.h1.assigned_to = pk7.u1(i).A1(j);
            cv4Var.h1 = cv4Var.h1;
            cv4Var.i1.run();
            byte b2 = 1;
            d0 d0Var = new d0(cv4Var, i, b2);
            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
            TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
            tL_inputCollectibleUsername.username = str;
            tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new v75(d0Var, b2));
        }
        o40.w(str2, k(), R.raw.contact_check, 36);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(j41 j41Var, String str) {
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
                        M0 = wi6.M0(2131742594, null);
                        break;
                    case 1:
                        M0 = wi6.M0(2131749522, null);
                        break;
                    case 2:
                    case 3:
                        M0 = wi6.M0(2131749523, null);
                        break;
                    case 4:
                        M0 = wi6.M0(2131749518, null);
                        break;
                    case 5:
                        M0 = wi6.M0(2131750445, null);
                        break;
                    case 6:
                        M0 = wi6.M0(2131750446, null);
                        break;
                    case 7:
                        M0 = wi6.M0(2131743150, null);
                        break;
                    case '\b':
                        M0 = wi6.M0(2131750444, null);
                        break;
                    default:
                        M0 = j41.W(str);
                        break;
                }
            } else {
                M0 = wi6.a0(null, null, 2131750637, wi6.z(Utilities.z(str).intValue()));
            }
        } else {
            M0 = wi6.M0(2131743356, null);
        }
        j41Var.t(M0, null).j();
    }

    public static j41 k() {
        WeakReference weakReference = e;
        cpc cpcVar = weakReference == null ? null : (cpc) weakReference.get();
        if (cpcVar != null && cpcVar.l) {
            return cpcVar.o;
        }
        WeakReference weakReference2 = c;
        ry0 ry0Var = weakReference2 != null ? (ry0) weakReference2.get() : null;
        return (ry0Var == null || !ry0Var.isShowing() || ry0Var.I) ? j41.Y() : new j41(ry0Var.c, ry0Var.H0);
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

    public static jp2 m(Context context, k0c k0cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.u0(p0c.E7, k0cVar), p0c.u0(p0c.F7, k0cVar)});
        gradientDrawable.setShape(1);
        jp2 jp2Var = new jp2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        jp2Var.e = M;
        jp2Var.f = M2;
        return jp2Var;
    }
}
